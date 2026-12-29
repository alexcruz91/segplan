package co.gov.sdp.spdd.core.service.presupuesto;

import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoEliminar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Implementacion de las funcionalidades de eliminacion para el modulo de
 * presupuesto
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class InformacionPresupuestalPresupuestoEliminar implements IInformacionPresupuestalPresupuestoEliminar {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public InformacionPresupuestalDTO eliminarInformacionPresupuestal(Long idInformacionPresupuestal) throws SpddExceptions, JsonProcessingException {
        InformacionPresupuestalDTO respuesta = sessionFacadeAFS.consultarInformacionPresupuestalPorId(idInformacionPresupuestal);
        InformacionPresupuestalDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta != null) {

            sessionFacadeAFS.eliminarInformacionPresupuestal(idInformacionPresupuestal);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_INFORMACION_PRESUPUESTAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //5 Mayo
            auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_AFS, NHSPDDConstantes.EVENTO_ELIMINAR_INFO_PRESUPUESTAL);

        } else {
            respuesta = new InformacionPresupuestalDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }


}
