package co.gov.sdp.spdd.core.controller.administracion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.icontroller.administracion.IEntidadAdministracionController;
import co.gov.sdp.spdd.core.ip.controller.ipplandistrital.IPPlanDistritalController;
import co.gov.sdp.spdd.core.iservice.administracion.IBancoDeProyectoConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.IEntidadAdministracionConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.IEntidadAdministracionEliminar;
import co.gov.sdp.spdd.core.iservice.administracion.IEntidadAdministracionRegistrar;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Clase para manejar las peticiones relacionadas con entidades o alcaldias para
 * el modulo administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@RestController
public class EntidadAdministracionController implements IEntidadAdministracionController {

    // Servicio de consulta para entidad
    @Autowired
    IEntidadAdministracionConsultar consultar;

    @Autowired
    IBancoDeProyectoConsultar consultarBanco;
    // Servicio de eliminacion para entidad
    @Autowired
    IEntidadAdministracionEliminar eliminar;

    // Servicio de registro para entidad
    @Autowired
    IEntidadAdministracionRegistrar registrar;

    @Autowired
    SPDDLogger spddLogger;


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_ASIGNAR_ENTIDAD)
    @Override
    public UsuarioEntidadDTO asignarEntidad(@RequestBody UsuarioEntidadDTO peticion) throws SpddExceptions, JsonProcessingException {
        return registrar.asignarUsuarioEntidad(peticion);
    }


    /**
     * Implementacion del metodo crearEntidad
     *
     * @param peticion Objeto DTO que contiene la informacion de la entidad
     * @return una respuesta que contiene los campos que se crearon o un mensaje de fracaso
     * @throws JsonProcessingException xcepcion validar JSON
     */
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CREAR_ENTIDAD)
    public EntidadDTO crearEntidad(@RequestBody EntidadDTO peticion) throws JsonProcessingException {
        EntidadDTO respuesta = new EntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.crearEntidadCamposValidacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarEntidad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = registrar.crearEntidad(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                respuesta.setLstCampoValidacion(resultadoValidacion.getMsgCampoValidacion());
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(respuesta.getMsgRespuesta(), respuesta.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_ERROR, ComponenteGestionUsuarioController.class);
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGestionUsuarioController.class);
        }
        return respuesta;
    }


    /**
     * Implementacion del metodo removerAsignacionEntidad
     *
     * @param peticion Objeto DTO que contiene la informacion del usuario al
     *                 cual removerle la asignacion la entidad y la entidad de inversion a
     *                 remover
     * @return un objeto que contiene una respuesta de exito o fracaso
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_DELETE_REMOVER_ENTIDAD)
    public UsuarioEntidadDTO removerAsignacionEntidad(@RequestBody UsuarioEntidadDTO peticion) throws JsonProcessingException {
        UsuarioEntidadDTO respuesta = new UsuarioEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.removerUsuarioEntidadCamposValidacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarUsuarioEntidad(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = eliminar.removerUsuarioEntidad(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                respuesta.setLstCampoValidacion(resultadoValidacion.getMsgCampoValidacion());
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(respuesta.getMsgRespuesta(), respuesta.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_ERROR, EntidadAdministracionController.class);
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    /**
     * Implementacion del metodo obtenerEntidadesAsignados
     *
     * @param peticion objeto de tipo UsuariosDTO que contiene el usuario para consultar
     * @return un objeto que contiene el listado de las entidades encontradas filtradas
     */
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS)
    public GenericoDTO obtenerEntidadesAsignados(@RequestBody UsuariosDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadAsignadas(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);

        }
        return respuesta;
    }


    /**
     * Implementacion del metodo obtenerEntidadesDisponibles
     *
     * @return un objeto que contiene el listado de las entidades encontradas en estado disponible
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_DISPONIBLES)
    public GenericoDTO obtenerEntidadesDisponibles() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadTodos();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }


    /**
     * Implementacion del metodo obtenerEntidadesTodas
     *
     * @return un objeto que contiene el listado de las entidades encontradas
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS)
    public GenericoDTO obtenerEntidadesTodas() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadTodos();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));

            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping("consultar_banco")
    @Override
    public GenericoDTO obtenerTodosBancoProyectos() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultarBanco.obtenerTodos();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping("/administracion/obtener_por_id/{codigo}")
    @Override
    public EntidadDTO obtenerPorId(@PathVariable("codigo") String codigo) {
        EntidadDTO respuesta = new EntidadDTO();
        try {
            respuesta = consultar.obtenerPorId(codigo);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_REGISTRAR_AUDITORIA_LOGIN)
    @Override
    public GenericoDTO registrarAuditoriaLogin(@RequestBody AuditoriaLoginLogout auditoriaLoginLogout) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = registrar.registrarAuditoriaLogin(auditoriaLoginLogout);
        } catch (JsonProcessingException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping("/administracion/obtener_por_nombre/{nombre}")
    @Override
    public EntidadDTO obtenerPorCodigoEntidad(@PathVariable("nombre") String nombre) {
        EntidadDTO respuesta = new EntidadDTO();
        try {
            respuesta = consultar.obtenerPorCodigoEntidad(nombre);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_VALIDAR_Y_REGISTRAR_ENTIDAD)
    @Override
    public EntidadDTO validarYRegistrarEntidadNoExistente(@PathVariable("codigo") String codigo) {
        EntidadDTO respuesta = new EntidadDTO();
        try {
            respuesta = consultar.validarYRegistrarEntidadNoExistente(codigo);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener las Entidades Asignados Localidades
     *
     * @param peticion objeto de tipo UsuariosDTO que contiene la informacin del usurio para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene el listado de las entidades filtradas
     */
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_ENTIDADES_LOCALIDADES_ASIGNADOS)
    public GenericoDTO obtenerEntidadesAsignadosLocalidades(@RequestBody UsuariosDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadLocalidadAsignadas(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);

        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener Entidades Por Usuario Y Sector
     *
     * @param nombreUsuario String que contien el nombre del usurio para filtrar la consulta
     * @param idArgumento   String que contiene el id del Argumento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene el listado de las entidades filtradas
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_POR_SECTOR_USUARIO)
    public GenericoDTO obtenerEntidadesPorUsuarioYSector(@PathVariable("stringNombreU") String nombreUsuario, @PathVariable("idArgumento") String idArgumento) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadPorUsuarioYSector(nombreUsuario, idArgumento);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);

        }
        return respuesta;
    }

    /**
     * Metodo que permite consultar Alcaldias Locales
     *
     * @return un objeto de tipo GenericoDTO que contiene las alcaldias locales
     * @throws SpddExceptions excepcion general de Segplan
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES)
    public GenericoDTO consultarAlcaldiasLocales() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.consultarAlcaldiasLocales();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ADSCRITAS)
    @Override
    public RespuestaDTO consultarEntidadesAdscritas(@PathVariable("sector") String sector) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = consultar.consultarEntidadesAdscritas(sector);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL)
    @Override
    public GenericoDTO obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocal() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocal();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_DISTRITALES_TRANSVERSALES)
    @Override
    public GenericoDTO obtenerEntidadesDistritalesTemaTransversal(@RequestBody GenericoDTO genericoDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadesDistritalesTemaTransversal(genericoDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ALCALDIAS_DISTRITALES_TRANSVERSALES)
    @Override
    public GenericoDTO obtenerEntidadesAlcaldiasTemaTransversal(@RequestBody GenericoDTO genericoDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadesAlcaldiasTemaTransversal(genericoDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_ENTIDADES_TRANSVERSALES)
    @Override
    public GenericoDTO obtenerTodasEntidadesTemaTransversal(@RequestBody GenericoDTO genericoDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodasEntidadesTemaTransversal(genericoDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_ENTIDADES_ALCALDIAS)
    @Override
    public GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacion() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodasEntidadIgualesAIdLsClasificacion();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODAS_LAS_ENTIDADES_ORDEN_DESC)
    @Override
    public GenericoDTO listarTodasLasEntidadesDesc() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.listarTodasLasEntidadesDesc();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODAS_LAS_ENTIDADES_POR_SECTOR)
    @Override
    public GenericoDTO consultarTodosEntidadesPorSector(@PathVariable("sector") String sector) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.consultarTodosEntidadesPorSector(sector);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_OBTENER_ENTIDAD_POR_CLASIFICACION_SECTOR)
    @Override
    public GenericoDTO obtenerEntidadesAlcaldiasPorClasificacionSector(@PathVariable String sector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadesPorClasificacionSector(sector);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_OBTENER_ENTIDAD_DISTRITALES_POR_CLASIFICACION_SECTOR)
    @Override
    public GenericoDTO obtenerEntidadesDistritalesPorClasificacionSector(@PathVariable String sector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerEntidadesDistritalesPorClasificacionSector(sector);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_ENTIDADES_POR_POLITICA_PUBLICA_ID_PDD)
    @Override
    public GenericoDTO obtenerTodasEntidadesPorPoliticaPulicaIdPdd(@RequestBody GenericoDTO genericoDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodasEntidadesPorPoliticaPulicaIdPdd(genericoDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODAS_ENTIDADES_DISTRITALES_POR_EQUIPAMIENTO)
    @Override
    public GenericoDTO obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocalPorEquipamiento(@RequestBody ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_ENTIDADES_ALCALDIAS_EQUIPAMIENTO)
    @Override
    public GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacionPorEquipamiento(@RequestBody ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = consultar.obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(reportesParamsDTO);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, EntidadAdministracionController.class);
        }
        return respuesta;
    }


}
