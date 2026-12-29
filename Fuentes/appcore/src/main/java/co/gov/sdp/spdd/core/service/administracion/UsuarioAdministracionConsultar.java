package co.gov.sdp.spdd.core.service.administracion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.IUsuarioAdmnistracionConsultar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.MetodosRest;

/**
 * Implementacion de las funcionalidades de consulta para el modulo de
 * administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class UsuarioAdministracionConsultar implements IUsuarioAdmnistracionConsultar {

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> metodosRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    HttpServletRequest request;

    @Override
    public GenericoDTO consultarUsuario(UsuariosDTO peticion) throws SpddExceptions, JsonProcessingException {

        GenericoDTO respuesta = new GenericoDTO();
        metodosRest.agregarToken(peticion.getToken());
        RespuestaApiDTO<UsuariosSeguridadDTO> lista = metodosRest.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarTodosLosUsuarios?aplicacion=SPDD",
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                });

        respuesta.setLstObjectsDTO(new ArrayList<>(lista.getObjetos()));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosUsuarioEntidadFiltrado(UsuarioEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarUsuarioEntidadPorFiltro(peticion);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        usuario.agregarToken(token.substring(6));

        TypeReference<List<UsuarioEntidadDTO>> typeUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = mapper.convertValue(respuesta.getLstObjectsDTO(), typeUsuarioEntidadDTO);

        boolean entidadDelUsuarioGuardada = false;

        RespuestaApiDTO<UsuariosSeguridadDTO> usuarios = usuario.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/usuarios/consultarUsuarioPorNombreUsuario/"
                        + peticion.getCodigoUsuarioBusqueda(),
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                });

        String codigoEntidadDelUsuario = usuarios.getObjetos().get(0).getSegEntidad().getCodigoDistrital();
        EntidadDTO entidadAux = sessionFacadeAFS.consultarEntidad(codigoEntidadDelUsuario);
        for (UsuarioEntidadDTO usuarioEntidadDTOAux : listaUsuarioEntidadDTO) {

            if (codigoEntidadDelUsuario != null && usuarioEntidadDTOAux.getCodigoEntidad().equals(codigoEntidadDelUsuario)) {
                entidadDelUsuarioGuardada = true;
            }

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + usuarioEntidadDTOAux.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            usuarioEntidadDTOAux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

        }

        if (codigoEntidadDelUsuario != null && !entidadDelUsuarioGuardada) {
            UsuarioEntidadDTO usuarioEntidadDTOAux = new UsuarioEntidadDTO();
            usuarioEntidadDTOAux.setCodigoUsuario(peticion.getCodigoUsuarioBusqueda());
            usuarioEntidadDTOAux.setCodigoEntidad(codigoEntidadDelUsuario);
            usuarioEntidadDTOAux.setModificarDatos(0L);
            usuarioEntidadDTOAux.setIdLsClasificacionEntidad(entidadAux.getIdLsClasificacion());
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + usuarioEntidadDTOAux.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            usuarioEntidadDTOAux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

            listaUsuarioEntidadDTO.add(usuarioEntidadDTOAux);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaUsuarioEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_USUARIO_ADMINISTRACION, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarUsuarioPorRol(UsuariosDTO peticion) throws SpddExceptions {
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        metodosRest.agregarToken(token.substring(6));
        HashMap<String, Object> mapaUsuario = new HashMap<>();
        mapaUsuario.put("nombreRoles", peticion.getNombreRoles());
        mapaUsuario.put("aplicacion", peticion.getAplicacion());
        mapaUsuario.put("entidad", peticion.getEntidad());

        GenericoDTO respuesta = new GenericoDTO();
        try {
            String parametro = "";
            parametro = mapper.writeValueAsString(mapaUsuario);

            RespuestaApiDTO<UsuariosSeguridadDTO> lista = metodosRest.post(parametro, new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarusuariosporrol");

            respuesta.setLstObjectsDTO(new ArrayList<>(lista.getObjetos()));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } catch (Exception e) {
            respuesta.setLstObjectsDTO(new ArrayList<>());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosUsuarioEntidadFiltradoSoloAsignadas(UsuarioEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarUsuarioEntidadPorFiltro(peticion);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        usuario.agregarToken(token.substring(6));

        TypeReference<List<UsuarioEntidadDTO>> typeUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = mapper.convertValue(respuesta.getLstObjectsDTO(), typeUsuarioEntidadDTO);

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTODistinct = listaUsuarioEntidadDTO.stream()
                .distinct()
                .collect(Collectors.toList());

        for (UsuarioEntidadDTO usuarioEntidadDTOAux : listaUsuarioEntidadDTODistinct) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + usuarioEntidadDTOAux.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            usuarioEntidadDTOAux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaUsuarioEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_USUARIO_ADMINISTRACION, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }
}
