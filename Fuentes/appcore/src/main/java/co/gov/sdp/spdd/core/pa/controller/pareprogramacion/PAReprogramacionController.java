package co.gov.sdp.spdd.core.pa.controller.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.ip.controller.ipplandistrital.IPPlanDistritalController;
import co.gov.sdp.spdd.core.pa.controller.paprogramacion.PAProgramacionController;
import co.gov.sdp.spdd.core.pa.icontroller.pareprogramacion.IPAReprogramacionController;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionModificarService;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionRegistrarService;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Implementacion del controlador de Reprogramacion de PA
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */
@RestController
public class PAReprogramacionController implements IPAReprogramacionController {

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IPAReprogramacionConsultarService paReprogramacionConsultarService;

    /**
     * Inyección del service de eliminación
     */
    @Autowired
    IPAReprogramacionEliminarService paReprogramacionEliminarService;

    /**
     * Inyección del service de registro
     */
    @Autowired
    IPAReprogramacionRegistrarService paReprogramacionRegistrarService;

    /**
     * Inyección del service de modificación
     */
    @Autowired
    IPAReprogramacionModificarService paReprogramacionModificarService;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO_POR_ID)
    @Override
    public PaActUbiEtarioDTO eliminarPaActUbiEtarioReprogramacion(@PathVariable("id") Long idUbiEtario, @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion) {
        PaActUbiEtarioDTO respuesta = new PaActUbiEtarioDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiEtarioReprogramacion(idUbiEtario, idProyInv, tipoPlanAccion);
        } catch (JsonProcessingException | SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);

            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_PA_ACT_UBI_DESAGREGACION_POR_SU_ID_Y_VIGENCIA)
    @Override
    public GenericoDTO obtenerPaActUbiDesagregacionPorId(@PathVariable("id") Long idDesagrega,
                                                         @PathVariable("vigencia") Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionConsultarService.obtenerPaActUbiDesagregacionPorId(idDesagrega, vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_PA_INDICADOR_ANUALIZAR)
    @Override
    public GenericoDTO guardarPaIndicadorAnualizaReprogramacion(@RequestBody PaIndicadorAnualizaDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paReprogramacionRegistrarService.guardarPaIndicadorAnualiza(peticion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR_REPROGRAMACION)
    public GenericoDTO obtenerIndicadorPDDReprogramacion(@RequestBody PaIndicadorDTO peticion) {

        GenericoDTO respuesta = new GenericoDTO();

        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarObtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(peticion, camposAValidar);

        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paReprogramacionConsultarService.consultarIndicadorPDDReprogramacion(peticion);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES,
                        peticion.getLenguaje(), resultadoValidacion.getMsgCampoValidacion());
                appCoreUtil.mensajeLogger(respuesta.getMsgRespuesta(), NHSPDDConstantes.SEVERIDAD_ERROR,
                        IPPlanDistritalController.class, respuesta.getLenguaje());
            }

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_PA_INDICADOR_ANUALIZAR)
    @Override
    public RespuestaDTO eliminarPAIndicadorAnualizaReprogramacion(@PathVariable("idPaIndicador") Long idPaIndicador, @PathVariable("idPDD") Long idPlanDesarrollo,
                                                                  @PathVariable("codEntidad") String codEntidad, @PathVariable("tipoPlanAccion") String tipoPlanAccion) {
        RespuestaDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaIndicadorAnualizarReprogramacion(idPaIndicador, idPlanDesarrollo, codEntidad, tipoPlanAccion);
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);

            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (SpddExceptions e) {

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_ACT_ASOCIADAS_POR_PI)
    @Override
    public GenericoDTO consultarActividadesAsociadasPorProyInversionSeguimiento(
            @PathVariable("id") Long idProyInv, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionConsultarService.consultarActividadesAsociadasSeguimientoPorProyecto(idProyInv, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_MODIFICAR_PA_INDICADOR)
    @Override
    public PaIndicadorDTO modificarPaIndicadorReprogramacion(@RequestBody PaIndicadorDTO peticion)
            throws JsonProcessingException {
        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        try {
            respuesta = paReprogramacionModificarService.modificarPaIndicadorReprogramacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_PA_DESAGREGACION)
    @Override
    public PaActUbiDesagregacionDTO eliminarPaActUbiDesagregacionReprogramacion(
            @PathVariable("idDesagrega") Long idDesagrega, @PathVariable("idUbicacion") Long idPaUbicacion)
            throws SpddExceptions {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiDesagregacionReprogramacion(idDesagrega,
                    idPaUbicacion);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_COPIAR_PDD_INDICADOR_A_PAINDICADOR)
    @Override
    public GenericoDTO copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paReprogramacionRegistrarService
                    .copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(peticion);
        } catch (SpddExceptions e) {
            e.printStackTrace();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_PA_INDICADOR_FILTRADO)
    @Override
    public GenericoDTO consultarPaIndicadorfiltradoPorCampoReprogramacion(@RequestBody PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionConsultarService.consultarPaIndicadorFiltradoPorCampoReprogramacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_MAGNITUDES_INDICADORES_AL)
    @Override
    public GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(
            PaIndicadorDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionConsultarService
                    .consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_ANUA_GRUPO_ETARIO)
    @Override
    public PaActUbiEtarioAnualDTO eliminarAnualizacionGrupoEtarioReprogramacion(
            @RequestBody PaActUbiEtarioAnualDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioAnualDTO respuesta = new PaActUbiEtarioAnualDTO();

        try {
            respuesta = paReprogramacionEliminarService.eliminarAnualizacionGrupoEtarioReprogramacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_CGS_POBLACION_REPROGRAMACION)
    @Override
    public PaActUbiEtarioGrupoDTO eliminarGSCSPoblacionReprogramacion(@RequestBody PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaActUbiEtarioGrupoDTO respuesta = new PaActUbiEtarioGrupoDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarGSCSPoblacionReprogramacion(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_TEMA_TRANSVERSAL)
    @Override
    public PaActUbiTransvDTO eliminarPaActUbiTransv(
            @PathVariable("idTema") Long idUbiTransv, @PathVariable("idUbicacion") Long idPaUbicacion, @PathVariable("idProyInv") Long idProyInv,
            @PathVariable("idPlanAccion") String idPlanAccion, @PathVariable("planificacionActual") Long planificacionActual) throws SpddExceptions, JsonProcessingException {
        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiTransv(idUbiTransv, idPaUbicacion, idProyInv, idPlanAccion, planificacionActual);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_OBRA_POT_UBICACION)
    @Override
    public PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(
            @PathVariable("idUbiObra") Long idUbiObra, @PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("idProyInv") Long idProyInv,
            @PathVariable("idPlanAccion") String idPlanAccion, @PathVariable("planificacionActual") Long planificacionActual) throws SpddExceptions, JsonProcessingException {
        PaActUbiPotObraDTO respuesta = new PaActUbiPotObraDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiPotObraRepo(idUbiObra, idPaUbicacion, idProyInv, idPlanAccion, planificacionActual);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_INSTR_POT_UBI)
    @Override
    public PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(
            @PathVariable("idPotInstr") Long idPotInstr, @PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("idProyInv") Long idProyInv,
            @PathVariable("idPlanAccion") String idPlanAccion, @PathVariable("planificacionActual") Long planificacionActual) throws SpddExceptions, JsonProcessingException {
        PaActUbiPotObraInstrDTO respuesta = new PaActUbiPotObraInstrDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiPotObraInstr(idPotInstr, idPaUbicacion, idProyInv, idPlanAccion, planificacionActual);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_POLITICA_PUBLICA)
    @Override
    public PaActUbiPoliticaDTO eliminarPaActUbiPolitica(
            @PathVariable("idPaActUbiPolitica") Long idPaActUbiPolitica, @PathVariable("idPaUbicacion") Long idPaUbicacion,
            @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
            @PathVariable("planificacionActual") Long planificacionActual) throws SpddExceptions, JsonProcessingException {
        PaActUbiPoliticaDTO respuesta = new PaActUbiPoliticaDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiPolitica(idPaActUbiPolitica, idPaUbicacion, idProyInv, tipoPlanAccion, planificacionActual);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PA_REPROGRAMACION_ELIMINAR_EQUIPAMENTO_UBI)
    @Override
    public PaActUbiEquipamentoDTO eliminarPaActUbiEquipamento(
            @PathVariable("idUbiEquip") Long idUbiEquip, @PathVariable("idPaUbicacion") Long idPaUbicacion, @PathVariable("idProyInv") Long idProyInv,
            @PathVariable("idPlanAccion") String idPlanAccion, @PathVariable("planificacionActual") Long planificacionActual) throws SpddExceptions, JsonProcessingException {
        PaActUbiEquipamentoDTO respuesta = new PaActUbiEquipamentoDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarPaActUbiEquipamento(idUbiEquip, idPaUbicacion, idProyInv, idPlanAccion, planificacionActual);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,

                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_PA_INDICADOR_POR_SU_ID)
    @Override
    public PaIndicadorDTO obtenerPaIndicadorPorIdReprogramacion(@PathVariable("idPaIndicador") Long idPaIndicador)
            throws SpddExceptions {

        PaIndicadorDTO respuesta = new PaIndicadorDTO();

        try {
            respuesta = paReprogramacionConsultarService.obtenerPaIndicadorPorId(idPaIndicador);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_TAREA_CRONOGRAMA)
    @Override
    public PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion) {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        try {
            respuesta = paReprogramacionRegistrarService.registrarCronogramaTarea(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_TAREA_CRONOGRAMA)
    @Override
    public PaCronogramaTareaDTO eliminarCronogramaTarea(@PathVariable("id") Long id, @PathVariable("idProyInv") Long idProyInv, @PathVariable("idPlanAccion") String idPlanAcccion) {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarCronogramaTarea(id, idProyInv, idPlanAcccion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_CRONOGRAMA_PROGRAMA)
    @Override
    public PaCronogramaProgramaDTO registrarPaCronogramaPrograma(@RequestBody PaCronogramaProgramaDTO peticion) {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.registrarPACronogramaPrograma();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion.validadPaCronogramaPrograma(peticion,
                camposAValidar);
        try {
            if (resultadoValidacion.esValido()) {
                respuesta = paReprogramacionRegistrarService.registrarPaCronogramaPrograma(peticion);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, null, null);
                appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_ERROR,
                        PAReprogramacionController.class, respuesta.getLenguaje());
            }
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA)
    @Override
    public PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(
            @PathVariable("id") Long idTarea, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        PaCronogramaProgramaDTO respuesta = new PaCronogramaProgramaDTO();
        try {
            respuesta = paReprogramacionConsultarService.consultarTodosPaCronogramaProgramaPorIdTarea(idTarea, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @DeleteMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_TODOS_TEMAS_TRANSVERSALES)
    @Override
    public PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(@PathVariable("id") Long idUbicacion, @PathVariable("idProyInv") Long idProyInv, @PathVariable("idPlanAccion") String idPlanAccion) {
        PaActUbiTransvDTO respuesta = new PaActUbiTransvDTO();
        try {
            respuesta = paReprogramacionEliminarService.eliminarTodosTemasTransversalesPorUbicacion(idUbicacion, idProyInv, idPlanAccion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_PONDERACION_TAREAS_POR_PROYECTO_INVERSION)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(
            @PathVariable("idProyInversion") Long idProyInversion, @PathVariable("vigencia") Long vigencia,
            @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        GenericoDTO respuesta = new GenericoDTO();

        try {
            respuesta = paReprogramacionConsultarService
                    .obtenerPonderacionDeTareasPorProyectoInversionVigencia(idProyInversion, vigencia, idPlanAperturaAnterior);

        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_TAREAS_DESAGREGAR)
    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(@PathVariable("idProyInversion") Long idProyInversion,
                                                            @PathVariable("vigencia") Long vigencia, @PathVariable("idTipoTarea") Long idTipoTarea,
                                                            @PathVariable("idLsEstadoTarea") Long idLsEstadoTarea) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionConsultarService.obtenerPonderacionDeTareasDesagregar(idProyInversion, vigencia,
                    idTipoTarea, idLsEstadoTarea);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_TAREA_POR_TAREA_PADRE)
    @Override
    public GenericoDTO consultarTareaPorTareaPadre(
            @PathVariable("idTareaPadre") Long idTareaPadre, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = paReprogramacionConsultarService.consultarTareaPorTareaPadre(idTareaPadre, idPlanAperturaAnterior);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

    @PutMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_MODIFICAR_TAREA_CRONOGRAMA)
    @Override
    public PaCronogramaTareaDTO modificarCronogramaTarea(@RequestBody PaCronogramaTareaDTO peticion) {
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        try {
            respuesta = paReprogramacionModificarService.modificarCronogramaTarea(peticion);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        } catch (JsonProcessingException e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_FATAL_JSON, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAReprogramacionController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_TOTAL_RECURSOS_DISTRIBUIDOS_RESERVAS)
    @Override
    public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoReservas(
            @PathVariable("id") Long idProyInversion, @PathVariable("vigencia") Long vigencia) {
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        try {
            respuesta = paReprogramacionConsultarService.obtenerTotalRecursosDistribuidoReservas(idProyInversion, vigencia);
        } catch (SpddExceptions e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            appCoreUtil.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    PAProgramacionController.class, respuesta.getLenguaje());
        }

        return respuesta;
    }

}
