package co.gov.sdp.spdd.core.pa.controller.paubicacion;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.icontroller.paubicacion.IPAUbicacionController;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion del controlador de Ubicacion de PA
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@CrossOrigin
@RestController
public class PaUbicacionController implements IPAUbicacionController {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Inyección del service de registro
     */
    @Autowired
    IPAUbicacionConsultarService paUbicacionConsultarService;

    @Autowired
    IPAUbicacionRegistrarService paUbicacionRegistrarService;

    @Autowired
    IPAUbicacionEliminarService paUbicacionEliminarService;

    @Autowired
    IPAUbicacionModificarService paUbicacionModificarService;

    @Autowired
    IPAUbicacionSingletonService paUbicacionSingletonService;

    /**
     * Metodo privado que permite asignar los valores necesarios para mostrar el
     * mensaje correspondiente en cada uno de los casos para la respuesta de las
     * peticiones
     *
     * @param respuesta             objeto al cual se le va a setiar el mensaje
     * @param codigoRespuesta       objeto de tipo Integer que representa el codigo
     *                              de la respuesta
     * @param msgRespuesta          String que representa el mensaje de respuesta
     *                              que se va a retornar
     * @param paqueteMensaje        objeto de tipo PaqueteMensajeEnum que representa
     *                              el paquete donde se encuentra el mensaje
     * @param lenguaje              String contiene el lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));
        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    /**
     * Metodo privado que permite asignar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       String contiene el lenguaje, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_PA_ACTIVIDAD_ASOCIADA_POR_ID)
    @Override
    public PaActividadAsociadaGeoDTO consultarActividadAsociadaPorIdActividad(@PathVariable("id") Long idPaActividad) {
        PaActividadAsociadaGeoDTO respuesta = new PaActividadAsociadaGeoDTO();
        try {
            respuesta = paUbicacionConsultarService
                    .consultarActividadAsociadaPorIdActividad(idPaActividad);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_GEO_TEMATIC_TX)
    @Override
    public GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paUbicacionConsultarService
                    .consultarTodasLasTematicasGeo();
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_PA_UBICACIONES_INFO_GEO_POR_ID_ACTIVIDAD)
    @Override
    public GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(@PathVariable("id") Long idPaActividad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paUbicacionConsultarService
                    .consultarTodasLasUbicacionesConInfoGeoPorIdActividad(idPaActividad);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_REGISTRAR_PA_ACT_UBICACION)
    @Override
    public PaActUbicacionDTO registrarUbicacionDeActividad(@RequestBody PaActUbicacionDTO peticion) {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paUbicacionRegistrarService.registrarUbicacionDeActividad(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_ELIMINAR_UBICACION_POR_ACTIVIDAD)
    @Override
    public GenericoDTO eliminarUbicacionDeActividad(@PathVariable("id") Long id) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paUbicacionEliminarService.eliminarUbicacionDeActividad(id);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_PA_UBICACION_POR_ID)
    @Override
    public PaActUbicacionDTO consultarPaActiUbicacionPorIdPaUbicacion(@PathVariable("id") Long idPaUbicacion) {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paUbicacionConsultarService.consultarUbicacionPorIdPaUbicacion(idPaUbicacion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_MODIFICAR_PA_ACT_UBICACION)
    @Override
    public PaActUbicacionDTO modificarPaActUbicacion(@RequestBody PaActUbicacionDTO peticion) {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paUbicacionModificarService.modificarPaActUbicacion(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_NOTIFICACION_AGREGAR_UBICACION)
    @Override
    public PaActUbicacionDTO notificacionAgregarUbicacion(@RequestBody PaActUbicacionDTO peticion) {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paUbicacionRegistrarService.notificacionAgregarUbicacion(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_NOTIFICACION_RECHAZAR_UBICACION)
    @Override
    public PaActUbicacionDTO notificacionRechazoUbicacion(@RequestBody PaActUbicacionDTO peticion) {
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        try {
            respuesta = paUbicacionRegistrarService.notificacionRechazoUbicacion(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTA_GEO)
    @Override
    public GenericoDTO ejecutarSqlGEO(@RequestBody GeoQueryDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paUbicacionConsultarService.ejecutarSqlGEO(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_CARGAR_META_PLAN)
    @Override
    public RespuestaDTO cargarMetaPlan(@RequestBody PaActUbicacionDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paUbicacionConsultarService.cargarMetaPlan(peticion.getIdPaActividad(), peticion.getIdPaUbicacion());
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_GUARDAR_USUARIO_SINGLETON)
    @Override
    public RespuestaDTO guardarUsuarioMemoriaSingleton(@RequestBody PaUbicacionUsuarioDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paUbicacionSingletonService.guardarDatosUsuario(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_CONSULTAR_ELIMINAR_USUARIO_SINGLETON)
    @Override
    public RespuestaDTO consultarEliminarUsuarioMemoriaSingleton(@RequestBody PaUbicacionUsuarioDTO peticion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = paUbicacionSingletonService.obtenerDatosUsuario(peticion.getUsuario());
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PaUbicacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLER_OBTENER_AVANCE_RECURSO_PROY_PX_POR_IDS)
    @Override
    public List<PaAvanceRecursoProyPx> obtenerAvanceRecursoProyPx(@RequestBody PaActUbicacionDTO peticion) {
        try {
            return paUbicacionConsultarService.obtenerAvanceRecursoProyPx(peticion);
        } catch (Exception e) {
            e.printStackTrace();
            PaAvanceRecursoProyPx obj = new PaAvanceRecursoProyPx();
            obj.setError(e.toString());
            List<PaAvanceRecursoProyPx> respuesta = new ArrayList<>();
            respuesta.add(obj);
            return respuesta;
        }
    }
}
