package co.gov.sdp.spdd.core.bp.controller.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddPoliticaPublicaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.controller.handler.RequestHandlerController;
import co.gov.sdp.spdd.core.bp.icontroller.bpproyinv.IBPProyInvController;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvEliminarService;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvModificarService;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvRegistrarService;
import co.gov.sdp.spdd.core.ip.controller.ipformulacion.IPFormulacionController;
import co.gov.sdp.spdd.core.ip.controller.ipplandistrital.IPPlanDistritalController;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import com.fasterxml.jackson.core.JsonProcessingException;
import net.sf.jasperreports.engine.JRException;
import org.hibernate.exception.GenericJDBCException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.transaction.RollbackException;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/**
 * Controlador del modulo BP que se expone para ser consumido. Condensara los
 * Capítulos 8,9,10 y 11.
 *
 * @author DANIEL, BRYAN, SEBASTIAN, JEFFERSON
 * @version 1.0 01/04/2020
 */
@RestController
public class BPProyInvController implements IBPProyInvController {

    /**
     * Inyeccion del Service de registro
     */
    @Autowired
    IBPProyInvRegistrarService bPProyInvRegistrarService;

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IBPProyInvConsultarService bPProyInvConsultarService;

    /**
     * Inyeccion del Service de modificar
     */
    @Autowired
    IBPProyInvModificarService bPProyInvModificarService;

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IBPProyInvEliminarService bPProyInvEliminarService;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION)
    @Override
    public GenericoDTO consultarProyectoInversionTodos(@RequestBody BpProyectoInversionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarProyectoInversionTodos(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PAGINADO)
    @Override
    public GenericoDTO consultarProyectoInversionTodosPaginado(@RequestBody BpProyectoInversionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarProyectoInversionTodosPaginado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO9_REGISTRO)
    @Override
    public GenericoDTO consultarTodosProyectoInversionParaCapitulo9(@RequestBody BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosProyectoInversionParaCapitulo9(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO10_ACTUALIZACION)
    @Override
    public GenericoDTO consultarTodosProyectoInversionParaCapitulo10(@RequestBody BpProyectoInversionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosProyectoInversionParaCapitulo10(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO11_VERSIONAMIENTO)
    @Override
    public GenericoDTO consultarTodosProyectoInversionParaCapitulo11(@RequestBody BpProyectoInversionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosProyectoInversionParaCapitulo11(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_APORTE_CIUDADANO_SIN_RELACION_CON_PROYECTO_INVERSION)
    @Override
    public GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(@PathVariable("id") Long idProyecto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION)
    @Override
    public BpProyectoInversionDTO registrarProyectoInversionTABIndentificacionProyecto(@RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarProyectoInversionTABIndentificacionProyecto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarProyectoInversionTABIndentificacionProyecto(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarProyectoInversionIndentificacionProyecto(peticion);
            } else {

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_BP_APORTE_CIUDADANO_CARGADOS_POR_ARCHIVO_CON_BP_PROYECTO_INVERSION)
    @Override
    public BpProyInvAporteDTO registrarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion(@RequestBody BpProyInvAporteDTO peticion) {
        peticion.setIdProyAporte(null);
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvAporte();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvAporte(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvAporte(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BP_PROYECTO_INVERSION_POR_ID)
    @Override
    public BpProyectoInversionDTO consultarBpProyectoInversionPorId(@PathVariable("id") Long idProyecto) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyectoInversionPorId(idProyecto);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BP_PROYECTO_ID_INVERSION_SECCIONES_PENDIENTES)
    @Override
    public BpProyectoInversionDTO obtenerSeccionesPendientesActualizacionPorIdProy(@PathVariable("id") Long idProyecto) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerSeccionesPendientesActualizacionPorIdProy(idProyecto);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_APORTE_CIUDADANO)
    @Override
    public BpAporteCiudadanoDTO registrarBpAporteCiudadano(@RequestBody BpAporteCiudadanoDTO peticion) throws SpddExceptions {
        peticion.setIdAporte(null);
        peticion.setIdArchivo(peticion.getIdArchivo() == null ? -1 : peticion.getIdArchivo());
        BpAporteCiudadanoDTO respuesta = new BpAporteCiudadanoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpAporteCiudadano();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpAporteCiudadano(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBPAporteCiudadano(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_APORTE_POR_ID_PROYECTO_INVERSION)
    @Override
    public GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(@RequestBody BpProyInvAporteDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BP_APORTE_CIUDADANO_POR_ID)
    @Override
    public BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(@PathVariable("id") Long idAporte) {
        BpAporteCiudadanoDTO respuesta = new BpAporteCiudadanoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpAporteCiudadanoPorId(idAporte);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_APORTE)
    @Override
    public BpProyInvAporteDTO eliminarBpProyInvAporte(@PathVariable("id") Long idProyAporte) {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvAporte(idProyAporte);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_APORTE_CIUDADANO)
    @Override
    public BpAporteCiudadanoDTO modificarBpAporteCiudadano(@RequestBody BpAporteCiudadanoDTO peticion) {
        peticion.setIdArchivo(peticion.getIdArchivo() == null ? -1 : peticion.getIdArchivo());
        BpAporteCiudadanoDTO respuesta = new BpAporteCiudadanoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpAporteCiudadano();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpAporteCiudadano(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpAporteCiudadano(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_APORTE_CIUDADANO_CON_RELACION_CON_PORYECTO_INVERSION)
    @Override
    public GenericoDTO colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(@PathVariable("id") Long idProyecto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_APORTE_CIUDADANO_CARGADO_POR_ARCHIVO)
    @Override
    public GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(@PathVariable("id") Long idProyecto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(idProyecto);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION)
    @Override
    public BpProyectoInversionDTO modificarBpProyectoInversion(@RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvModificarService.modificarProyectoInversion(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_CAMPO_POAI)
    @Override
    public BpProyectoInversionDTO modificarBpProyectoInversionCampoPOAI(@RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvModificarService.modificarBpProyectoInversionCampoPOAI(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_FILTRO_BP_INICIATIVA_CIUDADANA_VIABLE)
    @Override
    public GenericoDTO consultarTodosBpIniciativaCiudadanaViablesFiltradas(@RequestBody BpIniciativaCiudadanaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaViablesFiltradas(peticion);
        } catch (SpddExceptions | ParseException e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_INICIATIVA_CIUDADANA_CON_RELACION_CON_PORYECTO_INVERSION)
    @Override
    public GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(@PathVariable("id") Long idProyecto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_BP_INICIATIVA_CIUDADANA_VIABLES_CON_BP_PROYECTO_INVERSION)
    @Override
    public BpProyInvIniciativaDTO registrarVariasBpIniciativasCiudadanasViablesConBpProyectoInversion(@RequestBody BpProyInvIniciativaDTO peticion) {
        peticion.setIdIniciativaInv(null);
        BpProyInvIniciativaDTO respuesta = new BpProyInvIniciativaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvIniciativa();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvIniciativa(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvIniciativa(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROYECTO_INVERSION)
    @Override
    public BpProyectoInversionDTO eliminarBpProyectoInversion(@PathVariable("id") Long idProyectoInversion) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyectoInversion(idProyectoInversion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_LOCALIZA)
    @Override
    public BpProyectoInversionDTO registrarBpProyectoInversionLocaliza(@RequestBody BpProyInvLocalizaYTerritorizacionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvRegistrarService.registrarBPProyectoInvLocaliza(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_ESPECIF)
    @Override
    public BpProyInvEspecifDTO registrarBpProyInvEspecif(@RequestBody BpProyInvEspecifDTO peticion) throws SpddExceptions {
        peticion.setIdProyObjEspecif(null);
        BpProyInvEspecifDTO respuesta = new BpProyInvEspecifDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvEspecif();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvEspecif(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvEspecif(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_META_PLAN)
    @Override
    public BpProyInvMetaPlanDTO registrarBpProyInvMetaPlan(@RequestBody BpProyInvMetaPlanDTO peticion) throws SpddExceptions {
        peticion.setIdProyMetaPlan(null);
        BpProyInvMetaPlanDTO respuesta = new BpProyInvMetaPlanDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvMetaPlan();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvMetaPlan(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvMetaPlan(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_PRODUCTO)
    @Override
    public BpProyInvProductoDTO registrarBpProyInvProducto(@RequestBody BpProyInvProductoDTO peticion) throws SpddExceptions {
        peticion.setIdProducto(null);
        BpProyInvProductoDTO respuesta = new BpProyInvProductoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvProducto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvProducto(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvProducto(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_PRODUCTO)
    @Override
    public BpProyInvProductoDTO modificarBpProyInvProducto(@RequestBody BpProyInvProductoDTO peticion){
        BpProyInvProductoDTO respuesta = new BpProyInvProductoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvProducto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvProducto(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvProducto(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_META_PLAN)
    @Override
    public BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(@RequestBody BpProyInvMetaPlanDTO peticion){
        BpProyInvMetaPlanDTO respuesta = new BpProyInvMetaPlanDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvMetaPlan();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvMetaPlan(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvMetaPlan(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_ACTIVIDAD)
    @Override
    public BpProyInvActividadDTO registrarBpProyInvActividad(@RequestBody BpProyInvActividadDTO peticion) throws SpddExceptions {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvActividad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvActividad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvActividad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_OBTENER_TODAS_FUENTES_FINANCIACION_PYOYECT)
    @Override
    public GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(@RequestBody BpProyInvFinanciaDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosProyInvFianciaPorIdProyInversionPaginado(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class);
        }

        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_REGISTRAR_FUENTE_FINANCIACION_PYOYECT)
    @Override
    public BpProyInvFinanciaDTO registrarBpProyInvFinancia(@RequestBody BpProyInvFinanciaDTO peticion) throws SpddExceptions {

        BpProyInvFinanciaDTO respuesta = new BpProyInvFinanciaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvFinancia();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvFinancia(peticion, camposAValidar);

        try {

            if (resultadoValidacion.esValido()) {

                respuesta = bPProyInvRegistrarService.registrarBpProyInvFinancia(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION)
    @Override
    public GenericoDTO consultarGruposEtarios(@RequestBody BpProyInvPoblacionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarGruposEtarios(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_GRUPO_ETARIO)
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(@PathVariable("idProyectoInversion") Long idProyectoInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerGrupoEtarioPorIdProyectoInversion(idProyectoInversion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @param idLsEtario ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_GRUPO_ETARIO_ID_LS_ETARIO)
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(@PathVariable("idProyectoInversion") Long idProyectoInversion, @PathVariable("idLsEtario") Long idLsEtario) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(idProyectoInversion, idLsEtario);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INV_POBLACION)
    @Override
    public GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(@RequestBody BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        BpProyInvPoblacionDTO respuestaAuxValidacionCampos = new BpProyInvPoblacionDTO();
        respuestaAuxValidacionCampos.setIdPoblacion(peticion.getIdPoblacion());
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.listarTodosBpProyInvEtnicoAsociadosABpProyInvPoblacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPoblacion(respuestaAuxValidacionCampos, camposAValidar);

        if (resultadoValidacion.esValido()) {
            try {
                respuesta = bPProyInvConsultarService.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion);
            } catch (SpddExceptions e) {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
            mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION)
    @Override
    public BpProyInvPoblacionDTO registrarBpProyInvPoblacionAsociadoAProyInversion(@RequestBody BpProyInvPoblacionDTO peticion) throws SpddExceptions {

        peticion.setIdPoblacion(null);
        BpProyInvPoblacionDTO respuesta = new BpProyInvPoblacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarProyInvPoblacionAsociadoAProyInv();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPoblacion(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvPoblacionAsociadoaProyInv(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_PROYECTO_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION)
    @Override
    public BpProyInvEtnicoDTO registrarBpProyInvEtnico(@RequestBody BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        peticion.setIdEtnico(null);
        BpProyInvEtnicoDTO respuesta = new BpProyInvEtnicoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarProyInvEtnico();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvEtnico(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvEtnico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_POBLACION)
    @Override
    public BpProyInvPoblacionDTO modificarBpProyInvPoblacion(@RequestBody BpProyInvPoblacionDTO peticion) throws SpddExceptions {

        BpProyInvPoblacionDTO respuesta = new BpProyInvPoblacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarProyInvPoblacionAsociadoAProyInv();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPoblacion(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvPoblacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_ETNICO)
    @Override
    public BpProyInvEtnicoDTO modificarBpProyInvEtnico(@RequestBody BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        BpProyInvEtnicoDTO respuesta = new BpProyInvEtnicoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarProyInvEtnicoAsociadoABpProyInvPoblacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvEtnico(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvEtnico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_POBLACION)
    @Override
    public BpProyInvPoblacionDTO eliminarBpProyInvPoblacion(@RequestBody BpProyInvPoblacionDTO peticion) throws SpddExceptions {

        BpProyInvPoblacionDTO respuesta = new BpProyInvPoblacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.eliminarProyInvPoblacionAsociadoAProyInv();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPoblacion(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvEliminarService.eliminarBpProyInvPoblacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_FILTRADO)
    @Override
    public GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(@RequestBody BpProyInvPoliticaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvPoliticaFiltrado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_POR_PROYECTO_NO_IN_UBICACION)
    @Override
    public GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(@RequestBody BpProyInvPoliticaDTO peticion) {
        GenericoDTO respuesta;
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyInvPoliticaPorProyectoNotInUbicacion(peticion);
        } catch (SpddExceptions e) {
            respuesta = new GenericoDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDD_POLITICA_PUBLICA_FILTRADO)
    @Override
    public GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(@RequestBody PddPoliticaPublicaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosPddPoliticaPublicaFiltrado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDD_POLITICA_PUBLICA)
    @Override
    public GenericoDTO consultarTodosPddPoliticaPublica(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosPddPoliticaPublica();

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENER_FECHA_ESTADO_REGISTRO_PROYECTO)
    @Override
    public BpProyectoInversionDTO obtenerFechaEstadoRegistro(@PathVariable("idProyecto") Long idProyInversion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerFechaEstadoRegistro(idProyInversion);

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPoliticaDTO registrarBpProyInvPolitica(@RequestBody BpProyInvPoliticaDTO peticion) {
        peticion.setIdProyPolitica(null);
        BpProyInvPoliticaDTO respuesta = new BpProyInvPoliticaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvPolitica();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPolitica(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvPolitica(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPoliticaDTO modificarBpProyInvPolitica(@RequestBody BpProyInvPoliticaDTO peticion) {
        BpProyInvPoliticaDTO respuesta = new BpProyInvPoliticaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvPolitica();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPolitica(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvPolitica(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPoliticaDTO eliminarBpProyInvPolitica(@PathVariable("id") Long idProyPolitica) {
        BpProyInvPoliticaDTO respuesta = new BpProyInvPoliticaDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvPolitica(idProyPolitica);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_LINEA)
    @Override
    public GenericoDTO consultarTodosBpProyInvLineaPorIdProyectoInversion(@PathVariable("id") Long idProyecto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvLineaPorIdProyectoInversion(idProyecto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvLineaDTO registrarBpProyInvLinea(@RequestBody BpProyInvLineaDTO peticion) {
        peticion.setIdProyLinea(null);
        BpProyInvLineaDTO respuesta = new BpProyInvLineaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvLinea();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvLinea(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvLinea(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvLineaDTO modificarBpProyInvLinea(@RequestBody BpProyInvLineaDTO peticion) {
        BpProyInvLineaDTO respuesta = new BpProyInvLineaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvLinea();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvLinea(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvLinea(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvLineaDTO eliminarBpProyInvLinea(@PathVariable("id") Long idProyLinea) {
        BpProyInvLineaDTO respuesta = new BpProyInvLineaDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvLinea(idProyLinea);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FINANCIA)
    @Override
    public BpProyInvFinanciaDTO eliminarProyInvFinanciaPorId(@RequestBody BpProyInvFinanciaDTO peticion) throws SpddExceptions {
        BpProyInvFinanciaDTO respuesta = new BpProyInvFinanciaDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarProyInvFinanciaPorId(peticion.getIdFuente());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_FUENTE_FINANCIACION)
    @Override
    public BpProyInvFinanciaDTO modificarFuenteFinanciacion(@RequestBody BpProyInvFinanciaDTO peticion) throws SpddExceptions {

        BpProyInvFinanciaDTO respuesta = new BpProyInvFinanciaDTO();
        try {
            respuesta = bPProyInvModificarService.modificarFuenteFinanciacion(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_OBTENER_TODAS_TERRITORIALIZACIONES_POR_PROYECTO)
    @Override
    public GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(@PathVariable("id") Long idProyecto) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyInvLocalizacionPorIdProyInv(idProyecto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_OBTENER_TODAS_UPL_POR_PROYECTO)
    @Override
    public GenericoDTO consultarBpProyInvUplPorIdProyInv(@PathVariable("id") Long idProyecto) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyInvUplPorIdProyInv(idProyecto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_OBTENER_TODOS_ARCHIVO_ARBOL_POR_PROYECTO)
    @Override
    public GenericoDTO obtenerBpProyInvFileArbolPorIdProy(@PathVariable("id") Long idProyecto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerBpProyInvFileArbolPorIdProy(idProyecto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_AGREGAR_BP_PROY_INV_FILE_ARBOL)
    @Override
    public BpProyInvFileArbolDTO guardarBpProyInvFileArbol(@RequestBody BpProyInvFileArbolDTO peticion) {
        BpProyInvFileArbolDTO respuesta = new BpProyInvFileArbolDTO();
        try {
            respuesta = bPProyInvRegistrarService.guardarBpProyInvFileArbol(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION)
    @Override
    public GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(@RequestBody BpProyInvPmrDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvPmrDTOFiltrado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPmrDTO registrarBpProyInvPmr(@RequestBody BpProyInvPmrDTO peticion) {
        peticion.setIdProyPmr(null);
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvPmr();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPmr(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvPmr(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPmrDTO modificarBpProyInvPmr(@RequestBody BpProyInvPmrDTO peticion) {
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvPmr();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvPmr(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvPmr(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPmrDTO eliminarBpProyInvPmr(@PathVariable("id") Long idProyPmr) {
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvPmr(idProyPmr);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvPmrDTO eliminarTodosBpProyInvPmrPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();

        try {
            respuesta = bPProyInvEliminarService.eliminarTodosBpProyInvPmrPorIdProyInversion(idProyInversion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_ETNICO)
    @Override
    public BpProyInvEtnicoDTO eliminarBpProyInvEtnico(@RequestBody BpProyInvEtnicoDTO peticion) throws SpddExceptions {

        BpProyInvEtnicoDTO respuesta = new BpProyInvEtnicoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.eliminarProyInvEtnicoAsociadoAProyInvPoblacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvEtnico(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvEliminarService.eliminarBpProyInvEtnico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_POTOBRA_CON_BPPROYECTOINVERSION_POR_IDPROYINVERSION)
    @Override
    public GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_RELACION_PA_POTOBRA_CON_BPPROYECTOINVERSION_POR_IDPROYINVERSION_Y_OBRAPOT)
    @Override
    public GenericoDTO potEstaAsociadoPA(@PathVariable("id") Long idProyInversion, @PathVariable("idObraPot") Long idObraPot) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.potEstaAsociadoPA(idProyInversion, idObraPot);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvObraPotDTO registrarBpProyInvObraPot(@RequestBody BpProyInvObraPotDTO peticion) {
        peticion.setIdPiObraPot(null);
        BpProyInvObraPotDTO respuesta = new BpProyInvObraPotDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvObraPot();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvObraPot(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvObraPot(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_ENFOQUE_GENERO_PROYECTO_INVERSION)
    @Override
    public BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(@RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarEnfoqueGeneroBpProyectoInversion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarModificarEnfoqueGeneroBpProyectoInversion(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarEnfoqueGeneroBpProyectoInversion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvObraPotDTO modificarBpProyInvObraPot(@RequestBody BpProyInvObraPotDTO peticion) {
        BpProyInvObraPotDTO respuesta = new BpProyInvObraPotDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvObraPot();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvObraPot(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvObraPot(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvObraPotDTO eliminarBpProyInvObraPot(@PathVariable("id") Long idPiObraPot) {
        BpProyInvObraPotDTO respuesta = new BpProyInvObraPotDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvObraPot(idPiObraPot);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_RELACION_POTOBRA_CON_BPPROYECTOINVERSION)
    @Override
    public BpProyInvObraPotDTO eliminarTodosBpProyInvObraPotPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        BpProyInvObraPotDTO respuesta = new BpProyInvObraPotDTO();

        try {
            respuesta = bPProyInvEliminarService.eliminarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVESPECIF_POR_IDPROYINVERSION)
    @Override
    public GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYINVESPECIF_POR_IDESPECIFICO)
    @Override
    public BpProyInvEspecifDTO eliminarBpProyInvEspecifPorIdEspecif(@PathVariable("idEspecifico") Long idEspecif) {
        BpProyInvEspecifDTO respuesta = new BpProyInvEspecifDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvEspecifPorIdEspecif(idEspecif);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_PDDMETAPRODUCTO_CON_BPPROYOBJESPECIF_POR_IDPROYOBJESPECIF)
    @Override
    public GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(@PathVariable("id") Long idProyObjEspecif) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(idProyObjEspecif);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYMETAPLAN_POR_ID)
    @Override
    public BpProyInvMetaPlanDTO eliminarBpProyInvMetaPlanPorId(@PathVariable("idProyMetaPlan") Long idProyMetaPlan) {
        BpProyInvMetaPlanDTO respuesta = new BpProyInvMetaPlanDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVPRODUCTO_POR_IDPROYMETAPLAN)
    @Override
    public GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(@PathVariable("id") Long idProyMetaPlan) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvProductoPorIdProyMetaPlan(idProyMetaPlan);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYPRODUCTO_POR_ID)
    @Override
    public BpProyInvProductoDTO eliminarBpProyInvProductoPorId(@PathVariable("idProducto") Long idProducto) {
        BpProyInvProductoDTO respuesta = new BpProyInvProductoDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvProductoPorId(idProducto);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVACTIVIDAD_POR_IDPRODUCTO)
    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(@PathVariable("id") Long idProducto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvActividadPorIdProducto(idProducto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_ACTIVIDAD)
    @Override
    public BpProyInvActividadDTO modificarBpProyInvActividad(@RequestBody BpProyInvActividadDTO peticion) {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvActividad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvActividad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvActividad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ACTIVIDAD_TIENE_PA_ASOCIADO)
    @Override
    public BpProyInvActividadDTO actividadTienePaAsociado(@RequestBody BpProyInvActividadDTO peticion) {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        try {
            respuesta = bPProyInvModificarService.actividadTienePaAsociado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROYECTO_INVERSION_ACTIVIDAD)
    @Override
    public BpProyInvActividadDTO eliminarBpProyInvActividad(@PathVariable("id") Long idActividad) {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvActividad(idActividad);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROYECTO_INVERSION_ACTIVIDAD_2)
    @Override
    public BpProyInvActividadDTO eliminarBpProyInvActividad(@RequestBody BpProyInvActividadDTO peticion) {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvActividad(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_RESPONSABLE_PROYECTO_INVERSION)
    @Override
    public BpProyectoInversionDTO modificarResponsableDelProyecto(@RequestBody BpProyectoInversionDTO peticion) {

        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarResponsableDelProyecto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarModificarResponsableDelProyecto(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarResponsableDelProyecto(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV)
    @Override
    public GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(@RequestBody BpProyInvComponenteDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV)
    @Override
    public BpProyInvComponenteDTO registrarBpProyInvComponenteAsociadosAProyectoInversion(@RequestBody BpProyInvComponenteDTO peticion) throws SpddExceptions {

        peticion.setIdComponenteInv(null);
        BpProyInvComponenteDTO respuesta = new BpProyInvComponenteDTO();

        Map<String, Boolean> camposAValidar;
        camposAValidar = NHSPDDCamposValidar.obtenerReglasValidacionBpProyInvComponenteNoAPP();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.obtenerReglasBpProyInvComponente(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvComponente(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PRODUCTO_ASOCIADOS_PROYECTO_INVERSION)
    @Override
    public GenericoDTO consultarTodosProductoPorIdProyInversion(@PathVariable("id") Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosProductoPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POSTERIOR_ASOCIADOS_A_PROY_INV)
    @Override
    public GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(@RequestBody BpProyInvPosteriorDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(peticion);

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_FUTURA_ASOCIADOS_A_PROY_INV)
    @Override
    public GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(@RequestBody BpProyInvFuturaDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_AGREGAR_PROY_INV_POSTERIOR)
    @Override
    public BpProyInvPosteriorDTO guardarBpProyInvPosterior(@RequestBody BpProyInvPosteriorDTO peticion) throws SpddExceptions {

        BpProyInvPosteriorDTO respuesta = peticion;

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarBpProyInvPosterior();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarGuardarBpProyInvPosterior(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.guardarBpProyInvPosterior(peticion);
                if (respuesta.getCodigoRespuesta().equals(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO)) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_INCORRECTO_CREAR_BP_PROY_INV_POSTERIOR_NO_REGISTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                    mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
                } else {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CORRECTO_CREAR_BP_PROY_INV_POSTERIOR, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                    mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_TRACE, IBPProyInvController.class, respuesta.getLenguaje());
                }
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_AGREGAR_PROY_INV_FUTURA)
    @Override
    public BpProyInvFuturaDTO guardarBpProyInvFutura(@RequestBody BpProyInvFuturaDTO peticion) throws SpddExceptions {

        BpProyInvFuturaDTO respuesta = peticion;

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarBpProyInvFutura();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarGuardarBpProyInvFutura(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {

                respuesta = bPProyInvRegistrarService.guardarBpProyInvFutura(peticion);

            } else {

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_TIENE_VIGENCIAS_FUTURAS_EL_PROYECTOINV)
    @Override
    public BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(@RequestBody BpProyectoInversionDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = peticion;

        if (peticion.getVigenciasFuturas() != null && peticion.getIdProyInversion() != null) {
            try {
                respuesta = bPProyInvModificarService.modificarTieneVigenciasFuturasElProyectoInv(peticion);
            } catch (JsonProcessingException e) {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

                mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
            } catch (SpddExceptions e) {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
            }

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_MODIFICAR_NULL_VIGENCIAS_FUTURAS_PROY_INV, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_ELIMINAR_PROY_INV_COMPONENTE_INV_POR_ID)
    @Override
    public BpProyInvComponenteDTO eliminarBpProyInvComponentePorId(@PathVariable("id") Long idComponenteInv) throws SpddExceptions {

        BpProyInvComponenteDTO respuesta = new BpProyInvComponenteDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvComponentePorId(idComponenteInv);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV)
    @Override
    public BpProyInvComponenteDTO modificarBpProyInvComponente(@RequestBody BpProyInvComponenteDTO peticion) throws SpddExceptions {
        BpProyInvComponenteDTO respuesta = new BpProyInvComponenteDTO();
        Map<String, Boolean> camposAValidar;

        camposAValidar = NHSPDDCamposValidar.obtenerReglasValidacionModificarBpProyInvComponenteNoAPP();

        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.obtenerReglasBpProyInvComponente(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvComponente(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_ELIMINAR_PROY_INV_POSTERIOR_POR_ID)
    @Override
    public BpProyInvPosteriorDTO eliminarBpProyInvPosteriorPorId(@PathVariable("id") Long idPosterior) throws SpddExceptions {
        BpProyInvPosteriorDTO respuesta = new BpProyInvPosteriorDTO();

        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvPosteriorPorId(idPosterior);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_ELIMINAR_PROY_INV_FUTURA_POR_ID)
    @Override
    public BpProyInvFuturaDTO eliminarBpProyInvFuturaPorId(@PathVariable("id") Long idFutura) throws SpddExceptions {
        BpProyInvFuturaDTO respuesta = new BpProyInvFuturaDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvFuturaPorId(idFutura);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_PROY_INV_POSTERIOR)
    @Override
    public BpProyInvPosteriorDTO modificarBpProyInvPosterior(@RequestBody BpProyInvPosteriorDTO peticion) throws SpddExceptions {
        BpProyInvPosteriorDTO respuesta = peticion;

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarBpProyInvPosterior();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarGuardarBpProyInvPosterior(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvPosterior(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDDMETAPRODUCTO_RELACIONADOS_A_NIVELATRIBUTO_DE_NIVEL2_DE_PROYECTOINVERSION)
    @Override
    public GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversion(@PathVariable("idProyecto") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDDMETAPRODUCTO_RELACIONADOS_A_NIVELATRIBUTO_DE_NIVEL2_DE_PROYECTOINVERSION_Y_ENTIDAD)
    @Override
    public GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversionYEntidad(@PathVariable("idProyecto") Long idProyInversion, @PathVariable("codigoEntidad") String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversionYEntidad(idProyInversion, codigoEntidad);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_PROY_INV_FUTURA)
    @Override
    public BpProyInvFuturaDTO modificarBpProyInvFutura(@RequestBody BpProyInvFuturaDTO peticion) throws SpddExceptions {

        BpProyInvFuturaDTO respuesta = peticion;

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarBpProyInvFutura();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarGuardarBpProyInvFutura(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {

                respuesta = bPProyInvModificarService.modificarBpProyInvFutura(peticion);

            } else {

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTOINVERSION_ACTUALIZAR)
    @Override
    public GenericoDTO consultarTodosBPProyectoIversionActualizar() {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBPProyectoIversionActualizar();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTOINVERSION_ENTIDAD)
    @Override
    public GenericoDTO consultarTodosBPProyectoIversionPorEntidad(@PathVariable("id") String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBPProyectoIversionPorEntidad(codigoEntidad);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_FILE_ESTUDIO)
    @Override
    public GenericoDTO consultarTodosProyInvFileEstudioPorIdProyInv(@RequestBody BpProyInvFileEstudioDTO bpProyInvFileEstudio) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosProyInvFileEstudioPorIdProyInv(bpProyInvFileEstudio);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_DESBLOQUEAR_BP_PROYECTOINVERSION_ENTIDAD)
    @Override
    public RespuestaDTO desbloquearProyectoInversionPorEntidad(@PathVariable("id") Long idPoryectoInv) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = bPProyInvModificarService.desbloquearProyectoInversionPorEntidad(idPoryectoInv);

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_BLOQUEAR_BP_PROYECTOINVERSION_ENTIDAD)
    @Override
    public RespuestaDTO bloquearProyectoInversionPorEntidad(@PathVariable("id") String codigoEntidad) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = bPProyInvModificarService.bloquearProyectoInversionPorEntidad(codigoEntidad);

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_FILE_FORMULA)
    @Override
    public BpProyInvFileFormulaDTO registrarBPProyInvFileFormula(@RequestBody BpProyInvFileFormulaDTO peticion) {

        BpProyInvFileFormulaDTO respuesta = new BpProyInvFileFormulaDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvFileFormula();

        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvFileFormula(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {

                respuesta = bPProyInvRegistrarService.registrarBPProyInvFileFormula(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException | SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_ESPECIF)
    @Override
    public BpProyInvEspecifDTO modificarBpProyInvEspecif(@RequestBody BpProyInvEspecifDTO peticion) {
        BpProyInvEspecifDTO respuesta = new BpProyInvEspecifDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvEspecif();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvEspecif(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvEspecif(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);

                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class, respuesta.getLenguaje());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException | SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_FILE_ESTUDIO)
    @Override
    public BpProyInvFileEstudioDTO registrarBpProyInvFileEstudio(@RequestBody BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO) throws SpddExceptions {
        BpProyInvFileEstudioDTO respuesta = new BpProyInvFileEstudioDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvFileEstudio();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvFileEstudio(bpProyInvFileEstudioDTO, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {

                respuesta = bPProyInvRegistrarService.registrarBpProyInvFileEstudio(bpProyInvFileEstudioDTO);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, bpProyInvFileEstudioDTO.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException | SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FILE_ESTUDIO)
    @Override
    public BpProyInvFileEstudioDTO eliminarBpProyInvFileEstudioPorId(@PathVariable("id") Long idBpProyInvFileEstudio) throws SpddExceptions {
        BpProyInvFileEstudioDTO respuesta = new BpProyInvFileEstudioDTO();

        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvFileEstudioPorId(idBpProyInvFileEstudio);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYINVVIABILIDAD_POR_IDPROYINVERSION)
    @Override
    public BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        BpProyInvViabilidadDTO respuesta = new BpProyInvViabilidadDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyInvViabilidadPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVVIABILIDAD)
    @Override
    public BpProyInvViabilidadDTO registrarBpProyInvViabilidad(@RequestBody BpProyInvViabilidadDTO peticion) {
        BpProyInvViabilidadDTO respuesta = new BpProyInvViabilidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvViabilidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvViabilidad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvViabilidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVVIABILIDAD)
    @Override
    public BpProyInvViabilidadDTO modificarBpProyInvViabilidad(@RequestBody BpProyInvViabilidadDTO peticion) {
        BpProyInvViabilidadDTO respuesta = new BpProyInvViabilidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvViabilidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvViabilidad(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvViabilidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_VALIDAR_REGLAS_DE_NEGOCIO_DE_CADENA_DE_VALOR)
    @Override
    public RespuestaDTO validarReglasNegocioDeCadenaDeValor(@PathVariable("id") Long idProyInversion) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = bPProyInvConsultarService.validarReglasNegocioDeCadenaDeValor(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_AGREGAR_OBSERVACIONES_BP_PROY_INV)
    @Override
    public BpProyectoInversionDTO agregarObservacionesProyectoInversion(@RequestBody BpProyectoInversionDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        try {
            if (peticion.getIdProyInversion() != null) {

                respuesta = bPProyInvRegistrarService.agregarObservacionesProyectoInversion(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVFILERESP_FILTRADO)
    @Override
    public GenericoDTO consultarTodosBpProyInvFileResFiltrado(@RequestBody BpProyInvFileRespDTO bpProyInvFileRespDTO) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvFileResFiltrado(bpProyInvFileRespDTO);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_VALIDAR_CERTIFICACION)
    @Override
    public GenericoDTO verificarEstadoCertificador(@PathVariable("id") Long idProyInv) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            BpProyInvFileRespDTO peticion = new BpProyInvFileRespDTO();
            peticion.setIdProyInversion(idProyInv);
            peticion.setEstadoCertificador(true);
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvFileResFiltrado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVFILERESP)
    @Override
    public BpProyInvFileRespDTO registrarBpProyInvFileResp(@RequestBody BpProyInvFileRespDTO peticion) {
        BpProyInvFileRespDTO respuesta = new BpProyInvFileRespDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarBpProyInvFileResp();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvFileResp(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvFileResp(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVFILERESP)
    @Override
    public BpProyInvFileRespDTO modificarBpProyInvFileResp(@RequestBody BpProyInvFileRespDTO peticion) {
        BpProyInvFileRespDTO respuesta = new BpProyInvFileRespDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarBpProyInvFileResp();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvFileResp(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvModificarService.modificarBpProyInvFileResp(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYINVFILERESP)
    @Override
    public BpProyInvFileRespDTO eliminarBpProyInvFileRespPorId(@PathVariable("id") Long idViabResp) throws SpddExceptions {
        BpProyInvFileRespDTO respuesta = new BpProyInvFileRespDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvFileRespPorId(idViabResp);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_APORTE_CIUDADANO)
    @Override
    public BpProyInvAporteDTO eliminarTodosBpProyInvAportePorProyId(@PathVariable("id") Long idProyInv) {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarTodosBpProyInvAportePorProyId(idProyInv);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_BPPROYINVAPORTE_CARGADOS_POR_ARCHIVO_POR_IDPROYINVERSION)
    @Override
    public BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInv(@PathVariable("id") Long idProyInv) {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarTodosBpProyInvAporteCargadosPorArchivoPorIdProyInv(idProyInv);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_BPPROYINVAPORTE_CARGADOS_POR_PANTALLA_POR_IDPROYINVERSION)
    @Override
    public BpProyInvAporteDTO eliminarTodosBpProyInvAporteCargadosPorPantallaPorIdProyInv(@PathVariable("id") Long idProyInv) {
        BpProyInvAporteDTO respuesta = new BpProyInvAporteDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarTodosBpProyInvAporteCargadosPorPantallaPorIdProyInv(idProyInv);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_INICIATIVA_CIUDADANA)
    @Override
    public BpProyInvIniciativaDTO eliminarTodosBpProyInvIniciativaPorProyInv(@PathVariable("id") Long idProyInv) throws SpddExceptions {
        BpProyInvIniciativaDTO respuesta = new BpProyInvIniciativaDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarTodasBpProyInvIniciativaPorProyId(idProyInv);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVCOMPAPP)
    @Override
    public BpProyInvCompAppDTO registrarBpProyInvCompApp(@RequestBody BpProyInvCompAppDTO peticion) throws SpddExceptions {
        BpProyInvCompAppDTO respuesta = peticion;
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.agregarBpProyInvCompApp();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarBpProyInvCompApp(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = bPProyInvRegistrarService.registrarBpProyInvCompApp(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR, IBPProyInvController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_IDPROYINV_BPPROYINVCOMPAPP)
    @Override
    public GenericoDTO consultarTodosBpProyInvCompAppPorIdProyectoInversion(@PathVariable("id") Long idProyectoInversion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_BPPROYINVCOMPAPP)
    @Override
    public BpProyInvCompAppDTO eliminarBpProyInvCompApp(@PathVariable("id") Long idCompApp) throws SpddExceptions {
        BpProyInvCompAppDTO respuesta = new BpProyInvCompAppDTO();

        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvCompApp(idCompApp);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_TODOS_BP_PROYECTO_INVERSION_POR_ACTUALIZADO)
    @Override
    public GenericoDTO consultarProyectoInversionPorActualizado(@RequestBody BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarProyectoInversionPorActualizado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_TODOS_BPPROYINVPREGUNTAVIA)
    @Override
    public GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(@PathVariable("id") Long idProyInversion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvPreguntaViaPorIdProyInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_TODOS_BPPROYINVPREGUNTAVIA)
    @Override
    public BpProyInvPreguntaViaDTO registrarBpProyInvPreguntaVia(@RequestBody BpProyInvPreguntaViaDTO peticion) {
        BpProyInvPreguntaViaDTO respuesta = new BpProyInvPreguntaViaDTO();
        try {

            respuesta = bPProyInvRegistrarService.registrarBpProyInvPreguntaVia(peticion);

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_BPPROYINVFILEFORMULA)
    @Override
    public BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(@PathVariable("id") Long idProyInversion) throws SpddExceptions {
        BpProyInvFileFormulaDTO respuesta = new BpProyInvFileFormulaDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerBpProyectoInversionPorIdProyInv(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FILE_FORMULA_POR_ID_PROY_INV)
    @Override
    public BpProyInvFileFormulaDTO eliminarBpProyInvFileFormulaPorIdProyInv(@PathVariable("id") Long idProyectoInversion) throws SpddExceptions {
        BpProyInvFileFormulaDTO respuesta = new BpProyInvFileFormulaDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvFileFormulaPorIdProyInv(idProyectoInversion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_TODOS_INFORMACION_PRESUPUESTAL_POR_CODIGO_BPPROYECTOINVERSION)
    @Override
    public GenericoDTO consultarTodosInfomacionPresupuestalPorCodigoProyectoInversion(@PathVariable("codigo") Long codigoProyecto) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerTodosInformacionPresupuestalPorCodigoBpProyectoInversion(codigoProyecto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_OBTENER_TODOS_INFORMACIONPRESUPUESTAL_DE_ANIOS_ANTERIORES_DE_PROYECTOINVERSION)
    @Override
    public GenericoDTO consultarTodosInformacionPresupuestalAniosAnterioresDeProyectoInvresion(@RequestBody BpProyectoInversionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosInformacionPresupuestalAniosAnterioresDeProyectoInvresion(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_ENTIDAD_POR_ID_PROY_INV)
    @Override
    public EntidadSeguridadDTO obtenerEntidadPorProyectoDeInversion(@PathVariable("id") Long idProyInv) throws SpddExceptions {
        EntidadSeguridadDTO respuesta = new EntidadSeguridadDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerEntidadPorProyectoDeInversion(idProyInv);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_FICHAS_EBI_INICIAL_FINAL_POR_CODIGO_PROYINV)
    @Override
    public GenericoDTO obtenerFichaEBIPorCodigoProyecto(@RequestBody BpProyectoInversionDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.obtenerFichaEBIPorCodigoProyecto(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    /**
     * Metodo que sirve para controlar errores de la base de datos
     *
     * @param ex parametro necesario para controlar el error
     * @return un codigo de respuesta que contiene el error o puede retornar un string con un mensaje al usuario
     */

    @ExceptionHandler(GenericJDBCException.class)
    public RespuestaDTO errorBaseDeDatos(GenericJDBCException ex) {
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(500);
        spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, RequestHandlerController.class);
        respuesta.setMsgRespuesta("Existen campos que excedieron la longitud permitida en base de datos");
        return respuesta;

    }

    /**
     * Metodo que sirve para editar errores de la base de datos
     *
     * @param ex parametro necesario para editar el error
     * @return un codigo de respuesta que contiene el error o puede retornar un string con un mensaje al usuario
     */
    @ExceptionHandler(RollbackException.class)
    public RespuestaDTO errorBaseDeDatosEditar(RollbackException ex) {
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(500);

        spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, RequestHandlerController.class);
        respuesta.setMsgRespuesta("Existen campos que excedieron la longitud permitida en base de datos");
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REALIZAR_FICHA_EBI)
    @Override
    public void realizarFichaEBI(@PathVariable("id") Long idProyInversion) {
        bPProyInvConsultarService.realizarFichaEBI(idProyInversion);
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYECTOINVERSION_PARA_INFORMACIONPRESUPUETAL)
    @Override
    public BpProyectoInversionDTO consultarBpProyectoInversionParaInformacionPresupuestal(@RequestBody InformacionPresupuestalDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyectoInversionParaInformacionPresupuestal(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_ULTIMA_VERSIONE_APROBADA)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionVersionesAprobadas(@RequestBody BpProyectoInversionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyectoInversionVersionesAprobadas(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYECTOINVERSION_DISPONIBLES_PARA_ASOCIAR_A_USUARIO)
    @Override
    public GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(@RequestBody UsuariosDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(peticion.getNombreUsuario());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REALIZAR_VERSIONAMIENTO_DE_BPPROYECTOINVERSION)
    @Override
    public BpProyectoInversionDTO realizarVersionamientoDeBpProyectoInversion(@PathVariable("id") Long idProyInversion) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvConsultarService.realizarVersionamientoDeBpProyectoInversion(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYINVFILERESP_POR_ID)
    @Override
    public BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(@PathVariable("id") Long idViabResp) {
        BpProyInvFileRespDTO respuesta = new BpProyInvFileRespDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyInvFileRespPorId(idViabResp);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_TODOS_BP_PROYECTO_INVERSION_POR_ACTUALIZADO_CODIGO_ENTIDAD)
    @Override
    public GenericoDTO consultarTodosBpProyectoInversionPorActualizado(@PathVariable("id") String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyectoInversionPorActualizado(codigoEntidad);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS)
    @Override
    public GenericoDTO consultarBpProyectosInversionDeAcuerdoAGestionDeProyectos(@RequestBody UsuarioEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarBpProyectosInversionDeAcuerdoAGestionDeProyectos(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_APROBAR_VERSION_BPPROYECTOINVERSION)
    @Override
    public BpProyectoInversionDTO aprobarVersionDeBpProyectoInversion(@PathVariable("codigoProyecto") Long codigo, @PathVariable("idPlan") Long id, @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("id") Long idProyInversion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvModificarService.aprobarVersionDeBpProyectoInversion(codigo, id, codigoEntidad, idProyInversion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_GUARDAR_ENVIAR_NOTIFICACION_BPPROYINVERSION_CAPITULO10)
    @Override
    public BpProyectoInversionDTO guardarYEnviarBpProyectoInversionCapitulo10(@PathVariable("id") Long idProyInversion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvRegistrarService.guardarYEnviarBpProyectoInversionCapitulo10(idProyInversion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_SOLITAR_AJUSTE_VERSION_BPPROYECTOINVERSION)
    @Override
    public BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo11(@RequestBody BpProyectoInversionDTO peticion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvRegistrarService.solicitarAjusteBpProyectoInversionCapitulo11(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FILE_ARBOL_POR_ID)
    @Override
    public BpProyInvFileArbolDTO eliminarBpProyInvFileArbolPorId(@PathVariable("id") Long id) throws SpddExceptions {
        BpProyInvFileArbolDTO respuesta = new BpProyInvFileArbolDTO();
        try {
            respuesta = bPProyInvEliminarService.eliminarBpProyInvFileArbolPorId(id);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_VALIDAR_ASOCIACION_DE_PROY_INV_CON_POT_NO_VIGENTE)
    @Override
    public BpProyectoInversionDTO consultarTodosBpProyInvObraPotPorIdProyInversionValidacionAsociacionAPotNoVigente(@PathVariable("id") Long idProyInversion) {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvObraPotPorIdProyInversionValidacionAsociacionAPotNoVigente(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_VALIDAR_ASOCIACION_DE_ENTIDAD_CON_POT_VIGENTE)
    @Override
    public EntidadDTO consultarTodosBpProyInvPorEntidadValidacionAlMenosUnoAsociadoAPotVigente(@PathVariable("id") String codigoEntidad) {

        EntidadDTO respuesta = new EntidadDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpProyInvPorEntidadValidacionAlMenosUnoAsociadoAPotVigente(codigoEntidad);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_SOLICITUD_AJUSTE_CAP_9)
    @Override
    public BpProyectoInversionDTO solicitarAjusteBpProyectoInversionCapitulo9(@RequestBody BpProyectoInversionDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        try {
            respuesta = bPProyInvRegistrarService.solicitarAjusteBpProyectoInversionCapitulo9(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL, IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_BPPROYINV_VIABILIDAD_CABEZA)
    @Override
    public BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(@PathVariable("id") Long idProyInversion) throws SpddExceptions {
        BpProyInvViabilidadDTO respuesta = new BpProyInvViabilidadDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerBpProyInvViabilidadDTOPorIdProyCabeza(idProyInversion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_PREGUNTAS_VIABILIDAD_POR_ID_PROYECTO_Y_LS_DIRIGIDO)
    @Override
    public GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(@PathVariable("idProy") Long idProyInv, @PathVariable("idLsDirigido") Long idLsDirigido) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(idProyInv, idLsDirigido);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_ALL_VERSIONES_PI_POR_ID)
    @Override
    public GenericoDTO obtenerAllVersionesDePIPorIdProyInv(@PathVariable("idproyInv") Long idProyInv) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.obtenerAllVersionesDePIPorIdProyInv(idProyInv);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_COMPONENTES_SIN_GUARDAR)
    @Override
    public GenericoDTO modificarTabComponentes(@PathVariable("idproyInv") Long idProyInv) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvModificarService.modificarTodosComponentesSinGuardar(idProyInv);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_PREGUNTAS_VIABILIDAD_POR_ID_LS_DIRIGIDO)
    @Override
    public GenericoDTO consultarPreguntasViabilidadPorIdLsDirigido(@PathVariable("id") Long idLsDirigido) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarPreguntasViabilidadPorIdLsDirigido(idLsDirigido);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_BPPREGUNTASVIABILIDADDIRIGIDO_POR_ID_LS_DIRIGIDO)
    @Override
    public GenericoDTO consultarTodosBpPregViabilidadDirigPorIdLsDirigido(@PathVariable("id") Long idLsDirigido) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = bPProyInvConsultarService.consultarTodosBpPregViabilidadDirigPorIdLsDirigido(idLsDirigido);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_ACTIVIDAD_POR_ID)
    @Override
    public BpProyInvActividadDTO consultarActividadPorId(@PathVariable("id") Long idActividad) throws SpddExceptions {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarActividadPorId(idActividad);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para mostrar el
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
     * @param lenguaje              Lenguaje del sistema, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta, PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);

    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       Lenguaje del sistema, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_VALIDAR_ASOCIACIONES_DE_ENTIDAD_CON_OBRASPOT)
    @Override
    public RespuestaDTO validarAsociacionesDeEntidadConObrasPot(@PathVariable("codigoEntidad") String codigoEntidad) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = bPProyInvConsultarService.validarAsociacionesDeEntidadConObrasPot(codigoEntidad);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ENVIAR_DOCUMENTOS_UCM)
    @Override
    public RespuestaDTO enviarDocumentosUcm(@RequestBody BpProyectoInversionDTO bpProyectoInversionDTO) {

        RespuestaDTO respuestaDto = new RespuestaDTO();
        try {
            respuestaDto = bPProyInvRegistrarService.gestionarArchivosUcm(bpProyectoInversionDTO);
        } catch (SpddExceptions | JRException | IOException | SQLException e) {
            e.printStackTrace();
            mensajeRespuesta(respuestaDto, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuestaDto.getLenguaje());
        }

        return respuestaDto;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM)
    @Override
    public GestionArchivoUcmDTO consultarDocumentoUCM(@RequestBody GestionArchivoUcmDTO peticion) {

        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();
        try {
            respuesta = bPProyInvConsultarService.consultarArchivosUcm(peticion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_METAS_CADENA_POR_NIVELES)
    @Override
    public GenericoDTO obtenerMetasCadenaValorPorNivel(@PathVariable("idProyInv") Long idProyInv, @PathVariable("idNivel1") Long idNivel1, @PathVariable("idNivel2") Long idNivel2) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.obtenerMetasCadenaValorPorNivel(idProyInv, idNivel1, idNivel2);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_UBICACION_INVERSION_TIENE_ASOCIACIONES_CODLIMIT_PA)
    @Override
    public GenericoDTO tieneUbicacionesAsociadasACodLimit(@PathVariable("codLimit") Long codLimit) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = bPProyInvConsultarService.tieneUbicacionesAsociadasACodLimit(codLimit);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }
    
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PUBLICO_CONSULTA_DOCUMENTO_UCM_POR_ID_PROYECTO)
    @Override
    public GestionArchivoUcmDTO  consultarDocumentoUcmPorIDProyectoInversion(@PathVariable("id") Long idProyecto) throws SpddExceptions {
        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();                        
        try {            
            List<ArchivoUcm> listaArchivoUcm = bPProyInvConsultarService.consultarDocumentoUcmPorIdUcm(idProyecto);
            
            if (!listaArchivoUcm.isEmpty()) {
                
                List<ArchivoUcm> listFichaEbi = listaArchivoUcm.stream().filter(row -> row.getTipoDocumento().equals("SPDD_BP_FICHAEBI")).collect(Collectors.toList());                
                ArchivoUcm objArchivoUcm = listFichaEbi.stream().max(Comparator.comparing(ArchivoUcm::getIdUcm)).orElseThrow(NoSuchElementException::new);                
                respuesta.setIdUcm(objArchivoUcm.getIdUcm());
                respuesta = bPProyInvConsultarService.consultarArchivosUcm(respuesta);                
            }                                        
                            
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }                                
        return respuesta;                
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_PUBLICO_NOTIFICAR_ESTADO_GEOPROCESO)
    @Override
    public RespuestaDTO notificarEstadoGeoproceso(@RequestBody ConfiguracionNotificacionDTO peticion) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = bPProyInvRegistrarService.notificarEstadoGeoproceso(peticion);
        } catch (SpddExceptions | JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }
    
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PUBLICO_CONSULTA_DOCUMENTO_UCM_POR_ID_UCM)
    @Override
    public GestionArchivoUcmDTO  consultarDocumentoUcmPorIdUcm(@PathVariable("id") Long idUcm) throws SpddExceptions {
                
        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();        
        try {                        
            respuesta.setIdUcm(idUcm);
            respuesta = bPProyInvConsultarService.consultarArchivosUcm(respuesta);
                            
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, IBPProyInvController.class, respuesta.getLenguaje());
        }                                
        return respuesta;                
    }
    
}
