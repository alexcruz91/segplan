package co.gov.sdp.spdd.web.pa.controller.programacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoQueryDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregaAnuaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para programacion ubicacion datos ubicacion
 * @author Jose Alvaro Rodriguez Botero
 * @version 1.0 09/04/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ProgramacionUbicacionDatosUbicacionController {


    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<RespuestaDTO> listarespuesta;

    @Autowired
    MetodosRest<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;

    @Autowired
    MetodosRest<BpProyInvActividadDTO> listaBpProyInvActividad;

    @Autowired
    MetodosRest<PaActUbiDesagregaAnuaDTO> listaPaActUbiDesagregaAnua;

    @Autowired
    MetodosRest<GeoQueryDTO> listaGeoQuery;

    @Autowired
    private ObjectMapper mapper;

    /**
     * Implementación del metodo para ejecutar sql geo
     * @param peticion      objeto GeoQueryDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/paubicacionConsulta_geo")
    @ResponseBody
    public GenericoDTO ejecutarSqlGEO(GeoQueryDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_CONSULTA_GEO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para cargar meta plan
     * @param peticion      objeto PaActUbicacionDTO
     * @return objeto listarespuesta con la información correspondiente
     */
    @PostMapping("/cargarMetaPlan")
    @ResponseBody
    public RespuestaDTO cargarMetaPlan(PaActUbicacionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listarespuesta.post(parametro, new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_CARGAR_META_PLAN,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar programacion ubicacion datos ubicacion
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/programacionubicaciondatosubicacioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
