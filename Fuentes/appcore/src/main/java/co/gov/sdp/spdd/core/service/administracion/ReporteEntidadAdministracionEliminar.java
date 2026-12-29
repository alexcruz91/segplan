package co.gov.sdp.spdd.core.service.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.IReporteEntidadAdministracionEliminar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Clase que implementa los servicios de ReporteEntidadAdministracionEliminar
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
@Service
public class ReporteEntidadAdministracionEliminar implements IReporteEntidadAdministracionEliminar {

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
    public GenericoDTO eliminarReporteEntidad(ReporteEntidadDTO reporte) {
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        metodosRest.agregarToken(token.substring(6));
        HashMap<String, Object> mapaUsuario = new HashMap<>();
        mapaUsuario.put("codigoDistrital", reporte.getCodigoDistrital());
        mapaUsuario.put("nombre", reporte.getNombre());
        mapaUsuario.put("codigoSector", reporte.getCodigoSector());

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

}
