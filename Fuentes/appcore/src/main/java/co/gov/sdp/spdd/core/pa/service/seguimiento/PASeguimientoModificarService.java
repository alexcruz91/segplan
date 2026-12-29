package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Seguimiento. Permite que el controlador pueda utilizar los
 * servicios de Modificar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
@Service
public class PASeguimientoModificarService extends TipoReferenciaConversion implements IPASeguimientoModificarService {

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    AuditoriaUtil auditoria;


    @Autowired
    ObjectMapper objectMapper;

    @Override
    public PaActUbiSegMagDTO modificarPaActUbiSegMag(PaActUbiSegMagDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiSegMagDTO respuesta = new PaActUbiSegMagDTO();

        ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS
                .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

        Long yearFinanciacionAux = Long.parseLong(parametroAnioVigenteSistema.getArgumento().trim());

        GenericoDTO genericoDTO = sessionFacadePA.obtenerDesagregacionSeguimientoPorIdUbicacionYPorVigenciaOrigen(
                peticion.getIdPaUbicacion(), yearFinanciacionAux);
        List<PaActUbiDesagregacSegDTO> listaPrograciones = objectMapper.convertValue(genericoDTO.getLstObjectsDTO(),
                typeReferenceListPaActUbiDesagregacSegDTO);

        PaActUbiSegMagVigDTO paActUbiSegMagVigDTOModificado = new PaActUbiSegMagVigDTO();

        ReglaNegocioLsDTO reglaCreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CRECI);
        ReglaNegocioLsDTO reglaDecreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_DECRE);
        ReglaNegocioLsDTO reglaSuma = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA);
        ReglaNegocioLsDTO reglaConstante = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CONST);

        PaActUbicacionDTO ubicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());

        if (peticion.getIdUbiSeg() != null && peticion.getIdPlanificacion() != null && peticion.getIdPaUbicacion() != null) {
            if (!noTieneCamposDiligenciadosSeguimientoUbicacion(peticion)) {
                PaActUbiSegMagDTO paActUbiSegMagDTOOriginal = sessionFacadePA.consultarPaActUbiSegMagPorId(peticion.getIdUbiSeg());

                if (paActUbiSegMagDTOOriginal != null && paActUbiSegMagDTOOriginal.getIdUbiSeg() != null) {
                    if (Boolean.TRUE.equals(peticion.getEsRegistrardeAlcaldia())) {
                        if (peticion.getMagnitudContString() != null && !peticion.getMagnitudContString().equals("")) {
                            peticion.setMagnitudCont(new BigDecimal(peticion.getMagnitudContString().contains(",") ? peticion.getMagnitudContString().split(",")[0] : peticion.getMagnitudContString()));
                        }

                        if (peticion.getComprimisoString() != null && !peticion.getComprimisoString().equals("")) {
                            BigDecimal compromiso = new BigDecimal(peticion.getComprimisoString().contains(",") ? peticion.getComprimisoString().split(",")[0] : peticion.getComprimisoString());
                            for (PaActUbiDesagregacSegDTO programacion : listaPrograciones) {
                                if (programacion.getVigencia().equals(yearFinanciacionAux) && programacion.getRecursos() != null
                                        && compromiso.compareTo(programacion.getRecursos()) > 0) {
                                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                            NHSPDDConstantes.MENSAJE_RECURSOS_PROGRAMADOS_MENORES_COMPROMISOS_AL, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(),
                                            null);
                                    return respuesta;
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

                    String stringMagnitudEntConcatenadas = StringUtils.isNotEmpty(peticion.getMagnitudEntConcatenadas()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getMagnitudEntConcatenadas(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                    String[] arregloMagnitudEnt = stringMagnitudEntConcatenadas != null ? stringMagnitudEntConcatenadas.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;

                    // Campos concatenados para PaActUbiSegMagVigDTO de entidades
                    String stringMagnitudContConcatandas = peticion.getMagnitudContConcatenadas() != null && !"".equals(peticion.getMagnitudContConcatenadas()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getMagnitudContConcatenadas(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                    String[] arregloMagnitudCont = stringMagnitudContConcatandas != null ? stringMagnitudContConcatandas.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;

                    String stringRecursosConcatenados = peticion.getRecursosConcatenados() != null && !"".equals(peticion.getRecursosConcatenados()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getRecursosConcatenados(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                    String[] arregloRecursos = stringRecursosConcatenados != null ? stringRecursosConcatenados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;

                    String stringGirosConcatenados = peticion.getGirosConcatados() != null && !"".equals(peticion.getGirosConcatados()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getGirosConcatados(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                    String[] arregloGiros = stringGirosConcatenados != null ? stringGirosConcatenados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;

                    // Campos concatenados para PaActUbiSegMagVigDTO de alcaldias
                    String stringIidLsCondicionConcatados = peticion.getIdLsCondicionConcatados() != null && !"".equals(peticion.getIdLsCondicionConcatados()) ? appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getIdLsCondicionConcatados(), NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;
                    String[] arregloIdLsCondicion = stringIidLsCondicionConcatados != null ? stringIidLsCondicionConcatados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA) : null;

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
                                    if (programacion.getVigencia().equals(Long.valueOf(arregloVigencias[i])) && arregloRecursos != null) {
                                        BigDecimal recursosAux = StringUtils.isNotEmpty(arregloRecursos[i]) && !arregloRecursos[i].equals("-1") ? new BigDecimal(arregloRecursos[i].replace("$", "").replace(",", "")) : null;
                                        if (recursosAux != null && programacion.getRecursos() != null && recursosAux != null && programacion.getRecursos() != null) {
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


                    if (peticion.getMagnitudCont() != null && peticion.getMagnitudContString() != null && !peticion.getMagnitudContString().equals("")) {
                        String[] magnitudSinDecimal = peticion.getMagnitudContString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        peticion.setMagnitudCont(new BigDecimal(magnitudSinDecimal[0].replace(",", "")));
                    } else {
                        peticion.setMagnitudCont(null);
                    }

                    if (peticion.getCompromiso() != null && peticion.getComprimisoString() != null && !peticion.getComprimisoString().equals("")) {
                        String[] compromisoSinDecimal = peticion.getComprimisoString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        peticion.setCompromiso(new BigDecimal(compromisoSinDecimal[0].replace(",", "")));
                    } else {
                        peticion.setCompromiso(null);
                    }

                    if (peticion.getGiros() != null && peticion.getGiroString() != null && !peticion.getGiroString().equals("")) {
                        String[] girosSinDecimal = peticion.getGiroString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                        peticion.setGiros(new BigDecimal(girosSinDecimal[0].replace(",", "'")));
                    } else {
                        peticion.setGiros(null);
                    }

                   if(!peticion.isEsAfs() && peticion.getEsRegistrardeAlcaldia() != null && !peticion.getEsRegistrardeAlcaldia() &&
                           (ubicacionDTO.getIdLsTipoAnua().equals(reglaCreciente.getValor()) || ubicacionDTO.getIdLsTipoAnua().equals(reglaDecreciente.getValor())
                            || ubicacionDTO.getIdLsTipoAnua().equals(reglaSuma.getValor()) || ubicacionDTO.getIdLsTipoAnua().equals(reglaConstante.getValor()))){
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

                    PaActUbiSegMagDTO paActUbiSegMagDTOPeticion = new PaActUbiSegMagDTO(peticion.getIdUbiSeg(), peticion.getIdPaUbicacion(), peticion.getObservacion(), peticion.getMagnitudCont(), peticion.getCompromiso(), peticion.getGiros(), yearFinanciacionAux, peticion.getIdPlanificacion());

                    respuesta = sessionFacadePA.modificarPaActUbiSegMag(paActUbiSegMagDTOPeticion);

                    if (respuesta != null && respuesta.getIdUbiSeg() != null) {


                        for (int i = 0; i < arregloVigencias.length; i++) {
                            if (StringUtils.isNotEmpty(arregloVigencias[i]) && !arregloVigencias[i].equals("-1")) {
                                Long vigenciaAux = new Long(arregloVigencias[i]);
                                BigDecimal magnitudEntAux;
                                BigDecimal magnitudContAux;
                                BigDecimal recursosAux;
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
                                // recursosAux
                                if (arregloRecursos != null && StringUtils.isNotEmpty(arregloRecursos[i]) && !arregloRecursos[i].equals("-1")) {
                                    if (arregloRecursos[i].contains(NHSPDDConstantes.CARACTER_PUNTOYCOMA)) {
                                        recursosAux = new BigDecimal(arregloRecursos[i].split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)[0]);
                                    } else {
                                        recursosAux = new BigDecimal(arregloRecursos[i].replace(",", "").replace("$", ""));
                                    }
                                } else {
                                    recursosAux = null;
                                }

                                // girosAux
                                if (arregloGiros != null && StringUtils.isNotEmpty(arregloGiros[i]) && !arregloGiros[i].equals("-1")) {
                                    if (arregloGiros[i].contains(NHSPDDConstantes.CARACTER_PUNTOYCOMA)) {
                                        girosAux = new BigDecimal(arregloGiros[i].split(NHSPDDConstantes.CARACTER_PUNTOYCOMA)[0]);
                                    } else {
                                        girosAux = new BigDecimal(arregloGiros[i].replace(",", "").replace("$", ""));
                                    }
                                } else {
                                    girosAux = null;
                                }

                                Long idLsCondicionAux = arregloIdLsCondicion != null && StringUtils.isNotEmpty(arregloIdLsCondicion[i]) && !arregloIdLsCondicion[i].equals("-1") ? new Long(arregloIdLsCondicion[i]) : null;

                                PaActUbiSegMagVigDTO paActUbiSegMagVigDTOOriginal = sessionFacadePA.consultarPaActUbiSegMagVigPorIdUbiSegYVigencia(respuesta.getIdUbiSeg(), vigenciaAux);

                                if (paActUbiSegMagVigDTOOriginal != null && paActUbiSegMagVigDTOOriginal.getIdSegMagVig() != null) {
                                    PaActUbiSegMagVigDTO paActUbiSegMagVigDTOPeticion = new PaActUbiSegMagVigDTO(paActUbiSegMagVigDTOOriginal.getIdSegMagVig(), vigenciaAux, magnitudContAux, magnitudEntAux, recursosAux, girosAux, idLsCondicionAux, respuesta.getIdUbiSeg());

                                    PaActUbiSegMagVigDTO paActUbiSegMagVigDTORespuesta = sessionFacadePA.modificarPaActUbiSegMagVig(paActUbiSegMagVigDTOPeticion);

                                    paActUbiSegMagVigDTOModificado = sessionFacadePA.consultarPaActUbiSegMagVigPorIdUbiSegYVigencia(respuesta.getIdUbiSeg(), vigenciaAux);

                                    if (paActUbiSegMagVigDTORespuesta.getIdSegMagVig() != null) {
                                        //Auditoria PaActUbiSegMagVigDTO
                                        //3 Mayo
                                        auditoria.crearAuditoria(paActUbiSegMagVigDTOOriginal.toString(), auditoria.obtenerDiferencias(paActUbiSegMagVigDTOOriginal, paActUbiSegMagVigDTOModificado), NHSPDDConstantes.TRANSACCION_CREAR_PA,
                                                NHSPDDConstantes.EVENT_PA_MODIFICAR_PA_ACT_UBI_SEG_MAG_VIG);
                                    }
                                } else {
                                    PaActUbiSegMagVigDTO paActUbiSegMagVigDTOPeticion = new PaActUbiSegMagVigDTO(null, vigenciaAux,
                                            magnitudContAux, magnitudEntAux, recursosAux, girosAux, idLsCondicionAux,
                                            respuesta.getIdUbiSeg());

                                    PaActUbiSegMagVigDTO paActUbiSegMagVigDTORespuesta = sessionFacadePA
                                            .registrarPaActUbiSegMagVig(paActUbiSegMagVigDTOPeticion);
                                    if (paActUbiSegMagVigDTORespuesta.getIdSegMagVig() != null) {
                                        // Auditoria PaActUbiSegMagVigDTO
                                        //3 Mayo
                                        auditoria.crearAuditoria(paActUbiSegMagVigDTORespuesta.toString(), "",
                                                NHSPDDConstantes.TRANSACCION_CREAR_PA,
                                                NHSPDDConstantes.EVENTO_PA_CREAR_PA_ACT_UBI_SEG_MAG_VIG);
                                    }
                                }
                            }
                        }

                        // Auditoria de PaActUbiSegMagDTO
                        //3 Mayo
                        auditoria.crearAuditoria(paActUbiSegMagDTOOriginal.toString(), auditoria.obtenerDiferencias(paActUbiSegMagDTOOriginal, respuesta), NHSPDDConstantes.TRANSACCION_CREAR_BP,
                                NHSPDDConstantes.EVENT_PA_MODIFICAR_PA_ACT_UBI_SEG_MAG);

                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PAACTUBISEGMAGVIG_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);
                    } else {
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);
                    }
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.ERRORES,
                            peticion.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_MODIFICAR_PAACTUBISEGMAGVIG_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);
            }

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                    peticion.getLenguaje(), null);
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

    @Override
    public PaCrpActividadSegDTO editarPaCrpActividadSeg(PaCrpActividadSegDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        boolean fechaValida = validarFechaPlanAccion(proyecto.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), proyecto.getCodigoEntidad());
        if (fechaValida) {
            PaCrpActividadSegDTO respuesta = sessionFacadePA.obtenerPaCrpActividadSegPorIdCrpSegIdActividad(peticion.getIdCrp(), peticion.getIdPaActividad());
            PaCrpActividadSegDTO auxAuditoria = SerializationUtils.clone(respuesta);
            PaCrpActividadSegDTO modificado = new PaCrpActividadSegDTO();
            if (respuesta.getIdCrpSeg() != null) {
                respuesta.setCompromisos(peticion.getCompromisos());
                respuesta.setGiros(peticion.getGiros());
                respuesta = sessionFacadePA.registrarPaCrpActividadSeg(respuesta);
                modificado = SerializationUtils.clone(respuesta);
                if (respuesta.getIdCrpSeg() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    // 3 Mayo
                    auditoria.crearAuditoria(auxAuditoria.toString(), auditoria.obtenerDiferencias(auxAuditoria, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                            NHSPDDConstantes.EVENTO_PA_MODIFICAR_PA_CRP_ACTIVIDAD_SEG);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

            return respuesta;
        } else {
            PaCrpActividadSegDTO respuesta = new PaCrpActividadSegDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

    }

    @Override
    public PaActUbiSegPobDTO editarPaActUbiSegPob(PaActUbiSegPobDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaActUbiSegPobDTO aux = sessionFacadePA.consultarPaActUbiSegPobPorId(peticion.getIdSegPob());
        PaActUbiSegPobDTO respuesta = new PaActUbiSegPobDTO();
        PaActUbiSegPobDTO modificado = new PaActUbiSegPobDTO();
        if (aux.getIdSegPob() != null) {
            respuesta = sessionFacadePA.registrarPaActUbiSegPob(peticion);
            modificado = SerializationUtils.clone(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(aux.toString(), auditoria.obtenerDiferencias(aux, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                    NHSPDDConstantes.EVENTO_PA_MODIFICAR_ACT_UBI_SEG_POB);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaIndSeguimientoDTO modificarPaIndSeguimiento(PaIndSeguimientoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaIndSeguimientoDTO aux = sessionFacadePA.obtenerPaIndSeguimientoPorId(peticion.getIdSegInd());
        PaIndSeguimientoDTO respuesta = new PaIndSeguimientoDTO();
        PaIndSeguimientoDTO modificado = new PaIndSeguimientoDTO();
        if (aux.getIdSegInd() != null) {
            respuesta = sessionFacadePA.guardarPaIndSeguimiento(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(aux.toString(), auditoria.obtenerDiferencias(aux, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                    NHSPDDConstantes.EVENTO_PA_MODIFICAR_IND_SEGUIMIENTO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaActUbiSegCondDTO editarPaActUbiSegCond(PaActUbiSegCondDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaActUbiSegCondDTO aux = sessionFacadePA.consultarPaActUbiSegCondPorId(peticion.getIdSegCond());
        PaActUbiSegCondDTO respuesta = new PaActUbiSegCondDTO();
        PaActUbiSegCondDTO modificado = new PaActUbiSegCondDTO();
        if (aux.getIdSegCond() != null) {
            PaActUbiSegPobDTO poblacionAtendida = sessionFacadePA.consultarPaActUbiSegPobPorId(peticion.getIdSegPob());
            if (poblacionAtendida.getCantidad() < peticion.getCantidad()) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_MAYOR_ATENDIDA, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }
            respuesta = sessionFacadePA.guardarPaActUbisegCond(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(aux.toString(), auditoria.obtenerDiferencias(aux, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                    NHSPDDConstantes.EVENTO_PA_MODIFICAR_IND_SEGUIMIENTO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaIndicadorDTO modificarPaIndicadorSeguimiento(PaIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        boolean fechaValida = validarFechaPlanAccion(peticion.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), peticion.getCodigoEntidad());
        if (fechaValida) {
            PaIndicadorDTO respuesta = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            PaIndicadorDTO peticionOriginal = SerializationUtils.clone(respuesta);

            GenericoDTO listaPaIndSeguimientoGenerica = sessionFacadePA
                    .obtenerTodosPaIndSeguimientoPorIdPaIndicador(peticion.getIdPaIndicador());
            List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper
                    .convertValue(listaPaIndSeguimientoGenerica.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

            if (!listaPaIndSeguimiento.isEmpty()) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_PA_INDICADOR_INCORRECTAMENTE_CON_SEGUIMIENTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }
            if (respuesta.getIdPaIndicador() != null) {
                respuesta.setMagnitud(peticion.getMagnitud());
                if (peticion.getIdLsTipoAnualiza() != null) {
                    respuesta.setIdLsTipoAnualiza(peticion.getIdLsTipoAnualiza());
                    if (peticion.getIdLsEstadoPa() != null) {
                        respuesta.setIdLsEstadoPa(peticion.getIdLsEstadoPa());
                    }
                }
                if (peticion.getYearLB() != null) {
                    respuesta.setYearLB(peticion.getYearLB());
                }

                GenericoDTO listaPaIndicadorAnualizaGenerica = sessionFacadePA
                        .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                List<PaIndicadorAnualizaDTO> listaPaIndicadorAnualiza = objectMapper.convertValue(
                        listaPaIndicadorAnualizaGenerica.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                boolean auxMensajeAnualizacion = true;
                if (!listaPaIndicadorAnualiza.isEmpty())
                    auxMensajeAnualizacion = false;

                respuesta = sessionFacadePA.guardarPaIndicador(respuesta);
                if (respuesta.getIdPaIndicador() != null) {
                    if (auxMensajeAnualizacion)
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    else
                        respuesta.setCodigoRespuesta(201);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_INDICADOR_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    PaIndicadorDTO peticionModificada = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());

                    //3 Mayo
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_INDICADOR);

                } else {
                    respuesta = new PaIndicadorDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta = new PaIndicadorDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            return respuesta;
        } else {
            PaIndicadorDTO respuesta = new PaIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }


    }

    /**
     * Funcion que permite validar la Fecha Plan Accion
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param idTipoPlanAccion String que contiene el id del Tipo Plan de Accion para filtrar la consulta
     * @param codigoEntidad    String que contiene el codigo de Entidad para filtrar la consulta
     * @return un boleano que contiene un false o true dependiento la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarFechaPlanAccion(Long idPlanDesarrollo, String idTipoPlanAccion, String codigoEntidad) throws SpddExceptions {
        boolean esValido = false;
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(idTipoPlanAccion);
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPlanDesarrollo, tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidad);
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

}
