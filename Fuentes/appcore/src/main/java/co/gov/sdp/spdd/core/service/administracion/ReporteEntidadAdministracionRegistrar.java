package co.gov.sdp.spdd.core.service.administracion;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.iservice.administracion.IReporteEntidadAdministracionRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.MetodosRest;

/**
 * Clase que implementa los servicios de ReporteEntidadAdministracionRegistrar
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
@Service
public class ReporteEntidadAdministracionRegistrar implements IReporteEntidadAdministracionRegistrar {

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
    public GenericoDTO registrarReporteEntidad(ReporteEntidadDTO reporte) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        metodosRest.agregarToken(reporte.getToken());
        RespuestaApiDTO<UsuariosSeguridadDTO> lista = metodosRest.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarTodosLosUsuarios?aplicacion=SPDD",
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                });

        respuesta.setLstObjectsDTO(new ArrayList<>(lista.getObjetos()));

        return respuesta;
    }

}
