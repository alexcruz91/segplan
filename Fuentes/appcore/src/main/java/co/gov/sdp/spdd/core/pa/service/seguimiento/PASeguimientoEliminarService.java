package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.seguimiento.IPASeguimientoEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Seguimiento. Permite que el controlador pueda utilizar los
 * servicios de Eliminar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
@Service
public class PASeguimientoEliminarService implements IPASeguimientoEliminarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public PaActUbiSegCondDTO eliminarPaActUbiSegCond(Long idSegCond)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiSegCondDTO respuesta = sessionFacadePA.consultarPaActUbiSegCondPorId(idSegCond);
        PaActUbiSegCondDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadePA.eliminarPaActUbiSegCond(idSegCond);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PA_ACT_UBI_SEG_COND_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

            //3 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIMINAR_ACT_UBI_SEG_COND);
        } else {
            respuesta = new PaActUbiSegCondDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        sessionFacadePA.eliminiarTareaSegPorTareaYValidacionPlanificacion(idTarea, idValidacionActual);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_SEGUIMIENTO_TAREA_ELIMINADO_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO eliminarPaIndSegPorId(Long idSegInd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PaIndSeguimientoDTO seguimientoAsociado = sessionFacadePA.obtenerPaIndSeguimientoPorId(idSegInd);
        Long idPaIndicador = seguimientoAsociado.getIdPaIndicador();
        sessionFacadePA.eliminarPaIndSegPorId(idSegInd);
        List<PaIndSeguimientoDTO> seguimientos = sessionFacadePA.obtenerPaIndSeguimientoPorIdIndicador(idPaIndicador);
        respuesta.setLstObjectsDTO(new ArrayList<>(seguimientos));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_SEGUIMIENTO_IND_ELIMINADO_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }
}
