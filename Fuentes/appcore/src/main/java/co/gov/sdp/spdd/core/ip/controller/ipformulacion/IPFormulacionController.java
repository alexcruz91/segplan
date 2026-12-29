package co.gov.sdp.spdd.core.ip.controller.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.controller.handler.RequestHandlerController;
import co.gov.sdp.spdd.core.ip.icontroller.ipformulacion.IIPFormulacionController;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionConsultarService;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionEliminarService;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionModificarService;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionRegistrarService;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.hibernate.exception.GenericJDBCException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.transaction.RollbackException;
import java.util.List;
import java.util.Map;

/**
 * Controlador del modulo IP que se expone para ser consumido. Condensara los
 * Capítulos 5, 6, 7, 8 y 9.
 *
 * @author DANIEL
 * @version 1.0 24/02/2020
 */
@RestController
public class IPFormulacionController implements IIPFormulacionController {

    /**
     * Inyeccion del Service de registro
     */
    @Autowired
    IIPFormulacionRegistrarService ipFormulacionRegistrarService;

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IIPFormulacionConsultarService ipFormulacionConsultarService;

    /**
     * Inyeccion del Service de modificar
     */
    @Autowired
    IIPFormulacionModificarService ipFormulacionModificarService;

    /**
     * Inyeccion del Service de eliminar
     */
    @Autowired
    IIPFormulacionEliminarService ipFormulacionEliminarService;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_HISVPDDCOMPROMISO)
    @Override
    public GenericoDTO obtenerHisVPddCompromisoTodos(@RequestBody HisVPddCompromisoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.obtenerPaginado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_MODIFICAR_PDD_COMPETENCIA_ASOCIADA)
    @Override
    public PddCompetenciaAsociadaDTO registrarModificarCompetenciaAsociada(
            @RequestBody PddCompetenciaAsociadaDTO peticion) throws SpddExceptions {

        PddCompetenciaAsociadaDTO respuesta = new PddCompetenciaAsociadaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddCompetenciaAsociada();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddCompetenciaAsociada(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                if (peticion.getIdCompetencia() == null)
                    respuesta = ipFormulacionRegistrarService.registrarPddCompetenciaAsociada(peticion);
                else
                    respuesta = ipFormulacionModificarService.modificarPddCompetenciaAsociada(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_COMPROMISO_ESTRATEGICO)
    @Override
    public GenericoDTO obtenerCompromisoEstrategicoTodos(@RequestBody CompromisoEstrategicoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.compromisoEstrategicoObtenerPaginado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_METAS_COMPROMISO_ESTRATEGICO)
    @Override
    public GenericoDTO consultarMetasCompromistoEstrategico(@PathVariable("id") Long idEspecifico)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarMetasCompromistoEstrategico(idEspecifico);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPETENCIAS_ASOCIADAS_POR_ID_SECTOR)
    @Override
    public GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(@PathVariable("id") Long idSector)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddCompetenciaAsociadaPorIdSector(idSector);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODAS_PDD_COMPETENCIAS_ASOCIADAS)
    @Override
    public GenericoDTO consultarTodasPddCompetenciaAsociada() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodasPddCompetenciaAsociada();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_COMPROMISO_ESTRATEGICO)
    @Override
    public CompromisoEstrategicoDTO registrarCompromisoEstrategico(@RequestBody CompromisoEstrategicoDTO peticion)
            throws SpddExceptions {
        peticion.setEstado(NHSPDDConstantes.ESTADO_ACTIVO);
        peticion.setIdCompromiso(null);
        CompromisoEstrategicoDTO respuesta = new CompromisoEstrategicoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarCompromisoEstrategico();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarCompromisoEstrategico(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarCompromisoEstrategico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_VALIDACION_DILIGENCIAR, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_COMPROMISO_ESTRATEGICO)
    @Override
    public CompromisoEstrategicoDTO modificarCompromisoEstrategico(@RequestBody CompromisoEstrategicoDTO peticion)
            throws SpddExceptions {
        CompromisoEstrategicoDTO respuesta = new CompromisoEstrategicoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarCompromisoEstrategico();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarCompromisoEstrategico(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarCompromisoEstrategico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_VALIDACION_DILIGENCIAR, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO)
    @Override
    public ArbolCompromisoDTO consultarPddCompromisoEspecificoPorIdCompromiso(@PathVariable("id") Long idCompromiso)
            throws SpddExceptions {
        ArbolCompromisoDTO respuesta = new ArbolCompromisoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddCompromisoEspecificoPorIdCompromiso(idCompromiso);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_COMPROMISO_ESPECIFICO)
    @Override
    public PddCompromisoEspecificoDTO registrarPddCompromisoEspecifico(@RequestBody PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions {
        peticion.setIdEspecifico(null);
        PddCompromisoEspecificoDTO respuesta = new PddCompromisoEspecificoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddCompromisoEspecifico();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddCompromisoEspecifico(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarPddCompromisoEspecifico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_COMPROMISO_ESPECIFICO)
    @Override
    public PddCompromisoEspecificoDTO modificarPddCompromisoEspecifico(@RequestBody PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions {
        PddCompromisoEspecificoDTO respuesta = new PddCompromisoEspecificoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddCompromisoEspecifico();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddCompromisoEspecifico(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddCompromisoEspecifico(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDD_COMPROMISO_ESPECIFICO)
    @Override
    public PddCompromisoEspecificoDTO eliminarPddCompromisoEspecifico(
            @PathVariable("id") Long idPddCompromisoEspecifico) throws SpddExceptions {
        PddCompromisoEspecificoDTO respuesta = new PddCompromisoEspecificoDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddCompromisoEspecifico(idPddCompromisoEspecifico);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDD_COMPROMISO)
    @Override
    public GenericoDTO consultarPddCompromisosPorFiltro(@RequestBody PddCompromisoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddCompromisosPorFiltro(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPROMISO_POR_ID_PLAN_DESARROLLO)
    @Override
    public GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(@PathVariable("id") Long idPlan)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddCompromisoPorIdPlanDesarrollo(idPlan);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_COMPROMISO)
    @Override
    public PddCompromisoDTO registrarPddCompromiso(@RequestBody PddCompromisoDTO peticion) throws SpddExceptions {
        peticion.setIdCompromiso(null);
        PddCompromisoDTO respuesta = new PddCompromisoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddCompromiso();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddCompromiso(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarPddCompromiso(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_COMPROMISO)
    @Override
    public PddCompromisoDTO modificarPddCompromiso(@RequestBody PddCompromisoDTO peticion) throws SpddExceptions {
        PddCompromisoDTO respuesta = new PddCompromisoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddCompromiso();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddCompromiso(peticion,
                camposAValidar);
        try {
            if (peticion.getIdEstrategico() == null) {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_SELECCION_COMPROMISO, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                return respuesta;
            }

            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddCompromiso(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_PR_VALORACION_POR_ID_PROBLEMATICA_Y_MOMENTO)
    @Override
    public PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(
            @RequestBody PddPrbValoracionDTO peticion) throws SpddExceptions {
        PddPrbValoracionDTO respuesta = new PddPrbValoracionDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddPrbValoracionPorIdProblematicaYMomento(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_META_COMPROMISO)
    @Override
    public PddMetaDTO registrarMetaPorCompromiso(@RequestBody PddMetaDTO peticion) {
        PddMetaDTO respuesta = new PddMetaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMeta();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMeta(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {

                respuesta = ipFormulacionRegistrarService.registrarMetaPorCompromiso(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_OBRA_CONCRETA)
    @Override
    public PddObraConcretaDTO registrarObraConcretaPorMeta(@RequestBody PddObraConcretaDTO peticion) {
        PddObraConcretaDTO respuesta = new PddObraConcretaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddObraConcreta();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddObraConcreta(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarObraConcretaPorMeta(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_OBRA_CONCRETA)
    @Override
    public PddObraConcretaDTO eliminarPddObraConcreta(@PathVariable("id") Long id) {
        PddObraConcretaDTO respuesta = new PddObraConcretaDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddObraConcreta(id);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_META)
    @Override
    public PddMetaDTO eliminarPddMeta(@PathVariable("id") Long id) {
        PddMetaDTO respuesta = new PddMetaDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddMeta(id);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_OBRA_CONCRETA)
    @Override
    public PddObraConcretaDTO modificarObraConcreta(@RequestBody PddObraConcretaDTO peticion) throws SpddExceptions {
        PddObraConcretaDTO respuesta = new PddObraConcretaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarObraConcreta();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddObraConcreta(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarObraConcreta(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_OBRAS_POR_METAS)
    @Override
    public GenericoDTO consultarObrasPorMeta(@PathVariable("id") Long idMeta) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarObrasConcretasPorMetas(idMeta);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_METAS)
    @Override
    public PddMetaDTO modificarPddMeta(@RequestBody PddMetaDTO peticion) {
        PddMetaDTO respuesta = new PddMetaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddMeta();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMeta(peticion, camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {

                respuesta = ipFormulacionModificarService.modificarPddMeta(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_MODIFICAR_PDD_PRB_VALORACION)
    @Override
    public PddPrbValoracionDTO registrarModificarPddPrbValoracion(@RequestBody PddPrbValoracionDTO peticion)
            throws SpddExceptions {

        PddPrbValoracionDTO respuesta = new PddPrbValoracionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddPrbValoracion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPrbValoracion(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                if (peticion.getIdValoracion() == null)
                    respuesta = ipFormulacionRegistrarService.registrarPddPrbValoracion(peticion);
                else
                    respuesta = ipFormulacionModificarService.modificarPddPrbValoracion(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PBR_POBLACION)
    @Override
    public PddPrbPoblacionDTO eliminarPrbPoblacion(@PathVariable("id") Long idPoblacion) {
        PddPrbPoblacionDTO respuesta = new PddPrbPoblacionDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPrbPoblacion(idPoblacion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PBR_POBLACION)
    @Override
    public PddPrbPoblacionDTO registrarPrbPoblacion(@RequestBody PddPrbPoblacionDTO peticion) {
        PddPrbPoblacionDTO respuesta = new PddPrbPoblacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddPbrPoblacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPbrPoblacion(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {

                respuesta = ipFormulacionRegistrarService.registrarPrbPoblacion(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_META_RESULTADO_POR_ID_PRB_INDICADOR)
    @Override
    public GenericoDTO colsultarPddMetaResultadoPorIDProblematicaIndicador(
            @PathVariable("id") Long idProblematicaIndicador) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarPddMetaResultadoPorIDProblematicaIndicador(idProblematicaIndicador);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_META_RESULTADO)
    @Override
    public PddMetaResultadoDTO registrarPddMetaResultado(@RequestBody PddMetaResultadoDTO peticion)
            throws SpddExceptions {
        peticion.setIdMetaResultado(null);
        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMetaResultado();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMetaResultado(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarPddMetaResultado(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO)
    @Override
    public PddMetaResultadoDTO modificarPddMetaResultado(@RequestBody PddMetaResultadoDTO peticion)
            throws SpddExceptions {
        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddMetaResultado();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMetaResultado(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddMetaResultado(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO_CAPITULO8)
    @Override
    public PddMetaResultadoDTO modificarPddMetaResultadoCapitulo8(@RequestBody PddMetaResultadoDTO peticion) {
        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddMetaResultado();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMetaResultado(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddMetaResultadoCapitulo8(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PBR_POBLACION)
    @Override
    public PddPrbPoblacionDTO modificarPrbPoblacion(@RequestBody PddPrbPoblacionDTO peticion) {
        PddPrbPoblacionDTO respuesta = new PddPrbPoblacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddPbrPoblacion();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPbrPoblacion(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {

                respuesta = ipFormulacionModificarService.modificarPrbPoblacion(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_INDICADORES)
    @Override
    public GenericoDTO consultarPddIndicadorTodos() {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPddIndicadorTodos();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_POR_ID)
    @Override
    public PddProblematicaDTO consultarPddProblematicaPorId(@PathVariable("id") Long idProblematica)
            throws SpddExceptions {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddProblematicaPorId(idProblematica);

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_POR_ID_CON_SUBLOCALIZACION_Y_UPZUPR_CONCATENADAS)
    @Override
    public PddProblematicaDTO consultarPddProblematicaPorIdConSublocalizacionYUpzUprConcatenadas(@PathVariable("id") Long idProblematica) {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddProblematicaPorIdConSublocalizacionYUpzUprConcatenadas(idProblematica);

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_INDICADORES_DE_PROBLEMATICA)
    @Override
    public GenericoDTO consultarPrbIndicadorPorProblematica(@PathVariable("id") Long idProblematica) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPrbIndicadorPorProblematica(idProblematica);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POR_COMPROMISO)
    @Override
    public GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPddProblematicaPorCompromiso(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PROBLEMATICA)
    @Override
    public PddProblematicaDTO registrarPddProblematica(@RequestBody PddProblematicaDTO peticion) throws SpddExceptions {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddProblematica();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddProblematica(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarProblematica(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PRB_INDICADOR)
    @Override
    public PddPrbIndicadorDTO registrarPrbIndicador(@RequestBody PddPrbIndicadorDTO peticion) {

        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddPrbIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPrbIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {

                respuesta = ipFormulacionRegistrarService.registrarPrbIndicador(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PRB_INDICADOR)
    @Override
    public PddPrbIndicadorDTO modificarPrbIndicador(@RequestBody PddPrbIndicadorDTO peticion) {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddPrbIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPrbIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPrbIndicador(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PRB_INDICADOR_CON_INFORMACION_INDICADOR)
    @Override
    public PddPrbIndicadorDTO registrarPrbIndicadorConInformacionDeIndicador(@RequestBody PddPrbIndicadorDTO peticion) {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddPrbIndicadorConInformacionDeIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPrbIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarPrbIndicadorConInformacionDeIndicador(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PRB_INDICADOR_CON_INFORMACION_INDICADOR)
    @Override
    public PddPrbIndicadorDTO modificarPrbIndicadorConInformacionDeIndicador(@RequestBody PddPrbIndicadorDTO peticion) {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddPrbIndicadorConInformacionDeIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddPrbIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPrbIndicadorConInformacionDeIndicador(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDD_PRB_INDICADOR)
    @Override
    public PddPrbIndicadorDTO eliminarPrbIndicador(@PathVariable("id") Long idProbInd) {

        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPrbIndicador(idProbInd);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());

        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_INDICADOR_POR_ID)
    @Override
    public PddIndicadorDTO consultarPddIndicadorPorId(@PathVariable("id") Long id) {
        PddIndicadorDTO respuesta = new PddIndicadorDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddIndicadorPorId(id);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_INDICADOR_Y_PRB_INDICADOR)
    @Override
    public PddPrbIndicadorDTO registrarPddIndicadorYPddPrbIndicador(@RequestBody PddPrbIndicadorDTO peticion) {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarPddIndicadorYPrbIndicador(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarPddIndicadorYPddPrbIndicador(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_INDICADOR_Y_PRB_INDICADOR)
    @Override
    public PddIndicadorDTO modificarPddIndicador(@RequestBody PddIndicadorDTO peticion) {
        PddIndicadorDTO respuesta = new PddIndicadorDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarPddIndicador();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddIndicador(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {

                respuesta = ipFormulacionModificarService.modificarPddIndicador(peticion);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
                spddLogger.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class);
            }
        } catch (JsonProcessingException e) {

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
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
     * @param lenguaje       Lenguaje del sistema, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPROMISO_POR_ID)
    @Override
    public PddCompromisoDTO consultarPddCompromisoPorId(@PathVariable("id") Long id) throws SpddExceptions {
        PddCompromisoDTO respuesta = new PddCompromisoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddCompromisoPorId(id);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE)
    @Override
    public PddDTO consultarPddVigente() throws SpddExceptions {
        PddDTO respuesta = new PddDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddVigente();
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POR_ID_COMPROMISO)
    @Override
    public GenericoDTO consultarProblematicaPorIdCompromiso(@PathVariable("id") Long idCompromiso) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarProblematicaPorIdCompromiso(idCompromiso);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PROBLEMATICA)
    @Override
    public PddProblematicaDTO modificarProblematica(@RequestBody PddProblematicaDTO peticion) throws SpddExceptions {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        try {
            respuesta = ipFormulacionModificarService.modificarPddProblematica(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PROBLEMATICA_MULTIPLES_SUBLOCALIZACIONES_Y_UPZUPR)
    @Override
    public PddProblematicaDTO modificarPddProblematicaMultiplesSublocalidadesYUpzUpr(@RequestBody PddProblematicaDTO peticion) {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        try {
            respuesta = ipFormulacionModificarService.modificarPddProblematicaMultiplesSublocalidadesYUpzUpr(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POBLACION_POR_ID_PROBLEMATICA)
    @Override
    public GenericoDTO consultarTodosPddPrbPoblacionPorIdProblematica(@RequestBody PddPrbPoblacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddPrbPoblacionPorIdProblematica(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_INDICADORES_DE_PROBLEMATICA_FILTRADO)
    @Override
    public GenericoDTO consultarTodosPrbIndicadorFiltrado(@RequestBody PddPrbIndicadorDTO pddPrbIndicadorDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPrbIndicadorFiltrado(pddPrbIndicadorDTO);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_TODOS)
    @Override
    public GenericoDTO obtenerTodosPddProblematica() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPddProbleatica();
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_COMPROMISOS_ESPECIFICOS_FILTRADO)
    @Override
    public GenericoDTO consultarPddCompromisoEspecificoFitlrado(@RequestBody PddCompromisoEspecificoDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPddCompromisoEspecificoFiltrado(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_METAPRODUCTO_ANUALIZAR)
    @Override
    public PddMetaProductoDTO registrarPddMetaProductoConSuAnualizar(@RequestBody PddMetaProductoDTO peticion) {

        PddMetaProductoDTO respuesta = peticion;

        try {
            respuesta = ipFormulacionRegistrarService.registrarPddMetaProductoConSuAnualizar(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDD_METARESULTADO_POR_IDPROBLEMATICA)
    @Override
    public GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(@PathVariable("id") Long idProblematica) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPddMetaResultadoPorIdProblematica(idProblematica);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_MP_ENTIDAD)
    @Override
    public PddMpEntidadDTO guardarMpEntidad(@RequestBody PddMpEntidadDTO peticion) {

        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        peticion.setEstado(1L);
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMpEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpEntidad(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.guardarMpEntidad(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException | SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());

        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDPMENTIDADANUALIZAR_POR_IDMPENTIDAD)
    @Override
    public GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(@PathVariable("id") Long idMpEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(idMpEntidad);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDDNIVELATRIBUTO_NIVEL_UNO_Y_DOS_POR_IDPROYECTOESTRATEGICO)
    @Override
    public PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(
            @PathVariable("id") Long idProyecEstrategico) {
        PddNivelAtributoAuxiliarDTO respuesta = new PddNivelAtributoAuxiliarDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(idProyecEstrategico);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDDMPENTIDADANUALIZAR)
    @Override
    public GenericoDTO registrarPddMpEntidadAnualizar(@RequestBody PddMpEntidadAnualizarDTO peticion) {

        PddMpEntidadAnualizarDTO respuesta = peticion;
        GenericoDTO res = new GenericoDTO();

        try {
            res = ipFormulacionRegistrarService.registrarPddMpEntidadAnualizar(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(res, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return res;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDDNIVELATRIBUTO_NIVEL_UNO_Y_DOS_POR_IDMETARESULTADO)
    @Override
    public PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdMetaResultado(
            @PathVariable("id") Long idMetaResultado) {
        PddNivelAtributoAuxiliarDTO respuesta = new PddNivelAtributoAuxiliarDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarPddNivelAtributoNivelUnoYDosPorIdMetaResultado(idMetaResultado);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;

    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDDMPENTIDADANUALIZAR)
    @Override
    public PddMpEntidadAnualizarDTO modificarPddMpEntidadAnualizar(@RequestBody PddMpEntidadAnualizarDTO peticion) {
        PddMpEntidadAnualizarDTO respuesta = new PddMpEntidadAnualizarDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMpEntidadAnualizar();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpEntidadAnualizar(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddMpEntidadAnualizar(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDPMENTIDADPOT_POR_IDPROYPOT)
    @Override
    public GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(@PathVariable("id") Long idMpEntidad) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPddMpEntidadPotPorIdMpEntidad(idMpEntidad);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_MP_ENTIDAD)
    @Override
    public PddMpEntidadDTO modificarPddMpEntidad(@RequestBody PddMpEntidadDTO peticion) {

        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMpEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpEntidad(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddMpEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMIMINAR_PDD_MP_ENTIDAD)
    @Override
    public PddMpEntidadDTO eliminarPddMpEntidad(@PathVariable("id") Long idPddMpEntidad) {

        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddMpEntidad(idPddMpEntidad);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDDMPENTIDADPOT)
    @Override
    public PddMpEntidadPotDTO registrarPddMpEntidadPot(@RequestBody PddMpEntidadPotDTO peticion) {

        PddMpEntidadPotDTO respuesta = peticion;

        try {
            respuesta = ipFormulacionRegistrarService.registrarPddMpEntidadPot(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_CONSULTAR_PDD_MP_ENTIDAD)
    @Override
    public GenericoDTO consultarPddMpEntidad(@RequestBody PddMpEntidadDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPddMpEntidad(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_CONSULTAR_PDD_TECHO_HACIENDA)
    @Override
    public GenericoDTO consultarTodosPddTechoHaciendaPorIdProyecto(@PathVariable("id") Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarTodosTechoHaciendaPorPD(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_TECHO_HACIENDA)
    @Override
    public PddTechoHaciendaDTO guardarTechoHacienda(@RequestBody PddTechoHaciendaDTO peticion) {

        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddTechoHacienda();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddTechoHacienda(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionRegistrarService.registrarTechoHacienda(peticion);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), null);
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());

        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMIMINAR_PDD_TECHO_HACIENDA)
    @Override
    public PddTechoHaciendaDTO eliminarPddTechoHacienda(@RequestBody PddTechoHaciendaDTO peticion) {

        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddTechoHacienda(peticion);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    // LISTO
    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDDMPENTIDADPOT_POR_IDMPENTPOT)
    @Override
    public PddMpEntidadPotDTO eliminarPddMpEntidadPot(@PathVariable("id") Long idMpEntPot) {
        PddMpEntidadPotDTO respuesta = new PddMpEntidadPotDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddMpEntidadPot(idMpEntPot);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_TECHO_HACIENDA)
    @Override
    public PddTechoHaciendaDTO modificarTechoHacienda(@RequestBody PddTechoHaciendaDTO peticion) {

        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddTechoHacienda();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddTechoHacienda(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddTechoEntidad(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDDMPENTIDADPOT)
    @Override
    public PddMpEntidadPotDTO modificarPddMpEntidadPot(@RequestBody PddMpEntidadPotDTO peticion) {
        PddMpEntidadPotDTO respuesta = new PddMpEntidadPotDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPddMpEntidadPot();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validarPddMpEntidadPot(peticion,
                camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = ipFormulacionModificarService.modificarPddMpEntidadPot(peticion);
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPFormulacionController.class, respuesta.getLenguaje());
            }
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_NIVEL_UNO_PRESUPUESTAL_PPI)
    @Override
    public GenericoDTO consultarTodoNivel1PorIdPdd(@PathVariable("id") Long idPlanDesarrollo) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarTodoNivel1PorIdPdd(idPlanDesarrollo);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    // STAND BY POR TRIGGERS
    @GetMapping("/y/{id}")
    @Override
    public GenericoDTO consultarTodoNivel2PorIdPadre(@PathVariable("id") Long idAtributoPadre) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarTodoNivel2PorIdPadre(idAtributoPadre);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDMPENTIDAD_CON_ESTRUCTURA_PLAN_DE_DESARROLLO_POR_CODIGOENTIDAD)
    @Override
    public GenericoDTO consultarTodosPddMpEntidadConEstructuraPlanDeDesarrolloPorCodigoEntidad(
            @RequestBody PddMpEntidadDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddMpEntidadConEstructuraPlanDeDesarrolloPorCodigoEntidad(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_META_COMPROMISO)
    @Override
    public GenericoDTO consultarTodosPddMetaPorFiltro(@RequestBody PddMetaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPddMetaPorFiltro(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_OBRA_CONCRETA)
    @Override
    public GenericoDTO consultarTodosPddObraConcretaPorFiltro(@RequestBody PddObraConcretaDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPddObraConcretaPorFiltro(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO_FILTRADO)
    @Override
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(
            @RequestBody PddMpAnualizarDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO)
    @Override
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProducto(@PathVariable("id") Long idMetaProducto) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddMpAnualizarAsociadosAMetaProducto(idMetaProducto);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_R_FILTRADO)
    @Override
    public GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(
            @RequestBody PddMetaProductoDTO pddMetaProductoDTO) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosMetaProductosAsociadosAMetaRFiltrado(pddMetaProductoDTO);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_MP_INDICADOR_ASOCIADOS_A_META_PRODUCTO_FILTRADO)
    @Override
    public GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(
            @RequestBody PddMpIndicadorDTO pddMpIndicadorDTO) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTO);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_VALIDACION_DE_COMO_VAMOS_A_SOLUCIONAR)
    @Override
    public GenericoDTO validacionDeComoVamosASolucionar(@PathVariable("id") Long idProblematicaIndicador) {
        GenericoDTO respuesta = new GenericoDTO();

        try {

            respuesta = ipFormulacionConsultarService.validacionDeComoVamosASolucionar(idProblematicaIndicador);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_MP_CONANUALIZAR_Y_TOTAL)
    @Override
    public PddMetaProductoDTO consultarMPconAnualizarYTotal(@PathVariable("id") Long idMetaProducto) {

        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarMPconAnualizarYTotal(idMetaProducto);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_SERVICIO_INTERNO, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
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

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_POTOBRA)
    @Override
    public GenericoDTO consultarTodosPotObra() {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarTodosPotObra();
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_META_RESULTADO_POR_ID)
    @Override
    public PddMetaResultadoDTO consultarMetaResultadoPorId(@PathVariable("id") Long idMetaResultado) {

        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarMetaResultadoPorId(idMetaResultado);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_PDD_MP_ENTIDAD_POT_POR_ID)
    @Override
    public PddMpEntidadPotDTO consultarPddMpEntidadPotPorIdMpEntPot(@PathVariable("id") Long idMpEntPot) {
        PddMpEntidadPotDTO respuesta = new PddMpEntidadPotDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPddMpEntidadPotPorIdMpEntPot(idMpEntPot);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDD_MP_ENTIDAD_ANUALIZAR)
    @Override
    public PddMpEntidadAnualizarDTO eliminarPddMpEntidadAnualizar(@PathVariable("id") Long idPddMpEntidadAnualizar) {

        PddMpEntidadAnualizarDTO respuesta = new PddMpEntidadAnualizarDTO();
        try {
            respuesta = ipFormulacionEliminarService.eliminarPddMpEntidadAnualizar(idPddMpEntidadAnualizar);
        } catch (JsonProcessingException e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_PDD_MP_ENTIDAD_ANUALIZAR_POR_ID)
    @Override
    public PddMpEntidadAnualizarDTO consultarPddMpEntidadAnualizarPorId(@PathVariable("id") Long idMpEntAnualiza) {
        PddMpEntidadAnualizarDTO respuesta = new PddMpEntidadAnualizarDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPddMpEntidadAnualizarPorId(idMpEntAnualiza);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PRESUPUESTO_DE_NIVELATRIBUTO_DE_2_A_N)
    @Override
    public GenericoDTO consultarPresupuestoDeNivelAtrib2aN(@RequestBody PddNivelAtribEntPpiDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarPresupuestoDeNivelAtrib2aN(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_VALIDAR_PDDNIVELATRIBUTO_SIN_PRESUPUESTO)
    @Override
    public RespuestaDTO validarPddNivelesAtributosSinPresupuesto(@RequestBody PddNivelAtribEntPpiDTO peticion)
            throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();

        try {
            respuesta = ipFormulacionConsultarService.validarPddNivelesAtributosSinPresupuesto(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PRESUPUESTO_DE_PDDMETAPRODUCTO)
    @Override
    public GenericoDTO consultarPresupuestoDePddMetaProducto(@RequestBody PddMpEntidadDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService.consultarPresupuestoDePddMetaProducto(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDNIVELATRIBUTO_DE_2_A_N_POR_IDPDDNIVEL_O_CODIGOENTIDAD)
    @Override
    public GenericoDTO consultarTodosPddNivelAtributoDe2ANPorIdPddNivelOCodigoEntidad(
            @RequestBody PddNivelAtribEntPpiDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddNivelAtributoDe2ANPorIdPddNivelOCodigoEntidad(peticion);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENER_TODOS_MP_ENTIDAD_POR_ID_PLAN_DESARROLLO)
    @Override
    public GenericoDTO obtenerTodosMpEntidadPorIdPdd(@PathVariable("id") Long idPlanDesarollo) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.obtenerTodosMpEntidadPorIdPdd(idPlanDesarollo);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA)
    public GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(@RequestBody PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = ipFormulacionConsultarService.consultarTodosCompentenciaAsociadaFiltrado(peticion);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_RESULTADO)
    @Override
    public GenericoDTO consultarTodosPddMetaProductoPorIdMetaResultado(@PathVariable("id") Long idMetaResultado) {
        GenericoDTO respuesta = new GenericoDTO();

        try {

            respuesta = ipFormulacionConsultarService.consultarTodosPddMetaProductoPorIdMetaResultado(idMetaResultado);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_VALIDACION_TAB_2_CAP_8)
    public RespuestaDTO realizarValidacionMetaResultadoAsociadoAMpEntidad(@PathVariable("id") Long idProblematica)
            throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();

        try {

            respuesta = ipFormulacionConsultarService.realizarValidacionMetaResultadoAsociadoAMpEntidad(idProblematica);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_VALIDACION_TAB_3_CAP_8)
    public RespuestaDTO realizarValidacionPddMpEntidadAsociadoPot(@PathVariable("id") Long idProblematica)
            throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();

        try {

            respuesta = ipFormulacionConsultarService.realizarValidacionPddMpEntidadAsociadoPot(idProblematica);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_VALIDACION_TAB_1_CAP_8)
    public RespuestaDTO realizarValidacionPddMetaResultadoPddNivel(@PathVariable("id") Long idProblematica)
            throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();

        try {

            respuesta = ipFormulacionConsultarService.realizarValidacionPddMetaResultadoPddNivel(idProblematica);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @GetMapping(NHSPDDConstantes.CORE_IP_FORMULACION_CONTROLLER_GET_TODAS_VERSIONES_HIS_PDD_POR_ID_PDD)
    public GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(@PathVariable("id") Long idPdd) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        try {

            respuesta = ipFormulacionConsultarService.obtenerVersionesAsociadasAPDDPorIdPDD(idPdd);

        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;

    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_NIVELES_ATRIBUTO_ANCESTROS_POR_ID_PROYECTO_ESTRATEGICO)
    @Override
    public GenericoDTO obtenerTodosNivelesAtributoAncestrosPorProyectoEstrategico(
            @PathVariable("id") Long idProyEstrategico) {

        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .obtenerTodosNivelesAtributoAncestrosPorProyectoEstrategico(idProyEstrategico);
        } catch (Exception e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDDPROBLEMATICASUBLOCAL_POR_IDPROBLEMATICA)
    @Override
    public GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(@PathVariable("id") Long idProblematica) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddProblematicaSubLocalPorIdProblematica(idProblematica);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_PDDPROBLEMATILZUPZUPR_POR_IDPROBLEMATICA)
    @Override
    public GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(@PathVariable("id") Long idProblematica) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosPddProblematiLzUpzUprPorIdProblematica(idProblematica);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_OBTENENER_TODOS_OPCIONES_PDDPROBLEMATILZUPZUPR_POR_SUBLOCALIZACIONES_CONCATENADAS)
    @Override
    public GenericoDTO consultarTodosOpcionesPddProblematicaLzUpzUprPorSublocalizacion(@PathVariable("ids") String sublocalizacionConcatenadas) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = ipFormulacionConsultarService
                    .consultarTodosOpcionesPddProblematicaLzUpzUprPorSublocalizacion(sublocalizacionConcatenadas);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    IPFormulacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }


}
