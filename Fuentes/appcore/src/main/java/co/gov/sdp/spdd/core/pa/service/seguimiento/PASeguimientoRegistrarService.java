package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoRegistrarService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegPob;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import oracle.jdbc.OracleTypes;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Seguimiento. Permite que el controlador pueda utilizar los
 * servicios de Registrar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
@Service
public class PASeguimientoRegistrarService extends TipoReferenciaConversion implements IPASeguimientoRegistrarService {


    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    HttpServletRequest request;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    ReportsComponent reportesComponent;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;
    private SPDDLogger spddLogger;


    @Override
    public PaCrpDTO registrarPaCrp(PaCrpDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaCrpDTO respuesta = sessionFacadePA.registrarPaCrp(peticion);
        PaCrpDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdCrp() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_CRP);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PaCrpActividadSegDTO registrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion) throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (fechaValida) {
            if (peticion.getIdCrpSeg().equals(0L)) {
                peticion.setIdCrpSeg(null);
            }
            PaCrpActividadSegDTO respuesta = sessionFacadePA.registrarPaCrpActividadSeg(peticion);
            PaCrpActividadSegDTO original = SerializationUtils.clone(respuesta);
            if (respuesta.getIdCrpSeg() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //3 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_CRP_ACTIVIDAD_SEG);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

            return respuesta;
        } else {
            PaCrpActividadSegDTO respuesta = new PaCrpActividadSegDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

    }

    @Override
    public PaActUbiSegPobDTO registrarPaActUbiSegPob(PaActUbiSegPobDTO peticion) throws SpddExceptions, JsonProcessingException, ParseException {
        PaActUbiSegPobDTO respuesta = new PaActUbiSegPobDTO();
        if (peticion.getCantidad() != null) {
            List<PaActUbiSegPob> listaCoincidencias = sessionFacadePA.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioPlanificacion(peticion.getIdPaUbicacion(), peticion.getIdUbiEtario(), peticion.getIdPlanificacion());
            if (listaCoincidencias != null && !listaCoincidencias.isEmpty()) {
                respuesta = new PaActUbiSegPobDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }
            respuesta = sessionFacadePA.registrarPaActUbiSegPob(peticion);
            PaActUbiSegPobDTO original = SerializationUtils.clone(respuesta);
            if (respuesta.getIdSegPob() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //3 Mayo
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_SEG_POB);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta = new PaActUbiSegPobDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

        return respuesta;

    }

    /**
     * Metodo que permite registrar Pa Act Ubi Seg Mag
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con la informacion a guardar
     * @return objeto de tipo PaActUbiSegMagDTO que contiene la informacion filtrada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PaActUbiSegMagDTO registrarPaActUbiSegMag(PaActUbiSegMagDTO peticion) throws SpddExceptions, JsonProcessingException {

        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        PaActUbiSegMagDTO original = new PaActUbiSegMagDTO();

        ReglaNegocioLsDTO reglaCreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CRECI);
        ReglaNegocioLsDTO reglaDecreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_DECRE);
        ReglaNegocioLsDTO reglaSuma = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA);
        ReglaNegocioLsDTO reglaConstante = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CONST);

        PaActUbicacionDTO ubicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());

        if (peticion.getIdPlanificacion() != null && peticion.getIdPaUbicacion() != null) {
            if (!noTieneCamposDiligenciadosSeguimientoUbicacion(peticion)) {
                ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

                Long yearFinanciacionAux = Long.parseLong(parametroAnioVigenteSistema.getArgumento().trim());

                GenericoDTO genericoDTO = sessionFacadePA.obtenerDesagregacionSeguimientoPorIdUbicacionYPorVigenciaOrigen(peticion.getIdPaUbicacion(), yearFinanciacionAux);
                List<PaActUbiDesagregacSegDTO> listaPrograciones = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacSegDTO);

                if (peticion.getEsRegistrardeAlcaldia()) {
                    if (peticion.getMagnitudContString() != null && !peticion.getMagnitudContString().equals("")) {
                        peticion.setMagnitudCont(new BigDecimal(peticion.getMagnitudContString().contains(",") ? peticion.getMagnitudContString().split(",")[0] : peticion.getMagnitudContString()));
                    }

                    if (peticion.getComprimisoString() != null && !peticion.getComprimisoString().equals("")) {
                        BigDecimal compromiso = new BigDecimal(peticion.getComprimisoString().contains(",") ? peticion.getComprimisoString().split(",")[0] : peticion.getComprimisoString());
                        for (PaActUbiDesagregacSegDTO programacion : listaPrograciones) {
                            if (programacion.getVigencia().equals(yearFinanciacionAux)) {
                                if (programacion.getRecursos() != null) {
                                    if (compromiso.compareTo(programacion.getRecursos()) > 0) {
                                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_PROGRAMADOS_MENORES_COMPROMISOS_AL, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                        return respuesta;
                                    }
                                }
                            }
                        }
                        peticion.setCompromiso(compromiso);
                    }

                    if (peticion.getGiroString() != null && !peticion.getGiroString().equals("")) {
                        peticion.setGiros(new BigDecimal(peticion.getGiroString().contains(",") ? peticion.getGiroString().split(",")[0] : peticion.getGiroString()));
                    }
                }

                // Campos concatenados comunes para entidades y alcandias
                String stringVigenciaConcatenadas = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getVigenciaConcatenadas(), NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                String[] arregloVigencias = stringVigenciaConcatenadas.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                String stringMagnitudEntConcatenadas = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getMagnitudEntConcatenadas(), NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                String[] arregloMagnitudEnt = stringMagnitudEntConcatenadas.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                if (StringUtils.isEmpty(arregloMagnitudEnt[0])) {
                    arregloMagnitudEnt = new String[]{"", ""};
                }

                // Campos concatenados para PaActUbiSegMagVigDTO de entidades
                String stringMagnitudContConcatandas = peticion.getMagnitudContConcatenadas() != null && !"".equals(peticion.getMagnitudContConcatenadas()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getMagnitudContConcatenadas(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                String[] arregloMagnitudCont = StringUtils.isNotEmpty(stringMagnitudContConcatandas) ? stringMagnitudContConcatandas.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : new String[]{"", ""};

                String stringRecursosConcatenados = peticion.getRecursosConcatenados() != null && !"".equals(peticion.getRecursosConcatenados()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getRecursosConcatenados(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                String[] arregloRecursos = StringUtils.isNotEmpty(stringRecursosConcatenados) ? stringRecursosConcatenados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : new String[]{"", ""};

                String stringGirosConcatenados = peticion.getGirosConcatados() != null && !"".equals(peticion.getGirosConcatados()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getGirosConcatados(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                String[] arregloGiros = StringUtils.isNotEmpty(stringGirosConcatenados) ? stringGirosConcatenados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : new String[]{"", ""};

                // Campos concatenados para PaActUbiSegMagVigDTO de alcaldias
                String stringIidLsCondicionConcatados = peticion.getIdLsCondicionConcatados() != null && !"".equals(peticion.getIdLsCondicionConcatados()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getIdLsCondicionConcatados(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                String[] arregloIdLsCondicion = StringUtils.isNotEmpty(stringIidLsCondicionConcatados) ? stringIidLsCondicionConcatados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : new String[]{"", ""};


                String[] arregloComparadorRecursosAnterior = null;
                String[] arregloComparadorRecursosActual = null;

                if (StringUtils.isNotEmpty(peticion.getRecursosAnioActual())) {
                    String stringComparacionRecursosConcatenadasAnterior = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getRecursosAnioAnterior(), NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    arregloComparadorRecursosAnterior = stringComparacionRecursosConcatenadasAnterior.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                    String stringComparacionRecursosConcatenadasActual = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getRecursosAnioActual(), NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    arregloComparadorRecursosActual = stringComparacionRecursosConcatenadasActual.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                }
                if (peticion.getEsRegistrardeAlcaldia() != null && !peticion.getEsRegistrardeAlcaldia()) {
                    if (StringUtils.isNotEmpty(arregloVigencias[0]) && !arregloVigencias[0].equals("-1")
                            && arregloComparadorRecursosAnterior != null && StringUtils.isNotEmpty(arregloComparadorRecursosAnterior[0])
                            && arregloComparadorRecursosAnterior.length > 1
                            && !arregloComparadorRecursosAnterior[0].equals("-1")) {
                        BigDecimal recursosAuxAnterior = StringUtils.isNotEmpty(arregloComparadorRecursosAnterior[1]) && !arregloComparadorRecursosAnterior[1].equals("-1") ? new BigDecimal(arregloComparadorRecursosAnterior[1].replace("$", "").replace(".", "").replace(",", ".")) : null;
                        BigDecimal recursosAux = StringUtils.isNotEmpty(arregloRecursos[0]) && !arregloRecursos[0].equals("-1") ? new BigDecimal(arregloRecursos[0].replace("$", "").replace(",", "")) : null;
                        if (!peticion.isEsAfs() && recursosAux != null && recursosAux.compareTo(recursosAuxAnterior) > 0) {
                            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_PROGRAMADOS_MENORES_EJECUTADOS_SEGUIMIENTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                            return respuesta;
                        } else if (StringUtils.isNotEmpty(peticion.getEjecucionReservas())) {
                            BigDecimal ejecucionReservas = new BigDecimal(peticion.getEjecucionReservas());
                            if (!peticion.isEsAfs() && recursosAux != null && ubicacionDTO.getIdLsTipoAnua().equals(reglaCreciente.getValor()) && ejecucionReservas.compareTo(recursosAux) < 0) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_EJECUTADOS_ANTERIOR_ERROR_CRECIENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            } else if (!peticion.isEsAfs() && recursosAux != null && ubicacionDTO.getIdLsTipoAnua().equals(reglaDecreciente.getValor()) && ejecucionReservas.compareTo(recursosAux) > 0) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_EJECUTADOS_ANTERIOR_ERROR_DECRECIENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            }
                        }
                    }
                    if (StringUtils.isNotEmpty(arregloVigencias[1]) && !arregloVigencias[1].equals("-1")
                            && arregloComparadorRecursosActual != null && StringUtils.isNotEmpty(arregloComparadorRecursosActual[0])
                            && arregloComparadorRecursosActual.length > 1
                            && !arregloComparadorRecursosActual[0].equals("-1")) {
                        BigDecimal recursosAuxActual = StringUtils.isNotEmpty(arregloComparadorRecursosActual[1]) && !arregloComparadorRecursosActual[1].equals("-1") ? new BigDecimal(arregloComparadorRecursosActual[1].replace("$", "").replace(".", "").replace(",", ".")) : null;
                        BigDecimal recursosAux = StringUtils.isNotEmpty(arregloRecursos[1]) && !arregloRecursos[1].equals("-1") ? new BigDecimal(arregloRecursos[1].replace("$", "").replace(",", "")) : null;
                        if (!peticion.isEsAfs() && recursosAux != null && recursosAux.compareTo(recursosAuxActual) > 0) {
                            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_PROGRAMADOS_MENORES_EJECUTADOS_SEGUIMIENTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                            return respuesta;
                        }
                    }
                } else {
                    for (int i = 0; i < arregloVigencias.length; i++) {
                        if (!peticion.isEsAfs() && StringUtils.isNotEmpty(arregloVigencias[i]) && !arregloVigencias[i].equals("-1")) {
                            for (PaActUbiDesagregacSegDTO programacion : listaPrograciones) {
                                if (programacion.getVigencia().equals(Long.valueOf(arregloVigencias[i]))) {
                                    BigDecimal recursosAux = StringUtils.isNotEmpty(arregloRecursos[i]) && !arregloRecursos[i].equals("-1") ? new BigDecimal(arregloRecursos[i].replace("$", "").replace(",", "")) : null;
                                    if (recursosAux != null && programacion.getRecursos() != null) {
                                        if (recursosAux.compareTo(programacion.getRecursos()) > 0) {
                                            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_PROGRAMADOS_MENORES_EJECUTADOS_SEGUIMIENTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                            return respuesta;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (!peticion.isEsAfs() && peticion.getEsRegistrardeAlcaldia() != null && !peticion.getEsRegistrardeAlcaldia() &&
                        (ubicacionDTO.getIdLsTipoAnua().equals(reglaCreciente.getValor()) || ubicacionDTO.getIdLsTipoAnua().equals(reglaDecreciente.getValor())
                                || ubicacionDTO.getIdLsTipoAnua().equals(reglaSuma.getValor()) || ubicacionDTO.getIdLsTipoAnua().equals(reglaConstante.getValor()))) {
                    for (int i = 0; i < arregloVigencias.length; i++) {
                        if (StringUtils.isNotEmpty(arregloVigencias[i]) && !arregloVigencias[i].equals("-1")) {
                            Long vigenciaAux = new Long(arregloVigencias[i]);
                            BigDecimal magnitudEntAux;
                            BigDecimal magnitudContAux;
                            BigDecimal recursosEjeAux;
                            BigDecimal girosAux;
                            // magnitudEntAux
                            if (arregloMagnitudEnt != null && StringUtils.isNotEmpty(arregloMagnitudEnt[i]) && !arregloMagnitudEnt[i].equals("-1")) {
                                if (arregloMagnitudEnt[i].contains(NHSPDDConstantes.CARACTER_PUNTOYCOMA)) {
                                    magnitudEntAux = new BigDecimal(arregloMagnitudEnt[i].split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)[0]);
                                } else {
                                    magnitudEntAux = new BigDecimal(arregloMagnitudEnt[i].replace(",", ""));
                                }
                            } else {
                                magnitudEntAux = null;
                            }
                            // magnitudContAux
                            if (arregloMagnitudCont != null && StringUtils.isNotEmpty(arregloMagnitudCont[i]) && !arregloMagnitudCont[i].equals("-1")) {
                                if (arregloMagnitudCont[i].contains(NHSPDDConstantes.CARACTER_PUNTOYCOMA)) {
                                    magnitudContAux = new BigDecimal(arregloMagnitudCont[i].split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)[0]);
                                } else {
                                    magnitudContAux = new BigDecimal(arregloMagnitudCont[i].replace(",", ""));
                                }
                            } else {
                                magnitudContAux = null;
                            }
                            // recursosEjeAux
                            if (arregloRecursos != null && StringUtils.isNotEmpty(arregloRecursos[i]) && !arregloRecursos[i].equals("-1")) {
                                if (arregloRecursos[i].contains(NHSPDDConstantes.CARACTER_PUNTOYCOMA)) {
                                    recursosEjeAux = new BigDecimal(arregloRecursos[i].split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)[0].replace("$", "").replace(",", ""));
                                } else {
                                    recursosEjeAux = new BigDecimal(arregloRecursos[i].replace("$", "").replace(",", ""));
                                }
                            } else {
                                recursosEjeAux = null;
                            }
                            //girosAux
                            if (arregloGiros != null && StringUtils.isNotEmpty(arregloGiros[i]) && !arregloGiros[i].equals("-1")) {
                                if (arregloGiros[i].contains(NHSPDDConstantes.CARACTER_PUNTOYCOMA)) {
                                    girosAux = new BigDecimal(arregloGiros[i].split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)[0].replace("$", "").replace(",", ""));
                                } else {
                                    girosAux = new BigDecimal(arregloGiros[i].replace("$", "").replace(",", ""));
                                }
                            } else {
                                girosAux = null;
                            }
                            BigDecimal ultimaMagnitudContratada =
                                    sessionFacadePA.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(peticion.getIdPaUbicacion(), yearFinanciacionAux, peticion.getIdUbiSeg());
                            BigDecimal ultimaMagnitudEntregada =
                                    sessionFacadePA.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(peticion.getIdPaUbicacion(), yearFinanciacionAux, peticion.getIdUbiSeg());
                            BigDecimal ultimaMagnitudContratadaVigencia =
                                    sessionFacadePA.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(peticion.getIdPaUbicacion(), yearFinanciacionAux, vigenciaAux, peticion.getIdUbiSeg());
                            BigDecimal ultimaMagnitudEntregadaVigencia =
                                    sessionFacadePA.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(peticion.getIdPaUbicacion(), yearFinanciacionAux, vigenciaAux, peticion.getIdUbiSeg());
                            BigDecimal ultimosRecursosEjecutadosVigencia =
                                    sessionFacadePA.obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(peticion.getIdPaUbicacion(), yearFinanciacionAux, vigenciaAux, peticion.getIdUbiSeg());
                            BigDecimal ultimosGirosVigencia =
                                    sessionFacadePA.obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(peticion.getIdPaUbicacion(), yearFinanciacionAux, vigenciaAux, peticion.getIdUbiSeg());
                            if (ubicacionDTO.getIdLsTipoAnua().equals(reglaCreciente.getValor()) && vigenciaAux.equals(yearFinanciacionAux) && ((ultimaMagnitudContratada != null && magnitudContAux != null && magnitudContAux.compareTo(ultimaMagnitudContratada) < 0)
                                    || (ultimaMagnitudEntregada != null && magnitudEntAux != null && magnitudEntAux.compareTo(ultimaMagnitudEntregada) < 0))) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_MAG_EJECUCION_ERROR_CRECIENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            } else if (ubicacionDTO.getIdLsTipoAnua().equals(reglaDecreciente.getValor()) && vigenciaAux.equals(yearFinanciacionAux) && ((ultimaMagnitudContratada != null && magnitudContAux != null && magnitudContAux.compareTo(ultimaMagnitudContratada) > 0)
                                    || (ultimaMagnitudEntregada != null && magnitudEntAux != null && magnitudEntAux.compareTo(ultimaMagnitudEntregada) > 0))) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_MAG_EJECUCION_ERROR_DECRECIENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            } else if ((ubicacionDTO.getIdLsTipoAnua().equals(reglaSuma.getValor()) || ubicacionDTO.getIdLsTipoAnua().equals(reglaConstante.getValor()))
                                    && ultimaMagnitudContratadaVigencia != null && ultimaMagnitudEntregadaVigencia != null && ((magnitudContAux == null || magnitudContAux.compareTo(ultimaMagnitudContratadaVigencia) < 0)
                                    || (magnitudEntAux == null || magnitudEntAux.compareTo(ultimaMagnitudEntregadaVigencia) < 0))) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_MAG_EJECUCION_ERROR_SUM_CNTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            }
                            if (ultimosRecursosEjecutadosVigencia != null && (recursosEjeAux == null || recursosEjeAux.compareTo(ultimosRecursosEjecutadosVigencia) < 0)) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_RECURSOS_EJECUTADOS_ANTERIOR_ERROR_SUM_CNTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            } else if (ultimosGirosVigencia != null && (girosAux == null || girosAux.compareTo(ultimosGirosVigencia) < 0)) {
                                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_GIROS_ANTERIOR_ERROR_SUM_CNTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                                return respuesta;
                            }
                        }
                    }
                }


                if (validarPaUbiSegMagAlcaldias(peticion)) {
                    PaActUbiSegMagDTO paActUbiSegMagDTOPeticion = new PaActUbiSegMagDTO(null, peticion.getIdPaUbicacion(), peticion.getObservacion(), peticion.getMagnitudCont(), peticion.getCompromiso(), peticion.getGiros(), yearFinanciacionAux, peticion.getIdPlanificacion());

//                if (paActUbiSegMagDTOPeticion.getMagnitudCont() == null) {
//                    paActUbiSegMagDTOPeticion.setMagnitudCont(BigDecimal.ZERO);
//                }
//
//                if (paActUbiSegMagDTOPeticion.getCompromiso() == null) {
//                    paActUbiSegMagDTOPeticion.setCompromiso(BigDecimal.ZERO);
//                }
//
//                if (paActUbiSegMagDTOPeticion.getGiros() == null) {
//                    paActUbiSegMagDTOPeticion.setGiros(BigDecimal.ZERO);
//                }

                    respuesta = sessionFacadePA.registrarPaActUbiSegMag(paActUbiSegMagDTOPeticion);
                    original = SerializationUtils.clone(respuesta);
                } else if (peticion.getEsRegistrardeAlcaldia() != null && peticion.getEsRegistrardeAlcaldia() && StringUtils.isNotEmpty(peticion.getObservacion())) {
                    PaActUbiSegMagDTO paActUbiSegMagDTOPeticion = new PaActUbiSegMagDTO(null, peticion.getIdPaUbicacion(), peticion.getObservacion(), peticion.getMagnitudCont(), peticion.getCompromiso(), peticion.getGiros(), yearFinanciacionAux, peticion.getIdPlanificacion());
                    respuesta = sessionFacadePA.registrarPaActUbiSegMag(paActUbiSegMagDTOPeticion);
                    original = SerializationUtils.clone(respuesta);
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_REGISTRAR_PAACTUBISEGMAGVIG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                    return respuesta;
                }

                if (respuesta != null && respuesta.getIdUbiSeg() != null) {

                    for (int i = 0; i < arregloVigencias.length; i++) {
                        if (StringUtils.isNotEmpty(arregloVigencias[i]) && !arregloVigencias[i].equals("-1")) {
                            Long vigenciaAux = new Long(arregloVigencias[i]);
                            if (peticion.getEsRegistrardeAlcaldia()) {
                                if (!arregloMagnitudEnt[i].equals("-1") && !arregloIdLsCondicion[i].equals("-1")) {
                                    BigDecimal MagnitudEntAux = StringUtils.isNotEmpty(arregloMagnitudEnt[i]) && !arregloMagnitudEnt[i].equals("-1") ? new BigDecimal(arregloMagnitudEnt[i].replace(",", "")) : null;
                                    BigDecimal MagnitudContAux = StringUtils.isNotEmpty(arregloMagnitudCont[i]) && !arregloMagnitudCont[i].equals("-1") ? new BigDecimal(arregloMagnitudCont[i].replace(",", "")) : null;
                                    BigDecimal recursosAux = StringUtils.isNotEmpty(arregloRecursos[i]) && !arregloRecursos[i].equals("-1") ? new BigDecimal(arregloRecursos[i].replace("$", "").replace(",", "")) : null;
                                    BigDecimal girosAux = StringUtils.isNotEmpty(arregloGiros[i]) && !arregloGiros[i].equals("-1") ? new BigDecimal(arregloGiros[i].replace("$", "").replace(",", "")) : null;
                                    Long idLsCondicionAux = StringUtils.isNotEmpty(arregloIdLsCondicion[i]) && !arregloIdLsCondicion[i].equals("-1") ? new Long(arregloIdLsCondicion[i]) : null;

                                    //if (MagnitudEntAux != null || MagnitudContAux != null || recursosAux != null || girosAux != null) {
                                    PaActUbiSegMagVigDTO paActUbiSegMagVigDTOPeticion = new PaActUbiSegMagVigDTO(null, vigenciaAux, MagnitudContAux, MagnitudEntAux, recursosAux, girosAux, idLsCondicionAux, respuesta.getIdUbiSeg());

                                    PaActUbiSegMagVigDTO paActUbiSegMagVigDTORespuesta = sessionFacadePA.registrarPaActUbiSegMagVig(paActUbiSegMagVigDTOPeticion);

                                    if (paActUbiSegMagVigDTORespuesta.getIdSegMagVig() != null) {
                                        // Auditoria PaActUbiSegMagVigDTO
                                        //3 Mayo
                                        auditoria.crearAuditoria(paActUbiSegMagVigDTORespuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_ACT_UBI_SEG_MAG_VIG);
                                    }
                                }
                            } else {
                                BigDecimal MagnitudEntAux = StringUtils.isNotEmpty(arregloMagnitudEnt[i]) && !arregloMagnitudEnt[i].equals("-1") ? new BigDecimal(arregloMagnitudEnt[i].replace(",", "")) : null;
                                BigDecimal MagnitudContAux = StringUtils.isNotEmpty(arregloMagnitudCont[i]) && !arregloMagnitudCont[i].equals("-1") ? new BigDecimal(arregloMagnitudCont[i].replace(",", "")) : null;
                                BigDecimal recursosAux = StringUtils.isNotEmpty(arregloRecursos[i]) && !arregloRecursos[i].equals("-1") ? new BigDecimal(arregloRecursos[i].replace("$", "").replace(",", "")) : null;
                                BigDecimal girosAux = StringUtils.isNotEmpty(arregloGiros[i]) && !arregloGiros[i].equals("-1") ? new BigDecimal(arregloGiros[i].replace("$", "").replace(",", "")) : null;
                                Long idLsCondicionAux = StringUtils.isNotEmpty(arregloIdLsCondicion[i]) && !arregloIdLsCondicion[i].equals("-1") ? new Long(arregloIdLsCondicion[i]) : null;

                                //if (MagnitudEntAux != null || MagnitudContAux != null || recursosAux != null || girosAux != null) {
                                PaActUbiSegMagVigDTO paActUbiSegMagVigDTOPeticion = new PaActUbiSegMagVigDTO(null, vigenciaAux, MagnitudContAux, MagnitudEntAux, recursosAux, girosAux, idLsCondicionAux, respuesta.getIdUbiSeg());

                                PaActUbiSegMagVigDTO paActUbiSegMagVigDTORespuesta = sessionFacadePA.registrarPaActUbiSegMagVig(paActUbiSegMagVigDTOPeticion);

                                if (paActUbiSegMagVigDTORespuesta.getIdSegMagVig() != null) {
                                    // Auditoria PaActUbiSegMagVigDTO
                                    //3 Mayo
                                    auditoria.crearAuditoria(paActUbiSegMagVigDTORespuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_ACT_UBI_SEG_MAG_VIG);
                                }
                            }
                            //}
                        }
                    }


                    // Auditoria de PaActUbiSegMagDTO
                    // 3 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP, NHSPDDConstantes.EVENTO_PA_CREAR_PA_ACT_UBI_SEG_MAG);

                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_REGISTRAR_PAACTUBISEGMAGVIG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_REGISTRAR_PAACTUBISEGMAGVIG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Método que valida si se diligenciaron campos en el formulario de ingreso seguimiento magnitudes y recursos
     *
     * @param peticion DTO con campos a evaular
     * @return true si tiene al menos un campo diligenciado
     */
    private boolean noTieneCamposDiligenciadosSeguimientoUbicacion(PaActUbiSegMagDTO peticion) {
        if (peticion.getEsRegistrardeAlcaldia().equals(Boolean.FALSE)) {
            return Arrays.stream(peticion.getMagnitudContString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)).allMatch(x -> x.trim().equals("-1"))
                    && Arrays.stream(peticion.getMagnitudContConcatenadas().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)).allMatch(x -> x.trim().equals("-1"))
                    && Arrays.stream(peticion.getMagnitudEntConcatenadas().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)).allMatch(x -> x.trim().equals("-1"))
                    && Arrays.stream(peticion.getRecursosConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)).allMatch(x -> x.trim().equals("-1"))
                    && Arrays.stream(peticion.getGirosConcatados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)).allMatch(x -> x.trim().equals("-1"))
                    && StringUtils.isEmpty(peticion.getObservacion());
        } else {
            return false;
        }
    }

    /**
     * Método que valida si se diligenció algún campo del formulario de seguimiento-ubicacion
     * para alcaldías
     *
     * @param obj objeto de tipo Object que representa el DTO el cual estoy tratando actualmente
     * @return true si es entidad o si tiene diligenciamiento, de lo contrario retornará false
     */
    private boolean validarPaUbiSegMagAlcaldias(PaActUbiSegMagDTO obj) {
        if (obj.getEsRegistrardeAlcaldia() != null && !obj.getEsRegistrardeAlcaldia()) {
            return true;
        } else {
            return StringUtils.isNotEmpty(obj.getMagnitudContString()) || StringUtils.isNotEmpty(obj.getComprimisoString()) || StringUtils.isNotEmpty(obj.getGiroString()) || StringUtils.isNotEmpty(obj.getMagnitudEntConcatenadas().replace(";", "")) || StringUtils.isNotEmpty(obj.getMagnitudContConcatenadas().replace(";", "")) || StringUtils.isNotEmpty(obj.getIdLsCondicionConcatados().replace(";", ""));
        }
    }

    @Override
    public PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaCronogramaTareaSegDTO paCronogramaTareaSeg = sessionFacadePA.consultarCronogramaTareaSegPorId(peticion.getIdTarea());
        PaTareaSegDTO respuesta = new PaTareaSegDTO();
        PaTareaSegDTO auxiliar = new PaTareaSegDTO();
        PaTareaSegDTO auxiliar2 = new PaTareaSegDTO();
        //	List<PaTareaSegDTO> auxiliar3 = new ArrayList<>();
        PaTareaSegDTO auxiliar4 = new PaTareaSegDTO();
        paCronogramaTareaSeg.setLogro(peticion.getLogro());
        sessionFacadePA.registrarCronogramaTareaSeg(paCronogramaTareaSeg);

        if (paCronogramaTareaSeg.getIdTarea() != null) {
            auxiliar.setFechaCorte(peticion.getFechaCorte());
            auxiliar.setVigencia(peticion.getVigencia());
            auxiliar.setIdTarea(peticion.getIdTarea());
            auxiliar.setIdValidacion(peticion.getIdValidacion());
            auxiliar2.setIdValidacion(peticion.getIdValidacion());

            if (peticion.getMes1() != null) {
                auxiliar2.setMes(peticion.getMes1());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes1());

                // auxiliar3 = objectMapper.convertValue(
                // auxiliar4.getLstObjectsDTO(), typeReferenceListPaTareaSegDTO);


                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes1());
                auxiliar.setEjecutado(peticion.getEjecutado1());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);

            }
            if (peticion.getMes2() != null) {
                auxiliar2.setMes(peticion.getMes2());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes2());

//				auxiliar3 = objectMapper.convertValue(
//						auxiliar4.getLstObjectsDTO(), typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes2());
                auxiliar.setEjecutado(peticion.getEjecutado2());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);

            }
            if (peticion.getMes3() != null) {
                auxiliar2.setMes(peticion.getMes3());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes3());

//				auxiliar3 = objectMapper.convertValue(
//						auxiliar4.getLstObjectsDTO(), typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes3());
                auxiliar.setEjecutado(peticion.getEjecutado3());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes4() != null) {
                auxiliar2.setMes(peticion.getMes4());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes4());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes4());
                auxiliar.setEjecutado(peticion.getEjecutado4());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes5() != null) {
                auxiliar2.setMes(peticion.getMes5());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes5());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes5());
                auxiliar.setEjecutado(peticion.getEjecutado5());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }

            if (peticion.getMes6() != null) {
                auxiliar2.setMes(peticion.getMes6());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes6());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes6());
                auxiliar.setEjecutado(peticion.getEjecutado6());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes7() != null) {
                auxiliar2.setMes(peticion.getMes7());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes7());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes7());
                auxiliar.setEjecutado(peticion.getEjecutado7());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes8() != null) {
                auxiliar2.setMes(peticion.getMes8());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes8());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes8());
                auxiliar.setEjecutado(peticion.getEjecutado8());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes9() != null) {
                auxiliar2.setMes(peticion.getMes9());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes9());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes9());
                auxiliar.setEjecutado(peticion.getEjecutado9());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes10() != null) {
                auxiliar2.setMes(peticion.getMes10());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes10());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes10());
                auxiliar.setEjecutado(peticion.getEjecutado10());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes11() != null) {
                auxiliar2.setMes(peticion.getMes11());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes11());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes11());
                auxiliar.setEjecutado(peticion.getEjecutado11());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
            if (peticion.getMes12() != null) {
                auxiliar2.setMes(peticion.getMes12());
                auxiliar2.setIdTarea(peticion.getIdTarea());
                auxiliar4 = sessionFacadePA.obtenerPaTareaSegPorIdTareaVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(), peticion.getMes12());

                // auxiliar3 = objectMapper.convertValue(auxiliar4.getLstObjectsDTO(),
                // typeReferenceListPaTareaSegDTO);
                if (auxiliar4 != null) {
                    if (auxiliar4.getIdSegTarea() != null) {

                        auxiliar.setIdSegTarea(auxiliar4.getIdSegTarea());
                    } else {
                        auxiliar.setIdSegTarea(null);
                    }
                }
                auxiliar.setMes(peticion.getMes12());
                auxiliar.setEjecutado(peticion.getEjecutado12());
                respuesta = sessionFacadePA.registrarPaTareaSeg(auxiliar);
                //3 Mayo
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_PA_TAREA_SEG);
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_TAREA_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_TAREA_SEG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        return respuesta;
    }

    @Override
    public PaIndSeguimientoDTO registrarPaIndSeguimiento(PaIndSeguimientoDTO peticion) throws SpddExceptions, JsonProcessingException, ParseException {
        PaIndSeguimientoDTO respuesta = new PaIndSeguimientoDTO();
        PaIndSeguimientoDTO original = new PaIndSeguimientoDTO();

        boolean esEdicion = false;
        ReglaNegocioLsDTO reglaNegocioTipoSeguimiento;

        if (StringUtils.isEmpty(peticion.getAvance())) {
            peticion.setAvance(null);
        }
        if (StringUtils.isEmpty(peticion.getRetraso())) {
            peticion.setRetraso(null);
        }

        List<PaIndSeguimientoDTO> paIndSeguimientoDTO = sessionFacadePA.obtenerPaIndSeguimientoPorIdIndicadorYVersion(peticion.getIdPaIndicador(), peticion.getVersion());
        if (paIndSeguimientoDTO != null && !paIndSeguimientoDTO.isEmpty() && peticion.getIdSegInd() == null) {
            peticion.setIdSegInd(paIndSeguimientoDTO.get(0).getIdSegInd());
        }

        /**
         * Si el indicador completo el 100% o más la bandera
         * llega en verdadero desde el controlador de appWeb, de lo contrario
         * sigue en seguimiento.
         */
        if (peticion.getFinalizadoPorCumplimiento() != null && Boolean.TRUE.equals(peticion.getFinalizadoPorCumplimiento())) {
            reglaNegocioTipoSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_IND_SEGUIMIENTO_FINALIZADA_POR_CUMPLIMIENTO);
        } else {
            reglaNegocioTipoSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION);
        }
        if (Objects.nonNull(reglaNegocioTipoSeguimiento) && reglaNegocioTipoSeguimiento.getValor() != null) {
            ArgumentoListaSimpleDTO argumentoProgamacion = sessionFacadeAFS.consultarArgumentoListaSimplePorId(reglaNegocioTipoSeguimiento.getValor());
            peticion.setIdLsEstadoSeg(argumentoProgamacion.getIdArgumento());
        }

        PaIndicadorSegDTO indicador = sessionFacadePA.consultarPaIndicadorSegPorId(peticion.getIdPaIndicador());

        ReglaNegocioLsDTO tipoSuma = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_SUMA");
        ReglaNegocioLsDTO tipoConst = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_CONST");
        ReglaNegocioLsDTO tipoCrec = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_CRECI");
        ReglaNegocioLsDTO tipoDesc = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("MP_ENT_ANUAL_DECRE");
        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
        Long anioVigente = Long.parseLong(parametroAnioVigente.getArgumento());

        if (!peticion.isEsAFS() && indicador.getIdLsTipoAnualiza().equals(tipoDesc.getValor())) {
            GenericoDTO genericoIndSeguimientos = sessionFacadePA.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(peticion.getIdPaIndicador(), peticion.getIdSegInd(), peticion.getVigencia(), true);
            List<PaIndSeguimientoDTO> paIndSeguimientoDTOS = objectMapper.convertValue(genericoIndSeguimientos.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
            List<PaIndSeguimientoDTO> validacionSeguimientoCreDecre = paIndSeguimientoDTOS.stream()
                    .sorted(Comparator.comparing(PaIndSeguimientoDTO::getVigencia)).collect(Collectors.toList());
            for (PaIndSeguimientoDTO seg : validacionSeguimientoCreDecre) {
                if (seg.getMagnitud() != null && peticion.getMagnitud() != null && seg.getMagnitud().compareTo(peticion.getMagnitud()) < 0) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_IND_SEG_DECRE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }
        } else if (!peticion.isEsAFS() && indicador.getIdLsTipoAnualiza().equals(tipoCrec.getValor())) {
            GenericoDTO genericoIndSeguimientos = sessionFacadePA.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(peticion.getIdPaIndicador(), peticion.getIdSegInd(), anioVigente, true);
            List<PaIndSeguimientoDTO> paIndSeguimientoDTOS = objectMapper.convertValue(genericoIndSeguimientos.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
            List<PaIndSeguimientoDTO> validacionSeguimientoCreDecre = paIndSeguimientoDTOS.stream()
                    .sorted(Comparator.comparing(PaIndSeguimientoDTO::getVigencia)).collect(Collectors.toList());
            for (PaIndSeguimientoDTO seg : validacionSeguimientoCreDecre) {
                if (seg.getMagnitud() != null && peticion.getMagnitud() != null && seg.getMagnitud().compareTo(peticion.getMagnitud()) > 0) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_IND_SEG_CRE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }
        } else if (!peticion.isEsAFS()) {
            GenericoDTO genericoIndSeguimientos = sessionFacadePA.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(peticion.getIdPaIndicador(), peticion.getIdSegInd(), peticion.getVigencia());
            List<PaIndSeguimientoDTO> validacionSeguimientoSumaConst = objectMapper.convertValue(genericoIndSeguimientos.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
            for (PaIndSeguimientoDTO seg : validacionSeguimientoSumaConst) {
                if (seg.getMagnitud() != null && peticion.getMagnitud() != null && seg.getMagnitud().compareTo(peticion.getMagnitud()) > 0) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_IND_SEG_SUM_CONST_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }
        }

        GenericoDTO genericoIndSeguimientos = sessionFacadePA.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(peticion.getIdPaIndicador(), peticion.getIdSegInd(), anioVigente, false);
        List<PaIndSeguimientoDTO> paIndSeguimientoDTOS = objectMapper.convertValue(genericoIndSeguimientos.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

        List<PaIndicadorAnualizaSegDTO> paIndicadorAnualizaDTOS = new ArrayList<PaIndicadorAnualizaSegDTO>();
        GenericoDTO genericoIndicadoresAnualiza = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(peticion.getIdPaIndicador());

        GenericoDTO genericoAnualiza = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(peticion.getIdPaIndicador());
        List<PaIndicadorAnualizaSegDTO> paIndicadorAnualizaSegDTOS = objectMapper.convertValue(genericoAnualiza.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaSegDTO);

        if (!genericoIndicadoresAnualiza.getLstObjectsDTO().isEmpty()) {
            genericoIndicadoresAnualiza.getLstObjectsDTO().forEach(x -> paIndicadorAnualizaDTOS.add((PaIndicadorAnualizaSegDTO) x));
        }

        if (peticion.getIdSegInd() != null) { //Elimina el seguimiento actual para realizar los calculos
            esEdicion = true;
            original = sessionFacadePA.obtenerPaIndSeguimientoPorId(peticion.getIdSegInd());
            sessionFacadePA.eliminarPaIndSeguimientoPorIdSegInd(peticion.getIdSegInd());
            if (peticion.isTieneDevolucionHabilitada()) {
                sessionFacadePA.eliminarPaIndSeguimientoHisPorIdSegIndYVersion(peticion.getIdSegInd(), peticion.getIdPlanAperturaAnterior());
            }
            peticion.setIdSegInd(null);
        }

        if (indicador.getIdLsTipoAnualiza().equals(tipoSuma.getValor())) {
            //Sumatoria de los ejecutados hasta la fecha actual (parametro general)
            //dividido entre la Sumatoria de los programados de todos los años
            List<PaIndSeguimientoDTO> listaSeguimientos = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(peticion.getIdPaIndicador(), anioVigente);
            BigDecimal sumatoriaEjecutados = new BigDecimal(0);
            BigDecimal sumatoriaProgramados = new BigDecimal(0);
            List<Long> vigenciasLeidas = new ArrayList<>();
            for (PaIndSeguimientoDTO seguimiento : listaSeguimientos) {
                if (seguimiento.getMagnitud() != null && seguimiento.getVigencia() < anioVigente
                        && !vigenciasLeidas.contains(seguimiento.getVigencia())) {
                    sumatoriaEjecutados = sumatoriaEjecutados.add(seguimiento.getMagnitud());
                    sumatoriaProgramados = sumatoriaProgramados.add(seguimiento.getMagnitud());
                    vigenciasLeidas.add(seguimiento.getVigencia());
                }
            }
            if (peticion.getMagnitud() != null) {
                sumatoriaEjecutados = sumatoriaEjecutados.add(peticion.getMagnitud());
            }
            if (!paIndicadorAnualizaDTOS.isEmpty()) {
                for (PaIndicadorAnualizaSegDTO indicadorAnualizaSegDTO : paIndicadorAnualizaDTOS) {
                    if (indicadorAnualizaSegDTO.getMagnitud() != null && indicadorAnualizaSegDTO.getVigencia() >= anioVigente) {
                        sumatoriaProgramados = sumatoriaProgramados.add(indicadorAnualizaSegDTO.getMagnitud());
                    }
                }
            }
            if (sumatoriaProgramados.intValue() != 0) {
                peticion.setAvanceEjec(sumatoriaEjecutados.divide(sumatoriaProgramados, 16, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP));
            }
//            BigDecimal porcentaje = peticion.getMagnitud().divide(indicador.getMagnitud(), 3, RoundingMode.CEILING).multiply(new BigDecimal("100"));
//            peticion.setAvanceEjec(porcentaje);
        } else if (indicador.getIdLsTipoAnualiza().equals(tipoConst.getValor())) {
            //Promedio de la sumatoria de los ejecutados que tienen programacion (si no hay programación se ignora el año)
            //dividido entre el promedio de la sumatoria de programados (ignora los años que no tienen programación)
            List<PaIndSeguimientoDTO> listaSeguimientos = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(peticion.getIdPaIndicador(), anioVigente);

            BigDecimal sumatoriaEjecutadosProgramados = new BigDecimal(0);
            BigDecimal sumatoriaProgramados = new BigDecimal(0);
            int contadorPromedioProgramados = 0;

            List<Long> vigenciasLeidas = new ArrayList<>();

            if (listaSeguimientos != null && !listaSeguimientos.isEmpty()) {
                for (PaIndSeguimientoDTO seguimiento : listaSeguimientos) {
                    if (seguimiento.getVigencia() != null && !seguimiento.getVigencia().equals(anioVigente) && seguimiento.getMagnitud() != null
                            && !vigenciasLeidas.contains(seguimiento.getVigencia())) {
                        sumatoriaEjecutadosProgramados = sumatoriaEjecutadosProgramados.add(seguimiento.getMagnitud());
                        vigenciasLeidas.add(seguimiento.getVigencia());
                    }
                }
                sumatoriaEjecutadosProgramados = sumatoriaEjecutadosProgramados.add(peticion.getMagnitud());
            } else {
                for (PaIndicadorAnualizaSegDTO anualizaSegDTO : paIndicadorAnualizaSegDTOS) {
                    if (anualizaSegDTO.getVigencia().equals(peticion.getVigencia()) && anualizaSegDTO.getMagnitud() != null
                            && peticion.getMagnitud() != null) {
                        sumatoriaEjecutadosProgramados = sumatoriaEjecutadosProgramados.add(peticion.getMagnitud());
                    }
                }
            }

            if (paIndicadorAnualizaSegDTOS != null && !paIndicadorAnualizaSegDTOS.isEmpty()) {
                for (PaIndicadorAnualizaSegDTO anualizaSegDTO : paIndicadorAnualizaSegDTOS) {
                    if (anualizaSegDTO.getMagnitud() != null) {
                        contadorPromedioProgramados++;
                        sumatoriaProgramados = sumatoriaProgramados.add(anualizaSegDTO.getMagnitud());
                    }
                }
            }
            if (contadorPromedioProgramados != 0) {
                BigDecimal promedioEjecutadosProgramados = sumatoriaEjecutadosProgramados.divide(new BigDecimal(contadorPromedioProgramados), 16, RoundingMode.HALF_DOWN);
                BigDecimal promedioProgramados = sumatoriaProgramados.divide(new BigDecimal(contadorPromedioProgramados), 16, RoundingMode.HALF_DOWN);
                peticion.setAvanceEjec(promedioEjecutadosProgramados.divide(promedioProgramados, 16, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP));
            } else {
                peticion.setAvanceEjec(new BigDecimal(0));
            }


        } else if (indicador.getIdLsTipoAnualiza().equals(tipoCrec.getValor()) && indicador.getMagnitudLbIndicador() == null) {
            //Creciente sin linea base:
            //Ultima ejecución registrada (independientemente del año)
            // dividido entre la ultima programación del plan (independientemente del año)
            BigDecimal ultimaEjecucionRegistrada = null;
            BigDecimal ultimaProgramacion = null;
            if (peticion.getMagnitud() != null) {
                ultimaEjecucionRegistrada = peticion.getMagnitud();
            } else if (paIndSeguimientoDTOS != null && !paIndSeguimientoDTOS.isEmpty()) {
                paIndSeguimientoDTOS.sort(Comparator.comparingLong(PaIndSeguimientoDTO::getVigencia));
                for (PaIndSeguimientoDTO seguimiento : paIndSeguimientoDTOS) {
                    if (seguimiento.getVigencia() != null && !seguimiento.getVigencia().equals(anioVigente) && seguimiento.getMagnitud() != null) {
                        ultimaEjecucionRegistrada = seguimiento.getMagnitud();
                    }
                }
                if (peticion.getVigencia() >= paIndSeguimientoDTOS.get(paIndSeguimientoDTOS.size() - 1).getVigencia() && peticion.getMagnitud() != null) {
                    ultimaEjecucionRegistrada = peticion.getMagnitud();
                }
            }
            if (paIndicadorAnualizaSegDTOS != null && !paIndicadorAnualizaSegDTOS.isEmpty()) {
                paIndicadorAnualizaSegDTOS.sort(Comparator.comparingLong(PaIndicadorAnualizaSegDTO::getVigencia));
                for (PaIndicadorAnualizaSegDTO anualizaSegDTO : paIndicadorAnualizaSegDTOS) {
                    if (anualizaSegDTO.getMagnitud() != null) {
                        ultimaProgramacion = anualizaSegDTO.getMagnitud();
                    }
                }
            }

            if (ultimaEjecucionRegistrada != null && ultimaProgramacion != null) {
                peticion.setAvanceEjec(ultimaEjecucionRegistrada.divide(ultimaProgramacion, 16, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP));
            } else {
                peticion.setAvanceEjec(new BigDecimal(0));
            }

        } else if (indicador.getIdLsTipoAnualiza().equals(tipoCrec.getValor()) && indicador.getMagnitudLbIndicador() != null) {
            //Creciente con linea base:
            //(Ultima ejecución del plan (independientemente del año) - linea base) dividido
            //entre (el ultimo programado del plan (independientemente del año) - linea base)

            BigDecimal ultimaEjecucionPlan = null;
            BigDecimal ultimaProgramacion = null;
            if (peticion.getMagnitud() != null) {
                ultimaEjecucionPlan = peticion.getMagnitud();
            } else if (paIndSeguimientoDTOS != null && !paIndSeguimientoDTOS.isEmpty()) {
                paIndSeguimientoDTOS.sort(Comparator.comparingLong(PaIndSeguimientoDTO::getVigencia));
                for (PaIndSeguimientoDTO seguimiento : paIndSeguimientoDTOS) {
                    if (seguimiento.getVigencia() != null && !seguimiento.getVigencia().equals(anioVigente) && seguimiento.getMagnitud() != null) {
                        ultimaEjecucionPlan = seguimiento.getMagnitud();
                    }
                }
                if (peticion.getVigencia() >= paIndSeguimientoDTOS.get(paIndSeguimientoDTOS.size() - 1).getVigencia() && peticion.getMagnitud() != null) {
                    ultimaEjecucionPlan = peticion.getMagnitud();
                }
            }
            if (paIndicadorAnualizaSegDTOS != null && !paIndicadorAnualizaSegDTOS.isEmpty()) {
                paIndicadorAnualizaSegDTOS.sort(Comparator.comparingLong(PaIndicadorAnualizaSegDTO::getVigencia));
                for (PaIndicadorAnualizaSegDTO anualizaSegDTO : paIndicadorAnualizaSegDTOS) {
                    if (anualizaSegDTO.getMagnitud() != null) {
                        ultimaProgramacion = anualizaSegDTO.getMagnitud();
                    }
                }
            }
            if (ultimaEjecucionPlan != null && ultimaProgramacion != null) {
                BigDecimal dividendo = ultimaEjecucionPlan.subtract(indicador.getMagnitudLbIndicador());
                BigDecimal divisor = ultimaProgramacion.subtract(indicador.getMagnitudLbIndicador());
                if (dividendo.compareTo(BigDecimal.ZERO) >= 0 && divisor.compareTo(BigDecimal.ZERO) > 0) {
                    //Si no hay resultado negativo y el divisor no es cero
                    peticion.setAvanceEjec(dividendo.divide(divisor, 16, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP));
                } else {
                    peticion.setAvanceEjec(new BigDecimal(0));
                }
            } else {
                peticion.setAvanceEjec(new BigDecimal(0));
            }

        } else if (indicador.getIdLsTipoAnualiza().equals(tipoDesc.getValor()) && indicador.getMagnitudLbIndicador() == null) {
            //Decreciente sin linea base:
            //ultima programación del plan (independientemente del año) dividido entre la ultima ejecución (independientemente del año)
            BigDecimal ultimaEjecucionRegistrada = null;
            BigDecimal ultimaProgramacion = null;
            if (peticion.getMagnitud() != null) {
                ultimaEjecucionRegistrada = peticion.getMagnitud();
            } else if (paIndSeguimientoDTOS != null && !paIndSeguimientoDTOS.isEmpty()) {
                paIndSeguimientoDTOS.sort(Comparator.comparingLong(PaIndSeguimientoDTO::getVigencia));
                for (PaIndSeguimientoDTO seguimiento : paIndSeguimientoDTOS) {
                    if (seguimiento.getVigencia() != null && !seguimiento.getVigencia().equals(anioVigente) && seguimiento.getMagnitud() != null) {
                        ultimaEjecucionRegistrada = seguimiento.getMagnitud();
                    }
                }
                if (peticion.getVigencia() >= paIndSeguimientoDTOS.get(paIndSeguimientoDTOS.size() - 1).getVigencia() && peticion.getMagnitud() != null) {
                    ultimaEjecucionRegistrada = peticion.getMagnitud();
                }
            }
            if (paIndicadorAnualizaSegDTOS != null && !paIndicadorAnualizaSegDTOS.isEmpty()) {
                paIndicadorAnualizaSegDTOS.sort(Comparator.comparingLong(PaIndicadorAnualizaSegDTO::getVigencia));
                for (PaIndicadorAnualizaSegDTO anualizaSegDTO : paIndicadorAnualizaSegDTOS) {
                    if (anualizaSegDTO.getMagnitud() != null) {
                        ultimaProgramacion = anualizaSegDTO.getMagnitud();
                    }
                }
            }

            if (ultimaEjecucionRegistrada != null && ultimaProgramacion != null) {
                peticion.setAvanceEjec(ultimaProgramacion.divide(ultimaEjecucionRegistrada, 16, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP));
            } else {
                peticion.setAvanceEjec(new BigDecimal(0));
            }

        } else if (indicador.getIdLsTipoAnualiza().equals(tipoDesc.getValor()) && indicador.getMagnitudLbIndicador() != null) {
            //Decreciente con linea base
            //(linea base - ultima ejecucion plan) dividido entre (linea base - programado PLAN)
            BigDecimal ultimaEjecucionRegistrada = null;
            BigDecimal ultimaProgramacion = null;
            if (peticion.getMagnitud() != null) {
                ultimaEjecucionRegistrada = peticion.getMagnitud();
            } else if (paIndSeguimientoDTOS != null && !paIndSeguimientoDTOS.isEmpty()) {
                paIndSeguimientoDTOS.sort(Comparator.comparingLong(PaIndSeguimientoDTO::getVigencia));
                for (PaIndSeguimientoDTO seguimiento : paIndSeguimientoDTOS) {
                    if (seguimiento.getVigencia() != null && !seguimiento.getVigencia().equals(anioVigente) && seguimiento.getMagnitud() != null) {
                        ultimaEjecucionRegistrada = seguimiento.getMagnitud();
                    }
                }
                if (peticion.getVigencia().equals(paIndSeguimientoDTOS.get(paIndSeguimientoDTOS.size() - 1).getVigencia()) && peticion.getMagnitud() != null) {
                    ultimaEjecucionRegistrada = peticion.getMagnitud();
                }
            }
            if (paIndicadorAnualizaSegDTOS != null && !paIndicadorAnualizaSegDTOS.isEmpty()) {
                paIndicadorAnualizaSegDTOS.sort(Comparator.comparingLong(PaIndicadorAnualizaSegDTO::getVigencia));
                for (PaIndicadorAnualizaSegDTO anualizaSegDTO : paIndicadorAnualizaSegDTOS) {
                    if (anualizaSegDTO.getMagnitud() != null) {
                        ultimaProgramacion = anualizaSegDTO.getMagnitud();
                    }
                }
            }

            if (ultimaEjecucionRegistrada != null && ultimaProgramacion != null) {
                BigDecimal dividendo = indicador.getMagnitudLbIndicador().subtract(ultimaEjecucionRegistrada);
                BigDecimal divisor = indicador.getMagnitudLbIndicador().subtract(ultimaProgramacion);
                if (dividendo.compareTo(BigDecimal.ZERO) >= 0 && divisor.compareTo(BigDecimal.ZERO) > 0) {
                    peticion.setAvanceEjec(dividendo.divide(divisor, 16, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP));
                } else {
                    peticion.setAvanceEjec(new BigDecimal(0));
                }
            } else {
                peticion.setAvanceEjec(new BigDecimal(0));
            }
        }
        PaAfsPlanValidacionDTO validacion = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(peticion.getVersion());
        peticion.setFechaReporte(new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).format(new SimpleDateFormat("yyyy-MM-dd").parse(validacion.getFechaPlanificacion())));
        respuesta = sessionFacadePA.guardarPaIndSeguimiento(peticion);
        if(!esEdicion){
            original = SerializationUtils.clone(respuesta);
        }

        if (peticion.isTieneDevolucionHabilitada()) {
            PaIndSeguimientoHisDTO peticionHistorica = new PaIndSeguimientoHisDTO();
            peticionHistorica.setIdSegInd(respuesta.getIdSegInd());
            peticionHistorica.setMagnitud(respuesta.getMagnitud());
            peticionHistorica.setAvance(respuesta.getAvance());
            peticionHistorica.setRetraso(respuesta.getRetraso());
            peticionHistorica.setIdPaIndicador(respuesta.getIdPaIndicador());
            peticionHistorica.setVigencia(respuesta.getVigencia());
            peticionHistorica.setIdLsEstadoSeg(respuesta.getIdLsEstadoSeg());
            peticionHistorica.setBeneficios(respuesta.getBeneficios());
            peticionHistorica.setFechaReporte(respuesta.getFechaReporte());
            peticionHistorica.setAvanceEjec(respuesta.getAvanceEjec());
            peticionHistorica.setVersion(peticion.getIdPlanAperturaAnterior());
            peticionHistorica.setVersionIndicador(respuesta.getVersionIndicadorSeg());
            sessionFacadePA.guardarPaIndSeguimientoHis(peticionHistorica);
        }
        if (respuesta.getIdSegInd() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            if(esEdicion){
                auditoria.crearAuditoria(original.toString(), respuesta.toString(), NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_IND_SEGUIMIENTO);
            }else{
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_IND_SEGUIMIENTO);
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        if (StringUtils.isEmpty(respuesta.getAvance()) && StringUtils.isEmpty(respuesta.getRetraso()) && respuesta.getMagnitud() == null) {
            sessionFacadePA.eliminarPaIndSeguimientoPorIdSegInd(respuesta.getIdSegInd());
        }
        //Indica si tiene para finalizar por cumplimiento
        respuesta.setTieneParaFinalizarIndicador(peticion.getAvanceEjec() != null && peticion.getAvanceEjec().compareTo(new BigDecimal(100)) >= 0);

        if (peticion.isTieneDevolucionHabilitada()) {
            List<BuzonNotificacionesDTO> listaPaIndicadorGenerica = sessionFacadePA.consultarDevolucion(peticion.getCodigoEntidad(), peticion.getIdMpIndicador());

            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
            LocalDateTime fechaHoraActual = LocalDateTime.now(zonaHoraria);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
            boolean tieneDevolucionHabilitada = false;

            for (BuzonNotificacionesDTO buzonNotificacionesDTO : listaPaIndicadorGenerica) {
                if (buzonNotificacionesDTO.getIdPlanificacion() != null) {
                    PaAfsPlanificacionDTO planificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(buzonNotificacionesDTO.getIdPlanificacion());
                    if (planificacionDTO.getFechaFinN2() != null && planificacionDTO.getFechaInicioN2() != null && planificacionDTO.getHoraFinN2() != null && planificacionDTO.getHoraInicioN2() != null) {
                        ZonedDateTime fechaInicial = ZonedDateTime.parse(planificacionDTO.getFechaInicioN2() + " " + planificacionDTO.getHoraInicioN2(), formatter.withZone(zonaHoraria));
                        ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                        if ((fechaHoraActual.isBefore(fechaFin.toLocalDateTime()) && fechaHoraActual.isAfter(fechaInicial.toLocalDateTime())) || fechaHoraActual.equals(fechaFin.toLocalDateTime()) || fechaHoraActual.equals(fechaInicial.toLocalDateTime())) {
                            tieneDevolucionHabilitada = true;
                        }
                    }
                }
                if (tieneDevolucionHabilitada) {
                    buzonNotificacionesDTO.setEstado(NHSPDDConstantes.ESTADO_DEVOLUCION_DILIGENCIADA_BUZON);
                    sessionFacadeAFS.guardarBuzonNotificaciones(buzonNotificacionesDTO);
                }
            }
        }

        return respuesta;
    }

    @Override
    public PaActUbiSegCondDTO registrarPaActUbiSegCond(PaActUbiSegCondDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaActUbiSegCondDTO respuesta = new PaActUbiSegCondDTO();
        PaActUbiSegCondDTO original = new PaActUbiSegCondDTO();
        List<PaActUbiSegCondDTO> coincidencias = sessionFacadePA.consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(peticion.getIdSegPob(), peticion.getIdEtGrupo());
        if (coincidencias != null && !coincidencias.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_YA_EXISTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        PaActUbiSegPobDTO poblacionAtendida = sessionFacadePA.consultarPaActUbiSegPobPorId(peticion.getIdSegPob());
        if (poblacionAtendida.getCantidad() < peticion.getCantidad()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_MAYOR_ATENDIDA, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        respuesta = sessionFacadePA.guardarPaActUbisegCond(peticion);

        if (respuesta.getIdSegCond() != null) {
            //3 Mayo
            auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA, NHSPDDConstantes.EVENTO_PA_CREAR_ACT_UBI_SEG_COND);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO copiarPddMpIndicadorEntidadToPaIndicadorSeguimiento(PaIndicadorDTO peticion) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();

        if (peticion.getIdPlanDesarrollo() != null && peticion.getCodigoEntidad() != null && peticion.getVigencia() != null && peticion.getCodigoUsuario() != null && !"".equals(peticion.getCodigoUsuario())) {
            ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            if (parametroAnioVigenteSistema.getArgumento().equalsIgnoreCase(peticion.getVigencia().toString())) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                usuario.agregarToken(token.substring(6));

                RespuestaApiDTO<UsuariosSeguridadDTO> usuarios = usuario.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/usuarios/consultarUsuarioPorNombreUsuario/" + peticion.getCodigoUsuario(), new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                });
                String codigoEntidadDelUsuario = usuarios.getObjetos().get(0).getSegEntidad().getCodigoDistrital();

                EntidadDTO entidadDelUsuario = sessionFacadeAFS.consultarEntidad(codigoEntidadDelUsuario);

                if (entidadDelUsuario != null && entidadDelUsuario.getCodigoEntidad() != null) {
                    if (entidadDelUsuario.getIdLsClasificacion() != null) {
                        ReglaNegocioLsDTO reglaNegocioEntidadClasificacionAL = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

                        PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
                        peticionMpIndicadorEntidadDTO.setCodigoEntidad(peticion.getCodigoEntidad());

                        /*
                         * Valido si la clasificacion de la entidad del usuario es AL o Entidad para
                         * saber si filtro por el plan de desarrollo distrital o plan local Tener en
                         * cuenta que en la peticion envian el identificador del plan de desarrollo o
                         * plan local por el mismo campo, el cual es peticion.idPlanDesarrollo
                         */
                        if (entidadDelUsuario.getIdLsClasificacion().equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                            peticionMpIndicadorEntidadDTO.setIdPlanLocal(peticion.getIdPlanDesarrollo());
                        } else {
                            peticionMpIndicadorEntidadDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
                        }
                        GenericoDTO genericoMpIndicadorEntidad = sessionFacadeIP.consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);
                        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(genericoMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);
                        ReglaNegocioLsDTO reglaNegocioIndicadorEstadoVigente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_VIGENTE);

                        for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                            PaIndicadorDTO validacionPaIndicadorDTO = sessionFacadePA.consultarPaIndicadorPorIdMpIndEntidadYVigencia(pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia());

                            if (validacionPaIndicadorDTO.getIdPaIndicador() == null) {

                                PddMpIndicadorDTO pddMpIndicadorDTOAux = sessionFacadeIP.obtenerIndicadorMp(pddMpIndicadorEntidadDTOTemp.getIdMetaProdInd());
                                PddIndicadorDTO pddIndicadorDTO = sessionFacadeIP.consultarPddIndicadorPorId(pddMpIndicadorDTOAux.getIdIndicador());

                                PaIndicadorDTO peticionPaIndicadorDTO;
                                // pendiente
                                /*
                                 * Si se esta realizando la copia para una entidad de Alcaldia local se tiene en
                                 * cuenta el year linea base o la fecha de creacion, pero si se esta realizando
                                 * la copia para entidades entonces siempre se copia la fecha de creacion,
                                 * exista o no exista.
                                 */

                                if (pddIndicadorDTO.getLineaBase().equals(0L)) {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null, pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(), pddMpIndicadorEntidadDTOTemp.getMagnitud(), reglaNegocioIndicadorEstadoVigente.getValor(), pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(), pddMpIndicadorDTOAux.getFechaCreacionPddMpIndicador(), null);
                                } else {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null, pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(), pddMpIndicadorEntidadDTOTemp.getMagnitud(), reglaNegocioIndicadorEstadoVigente.getValor(), pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(), null, pddIndicadorDTO.getYearLineaBase() != null ? Long.parseLong(pddIndicadorDTO.getYearLineaBase()) : null);
                                }
                                sessionFacadePA.guardarPaIndicador(peticionPaIndicadorDTO);

                            }
                        }


                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_COPIAR_INDICADORES_PA_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), entidadDelUsuario.getCodigoEntidad()));
                    }
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.AFS_CREAR_INFORMACION_PRESUPUESTAL_ANIO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(PaActUbiSegMagDTO peticion) throws SpddExceptions {

        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();
        if (peticion.getIdPlanificacion() != null && peticion.getIdPaUbicacion() != null) {
            respuesta = sessionFacadePA.consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(peticion.getIdPaUbicacion(), peticion.getIdPlanificacion());
        }

        if (respuesta != null && respuesta.getIdUbiSeg() != null) {
            GenericoDTO genericoRepuesta = sessionFacadePA.consultarTodosPaActUbiSegMagVigPorIdUbiSeg(respuesta.getIdUbiSeg());
            List<PaActUbiSegMagVigDTO> listaRespuesta = objectMapper.convertValue(genericoRepuesta.getLstObjectsDTO(), typeReferenceListPaActUbiSegMagVigDTO);
            respuesta.setListaPaActUbiSegMagVig(listaRespuesta);
        }


        return respuesta;
    }

    @Override
    public void registrarInconsistenciasSeguimiento(PaInconsistenciaDTO peticion) throws SQLException {
        String execRPC = "{call SP_SPDD_INCONSISTENCIAS_SEG(?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.registerOutParameter(1, OracleTypes.VARCHAR);
            if (peticion.getIdPlanificacion() == null) {
                pStmt.setNull(2, OracleTypes.NUMBER);
            } else {
                pStmt.setLong(2, peticion.getIdPlanificacion());
            }
            pStmt.execute();
            spddLogger.mensajeLogger("SP ejecutado correctamente para generar inconsistencias seguimiento",
                    NHSPDDConstantes.SEVERIDAD_INFO, this.getClass());
            String respuesta = pStmt.getString(1);
            System.out.println("Respuesta del SP: " + respuesta);
        } catch (SQLException ex) {
            spddLogger.mensajeLogger("Error al ejecutar SP de inconsistencias seguimiento: " + ex.getMessage(),
                    NHSPDDConstantes.SEVERIDAD_INFO, this.getClass());
            throw ex;
        } finally {
            if (pStmt != null) {
                try { pStmt.close(); } catch (SQLException ex) {}
            }
            if (conn != null) {
                try { conn.close(); } catch (SQLException ex) {}
            }
        }
    }

    @Override
    public PaInconsistenciaDTO actualizaInconsistenciasSeguimientoSP(PaInconsistenciaDTO peticion) throws SQLException, SpddExceptions, JsonProcessingException {

        if (peticion.getCodigo() == 0) {
            ReglaNegocioLsDTO reglaProfesional = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("FUNCION_PROFESIONAL_SDP");
            FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO = sessionFacadeAFS.validarFuncionarioPorEntidadYFuncion(peticion.getCodigoEntidad(), reglaProfesional.getValor());
            if (funcionarioClaveEntidadDTO != null) {
                ConfiguracionNotificacionDTO configBuzon = sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo("JUSTIFICACION_INCONSISTENCIA", "PA");
                String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                entidad.agregarToken(token.substring(6));
                usuario.agregarToken(token.substring(6));
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
                RespuestaApiDTO<UsuariosSeguridadDTO> lista = usuario.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarTodosLosUsuarios?aplicacion=SPDD", new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                });
                UsuariosSeguridadDTO usuariosSeguridadDTO = lista.getObjetos().stream().filter(p -> p.getCorreoElectronico() != null && p.getCorreoElectronico().equals(funcionarioClaveEntidadDTO.getCorreo())).collect(Collectors.toList()).get(0);
                EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                String mensaje = String.format(configBuzon.getMensaje(), usuarioSesion, entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad(), peticion.getModulo(), peticion.getSubModulo(), "" + peticion.getConsecutivo(), peticion.getJustificacion());
                LocalDateTime fechaActual = LocalDateTime.now();
                BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
                buzon.setAsunto(configBuzon.getAsunto());
                buzon.setMensaje(mensaje);
                buzon.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if (configBuzon.getDiasLimite() != null) {
                    LocalDateTime fechaAlerta = fechaActual.plusDays(configBuzon.getDiasLimite());
                    buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                buzon.setCodigoUsuarioDestino(usuariosSeguridadDTO.getUsuario());
                buzon.setIdConfigNotificacion(configBuzon.getIdConfigNotificacion());
                buzon.setEstado(0);
                BuzonNotificacionesDTO buzonNotificacionesDTO = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
                if (buzonNotificacionesDTO != null && buzonNotificacionesDTO.getIdNotificacion() != null
                        && !configBuzon.getIdConfigNotificacion().equals(-1L)
                        && configBuzon.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(buzon.getCodigoUsuarioDestino(), buzon.getAsunto(),
                            buzon.getMensaje());
                }
                actualizarEstadoInconsistencia(peticion, buzonNotificacionesDTO.getIdNotificacion());
                PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_JUSTIFICACION_INCONSISTENCIA_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                return respuesta;
            } else {
                PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ENTIDAD_SIN_PROFESIONAL, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                return respuesta;
            }
        } else {
            PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
            actualizarEstadoInconsistencia(peticion, null);
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_JUSTIFICACION_INCONSISTENCIA_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            return respuesta;
        }
    }

    @Override
    public GenericoDTO ejecutarSpReportes(ReportesParamsDTO reporteDTO) throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        switch (reporteDTO.getSelectReporte()) {
            case "1":
                respuesta.setTotal(ejecutarProcedimientoRepoUI01_Entidad(reporteDTO));
                break;
            case "2":
                respuesta.setTotal(ejecutarProcedimientoRepoUI02_Localizacion(reporteDTO));
                break;
            case "3":
                respuesta.setTotal(ejecutarProcedimientoRepoTrans03_Entidad(reporteDTO));
                break;
            case "4":
                respuesta.setTotal(ejecutarProcedimientoRepoTrans03_Localidad(reporteDTO));
                break;
            case "5":
                respuesta.setTotal(ejecutarProcedimientoRepoPolitica05_Entidad(reporteDTO));
                break;
            case "6":
                respuesta.setTotal(ejecutarProcedimientoRepoPolitica06_Localizacion(reporteDTO));
                break;
            case "7":
                respuesta.setTotal(ejecutarProcedimientoRepo_07EquipEntidad(reporteDTO));
                break;
            case "8":
                respuesta.setTotal(ejecutarProcedimientoRepo_08Equipamiento(reporteDTO));
                break;
            case "9":
                respuesta.setTotal(ejecutarProcedimientoRepo_09_PoblacEntidad(reporteDTO));
                break;
            case "10":
                respuesta.setTotal(ejecutarProcedimientoRepo_10_Poblac_GrupoEtario(reporteDTO));
                break;
            case "11":
                respuesta.setTotal(ejecutarProcedimientoRepo_11_Poblac_Situacion(reporteDTO));
                break;
            case "14":
                respuesta.setTotal(ejecutarProcedimientoRepo_14_SeguimientoPotEntidad(reporteDTO));
                break;
            default:
                respuesta.setTotal(0L);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO ejecutarSpReportesVersionActual(ReportesParamsDTO reporteDTO) throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        switch (reporteDTO.getSelectReporte()) {
            case "1":
                respuesta.setTotal(ejecutarProcedimientoRepoUI01_Entidad_Version_Actual(reporteDTO));
                break;
            case "2":
                respuesta.setTotal(ejecutarProcedimientoRepoUI02_Localizacion_Version_Actual(reporteDTO));
                break;
            case "3":
                respuesta.setTotal(ejecutarProcedimientoRepoTrans03_Entidad_Version_Actual(reporteDTO));
                break;
            case "4":
                respuesta.setTotal(ejecutarProcedimientoRepoTrans03_Localidad_Version_Actual(reporteDTO));
                break;
            case "5":
                respuesta.setTotal(ejecutarProcedimientoRepoPolitica05_Entidad_Version_Actual(reporteDTO));
                break;
            case "6":
                respuesta.setTotal(ejecutarProcedimientoRepoPolitica06_Localizacion_Version_Actual(reporteDTO));
                break;
            case "7":
                respuesta.setTotal(ejecutarProcedimientoRepo_07EquipEntidad_Version_Actual(reporteDTO));
                break;
            case "8":
                respuesta.setTotal(ejecutarProcedimientoRepo_08Equipamiento_Version_Actual(reporteDTO));
                break;
            case "9":
                respuesta.setTotal(ejecutarProcedimientoRepo_09_PoblacEntidad_Version_Actual(reporteDTO));
                break;
            case "10":
                respuesta.setTotal(ejecutarProcedimientoRepo_10_Poblac_GrupoEtario_Version_Actual(reporteDTO));
                break;
            case "11":
                respuesta.setTotal(ejecutarProcedimientoRepo_11_Poblac_Situacion_Version_Actual(reporteDTO));
                break;
            default:
                respuesta.setTotal(0L);
        }
        return respuesta;
    }

    /**
     * Funcion para ejecutar Procedimiento Repo UI01_Entidad_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     *                   para ejecutar el procedimiento
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoUI01_Entidad_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_01_ENTIDAD_VERSION_ACTUAL(?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_01_ENTIDAD_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            if (reporteDTO.getLocalizacionPro() == null) {
                pStmt.setNull(2, OracleTypes.NUMBER);
            } else {
                pStmt.setInt(2, reporteDTO.getLocalizacionPro());
            }
            if (StringUtils.isEmpty((reporteDTO.getLocalidadPro()))) {
                pStmt.setNull(3, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(3, reporteDTO.getLocalidadPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getDepartamentoPro())) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getDepartamentoPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getMunicipioPro())) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getMunicipioPro());
            }
            pStmt.setString(6, reporteDTO.getProyectoConcat());
            pStmt.setLong(7, reporteDTO.getYear());
            pStmt.registerOutParameter(8, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(8)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion para ejecutar Procedimiento Repo UI02_Localizacion_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoUI02_Localizacion_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_02_LOCALIZACION_VERSION_ACTUAL(?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_02_LOCALIZACION_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            if (reporteDTO.getLocalizacionPro() == null) {
                pStmt.setNull(2, OracleTypes.NUMBER);
            } else {
                pStmt.setInt(2, reporteDTO.getLocalizacionPro());
            }
            if (StringUtils.isEmpty((reporteDTO.getLocalidadPro()))) {
                pStmt.setNull(3, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(3, reporteDTO.getLocalidadPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getDepartamentoPro())) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getDepartamentoPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getMunicipioPro())) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getMunicipioPro());
            }
            pStmt.setString(6, reporteDTO.getProyectoConcat());
            pStmt.setLong(7, reporteDTO.getYear());
            pStmt.registerOutParameter(8, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(8)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo Trans 03_Entidad_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoTrans03_Entidad_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOTTRANS_03_ENTIDAD_VERSION_ACTUAL(?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOTTRANS_03_ENTIDAD_VERSION_ACTUAL ------------------------------");
        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getIdTemaTransversal());
            pStmt.setLong(3, reporteDTO.getYear());
            pStmt.registerOutParameter(4, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(4)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo Trans 03_Localidad_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoTrans03_Localidad_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOTTRANS_03_LOCALIZACION_VERSION_ACTUAL(?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOTTRANS_03_LOCALIZACION_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getIdTemaTransversal());
            pStmt.setLong(3, reporteDTO.getYear());
            pStmt.registerOutParameter(4, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(4)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo Politica 05_Entidad_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoPolitica05_Entidad_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOPOLITICAS_05_ENTIDAD_VERSION_ACTUAL(?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOPOLITICAS_05_ENTIDAD_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getProyectoConcat());
            pStmt.setLong(3, reporteDTO.getYear());
            pStmt.registerOutParameter(4, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(4)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo Politica 06_Localizacion_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoPolitica06_Localizacion_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOPOLITICAS_06_LOCALIZACION_VERSION_ACTUAL(?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOPOLITICAS_06_LOCALIZACION_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getIdPoliticaPublica());
            pStmt.setLong(3, reporteDTO.getYear());
            pStmt.registerOutParameter(4, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(4)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_07 Equip Entidad_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_07EquipEntidad_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPO_07_EQUIP_ENTIDAD_VERSION_ACTUAL(?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPO_07_EQUIP_ENTIDAD_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getProyectoConcat());
            pStmt.setLong(3, reporteDTO.getYear());
            pStmt.registerOutParameter(4, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(4)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_08 Equipamiento_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_08Equipamiento_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPO_08_EQUIP_EQUIPAMENTO_VERSION_ACTUAL(?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPO_08_EQUIP_EQUIPAMENTO_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getEquipoPro());
            pStmt.setString(3, reporteDTO.getProyectoConcat());
            pStmt.setLong(4, reporteDTO.getYear());
            pStmt.registerOutParameter(5, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(5)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_09_Poblac Entidad_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_09_PoblacEntidad_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_09_POBLAC_ENTIDAD_VERSION_ACTUAL(?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_09_POBLAC_ENTIDAD_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            if (StringUtils.isEmpty((reporteDTO.getPoblacionPro()))) {
                pStmt.setNull(2, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(2, reporteDTO.getPoblacionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getCondicionPro()))) {
                pStmt.setNull(3, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(3, reporteDTO.getCondicionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpr()))) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getUpr());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpz()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getUpz());
            }

            if (StringUtils.isEmpty((reporteDTO.getLocalidad()))) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getLocalidad());
            }
            pStmt.setString(7, reporteDTO.getProyectoConcat());
            pStmt.setLong(8, reporteDTO.getYear());
            pStmt.registerOutParameter(9, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(9)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_10_Poblac_Grupo Etario_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_10_Poblac_GrupoEtario_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_10_POBLAC_GRUPOETARIO_VERSION_ACTUAL(?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_10_POBLAC_GRUPOETARIO_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            if (StringUtils.isEmpty((reporteDTO.getPoblacionPro()))) {
                pStmt.setNull(2, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(2, reporteDTO.getPoblacionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getCondicionPro()))) {
                pStmt.setNull(3, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(3, reporteDTO.getCondicionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpz()))) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getUpz());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpr()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getUpr());
            }

            if (StringUtils.isEmpty((reporteDTO.getLocalidad()))) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getLocalidad());
            }
            pStmt.setString(7, reporteDTO.getProyectoConcat());
            pStmt.setLong(8, reporteDTO.getYear());
            pStmt.registerOutParameter(9, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(9)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }


    /**
     * Funcion que permite ejecutar Procedimiento Repo_11_Poblac_Situacion_Version_Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_11_Poblac_Situacion_Version_Actual(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_11_POBLAC_SITUACION_VERSION_ACTUAL(?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_11_POBLAC_SITUACION_VERSION_ACTUAL ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            if (StringUtils.isEmpty((reporteDTO.getPoblacionPro()))) {
                pStmt.setNull(2, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(2, reporteDTO.getPoblacionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getCondicionPro()))) {
                pStmt.setNull(3, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(3, reporteDTO.getCondicionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpz()))) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getUpz());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpr()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getUpr());
            }

            if (StringUtils.isEmpty((reporteDTO.getLocalidad()))) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getLocalidad());
            }

            pStmt.setString(7, reporteDTO.getProyectoConcat());
            pStmt.setLong(8, reporteDTO.getYear());
            pStmt.registerOutParameter(9, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(9)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo UI01_Entidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoUI01_Entidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_01_ENTIDAD(?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_01_ENTIDAD ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            if (reporteDTO.getLocalizacionPro() == null) {
                pStmt.setNull(4, OracleTypes.NUMBER);
            } else {
                pStmt.setInt(4, reporteDTO.getLocalizacionPro());
            }
            if (StringUtils.isEmpty((reporteDTO.getLocalidadPro()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getLocalidadPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getDepartamentoPro())) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getDepartamentoPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getMunicipioPro())) {
                pStmt.setNull(7, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(7, reporteDTO.getMunicipioPro());
            }
            pStmt.setString(8, reporteDTO.getProyectoConcat());
            pStmt.setLong(9, reporteDTO.getYear());
            pStmt.registerOutParameter(10, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(10)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }


    /**
     * Funcion que permite ejecutar Procedimiento Repo UI02_Localizacion
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoUI02_Localizacion(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_02_LOCALIZACION(?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_02_LOCALIZACION ------------------------------");

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            if (reporteDTO.getLocalizacionPro() == null) {
                pStmt.setNull(4, OracleTypes.NUMBER);
            } else {
                pStmt.setInt(4, reporteDTO.getLocalizacionPro());
            }
            if (StringUtils.isEmpty((reporteDTO.getLocalidadPro()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getLocalidadPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getDepartamentoPro())) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getDepartamentoPro());
            }
            if (StringUtils.isEmpty(reporteDTO.getMunicipioPro())) {
                pStmt.setNull(7, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(7, reporteDTO.getMunicipioPro());
            }
            pStmt.setString(8, reporteDTO.getProyectoConcat());
            pStmt.setLong(9, reporteDTO.getYear());
            pStmt.registerOutParameter(10, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(10)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo Trans03_Entidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoTrans03_Entidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOTTRANS_03_ENTIDAD(?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOTTRANS_03_ENTIDAD ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getIdTemaTransversal());
            pStmt.setLong(5, reporteDTO.getYear());
            pStmt.registerOutParameter(6, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(6));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(6)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar ejecutar Procedimiento Repo Trans03_Localidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */

    private Long ejecutarProcedimientoRepoTrans03_Localidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOTTRANS_03_LOCALIZACION(?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOTTRANS_03_LOCALIZACION ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getIdTemaTransversal());
            pStmt.setLong(5, reporteDTO.getYear());
            pStmt.registerOutParameter(6, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(6));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(6)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar ejecutar Procedimiento Repo Politica05_Entidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoPolitica05_Entidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOPOLITICAS_05_ENTIDAD(?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOPOLITICAS_05_ENTIDAD ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getProyectoConcat());
            pStmt.setLong(5, reporteDTO.getYear());
            pStmt.registerOutParameter(6, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(6));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(6)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar ejecutar Procedimiento Repo Politica06_Localizacion
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepoPolitica06_Localizacion(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOPOLITICAS_06_LOCALIZACION(?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOPOLITICAS_06_LOCALIZACION ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getIdPoliticaPublica());
            pStmt.setLong(5, reporteDTO.getYear());
            pStmt.registerOutParameter(6, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(6));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(6)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_07EquipEntidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_07EquipEntidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPO_07_EQUIP_ENTIDAD(?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPO_07_EQUIP_ENTIDAD ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getProyectoConcat());
            pStmt.setLong(5, reporteDTO.getYear());
            pStmt.registerOutParameter(6, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(6));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(6)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_08Equipamiento
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_08Equipamiento(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPO_08_EQUIP_EQUIPAMENTO(?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPO_08_EQUIP_EQUIPAMENTO ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getEquipoPro());
            pStmt.setString(5, reporteDTO.getProyectoConcat());
            pStmt.setLong(6, reporteDTO.getYear());
            pStmt.registerOutParameter(7, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(7));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(7)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_09_PoblacEntidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_09_PoblacEntidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_09_POBLAC_ENTIDAD(?,?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_09_POBLAC_ENTIDAD ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            if (StringUtils.isEmpty((reporteDTO.getPoblacionPro()))) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getPoblacionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getCondicionPro()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getCondicionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpr()))) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getUpr());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpz()))) {
                pStmt.setNull(7, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(7, reporteDTO.getUpz());
            }

            if (StringUtils.isEmpty((reporteDTO.getLocalidad()))) {
                pStmt.setNull(8, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(8, reporteDTO.getLocalidad());
            }
            pStmt.setString(9, reporteDTO.getProyectoConcat());
            pStmt.setLong(10, reporteDTO.getYear());
            pStmt.registerOutParameter(11, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(11));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(11)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar ejecutar Procedimiento Repo_10_Poblac_GrupoEtario
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_10_Poblac_GrupoEtario(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_10_POBLAC_GRUPOETARIO(?,?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_10_POBLAC_GRUPOETARIO ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            if (StringUtils.isEmpty((reporteDTO.getPoblacionPro()))) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getPoblacionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getCondicionPro()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getCondicionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpz()))) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getUpz());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpr()))) {
                pStmt.setNull(7, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(7, reporteDTO.getUpr());
            }

            if (StringUtils.isEmpty((reporteDTO.getLocalidad()))) {
                pStmt.setNull(8, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(8, reporteDTO.getLocalidad());
            }
            pStmt.setString(9, reporteDTO.getProyectoConcat());
            pStmt.setLong(10, reporteDTO.getYear());
            pStmt.registerOutParameter(11, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(11));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(11)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_11_Poblac_Situacion
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_11_Poblac_Situacion(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_11_POBLAC_SITUACION(?,?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_11_POBLAC_SITUACION ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            if (StringUtils.isEmpty((reporteDTO.getPoblacionPro()))) {
                pStmt.setNull(4, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(4, reporteDTO.getPoblacionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getCondicionPro()))) {
                pStmt.setNull(5, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(5, reporteDTO.getCondicionPro());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpz()))) {
                pStmt.setNull(6, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(6, reporteDTO.getUpz());
            }

            if (StringUtils.isEmpty((reporteDTO.getUpr()))) {
                pStmt.setNull(7, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(7, reporteDTO.getUpr());
            }

            if (StringUtils.isEmpty((reporteDTO.getLocalidad()))) {
                pStmt.setNull(8, OracleTypes.VARCHAR);
            } else {
                pStmt.setString(8, reporteDTO.getLocalidad());
            }

            pStmt.setString(9, reporteDTO.getProyectoConcat());
            pStmt.setLong(10, reporteDTO.getYear());
            pStmt.registerOutParameter(11, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(11));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(11)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite ejecutar Procedimiento Repo_14_Seguimiento Pot Entidad
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return Long que contiene la respuesta de la funcion
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long ejecutarProcedimientoRepo_14_SeguimientoPotEntidad(ReportesParamsDTO reporteDTO) throws SQLException {
        Long respuesta;
        String execRPC = "{call SP_REPOUI_14_SEGUIMIENTO_POT_ENTIDAD(?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_REPOUI_14_SEGUIMIENTO_POT_ENTIDAD ------------------------------");
        System.out.println("idPdd : " + reporteDTO.getIdPdd());

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, reporteDTO.getIdPdd());
            pStmt.setString(2, reporteDTO.getPlanApertura());
            pStmt.setString(3, reporteDTO.getPlanValidacion());
            pStmt.setString(4, reporteDTO.getProyectoConcat());
            pStmt.setLong(5, reporteDTO.getYear());
            pStmt.registerOutParameter(6, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();

            System.out.println(pStmt.getObject(6));
            respuesta = Long.parseLong(String.valueOf(pStmt.getObject(6)));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return respuesta;
    }

    @Override
    public GenericoDTO solicitarValidacionSeguimiento(PaInconsistenciaDTO peticion) throws SpddExceptions, SQLException, JsonProcessingException {
        GenericoDTO respuesta = new GenericoDTO();
        ReglaNegocioLsDTO reglaProfesional = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("FUNCION_PROFESIONAL_SDP");
        FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO = sessionFacadeAFS.validarFuncionarioPorEntidadYFuncion(peticion.getCodigoEntidad(), reglaProfesional.getValor());
        if (funcionarioClaveEntidadDTO != null) {
            ArgumentoListaSimpleDTO idLsEstadoIncActiva = sessionFacadeAFS.obtenerArgumentoListaSimplePorConstanteReglaNegocio("PA_INCONSISTENCIA_ACTIVA");
            ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
            Long numeroIncons = contarInconsistenciasAlertasActivas(peticion.getCodigoEntidad(), idLsEstadoIncActiva.getIdArgumento(), peticion.getIdPlanDesarrollo(), Long.valueOf(parametroAnioVigente.getArgumento()));
            if (numeroIncons != null && numeroIncons > 0) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PLAN_ACCION_CON_INCONSISTENCIAS, PaqueteMensajeEnum.MENSAJES, null));

                return respuesta;
            } else {
                if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
                    PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
                    peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
                }
                PaAfsPlanificacionDTO planificacionesSeguimiento = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacionActual());
                if (planificacionesSeguimiento != null) {
                    PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionesSeguimiento.getIdPlanificacion(), peticion.getCodigoEntidad());
                    if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                        entidad.agregarToken(token.substring(6));
                        usuario.agregarToken(token.substring(6));
                        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                        RespuestaApiDTO<UsuariosSeguridadDTO> lista = usuario.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarTodosLosUsuarios?aplicacion=SPDD", new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        });
                        UsuariosSeguridadDTO usuariosSeguridadDTO = lista.getObjetos().stream().filter(p -> p.getCorreoElectronico() != null && p.getCorreoElectronico().equals(funcionarioClaveEntidadDTO.getCorreo())).collect(Collectors.toList()).get(0);
                        ConfiguracionNotificacionDTO configBuzon = sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_SOLICITAR_VALIDACION_SEGUIMIENTO, NHSPDDConstantes.MODULO_PA);
                        EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                        String mensaje = String.format(configBuzon.getMensaje(), entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad());
                        BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
                        LocalDateTime fechaActual = LocalDateTime.now();
                        buzon.setAsunto(configBuzon.getAsunto());
                        buzon.setMensaje(mensaje);
                        buzon.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                        buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                        if (configBuzon.getDiasLimite() != null) {
                            LocalDateTime fechaAlerta = fechaActual.plusDays(configBuzon.getDiasLimite());
                            buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                        }
                        buzon.setCodigoUsuarioDestino(usuariosSeguridadDTO.getUsuario());
                        buzon.setIdConfigNotificacion(configBuzon.getIdConfigNotificacion());
                        buzon.setEstado(0);
                        BuzonNotificacionesDTO buzonNotificacionesDTO = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);

                        if (buzonNotificacionesDTO != null && buzonNotificacionesDTO.getIdNotificacion() != null
                                && !configBuzon.getIdConfigNotificacion().equals(-1L)
                                && configBuzon.getEnviarCorreo().equals(1L)) {
                            asincronoUtil.sendEmail(buzon.getCodigoUsuarioDestino(), buzon.getAsunto(),
                                    buzon.getMensaje());
                        }

                        date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATETIME_SHORT_WITH_DASH);
                        Date fechaSistema = new Date();
                        paAfsPlanValidacionDTO.setFecha(date.format(fechaSistema));
                        paAfsPlanValidacionDTO.setRequiereValidar(1L);
                        respuesta.setRequiereValidar(1L);
                        sessionFacadePA.guardarPaAfsPlanValidacion(paAfsPlanValidacionDTO);
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        //Se cambia mensaje de acuerdo a solicitud
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PLAN_ACCION_SOLICITAR_VALIDACION_SEGUIMIENTO_CON_EXITO, PaqueteMensajeEnum.MENSAJES, null));
                    }
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
                return respuesta;
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ENTIDAD_SIN_PROFESIONAL, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            return respuesta;
        }
    }

    @Override
    public GenericoDTO validarSeguimientoPSDP(PaInconsistenciaDTO peticion) throws SpddExceptions, JsonProcessingException {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getEsPdl() != null && peticion.getEsPdl()) {
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanDesarrollo());
            peticion.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        }
        PaAfsPlanificacionDTO planificacionesSeguimiento = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacionActual());
        if (planificacionesSeguimiento != null) {
            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionesSeguimiento.getIdPlanificacion(), peticion.getCodigoEntidad());
            if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                if (paAfsPlanValidacionDTO.getRequiereValidar() != null && paAfsPlanValidacionDTO.getRequiereValidar().equals(1L)) {
                    SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATETIME_SHORT_WITH_DASH);
                    Date fechaSistema = new Date();
                    paAfsPlanValidacionDTO.setFecha(date.format(fechaSistema));
                    paAfsPlanValidacionDTO.setRequiereValidar(0L);
                    respuesta.setRequiereValidar(0L);
                    paAfsPlanValidacionDTO.setValidado(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                    respuesta.setTieneGestionCrudHabilitada(false);
                    sessionFacadePA.guardarPaAfsPlanValidacion(paAfsPlanValidacionDTO);
                    List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(peticion.getGenericoProyectosInversion().getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
                    List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
                    for (Long idProyInversion : idProyectosInversion) {
                        sessionFacadePA.copiarHistoricoTablasSeguimiento(paAfsPlanValidacionDTO.getIdValidacion(), idProyInversion, peticion.getIdPlanDesarrollo(), peticion.getCodigoEntidad(), peticion.getVigencia());
                    }
//                        appCoreUtil.generarAlertaCambioValidacion(paAfsPlanValidacionDTO);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PLAN_ACCION_VALIDADO_CON_EXITO, PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PLAN_ACCION_DEBE_SOLICITAR_VALIDACION_SEGUIMIENTO, PaqueteMensajeEnum.MENSAJES, null));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Método que realiza la validación de la planificación vigente para saber si está en los tiempos de ingreso al módulo
     *
     * @param peticion petición a analizar
     * @return true si es válido, false si no es válido
     * @throws SpddExceptions excepcion de BD
     */
    private boolean validarFechaPlanAccion(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        boolean esValido = false;
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && genericoDTO.getLstObjectsDTO().size() > 0) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), peticion.getCodigoEntidad());
                if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin.isAfter(zonedDateTime)) {
                        esValido = true;
                    }
                }
            }
        }

        return esValido;
    }

    /**
     * Método que hace la actualización de la inconsistencia de seguimiento
     *
     * @param peticion       datos de la inconsistencia a actualizar
     * @param idNotificacion Notificación relacionada a la inconsistencia
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void actualizarEstadoInconsistencia(PaInconsistenciaDTO peticion, Long idNotificacion) throws SQLException, SpddExceptions {
        if (StringUtils.isNotEmpty(peticion.getJustificacion())) {
            peticion.setJustificacion(peticion.getJustificacion().replaceAll("\r\n", "\n"));
        }
        //se actualiza la inconsistencia
        String execRPC = "{call SP_ACTUALIZA_INCONSISTENCIASEG(?,?,?,?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement pStmt = null;
        Connection conn = null;

        System.out.println("Query a ejecutar: " + execRPC);
        System.out.println("------------------------------ SP_ACTUALIZA_INCONSISTENCIA ------------------------------");
        System.out.println("idInconsistencia : " + peticion.getIdInconsistencia());
        System.out.println("justificacion : " + peticion.getJustificacion());
        System.out.println("estado : " + peticion.getCodigo());

        try {

            if (peticion.getCodigo() == 0 && idNotificacion != null) { //Si es para solicitud de cierre
                if (!peticion.getIdInconsistencia().equals(0L)) {
                    BuzonNotificaInconsistDTO buzonNotificaInconsistDTO = new BuzonNotificaInconsistDTO();
                    buzonNotificaInconsistDTO.setIdInconsistSeg(peticion.getIdInconsistencia());
                    sessionFacadePA.guardarBuzonNotificaInconsist(buzonNotificaInconsistDTO);
                } else {
                    ReglaNegocioLsDTO reglaInconsistenciaActiva = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_INCONSISTENCIA_ACTIVA);
                    List<Long> idsInconsistencias = sessionFacadePA.consultarInconsistenciasSegAActualizar(peticion.getModulo(), peticion.getSubModulo(), peticion.getTipo(), peticion.getBloqueante(), peticion.getConsecutivo(), peticion.getDescripcion(), peticion.getVigencia(), peticion.getCodigoEntidad(), reglaInconsistenciaActiva.getValor());
                    for (Long idInconsistencia : idsInconsistencias) {
                        BuzonNotificaInconsistDTO buzonNotificaInconsistDTO = new BuzonNotificaInconsistDTO();
                        buzonNotificaInconsistDTO.setIdInconsistSeg(idInconsistencia);
                        buzonNotificaInconsistDTO.setIdBuzonNotifica(idNotificacion);
                        sessionFacadePA.guardarBuzonNotificaInconsist(buzonNotificaInconsistDTO);
                    }
                }
            }

            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareCall(execRPC);
            pStmt.setLong(1, peticion.getIdInconsistencia());
            pStmt.setString(2, peticion.getJustificacion());
            pStmt.setString(3, peticion.getModulo());
            pStmt.setString(4, peticion.getSubModulo());
            pStmt.setLong(5, peticion.getTipo());
            pStmt.setLong(6, peticion.getBloqueante());
            pStmt.setLong(7, peticion.getConsecutivo());
            pStmt.setString(8, peticion.getDescripcion());
            pStmt.setLong(9, peticion.getVigencia());
            pStmt.setString(10, peticion.getCodigoEntidad());
            pStmt.setInt(11, peticion.getCodigo());
            pStmt.setString(12, peticion.getRolUsuario());
            pStmt.registerOutParameter(13, oracle.jdbc.OracleTypes.VARCHAR);
            pStmt.execute();


            System.out.println(pStmt.getObject(13));
            System.out.println("----------------------------------------------------------------------------------------");
            pStmt.close();
            conn.close();
        } catch (SQLException | SpddExceptions ex) {
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }

    }

    /**
     * Metodo que permite contar Inconsistencias Alertas Activas
     *
     * @param codigoEntidad String que contiene el codigo de Entidad para filtrar la consulta
     * @param idEstado      String que contiene el id de Estado para filtrar la consulta
     * @param pddId         String que contiene el pdd Id para filtrar la consulta
     * @param vigencia      String que contiene la vigencia para filtrar la consulta
     * @return Long que contiene el conteo de las inconcistencias
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    private Long contarInconsistenciasAlertasActivas(String codigoEntidad, Long idEstado, Long pddId, Long vigencia) throws SQLException {
        StringBuilder execRPC = new StringBuilder();
        execRPC.append(" SELECT COUNT(*) AS NUMERO_INCONSISTENCIAS FROM SPDD_PA_SEG_INCONSISTENCIA inc ");
        execRPC.append(" LEFT JOIN SPDD_BP_PROYECTO_INVERSION proy ON proy.ID_PROY_INVERSION  = inc.ID_PROY_INVERSION  ");
        execRPC.append(" WHERE inc.CODIGO_ENTIDAD = ? AND inc.ID_LS_ESTADO = ? AND (inc.ID_PDD= ? OR proy.ID_PLAN_DESARROLLO = ?) AND inc.VIGENCIA = ? ");

        ResultSet rset = null;
        PreparedStatement pStmt = null;
        Long respuesta = null;
        Connection conn = null;

        try {
            conn = reportesComponent.conexionBD().getConnection();
            pStmt = conn.prepareStatement(execRPC.toString());
            pStmt.setString(1, codigoEntidad);
            pStmt.setLong(2, idEstado);
            pStmt.setLong(3, pddId);
            pStmt.setLong(4, pddId);
            pStmt.setLong(5, vigencia);
            rset = pStmt.executeQuery();

            while (rset.next()) {
                respuesta = rset.getLong("NUMERO_INCONSISTENCIAS");
            }
            rset.close();
            pStmt.close();
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("-- error --" + ex.getMessage());
            throw ex;
        } finally {
            if (pStmt != null) {
                pStmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }

        return respuesta;

    }


}
