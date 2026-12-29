package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileArbolDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLocalizaYTerritorizacionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
import co.gov.sdp.spdd.web.bp.controller.reportes.ComponentGeneratePDF;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.bouncycastle.util.encoders.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Clase que permite controlar las peticiones que se necesiten para la identificación del problema
 *
 * @author eleal@sumset.com
 * @version 1.0 16/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class IdentificacionProblemaController {

    @Autowired
    MetodosRest<BpProyInvLocalizaYTerritorizacionDTO> identificacionRest;

    @Autowired
    MetodosRest<BpProyInvFileArbolDTO> fileArbolRest;

    @Autowired
    MetodosRest<GenericoDTO> genericoRest;

    @Autowired
    MetodosRest<BpProyectoInversionDTO> proyectoRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    BpUtil bpUtil;

    @Autowired
    MetodosRest<GestionArchivoUcmDTO> respuestaResporteUcmRest;

    @Autowired
    ComponentGeneratePDF componentGeneratePDF;

    @Value("${RUTA_HV_INDICADOR}")
    String rutaArchivo;

    private static final String CONST_PDF = "application/pdf";
    private static final String CONST_XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    private static final String CONST_CSV = "text/csv";
    private static final String CONST_DISPOSITION = "Content-disposition";
    private static final String CONST_ATTACHMENT = "attachment;filename=";

    private static final String CONST_NOT_FOUND = "Contract Not Found";

    /**
     * Implementación del metodo para registrar identificación
     *
     * @param peticion      objeto BpProyInvLocalizaYTerritorizacionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto identificacionRest con la información correspondiente
     */
    @PostMapping("/registrasIdentificacion")
    @ResponseBody
    public BpProyInvLocalizaYTerritorizacionDTO registrarIdentficacion(BpProyInvLocalizaYTerritorizacionDTO peticion,
                                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ProyectoInversionController.class);
        }
        identificacionRest.agregarUsuario(usuarioSesion);

        return identificacionRest.post(parametro,
                new ParameterizedTypeReference<BpProyInvLocalizaYTerritorizacionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_LOCALIZA,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener territorios por el identificador del proyecto
     *
     * @param idProyecto Long con el identificador del proyecto
     * @return objeto genericoRest con la información correspondiente
     */
    @GetMapping("/obtenerTerritorios/{id}")
    @ResponseBody
    public GenericoDTO obtenerTerritoriosPorIdProyecto(@PathVariable("id") Long idProyecto) {
        return genericoRest.get("/bpproyinv/obtener_territorializaciones_por_proyecto/" + idProyecto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener upls por el identificador del proyecto
     *
     * @param idProyecto Long con el identificador del proyecto
     * @return objeto genericoRest con la información correspondiente
     */
    @GetMapping("/obtenerUpls/{id}")
    @ResponseBody
    public GenericoDTO obtenerUplsPorIdProyecto(@PathVariable("id") Long idProyecto) {
        return genericoRest.get("/bpproyinv/obtener_upls_por_proyecto/" + idProyecto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar archivo Arbol
     *
     * @param file          objeto MultipartFile
     * @param idProyecto    Long con el identificador del proyecto de inversión
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto fileArbolRest con la información correspondiente
     */
    @PostMapping("/registrarFileArbol")
    @ResponseBody
    public BpProyInvFileArbolDTO registrarArchivoArbol(@RequestParam("file") MultipartFile file,
                                                       @RequestParam("idProyInvFile") Long idProyecto, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        BpProyInvFileArbolDTO bpProyInvFileArbolDTO = new BpProyInvFileArbolDTO();
        Path directorio = Paths.get(rutaArchivo);
        String tempFileName = directorio.toFile().getAbsolutePath() + File.separator + file.getOriginalFilename();
        bpProyInvFileArbolDTO.setNombre(file.getOriginalFilename());
        bpProyInvFileArbolDTO.setPeso(file.getSize() / 1024);
        bpProyInvFileArbolDTO.setIdProyInversion(idProyecto);
        bpProyInvFileArbolDTO.setRutaTemporal(directorio.toFile().getAbsolutePath() + File.separator);

        try (

                FileOutputStream fo = new FileOutputStream(tempFileName);) {
            fo.write(file.getBytes());
        } catch (Exception e) {
            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        try {
            parametro = mapper.writeValueAsString(bpProyInvFileArbolDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            bpProyInvFileArbolDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        fileArbolRest.agregarUsuario(usuarioSesion);
        return fileArbolRest.post(parametro, new ParameterizedTypeReference<BpProyInvFileArbolDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_AGREGAR_BP_PROY_INV_FILE_ARBOL, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener proyecto de inversion por su identificador
     *
     * @param idProyectoInversion Long que representa al identificador del proyecto de inversión
     * @return objeto proyectoRest con la información correspondiente
     */
    @GetMapping("/obtenerProyectoDeInversionPorId/{id}")
    @ResponseBody
    public BpProyectoInversionDTO obtenerProyectoInversionPorId(@PathVariable("id") Long idProyectoInversion) {
        return proyectoRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + idProyectoInversion,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener archivos Arbol por el identificador del proyecto de inversión
     *
     * @param idProyectoInversion Long que representa al identificador del proyecto de inversión
     * @return objeto genericoRest con la información correspondiente
     */
    @GetMapping("/obtenerFilesArbolPorIdProy/{id}")
    @ResponseBody
    public GenericoDTO obtenerFileArbolPorIdProy(@PathVariable("id") Long idProyectoInversion) {
        return genericoRest.get("/bpproyinv/obtener_todos_archivo_arbol_por_proyecto/" + idProyectoInversion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pestaña de identificación
     *
     * @param peticion      objeto BpProyectoInversionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/modificar-pestana-identificacion")
    @ResponseBody
    public BpProyectoInversionDTO modificarBpProyInversionAportes(BpProyectoInversionDTO peticion,
                                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("4")) {
            String replace = bpUtil.modificarPestania(proyectoDto.getPestana(), "4");
            proyectoDto.setPestana(replace);
        }
        proyectoRest.agregarUsuario(usuarioSesion);
        return proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class, "/bpproyinv/modificar_bp_proyecto_inversion",
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pdf
     *
     * @param fileName String que contiene el nombre del archivo
     * @param idUCM    String que contiene el identificador del UCM
     * @param response HTTP para conexión a jasperserver
     * @throws IOException excepcion lectura o escritura archivo
     */
    @PostMapping("/getpdf")
    public void getPdf(@RequestParam("pdf") String fileName, @RequestParam("idUCM") String idUCM,
                       HttpServletResponse response) throws IOException {

        String parametroFormulacion = "";
        String rutaFolder = rutaArchivo + System.currentTimeMillis();
        if (StringUtils.isNotEmpty(idUCM) && Long.parseLong(idUCM) > 1) {
            GestionArchivoUcmDTO dtoFormulacion = new GestionArchivoUcmDTO();
            dtoFormulacion.setIdUcm(Long.parseLong(idUCM));
            parametroFormulacion = mapper.writeValueAsString(dtoFormulacion);
            GestionArchivoUcmDTO respuestaFormulacion = respuestaResporteUcmRest.post(parametroFormulacion, new ParameterizedTypeReference<GestionArchivoUcmDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM, NHSPDDConstantes.TIPO_CORE);
            if (respuestaFormulacion.getContenFile() != null) {
                componentGeneratePDF.makeTemporalFolder(rutaFolder);
                componentGeneratePDF.makeTemporalFile(rutaFolder + "/" + fileName, Base64.toBase64String(respuestaFormulacion.getContenFile()));
                try {
                    File file = new File(rutaFolder + File.separator + fileName);
                    if (file.exists()) {
                        // here I use Commons IO API to copy this file to the response output stream, I
                        // don't know which API you use.
                        FileUtils.copyFile(file, response.getOutputStream());

                        // here we define the content of this file to tell the browser how to handle it
                        response.setContentType(CONST_PDF);
                        response.setHeader(CONST_DISPOSITION, CONST_ATTACHMENT + fileName + ".pdf");
                        response.flushBuffer();
                    } else {
                        spddLogger.mensajeLogger(CONST_NOT_FOUND, NHSPDDConstantes.SEVERIDAD_INFO, IdentificacionProblemaController.class);
                    }
                } catch (IOException exception) {
                    spddLogger.mensajeLogger(exception.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, IdentificacionProblemaController.class);
                }
            }
        } else {
            try {
                Path directorio = Paths.get(rutaArchivo);
                File file = new File(directorio.toFile() + File.separator + fileName);
                if (file.exists()) {
                    // here I use Commons IO API to copy this file to the response output stream, I
                    // don't know which API you use.
                    FileUtils.copyFile(file, response.getOutputStream());

                    // here we define the content of this file to tell the browser how to handle it
                    response.setContentType(CONST_PDF);
                    response.setHeader(CONST_DISPOSITION, CONST_ATTACHMENT + fileName + ".pdf");
                    response.flushBuffer();
                } else {
                    spddLogger.mensajeLogger(CONST_NOT_FOUND, NHSPDDConstantes.SEVERIDAD_INFO, IdentificacionProblemaController.class);
                }
            } catch (IOException exception) {
                spddLogger.mensajeLogger(exception.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, IdentificacionProblemaController.class);
            }
        }
    }

    /**
     * Implementación del metodo para obtener archivo temporal
     *
     * @param fileName String que contiene el nombre del archivo
     * @param ruta     String que contiene la ruta del archivo
     * @param response HTTP para conexión a jasperserver
     * @throws IOException excepcion lectura o escritura archivo
     */
    @GetMapping("/obtenerArchivoTemporal")
    public void getPdfTemp(@RequestHeader("name") String fileName, @RequestHeader("ruta") String ruta, HttpServletResponse response) throws IOException {
        try {
            Path directorio = Paths.get(ruta);
            File file = new File(directorio.toFile() + File.separator + fileName);
            if (file.exists()) {
                // here I use Commons IO API to copy this file to the response output stream, I
                // don't know which API you use.
                FileUtils.copyFile(file, response.getOutputStream());
                int indicePunto = fileName.lastIndexOf('.');
                if (indicePunto != -1) {
                    String extension = fileName.substring(indicePunto + 1);

                    // here we define the content of this file to tell the browser how to handle it
                    switch (extension.toLowerCase()) {
                        case "pdf":
                            response.setContentType(CONST_PDF);
                            break;
                        case "xlsx":
                            response.setContentType(CONST_XLSX);
                            break;
                        case "csv":
                            response.setContentType(CONST_CSV);
                            break;
                        default:
                            response.setContentType(CONST_PDF);
                    }
                } else {
                    response.setContentType(CONST_PDF);
                }
                response.setHeader(CONST_DISPOSITION, CONST_ATTACHMENT + fileName);
                response.flushBuffer();
            } else {
                spddLogger.mensajeLogger(CONST_NOT_FOUND, NHSPDDConstantes.SEVERIDAD_INFO, IdentificacionProblemaController.class);
            }
        } catch (IOException exception) {
            spddLogger.mensajeLogger(exception.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, IdentificacionProblemaController.class);
        }
    }

    /**
     * Implementación del metodo para eliminar archivo arbol de la identifacion del problema
     * por su identificador y su nombre
     *
     * @param id            Long que representa al identificador del archivo
     * @param nombre        String que representa el nombre del archivo
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return booleano true
     * @throws IOException excepcion lectura o escritura archivo
     */
    @GetMapping("/eliminarFileArbolIdentifacionDelProblema/{id}/{nombre}")
    @ResponseBody
    public boolean eliminarBpProyInvFileArbolPorId(@PathVariable("id") Long id, @PathVariable("nombre") String nombre,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) throws IOException {

        fileArbolRest.agregarUsuario(usuarioSesion);
        String tempFileNameBorrar = new File(".").getAbsolutePath() + nombre;
        File f = new File(tempFileNameBorrar);
        if (f.exists()) {
            Files.delete(f.toPath());
        }

        fileArbolRest.delete("/bpproyinv/eliminar_bp_proy_inv_file_arbol_por_id/" + id,
                new ParameterizedTypeReference<BpProyInvFileArbolDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        return true;
    }

    /**
     * Implementación del metodo para limpiar identificación del problema
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/identificacionproblemacontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
