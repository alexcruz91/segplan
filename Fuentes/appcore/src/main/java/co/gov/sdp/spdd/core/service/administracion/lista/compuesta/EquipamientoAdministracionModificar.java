package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IEquipamientoAdministracionModificar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArgumentoListaSimpleServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEquipamientoServiceRepo;
import co.gov.sdp.spdd.data.mapper.EquipamientoMapper;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * Implementacion de las funcionalidades de modificacion para el modulo de
 * administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class EquipamientoAdministracionModificar implements IEquipamientoAdministracionModificar {

    // Servicio Repositorio de eEquipamiento
    @Autowired
    IEquipamientoServiceRepo equipamientoServiceRepo;

    // Servicio Repositorio de argumento lista simple
    @Autowired
    IArgumentoListaSimpleServiceRepo argumentoListaSimpleServiceRepo;

    // Mapper de estructura meta
    @Autowired
    EquipamientoMapper equipamientoMapper;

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
    public EquipamientoDTO modificarEquipamiento(EquipamientoDTO equipamientoDTO) throws SpddExceptions, JsonProcessingException {

        EquipamientoDTO respuesta = new EquipamientoDTO();
        EquipamientoDTO entidad = sessionFacadeAFS.consultarEquipamiento(equipamientoDTO.getIdEquipamento());
        if (entidad != null && entidad.getIdEquipamento() > 0) {

            EquipamientoDTO equipamentoAux1 = sessionFacadeAFS.buscarSectorYCategoria(equipamientoDTO.getIdLsSector(),
                    equipamientoDTO.getIdLsCategoria());

            EquipamientoDTO equipamentoAux2 = sessionFacadeAFS.consultarEquipamentoPorNombre(equipamientoDTO.getNombre());

            if (entidad.getIdEquipamento().equals(equipamentoAux1.getIdEquipamento())) {
                if (equipamentoAux2.getIdEquipamento() != null && !Objects.equals(equipamentoAux2.getIdEquipamento(), entidad.getIdEquipamento())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.EQUIPAMENTO_VALIDACION_NOMBRE_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, equipamientoDTO.getLenguaje()));
                } else {
                    respuesta = sessionFacadeAFS.modificarEquipamiento(equipamientoDTO);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTUALIZAR_LISTA_COMPUESTA,
                                    PaqueteMensajeEnum.MENSAJES, equipamientoDTO.getLenguaje()));
                    EquipamientoDTO modificado = sessionFacadeAFS.consultarEquipamiento(equipamientoDTO.getIdEquipamento());
                    //3 Mayo
                    auditoria.crearAuditoria(entidad.toString(), auditoria.obtenerDiferencias(entidad,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_ACTUALIZAR_EQUIPAMIENTOS);
                }
            } else {
                if (equipamentoAux2.getIdEquipamento() != null && !equipamentoAux2.getIdEquipamento().equals(entidad.getIdEquipamento())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.EQUIPAMENTO_VALIDACION_NOMBRE_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, equipamientoDTO.getLenguaje()));
                } else {
                    respuesta = sessionFacadeAFS.guardarEquipamiento(equipamientoDTO);
                    if (respuesta.getIdEquipamento() != null) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTUALIZAR_LISTA_COMPUESTA,
                                        PaqueteMensajeEnum.MENSAJES, equipamientoDTO.getLenguaje()));
                        EquipamientoDTO modificado = sessionFacadeAFS.consultarEquipamiento(equipamientoDTO.getIdEquipamento());
                        //3 Mayo
                        auditoria.crearAuditoria(entidad.toString(), auditoria.obtenerDiferencias(entidad,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_ACTUALIZAR_EQUIPAMIENTOS);

                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                PaqueteMensajeEnum.MENSAJES, equipamientoDTO.getLenguaje()));
                    }
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, equipamientoDTO.getLenguaje()));
        }
        return respuesta;
    }
}
