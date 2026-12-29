package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA.
 * Permite que el controlador pueda utilizar los servicios de modificar
 *
 * @author Juan David Trujillo Jaramillo
 * @version 1.0 18/08/2020
 */

@Service
public class PAProgramacionModificarService extends TipoReferenciaConversion
        implements IPAProgramacionModificarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    HttpServletRequest request;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    /**
     * Inyecciones utiles
     */

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Override
    public PaProyInvAsociadoDTO actualizarVersionPaProyInvAsociado(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO respuesta = sessionFacadePA.consultarProyectoInversionAsociado(peticion.getCodigoProyInv(),
                peticion.getCodigoEntidad(), peticion.getIdPlanDesarrollo());



        PaProyInvAsociadoDTO peticionOriginal = SerializationUtils.clone(respuesta);

        if (respuesta.getIdPaProyInv() != null) {
            ReglaNegocioLsDTO reglaBpProyInversionRegistrado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

            BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();
            peticionAux.setCodigoProyecto(peticion.getCodigoProyInv());
            peticionAux.setCodigoEntidad(peticion.getCodigoEntidad());
            peticionAux.setIdPlanDesarrolloDistrital(peticion.getIdPlanDesarrollo());
            peticionAux.setIdLsEstado(reglaBpProyInversionRegistrado.getValor());
            peticionAux.setActualizado(0L);
            peticionAux.setTipoOrden("DESC");
            peticionAux.setColumnaOrdenar("version");

            List<PaProyInvAsociadoHisDTO> historicosProyInvAsociado =
                    sessionFacadePA.obtenerTodosPaProyInvAsociadoHisPorIdProyInversion(peticion.getIdProyInversion());

            GenericoDTO genericoProyectosInversion = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux);
            GenericoDTO actividadesAsociadas = sessionFacadePA
                    .obtenerTodosActividadAsociadaPorIdProyInversion(peticion.getIdProyInversion());
            GenericoDTO actividadesAsociadasHistoricas = sessionFacadePA
                    .obtenerTodosPaActividadAsociadaHisPorIdProyInversionSinVersionYDiferenteEstado(
                            peticion.getIdProyInversion());

            List<PaActividadAsociadaDTO> listaActividadesAsociadas = objectMapper
                    .convertValue(actividadesAsociadas.getLstObjectsDTO(), typeReferenceListPaActividadAsociadaDTO);
            List<PaActividadAsociadaHisDTO> listaActividadesAsociadasHistoricas = objectMapper
                    .convertValue(actividadesAsociadasHistoricas.getLstObjectsDTO(), typeReferenceListPaActividadAsociadaHisDTO);

            if (!genericoProyectosInversion.getLstObjectsDTO().isEmpty()) {

                BpProyectoInversionDTO bpProyectoInversionDTOAux = objectMapper
                        .convertValue(genericoProyectosInversion.getLstObjectsDTO().get(0), typeReferenceBpProyectoInversionDTO);

                BpProyInvPoblacionDTO bpProyInvPoblacionDTO = new BpProyInvPoblacionDTO();
                bpProyInvPoblacionDTO.setIdProyInversion(bpProyectoInversionDTOAux.getIdProyInversion());
                GenericoDTO listaPoliticasGen = sessionFacadeBP.consultarBpProyInvPoliticaPorIdProyInversion(
                        bpProyectoInversionDTOAux.getIdProyInversion());
                List<BpProyInvPoliticaDTO> listaPoliticas = objectMapper.convertValue(
                        listaPoliticasGen.getLstObjectsDTO(), typeReferenceListBpProyInvPoliticaDTO);
                GenericoDTO listaObraGen = sessionFacadeBP.consultarTodosBpProyInvObraPotPorIdProyInversion(
                        bpProyectoInversionDTOAux.getIdProyInversion());
                List<BpProyInvObraPotDTO> listaObra = objectMapper.convertValue(listaObraGen.getLstObjectsDTO(),
                        typeReferenceListBpProyInvObraPotDTO);
                GenericoDTO listaEtnicosGen = sessionFacadeBP
                        .consultarTodosBpProyInvEtnicoPorIdProyInv(bpProyectoInversionDTOAux.getIdProyInversion());
                List<BpProyInvEtnicoDTO> listaEtnicos = objectMapper.convertValue(listaEtnicosGen.getLstObjectsDTO(),
                        typeReferenceListBpProyInvEtnicoDTO);
                GenericoDTO listaPoblacion = sessionFacadeBP.consultarGruposEtarios(bpProyInvPoblacionDTO);
                List<BpProyInvPoblacionDTO> listaPoblaciones = objectMapper
                        .convertValue(listaPoblacion.getLstObjectsDTO(), typeReferenceListBpProyInvPoblacionDTO);
                GenericoDTO listaLineaDeInversion = sessionFacadeBP.consultarTodosBpProyInvLineaPorIdProyectoInversion(
                        bpProyectoInversionDTOAux.getIdProyInversion());
                List<BpProyInvLineaDTO> listaLinea = objectMapper.convertValue(listaLineaDeInversion.getLstObjectsDTO(),
                        typeReferenceListBpProyInvLineaDTO);
                BpProyInvPmrDTO indicador = new BpProyInvPmrDTO();
                indicador.setIdProyInversion(bpProyectoInversionDTOAux.getIdProyInversion());
                GenericoDTO listaPmrGenerico = sessionFacadeBP.consultarTodosBpProyInvPmrDTOFiltrado(indicador);
                List<BpProyInvPmrDTO> listaPmr = objectMapper.convertValue(listaPmrGenerico.getLstObjectsDTO(),
                        typeReferenceListBpProyInvPmrDTO);
                GenericoDTO listaIndicadores = appCoreUtil
                        .obtenerIndicadoresALPorActividad(bpProyectoInversionDTOAux.getIdProyInversion());
                List<BpProyInvMpIndDTO> listaIndi = objectMapper.convertValue(listaIndicadores.getLstObjectsDTO(),
                        typeReferenceListBpProyInvMpIndDTO);

                GenericoDTO actividades = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyInversion(
                        bpProyectoInversionDTOAux.getIdProyInversion());
                List<BpProyInvActividadDTO> listaActividades = objectMapper.convertValue(actividades.getLstObjectsDTO(),

                        typeReferenceListBpProyInvActividadDTO);
                if (!bpProyectoInversionDTOAux.getVersion().equals(respuesta.getVersion())) {
                    // actualizar la version
                    for (BpProyInvActividadDTO bpProyInvActividadDTO : listaActividades) {
                        for (PaActividadAsociadaDTO PaActividadAsociadaDTO : listaActividadesAsociadas) {
                            if (PaActividadAsociadaDTO.getConsecutivo()
                                    .equals(bpProyInvActividadDTO.getConsecutivo())) {
                                if (PaActividadAsociadaDTO.getIdProyLinea() != null) {
                                    for (BpProyInvLineaDTO bpProyInvLineaDTO : listaLinea) {
                                        if (bpProyInvLineaDTO.getIdLineaInversion()
                                                .equals(PaActividadAsociadaDTO.getIdLineaInversion())) {
                                            PaActividadAsociadaDTO.setIdProyLinea(bpProyInvLineaDTO.getIdProyLinea());
                                        }
                                    }
                                }
                                if (PaActividadAsociadaDTO.getIdProyPmr() != null) {
                                    for (BpProyInvPmrDTO bpProyInvPmrDTO : listaPmr) {
                                        if (bpProyInvPmrDTO.getIdIndMr()
                                                .equals(PaActividadAsociadaDTO.getIdIndicadorMr())) {
                                            PaActividadAsociadaDTO.setIdProyPmr(bpProyInvPmrDTO.getIdProyPmr());
                                        }

                                    }
                                }
                                if (PaActividadAsociadaDTO.getIdProyInvInd() != null) {
                                    for (BpProyInvMpIndDTO bpProyInvMpIndDTO : listaIndi) {
                                        List<BpProyInvActividadDTO> actividadesBPMeta = sessionFacadeBP.consutarTodosBpProyInvActividadPorIdProyMetaPlan(bpProyInvMpIndDTO.getIdProyMetaPlan());
                                        for(BpProyInvActividadDTO actividadBPMeta: actividadesBPMeta){
                                            Long  idActividadPadre = actividadBPMeta.getIdActividadPadre();
                                            boolean continuarWhile = true;
                                            while(idActividadPadre != null && continuarWhile){
                                                BpProyInvActividadDTO actividadBPMetaAux = sessionFacadeBP.consultarBpProyInvActividadPorId(idActividadPadre);
                                                if(PaActividadAsociadaDTO.getIdActividad().equals(idActividadPadre)){
                                                    PaActividadAsociadaDTO.setIdProyInvInd(bpProyInvMpIndDTO.getIdProyInvInd());
                                                    continuarWhile = false;
                                                }
                                                idActividadPadre = actividadBPMetaAux.getIdActividadPadre();
                                            }
                                            if(!continuarWhile){
                                                break;
                                            }
                                        }
                                    }
                                }
                                PaActividadAsociadaDTO.setIdActividad(bpProyInvActividadDTO.getIdActividad());
                                sessionFacadePA.registrarPaActividadAsociada(PaActividadAsociadaDTO);

                            }
                            GenericoDTO listaPoliticaGen = sessionFacadePA.obtenerTodosPaActUbiPoliticaPorIdPaActividad(
                                    PaActividadAsociadaDTO.getIdPaActividad());
                            List<PaActUbiPoliticaDTO> listaPolitica = objectMapper
                                    .convertValue(listaPoliticaGen.getLstObjectsDTO(), typeReferenceListPaActUbiPoliticaDTO);
                            GenericoDTO listaEtario = sessionFacadePA.obtenerTodosPaActUbiEtarioPorIdPaActividad(
                                    PaActividadAsociadaDTO.getIdPaActividad());
                            List<PaActUbiEtarioDTO> listaEtarios = objectMapper
                                    .convertValue(listaEtario.getLstObjectsDTO(), typeReferenceListPaActUbiEtarioDTO);
                            GenericoDTO listaPotObraGen = sessionFacadePA.obtenerTodosPaActUbiObraPotPorIdPaActividad(
                                    PaActividadAsociadaDTO.getIdPaActividad());
                            List<PaActUbiPotObraDTO> listaPotObra = objectMapper.convertValue(
                                    listaPotObraGen.getLstObjectsDTO(), typeReferenceListPaActUbiPotObraDTO);
                            GenericoDTO listaCondiciones = sessionFacadePA
                                    .obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(
                                            PaActividadAsociadaDTO.getIdPaActividad());
                            List<PaActUbiEtarioGrupoDTO> listaGruposSect = objectMapper.convertValue(
                                    listaCondiciones.getLstObjectsDTO(), typeReferenceListPaActUbiEtarioGrupoDTO);
                            for (PaActUbiEtarioDTO paActUbiEtarioDTO : listaEtarios) {
                                for (BpProyInvPoblacionDTO bpProyInvPoblacionDTO2 : listaPoblaciones) {
                                    if (paActUbiEtarioDTO.getIdLsEtario()
                                            .equals(bpProyInvPoblacionDTO2.getIdLsEtario())) {
                                        paActUbiEtarioDTO.setIdPoblacion(bpProyInvPoblacionDTO2.getIdPoblacion());
                                        sessionFacadePA.registrarGrupoEtarioUbicacion(paActUbiEtarioDTO);
                                    }
                                }
                            }
                            for (PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoDTO : listaGruposSect) {
                                for (BpProyInvEtnicoDTO bpProyInvEtnicoDTO : listaEtnicos) {
                                    if (paActUbiEtarioGrupoDTO.getIdLsEtario()
                                            .equals(bpProyInvEtnicoDTO.getIdLsEtario())
                                            && paActUbiEtarioGrupoDTO.getIdLsEtnico()
                                            .equals((bpProyInvEtnicoDTO.getIdLsEtnico()))) {
                                        paActUbiEtarioGrupoDTO.setIdEtnico(bpProyInvEtnicoDTO.getIdEtnico());
                                        sessionFacadePA.guardarPaActUbiEtarioGrupo(paActUbiEtarioGrupoDTO);
                                    }
                                }

                            }
                            for (PaActUbiPotObraDTO paActUbiPotObraDTO : listaPotObra) {
                                for (BpProyInvObraPotDTO bpProyInvObraPotDTO : listaObra) {
                                    if (paActUbiPotObraDTO.getIdObra().equals(bpProyInvObraPotDTO.getIdObraProyPot())) {
                                        paActUbiPotObraDTO.setIdPiObraPot(bpProyInvObraPotDTO.getIdPiObraPot());
                                        sessionFacadePA.registrarPaActUbiPotObra(paActUbiPotObraDTO);
                                    }
                                }
                            }

                            for (PaActUbiPoliticaDTO paActUbiPoliticaDTO : listaPolitica) {
                                for (BpProyInvPoliticaDTO bpProyInvPoliticaDTO : listaPoliticas) {
                                    if (paActUbiPoliticaDTO.getIdPolitica().equals(bpProyInvPoliticaDTO.getIdPolPub())) {
                                        paActUbiPoliticaDTO.setIdProyPolitica(bpProyInvPoliticaDTO.getIdProyPolitica());
                                        sessionFacadePA.actualizarPaActUbiPoliticaDTO(paActUbiPoliticaDTO);
                                    }
                                }
                            }

                        }

                    }
                    respuesta.setIdProyInversion(bpProyectoInversionDTOAux.getIdProyInversion());
                     respuesta.setVersion(bpProyectoInversionDTOAux.getVersion());
                    respuesta = sessionFacadePA.guardarPaProyInvAsociado(respuesta);
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_PAPROYINVASOCIADO_ACTUALIZAR_VERSION_CORRECTAMENTE,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                    PaProyInvAsociadoDTO modificado = sessionFacadePA.consultarProyectoInversionAsociado(peticion.getCodigoProyInv(),
                            peticion.getCodigoEntidad(), peticion.getIdPlanDesarrollo());
                    //27 Abril
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                            NHSPDDConstantes.EVENTO_PA_MODI_VERSION_PINV_ASOCIADO);

                    //Se realiza la copia de cronogramas de tareas de la versión actual de PA a la nueva que está en BP disponible
                    sessionFacadeBP.realizarCopiaCronogramaTareasVersionamiento(peticion.getIdProyInversion(), bpProyectoInversionDTOAux.getIdProyInversion());
                    //Se realiza la copia de versión POAI de la versión actual de PA a la nueva disponible en BP
                    sessionFacadePA.realizarCopiaVersionPOAIVersionamiento(peticion.getIdProyInversion(), bpProyectoInversionDTOAux.getIdProyInversion());

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_PAPROYINVASOCIADO_ACTUALIZAR_VERSION_IGUAL,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

                    PaProyInvAsociadoDTO modificado = sessionFacadePA.consultarProyectoInversionAsociado(peticion.getCodigoProyInv(),
                            peticion.getCodigoEntidad(), peticion.getIdPlanDesarrollo());
                    //27 Abril
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                            NHSPDDConstantes.EVENTO_PA_MODI_VERSION_PINV_ASOCIADO);
                }
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }

        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupoYAnualizacionesMagnitud(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbiEtGrAnualDTO aux = null;
        boolean validador = true;
        PaActUbiEtarioGrupoDTO respuesta = sessionFacadePA.obtenerPaActUbiEtarioGrupoPorId(peticion.getIdEtGrupo());
        PaActUbiEtarioGrupoDTO peticionOriginal = SerializationUtils.clone(respuesta);

        if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null) {
            aux = sessionFacadePA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(peticion.getIdEtGrupo(),
                    peticion.getVigencia1());
            if (aux.getIdUbiGrAnual() != null) {
                aux.setMagnitud(peticion.getMagnitud1());
                aux = sessionFacadePA.modificarPaActUbiEtGrAnual(aux);
                validador = validador && aux.getIdUbiGrAnual() != null;
            } else {
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia1(),
                        peticion.getMagnitud1(), peticion.getIdEtGrupo()));
                validador = validador && aux.getIdUbiGrAnual() != null;
            }

        }
        if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null) {
            aux = sessionFacadePA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(peticion.getIdEtGrupo(),
                    peticion.getVigencia2());
            if (aux.getIdUbiGrAnual() != null) {
                aux.setMagnitud(peticion.getMagnitud2());
                aux = sessionFacadePA.modificarPaActUbiEtGrAnual(aux);
                validador = validador && aux.getIdUbiGrAnual() != null;
            } else {
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia2(),
                        peticion.getMagnitud2(), peticion.getIdEtGrupo()));
                validador = validador && aux.getIdUbiGrAnual() != null;
            }

        }
        if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null) {
            aux = sessionFacadePA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(peticion.getIdEtGrupo(),
                    peticion.getVigencia3());
            if (aux.getIdUbiGrAnual() != null) {
                aux.setMagnitud(peticion.getMagnitud3());
                aux = sessionFacadePA.modificarPaActUbiEtGrAnual(aux);
                validador = validador && aux.getIdUbiGrAnual() != null;
            } else {
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia3(),
                        peticion.getMagnitud3(), peticion.getIdEtGrupo()));
                validador = validador && aux.getIdUbiGrAnual() != null;
            }

        }
        if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null) {
            aux = sessionFacadePA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(peticion.getIdEtGrupo(),
                    peticion.getVigencia4());
            if (aux.getIdUbiGrAnual() != null) {
                aux.setMagnitud(peticion.getMagnitud4());
                aux = sessionFacadePA.modificarPaActUbiEtGrAnual(aux);
                validador = validador && aux.getIdUbiGrAnual() != null;
            } else {
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia4(),
                        peticion.getMagnitud4(), peticion.getIdEtGrupo()));
                validador = validador && aux.getIdUbiGrAnual() != null;
            }

        }
        if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null) {
            aux = sessionFacadePA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(peticion.getIdEtGrupo(),
                    peticion.getVigencia5());
            if (aux.getIdUbiGrAnual() != null) {
                aux.setMagnitud(peticion.getMagnitud5());
                aux = sessionFacadePA.modificarPaActUbiEtGrAnual(aux);
                validador = validador && aux.getIdUbiGrAnual() != null;
            } else {
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(new PaActUbiEtGrAnualDTO(peticion.getVigencia5(),
                        peticion.getMagnitud5(), peticion.getIdEtGrupo()));
                validador = validador && aux.getIdUbiGrAnual() != null;
            }

        }
        if (validador) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            PaActUbiEtarioGrupoDTO modificado = sessionFacadePA.obtenerPaActUbiEtarioGrupoPorId(peticion.getIdEtGrupo());

            //27 Abril
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_ETAGR_Y_ANUMAG);

        } else {
            respuesta = new PaActUbiEtarioGrupoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PaActUbiEtarioDTO modificarGrupoEtarioAnualizacion(PaActUbiEtarioDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        PaActUbiEtarioDTO paActUbiEtarioDTO = sessionFacadePA.consultarPaActUbiEtarioPorId(peticion.getIdUbiEtario());
        PaActUbiEtarioDTO original = SerializationUtils.clone(paActUbiEtarioDTO);
        int bandera = 0;
        if (paActUbiEtarioDTO != null) {

            PaActUbiEtarioAnualDTO auxAnualizarDTO = new PaActUbiEtarioAnualDTO();
            auxAnualizarDTO.setIdUbiEtario(respuesta.getIdUbiEtario());

            List<BigDecimal> magnitudes = new ArrayList<>();
            List<String> vigencias = new ArrayList<>();
            if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null
                    && peticion.getArgumentoLsTipologia() != null && peticion.getMagnitud().compareTo(BigDecimal.ZERO) == 0) {
                bandera++;
                magnitudes.add(peticion.getMagnitud1());
                vigencias.add(peticion.getVigencia1());
                if (peticion.getMagnitud2() != null && peticion.getVigencia2() != null) {
                    bandera++;
                    magnitudes.add(peticion.getMagnitud2());
                    vigencias.add(peticion.getVigencia2());
                    if (peticion.getMagnitud3() != null && peticion.getVigencia3() != null) {
                        bandera++;
                        magnitudes.add(peticion.getMagnitud3());
                        vigencias.add(peticion.getVigencia3());
                        if (peticion.getMagnitud4() != null && peticion.getVigencia4() != null) {
                            bandera++;
                            magnitudes.add(peticion.getMagnitud4());
                            vigencias.add(peticion.getVigencia4());
                            if (peticion.getMagnitud5() != null && peticion.getVigencia5() != null) {
                                bandera++;
                                magnitudes.add(peticion.getMagnitud5());
                                vigencias.add(peticion.getVigencia5());
                            }
                        }
                    }
                }

                if (Boolean.TRUE.equals(appCoreUtil.anualizacionCumpleRestricciones(magnitudes, vigencias,
                        Long.valueOf(respuesta.getArgumentoLsTipologia().toLowerCase()), respuesta.getMagnitud()))) {
                    auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                    auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                    auxAnualizarDTO.setMagnitud(peticion.getMagnitud1());
                    auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia1()));
                    sessionFacadePA.modificarGrupoEtarioAnualizacion(auxAnualizarDTO);
                    if (bandera > 1) {
                        auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                        auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                        auxAnualizarDTO.setMagnitud(peticion.getMagnitud2());
                        auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia2()));
                        sessionFacadePA.modificarGrupoEtarioAnualizacion(auxAnualizarDTO);
                        if (bandera > 2) {
                            auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                            auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                            auxAnualizarDTO.setMagnitud(peticion.getMagnitud3());
                            auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia3()));
                            sessionFacadePA.modificarGrupoEtarioAnualizacion(auxAnualizarDTO);
                            if (bandera > 3) {
                                auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                                auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                                auxAnualizarDTO.setMagnitud(peticion.getMagnitud4());
                                auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia4()));
                                sessionFacadePA.modificarGrupoEtarioAnualizacion(auxAnualizarDTO);
                                if (bandera > 4) {
                                    auxAnualizarDTO.setIdUbiEtario(peticion.getIdUbiEtario());
                                    auxAnualizarDTO.setIdLsTipologia(peticion.getIdLsTipologia());
                                    auxAnualizarDTO.setMagnitud(peticion.getMagnitud5());
                                    auxAnualizarDTO.setVigencia(Long.parseLong(peticion.getVigencia5()));
                                    sessionFacadePA.modificarGrupoEtarioAnualizacion(auxAnualizarDTO);
                                }
                            }
                        }
                    }
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_REGISTRO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    PaActUbiEtarioDTO modificado = sessionFacadePA.consultarPaActUbiEtarioPorId(peticion.getIdUbiEtario());

                    //27 Abril
                    auditoria.crearAuditoria(paActUbiEtarioDTO.toString(), auditoria.obtenerDiferencias(original,modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                            NHSPDDConstantes.EVENTO_PA_MODI_GRUPO_ETARIO_ANUA);

                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_INCONSISTENCIAS,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_MAGNITUD_INCORRECTA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            return respuesta;
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanAperturaDTO modificarEstadoDeUnPlanDeDesarrollo(PaAfsPlanAperturaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        GenericoDTO planDeDesarrollo = sessionFacadePA
                .consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());

        List<PaAfsPlanificacionDTO> planificaciones = objectMapper.convertValue(planDeDesarrollo.getLstObjectsDTO(),
                typeReferenceListPaAfsPlanificacionDTO);

        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        PaAfsPlanAperturaDTO peticionOriginal = new PaAfsPlanAperturaDTO();

        for (int i = 0; i < planificaciones.size(); i++) {

            if (planificaciones.get(i).getVigencia().equals(peticion.getVigencia())) {

                respuesta = sessionFacadePA.consultarPlanificacionPorVigencia(peticion.getVigencia(),
                        planificaciones.get(i).getIdPlanificacion());

                peticionOriginal = SerializationUtils.clone(respuesta);
            }
        }

        if (peticion.getVigencia() != null && peticion.getIdPlanDesarrollo() != null
                && peticion.getCodigoEntidad() != null) {

            SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            peticion.setFecha(date.format(new Date()));

            respuesta = sessionFacadePA.guardarPaAfsPlanAperturaDTO(peticion);


            PaAfsPlanAperturaDTO modificado = SerializationUtils.clone(respuesta);
            if (respuesta != null && respuesta.getIdApertura() != null) {
                if (respuesta.getEstado().equals(0L)) {
                    respuesta.setStringEstado("Cerrado");
                } else {
                    respuesta.setStringEstado("Abierto");
                }
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PA_AFS_PLAN_APERTURA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //27 Abril
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                        NHSPDDConstantes.EVENTO_PA_MODI_ESTADO_UN_PLAN_DESA);

            } else {
                assert respuesta != null;
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PaIndicadorDTO modificarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException {

        boolean fechaValida = validarFechaPlanAccion(peticion.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), peticion.getCodigoEntidad(), null);
        if (fechaValida) {
            PaIndicadorDTO respuesta = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            PaIndicadorDTO peticionOriginal = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());

            GenericoDTO listaPaIndSeguimientoGenerica = sessionFacadePA
                    .obtenerTodosPaIndSeguimientoPorIdPaIndicador(peticion.getIdPaIndicador());
            List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper
                    .convertValue(listaPaIndSeguimientoGenerica.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
// verificar mensaje eliminar

            ReglaNegocioLsDTO reglaFinalizadoCumplimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO_CUMPLIMIENTO);

            if (peticion.getIdLsEstadoPa() != null) {
                if (peticion.getIdLsEstadoPa().equals(reglaFinalizadoCumplimiento.getValor()) && listaPaIndSeguimiento != null && !listaPaIndSeguimiento.isEmpty()) {
                    boolean cumple100Porciento = false;
                    for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaPaIndSeguimiento) {
                        if (paIndSeguimientoDTO.getAvanceEjec().doubleValue() == 100) {
                            cumple100Porciento = true;
                            break;
                        }
                    }
                    if (!cumple100Porciento) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PA_INDICADOR_SEGUIMIENTO_DIFERENTE_100_PORCIENTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                        return respuesta;
                    }
                } else if (peticion.getIdLsEstadoPa().equals(reglaFinalizadoCumplimiento.getValor()) && (listaPaIndSeguimiento == null || listaPaIndSeguimiento.isEmpty())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PA_INDICADOR_SEGUIMIENTO_DIFERENTE_100_PORCIENTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    return respuesta;
                }
            }
            if (respuesta.getIdPaIndicador() != null) {
                respuesta.setMagnitud(peticion.getMagnitud());
                if (peticion.getIdLsTipoAnualiza() != null) {
                    respuesta.setIdLsTipoAnualiza(peticion.getIdLsTipoAnualiza());
                }
                if (peticion.getFechaLB() != null) {
                    respuesta.setFechaLB(peticion.getFechaLB());
                }
                respuesta.setFechaModificada(peticion.isFechaModificada());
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

                    //27 Abril
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,peticionModificada),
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

    @Override
    public PaActUbiEtarioAnualDTO modificarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), proyecto.getCodigoEntidad(), null);
        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();
        if (fechaValida) {
            GenericoDTO listaGenerica = sessionFacadePA.obtenerPaActUbiEtarioAnualPorIdUbiEtario(peticion.getIdUbiEtario());

            List<PaActUbiEtarioAnualDTO> lista = objectMapper.convertValue(listaGenerica.getLstObjectsDTO(),
                    typeReferenceListPaActUbiEtarioAnualDTO);


            PaActUbiEtarioAnualDTO peticionOriginal = new PaActUbiEtarioAnualDTO();

            // Verificar lista
            boolean auxValidar;

            for (int i = 0; i < lista.size(); i++) {

                if (peticion.getIdUbiEtario().equals(lista.get(i).getIdUbiEtario())
                        && peticion.getIdLsTipologia().equals(lista.get(i).getIdLsTipologia())) {

                    auxValidar = false;

                    if (peticion.getIdEtAnual1() != null && peticion.getIdEtAnual1().equals(lista.get(i).getIdEtAnual())) {
                        auxValidar = true;
                    }

                    if (peticion.getIdEtAnual2() != null && peticion.getIdEtAnual2().equals(lista.get(i).getIdEtAnual())) {
                        auxValidar = true;
                    }

                    if (peticion.getIdEtAnual3() != null && peticion.getIdEtAnual3().equals(lista.get(i).getIdEtAnual())) {
                        auxValidar = true;
                    }

                    if (peticion.getIdEtAnual4() != null && peticion.getIdEtAnual4().equals(lista.get(i).getIdEtAnual())) {
                        auxValidar = true;
                    }

                    if (peticion.getIdEtAnual5() != null && peticion.getIdEtAnual5().equals(lista.get(i).getIdEtAnual())) {
                        auxValidar = true;
                    }

                    if (!auxValidar) {

                        respuesta = new PaActUbiEtarioAnualDTO();
                        respuesta.setCodigoRespuesta(209);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        return respuesta;

                    }
                }
            }

            PaActUbiEtarioAnualDTO aux;
            List<PaActUbiEtarioAnualDTO> listaAux = new ArrayList<>();

            if (peticion.getVigencia1() != null && peticion.getIdEtAnual1() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual1());
                peticion.setVigencia(peticion.getVigencia1());
                peticion.setMagnitud(peticion.getMagnitud1());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                peticionOriginal = aux;
                respuesta.setIdEtAnual1(aux.getIdEtAnual());
                respuesta.setVigencia1(aux.getVigencia());
                respuesta.setMagnitud1(aux.getMagnitud());
            }

            if (peticion.getVigencia2() != null && peticion.getIdEtAnual2() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual2());
                peticion.setVigencia(peticion.getVigencia2());
                peticion.setMagnitud(peticion.getMagnitud2());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                peticionOriginal = aux;
                respuesta.setIdEtAnual2(aux.getIdEtAnual());
                respuesta.setVigencia2(aux.getVigencia());
                respuesta.setMagnitud2(aux.getMagnitud());
            }

            if (peticion.getVigencia3() != null && peticion.getIdEtAnual3() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual3());
                peticion.setVigencia(peticion.getVigencia3());
                peticion.setMagnitud(peticion.getMagnitud3());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                peticionOriginal = aux;
                respuesta.setIdEtAnual3(aux.getIdEtAnual());
                respuesta.setVigencia3(aux.getVigencia());
                respuesta.setMagnitud3(aux.getMagnitud());
            }

            if (peticion.getVigencia4() != null && peticion.getIdEtAnual4() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual4());
                peticion.setVigencia(peticion.getVigencia4());
                peticion.setMagnitud(peticion.getMagnitud4());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                peticionOriginal = aux;
                respuesta.setIdEtAnual4(aux.getIdEtAnual());
                respuesta.setVigencia4(aux.getVigencia());
                respuesta.setMagnitud4(aux.getMagnitud());
            }

            if (peticion.getVigencia5() != null && peticion.getIdEtAnual5() != null) {
                peticion.setIdEtAnual(peticion.getIdEtAnual5());
                peticion.setVigencia(peticion.getVigencia5());
                peticion.setMagnitud(peticion.getMagnitud5());
                aux = sessionFacadePA.registrarGrupoEtarioAnualizacion(peticion);
                peticionOriginal = aux;
                respuesta.setIdEtAnual5(aux.getIdEtAnual());
                respuesta.setVigencia5(aux.getVigencia());
                respuesta.setMagnitud5(aux.getMagnitud());
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            GenericoDTO listaGenericaModificada = sessionFacadePA.obtenerPaActUbiEtarioAnualPorIdUbiEtario(peticion.getIdUbiEtario());
            List<PaActUbiEtarioAnualDTO> listaModificada = objectMapper.convertValue(listaGenericaModificada.getLstObjectsDTO(),
                    typeReferenceListPaActUbiEtarioAnualDTO);

            //REVISAR
            auditoria.crearAuditoria(lista.toString(), auditoria.obtenerDiferencias(lista, listaModificada),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_ETARIO_ANUAL);


        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), proyecto.getCodigoEntidad(), null);
        if (fechaValida) {

            PaActUbiEtarioGrupoDTO validador = sessionFacadePA.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(
                    peticion.getIdUbiEtario(), peticion.getIdEtnico());

            PaActUbiEtarioGrupoDTO respuesta;
            PaActUbiEtarioGrupoDTO peticionOriginal = SerializationUtils.clone(validador);

            if (validador != null && !peticion.getIdEtGrupo().equals(validador.getIdEtGrupo())) {
                respuesta = new PaActUbiEtarioGrupoDTO();
                respuesta.setCodigoRespuesta(209);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

            respuesta = sessionFacadePA.guardarPaActUbiEtarioGrupo(peticion);
            PaActUbiEtarioGrupoDTO modificado = SerializationUtils.clone(respuesta);

            PaActUbiEtGrAnualDTO aux = new PaActUbiEtGrAnualDTO();

            if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null) {

                aux.setIdUbiGrAnual(peticion.getIdUbiGrAnual1());
                aux.setVigencia(peticion.getVigencia1());
                aux.setMagnitud(peticion.getMagnitud1());
                aux.setIdEtGrupo(peticion.getIdEtGrupo());

                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
                respuesta.setIdUbiGrAnual1(aux.getIdUbiGrAnual());
                respuesta.setVigencia1(aux.getVigencia());
                respuesta.setMagnitud1(aux.getMagnitud());
            }

            if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null) {
                aux.setIdUbiGrAnual(peticion.getIdUbiGrAnual2());
                aux.setVigencia(peticion.getVigencia2());
                aux.setMagnitud(peticion.getMagnitud2());
                aux.setIdEtGrupo(peticion.getIdEtGrupo());
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
                respuesta.setIdUbiGrAnual2(aux.getIdUbiGrAnual());
                respuesta.setVigencia2(aux.getVigencia());
                respuesta.setMagnitud2(aux.getMagnitud());
            }

            if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null) {
                aux.setIdUbiGrAnual(peticion.getIdUbiGrAnual3());
                aux.setVigencia(peticion.getVigencia3());
                aux.setMagnitud(peticion.getMagnitud3());
                aux.setIdEtGrupo(peticion.getIdEtGrupo());
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
                respuesta.setIdUbiGrAnual3(aux.getIdUbiGrAnual());
                respuesta.setVigencia3(aux.getVigencia());
                respuesta.setMagnitud3(aux.getMagnitud());
            }

            if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null) {
                aux.setIdUbiGrAnual(peticion.getIdUbiGrAnual4());
                aux.setVigencia(peticion.getVigencia4());
                aux.setMagnitud(peticion.getMagnitud4());
                aux.setIdEtGrupo(peticion.getIdEtGrupo());
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
                respuesta.setIdUbiGrAnual4(aux.getIdUbiGrAnual());
                respuesta.setVigencia4(aux.getVigencia());
                respuesta.setMagnitud4(aux.getMagnitud());
            }

            if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null) {
                aux.setIdUbiGrAnual(peticion.getIdUbiGrAnual5());
                aux.setVigencia(peticion.getVigencia5());
                aux.setMagnitud(peticion.getMagnitud5());
                aux.setIdEtGrupo(peticion.getIdEtGrupo());
                aux = sessionFacadePA.guardarPaActUbiEtGrAnual(aux);
                respuesta.setIdUbiGrAnual5(aux.getIdUbiGrAnual());
                respuesta.setVigencia5(aux.getVigencia());
                respuesta.setMagnitud5(aux.getMagnitud());
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            // Se invoca proceso que carga información que debe ser visualizado en el VC.
            // 20220205 - Richard Costa - Req. Actualización del VC.
            sessionFacadePA.adicionarAvanceRecursoProyVC(peticion.getIdPaUbicacion());

            //27 Abril
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_ETARIO_GRUPO);

            return respuesta;
        } else {
            PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

    }

    // ------------------ Programacion - Cronograma ----------------------------//

    @Override
    public PaCronogramaProgramaDTO modificarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), proyecto.getCodigoEntidad(), null);

        if (fechaValida) {
            PaCronogramaProgramaDTO peticionAuditoria = new PaCronogramaProgramaDTO();

            if (peticion.getIdProgramacion() != null)
                peticionAuditoria = sessionFacadePA
                        .obtenerPaCronogramaProgramaPorIdProgramacion(peticion.getIdProgramacion());

            PaCronogramaTareaDTO paCronogramaTareaDTO = sessionFacadePA
                    .consultarCronogramaTareaPorId(peticion.getIdTarea());

            if (paCronogramaTareaDTO != null && paCronogramaTareaDTO.getIdTarea() != null) {
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                        .consultarProyInvPorId(paCronogramaTareaDTO.getIdProyectoInversion());
                Long yearInicio;
                Long yearFinal;
                if (bpProyectoInversionDTO.getIdPlanLocal() != null) {
                    PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(bpProyectoInversionDTO.getIdPlanLocal());
                    yearInicio = Long.parseLong(pdlDTO.getYearInicio());
                    yearFinal = Long.parseLong(pdlDTO.getYearFinal());
                } else {
                    PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                    yearInicio = new Long(pddDTO.getYearInicio());
                    yearFinal = new Long(pddDTO.getYearFinal());
                }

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

                    // 12 iteraciones por que son 12 meses
                    for (int j = 0; j < 12; j++) {
                        Long mesTemp = (long) (j + 1);
                        Float valorPorMesTemp = null;
                        if (j < valoresPorMes.length && !"".equals(valoresPorMes[j])) {
                            valorPorMesTemp = new Float(valoresPorMes[j]);
                        }

                        PaCronogramaProgramaDTO paCronogramaProgramaDTOAux = sessionFacadePA
                                .consultarPaCronogramaProgramaPorIdTareaYVigenciaYMes(peticion.getIdTarea(), i, mesTemp);

                        PaCronogramaProgramaDTO peticionAux = new PaCronogramaProgramaDTO(
                                paCronogramaProgramaDTOAux.getIdProgramacion(), mesTemp, i, valorPorMesTemp,
                                peticion.getIdTarea());

                        respuesta = sessionFacadePA.modificarPaCronogramaPrograma(peticionAux);

                        PaCronogramaProgramaDTO modificado = SerializationUtils.clone(respuesta);

                        if (respuesta.getIdProgramacion() != null) {
                            respuesta.setValoresVigencia1(peticion.getValoresVigencia1());
                            respuesta.setValoresVigencia2(peticion.getValoresVigencia2());
                            respuesta.setValoresVigencia3(peticion.getValoresVigencia3());
                            respuesta.setValoresVigencia4(peticion.getValoresVigencia4());
                            respuesta.setValoresVigencia5(peticion.getValoresVigencia5());
                            respuesta.setIdProyInv(peticion.getIdProyInv());
                            respuesta.setTotal(peticion.getTotal());
                            respuesta.setStringTotal(String.valueOf(peticion.getTotal()));
                            PaCronogramaTareaDTO tarea = sessionFacadePA.consultarCronogramaTareaPorId(peticion.getIdTarea());
                            respuesta.setStringTarea(tarea.getDescripcion());
                            paCronogramaProgramaDTOAux.setIdProyInv(peticion.getIdProyInv());

                            //27 Abril
                            auditoria.crearAuditoria(peticionAuditoria.toString(), auditoria.obtenerDiferencias(peticionAuditoria,modificado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                                    NHSPDDConstantes.EVENTO_PA_MODIFICAR_CRONOGRAMA_PROGRAMA);
                        }

                    }

                }
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_MODIFICAR_CRONOGRAMA_PROGRAMA_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }


        return respuesta;

    }

    // ------------------ Programacion - Cronograma ----------------------------//
    @Override
    public PaInconsistenciaDTO modificarJustificacionInconsistencia(PaInconsistenciaDTO peticion)
            throws SpddExceptions {

        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInversion());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), proyecto.getCodigoEntidad(), peticion.getRolUsuario());
        if (fechaValida) {
            ReglaNegocioLsDTO reglaProfesional = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave("FUNCION_PROFESIONAL_SDP");
            ReglaNegocioLsDTO reglaCierre = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("PA_INCONSISTENCIA_CERRADA");
            PaInconsistenciaDTO aux = sessionFacadePA.consultarInconsistenciaPorId(peticion.getIdInconsistencia());
            aux.setJustificacion(peticion.getJustificacion());
            aux.setIdLsEstadoInc(reglaCierre.getValor());
            FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO = sessionFacadeAFS
                    .validarFuncionarioPorEntidadYFuncion(peticion.getCodigoEntidad(), reglaProfesional.getValor());
            if (funcionarioClaveEntidadDTO != null) {
                ConfiguracionNotificacionDTO configBuzon = sessionFacadeAFS
                        .consultarConfiguracionNotificacionPorOperacionOrigenYModulo("JUSTIFICACION_INCONSISTENCIA", "PA");
                BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
                buzon.setAsunto(configBuzon.getAsunto());
                String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);
                String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                entidad.agregarToken(token.substring(6));
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                LocalDateTime fechaActual = LocalDateTime.now();
                EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                String mensaje = String.format(configBuzon.getMensaje(),
                        usuarioSesion, entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad(),
                        peticion.getModulo(), peticion.getSubModulo(), "" + peticion.getConsecutivo(),
                        peticion.getJustificacion());
                buzon.setMensaje(mensaje);
                buzon.setCodigoUsuarioOrigina("SISTEMA");
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if(configBuzon.getDiasLimite() != null){
                    LocalDateTime fechaAlerta = fechaActual.plusDays(configBuzon.getDiasLimite());
                    buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                buzon.setCodigoUsuarioDestino(funcionarioClaveEntidadDTO.getCorreo());
                buzon.setIdConfigNotificacion(configBuzon.getIdConfigNotificacion());
                buzon.setEstado(0);
                BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
                if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                        && !configBuzon.getIdConfigNotificacion().equals(-1L)
                        && configBuzon.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(funcionarioClaveEntidadDTO.getCorreo(), buzon.getAsunto(),
                            mensaje);
                }
                PaInconsistenciaDTO respuesta = sessionFacadePA.guardarPaInconsistencia(aux);
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_JUSTIFICACION_INCONSISTENCIA_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
                return respuesta;
            } else {
                PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ENTIDAD_SIN_PROFESIONAL, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
                return respuesta;
            }

        } else {
            PaInconsistenciaDTO respuesta = new PaInconsistenciaDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION,
                    NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
            return respuesta;
        }

    }

    @Override
    public PaActUbiDesagregacionDTO modificarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiDesagregacionDTO auxiliar;
        PaActUbiDesagregaAnuaDTO desagregaAnuaDTO = sessionFacadePA.consultarPaActUbiDesagregaAnuaPorId(peticion.getIdDesagrega());
        Long idPaUbicacion = desagregaAnuaDTO.getIdPaUbicacion();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyInv());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto.getIdPlanDesarrollo(), peticion.getTipoPlanAccion(), proyecto.getCodigoEntidad(), null);
        if (fechaValida) {
            if (peticion.getMagnitud1() != null || peticion.getRecursos1() != null || peticion.getMagnitud2() != null || peticion.getRecursos2() != null) {
                GenericoDTO listaPaActUbiDesagregacionGenerica = sessionFacadePA
                        .obtenerTodosPaActUbiDesagregacionPorIdDesagrega(peticion.getIdDesagrega());
                List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion = objectMapper.convertValue(
                        listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
                //Se verifica si la entidad tiene POAI validado y se editó los recursos de dicha vigencia
                if (peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION)) {
                    ParametroGeneralDTO anioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                    for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                        if (peticion.getVigencia2() != null
                                && peticion.getVigencia2().equals(paActUbiDesagregacionDTO.getVigencia())) {
                            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInv());

                            //Se suma 1 a la vigencia a validar ya que el POAI se realiza para un año posterior
                            List<PaAfsPlanAperturaDTO> planAperturaValidado =
                                    sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(proyectoInversionDTO.getIdPlanDesarrolloDistrital(),
                                            proyectoInversionDTO.getCodigoEntidad(), Long.parseLong(anioVigente.getArgumento()) + 1L,
                                            NHSPDDConstantes.PLAN_APERTURA_POAI_VALIDADO, peticion.getPlanificacionActual());
                            if (planAperturaValidado != null && !planAperturaValidado.isEmpty()
                                    && planAperturaValidado.get(0).getVigenciaPlanificacion().equals(peticion.getVigencia2())
                                    && paActUbiDesagregacionDTO.getRecursos() != null && peticion.getRecursos2() != null
                                    && paActUbiDesagregacionDTO.getRecursos().compareTo(peticion.getRecursos2()) != 0) {
                                PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_POAI_VALIDADO_NO_EDITAR_RECURSOS,
                                        PaqueteMensajeEnum.MENSAJES, null));
                                return respuesta;
                            }
                        }
                    }
                }
                PaActUbiDesagregacionDTO auditoriaAux;
                for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                    if (peticion.getVigencia1() != null
                            && peticion.getVigencia1().equals(paActUbiDesagregacionDTO.getVigencia())) {
                        auxiliar = new PaActUbiDesagregacionDTO();
                        auxiliar.setIdDesagrega(paActUbiDesagregacionDTO.getIdDesagrega());
                        auxiliar.setIdDesagregaAnua(paActUbiDesagregacionDTO.getIdDesagregaAnua());
                        auxiliar.setVigencia(paActUbiDesagregacionDTO.getVigencia());
                        auxiliar.setMagnitud(peticion.getMagnitud1());
                        auxiliar.setRecursos(peticion.getRecursos1());
                        auditoriaAux = sessionFacadePA.registrarPaActUbiDesagregacion(auxiliar);

                        //27 Abril
                        auditoria.crearAuditoria(paActUbiDesagregacionDTO.toString(), auditoria.obtenerDiferencias(paActUbiDesagregacionDTO,auditoriaAux),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_DESAGREGACION);
                    } else if (peticion.getVigencia1() != null && listaPaActUbiDesagregacion.stream().noneMatch(p -> p.getVigencia().equals(peticion.getVigencia1()))
                            && (peticion.getMagnitud1() != null || peticion.getRecursos1() != null)) {
                        auxiliar = new PaActUbiDesagregacionDTO();
                        auxiliar.setIdDesagrega(paActUbiDesagregacionDTO.getIdDesagrega());
                        auxiliar.setVigencia(paActUbiDesagregacionDTO.getVigencia());
                        auxiliar.setVigencia(peticion.getVigencia1());
                        auxiliar.setIdDesagregaAnua(null);
                        auxiliar.setMagnitud(peticion.getMagnitud1());
                        auxiliar.setRecursos(peticion.getRecursos1());
                        auditoriaAux = sessionFacadePA.registrarPaActUbiDesagregacion(auxiliar);

                        //27 Abril
                        auditoria.crearAuditoria(paActUbiDesagregacionDTO.toString(), auditoria.obtenerDiferencias(paActUbiDesagregacionDTO,auditoriaAux),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_DESAGREGACION);
                    }
                    if (peticion.getVigencia2() != null
                            && peticion.getVigencia2().equals(paActUbiDesagregacionDTO.getVigencia())) {
                        auxiliar = new PaActUbiDesagregacionDTO();
                        auxiliar.setIdDesagrega(paActUbiDesagregacionDTO.getIdDesagrega());
                        auxiliar.setIdDesagregaAnua(paActUbiDesagregacionDTO.getIdDesagregaAnua());
                        auxiliar.setVigencia(paActUbiDesagregacionDTO.getVigencia());
                        auxiliar.setMagnitud(peticion.getMagnitud2());
                        auxiliar.setRecursos(peticion.getRecursos2());
                        auditoriaAux = sessionFacadePA.registrarPaActUbiDesagregacion(auxiliar);
                        //27 Abril
                        auditoria.crearAuditoria(paActUbiDesagregacionDTO.toString(), auditoria.obtenerDiferencias(paActUbiDesagregacionDTO,auditoriaAux),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_DESAGREGACION);
                    } else if (peticion.getVigencia2() != null && listaPaActUbiDesagregacion.stream().noneMatch(p -> p.getVigencia().equals(peticion.getVigencia2()))
                            && (peticion.getMagnitud2() != null || peticion.getRecursos2() != null)) {
                        auxiliar = new PaActUbiDesagregacionDTO();
                        auxiliar.setIdDesagrega(paActUbiDesagregacionDTO.getIdDesagrega());
                        auxiliar.setVigencia(paActUbiDesagregacionDTO.getVigencia());
                        auxiliar.setVigencia(peticion.getVigencia2());
                        auxiliar.setIdDesagregaAnua(null);
                        auxiliar.setMagnitud(peticion.getMagnitud2());
                        auxiliar.setRecursos(peticion.getRecursos2());
                        auditoriaAux = sessionFacadePA.registrarPaActUbiDesagregacion(auxiliar);
                        //27 Abril
                        auditoria.crearAuditoria(paActUbiDesagregacionDTO.toString(), auditoria.obtenerDiferencias(paActUbiDesagregacionDTO,auditoriaAux),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_DESAGREGACION);
                    }
                }
            } else {
                PaActUbiDesagregaAnuaDTO respuesta = sessionFacadePA.consultarPaActUbiDesagregaAnuaPorId(peticion.getIdDesagrega());
                if (respuesta != null) {
                    GenericoDTO listaPaActUbiDesagregacionGenerica = sessionFacadePA
                            .obtenerTodosPaActUbiDesagregacionPorIdDesagrega(respuesta.getIdDesagrega());
                    List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion = objectMapper.convertValue(
                            listaPaActUbiDesagregacionGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);
                    for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaPaActUbiDesagregacion) {
                        sessionFacadePA.eliminarPaActUbiDesagregacionPorId(paActUbiDesagregacionDTO.getIdDesagregaAnua());
                    }
                    //
                    sessionFacadePA.eliminarPaActUbiDesagregaAnuaPorId(respuesta.getIdDesagrega());
                    //27 Abril
                    auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                            NHSPDDConstantes.EVENTO_PA_ELIM_ACT_UBI_DESAGREGADA);
                }
            }
            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInv());

            EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(proyectoInversionDTO.getCodigoEntidad());

            ReglaNegocioLsDTO reglaNegocioAlcaldia = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
            if (reglaNegocioAlcaldia.getValor().equals(entidadDTO.getIdLsClasificacion())) {
                PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
                ParametroGeneralDTO reglaAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                PaActUbicacionDTO ubicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(idPaUbicacion);
                PaActividadAsociadaDTO actividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(ubicacionDTO.getIdPaActividad());
                BpProyInvMpIndDTO bpProyInvMpIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorId(actividadAsociadaDTO.getIdProyInvInd());
                PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO = sessionFacadeIP.consultarMpIndicadorEntidadPorMetaProdIndYEntidad(
                        bpProyInvMpIndDTO.getIdMetaProdInd(), proyectoInversionDTO.getCodigoEntidad());
                for (long anio = Long.parseLong(pdlDTO.getYearInicio()); anio <= Long.parseLong(pdlDTO.getYearFinal()); anio++) {

                    BigDecimal sumatoriaMaginitud = sessionFacadePA
                            .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaYIdMetaProdInd(
                                    anio, bpProyInvMpIndDTO.getIdMetaProdInd());

                    if (sumatoriaMaginitud == null) {
                        sumatoriaMaginitud = new BigDecimal(0);
                    }

                    PaIndicadorDTO paIndicadorDTO = sessionFacadePA.consultarPaIndicadorPorIdMpIndEntidadYVigencia(
                            pddMpIndicadorEntidadDTO.getIdMpIndEntidad(), Long.parseLong(reglaAnioVigente.getArgumento()));

                    PaIndicadorAnualizaDTO anualizacionExistente = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(
                            paIndicadorDTO.getIdPaIndicador(), anio);

                    //Inserta o actualiza la anualizacion
                    PaIndicadorAnualizaDTO anualizacionInsertar = new PaIndicadorAnualizaDTO();
                    if (anualizacionExistente != null) {
                        anualizacionInsertar.setIdAnualizaInd(anualizacionExistente.getIdAnualizaInd());
                    }
                    anualizacionInsertar.setMagnitud(sumatoriaMaginitud);
                    anualizacionInsertar.setIdPaIndicador(paIndicadorDTO.getIdPaIndicador());
                    anualizacionInsertar.setVigencia(anio);
                    sessionFacadePA.guardarPaIndicadorAnualiza(anualizacionInsertar);
                }
            }

            PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        } else {
            PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        }

    }

    /**
     * Metodo que realiza la validacion de Fecha Plan Accion
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarollo para filtrar la consulta
     * @param idTipoPlanAccion String que contiene el id del Tipo dePlan de Accion para filtrar la consulta
     * @param codigoEntidad    String que contiene el codigo de entiddad para filtrar la consulta
     * @param rolusuario       String que contiene el rol del usuario filtrar la consulta
     * @return boleano que contiene true o false dependiendo la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarFechaPlanAccion(Long idPlanDesarrollo, String idTipoPlanAccion, String codigoEntidad, String rolusuario) throws SpddExceptions {
        boolean esValido = false;
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(idTipoPlanAccion);
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPlanDesarrollo, tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                    ZonedDateTime fechaFin = null;
                    if (rolusuario != null && rolusuario.equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                    } else {
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    }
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
