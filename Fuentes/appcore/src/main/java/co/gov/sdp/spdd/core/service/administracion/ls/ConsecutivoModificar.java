package co.gov.sdp.spdd.core.service.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IConsecutivoModificar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IConsecutivoServiceRepo;
import co.gov.sdp.spdd.data.mapper.ConsecutivoMapper;
import co.gov.sdp.spdd.data.model.afs.Consecutivo;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase que implementa los metodos de modificar asociados a consecutivo
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class ConsecutivoModificar implements IConsecutivoModificar {

    // Servicio que permite utilizar las operaciones basicas de la bd
    @Autowired
    IConsecutivoServiceRepo consecutivoServiceRepo;

    // Mapper que permite convertir un dto a entidad y viceversa
    @Autowired
    ConsecutivoMapper consecutivoMapper;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Auditoria
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public ConsecutivoDTO modificarConsecutivo(ConsecutivoDTO peticion) throws SpddExceptions, JsonProcessingException {
        if (peticion.getCodigoEntidad().equals(NHSPDDConstantes.CODIGO_ENTIDAD_DE_ENTIDAD_NO_APLICA)) {
            peticion.setCodigoEntidad(null);
        }

        Consecutivo consecutivo = consecutivoServiceRepo.obtener(peticion.getIdConsecutivo());
        ConsecutivoDTO anterior = consecutivoMapper.consecutivoEntityToDTO(consecutivo);
        ConsecutivoDTO respuesta = new ConsecutivoDTO();
        if (consecutivo != null) {
            consecutivo = consecutivoMapper.consecutivoDTOTOEntity(peticion);
            consecutivoServiceRepo.guardar(consecutivo);
            respuesta = consecutivoMapper.consecutivoEntityToDTO(consecutivo);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_CONSECUTIVO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            Consecutivo consecutivoModificado = consecutivoServiceRepo.obtener(peticion.getIdConsecutivo());
            ConsecutivoDTO nuevo = consecutivoMapper.consecutivoEntityToDTO(consecutivoModificado);
            //5 Mayo
            auditoria.crearAuditoria(anterior.toString(), auditoria.obtenerDiferencias(anterior,nuevo), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_CONSULTAR_EDITAR_CONSECUTIVOS);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_TIEMPO_EXCEDIDO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

}
