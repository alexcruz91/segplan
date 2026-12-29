package co.gov.sdp.spdd.core.service.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IParametroGeneralModificar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IParametroGeneralServiceRepo;
import co.gov.sdp.spdd.data.mapper.ParametroGeneralMapper;
import co.gov.sdp.spdd.data.model.afs.ParametroGeneral;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Clase que implementa los metodos asociados a modificar de parametro general
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class ParametroGeneralModificar implements IParametroGeneralModificar {

    // Servicio que proporciona metodos de bd
    @Autowired
    IParametroGeneralServiceRepo parametroGeneralServiceRepo;

    // Servicio que permite convertir un dto a entidad y viceversa
    @Autowired
    ParametroGeneralMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Auditoria
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public ParametroGeneralDTO editarParametro(ParametroGeneralDTO peticion) throws SpddExceptions, JsonProcessingException {
        ParametroGeneral entidad = parametroGeneralServiceRepo.obtener(peticion.getCodigoParametro());
        ParametroGeneralDTO anterio = mapper.parametroEntityToDTO(entidad);
        ParametroGeneralDTO respuesta = new ParametroGeneralDTO();
        if (entidad != null) {
            peticion.setFechaModificacion(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            peticion.setFechaCreacion(null);
            entidad = mapper.parametroDTOToEntity(peticion);
            parametroGeneralServiceRepo.guardar(entidad);
            respuesta = mapper.parametroEntityToDTO(entidad);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PARAMETRO_GENERAL_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            ParametroGeneral entidadModificado = parametroGeneralServiceRepo.obtener(peticion.getCodigoParametro());
            ParametroGeneralDTO nuevo = mapper.parametroEntityToDTO(entidadModificado);
            //5 Mayo
            auditoria.crearAuditoria(anterio.toString(), auditoria.obtenerDiferencias(anterio,nuevo), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_CONSULTAR_EDITAR_PARAMETROS);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_TIEMPO_EXCEDIDO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NO_SE_ENCUENTRA_LA_ENTIDAD,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

}
