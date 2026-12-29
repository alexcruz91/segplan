package co.gov.sdp.spdd.core.service.administracion;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.IReporteEntidadAdministracionModificar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que implementa los servicios de ReporteEntidadAdministracionModificar
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
@Service
public class ReporteEntidadAdministracionModificar implements IReporteEntidadAdministracionModificar {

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
    public GenericoDTO modificarReporteEntidad(ReporteEntidadDTO reporte) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        usuario.agregarToken(token.substring(6));

        TypeReference<List<UsuarioEntidadDTO>> typeUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = mapper.convertValue(respuesta.getLstObjectsDTO(), typeUsuarioEntidadDTO);

        boolean entidadDelUsuarioGuardada = false;

        RespuestaApiDTO<UsuariosSeguridadDTO> usuarios = usuario.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/usuarios/consultarUsuarioPorNombreUsuario/"
                        + reporte.getCodigoSector(),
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
            usuarioEntidadDTOAux.setCodigoUsuario(reporte.getCodigoSector());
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

}
