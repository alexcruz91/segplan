package co.gov.sdp.spdd.core.pa.service.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase contiene los metodos y servicios para la modificacion del modulo de planficacion de alertas AFS
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Service
public class AFSPlanificaAlertaModificarService extends TipoReferenciaConversion
        implements IAFSPlanificaAlertaModificarService {

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    private AppCoreUtil appCoreUtil;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public PaAfsPlanValidacionDTO modificarEstadoPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaAfsPlanValidacionDTO respuesta = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(peticion.getIdValidacion());
        PaAfsPlanValidacionDTO peticionOriginal = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(peticion.getIdValidacion());
        if (respuesta.getIdValidacion() != null) {

            if (respuesta.getValidado() != null)
                respuesta.setValidado(peticion.getValidado());

            if (respuesta.getIdPlanificacion() != null)
                respuesta.setIdPlanificacion(peticion.getIdPlanificacion());

            if (respuesta.getCodigoEntidad() != null)
                respuesta.setCodigoEntidad(peticion.getCodigoEntidad());

            respuesta.setFecha(peticion.getFecha());
            respuesta.setObservaciones(peticion.getObservaciones());

            SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
            if (!respuesta.getValidado().equals(peticionOriginal.getValidado())) {
                respuesta.setFecha(date.format(new Date()));
            }
            if (peticion.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO)) {
                respuesta.setRequiereValidar(0L);
            }

            if (peticion.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO)) {
                PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(peticion.getIdValidacion());
                if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                    date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATETIME_SHORT_WITH_DASH);
                    Date fechaSistema = new Date();
                    paAfsPlanValidacionDTO.setFecha(date.format(fechaSistema));
                    paAfsPlanValidacionDTO.setRequiereValidar(0L);
                    paAfsPlanValidacionDTO.setObservaciones(respuesta.getObservaciones());
                    respuesta.setRequiereValidar(0L);
                    paAfsPlanValidacionDTO.setValidado(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
                    respuesta = sessionFacadePA.guardarPaAfsPlanValidacion(paAfsPlanValidacionDTO);
                    List<BpProyectoInversionDTO> listaProyectos = objectMapper.convertValue(peticion.getGenericoProyectosInversion().getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);
                    List<Long> idProyectosInversion = listaProyectos.stream().map(BpProyectoInversionDTO::getIdProyInversion).collect(Collectors.toList());
                    for (Long idProyInversion : idProyectosInversion) {
                        sessionFacadePA.copiarHistoricoTablasSeguimiento(paAfsPlanValidacionDTO.getIdValidacion(), idProyInversion, paAfsPlanValidacionDTO.getIdPlanDesarrollo(), peticion.getCodigoEntidad(), paAfsPlanValidacionDTO.getVigenciaPlanificacion());
                    }
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PLAN_ACCION_VALIDADO_CON_EXITO, PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta = sessionFacadePA.guardarPaAfsPlanValidacion(respuesta);
            }

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + respuesta.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

            peticionOriginal.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

            guardarPlanValidacion(respuesta, peticion, peticionOriginal);
        } else {
            respuesta = new PaAfsPlanValidacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Método que guarda el plan validación en caso de que no exista en BD
     *
     * @param respuesta        registro a guardar
     * @param peticion         DTO utilizado para obtener el lenguaje del sistema
     * @param peticionOriginal DTO para auditoria
     * @throws JsonProcessingException excepción de conversión de DTO a JSON
     * @throws SpddExceptions          excepcion general
     */
    private void guardarPlanValidacion(
            PaAfsPlanValidacionDTO respuesta, PaAfsPlanValidacionDTO peticion,
            PaAfsPlanValidacionDTO peticionOriginal) throws JsonProcessingException, SpddExceptions {
        if (respuesta.getIdValidacion() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PA_AFS_PLAN_VALIDACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            PaAfsPlanValidacionDTO creado = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(peticion.getIdValidacion());

            //25 Abril
            auditoria.crearAuditoria(creado.toString(), "",
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_ESTADO_PLAN_VALI);

            //Notificación si cambia el estado
            if (!respuesta.getValidado().equals(peticionOriginal.getValidado())) {
                appCoreUtil.generarAlertaCambioValidacion(respuesta);
            }

        } else {
            respuesta = new PaAfsPlanValidacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
    }

}
