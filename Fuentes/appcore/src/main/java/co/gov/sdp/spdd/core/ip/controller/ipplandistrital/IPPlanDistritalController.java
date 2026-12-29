package co.gov.sdp.spdd.core.ip.controller.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.controller.handler.RequestHandlerController;
import co.gov.sdp.spdd.core.ip.controller.ipformulacion.IPFormulacionController;
import co.gov.sdp.spdd.core.ip.controller.ipreport.IPReporteController;
import co.gov.sdp.spdd.core.ip.icontroller.ipplandistrital.IIPPlanDistritalController;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalConsultarService;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalEliminarService;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalModificarService;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalRegistrarService;
import co.gov.sdp.spdd.core.pa.controller.papoai.POAIController;
import co.gov.sdp.spdd.core.pa.controller.paprogramacion.PAProgramacionController;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.hibernate.exception.GenericJDBCException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.RollbackException;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
 * Controlador del modulo IP que se expone para ser consumido. Condensara los
 * Capítulos 10, 11, 14, 15, 16 y 17.
 *
 * @author DANIEL, SEBASTIAN
 * @version 1.0 02/03/2020
 */
@RestController
public class IPPlanDistritalController implements IIPPlanDistritalController {

    /**
     * Inyeccion del Service de registro
     */
    @Autowired
    IIPPlanDistritalRegistrarService ipPlanDistritalRegistrarService;

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IIPPlanDistritalConsultarService ipPlanDistritalConsultarService;

    /**
     * Inyeccion del Service de modificar
     */
    @Autowired
    IIPPlanDistritalModificarService ipPlanDistritalModificarService;

    /**
     * Inyeccion del Service de eliminar
     */
    @Autowired
    IIPPlanDistritalEliminarService ipPlanDistritalEliminarService;

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IPAProgramacionConsultarService paProgramacionConsultarService;

    /**
     * Inyeccion del Service de consulta AFS
     */
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD)
    @Override
    public GenericoDTO consultarTodosPddPorFiltro(@RequestBody PddDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.pddObtenerPaginado(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA)
    @Override
    public GenericoDTO consultarTodosPddPorFiltroPa(@RequestBody PddDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.pddObtenerPaginadoPa(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD)
    @Override
    public PddDTO registrarPdd(@RequestBody PddDTO peticion) throws SpddExceptions {
        peticion.setIdPlanDesarrollo(null);
        PddDTO respuesta = new PddDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPdd();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdd(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPdd(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD)
    @Override
    public PddDTO modificarPdd(@RequestBody PddDTO peticion) throws SpddExceptions {

        PddDTO respuesta = new PddDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPdd();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdd(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPdd(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_POR_ID_PLAN_DESARROLLO)
    @Override
    public GenericoDTO consultarTodosPddNivelPorIdPlanDesarrolloDistrital(@PathVariable("id") Long idPlan)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddNivelPorIdPlanDesarrolloDistrital(idPlan);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_NIVEL)
    @Override
    public GenericoDTO registrarPddNivel(@RequestBody PddNivelDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddNivel();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddNivel(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido() && validarPddNivelCamposConcatenados(peticion)) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddNivel(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_NIVEL_ATRIBUTO)
    @Override
    public PddNivelAtributoDTO registrarPddNivelAtributo(@RequestBody PddNivelAtributoDTO peticion)
            throws SpddExceptions {
        peticion.setIdAtributo(null);

        PddNivelAtributoDTO respuesta = new PddNivelAtributoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddNivelAtributo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddNivelAtributo(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddNivelAtributo(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_META_RESULTADO_POR_PROYECTO)
    @Override
    public GenericoDTO consultarPddMetaResultadoPorProyecto(@RequestBody PddMetaResultadoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarPddMetaResultadoProyectoEstrategico(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL)
    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddNivelAtributoPorIdPddNivelPaginado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODA_ESTRUCTURA_PDD_NIVEL_ATRIBUTO_META_PRODUCTO)
    @Override
    public GenericoDTO consultarEstructuraPddNivelAtributoPorIdPddNivelPaginadoHastaMP(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarEstructuraPddNivelAtributoPorIdPddNivelPaginadoHastaMP(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_META_RESULTADO)
    @Override
    public PddMetaResultadoDTO eliminarMetaResultadoPorId(@PathVariable("id") Long idMetaResultado)
            throws SpddExceptions {

        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarMetaResultado(idMetaResultado);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_META_RESULTADO_PARA_CAPITULOS_DE_FORMULACION)
    @Override
    public PddMetaResultadoDTO eliminarMetaResultadoPorIdParaCapitulosFormulacion(
            @PathVariable("id") Long idMetaResultado) {

        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarMetaResultadoParaCapitulosFormulacion(idMetaResultado);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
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
     * @param lenguaje              String - lenguaje
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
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
     * @param lenguaje       String - lenguaje
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    /**
     * Metodo que perite validar que en las concatenaciones no venga ningun null
     * para asegurar que todos los niveles fueron llenados
     *
     * @param peticion objeto de tipo PddNivelDTO que contiene la informacion a
     *                 validar
     * @return true si contiene toda la informacion y false de lo contrario
     */
    private boolean validarPddNivelCamposConcatenados(PddNivelDTO peticion) {
        boolean validador = !peticion.getCodNivelConcatenados().contains("null")
                && !peticion.getDescripcionConcatenados().contains("null")
                && !peticion.getObligatorioPdlConcatenados().contains("null");

        if (peticion.getIdPddNivelConcatenados() != null && !peticion.getIdPddNivelConcatenados().equals("")) {
            validador = validador && !peticion.getIdPddNivelConcatenados().contains("null");
        }

        return validador;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL)
    @Override
    public GenericoDTO consultarTodosPdlPorFiltro(@RequestBody PdlDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPdlPorFiltro(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL)
    @Override
    public GenericoDTO consultarTodosPlanDesarrolloLocal() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPlanDesarrolloLocal();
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDL_POR_ID)
    @Override
    public PdlDTO consultarPlanDesarrolloLocalPorId(@PathVariable("id") Long idPlanLocal) throws SpddExceptions {
        PdlDTO respuesta = new PdlDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarPlanDesarrolloLocalPorId(idPlanLocal);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDL)
    @Override
    public PdlDTO registrarPdl(@RequestBody PdlDTO peticion) throws SpddExceptions {
        peticion.setIdPlanLocal(null);
        PdlDTO respuesta = new PdlDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPdl();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdl(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPdl(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }

        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL)
    @Override
    public PdlDTO modificarPdl(@RequestBody PdlDTO peticion) throws SpddExceptions {
        PdlDTO respuesta = new PdlDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPdl();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdl(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPdl(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDL_NIVEL_POR_ID_PLAN_LOCAL)
    @Override
    public GenericoDTO consultarTodosPdlNivelPorIdPlanLocal(@PathVariable("id") Long idPlanLocal)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPdlNivelPorIdPlanLocal(idPlanLocal);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_ATRIBUTO_PADRE)
    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(
            @RequestBody PddNivelAtributoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(peticion);

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_RESULTADO_INDICADOR)
    @Override
    public PddMRIndicadorDTO registrarIndicadorMetaResultado(@RequestBody PddIndicadorDTO peticion)
            throws SpddExceptions {
        PddMRIndicadorDTO respuesta = new PddMRIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarIndicadorMetaResultado(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                spddLogger.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class);
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;

    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_INDICADOR_META_RESULTADO)
    @Override
    public PddMRIndicadorDTO eliminarMetaResultadoIndicador(@PathVariable("id") Long id) {
        PddMRIndicadorDTO respuesta = new PddMRIndicadorDTO();

        try {
            respuesta = ipPlanDistritalEliminarService.eliminarIndicadorMetaResultado(id);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADOR_META_RESULTADO)
    @Override
    public GenericoDTO consultarIndicadorMetaResultado(@RequestBody PddMRIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarPddIndicadorMetaResultado(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR)
    @Override
    public GenericoDTO consultarMetaProductoPorMR(@RequestBody PddMetaProductoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarMetaProductoPorMR(peticion);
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

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_META_PRODUCTO)
    @Override
    public PddMetaProductoDTO eliminarMetaProducto(@PathVariable("id") Long id) {
        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarMetaProducto(id);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_PRODUCTO)
    @Override
    public PddMetaProductoDTO modificarMetaProducto(@RequestBody PddMetaProductoDTO peticion) {
        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarMetaProducto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarpddMetaProducto(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarMetaProducto(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                spddLogger.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class);
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO)
    @Override
    public PddMetaProductoDTO registrarMetaProducto(@RequestBody PddMetaProductoDTO peticion) {
        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarMetaProducto();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarpddMetaProducto(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarMetaProducto(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                spddLogger.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class);
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR)
    @Override
    public GenericoDTO consultarIndicadoresMetaProducto(@RequestBody PddMpIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarIndicadoresMetaProducto(peticion);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR_POR_IDMETAPRODUCTO_Y_CODIGOENTIDAD)
    @Override
    public GenericoDTO consultarMpIndicadoresPorIdMetaProductoYEntidad(@PathVariable("idMetaProducto") Long idMetaProducto, @PathVariable("codigoEntidad") String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarMpIndicadoresPorIdMetaProductoYEntidad(idMetaProducto, codigoEntidad);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_INDICADOR)
    @Override
    public PddMpIndicadorDTO registrarIndicadorMetaProducto(@RequestBody PddIndicadorDTO peticion) {
        PddMpIndicadorDTO respuesta = new PddMpIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarMetaProductoIndicador(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                spddLogger.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class);
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_META_PRODUCTO_INDICADOR)
    @Override
    public PddMpIndicadorDTO eliminarIndicadorMp(@PathVariable("id") Long idIndicadorMp) {
        PddMpIndicadorDTO respuesta = new PddMpIndicadorDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarMpIndicador(idIndicadorMp);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_NIVEL_ATRIBUTO)
    @Override
    public PddNivelAtributoDTO modificarPddNivelAtributo(@RequestBody PddNivelAtributoDTO peticion)
            throws SpddExceptions {
        PddNivelAtributoDTO respuesta = new PddNivelAtributoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddNivelAtributo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddNivelAtributo(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddNivelAtributo(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_NIVEL_ATRIBUTO)
    @Override
    public PddNivelAtributoDTO eliminarPddNivelAtributo(@PathVariable("id") Long idAtributo) {
        PddNivelAtributoDTO respuesta = new PddNivelAtributoDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarPddNivelAtributo(idAtributo);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_COPIAR_ESTRUCTURA_DE_PDD_A_PDL)
    @Override
    public GenericoDTO copiarEstructuraPddToPdl(@RequestBody PdlDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.copiarEstructuraPddToPdl();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdl(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.copiarEstructuraPddToPdl(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_POR_ID_NIVEL)
    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(@RequestBody PdlNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_POR_ID_ATRIBUTO_PADRE)
    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(@RequestBody PdlNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPdlNivelAtributoPorIdAtributoPadre(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDL_NIVEL_ATRIBUTO)
    @Override
    public PdlNivelAtributoDTO registrarPdlNivelAtributo(@RequestBody PdlNivelAtributoDTO peticion)
            throws SpddExceptions {
        peticion.setIdAtributo(null);
        PdlNivelAtributoDTO respuesta = new PdlNivelAtributoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPdlNivelAtributo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdlNivelAtributo(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPdlNivelAtributo(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL_NIVEL_ATRIBUTO)
    @Override
    public PdlNivelAtributoDTO modificarPdlNivelAtributo(@RequestBody PdlNivelAtributoDTO peticion) {
        PdlNivelAtributoDTO respuesta = new PdlNivelAtributoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPdlNivelAtributo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPdlNivelAtributo(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPdlNivelAtributo(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDL_NIVEL_ATRIBUTO)
    @Override
    public PdlNivelAtributoDTO eliminarPdlNivelAtributo(@PathVariable("id") Long idAtributo) {
        PdlNivelAtributoDTO respuesta = new PdlNivelAtributoDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarPdlNivelAtributo(idAtributo);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_ENTIDADES)
    @Override
    public GenericoDTO consultarTodosMpEntidades(@RequestBody PddMpIndicadorEntidadDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosMpEntidad(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_DESARROLLO)
    @Override
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(@PathVariable("id") Long idPlanDesarrollo) {
        ArbolCompromisoDTO respuesta = new ArbolCompromisoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarNivelesComponentesDesbalanceados(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_LOCAL)
    @Override
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(@PathVariable("id") Long idPlanLocal) {
        ArbolCompromisoDTO respuesta = new ArbolCompromisoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarNivelesComponentesDesbalanceadosParaPdl(idPlanLocal);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_RANGO_PONDERACION)
    @Override
    public GenericoDTO consultarTodosPddRangoPonderacion() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosRangoPonderacion();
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_RANGO_PONDERACION_POR_ID_PDD)
    @Override
    public GenericoDTO consultarRangoPonderacionPorIdPdd(@PathVariable("id") Long id) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarRangoPonderacionPorIdPdd(id);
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

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_RANGO_PONDERACION)
    @Override
    public PddRangoPonderacionDTO eliminarPddRangoPonderacion(@PathVariable("id") Long id) throws SpddExceptions {
        PddRangoPonderacionDTO respuesta = new PddRangoPonderacionDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarPddRangoPonderacion(id);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_RANGO_PONDERACION)
    @Override
    public PddRangoPonderacionDTO registrarPddRangoPonderacion(@RequestParam(value = "logo") MultipartFile logo,
                                                               @RequestParam("rango") String rango, @RequestParam("descripcion") String descripcion,
                                                               @RequestParam("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions {
        PddRangoPonderacionDTO respuesta = new PddRangoPonderacionDTO();

        try {
            respuesta = ipPlanDistritalRegistrarService.registrarPddRangoPonderacion(null, logo, rango, descripcion,
                    idPlanDesarrollo);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_RANGO_PONDERACION)
    @Override
    public PddRangoPonderacionDTO modificarPddRangoPonderacion(@RequestParam("idRango") Long idRango,
                                                               @RequestParam(value = "logo", required = false) MultipartFile logo, @RequestParam("rango") String rango,
                                                               @RequestParam("descripcion") String descripcion, @RequestParam("idPlanDesarrollo") Long idPlanDesarrollo)
            throws SpddExceptions, IOException {
        PddRangoPonderacionDTO respuesta = new PddRangoPonderacionDTO();
        try {
            respuesta = ipPlanDistritalModificarService.modificarPddRangoPonderacion(idRango, logo, rango, descripcion,
                    idPlanDesarrollo);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_MP_INDICADOR_ENTIDAD)
    @Override
    public PddMpIndicadorEntidadDTO registrarMpIndicadorEntidad(@RequestBody PddMpIndicadorEntidadDTO peticion) {
        PddMpIndicadorEntidadDTO respuesta = new PddMpIndicadorEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarMpIndicadorEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpIndicadorEntidad(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarMpEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_MP_INDICADOR_ENTIDAD)
    @Override
    public PddMpIndicadorEntidadDTO modificarMpIndicadorEntidad(@RequestBody PddMpIndicadorEntidadDTO peticion) {
        PddMpIndicadorEntidadDTO respuesta = new PddMpIndicadorEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarMpIndicadorEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpIndicadorEntidad(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarMpEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_MP_INDICADOR_ENTIDAD)
    @Override
    public PddMpIndicadorEntidadDTO eliminarMpIndicadorEntidad(@RequestBody PddMpIndicadorEntidadDTO peticion) {
        PddMpIndicadorEntidadDTO respuesta = new PddMpIndicadorEntidadDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarMpEntidad(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADORES_META_PRODUCTO)
    @Override
    public GenericoDTO consultarIndicadoresMetaProducto() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosIndicadoresMetaProducto();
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_POR_ID)
    @Override
    public PddDTO consultarPddPorId(@PathVariable("id") Long id) {
        PddDTO respuesta = new PddDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarPddPorId(id);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDL_VIGENTE)
    @Override
    public PdlDTO consultarPdlVigente(@PathVariable("codigoEntidad") String codigoEntidad) {
        PdlDTO respuesta = new PdlDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarPdlVigente(codigoEntidad);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_AJUSTE_CONSEJO_POR_ID_PDD)
    @Override
    public GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(@PathVariable("id") Long idPlanDesarrollo)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddAjusteConcejoPorIdPdd(idPlanDesarrollo);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_AJUSTE_CONCEJO)
    @Override
    public PddAjusteConcejoDTO registrarPddAjusteConcejo(@RequestBody PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions {
        PddAjusteConcejoDTO respuesta = new PddAjusteConcejoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddAjusteConcejo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddAjusteConcejo(pddAjusteConcejoDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddAjusteConcejo(pddAjusteConcejoDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddAjusteConcejoDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_AJUSTE_CONCEJO)
    @Override
    public PddAjusteConcejoDTO modificarPddAjusteConcejo(@RequestBody PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions, JsonProcessingException {
        PddAjusteConcejoDTO respuesta = new PddAjusteConcejoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddAjusteConcejo();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddAjusteConcejo(pddAjusteConsejoDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddAjusteConcejo(pddAjusteConsejoDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddAjusteConsejoDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_MP_ENTIDAD_Y_ANUALIZACION_POR_ID_META_PRODUCTO)
    @Override
    public GenericoDTO consultarTodosPddMpEntidadConEntidadYAnualizacionPorIdMetaProducto(
            @PathVariable("id") Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddMpEntidadConEntidadYAnualizacionPorIdMetaProducto(idMetaProducto);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI)
    @Override
    public PddMpEntidadDTO registrarEntidadYAnualizacionesAlPPI(@RequestBody PddMpEntidadDTO peticion)
            throws SpddExceptions {

        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarMpEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpEntidad(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarEntidadYAnualizacionesAlPPI(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI)
    @Override
    public PddMpEntidadDTO modificarEntidadYAnualizacionesAlPPI(@RequestBody PddMpEntidadDTO pddMpEntidadDTO) {
        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarMpEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpEntidad(pddMpEntidadDTO,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarEntidadYAnualizacionesAlPPI(pddMpEntidadDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddMpEntidadDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXCEPCION, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI)
    @Override
    public PddMpEntidadDTO eliminarEntidadYAnualizacionesAlPPI(@RequestBody PddMpEntidadDTO peticion)
            throws SpddExceptions {
        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarEntidadYAnualizacionesAlPPI(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_AJUSTE_CONSEJO_POR_FILTRO)
    @Override
    public GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(@RequestBody PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddAjusteConsejoPorFiltro(pddAjusteConcejoDTO);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_TEMA_TRANSVERSAL_POR_FILTRO)
    @Override
    public GenericoDTO consultarTodosPddTemaTransversalPorFiltro(
            @RequestBody PddTemaTransversalDTO pddTemaTransversalDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddTemaTransversalPorFiltro(pddTemaTransversalDTO);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_SUBTEMA_TRANSVERSAL_POR_FILTRO)
    @Override
    public GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(
            @RequestBody PddSubtemaTransversalDTO pddSubtemaTransversalDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddSubtemaTransversalPorFiltro(pddSubtemaTransversalDTO);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_SUBTEMA_ENTIDAD_POR_ID_SUBTEMA)
    @Override
    public GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(@PathVariable("id") Long idSubtema)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddSubtemaEntidadPorIdSubtema(idSubtema);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    /**
     * Metodo que permite obtener Por Id Tema Id Planificacion
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene los temas filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_TRANSVERSAL)
    public GenericoDTO obtenerPorIdTemaIdPlanificacion(@PathVariable("idTema") Long idTema, @PathVariable("idPlanificacion") Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener Por Id Tema Id Planificacion
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene los temas filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_TRANSVERSAL_SEG)
    public GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(@PathVariable("idTema") Long idTema, @PathVariable("idPlanificacion") Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPorIdTemaIdPlanificacionSeg(idTema, idPlanificacion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener Entidad Por Id Tema
     *
     * @param idTema Long que contiene el id del tema para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene las etidades filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_IDTEMA)
    public GenericoDTO obtenerEntidadPorIdTema(@PathVariable("idTema") Long idTema) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEntidadPorIdTema(idTema);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    /**
     * Metodo para controlar los errores de la base de datos
     *
     * @param ex objeto de tipo GenericJDBCException que contiene la excepcion
     * @return una respueta que contiene un mensaje de error por parte del usuario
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
     * Metodo para editar los errores de la base de datos
     *
     * @param ex objeto de tipo GenericJDBCException que contiene la excepcion
     * @return una respueta que contiene un mensaje de error por parte del usuario
     */
    @ExceptionHandler(RollbackException.class)
    public RespuestaDTO errorBaseDeDatosEditar(RollbackException ex) {
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(500);

        spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_ERROR, RequestHandlerController.class);
        respuesta.setMsgRespuesta("Existen campos que excedieron la longitud permitida en base de datos");
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_TEMA_TRANSVERSAL)
    @Override
    public PddTemaTransversalDTO registrarPddTemaTransversal(@RequestBody PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        PddTemaTransversalDTO respuesta = new PddTemaTransversalDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddTemaTransversal();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddTemaTransversal(pddTemaTransversalDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddTemaTransversal(pddTemaTransversalDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddTemaTransversalDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_TEMA_TRANSVERSAL)
    @Override
    public PddTemaTransversalDTO modificarPddTemaTransversal(@RequestBody PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        PddTemaTransversalDTO respuesta = new PddTemaTransversalDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddTemaTransversal();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddTemaTransversal(pddTemaTransversalDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddTemaTransversal(pddTemaTransversalDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddTemaTransversalDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_TEMA_TRANSVERSAL)
    @Override
    public PddTemaTransversalDTO eliminarPddTemaTransversal(@PathVariable("id") Long idTema) throws SpddExceptions {
        PddTemaTransversalDTO respuesta = new PddTemaTransversalDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarPddTemaTransversal(idTema);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_SUBTEMA_TRANSVERSAL)
    @Override
    public PddSubtemaTransversalDTO registrarPddSubtemaTransversal(
            @RequestBody PddSubtemaTransversalDTO pddSubtemaTransversalDTO) throws SpddExceptions {
        PddSubtemaTransversalDTO respuesta = new PddSubtemaTransversalDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddSubtemaTransversal();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddSubtemaTransversal(pddSubtemaTransversalDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddSubtemaTransversal(pddSubtemaTransversalDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddSubtemaTransversalDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_SUBTEMA_TRANSVERSAL)
    @Override
    public PddSubtemaTransversalDTO modificarPddSubtemaTransversal(
            @RequestBody PddSubtemaTransversalDTO pddSubtemaTransversalDTO) throws SpddExceptions {
        PddSubtemaTransversalDTO respuesta = new PddSubtemaTransversalDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddSubtemaTransversal();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddSubtemaTransversal(pddSubtemaTransversalDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddSubtemaTransversal(pddSubtemaTransversalDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddSubtemaTransversalDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL)
    @Override
    public PddSubtemaTransversalDTO eliminarPddSubtemaTransversal(@PathVariable("id") Long idSubtema)
            throws SpddExceptions {
        PddSubtemaTransversalDTO respuesta = new PddSubtemaTransversalDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarPddSubtemaTransversal(idSubtema);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_SUBTEMA_ENTIDAD)
    @Override
    public PddSubtemaEntidadDTO registrarPddSubtemaEntidad(@RequestBody PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions {
        PddSubtemaEntidadDTO respuesta = new PddSubtemaEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddSubtemaEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddSubtemaEntidad(pddSubtemaEntidadDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddSubtemaEntidad(pddSubtemaEntidadDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddSubtemaEntidadDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_SUBTEMA_ENTIDAD)
    @Override
    public PddSubtemaEntidadDTO modificarPddSubtemaEntidad(@RequestBody PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions {
        PddSubtemaEntidadDTO respuesta = new PddSubtemaEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddSubtemaEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddSubtemaEntidad(pddSubtemaEntidadDTO, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddSubtemaEntidad(pddSubtemaEntidadDTO);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        pddSubtemaEntidadDTO.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_SUBTEMA_ENTIDAD)
    @Override
    public PddSubtemaEntidadDTO eliminarPddSubtemaEntidad(@RequestBody PddSubtemaEntidadDTO peticion)
            throws SpddExceptions {
        PddSubtemaEntidadDTO respuesta = new PddSubtemaEntidadDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarPddSubtemaEntidad(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PA_ACT_UBI_TRANSV_POR_ID_SUBTEMA)
    @Override
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(@PathVariable("id") Long idSubtema)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPaActUbiTransvPorIdSubtema(idSubtema);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_HIS_V_PDD_HISTORICO)
    @Override
    public PddDTO registrarHisVPdd(@PathVariable("id") Long id) throws JsonProcessingException {

        PddDTO respuesta = new PddDTO();
        try {
            respuesta = ipPlanDistritalRegistrarService.registrarHistorico(id);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_BLOQUEO_CARGA_PDD)
    @Override
    public PddDTO modificarBloqueoCargaPdd(@PathVariable("id") Long id) throws SpddExceptions {

        PddDTO respuesta = new PddDTO();

        try {
            respuesta = ipPlanDistritalModificarService.modificarBloqueoCargaPdd(id);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_VIGENCIA_POR_ID_PLAN_DESARROLLO)
    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPlanDesarrolloYTipoProceso(@RequestBody PaAfsPlanificacionDTO peticion) throws SpddExceptions {

        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVigenciaPlanDesarrolloYTipoProceso(peticion);
        } catch (SpddExceptions | ParseException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    POAIController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_CIERRE_VERSIONES_PDD)
    @Override
    public GenericoDTO validarCierreVersiones(@PathVariable("id") Long idPlanDesarrollo) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.validarCierreVersiones(idPlanDesarrollo);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO)
    @Override
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddIndicadorCargadoDeArchivo();
        } catch (Exception e) {
            e.printStackTrace();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO_MAS_OPCION_OTROINDICADOR)
    @Override
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador();
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO)
    @Override
    public GenericoDTO consultarTodospdlNivelAtributoFiltrado(@RequestBody PdlNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodospdlNivelAtributoFiltrado(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_FILTRADO)
    @Override
    public GenericoDTO obtenerTodosPddNivelAtributofiltrados(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTodosPddNivelAtributofiltrados(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDMETARESULTADO_PARA_PDL_FILTRADO)
    @Override
    public GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(@RequestBody PddMrPdlDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarTodosMetaResultadoParaPdlFiltrados(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDDMETARESULTADO_PARA_PDL_POR_ID)
    @Override
    public PddMrPdlDTO consultarMetaResultadoParaPdlporId(@PathVariable("id") Long idPddMrPdl) {
        PddMrPdlDTO respuesta = new PddMrPdlDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarMetaResultadoParaPdlporId(idPddMrPdl);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_RESULTADO_DISPONIBLES_PARA_ASOCIAR_A_PDL)
    @Override
    public GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(@RequestBody PdlDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_RESULTADO_A_PDL)
    @Override
    public PddMrPdlDTO registrarPddMetaResultadoAPdl(@RequestBody PddMrPdlDTO peticion) {
        PddMrPdlDTO respuesta = new PddMrPdlDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMetaResultadoAPdl();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMrPdl(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarPddMetaResultadoAPdl(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ASOCIACION_META_RESULTADO_A_PDL)
    @Override
    public PddMrPdlDTO eliminarAsociacionMetaResultadoAPdl(@PathVariable("id") Long idMetaResultado) {
        PddMrPdlDTO respuesta = new PddMrPdlDTO();
        try {
            respuesta = ipPlanDistritalEliminarService.eliminarAsociacionMetaResultadoAPdl(idMetaResultado);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_DOS_RUTAS)
    @Override
    public GenericoDTO obtenerTodosMetaProductoPorDosRutas(@PathVariable("id") Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTodosMetaProductoPorDosRutas(idPlanDesarrollo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_MP_ANUALIZAR_TOTAL_MAGNITUD_Y_VALOR_POR_VIGENCIA_Y_ID_MP)
    @Override
    public GenericoDTO obtenerAnualizacionEntidadesPorIdMPYVIgencias(@PathVariable("id") Long idMetaProducto) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerAnualizacionEntidadesPorIdMPYVIgencias(idMetaProducto);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_PDDMETAPRODUCTO_SIN_PRESUPUESTO)
    @Override
    public RespuestaDTO validarPddMetaProductoSinPresupuesto(@PathVariable("id") Long idPlanDesarrollo) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.validarPddMetaProductoSinPresupuesto(idPlanDesarrollo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_META_PRODUCTO_POR_ID)
    @Override
    public PddMetaProductoDTO obtenerMetaProductoPorId(@PathVariable("id") Long idMetaProducto) throws SpddExceptions {

        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.obtenerMetaProductoPorId(idMetaProducto);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDACION_PDD_TEMA_Y_SUB_TEMA)
    @Override
    public RespuestaDTO validarTemasYSubTemas(@RequestBody PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.validarTemasYSubTemas(pddTemaTransversalDTO);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ASOCIAR_ARCHIVO_INDICADOR)
    @Override
    public PddIndicadorDTO asociarArchivoIndicador(@RequestBody PddIndicadorDTO pddIndicadorDTO) {
        PddIndicadorDTO respuesta = new PddIndicadorDTO();
        try {
            respuesta = ipPlanDistritalModificarService.modificarArchivoPddIndicador(pddIndicadorDTO);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());

        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_RESULTADO_A_PDL)
    @Override
    public PddMrPdlDTO modificarPddMetaResultadoAPdl(@RequestBody PddMrPdlDTO peticion) {
        PddMrPdlDTO respuesta = new PddMrPdlDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMetaResultadoAPdl();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMrPdl(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddMetaResultadoAPdl(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_COPIAR_A_PLAN_DE_ACCION)
    @Override
    public RespuestaDTO copiaAPlanDeAccion(@PathVariable("id") Long idPdd) {

        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = ipPlanDistritalModificarService.copiaAPlanDeAccion(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_BALANCEO_PDD)
    @Override
    public RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdd(
            @PathVariable("id") Long idPlanDesarrollo) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdd(idPlanDesarrollo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_BALANCEO_PDL)
    @Override
    public RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdl(
            @PathVariable("id") Long idPlanLocal) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdl(idPlanLocal);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_CAPITULO8_CIERRE_DE_VERSIONES)
    @Override
    public RespuestaDTO validarCapitulo8CierreDeVersiones(@PathVariable("id") Long idPlanDesarrollo) {
        RespuestaDTO respuesta = new RespuestaDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.validarCapitulo8CierreDeVersiones(idPlanDesarrollo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TEMAS_POR_ENTIDAD)
    @Override
    public GenericoDTO obtenerTemasPorCodigoEntidad(
            @PathVariable("id") String codigoEntidad, @PathVariable("idPdd") Long idPdd,
            @PathVariable("esAlcaldia") boolean esAlcaldia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTemasPorCodigoEntidad(codigoEntidad, idPdd, esAlcaldia);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_TEMA_TRANSVERSAL)
    @Override
    public GenericoDTO obtenerTemasPorIdPdd(@PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTemasPorIdPdd(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null)
            );
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPReporteController.class
            );
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_INDICADORES_META_PRODUCTO)
    @Override
    public GenericoDTO obtenerIndicadoresMetaProducto(@PathVariable("id") Long idMetaProducto) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerIndicadoresMetaProducto(idMetaProducto);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_AVANCE_DE_ENTIDADES)
    @Override
    public GenericoDTO obtenerAvanceDeEntidades(@PathVariable("id") Long idIndMetaProducto) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerAvanceDeEntidades(idIndMetaProducto);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_AVANCE_DE_ENTIDADES_FECHA)
    @Override
    public GenericoDTO obtenerAvanceDeEntidadesFecha(
            @PathVariable("id") Long idIndMetaProducto, @PathVariable("idPlanificacion") Long idPlanificacion) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerAvanceDeEntidadesFecha(idIndMetaProducto, idPlanificacion);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_ENTRANTE)
    @Override
    public PddDTO obtenerPddEntrante() {
        PddDTO respuesta = new PddDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPddEntrante();

        } catch (Exception e) {

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_SALIENTE)
    @Override
    public PddDTO obtenerPddSaliente() {
        PddDTO respuesta = new PddDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPddSaliente();

        } catch (Exception e) {

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_REGISTRAR_ARMONIZACION_ENTIDAD)
    @Override
    public GenericoDTO obtenerRegistrarTodosArmonizacionEntidad(@RequestBody PddEntArmonizacionDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerTodosArmonizacionEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddEntArmonizacion(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalConsultarService.obtenerRegistrarTodosArmonizacionEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_INDICADORES_META_RESULTADO)
    @Override
    public GenericoDTO obtenerIndicadoresMetaResultado(@RequestBody PddMRIndicadorDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerIndicadoresMetaResultado(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_SEGUIMIENTO_INDICADOR_META_RESULTADO)
    @Override
    public PddMrIndicadorSegDTO registrarSeguimientoIndicadorMetaResultado(@RequestBody PddMrIndicadorSegDTO peticion) {

        PddMrIndicadorSegDTO respuesta = new PddMrIndicadorSegDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarPddMrIndicadorSeg();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMrIndicadorSeg(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarSeguimientoIndicadorMetaResultado(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO)
    @Override
    public GenericoDTO obtenerMetasResultadoPorIdMetaResultado(@PathVariable("id") Long idMetaResultado) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerMetasResultadoPorIdMetaResultado(idMetaResultado);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_METAS_RESULTADO)
    @Override
    public PddMetaResultadoSegDTO registrarMetasResultado(@RequestBody PddMetaResultadoSegDTO peticion) {

        PddMetaResultadoSegDTO respuesta = new PddMetaResultadoSegDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarPddMetaResultadoSeg();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMetaResultadoSeg(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.registrarMetasResultado(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_METAS_PRODUCTO_SIN_AVANCE_TODAS_ENTIDADES)
    @Override
    public GenericoDTO metasProductoSinAvanceTodasEntidades(@RequestBody PddMetaResultadoSegDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            PddMetaProductoDTO filtro = new PddMetaProductoDTO();
            filtro.setIdMetaResultado(peticion.getIdMetaResultado());
            filtro.setEsFormulacion(0L);
            filtro.setEsPdl(0L);
            filtro.setPagina(0);
            filtro.setTamanioPagina(Integer.MAX_VALUE);
            GenericoDTO metasProductoAsociadas = ipPlanDistritalConsultarService.consultarMetaProductoPorMR(filtro);
            respuesta = ipPlanDistritalRegistrarService.obtenerMetasProductoSinAvanceTodasEntidades(peticion, metasProductoAsociadas);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SEGUIMIENTO_GENERAL_DE_REGALIAS)
    @Override
    public GenericoDTO obtenerSeguimientoGeneralDeRegalias(@PathVariable("id") Long idNivelAtributo) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerSeguimientoGeneralDeRegalias(idNivelAtributo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SEGUIMIENTO_GENERAL_DE_REGALIAS_AVANCE)
    @Override
    public GenericoDTO obtenerSeguimientoGeneralDeRegaliasAvance(@PathVariable("id") Long idProySgr) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerSeguimientoGeneralDeRegaliasAvance(idProySgr);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_PROYECTO_SGR_AVANCE)
    @Override
    public PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(@RequestBody PddProyectoSgrAvanceDTO peticion) {
        PddProyectoSgrAvanceDTO respuesta = new PddProyectoSgrAvanceDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarPddProyectoSgrAvance();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddProyectoSgrAvance(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.guardarPddProyectoSgrAvance(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_JUSTIFICACION_Y_CONTINUIDAD_PDD_ARMONIZACION_PROY)
    @Override
    public PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(
            @RequestBody PddArmonizacionProyDTO peticion) {

        PddArmonizacionProyDTO respuesta = new PddArmonizacionProyDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar
                .modificarContinuidadYJustificacionPddArmonizacionProy();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validacionPddArmonizacionProy(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService
                        .modificarContinuidadYJustificacionPddArmonizacionProy(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_ARMONIZACION_PROY)
    @Override
    public PddArmonizacionProyDTO registrarPddArmonizacionProy(@RequestBody PddArmonizacionProyDTO peticion) {
        PddArmonizacionProyDTO respuesta = new PddArmonizacionProyDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddArmonizacionProy();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validacionPddArmonizacionProy(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.guardarPddArmonizacionProy(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_AVANCE_DE_ENTIDADES)
    @Override
    public RespuestaDTO guardarAvanceDeEntidades(@RequestBody PaIndSeguimientoDTO peticion) {
        RespuestaDTO respuesta = new PaIndSeguimientoDTO();

        try {
            respuesta = ipPlanDistritalRegistrarService.guardarAvanceDeEntidades(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PA_AFS_PLANIFICACION_POR_ID_PDD_Y_ID_LS_PROCESO)
    @Override
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(@RequestBody PaAfsPlanificacionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validacionobtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalConsultarService.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_PRODUCTO_SEG_POR_ID_META_PRODUCTO)
    @Override
    public GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(@PathVariable("id") Long idMetaProducto) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTodosPddMetaProductoSegPorIdMetaProducto(idMetaProducto);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_SEG)
    @Override
    public PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(@RequestBody PddMetaProductoSegDTO peticion) {
        PddMetaProductoSegDTO respuesta = new PddMetaProductoSegDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.guardarPddMetaProductoSegDTO();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validacionGuardarPddMetaProductoSeg(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalRegistrarService.guardarPddMetaProductoSegDTO(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_MR_INDICADOR_SEG_POR_ID_IND_MR)
    @Override
    public GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(@PathVariable("id") Long idIndMr) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTodosPddMrIndicadorSegPorIdIndMr(idIndMr);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_PDD_META_PRODUCTO)
    @Override
    public PddMetaProductoDTO obtenerEstructuraPddMetaProducto(@PathVariable("id") Long idMetaProducto) {
        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEstructuraPddMetaProducto(idMetaProducto);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_PDD_META_RESULTADO)
    @Override
    public PddMetaResultadoDTO obtenerEstructuraPddMetaResultado(@PathVariable("id") Long idMetaResultado) {
        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEstructuraPddMetaResultado(idMetaResultado);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_NIVEL_ATRIBUTO_POR_ID)
    @Override
    public PddNivelAtributoDTO obtenerPddNivelAtributoPorId(@PathVariable("id") Long idAtributo) {
        PddNivelAtributoDTO respuesta = new PddNivelAtributoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPddNivelAtributoPorId(idAtributo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PA_IND_SEGUIMIENTO_POR_ID_IND_META_Y_PLANIFICACION)
    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdIndMetaYPlanificacion(@PathVariable("idIndMeta") Long idIndMeta,
                                                                              @PathVariable("idPlanificacion") Long idPlanificacion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTodosPaIndSeguimientoPorIdIndMetaYPlanificacion(idIndMeta, idPlanificacion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_DISTRIBUCION_SALDO_LIBRE_AFECTACION_ENTIDAD)
    @Override
    public GenericoDTO obtenerDistribucionSaldoLibreAfectacionParaEntidad(@RequestBody PddEntArmonizacionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerDistribucionSalgoLibreAfectacionEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddEntArmonizacion(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalConsultarService
                        .obtenerTodosPddArmonizacionProySaldoLibreAfectacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_PRODUCTO_POR_ID_PDD_RUTA_NIVEL)
    @Override
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(@PathVariable("id") Long idPlanDesarrollo,
                                                                    @PathVariable("esGerencia") boolean esGerencia) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTodosPddMetaProductoPorIdPddRutaNivel(idPlanDesarrollo, esGerencia);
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

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_EDITAR_PDD_ARMONIZACION_PROY)
    @Override
    public PddArmonizacionProyDTO modificarPddArmonizacionProy(@RequestBody PddArmonizacionProyDTO peticion) {
        PddArmonizacionProyDTO respuesta = new PddArmonizacionProyDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddArmonizacionProy();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validacionPddArmonizacionProy(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.modificarPddArmonizacionProy(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PROYECTOS_DEL_BANCO_PARA_AGREGACION_ARMONIZACION)
    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionParaAgregacionArmonizacion(
            @RequestBody PddEntArmonizacionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar
                .obtenerTodosBpProyectoInversionParaAgregacionArmonizacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddEntArmonizacion(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalConsultarService
                        .obtenerTodosBpProyectoInversionParaAgregacionArmonizacion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_FINALIZAR_PROCESO_ARMONIZACION)
    @Override
    public PddEntArmonizacionDTO finalizarProcesoArmonizacionEntidad(@RequestBody PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();

        try {
            respuesta = ipPlanDistritalModificarService.finalizarProcesoArmonizacion(peticion);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_CERRAR_PROCESO_ARMONIZACION_ENTIDAD)
    @Override
    public PddEntArmonizacionDTO cerrarProcesoArmonizacionEntidad(@RequestBody PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.cerrarProcesoArmonizacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddEntArmonizacion(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.cerrarProcesoArmonizacionEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ABRIR_PROCESO_ARMONIZACION_ENTIDAD)
    @Override
    public PddEntArmonizacionDTO abrirProcesoArmonizacionEntidad(@RequestBody PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.abrirProcesoArmonizacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddEntArmonizacion(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalModificarService.abrirProcesoArmonizacionEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_ARMONIZACION_PROY)
    @Override
    public PddArmonizacionProyDTO eliminarPddArmonizacionProy(@RequestBody PddArmonizacionProyDTO peticion) {
        PddArmonizacionProyDTO respuesta = new PddArmonizacionProyDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.eliminarPddArmonizacionProy();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validacionPddArmonizacionProy(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalEliminarService.eliminarPddArmonizacionProy(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ARMONIZACION_ENTIDAD_PARA_CONSULTA)
    @Override
    public GenericoDTO obtenerInformacionArmonizacionParaConsulta(@RequestBody PddEntArmonizacionDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerTodosArmonizacionEntidadParaConsulta();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddEntArmonizacion(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipPlanDistritalConsultarService.obtenerTodosArmonizacionEntidadParaConsulta(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDARMONIZACIONPROY_POR_CODIGOENTIDAD)
    @Override
    public GenericoDTO consultarTodosPddArmonizacionProyPorCodigoEntidad(
            @PathVariable("codigoEntidad") String codigoEntidad,
            @PathVariable("idPlanDesarrolloSaliente") Long idPlanDesarrolloSaliente) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddArmonizacionProyPorCodigoEntidad(codigoEntidad, idPlanDesarrolloSaliente);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDDENTARMONIZACION_POR_IDPLANDESARROLLO)
    @Override
    public PddEntArmonizacionDTO consultarPddEntArmonizacionPorIdPlanDesarrollo(
            @PathVariable("idPlan") Long idPlanDesarrollo) {
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarPddEntArmonizacionPorIdPlanDesarrollo(idPlanDesarrollo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_DEL_PLANDESARROLLO_POR_IDPROYECTOESTRATEGICO)
    @Override
    public GenericoDTO consultarEstructuraDelPlanDesarrolloIdProyectoEstrategico(
            @PathVariable("id") Long idProyectoEstrategico) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarEstructuraDelPlanDesarrolloIdProyectoEstrategico(idProyectoEstrategico);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_DEL_PLANDESARROLLOLOCAL_POR_IDPROYECTOESTRATEGICOLOCAL)
    @Override
    public GenericoDTO consultarEstructuraDelPlanDesarrolloLocalPorIdProyectoEstrategicoLocal(
            @PathVariable("id") Long idProyectoEstrategicoLocal) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarEstructuraDelPlanDesarrolloLocalPorIdProyectoEstrategicoLocal(idProyectoEstrategicoLocal);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDNIVELATRIBUTODTO_DE_NIVEL1_DE_PLANDESARROLLO_RELACIONADOS_A_ENTIDAD)
    @Override
    public GenericoDTO consultarTodosPddNivelAtributoDeNivel1DePlanDesarrolloRelacionadosAEntidad(@PathVariable("idPlanDesarrollo") Long idPlanDesarrollo,
                                                                                                  @PathVariable("codigoEntidad") String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddNivelAtributoDeNivel1DePlanDesarrolloRelacionadosAEntidad(idPlanDesarrollo, codigoEntidad);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANDESARROLLO_RELACIONADOS_A_ENTIDAD)
    @Override
    public GenericoDTO consultarTodosPddNivelAtributoDeNivelNDePlanDesarrolloRelacionadosAEntidad(@RequestBody PddNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPddNivelAtributoDeNivelNDePlanDesarrolloRelacionadosAEntidad(peticion);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDLNIVELATRIBUTODTO_DE_NIVEL1_DE_PLANLOCAL_RELACIONADOS_A_ENTIDAD)
    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoDeNivel1DePlanLocalRelacionadosAEntidad(@PathVariable("idPlanLocal") Long idPlanLocal,
                                                                                             @PathVariable("codigoEntidad") String codigoEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPdlNivelAtributoDeNivel1DePlanLocalRelacionadosAEntidad(idPlanLocal, codigoEntidad);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDLNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANLOCAL_RELACIONADOS_A_ENTIDAD)
    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoDeNivelNDePlanLocalRelacionadosAEntidad(@RequestBody PdlNivelAtributoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService
                    .consultarTodosPdlNivelAtributoDeNivelNDePlanLocalRelacionadosAEntidad(peticion);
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


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_ACTIVO)
    @Override
    public GenericoDTO consultarTodosPddOrdenadoPorActivo(@RequestBody PddDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.pddObtenerPDDsOrdenadoxActivo(peticion);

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


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NEW)
    @Override
    public GenericoDTO consultarTodosPdlNew(@RequestBody PdlDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.pdlObtenerPDLsNew(peticion);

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


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO_PDD)
    @Override
    public GenericoDTO consultarMestasResultadoxPdd(@RequestBody Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.consultarMetasResultadoxPdd(idPlanDesarrollo);

        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO_PROY_ESTRATEGICO)
    @Override
    public GenericoDTO consultarMetasResultadoxProyEstrategico(@PathVariable("idAtributo") Long idAtributo, @PathVariable("idPdd") Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.consultarMetasResultadoxProyEstrategico(idAtributo, idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_PRODUCTO_RESULTADO_PDD)
    @Override
    public GenericoDTO consultarMestasProductoResultadoxPdd(@RequestBody Long idMetar) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.consultarMetasResultadoProducto(idMetar);

        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }


    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ENTIDADES_PRODUCTO)
    @Override
    public GenericoDTO consultarEntidadesProductoResultadoxPdd(@RequestBody Long idMetap) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.consultarEntidadesMetaResultadoProducto(idMetap);

        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SECTORES_PRODUCTO)
    @Override
    public GenericoDTO consultarSectoresProductoResultadoxPdd(@RequestBody Long idMetap) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipPlanDistritalConsultarService.consultarSectoresMetaResultadoProducto(idMetap);

        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA),
                    NHSPDDConstantes.SEVERIDAD_FATAL, IPPlanDistritalController.class);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PROGRAMAS_GOBIERNO)
    @Override
    public GenericoDTO obtenerProgramasGobiernoF01Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerProgramasGobiernoF01Sv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VERSIONES)
    @Override
    public GenericoDTO obtenerVersionesF01Ct(@RequestBody Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVersionesF01Sv(idPdg);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES)
    @Override
    public GenericoDTO obtenerNivelesF01Ct(@RequestBody Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivelesF01Sv(idPdg);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES_F01)
    @Override
    public GenericoDTO obtenerNivelesF0101Ct(@RequestBody Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivelesF0101Sv(idPdg);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_COMPONENTES)
    @Override
    public GenericoDTO obtenerComponentesF01Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerComponentesF01Sv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES)
    @Override
    public GenericoDTO obtenerSectoresF01Ct(@RequestBody Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerSectoresF01Sv(idPdg);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES_LIST_FRONT)
    @Override
    public GenericoDTO obtenerSectoresListFront(@RequestBody Long idPdg) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerSectores(idPdg);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_POTS)
    @Override
    public GenericoDTO obtenerPots07Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPots07Sv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDS_X_POT)
    @Override
    public GenericoDTO obtenerPdd04Ct(@RequestBody Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPdd04Sv(idPot);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_X_POT)
    @Override
    public GenericoDTO obtenerEntidad04Ct(@RequestBody Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEntidad04Sv(idPot);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_FECHA_CORTE)
    @Override
    public GenericoDTO obtenerFechaCorte09Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerFechaCorte09Sv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_DISTRITAL)
    @Override
    public GenericoDTO obtenerFechaCorteSeguimientoDistrital(@PathVariable("pdd") Long pdd, @PathVariable("vigencia") Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerFechaCorteSeguimientoDistrital(pdd, vigencia);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_PDD_CODIGO_ENTIDAD)
    @Override
    public GenericoDTO obtenerPlanificacionSeguimientoPorPDDYEntidad(@PathVariable("pdd") Long pdd, @PathVariable("codigoEntidad") String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanificacionSeguimientoPorPDDYEntidad(pdd, codigoEntidad);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_DISTRITAL_PDD_CODIGO_ENTIDAD)
    @Override
    public GenericoDTO obtenerPlanificacionSeguimientoDistritalPorPDDYEntidad(@PathVariable("pdd") Long pdd, @PathVariable("codigoEntidad") String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanificacionSeguimientoDistritalPorPDDYEntidad(pdd, codigoEntidad);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_LOCAL)
    @Override
    public GenericoDTO obtenerFechaCorteSeguimientoLocal(
            @PathVariable("pdd") Long pdd, @PathVariable("vigencia") Long vigencia,
            @PathVariable("esAlcaldia") Boolean esAlcaldia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerFechaCorteSeguimientoLocal(pdd, vigencia, esAlcaldia);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDE_X_PDDS)
    @Override
    public GenericoDTO obtenerPddE20Ct(@RequestBody Long idPddS) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPddE20Sv(idPddS);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ATRIB_X_NVL)
    @Override
    public GenericoDTO obtenerComponentes16Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerComponentes16Sv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NVL1_REPO19)
    @Override
    public GenericoDTO obtenerNivel1Repo19Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivel1_19Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NVL2_REPO19)
    @Override
    public GenericoDTO obtenerNivel2Repo19Ct(@RequestBody Long idNivel1) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivel2_19Sv(idNivel1);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NVL8_REPO19)
    @Override
    public GenericoDTO obtenerNivel8Repo19Ct(@RequestBody Long idNivel8) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivel8_19Sv(idNivel8);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO21)
    @Override
    public GenericoDTO obtenerEntidades21Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEntidades21Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO23)
    @Override
    public GenericoDTO obtenerEntidades23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEntidades23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_TEMAS_REPO21)
    @Override
    public GenericoDTO obtenerTemas21Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerTemas21Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SUBTEMAS_REPO21)
    @Override
    public GenericoDTO obtenerSubtemas21Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerSubtemas21Sv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_UBICACIONES_REPO21)
    @Override
    public GenericoDTO obtenerUbicaciones21Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerUbicaciones21Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VIGENCIAS_REPO22)
    @Override
    public GenericoDTO obtenerVigencias22Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVigencias22Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVEL2_X_PDD_REPO23)
    @Override
    public GenericoDTO obtenerNivel2Repo23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivel2_23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGION_REPO23)
    @Override
    public GenericoDTO obtenerRegion23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerRegion23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OCAD_REPO23)
    @Override
    public GenericoDTO obtenerOcad23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerOcad23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_BPIN_REPO23)
    @Override
    public GenericoDTO obtenerBpin23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerBpin23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PROY_REPO23)
    @Override
    public GenericoDTO obtenerProyect23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerProyect23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SECTOR_REPO23)
    @Override
    public GenericoDTO obtenerSector23Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerSector23Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_INDICADOR_REPO24)
    @Override
    public GenericoDTO obtenerIndicadores24Ct(@RequestBody Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerIndicadores24Sv(idPdd);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VIGENCIAS_REPO25)
    @Override
    public GenericoDTO obtenerVigencias25Ct(@RequestBody Long idPdl) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVigencias25Sv(idPdl);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVEL3_REPO26)
    @Override
    public GenericoDTO obtenerNivel3Repo23Ct(@RequestBody Long idNivel2) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerNivel3_26Sv(idNivel2);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDS_REPO20)
    @Override
    public GenericoDTO obtenerPddSaliente20Ct() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPddSaliente20Sv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDE_REPO20)
    @Override
    public GenericoDTO obtenerPddEntrante20Ct(@RequestBody Long idPddS) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPddEntrante20Sv(idPddS);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO20)
    @Override
    public GenericoDTO obtenerEntidades20Ct(@RequestBody String para) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerEntidades20Sv(para);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_INSERTAR_ENTIDADES_TEMP)
    @Override
    public GenericoDTO insertarEntidadesTempCt() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.insertarEntidadesTempSv();
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ENTIDADES_TEMP)
    @Override
    public GenericoDTO eliminarEntidadesTempCt(@RequestBody String tabla) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.eliminarEntidadesTempSv(tabla);
        } catch (SpddExceptions e) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                            PaqueteMensajeEnum.ERRORES, null
                    ));
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA
                    ),
                    NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPPlanDistritalController.class
            );
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO)
    @Override
    public GenericoDTO validarIngresoPlanAccion(@RequestBody GenericoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.validarIngresoPlanAccion(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO_SIN_ENTIDAD)
    @Override
    public GenericoDTO validarIngresoPlanAccionSinEntidad(@RequestBody GenericoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.validarIngresoPlanAccionSinEntidad(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA)
    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionValida(@RequestBody GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanificacionValida(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA_FECHAS)
    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionValidaFechas(@RequestBody GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanificacionValidaFechas(peticion);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_VERSION_REPORTES)
    @Override
    public GenericoDTO obtenerVersionPorEntidadPlanificacion(@PathVariable Long idArgumento, @PathVariable String codigoEntidad, @PathVariable Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVersionPorEntidadPlanificacion(idArgumento, codigoEntidad, idPlanificacion);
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

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idArgumento     id regla para filtrar
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_VERSION_ID_PLANIFICACION)
    @Override
    public GenericoDTO obtenerVersionPorIdPlanificacion(@PathVariable Long idArgumento, @PathVariable Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVersionPorIdPlanificacion(idArgumento, idPlanificacion);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPREPORTE_GET_VERSION_ID_PLANIFICACION)
    @Override
    public GenericoDTO obtenerVersionIpPorIdPlanificacion(@PathVariable Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVersionIpPorIdPlanificacion(idPlanificacion);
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


    /**
     * Obtiene las la lista simple para cambio pie de pagina
     *
     * @param idVersion  id referente a la version seleccionada en el filtro
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTES_GET_OBTENER_ARGUMENTO_LISTA_SIMPLE_POR_ID)
    @Override
    public ArgumentoListaSimpleDTO obtenerArgumentoListaSimplePorIdVersion(@PathVariable Long idVersion) throws SpddExceptions {
        ArgumentoListaSimpleDTO respuesta = new ArgumentoListaSimpleDTO();
        try {
            respuesta = sessionFacadeAFS.consultarArgumentoListaSimplePorId(idVersion);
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


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_ENTIDAD_CODIGO_PLAN_VIGENCIA)
    @Override
    public GenericoDTO obtnerVPlanificacionEntidadPorCodigoPlanVersion(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo, @PathVariable Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtnerVPlanificacionEntidadPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_TIPO_VALIDACION_CODIGO_PLAN_VIGENCIA_SV + "{codigoEntidad}/{idPlanDesarrollo}/{vigencia}")
    @Override
    public GenericoDTO obtenerVTipoValidacionPorCodigoPlanVersion(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo, @PathVariable Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVTipoValidacionPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_VALIDACION_CODIGO_PLAN_VIGENCIA_SV)
    @Override
    public GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDDAnio(@RequestBody VPlanificacionesEntidadDTO vPlanificacionesEntidadDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionAperturaPorEntidadPDDAnio(vPlanificacionesEntidadDTO.getCodigoEntidad(), vPlanificacionesEntidadDTO.getIdPlanDesarrollo(), vPlanificacionesEntidadDTO.getTipo(), vPlanificacionesEntidadDTO.getVigencia());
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_TIPO_VALIDACION_CODIGO_PLAN_VIGENCIA_PDD_ENTIDAD_SV + "{codigoEntidad}/{idPlanDesarrollo}")
    @Override
    public GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDD(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionAperturaPorEntidadPDD(codigoEntidad, idPlanDesarrollo);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_APERTURA)
    @Override
    public GenericoDTO obtnerVPlanificacionApertura(@RequestBody VPlanificacionesEntidadDTO vPlanificacionesEntidadDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtnerVPlanificacionApertura(vPlanificacionesEntidadDTO.getCodigoEntidad(), vPlanificacionesEntidadDTO.getIdPlanDesarrollo(), vPlanificacionesEntidadDTO.getFecha(), vPlanificacionesEntidadDTO.getTipo(), vPlanificacionesEntidadDTO.getVigencia());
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


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_ENTIDAD_CODIGO_PLAN)
    @Override
    public GenericoDTO obtenerVPlanificacionesEntidadPorCodigoPlan(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionesEntidadPorCodigoPlan(codigoEntidad, idPlanDesarrollo);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION)
    @Override
    public GenericoDTO obtenerVPlanificacionesVersionValidacion(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo, @PathVariable Long idLsProceso, @PathVariable Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionesVersionValidacion(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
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


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION_ENTIDAD_PDD_SV)
    @Override
    public GenericoDTO obtenerVPlanificacionVersionValidacionEntidadPdd(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo, @PathVariable Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionVersionValidacionEntidadPdd(codigoEntidad, idPlanDesarrollo, idPlanificacion);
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


    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION_ENTIDAD_PDD_RP_SV)
    @Override
    public GenericoDTO obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo, @PathVariable Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(codigoEntidad, idPlanDesarrollo, idPlanificacion);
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION_SEGUIMIENTO)
    @Override
    public GenericoDTO obtenerVPlanificacionesVersionValidacionSeguimiento(@PathVariable String codigoEntidad, @PathVariable Long idPlanDesarrollo, @PathVariable Long idLsProceso, @PathVariable Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipPlanDistritalConsultarService.obtenerVPlanificacionesVersionValidacionSeguimiento(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA_SIN_ENTIDAD)
    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionValidaSinEntidad(@RequestBody GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanificacionValidaSinEntidad(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR)
    @Override
    public PaAfsPlanAperturaDTO obtenerPlanAperturaAnterior(@RequestBody GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanificacionAnterior(peticion);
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

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR)
    @Override
    public PaAfsPlanValidacionDTO obtenerPlanValidacionAnterior(@RequestBody GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanValidacionDTO respuesta = new PaAfsPlanValidacionDTO();

        try {
            respuesta = ipPlanDistritalConsultarService.obtenerPlanValidacionAnterior(peticion);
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
}
