package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * Clase que contiene los metodos y servicios para eliminar BPProyInv
 *
 * @author Bryan Muños
 * @version 1.0 03/04/2020
 */
@Service
public class BPProyInvEliminarService extends TipoReferenciaConversion implements IBPProyInvEliminarService {

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appcoreUtil;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public BpProyInvAporteDTO eliminarBpProyInvAporte(Long idProyAporte)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvAporteDTO respuesta = sessionFacadeBP.consultarProyInvAportePorId(idProyAporte);

        BpProyInvAporteDTO original = SerializationUtils.clone(respuesta);

        if (respuesta != null) {

            // Elimino BpProyInvAporte (relacion entre Proyecto Inversion y Aporte
            // Ciudadano)
            sessionFacadeBP.eliminarBpProyInvAporte(idProyAporte);

            // Elimino el Aporte Ciudadano que se encontraba en la relacion anterior si no
            // es un aporte cargado por archivo
            BpAporteCiudadanoDTO bpAporteAux = sessionFacadeBP.consultarBpAporteCiudadanoPorId(respuesta.getIdAporte());
            if (bpAporteAux.getIdArchivo().equals(-1L)) {
                sessionFacadeBP.eliminarBpAporteCiudadano(respuesta.getIdAporte());
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_APORTE_CIUDADANO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

            //Ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_APORTE);

        } else {
            respuesta = new BpProyInvAporteDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO eliminarBpProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyectoInversion);
        BpProyectoInversionDTO original = SerializationUtils.clone(bpProyectoInversionDTO);
        if (bpProyectoInversionDTO != null && bpProyectoInversionDTO.getIdProyInversion() != null) {
            ReglaNegocioLsDTO reglaBpProyInversionEstadoSinInscripcion = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_SIN_INSCRIPCION);

            if (bpProyectoInversionDTO.getIdLsEstado().equals(reglaBpProyInversionEstadoSinInscripcion.getValor())) {
                ReglaNegocioLsDTO reglaBpProyInversionEstadoEliminado = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_ELIMINADO);

                bpProyectoInversionDTO.setIdLsEstado(reglaBpProyInversionEstadoEliminado.getValor());
                respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(bpProyectoInversionDTO);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                BpProyectoInversionDTO modificado = sessionFacadeBP.consultarProyInvPorId(idProyectoInversion);
                //Ya LC
                auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado), NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_PROYECTO_INVERSION);

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_INCORRECTO, PaqueteMensajeEnum.MENSAJES,
                        null));

            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;

    }

    @Override
    public BpProyInvFinanciaDTO eliminarProyInvFinanciaPorId(Long idFuente)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvFinanciaDTO respuesta = new BpProyInvFinanciaDTO();

        BpProyInvFinanciaDTO bpProyInvFinanciaDTO = sessionFacadeBP.consultarProyInvFinanciaPorId(idFuente);

        if (bpProyInvFinanciaDTO.getIdFuente() != null) {
            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(bpProyInvFinanciaDTO.getIdProyInversion(),
                    NHSPDDConstantes.TAP_FUENTES_DE_FINANCIACION);
            sessionFacadeBP.eliminarTodosProyInvAnualizaPorIdFuente(idFuente);
            sessionFacadeBP.eliminarProyInvFinanciaPorId(idFuente);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_ELIMINADA, PaqueteMensajeEnum.MENSAJES, null));

            //YA LC
            auditoria.crearAuditoria(bpProyInvFinanciaDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_FINAN_ID);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;

    }

    @Override
    public BpProyInvPoliticaDTO eliminarBpProyInvPolitica(Long idProyPolitica)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPoliticaDTO respuesta = sessionFacadeBP.consultarBpProyInvPoliticaPorId(idProyPolitica);
        BpProyInvPoliticaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            if (respuesta.getIdProyPoliticaPadre() != null && respuesta.getIdProyPoliticaPadre() != 0L) {
                List<PaActUbiPoliticaDTO> paActUbiPoliticaDTO = sessionFacadePA.consultarPaActUbiPoliticaPorPolitica(respuesta.getIdProyPoliticaPadre());
                if (paActUbiPoliticaDTO != null && !paActUbiPoliticaDTO.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            }
            if (respuesta.getIdProyPoliticaPadre() != null && respuesta.getIdProyPoliticaPadre() != 0L) {
                List<PaActUbiPoliticaDTO> listaPoliticasPA = sessionFacadePA.consultarPaActUbiPoliticaPorPolitica(respuesta.getIdProyPoliticaPadre());
                if (listaPoliticasPA != null && !listaPoliticasPA.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CON_PA,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }
            sessionFacadeBP.eliminarBpProyInvPolitica(idProyPolitica);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));

            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

            //YA LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_POLITICA);


        } else {
            respuesta = new BpProyInvPoliticaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvLineaDTO eliminarBpProyInvLinea(Long idProyLinea) throws SpddExceptions, JsonProcessingException {
        BpProyInvLineaDTO respuesta = sessionFacadeBP.consultarBpProyInvLineaPorId(idProyLinea);
        BpProyInvLineaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadeBP.eliminarBpProyInvLinea(idProyLinea);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_LINEA);


        } else {
            respuesta = new BpProyInvLineaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvPmrDTO eliminarBpProyInvPmr(Long idProyPmr) throws SpddExceptions, JsonProcessingException {
        BpProyInvPmrDTO respuesta = sessionFacadeBP.consultarBpProyInvPmrPorId(idProyPmr);
        BpProyInvPmrDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadeBP.eliminarBpProyInvPmr(idProyPmr);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));

            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_PMR);

        } else {
            respuesta = new BpProyInvPmrDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvPoblacionDTO eliminarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvPoblacionDTO respuesta = new BpProyInvPoblacionDTO();

        BpProyInvEtnicoDTO consultaExistenciaAsociaciones = new BpProyInvEtnicoDTO();
        consultaExistenciaAsociaciones.setIdPoblacion(peticion.getIdPoblacion());

        BpProyInvPoblacionDTO consultaExistencia;
        consultaExistencia = sessionFacadeBP.consultarBpProyInvPoblacion(peticion);

        if (consultaExistencia.getIdPoblacion() != null) {
            // se puede eliminar
            // validar existencia de registros asociados

            if (consultaExistencia.getIdPoblacionPadre() != null && consultaExistencia.getIdPoblacionPadre() != 0L) {
                List<PaActUbiEtarioDTO> listaAsociaciones = sessionFacadePA.consultarUbiEtariosPorBpIdPoblacion(consultaExistencia.getIdPoblacionPadre());
                if (listaAsociaciones != null && !listaAsociaciones.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_CON_PA,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }

            GenericoDTO listaConsulta = sessionFacadeBP
                    .consultarTodosProyInvEtnicoAsociadosAProyectoInversion(consultaExistenciaAsociaciones);

            // transformar a lista
            TypeReference<List<BpProyInvEtnicoDTO>> type = new TypeReference<List<BpProyInvEtnicoDTO>>() {
            };
            List<BpProyInvEtnicoDTO> lista = objectMapper.convertValue(listaConsulta.getLstObjectsDTO(), type);

            if (!lista.isEmpty()) {
                // no se puede eliminar ya que tiene registros asociados
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_REGISTROS_ASOCIADOS,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            } else {
                // se puede eliminar
                sessionFacadeBP.eliminarBpProyInvPoblacion(peticion);
                appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(consultaExistencia.getIdProyInversion(),
                        NHSPDDConstantes.TAP_POBLACION_OBJETIVO);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_EXITOSO,
                        PaqueteMensajeEnum.MENSAJES, null));

                //ya LC
                auditoria.crearAuditoria(consultaExistencia.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_POB);
            }
        } else {
            // ya no existe
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        return respuesta;
    }

    @Override
    public BpProyInvObraPotDTO eliminarBpProyInvObraPot(Long idPiObraPot)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvObraPotDTO respuesta = sessionFacadeBP.consultarBpProyInvObraPotPorId(idPiObraPot);
        BpProyInvObraPotDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            if (respuesta.getIdPiObraPotPadre() != null && respuesta.getIdPiObraPotPadre() != 0L) {
                List<PaActUbiPotObraDTO> list = sessionFacadePA.consultarPaActUbiObraPotPoridPiObraPot(respuesta.getIdPiObraPotPadre());
                if (list != null && !list.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CON_PA,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }
            sessionFacadeBP.eliminarBpProyInvObraPot(idPiObraPot);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));

            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_OBRAPOT);

        } else {
            respuesta = new BpProyInvObraPotDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public BpProyInvEtnicoDTO eliminarBpProyInvEtnico(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        // Validar si existe el registro a eliminar
        BpProyInvEtnicoDTO respuesta = sessionFacadeBP.consultarBpProyInvEtnico(peticion);
        BpProyInvEtnicoDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdEtnico() == null) {
            // el registro ya no existe
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        List<PaActUbiEtarioGrupoDTO> listaAsociaciones =
                sessionFacadePA.consultarTodosUbiEtarioGrupoPorBpIdEtnico(
                        respuesta.getIdEtnico(), respuesta.getIdProyInversion(), respuesta.getIdLsEtario());
        if (listaAsociaciones != null && !listaAsociaciones.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_CON_PA,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

        List<PaActUbiSegCondDTO> seguimientosCondicion =
                sessionFacadePA.consultarTodosPaActUbiSegCondPorBpIdEtnico(
                        respuesta.getIdEtnico(), respuesta.getIdProyInversion(), respuesta.getIdLsEtario());
        if (seguimientosCondicion != null && !seguimientosCondicion.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_CON_SEG_PA,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        // eliminar registro

        sessionFacadeBP.eliminarBpProyInvEtnico(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_EXITOSO,
                        PaqueteMensajeEnum.MENSAJES, null));

        //ya LC
        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_ETNICO);

        return respuesta;
    }

    @Override
    public BpProyInvActividadDTO eliminarBpProyInvActividad(Long idActividad)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvActividadDTO respuesta = sessionFacadeBP.consultarBpProyInvActividadPorId(idActividad);
        BpProyInvActividadDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {

            List<BpProyInvComponenteDTO> componentesActividad = sessionFacadeBP.consultarBpProyInvComponentePorIdActividad(idActividad);

            if (!CollectionUtils.isEmpty(componentesActividad)) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_INCORRECTO_COMPONENTE,
                                PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }

            PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                    .consultarPaActividadAsociadaPorIdActividad(respuesta.getIdActividad());

            if (paActividadAsociadaDTO.getIdPaActividad() == null) {
                if (respuesta.getIdActividadPadre() != null) {
                    BpProyInvActividadDTO actividadPadre = sessionFacadeBP.consultarBpProyInvActividadPorId(respuesta.getIdActividadPadre());
                    while (actividadPadre != null && actividadPadre.getIdActividadPadre() != null) {
                        PaActividadAsociadaDTO actividadAsociadaPadre = sessionFacadePA
                                .consultarPaActividadAsociadaPorIdActividad(actividadPadre.getIdActividad());
                        if (actividadAsociadaPadre.getIdPaActividad() != null) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta(
                                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_INCORRECTO,
                                            PaqueteMensajeEnum.MENSAJES, null));
                            return respuesta;
                        }
                        actividadPadre = sessionFacadeBP.consultarBpProyInvActividadPorId(actividadPadre.getIdActividadPadre());
                    }
                }

                sessionFacadeBP.eliminarBpProyInvActividad(idActividad);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));

                appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                        NHSPDDConstantes.TAP_CADENA_DE_VALOR);

                //ya LC
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_ACT_X_ID);

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            respuesta = new BpProyInvActividadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public BpProyInvActividadDTO eliminarBpProyInvActividad(BpProyInvActividadDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        if (StringUtils.isNotEmpty(peticion.getJustificacion())) {
            respuesta = sessionFacadeBP.consultarBpProyInvActividadPorId(peticion.getIdActividad());
            //Se realiza la clonación del objeto
            BpProyInvActividadDTO original = SerializationUtils.clone(respuesta);
            if (respuesta != null) {
                PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdActividad(respuesta.getIdActividad());

                if (paActividadAsociadaDTO.getIdPaActividad() == null) {

                    ReglaNegocioLsDTO reglaLsActividadRetirada = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(
                            NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_RETIRADA);

                    respuesta.setJustificacion(peticion.getJustificacion());
                    respuesta.setIdLsEstado(reglaLsActividadRetirada.getValor());
                    respuesta = sessionFacadeBP.modificarBpProyInvActividad(respuesta);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));

                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }

            } else {
                respuesta = new BpProyInvActividadDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_SIN_JUSTIFICACION, PaqueteMensajeEnum.MENSAJES,
                    null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvComponenteDTO eliminarBpProyInvComponentePorId(Long idComponenteInv)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvComponenteDTO respuesta = sessionFacadeBP.consultarBpProyInvComponentePorId(idComponenteInv);
        BpProyInvComponenteDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdProyInversion() != null) {
            sessionFacadeBP.eliminarTodosBpProyInvFLujoPorIdComponenteInv(idComponenteInv);
            sessionFacadeBP.eliminarBpProyInvComponentePorId(idComponenteInv);
            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_COMPONENTES_DE_INVERSION_Y_FLUJO_FINANCIERO);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_COMPONENTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_COMP_X_ID);

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_COMPONENTE_NO_EXISTE_COMPONENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;

    }

    @Override
    public BpProyInvPosteriorDTO eliminarBpProyInvPosteriorPorId(Long idPosterior)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvPosteriorDTO respuesta = sessionFacadeBP.consultarBpProyInvPosteriorPorId(idPosterior);
        BpProyInvPosteriorDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdPosterior() != null) {
            sessionFacadeBP.eliminarBpProyInvPosteriorPorId(idPosterior);
            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_COMPONENTES_DE_INVERSION_Y_FLUJO_FINANCIERO);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_POSTERIOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_POST_X_ID);

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYIN_POSTERIOR_NO_EXISTE_COMPONENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvFuturaDTO eliminarBpProyInvFuturaPorId(Long idFutura)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvFuturaDTO respuesta = sessionFacadeBP.consultarBpProyInvFuturaPorId(idFutura);
        BpProyInvFuturaDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdFuturas() != null) {
            sessionFacadeBP.eliminarBpProyInvFuturaPorId(idFutura);
            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_COMPONENTES_DE_INVERSION_Y_FLUJO_FINANCIERO);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_FUTURA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_FUT_X_ID);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYIN_FUTURA_NO_EXISTE_COMPONENTE, PaqueteMensajeEnum.MENSAJES,
                    null));

        }

        return respuesta;

    }

    @Override
    public BpProyInvFileEstudioDTO eliminarBpProyInvFileEstudioPorId(Long idBpProyInvFileEstudio)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvFileEstudioDTO respuesta = sessionFacadeBP.consultarBpProyInvFileEstudioPorId(idBpProyInvFileEstudio);
        BpProyInvFileEstudioDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdEstudio() != null) {
            sessionFacadeBP.eliminarBpProyInvFileEstudioPorId(idBpProyInvFileEstudio);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_FILE_ESTUDIO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_FILE_EST_X_ID);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_FILE_ESTUDIO_NO_EXISTE_COMPONENTE,
                    PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    @Override
    public BpProyInvFileRespDTO eliminarBpProyInvFileRespPorId(Long idViabResp)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvFileRespDTO respuesta = sessionFacadeBP.consultarBpProyInvFileResPorId(idViabResp);
        BpProyInvFileRespDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdViabResp() != null) {
            sessionFacadeBP.eliminarBpProyInvFileRespPorId(idViabResp);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_ARCHIVORESPALDO,
                    PaqueteMensajeEnum.MENSAJES, null));

            //ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_FILE_RES_X_ID);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    @Override
    public BpProyInvAporteDTO eliminarTodosBpProyInvAportePorProyId(Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();
        GenericoDTO genericoBpProyInvAporte = sessionFacadeBP
                .consultarTodosBpProyInvAporteDeArvhivosYPantallaPorIdProyInversion(idProyInv);
        List<BpProyInvAporteDTO> listaBpProyInvAporteDTO = objectMapper
                .convertValue(genericoBpProyInvAporte.getLstObjectsDTO(), typeReferenceListBpProyInvAporteDTO);

        for (BpProyInvAporteDTO bpProyInvAporteDTOTemp : listaBpProyInvAporteDTO) {
            /*
             * Elimino BpProyInvAporte (relacion entre Proyecto Inversion y Aporte
             * Ciudadano)
             */
            sessionFacadeBP.eliminarBpProyInvAporte(bpProyInvAporteDTOTemp.getIdProyAporte());

            /*
             * Elimino el Aporte Ciudadano que se encontraba en la relacion anterior si no
             * es un aporte cargado por archivo
             */
            if (bpProyInvAporteDTOTemp.getIdArchivoAporte().equals(-1L)) {
                sessionFacadeBP.eliminarBpAporteCiudadano(bpProyInvAporteDTOTemp.getIdAporte());
            }

            //YA LC
            auditoria.crearAuditoria(bpProyInvAporteDTOTemp.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_APO_X_PROYID);
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_APORTE_CIUDADANO_TODOS,
                PaqueteMensajeEnum.MENSAJES, null));

        appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(idProyInv,
                NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

        return respuesta;

    }

    @Override
    public BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInv(Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();

        GenericoDTO genericoBpProyInvAporteCargadosPorArchivo = sessionFacadeBP.consultarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInversion(idProyInv);
        List<BpProyInvAporteDTO> listaBpProyInvAporteCargadosPorArchivo = objectMapper
                .convertValue(genericoBpProyInvAporteCargadosPorArchivo.getLstObjectsDTO(), typeReferenceListBpProyInvAporteDTO);

        sessionFacadeBP.eliminarTodosBpProyInvAportesLista(listaBpProyInvAporteCargadosPorArchivo);

        for (BpProyInvAporteDTO bpProyInvAporteDTOCargadosPorArchivoTemp : listaBpProyInvAporteCargadosPorArchivo) {
            //YA LC
            auditoria.crearAuditoria(bpProyInvAporteDTOCargadosPorArchivoTemp.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_APO_X_PROYID);
        }

        appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(idProyInv,
                NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

        appcoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_APORTE_CIUDADANO_TODOS,
                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        return respuesta;

    }

    @Override
    public BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorPantallaPorIdProyInv(Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();

        BpProyInvAporteDTO peticionBpProyInvAporteDTO = new BpProyInvAporteDTO();
        peticionBpProyInvAporteDTO.setIdProyInversion(idProyInv);

        GenericoDTO genericoBpProyInvAporteCargadosPorPantalla = sessionFacadeBP.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticionBpProyInvAporteDTO);
        List<BpProyInvAporteDTO> listaBpProyInvAporteCargadosPorPantalla = objectMapper
                .convertValue(genericoBpProyInvAporteCargadosPorPantalla.getLstObjectsDTO(), typeReferenceListBpProyInvAporteDTO);

        sessionFacadeBP.eliminarTodosBpProyInvAportesLista(listaBpProyInvAporteCargadosPorPantalla);

        for (BpProyInvAporteDTO bpProyInvAporteDTOCagadoPorPantallaTemp : listaBpProyInvAporteCargadosPorPantalla) {
            sessionFacadeBP.eliminarBpAporteCiudadano(bpProyInvAporteDTOCagadoPorPantallaTemp.getIdAporte());

            //YA LC
            auditoria.crearAuditoria(bpProyInvAporteDTOCagadoPorPantallaTemp.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PROY_INV_APO_X_PROYID);
        }

        appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(idProyInv,
                NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

        appcoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_APORTE_CIUDADANO_TODOS,
                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        return respuesta;
    }

    @Override
    public BpProyInvIniciativaDTO eliminarTodasBpProyInvIniciativaPorProyId(Long idProyInv)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvIniciativaDTO respuesta = new BpProyInvIniciativaDTO();
        GenericoDTO generico = sessionFacadeBP.consultarTodosBpProyInvIniciativaPorIdProyInversion(idProyInv);
        TypeReference<List<BpProyInvIniciativaDTO>> typeReferenceListBpProyInvIniciativaDTO = new TypeReference<List<BpProyInvIniciativaDTO>>() {
        };
        List<BpProyInvIniciativaDTO> listaIniciativaDTOS = objectMapper.convertValue(generico.getLstObjectsDTO(), typeReferenceListBpProyInvIniciativaDTO);
        sessionFacadeBP.eliminarBpProyInvTodasIniciativasCiudadanas(idProyInv);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_INICIATIVA_CIUDADANA_TODOS,
                PaqueteMensajeEnum.MENSAJES, null));
        for (BpProyInvIniciativaDTO bpProyInvIniciativaDTO : listaIniciativaDTOS) {
            //YA LC
            auditoria.crearAuditoria(bpProyInvIniciativaDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_TODAS_PROY_INV_INI);
        }

        return respuesta;
    }

    @Override
    public BpProyInvCompAppDTO eliminarBpProyInvCompApp(Long idCompApp) throws SpddExceptions, JsonProcessingException {
        BpProyInvCompAppDTO respuesta = new BpProyInvCompAppDTO();
        BpProyInvCompAppDTO consulta = sessionFacadeBP.obtenerBpProyInvCompAppPorId(idCompApp);
        if (consulta.getIdCompApp() != null) {
            // existe
            sessionFacadeBP.eliminarBpProyInvCompApp(idCompApp);
            appcoreUtil.modificarPestanasIncompletasDeProyectoInversion(consulta.getIdProyInversion(),
                    NHSPDDConstantes.TAP_COMPONENTES_DE_INVERSION_Y_FLUJO_FINANCIERO);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_COMP_APP_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

        } else {
            // no existe
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROY_INV_COMP_APP_NO_EXISTE,
                            PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    @Override
    public BpProyInvFileFormulaDTO eliminarBpProyInvFileFormulaPorIdProyInv(Long idProyectoInversion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvFileFormulaDTO respuesta = sessionFacadeBP.consultarProyInvFileFormulaPorIdroyInv(idProyectoInversion);
        BpProyInvFileFormulaDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdArchFormul() != null) {
            sessionFacadeBP.eliminarBpProyInvFileFormulaPorIdProyInv(respuesta.getIdArchFormul());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_COMP_APP_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

            //YA LC

            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PINV_FFORM_X_PROYID);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvObraPotDTO eliminarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvObraPotDTO respuesta = new BpProyInvObraPotDTO();
        GenericoDTO generico = sessionFacadeBP.consultarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);
        List<BpProyInvObraPotDTO> listaPot = objectMapper.convertValue(generico.getLstObjectsDTO(), typeReferenceListBpProyInvObraPotDTO);
        for (BpProyInvObraPotDTO pot : listaPot) {
            if (pot.getIdPiObraPotPadre() != null && pot.getIdPiObraPotPadre() != 0L) {
                List<PaActUbiPotObraDTO> listaPotAsociada = sessionFacadePA.consultarPaActUbiObraPotPoridPiObraPot(pot.getIdPiObraPotPadre());
                if (listaPotAsociada != null && !listaPotAsociada.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_TODOS_RELACION_PROYECTOINVERSION_CON_POTOBRA_CON_PA,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }
        }
        sessionFacadeBP.eliminarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TODOS_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        for (BpProyInvObraPotDTO obraPotDTO : listaPot) {
            //YA LC
            auditoria.crearAuditoria(obraPotDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_TODOS_PINV_OPOT_X_PRID);
        }

        return respuesta;

    }

    @Override
    public BpProyInvPmrDTO eliminarTodosBpProyInvPmrPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();
        respuesta.setIdProyInversion(idProyInversion);
        GenericoDTO generico = sessionFacadeBP.consultarTodosBpProyInvPmrDTOFiltrado(respuesta);
        List<BpProyInvPmrDTO> listaPmrDTOS = objectMapper.convertValue(generico.getLstObjectsDTO(), typeReferenceListBpProyInvPmrDTO);
        sessionFacadeBP.eliminarTodosBpProyInvPmrPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TODOS_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        for (BpProyInvPmrDTO pmrDTO : listaPmrDTOS) {
            //YA LC
            auditoria.crearAuditoria(pmrDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_TODOS_PINV_PMR_X_PRID);
        }

        return respuesta;
    }

    @Override
    public BpProyInvFileArbolDTO eliminarBpProyInvFileArbolPorId(Long id)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvFileArbolDTO respuesta = new BpProyInvFileArbolDTO();
        BpProyInvFileArbolDTO original = sessionFacadeBP.obtenerBpProyInvFileArbolPorID(id);
        sessionFacadeBP.eliminarBpProyInvFileArbolPorId(id);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_FILE_ARBOL_POR_ID, PaqueteMensajeEnum.MENSAJES, null));

        //YA LC
        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PINV_FILE_ARBOL_X_ID);

        return respuesta;

    }

    @Override
    public BpProyInvEspecifDTO eliminarBpProyInvEspecifPorIdEspecif(Long idEspecif) throws SpddExceptions, JsonProcessingException {
        BpProyInvEspecifDTO original = sessionFacadeBP.consultarBpProyInvEspecifPorId(idEspecif);
        BpProyInvEspecifDTO respuesta = SerializationUtils.clone(original);
        GenericoDTO metaPlanes = sessionFacadeBP.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(idEspecif);
        if (!metaPlanes.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_ESPECIFICO_CON_MP, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        sessionFacadeBP.eliminarBpProyInvEspecifPorId(idEspecif);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_ESPECIFICO_POR_ID, PaqueteMensajeEnum.MENSAJES, null));
        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PINV_ESPEC_X_ID);
        return respuesta;
    }

    @Override
    public BpProyInvMetaPlanDTO eliminarBpProyInvMetaPlanPorId(Long idProyMetaPlan) throws SpddExceptions, JsonProcessingException {
        BpProyInvMetaPlanDTO original = sessionFacadeBP.consultarBpProyInvMetaPlanPorId(idProyMetaPlan);
        BpProyInvMetaPlanDTO respuesta = SerializationUtils.clone(original);
        GenericoDTO productosMga = sessionFacadeBP.consultarTodosBpProyInvProductoPorIdProyMetaPlan(idProyMetaPlan);
        if (!productosMga.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_META_PLAN_CON_PRODUCTOS, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        sessionFacadeBP.eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(idProyMetaPlan);
        sessionFacadeBP.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_META_PLAN_POR_ID, PaqueteMensajeEnum.MENSAJES, null));
        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PINV_META_PLAN_X_ID);
        return respuesta;
    }

    @Override
    public BpProyInvProductoDTO eliminarBpProyInvProductoPorId(Long idProducto) throws SpddExceptions, JsonProcessingException {
        BpProyInvProductoDTO original = sessionFacadeBP.consultarBpProyInvProductoPorId(idProducto);
        BpProyInvProductoDTO respuesta = SerializationUtils.clone(original);
        GenericoDTO actividades = sessionFacadeBP.consultarTodosBpProyInvActividadPorIdProducto(idProducto, original.getIdProyInversion());
        if (!actividades.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_PRODUCTO_CON_ACTIVIDADES, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        sessionFacadeBP.eliminarBpProyInvProductoPorId(idProducto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_PRODUCTO_POR_ID, PaqueteMensajeEnum.MENSAJES, null));
        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PINV_PROD_X_ID);
        return respuesta;
    }


}
