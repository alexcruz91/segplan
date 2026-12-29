package co.gov.sdp.spdd.core.pa.service.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de reprogramacion. Permite que el controlador pueda utilizar los
 * servicios de registrar
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */
@Service
public class PaReprogramacionRegistrarService extends TipoReferenciaConversion
        implements IPAReprogramacionRegistrarService {

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    HttpServletRequest request;

    @Override
    public GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {

            PaIndicadorDTO paIndicador = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            ArgumentoListaSimpleDTO argumento = sessionFacadeAFS
                    .consultarArgumentoListaSimplePorId(paIndicador.getIdLsTipoAnualiza());
            ArgumentoListaSimpleDTO decreciente = sessionFacadeAFS
                    .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_DECRE");
            ArgumentoListaSimpleDTO creciente = sessionFacadeAFS
                    .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_CRECI");
            ArgumentoListaSimpleDTO constante = sessionFacadeAFS
                    .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_CONST");
            ArgumentoListaSimpleDTO suma = sessionFacadeAFS
                    .obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_SUMA");

            PaIndicadorAnualizaDTO aux = new PaIndicadorAnualizaDTO();
            List<BigDecimal> magnitudes = new ArrayList<>();

            boolean magnitud1 = false;
            boolean magnitud2 = false;
            boolean magnitud3 = false;
            boolean magnitud4 = false;
            boolean magnitud5 = false;

            boolean esEditar = false;

            GenericoDTO genericoIndicadorAnualiza = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
            List<PaIndicadorAnualizaDTO> indicadorAnualizaDTOS = objectMapper.convertValue(genericoIndicadorAnualiza.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
            List<Long> idsAnualizacionSeguimiento = new ArrayList<>();
            List<String> magnitudesNoModificarSeguimiento = new ArrayList<>();
            if (indicadorAnualizaDTOS != null && !indicadorAnualizaDTOS.isEmpty()) {
                esEditar = true;
                for (PaIndicadorAnualizaDTO anualizacion : indicadorAnualizaDTOS) {
                    if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null
                            && peticion.getVigencia1().equals(anualizacion.getVigencia())
                            && peticion.getMagnitud1().compareTo(anualizacion.getMagnitud()) != 0) {
                        List<PaIndSeguimientoDTO> seguimiento = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(), peticion.getVigencia1());
                        if (seguimiento != null && !seguimiento.isEmpty()) {
                            validarModificarIndicadorSeguimiento(
                                    seguimiento, anualizacion.getIdAnualizaInd(), paIndicador,
                                    idsAnualizacionSeguimiento, magnitudesNoModificarSeguimiento,
                                    "vigencia1;" + peticion.getMagnitud1(), decreciente.getIdArgumento());
                        }
                    } else if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null
                            && peticion.getVigencia2().equals(anualizacion.getVigencia())
                            && peticion.getMagnitud2().compareTo(anualizacion.getMagnitud()) != 0) {
                        List<PaIndSeguimientoDTO> seguimiento = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(), peticion.getVigencia2());
                        if (seguimiento != null && !seguimiento.isEmpty()) {
                            validarModificarIndicadorSeguimiento(
                                    seguimiento, anualizacion.getIdAnualizaInd(), paIndicador,
                                    idsAnualizacionSeguimiento, magnitudesNoModificarSeguimiento,
                                    "vigencia2;" + peticion.getMagnitud2(), decreciente.getIdArgumento());
                        }
                    } else if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null
                            && peticion.getVigencia3().equals(anualizacion.getVigencia())
                            && peticion.getMagnitud3().compareTo(anualizacion.getMagnitud()) != 0) {
                        List<PaIndSeguimientoDTO> seguimiento = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(), peticion.getVigencia3());
                        if (seguimiento != null && !seguimiento.isEmpty()) {
                            validarModificarIndicadorSeguimiento(
                                    seguimiento, anualizacion.getIdAnualizaInd(), paIndicador,
                                    idsAnualizacionSeguimiento, magnitudesNoModificarSeguimiento,
                                    "vigencia3;" + peticion.getMagnitud3(), decreciente.getIdArgumento());
                        }
                    } else if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null
                            && peticion.getVigencia4().equals(anualizacion.getVigencia())
                            && peticion.getMagnitud4().compareTo(anualizacion.getMagnitud()) != 0) {
                        List<PaIndSeguimientoDTO> seguimiento = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(), peticion.getVigencia4());
                        if (seguimiento != null && !seguimiento.isEmpty()) {
                            validarModificarIndicadorSeguimiento(
                                    seguimiento, anualizacion.getIdAnualizaInd(), paIndicador,
                                    idsAnualizacionSeguimiento, magnitudesNoModificarSeguimiento,
                                    "vigencia4;" + peticion.getMagnitud4(), decreciente.getIdArgumento());
                        }
                    } else if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null
                            && peticion.getVigencia5().equals(anualizacion.getVigencia())
                            && peticion.getMagnitud5().compareTo(anualizacion.getMagnitud()) != 0) {
                        List<PaIndSeguimientoDTO> seguimiento = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(peticion.getIdPaIndicador(), peticion.getVigencia5());
                        if (seguimiento != null && !seguimiento.isEmpty()) {
                            validarModificarIndicadorSeguimiento(
                                    seguimiento, anualizacion.getIdAnualizaInd(), paIndicador,
                                    idsAnualizacionSeguimiento, magnitudesNoModificarSeguimiento,
                                    "vigencia5;" + peticion.getMagnitud5(), decreciente.getIdArgumento());
                        }
                    }
                }
                indicadorAnualizaDTOS.forEach(indicadorAnualizaDTO -> {
                    try {
                        if (!idsAnualizacionSeguimiento.contains(indicadorAnualizaDTO.getIdAnualizaInd())) {
                            sessionFacadePA.eliminarPaIndicadorAnualiza(indicadorAnualizaDTO.getIdAnualizaInd());
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
            }

            if (peticion.getMagnitud1() != null && peticion.getVigencia1() != null && !magnitudesNoModificarSeguimiento.contains("vigencia1")) {
                magnitudes.add(peticion.getMagnitud1());
                peticion.setMagnitud(peticion.getMagnitud1());
                peticion.setVigencia(peticion.getVigencia1());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud1 = true;
            }
            if (peticion.getMagnitud2() != null && peticion.getVigencia2() != null && !magnitudesNoModificarSeguimiento.contains("vigencia2")) {
                magnitudes.add(peticion.getMagnitud2());
                peticion.setMagnitud(peticion.getMagnitud2());
                peticion.setVigencia(peticion.getVigencia2());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud2 = true;
            }
            if (peticion.getMagnitud3() != null && peticion.getVigencia3() != null && !magnitudesNoModificarSeguimiento.contains("vigencia3")) {
                magnitudes.add(peticion.getMagnitud3());
                peticion.setMagnitud(peticion.getMagnitud3());
                peticion.setVigencia(peticion.getVigencia3());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud3 = true;
            }
            if (peticion.getMagnitud4() != null && peticion.getVigencia4() != null && !magnitudesNoModificarSeguimiento.contains("vigencia4")) {
                magnitudes.add(peticion.getMagnitud4());
                peticion.setMagnitud(peticion.getMagnitud4());
                peticion.setVigencia(peticion.getVigencia4());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud4 = true;
            }
            if (peticion.getMagnitud5() != null && peticion.getVigencia5() != null && !magnitudesNoModificarSeguimiento.contains("vigencia5")) {
                magnitudes.add(peticion.getMagnitud5());
                peticion.setMagnitud(peticion.getMagnitud5());
                peticion.setVigencia(peticion.getVigencia5());
                aux = sessionFacadePA.guardarPaIndicadorAnualiza(peticion);
                magnitud5 = true;
            }
            boolean esConsecutivo = ((magnitud1 && magnitud2) || (magnitud2 && magnitud3)
                    || (magnitud3 && magnitud4) || (magnitud4 && magnitud5));
            GenericoDTO respuesta = new GenericoDTO();

            BigDecimal auxSuma = new BigDecimal("0");
            boolean auxValidador = true;

            if (argumento.getIdArgumento().equals(decreciente.getIdArgumento())) {
                // el tipo de anualización es decreciente
                if (magnitudes.size() < 2) {
                    auxValidador = false;
                } else {
                    for (int i = 1; i < magnitudes.size(); i++) {
                        if (magnitudes.get(i).compareTo(new BigDecimal("0")) == 0
                                && magnitudes.get(i - 1).compareTo(new BigDecimal("0")) == 0) {
                            auxValidador = false;
                        } else if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) <= 0) {
                            auxSuma = magnitudes.get(i);
                        } else if (magnitudes.get(i - 1).compareTo(new BigDecimal("0")) == 0 && magnitudes.get(i).compareTo(auxSuma) > 0) {
                            auxValidador = false;
                        }
                    }
                    if (magnitudes.get(magnitudes.size() - 1).compareTo(paIndicador.getMagnitud()) != 0) {
                        auxValidador = false;
                    }
                }
            } else if (argumento.getIdArgumento().equals(creciente.getIdArgumento())) {
                // el tipo de anualización es creciente
                if (magnitudes.size() < 2) {
                    auxValidador = false;
                } else {
                    for (int i = 1; i < magnitudes.size(); i++) {
                        if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) < 0)
                            auxValidador = false;
                    }
                    if (magnitudes.get(magnitudes.size() - 1).compareTo(magnitudes.get(0)) < 0)
                        auxValidador = false;
                    if (magnitudes.get(magnitudes.size() - 1).compareTo(paIndicador.getMagnitud()) != 0)
                        auxValidador = false;
                }
            } else if (argumento.getIdArgumento().equals(constante.getIdArgumento())) {
                // el tipo de anualización es constante"
                auxSuma = magnitudes.get(0);
                for (int i = 1; i < magnitudes.size(); i++) {
                    if (i == 1) {
                        if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) >= 0)
                            auxSuma = magnitudes.get(i);
                        else
                            auxValidador = false;
                    } else {
                        if (magnitudes.get(i).compareTo(magnitudes.get(i - 1)) == 0)
                            auxSuma = magnitudes.get(i);
                        else
                            auxValidador = false;
                    }
                }
                if (!auxSuma.equals(paIndicador.getMagnitud()))
                    auxValidador = false;
            } else if (argumento.getIdArgumento().equals(suma.getIdArgumento())) {
                // el tipo de anualización es suma
                for (BigDecimal bigDecimal : magnitudes)
                    auxSuma = auxSuma.add(bigDecimal);
                if (auxSuma.compareTo(paIndicador.getMagnitud()) != 0)
                    auxValidador = false;
            }

            if (aux.getIdAnualizaInd() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                if (!esConsecutivo &&
                        (argumento.getIdArgumento().equals(decreciente.getIdArgumento())
                                || argumento.getIdArgumento().equals(creciente.getIdArgumento())))
                    respuesta.setCodigoRespuesta(201);
                else if (auxValidador) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                } else
                    respuesta.setCodigoRespuesta(201);
                if (esEditar) {
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_INDICADOR_ANUALIZA_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    if (!magnitudesNoModificarSeguimiento.isEmpty()) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    }
                } else {
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_INDICADOR_ANUALIZA_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
                //3 Mayo
                auditoria.crearAuditoria(aux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                        NHSPDDConstantes.EVENTO_PA_CREAR_INDICADOR_ANUALIZA);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            respuesta.setLstObjectsDTO(new ArrayList<>());

            return respuesta;
        } else {
            GenericoDTO respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }


    }

    /**
     * Valida si cumple con las condiciones para modificar una anualizacion de indicador que tiene seguimiento
     *
     * @param seguimiento                      seguimientos a evalular
     * @param idAnualizaInd                    anualización a evaluar
     * @param paIndicador                      indicador PA a evaluar su tipologia
     * @param idsAnualizacionSeguimiento       Lista destino para ignorar edicion en metodo padre
     * @param magnitudesNoModificarSeguimiento lista destino para ignorar edicion en metodo padre
     * @param nombreVigenciaMagnitud           nombre vigencia a insertar si no cumple la validacion concatenada
     *                                         con la magnitud
     * @param idLsDecreciente                  Id lista simple decreciente
     */
    private void validarModificarIndicadorSeguimiento(
            List<PaIndSeguimientoDTO> seguimiento, Long idAnualizaInd, PaIndicadorDTO paIndicador,
            List<Long> idsAnualizacionSeguimiento, List<String> magnitudesNoModificarSeguimiento,
            String nombreVigenciaMagnitud, Long idLsDecreciente) {
        String[] vigenciaMagnitud = nombreVigenciaMagnitud.split(";");
        PaIndSeguimientoDTO ultimoSeguimiento = seguimiento.get(0);
        BigDecimal magnitud = new BigDecimal(vigenciaMagnitud[1]);
        if (paIndicador.getIdLsTipoAnualiza().equals(idLsDecreciente)
                && magnitud.compareTo(ultimoSeguimiento.getMagnitud()) > 0) {
            idsAnualizacionSeguimiento.add(idAnualizaInd);
            magnitudesNoModificarSeguimiento.add(vigenciaMagnitud[0]);
        } else if (magnitud.compareTo(ultimoSeguimiento.getMagnitud()) < 0) {
            idsAnualizacionSeguimiento.add(idAnualizaInd);
            magnitudesNoModificarSeguimiento.add(vigenciaMagnitud[0]);
        }

    }

    @Override
    public GenericoDTO copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(PaIndicadorDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (peticion.getIdPlanDesarrollo() != null && peticion.getCodigoEntidad() != null
                && peticion.getVigencia() != null && peticion.getCodigoUsuario() != null
                && !"".equals(peticion.getCodigoUsuario())) {
            ParametroGeneralDTO parametroAnioVigenteSistema = sessionFacadeAFS
                    .consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

            if (parametroAnioVigenteSistema.getArgumento().equalsIgnoreCase(peticion.getVigencia().toString())) {
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                usuario.agregarToken(token.substring(6));

                RespuestaApiDTO<UsuariosSeguridadDTO> usuarios = usuario.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/usuarios/consultarUsuarioPorNombreUsuario/"
                                + peticion.getCodigoUsuario(),
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        });

                String codigoEntidadDelUsuario = usuarios.getObjetos().get(0).getSegEntidad().getCodigoDistrital();

                EntidadDTO entidadDelUsuario = sessionFacadeAFS.consultarEntidad(codigoEntidadDelUsuario);

                if (entidadDelUsuario != null && entidadDelUsuario.getCodigoEntidad() != null) {
                    if (entidadDelUsuario.getIdLsClasificacion() != null) {
                        ReglaNegocioLsDTO reglaNegocioEntidadClasificacionAL = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

                        PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
                        peticionMpIndicadorEntidadDTO.setCodigoEntidad(peticion.getCodigoEntidad());

                        /*
                         * Valido si la clasificacion de la entidad del usuario es AL o Entidad para
                         * saber si filtro por el plan de desarrollo distrital o plan local Tener en
                         * cuenta que en la peticion envian el identificador del plan de desarrollo o
                         * plan local por el mismo campo, el cual es peticion.idPlanDesarrollo
                         */
                        if (entidadDelUsuario.getIdLsClasificacion()
                                .equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                            peticionMpIndicadorEntidadDTO.setIdPlanLocal(peticion.getIdPlanDesarrollo());
                        } else {
                            peticionMpIndicadorEntidadDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
                        }

                        GenericoDTO genericoMpIndicadorEntidad = sessionFacadeIP
                                .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);
                        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                                genericoMpIndicadorEntidad.getLstObjectsDTO(),
                                typeReferenceListaPddMpIndicadorEntidadDTO);

                        ReglaNegocioLsDTO reglaNegocioIndicadorEstadoVigente = sessionFacadeAFS
                                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_VIGENTE);

                        for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                            PaIndicadorDTO paIndicadorAnterior = sessionFacadePA
                                    .consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia() - 1L);

                            PaIndicadorDTO validacionPaIndicadorDTO = sessionFacadePA
                                    .consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia());

                            if (validacionPaIndicadorDTO.getIdPaIndicador() == null) {

                                PddMpIndicadorDTO pddMpIndicadorDTOAux = sessionFacadeIP
                                        .obtenerIndicadorMp(pddMpIndicadorEntidadDTOTemp.getIdMetaProdInd());
                                PddIndicadorDTO pddIndicadorDTO = sessionFacadeIP
                                        .consultarPddIndicadorPorId(pddMpIndicadorDTOAux.getIdIndicador());

                                Long idEstadoIndicador;
                                if (paIndicadorAnterior.getIdLsEstadoPa() != null && !paIndicadorAnterior.getIdLsEstadoPa().equals(reglaNegocioIndicadorEstadoVigente.getValor())) {
                                    idEstadoIndicador = paIndicadorAnterior.getIdLsEstadoPa();
                                } else {
                                    idEstadoIndicador = reglaNegocioIndicadorEstadoVigente.getValor();
                                }

                                PaIndicadorDTO peticionPaIndicadorDTO;
                                if (pddIndicadorDTO.getLineaBase().equals(0L)) {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(),
                                            pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                            idEstadoIndicador,
                                            pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(),
                                            pddMpIndicadorDTOAux.getFechaCreacionPddMpIndicador(), null, paIndicadorAnterior.getObservaciones());
                                } else {
                                    peticionPaIndicadorDTO = new PaIndicadorDTO(null,
                                            pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad(), peticion.getVigencia(),
                                            pddMpIndicadorEntidadDTOTemp.getMagnitud(),
                                            idEstadoIndicador,
                                            pddMpIndicadorEntidadDTOTemp.getIdLsTipoAnualizacion(),
                                            paIndicadorAnterior == null ? null : paIndicadorAnterior.getFechaLB(),
                                            pddIndicadorDTO.getYearLineaBase() != null
                                                    ? Long.parseLong(pddIndicadorDTO.getYearLineaBase())
                                                    : null, paIndicadorAnterior.getObservaciones());
                                }

                                validacionPaIndicadorDTO = sessionFacadePA.guardarPaIndicador(peticionPaIndicadorDTO);
                            }
                            if (paIndicadorAnterior != null && validacionPaIndicadorDTO != null) {

                                PaIndicadorSegDTO seguimientoAnterior = sessionFacadePA.consultarPaIndicadorSegPorId(paIndicadorAnterior.getIdPaIndicador());
                                PaIndicadorSegDTO indicadorseguimientoExistente = sessionFacadePA.consultarPaIndicadorSegPorId(validacionPaIndicadorDTO.getIdPaIndicador());
                                if (seguimientoAnterior != null && seguimientoAnterior.getIdPaIndicador() != null
                                        && (indicadorseguimientoExistente == null || indicadorseguimientoExistente.getIdIndicador() == null)) {
                                    seguimientoAnterior.setVigencia(peticion.getVigencia());
                                    seguimientoAnterior.setIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                    seguimientoAnterior = sessionFacadePA.guardarPaIndicadorSeg(seguimientoAnterior);
                                } else if (indicadorseguimientoExistente != null && indicadorseguimientoExistente.getIdIndicador() != null) {
                                    seguimientoAnterior = indicadorseguimientoExistente;
                                }

                                GenericoDTO genericoAnualizaciones = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(paIndicadorAnterior.getIdPaIndicador());
                                List<PaIndicadorAnualizaDTO> indicadorAnualizaDTOS = objectMapper.convertValue(genericoAnualizaciones.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                                GenericoDTO genericoAnualizacionesActuales = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                boolean copiaRealizadaPreviamente = genericoAnualizacionesActuales.getLstObjectsDTO() != null && !genericoAnualizacionesActuales.getLstObjectsDTO().isEmpty();
                                for (PaIndicadorAnualizaDTO anualizaDTO : indicadorAnualizaDTOS) {
                                    PaIndicadorAnualizaDTO anualizacionExistente = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(
                                            validacionPaIndicadorDTO.getIdPaIndicador(), anualizaDTO.getVigencia());
                                    if (anualizacionExistente == null || anualizacionExistente.getIdAnualizaInd() == null && !copiaRealizadaPreviamente) {
                                        PaIndicadorAnualizaSegDTO anualizaSegDTO = sessionFacadePA.obtenerIndicadorAnualizaSegPorIdAnualiza(anualizaDTO.getIdAnualizaInd());
                                        anualizaDTO.setIdAnualizaInd(null);
                                        anualizaDTO.setIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                        anualizaDTO = sessionFacadePA.guardarPaIndicadorAnualiza(anualizaDTO);
                                        if (seguimientoAnterior != null && anualizaSegDTO != null) {
                                            anualizaSegDTO.setIdAnualizaInd(anualizaDTO.getIdAnualizaInd());
                                            anualizaSegDTO.setIdPaIndicador(seguimientoAnterior.getIdPaIndicador());
                                            sessionFacadePA.guardarPaIndicadorAnualizaSeg(anualizaSegDTO);
                                        }
                                    }
                                }
                                List<PaIndSeguimientoDTO> seguimientos = sessionFacadePA.obtenerPaIndSeguimientoPorIdIndicador(paIndicadorAnterior.getIdPaIndicador());
                                for (PaIndSeguimientoDTO seguimiento : seguimientos) {
                                    GenericoDTO seguimientoExistente = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
                                            validacionPaIndicadorDTO.getIdPaIndicador(), seguimiento.getVigencia());
                                    if (seguimientoExistente == null || seguimientoExistente.getLstObjectsDTO() == null
                                            || seguimientoExistente.getLstObjectsDTO().isEmpty()) {
                                        seguimiento.setIdSegInd(null);
                                        seguimiento.setIdPaIndicador(validacionPaIndicadorDTO.getIdPaIndicador());
                                        sessionFacadePA.guardarPaIndSeguimiento(seguimiento);
                                    }
                                }
                            }
                        }

                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_COPIAR_INDICADORES_PA_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(String.format(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN,
                                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()),
                                entidadDelUsuario.getCodigoEntidad()));
                    }

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.AFS_CREAR_INFORMACION_PRESUPUESTAL_ANIO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaCronogramaTareaDTO respuesta;
        PaCronogramaTareaDTO original;
        PaCronogramaDTO paCronogramaDto = sessionFacadePA
                .ConsultarCronogramaPorProyectoInversion(peticion.getIdProyectoInversion(), peticion.getVigencia());

        if (paCronogramaDto != null) {
            peticion.setIdPaCronograma(paCronogramaDto.getIdPaCronograma());
            respuesta = sessionFacadePA.registrarCronogramaTarea(peticion);
            original = SerializationUtils.clone(respuesta);
        } else {
            PaCronogramaDTO paCronogramaRegistroDto = registroPaCronograma(peticion.getIdProyectoInversion(),
                    peticion.getVigencia(), peticion.getSumPonderacion());
            peticion.setIdPaCronograma(paCronogramaRegistroDto.getIdPaCronograma());
            respuesta = sessionFacadePA.registrarCronogramaTarea(peticion);
            original = SerializationUtils.clone(respuesta);
        }

        if (respuesta != null && respuesta.getIdPaCronograma() != null) {
            respuesta.setIdActividadesTarea(peticion.getIdActividadesTarea());
            registrarCronogramaTareaAct(respuesta);
            respuesta.setVigencia(peticion.getVigencia());
            respuesta.setIdProyectoInversion(peticion.getIdProyectoInversion());
            respuesta.setVersionFichaEBI(sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyectoInversion()).getVersion());

            String tipoTarea = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(respuesta.getIdLsTipoTarea()))
                    .getResultado();
            String estadoTarea = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(respuesta.getIdLsEstadoTarea()))
                    .getResultado();
            respuesta.setNombreTipoTarea(tipoTarea);
            respuesta.setNombreEstadoTarea(estadoTarea);

            respuesta.setIdActividadesTarea(peticion.getIdActividadesTarea());

            List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = sessionFacadePA
                    .consultarCronogramaTareaActividadPorTarea(respuesta.getIdTarea());
            respuesta.setIdActividad(obtenerIdActividad(listaPaCronogramaTareaActDto));

            String concatenador = "";
            StringBuilder builder = new StringBuilder("");
            PaCronogramaTareaDTO aux = respuesta;
            while (aux.getIdTareaPadre() != null) {
                builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));
                aux = sessionFacadePA.consultarCronogramaTareaPorId(aux.getIdTareaPadre());
                concatenador = NHSPDDConstantes.CARACTER_PUNTO;
            }

            if (builder.toString().equals("")) {
                respuesta.setStringCodigo(aux.getCodigoTarea().toString());
            } else {
                String codigoNuevo = "";
                builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));

                String[] arreglo = builder.toString().split("\\.");
                if (arreglo.length > 2) {
                    codigoNuevo = arreglo[2] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[1]
                            + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                } else {
                    codigoNuevo = arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                }
                respuesta.setStringCodigo(codigoNuevo);
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_GUARDAR_CRONOGRAMA_TAREA,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //3 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_CRONOGRAMA_TAREA);

        } else {
            respuesta = new PaCronogramaTareaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_GUARDAR_CRONOGRAMA_TAREA,
                            PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaCronogramaProgramaDTO registrarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();

        PaCronogramaTareaDTO paCronogramaTareaDTO = sessionFacadePA
                .consultarCronogramaTareaPorId(peticion.getIdTarea());

        if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
            BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                    .consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
            PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
            Long yearInicio = new Long(pddDTO.getYearInicio());
            Long yearFinal = new Long(pddDTO.getYearFinal());

            for (Long i = yearInicio, iteracion = 1L; i <= yearFinal; i++, iteracion++) {

                String[] valoresPorMes = new String[1];

                if (iteracion.equals(1L)) {
                    valoresPorMes = peticion.getValoresVigencia1().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                }

                if (iteracion.equals(2L)) {
                    valoresPorMes = peticion.getValoresVigencia2().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                }

                if (iteracion.equals(3L)) {
                    valoresPorMes = peticion.getValoresVigencia3().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                }

                if (iteracion.equals(4L)) {
                    valoresPorMes = peticion.getValoresVigencia4().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                }

                if (iteracion.equals(5L)) {
                    valoresPorMes = peticion.getValoresVigencia5().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                }

                for (int j = 0; j < 12; j++) {
                    Long mesTemp = (long) (j + 1);
                    Float valorPorMesTemp;
                    if (j < valoresPorMes.length && !"".equals(valoresPorMes[j])) {
                        valorPorMesTemp = new Float(valoresPorMes[j]);
                    } else {
                        valorPorMesTemp = (float) 0;
                    }

                    PaCronogramaProgramaDTO peticionAux = new PaCronogramaProgramaDTO(null, mesTemp, i, valorPorMesTemp,
                            peticion.getIdTarea());

                    respuesta = sessionFacadePA.guardarPaCronogramaPrograma(peticionAux);

                    if (respuesta.getIdProgramacion() != null) {
                        //3 Mayo
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                                NHSPDDConstantes.EVENTO_PA_CREAR_CRONOGRAMA_PROGRAMA);

                    }

                }

            }

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_REGISTRAR_CRONOGRAMA_PROGRAMA_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Metodo para registrar un cronograma de tarea
     *
     * @param idProyectoIversion Long que contiene el id del Proyecto Iversion para filtrar la consulta
     * @param vigencia           Long que contiene la vigencia para filtrar la consulta
     * @param sumPond            Long que contiene la suma del Ponderado para filtrar la consulta
     * @return objeto de tipo PaCronogramaDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    private PaCronogramaDTO registroPaCronograma(Long idProyectoIversion, Long vigencia, Long sumPond)
            throws SpddExceptions {
        PaCronogramaDTO peticion = new PaCronogramaDTO();
        peticion.setIdProyInversion(idProyectoIversion);
        peticion.setVigencia(vigencia);
        if (sumPond == null)
            peticion.setSumPond(0L);
        else
            peticion.setSumPond(sumPond);

        return sessionFacadePA.registrarCronograma(peticion);
    }

    /**
     * Metodo para registrar un cronograma de tarea act
     *
     * @param paCronogramaTareaDTO objeto de tipo PaCronogramaTareaDTO que contiene la informacion a registrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void registrarCronogramaTareaAct(PaCronogramaTareaDTO paCronogramaTareaDTO) throws SpddExceptions {
        if (paCronogramaTareaDTO.getIdActividadesTarea() != null) {
            String[] idActividad = paCronogramaTareaDTO.getIdActividadesTarea().split(";");
            for (int i = 0; i < idActividad.length; i++) {
                PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO = new PaCronogramaTareaActividadDTO();
                paCronogramaTareaActividadDTO.setIdActividad(Long.valueOf(idActividad[i]));
                paCronogramaTareaActividadDTO.setIdTarea(paCronogramaTareaDTO.getIdTarea());
                sessionFacadePA.registrarCronogramaTareaAct(paCronogramaTareaActividadDTO);
            }
        }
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
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), planificacionDTO.getIdPlanificacion());
                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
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
     * Metodo que permite obtener el id de la actividad
     *
     * @param listaPaCronogramaTareaActDto List que contiene la lista de tareas del cronograma
     * @return Long que contiene el ID obtenido
     */
    private Long obtenerIdActividad(List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto) {
        Long id = null;
        for (PaCronogramaTareaActividadDTO paCronogramaTareaActDto : listaPaCronogramaTareaActDto) {
            id = paCronogramaTareaActDto.getIdActividad();
        }
        return id;
    }

}
