package co.gov.sdp.spdd.core.service.administracion;

import java.util.Arrays;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.AuditoriaLoginLogout;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.IEntidadAdministracionRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArgumentoListaSimpleServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IBancoDeProyectoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEntidadServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IUsuarioEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUsuarioEntidadRepo;
import co.gov.sdp.spdd.data.mapper.EntidadMapper;
import co.gov.sdp.spdd.data.mapper.UsuarioEntidadMapper;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.BancoDeProyectos;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.afs.UsuarioEntidad;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Implementacion de las funcionalidades de registro para el modulo de
 * administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class EntidadAdministracionRegistrar implements IEntidadAdministracionRegistrar {

    // Repositorio de usuario entidad
    @Autowired
    IUsuarioEntidadServiceRepo usuarioEntidadServiceRepo;

    @Autowired
    IUsuarioEntidadRepo repo;

    // Repositorio de entidad
    @Autowired
    IEntidadServiceRepo entidadServiceRepo;

    // Repositorio de banco
    @Autowired
    IBancoDeProyectoServiceRepo bancoDeProyectoServiceRepo;

    // Repositorio de banco
    @Autowired
    IArgumentoListaSimpleServiceRepo argumentoListaSimpleServiceRepo;

    // Mapper de entidad
    @Autowired
    EntidadMapper entidadMapper;

    // Mapper de usuario entidad
    @Autowired
    UsuarioEntidadMapper usuarioEntidadMapper;

    @Autowired
    SPDDLogger spddLogger;

    /**
     *
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Override
    public EntidadDTO crearEntidad(EntidadDTO peticion) throws JsonProcessingException {
        BancoDeProyectos bancoDeProyectos = bancoDeProyectoServiceRepo.obtener(peticion.getIdBancoProyecto());
        ArgumentoListaSimple idLsAsociacion = argumentoListaSimpleServiceRepo.obtener(peticion.getIdLsAsociacion());
        ArgumentoListaSimple idLsClasificacion = argumentoListaSimpleServiceRepo
                .obtener(peticion.getIdLsClasificacion());
        EntidadDTO respuesta = new EntidadDTO();
        EntidadDTO nueva = new EntidadDTO();
        if (bancoDeProyectos == null || bancoDeProyectos.getIdBancoProyecto() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_BANCO_DE_PROYECTOS_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        if (idLsAsociacion == null || idLsAsociacion.getIdArgumento() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_ASOCIACION_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        if (idLsClasificacion == null || idLsClasificacion.getIdArgumento() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_CLASIFICACION_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        Entidad entidadAnte = entidadServiceRepo.obtener(peticion.getCodigoEntidad());

        EntidadDTO anterior = entidadMapper.entidadEntityToDTO(entidadAnte);
        Entidad entidad = entidadMapper.entidadDTOToEntity(peticion);
        nueva = entidadMapper.entidadEntityToDTO(entidadServiceRepo.guardar(entidad));
        respuesta = entidadMapper.entidadEntityToDTO(entidad);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_ENTIDAD_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        if (anterior == null) {
            //3 Mayo
            auditoria.crearAuditoria(nueva.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, "ACTUALIZAR_ENTIDADES");
        } else {
            //3 Mayo
            auditoria.crearAuditoria(anterior.toString(), auditoria.obtenerDiferencias(anterior, nueva), NHSPDDConstantes.TRANSACCION_CREAR_AFS, "ACTUALIZAR_ENTIDADES");
        }

        return respuesta;

    }

    @Override
    public UsuarioEntidadDTO asignarUsuarioEntidad(UsuarioEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        UsuarioEntidadDTO peticionOriginal = new UsuarioEntidadDTO();
        peticionOriginal.setCodigoUsuario(peticion.getCodigoUsuario());

        UsuarioEntidadDTO respuesta = new UsuarioEntidadDTO();
        List<UsuarioEntidad> lista = usuarioEntidadServiceRepo.obtenerPorUsuario(peticion.getCodigoUsuario());
        String concatenador2 = "";
        StringBuilder entidadesConcatenadas = new StringBuilder();
        for (UsuarioEntidad usuarioEntidad : lista) {
            peticionOriginal.setCodigoEntidad(usuarioEntidad.getCodigoEntidad().getCodigoEntidad());
            entidadesConcatenadas.append(usuarioEntidad.getCodigoEntidad()).append(concatenador2);
            concatenador2 = ", ";
        }
        peticionOriginal.setStringConcatenado(entidadesConcatenadas.toString());

        if (!lista.isEmpty()) {
            repo.deleteAll(lista);
        }
        String[] split = peticion.getStringConcatenado().split(";");
        String[] modificar = peticion.getStringModificar().split(";");

        List<String> modificarList = Arrays.asList(modificar);

        StringBuilder codigoEntidadesInexistentes = new StringBuilder();
        String concatenador = "";

        for (String s : split) {
            EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(s);
            if (!"".equals(s)) {
                if (entidadDTO == null || entidadDTO.getCodigoEntidad() == null) {
                    codigoEntidadesInexistentes.append(String.format("%s%s", concatenador, s));
                    concatenador = ", ";
                } else {
                    peticion.setCodigoEntidad(s);
                    UsuarioEntidad usuarioEntidad = usuarioEntidadMapper.usuarioEntidadDTOToEntity(peticion);
                    usuarioEntidad.setModificarDatos(0L);
                    if (!s.isEmpty()) {
                        if (modificarList.contains(s)) {
                            usuarioEntidad.setModificarDatos(1L);
                        }

                        usuarioEntidadServiceRepo.guardar(usuarioEntidad);
                    }
                }
            }

        }

        if ("".equals(codigoEntidadesInexistentes.toString())) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASIGNAR_USUARIO_ENTIDAD_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(peticionOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, "ASIGNAR_ENTIDADES");
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDADES_NO_EXISTENTES_BD_SEGPLAN,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()), codigoEntidadesInexistentes));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO registrarAuditoriaLogin(
            AuditoriaLoginLogout auditoriaLoginLogout) throws JsonProcessingException {
        GenericoDTO respuesta = new GenericoDTO();
        auditoria.crearAuditoria(auditoriaLoginLogout.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS,
                NHSPDDConstantes.EVENTO_INICIAR_SESION);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        return respuesta;
    }
}
