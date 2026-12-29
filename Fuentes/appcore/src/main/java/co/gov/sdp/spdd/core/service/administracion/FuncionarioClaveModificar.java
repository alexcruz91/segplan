package co.gov.sdp.spdd.core.service.administracion;

import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.IFuncionarioClaveEntidadModificar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArgumentoListaSimpleServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEntidadServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IFuncionarioClaveEntidadServiceRepo;
import co.gov.sdp.spdd.data.mapper.FuncionarioClaveEntidadMapper;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

import java.util.Objects;

/**
 * Esta clase implementa todos los metodos de modificacion de
 * clave de funcionario
 *
 * @author Alexander Leal
 * @version 1.0 14/02/2020
 */
@Service
public class FuncionarioClaveModificar implements IFuncionarioClaveEntidadModificar {

    @Autowired
    IFuncionarioClaveEntidadServiceRepo funcionarioClaveEntidadServiceRepo;


    @Autowired
    FuncionarioClaveEntidadMapper funcionarioClaveEntidadMapper;


    @Autowired
    IEntidadServiceRepo entidadServiceRepo;

    @Autowired
    IArgumentoListaSimpleServiceRepo argumentoListaSimpleServiceRepo;


    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;


    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public FuncionarioClaveEntidadDTO modificarFuncionarioClaveEntidad(FuncionarioClaveEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        FuncionarioClaveEntidadDTO respuesta = sessionFacadeAFS
                .consultarFuncionarioClaveEntidad(peticion.getIdFuncionarioEntidad());
        FuncionarioClaveEntidadDTO original = SerializationUtils.clone(respuesta);
        FuncionarioClaveEntidadDTO auxiliar = sessionFacadeAFS
                .validarFuncionarioPorEntidadYFuncion(peticion.getCodigoEntidad(), peticion.getIdLsFuncion());
        if (respuesta != null) {
            if (auxiliar != null) {
                if (Objects.equals(auxiliar.getIdFuncionarioEntidad(), respuesta.getIdFuncionarioEntidad())) {
                    respuesta = sessionFacadeAFS.guardarFuncionarioClaveEntidad(peticion);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_FUNCIONARIO_CLAVE_ENTIDAD_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    FuncionarioClaveEntidadDTO modificado = sessionFacadeAFS
                            .consultarFuncionarioClaveEntidad(peticion.getIdFuncionarioEntidad());
                    //3 Mayo
                    auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_MODIFICAR_FUNCIONARIOS);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_FUNCIONARIO_CLAVE_ENTIDAD,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta = sessionFacadeAFS.guardarFuncionarioClaveEntidad(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_FUNCIONARIO_CLAVE_ENTIDAD_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                FuncionarioClaveEntidadDTO modificado = sessionFacadeAFS
                        .consultarFuncionarioClaveEntidad(peticion.getIdFuncionarioEntidad());
                //3 Mayo
                auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_MODIFICAR_FUNCIONARIOS);

            }

        } else {
            respuesta = new FuncionarioClaveEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

}
