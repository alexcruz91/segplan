package co.gov.sdp.spdd.web.bp.controller.registro.proyectos;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileEstudioDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileFormulaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
import co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.pdd.ComoSolucionarPddController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Clase que permite controlar las peticiones que se necesiten para el Formulacion Y Estudio
 * @author Nicolas Zuluaga
 * @version 1.0 06/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion", "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class FormulacionYEstudioController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<BpProyectoInversionDTO> proyectoRest;

    @Autowired
    private MetodosRest<BpProyInvFileEstudioDTO> bpProyInvFileEstudio;

    @Autowired
    private MetodosRest<BpProyInvFileFormulaDTO> bpProyInvFileFormula;

    @Value("${RUTA_HV_INDICADOR}")
    String ruta;

    /**
     * Implementación del metodo para obtener todos los metaProductos por el identificador del proyecto de inversión
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idProyInversion       Long que contiene el identificador del proyecto de inversión
     * @return una respuesta HTTP con la informacion de la lista correspondiente
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/obtener_todos_bpproyinvfileEstudio_filtrado/{id}")
    public ResponseEntity consultarTodosBpProyInvFileResFiltrado(@RequestParam("draw") int draw, @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req, @PathVariable("id") Long idProyInversion) {

        BpProyInvFileEstudioDTO bpproyinvfileresp = new BpProyInvFileEstudioDTO();
        bpproyinvfileresp.setIdProyInversion(idProyInversion);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if ("".equals(search0) || !search0.matches("\\d+")) {
            bpproyinvfileresp.setConsecutivo(null);
        } else {
            bpproyinvfileresp.setConsecutivo(new Long(search0));
        }
        if ("".equals(search1)) {
            bpproyinvfileresp.setNombreArchivo(null);
        } else {
            bpproyinvfileresp.setNombreArchivo(search1);
        }
        if ("".equals(search2)) {
            bpproyinvfileresp.setRealizado(null);
        } else {
            bpproyinvfileresp.setRealizado(search2);
        }
        if ("".equals(search3)) {
            bpproyinvfileresp.setFecha(null);
        } else {
            bpproyinvfileresp.setFecha(search3);
        }
        if ("".equals(search4) && "".equals(search1)) {
            bpproyinvfileresp.setNombreArchivo(null);
        } else if (!"".equals(search4)) {
            bpproyinvfileresp.setNombreArchivo(search4);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            bpproyinvfileresp.setTamanioPagina(Integer.MAX_VALUE);
            bpproyinvfileresp.setPagina(0);
        } else {
            bpproyinvfileresp.setTamanioPagina(length);
            bpproyinvfileresp.setPagina(pageNo - 1);
        }

        bpproyinvfileresp.setColumnaOrdenar(name);
        bpproyinvfileresp.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpproyinvfileresp);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, bpproyinvfileresp.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComoSolucionarPddController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_FILE_ESTUDIO, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMetaProductoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMetaProductoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para registrar archivo formula bp del proyecto de inversión
     * @param file              objeto MultipartFile
     * @param idProyecto        Long que contiene el identificador del proyecto de inversión
     * @param version           Long que contiene la versión
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvFileFormula con la información correspondiente
     */
    @PostMapping("/registrar_bp_proy_inv_file_formula")
    @ResponseBody
    public BpProyInvFileFormulaDTO registrarBPProyInvFileFormula(@RequestParam("file") MultipartFile file, @RequestParam("idProyInvFile") Long idProyecto, @RequestParam("version") Long version, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        BpProyInvFileFormulaDTO bpProyInvFileFormulaDTO = new BpProyInvFileFormulaDTO();
        Path directorio = Paths.get(ruta);
        String tempFileName = directorio.toFile().getAbsolutePath() + File.separator + file.getOriginalFilename();
        bpProyInvFileFormulaDTO.setNombreArchivo(file.getOriginalFilename());
        bpProyInvFileFormulaDTO.setPeso(file.getSize() / 1024);
        bpProyInvFileFormulaDTO.setIdProyInversion(idProyecto);
        bpProyInvFileFormulaDTO.setRutaTemporal(directorio.toFile().getAbsolutePath() + File.separator);
        bpProyInvFileFormulaDTO.setVersion("" + version);
        bpProyInvFileFormulaDTO.setIdArchUcm("-1");
        try (

                FileOutputStream fo = new FileOutputStream(tempFileName);) {
            fo.write(file.getBytes());
        } catch (Exception e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, bpProyInvFileFormulaDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        try {
            parametro = mapper.writeValueAsString(bpProyInvFileFormulaDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, bpProyInvFileFormulaDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        bpProyInvFileFormula.agregarUsuario(usuarioSesion);
        return bpProyInvFileFormula.post(parametro, new ParameterizedTypeReference<BpProyInvFileFormulaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_FILE_FORMULA, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar BpProyInvFileFormulaDTO por el identificador del proyecto de inversión
     * @param idProyInv     Long que contiene el identificador del proyecto inversion
     * @return objeto bpProyInvFileFormula con al información correspondiente
     */
    @GetMapping("/consultar_bpproyinvfileformula_asociado_proyinv/{id}")
    @ResponseBody
    public BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(@PathVariable("id") Long idProyInv) {
        return bpProyInvFileFormula.get("/bpproyinv/consultar_bpproyinvfileformula_asociado_proyinv/" + idProyInv, new ParameterizedTypeReference<BpProyInvFileFormulaDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar archivo de estudio bp del proyecto de inversión
     * por el identificador del estudio
     * @param idEstudio         Long que representa el identificador del estudio
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvFileEstudio con la información correspondiente
     */
    @DeleteMapping("/eliminar_bp_proy_inv_file_estudio/{id}")
    @ResponseBody
    public BpProyInvFileEstudioDTO eliminarBpProyInvFileEstudioPorId(@PathVariable("id") Long idEstudio, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        bpProyInvFileEstudio.agregarUsuario(usuarioSesion);
        return bpProyInvFileEstudio.delete("/bpproyinv/eliminar_bp_proy_inv_file_estudio/" + idEstudio, new ParameterizedTypeReference<BpProyInvFileEstudioDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo que permite eliminar un Bp por identificador del proyecto de inversion
     * @param idProyectoInversion       Long que contiene el identificador del proyecto inversion
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvFileFormula con la información correspondiente
     */
    @DeleteMapping("/eliminar_bp_proy_inv_file_formula_por_id_proy_inv/{id}")
    @ResponseBody
    public BpProyInvFileFormulaDTO eliminarBpProyInvFileFormulaPorIdProyInv(@PathVariable("id") Long idProyectoInversion, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        bpProyInvFileFormula.agregarUsuario(usuarioSesion);
        return bpProyInvFileFormula.delete("/bpproyinv/eliminar_bp_proy_inv_file_formula_por_id_proy_inv/" + idProyectoInversion, new ParameterizedTypeReference<BpProyInvFileFormulaDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar archivo de estudio bp de proyecto de inversión
     * @param file                  objeto MultipartFile
     * @param idProyInv             Long que representa el identificador del proyecto de inversión
     * @param nombreEstudio         String que contiene la información del nombre de estudio
     * @param nombreRealizador      String que contiene la información del nombre del realizador
     * @param fecha                 String que contiene la fecha de estudio
     * @param version               Long que contiene la información de la versión
     * @param consecutivo           Long que representa el consecutivo
     * @param idEstudioRes          Long que representa el identificador de estudios
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvFileEstudio con la información correspondiente
     */
    @PostMapping("/registrar_bp_proy_inv_file_estudio")
    @ResponseBody
    public BpProyInvFileEstudioDTO registrarBpProyInvFileEstudio(@RequestParam("file") MultipartFile file, @RequestParam("idProyInv") Long idProyInv, @RequestParam("inputNombreER") String nombreEstudio, @RequestParam("RealizadoPorER") String nombreRealizador, @RequestParam("FechaEstudioER") String fecha, @RequestParam("version") Long version, @RequestParam("consecutivo") Long consecutivo, @RequestParam("idEstudioRes") Long idEstudioRes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO = new BpProyInvFileEstudioDTO();
        Path directorio = Paths.get(ruta);
        bpProyInvFileEstudioDTO.setNombre(nombreEstudio);
        String tempFileName = "";
        if (StringUtils.isNotEmpty(file.getOriginalFilename())) {
            tempFileName = directorio.toFile().getAbsolutePath() + File.separator + file.getOriginalFilename();
            bpProyInvFileEstudioDTO.setPeso(file.getSize() / 1024);
            bpProyInvFileEstudioDTO.setNombreArchivo(file.getOriginalFilename());
        }
        bpProyInvFileEstudioDTO.setIdProyInversion(idProyInv);
        bpProyInvFileEstudioDTO.setRutaTemporal(directorio.toFile().getAbsolutePath() + File.separator);
        bpProyInvFileEstudioDTO.setVersion(version);
        bpProyInvFileEstudioDTO.setIdArchUcm("-1");
        bpProyInvFileEstudioDTO.setConsecutivo(consecutivo);
        bpProyInvFileEstudioDTO.setRealizado(nombreRealizador);
        bpProyInvFileEstudioDTO.setFecha(fecha);
        bpProyInvFileEstudioDTO.setVersion(version);
        if (idEstudioRes != null && idEstudioRes > 0) {
            bpProyInvFileEstudioDTO.setIdEstudio(idEstudioRes);
        }
        if (StringUtils.isNotEmpty(file.getOriginalFilename())) {
            try (FileOutputStream fo = new FileOutputStream(tempFileName);) {
                fo.write(file.getBytes());
            } catch (Exception e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, bpProyInvFileEstudioDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
            }
        }
        try {
            parametro = mapper.writeValueAsString(bpProyInvFileEstudioDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, bpProyInvFileEstudioDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        bpProyInvFileEstudio.agregarUsuario(usuarioSesion);
        return bpProyInvFileEstudio.post(parametro, new ParameterizedTypeReference<BpProyInvFileEstudioDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_FILE_ESTUDIO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pestaña de archivos de respaldo
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/modificarPestanaArchivosRespaldo")
    @ResponseBody
    public BpProyectoInversionDTO modificarPestanaArchivoRespaldo(BpProyectoInversionDTO peticion, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(), new ParameterizedTypeReference<BpProyectoInversionDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setEsRegistro(1L);
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("12")) {
            String auxiliar = proyectoDto.getPestana().replace("12", "");
            proyectoDto.setPestana(auxiliar);
        }
        proyectoRest.agregarUsuario(usuarioSesion);
        return proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class, "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar formación y estudio
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/formacionyestudiocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
