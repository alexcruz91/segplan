package co.gov.sdp.spdd.web.bp.controller.reportes;


import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpConsolidadoFichaEBIDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileFormulaDTO;
import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.usuario.AdministracionUsuariosController;
import co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd.ConsultarProgramaMpController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.util.encoders.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.io.File;
import java.io.IOException;
import java.util.Map;

/**
 * Clase que permite controlar las peticiones que se necesiten para el Reporte Especifico
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReporteEspecificoController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ComponentGeneratePDF componentGeneratePDF;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    MetodosRest<RespuestaDTO> respuestaDtoRest;

    @Autowired
    MetodosRest<GestionArchivoUcmDTO> respuestaResporteUcmRest;
    @Autowired
    private MetodosRest<BpProyInvFileFormulaDTO> bpProyInvFileFormula;

    @Value("${RUTA_HV_INDICADOR}")
    private String rutaHvIndicador;


    @Value("${pdf.combine.folder}")
    private String rutaPdf;

    private static final String CONST_UNIDOS = "Unidos";

    /**
     * Implementación del metodo para consultar entidades por usuario
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/reporte-especifico-entidades")
    @ResponseBody
    public GenericoDTO consultarEntidadesPorUsuario(Model model,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();

        usuario.setNombreUsuario(usuarioSesion);
        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, usuario.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar proyecto de inversion por codigo de entidad y codigo de usuario
     * @param codigoEntidad     String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/reporte-especifico-proyecto-inversion/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO consultarProyectoInversionPorCodigoEntidadYCodigoUsuario(
            @PathVariable("codigoEntidad") String codigoEntidad, Model model,
            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        UsuarioEntidadDTO respuesta = new UsuarioEntidadDTO();
        respuesta.setCodigoEntidad(codigoEntidad);
        respuesta.setCodigoUsuario(usuarioSesion);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(respuesta);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener entidades por identificador
     * @param codigoEntidad     String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @return objeto listaEntidad con la información correspondiente
     */
    @GetMapping("/reporte-especifico-clasificacion-entidad/{codigoEntidad}")
    @ResponseBody
    public EntidadDTO obtenerEntidadesPorIdentificador(@PathVariable("codigoEntidad") String codigoEntidad) {

        return listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codigoEntidad,
                new ParameterizedTypeReference<EntidadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de participacion ciudadana
     * @param idproyInv     Long que contiene el identificador del proyecto de inversión
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-especifico-participacion-ciudadana/{idproyInv}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteparticipacionCiudadana(@PathVariable("idproyInv") Long idproyInv) {

        return respuestaResporteRest.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_REPORTE_PARTICIPACION_CIUDADANA + idproyInv,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consulta documento ucm
     * @param peticion      objeto GestionArchivoUcmDTO
     * @return objeto respuestaResporteUcmRest con la información correspondiente
     */
    @PostMapping("/consulta-documento-ucm")
    @ResponseBody
    public GestionArchivoUcmDTO consultarDocumentoUCM(GestionArchivoUcmDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ConsultarProgramaMpController.class);
        }
        return respuestaResporteUcmRest.post(parametro, new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar el reporte de control de cambio
     * @param idproyInv         Long que contiene el identificador del proyecto de inversión
     * @param codigo            Long que contiene el código correspondiente
     * @param codigoEntidad     String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param version           Integer que contiene la versión
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-control-cambio/{idproyInv}/{codigo}/{codigoEntidad}/{version}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteControlCambioPdf(@PathVariable("idproyInv") Long idproyInv, @PathVariable("codigo") Long codigo, @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("version") Integer version) {
        int iniVersion = 1;
        if (version > 1) {
            iniVersion = version - 1;
        }
        respuestaResporteRest.get("/bpproyinv/core_controller_bpproyinv_reporte_diferencia_ficha_ebi/?codigo=" + codigo + "&codigoEntidad=" + codigoEntidad + "&versionInicial=" + iniVersion + "&versionFinal=" + version,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        return respuestaResporteRest.get("/bpreporte/obtener_reporte_control_cambio/" + idproyInv,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para generar el reporte de control de cambio historico en pdf
     * @param idproyInv             Long que contiene el identificador del proyecto de inversión
     * @param codigo                Long que contiene el código correspondiente
     * @param codigoEntidad         String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param version               Integer que contiene la versión
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/reporte-control-cambio-historico/{idproyInv}/{codigo}/{codigoEntidad}/{version}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteControlCambioHistoricoPdf(@PathVariable("idproyInv") Long idproyInv, @PathVariable("codigo") Long codigo, @PathVariable("codigoEntidad") String codigoEntidad, @PathVariable("version") Integer version) {
        if (version > 1) {
            for (int i = 1; i <= version; i = i + 1) {
                respuestaResporteRest.get("/bpproyinv/core_controller_bpproyinv_reporte_diferencia_ficha_ebi/?codigo=" + codigo + "&codigoEntidad=" + codigoEntidad + "&versionInicial=" + i + "&versionFinal=" + (i + 1),
                        new ParameterizedTypeReference<RespuestaReporteDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);
                if (i + 1 == version) {
                    break;
                }
            }
        }

        return respuestaResporteRest.get("/bpreporte/obtener_reporte_control_cambio_historico/" + idproyInv,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener todas las versiones de PI por identificador del proyecto de inversión
     * @param idproyInv     Long que contiene el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/bpproyinv_consultar_all_versiones_pi_por_id/{idproyInv}")
    @ResponseBody
    public GenericoDTO obtenerAllVersionesDePIPorIdProyInv(@PathVariable("idproyInv") Long idproyInv) {
        return listaGenerico.get("/bpproyinv_consultar_all_versiones_pi_por_id/" + idproyInv,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar archivo temporal SP
     * @param idTipo                Integer que contiene el identificador del tipo
     * @param idProyInversion       Integer que contiene el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/core_controller_consulta_archivo_temporal/{idTipo}/{idProyInversion}")
    @ResponseBody
    public GenericoDTO consultarArchivoTemporalSP(@PathVariable("idTipo") Integer idTipo,
                                                  @PathVariable("idProyInversion") Integer idProyInversion) {
        return listaGenerico.get("/paseguimiento/core_controller_consulta_archivo_temporal/" + idTipo + "/" + idProyInversion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte fichaEbi
     * @param idproyInv         Long que contiene el identificador del proyecto de inversión
     * @param version           String que contiene la versión
     * @param aplicaMeta        Integer que contiene aplicaMeta
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/obtener_reporte_ficha_ebi_sin_adjuntos/{idproyInv}/{version}/{aplicaMeta}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteFichaEBI(@PathVariable("idproyInv") Long idproyInv, @PathVariable("version") String version, @PathVariable("aplicaMeta") Integer aplicaMeta) {
        return respuestaResporteRest.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_REPORTE_FICHA_EBI_ESPECIFICO + idproyInv + "/" + version  + "/" + aplicaMeta,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte consolidado
     * @param job                           objeto JobFichaEbi
     * @return objeto respuestaResporteRest con la información correspondiente
     * @throws JsonProcessingException      excepción al momento de que se invalide el JSON enviado
     */
    @PostMapping("/obtener_reporte_consolidado")
    @ResponseBody
    public RespuestaReporteDTO generarReporteConsolidado(@RequestBody JobFichaEbi job) throws JsonProcessingException {
        String parametroFormulacion = mapper.writeValueAsString(job);
        return respuestaResporteRest.post(parametroFormulacion, new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, "/paprogramacion/obtener_reporte_consolidado",
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consulta la con fichaEbi
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuestaDtoRest con la información correspondiente
     */
    @GetMapping("/core_controller_sp_consulta_con_maestro")
    @ResponseBody
    public RespuestaDTO consultaCONFichaEbi(@ModelAttribute("usuarioSesion") String usuarioSesion) {

        return respuestaDtoRest.get("/paprogramacion/core_controller_sp_consulta_con_maestro/" + usuarioSesion,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de fichaEBI2
     * @param idproyInv                 Long que contiene el identificador del proyecto de inversión
     * @param version                   String que contiene la versión
     * @param nombreEntidad             String que contiene el nombre de la entidad
     * @param aplicaMeta                Integer que contiene aplicaMeta
     * @param idUcmArbolProblemas       Long que contiene el identificador de UcmArbolProblemas
     * @param idUcmFormulacion          Long que contiene el identificador de UcmFormulacion
     * @return objeto respuesta con la información correspondiente
     * @throws IOException              excepcion lectura o escritura archivo
     */
    @GetMapping("/generar_reporte_unidos/{idproyInv}/{version}/{nombreEntidad}/{aplicaMeta}/{idUcmArbolProblemas}/{idUcmFormulacion}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteFichaEBI2(@PathVariable("idproyInv") Long idproyInv, @PathVariable("version") String version, @PathVariable("nombreEntidad") String nombreEntidad, @PathVariable("aplicaMeta") Integer aplicaMeta, @PathVariable("idUcmArbolProblemas") Long idUcmArbolProblemas, @PathVariable("idUcmFormulacion") Long idUcmFormulacion) throws IOException {
        String rutaFolder = rutaPdf + System.currentTimeMillis();
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String parametroArbolProblemas = "";
        String parametroFormulacion = "";
        try {
            GestionArchivoUcmDTO dtoArbolProblemas = new GestionArchivoUcmDTO();
            dtoArbolProblemas.setIdUcm(idUcmArbolProblemas);
            GestionArchivoUcmDTO dtoFormulacion = new GestionArchivoUcmDTO();
            dtoFormulacion.setIdUcm(idUcmFormulacion);
            parametroArbolProblemas = mapper.writeValueAsString(dtoArbolProblemas);
            parametroFormulacion = mapper.writeValueAsString(dtoFormulacion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, (new GestionArchivoUcmDTO()).getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ConsultarProgramaMpController.class);
        }
        RespuestaReporteDTO fichaEbi = respuestaResporteRest.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_REPORTE_FICHA_EBI_ESPECIFICO + idproyInv + "/" + version + "/" + aplicaMeta,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        RespuestaReporteDTO participacionCiudadana = respuestaResporteRest.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_REPORTE_PARTICIPACION_CIUDADANA + idproyInv,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO arbolRespuesta = listaGenerico.get("/bpproyinv/obtener_todos_archivo_arbol_por_proyecto/".concat(String.valueOf(idproyInv)), new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

        bpProyInvFileFormula.get("/bpproyinv/consultar_bpproyinvfileformula_asociado_proyinv/" + idproyInv,
                new ParameterizedTypeReference<BpProyInvFileFormulaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (arbolRespuesta != null && arbolRespuesta.getLstObjectsDTO() != null && !arbolRespuesta.getLstObjectsDTO().isEmpty()) {
            Map<String, Object> arbol = (Map<String, Object>) arbolRespuesta.getLstObjectsDTO().get(0);
            arbol.get("rutaTemporal");
            arbol.get("nombre");
        }
        componentGeneratePDF.makeTemporalFolder(rutaFolder);
        componentGeneratePDF.makeTemporalFile(rutaFolder + "/1.pdf", fichaEbi.getReporteEnBytes());
        if (idUcmArbolProblemas != 0) {
            GestionArchivoUcmDTO respuestaArbolProblemas = respuestaResporteUcmRest.post(parametroArbolProblemas, new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);
            componentGeneratePDF.makeTemporalFile(rutaFolder + "/2.pdf", Base64.toBase64String(respuestaArbolProblemas.getContenFile()));
        }
        if (idUcmFormulacion != 0) {
            GestionArchivoUcmDTO respuestaFormulacion = respuestaResporteUcmRest.post(parametroFormulacion, new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);
            componentGeneratePDF.makeTemporalFile(rutaFolder + "/3.pdf", Base64.toBase64String(respuestaFormulacion.getContenFile()));
        }
        componentGeneratePDF.makeTemporalFile(rutaFolder + "/4.pdf", participacionCiudadana.getReporteEnBytes());

        componentGeneratePDF.unirPdf(rutaFolder);
        byte[] bytes = null;
        try{
            bytes = FileUtils.readFileToByteArray(new File(rutaFolder + "/Unidos.pdf"));
        }catch(Exception e){
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            componentGeneratePDF.deleteTemporalFolder(rutaFolder);
            return respuesta;
        }
        byte[] encoded = Base64.encode(bytes);
        String encodedString = new String(encoded);
        respuesta.setNombrePlantilla(CONST_UNIDOS);
        respuesta.setReporteEnBytes(encodedString);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMensajeRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

        componentGeneratePDF.deleteTemporalFolder(rutaFolder);
        return respuesta;
    }
    /**
     * Implementación del metodo para generar reporte de ficha_EBI consolidado
     * @param peticion             Long que contiene el identificador del proyecto de inversión
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto respuesta con la información correspondiente
     * @throws IOException          excepcion lectura o escritura archivo
     */
    @PostMapping("/obtener_reporte_unidos_lista")
    @ResponseBody
    public RespuestaReporteDTO generarReporteFichaEBI2FinalUnido(BpConsolidadoFichaEBIDTO peticion,
                                                                       @ModelAttribute("usuarioSesion") String usuarioSesion

    ) throws IOException {
        String[] numberId = peticion.getIdProyInv().replace("[", "").replace("]", "").split(",");
        //String[] nombreEntidad = peticion.getNombreEntidad().replace("[", "").replace("]", "").split(",");
        String[] idUcmArbolProblemas = peticion.getArbolProblemas().replace("[", "").replace("]", "").split(",");
        String[] idUcmFormulacion = peticion.getFormulacion().replace("[", "").replace("]", "").split(",");
        String[] adjuntosFicha = peticion.getAdjuntos().replace("[", "").replace("]", "").split(",");
        String rutaFolder = rutaPdf + "/" + System.currentTimeMillis();
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        componentGeneratePDF.makeTemporalFolder(rutaFolder);
        String parametroJob = "";

        RespuestaDTO respuestaPeso = respuestaDtoRest.get("/paprogramacion/core_controller_sp_consulta_peso",
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (peticion.getPeso() > Integer.parseInt(respuestaPeso.getMsgRespuesta())) {
            if (peticion.getPeso()  > Integer.parseInt(respuestaPeso.getToken())) {
                respuesta.setCodigoRespuesta(205);
                respuesta.setMensajeRespuesta(respuestaPeso.getTipoOrden());
                return respuesta;
            }
            JobFichaEbi jobFichaEbi = new JobFichaEbi();
            jobFichaEbi.setVersion(peticion.getVersion());
            jobFichaEbi.setAdjunto(peticion.getAdjuntos());
            jobFichaEbi.setAplicaMeta(peticion.getAplicaMeta().toString());
            jobFichaEbi.setNombreEntidad(peticion.getNombreEntidad());
            jobFichaEbi.setIdProyInversion(peticion.getIdProyInv());
            jobFichaEbi.setIdArchivoUCMArbol(peticion.getArbolProblemas());
            jobFichaEbi.setIdArchivoUCMFormulacion(peticion.getFormulacion());
            jobFichaEbi.setUsuario(usuarioSesion);

            try {
                parametroJob = mapper.writeValueAsString(jobFichaEbi);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            RespuestaDTO respuestaInsertaCon = respuestaDtoRest.post(parametroJob, new ParameterizedTypeReference<RespuestaDTO>() {
            }, "/paprogramacion/core_controller_paprogramacion_inserta_con_maestro", NHSPDDConstantes.TIPO_CORE);
            respuesta.setNombrePlantilla(CONST_UNIDOS);
            respuesta.setReporteEnBytes("");
            respuesta.setCodigoRespuesta(respuestaInsertaCon.getCodigoRespuesta());
            respuesta.setMensajeRespuesta(respuestaInsertaCon.getMsgRespuesta());
            return respuesta;
        } else {
            for (int i = 0; i < numberId.length; ++i) {
                String parametroArbolProblemas = "";
                String parametroFormulacion = "";
                GestionArchivoUcmDTO dtoArbolProblemas = new GestionArchivoUcmDTO();
                dtoArbolProblemas.setIdUcm(Long.parseLong(idUcmArbolProblemas[i]));
                GestionArchivoUcmDTO dtoFormulacion = new GestionArchivoUcmDTO();
                dtoFormulacion.setIdUcm(Long.parseLong(idUcmFormulacion[i]));
                parametroArbolProblemas = mapper.writeValueAsString(dtoArbolProblemas);
                parametroFormulacion = mapper.writeValueAsString(dtoFormulacion);


                RespuestaReporteDTO fichaEbi = respuestaResporteRest.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_REPORTE_FICHA_EBI_ESPECIFICO + numberId[i] + "/" + peticion.getVersion() + "/" + peticion.getAplicaMeta(),
                        new ParameterizedTypeReference<RespuestaReporteDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                componentGeneratePDF.makeTemporalFile(rutaFolder + "/1.pdf", fichaEbi.getReporteEnBytes());
                if (adjuntosFicha[i].equals("1")) {
                    RespuestaReporteDTO participacionCiudadana = respuestaResporteRest.get(NHSPDDConstantes.CORE_CONTROLER_PETICION_OBTENER_REPORTE_PARTICIPACION_CIUDADANA + numberId[i],
                            new ParameterizedTypeReference<RespuestaReporteDTO>() {
                            }, NHSPDDConstantes.TIPO_CORE);

                    if (Integer.parseInt(idUcmFormulacion[i]) >= 1) {
                        GestionArchivoUcmDTO respuestaFormulacion = respuestaResporteUcmRest.post(parametroFormulacion, new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);
                        componentGeneratePDF.makeTemporalFile(rutaFolder + "/2.pdf", Base64.toBase64String(respuestaFormulacion.getContenFile()));
                    }

                    if (Integer.parseInt(idUcmArbolProblemas[i]) >= 1) {
                        GestionArchivoUcmDTO respuestaArbolProblemas = respuestaResporteUcmRest.post(parametroArbolProblemas, new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
                        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);
                        componentGeneratePDF.makeTemporalFile(rutaFolder + "/3.pdf", Base64.toBase64String(respuestaArbolProblemas.getContenFile()));
                    }
                    componentGeneratePDF.makeTemporalFile(rutaFolder + "/4.pdf", participacionCiudadana.getReporteEnBytes());
                }
                componentGeneratePDF.unirPdfName(rutaFolder, i + CONST_UNIDOS, false);
            }
            componentGeneratePDF.unirPdfName(rutaFolder, "Unidos_Final", true);
            byte[] bytes = FileUtils.readFileToByteArray(new File(rutaFolder + "/Unidos_Final.pdf"));
            byte[] encoded = Base64.encode(bytes);
            String encodedString = new String(encoded);
            respuesta.setNombrePlantilla(CONST_UNIDOS);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            componentGeneratePDF.deleteTemporalFolder(rutaFolder);
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener archivo arbol por identificador del proyecto de inversión
     * @param idProyInv     Long que contiene el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_archivo_arbol_por_id_proyecto/{idProyInv}")
    @ResponseBody
    public GenericoDTO obtenerBpProyInvFileArbolPorIdProy(@PathVariable("idProyInv") Long idProyInv) {
        // obtengo el Dto generico con la respuesta
        return listaGenerico.get("/bpproyinv/obtener_todos_archivo_arbol_por_proyecto/".concat(String.valueOf(idProyInv)), new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para limpiar reporte especifico
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reportespecificocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
