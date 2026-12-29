package co.gov.sdp.spdd.web.bp.controller.registro.proyectos;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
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
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Clase que permite controlar las peticiones que se necesiten para la viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 10/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ViabilidadController {

    @Value("${RUTA_HV_INDICADOR}")
    String ruta;

    @Autowired
    MetodosRest<BpPreguntasViabilidadDTO> bpPreguntasViabilidadRest;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    MetodosRest<BpProyInvPreguntaViaDTO> bpProyInvPreguntaRest;

    @Autowired
    MetodosRest<BpProyInvFileRespDTO> bpProyInvFileRes;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<BpProyInvViabilidadDTO> bpProyInvViabilidadRest;

    @Autowired
    MetodosRest<BpProyectoInversionDTO> proyectoRest;

    /**
     * Implementación del metodo para consultar preguntas de viabilidad por argumento
     *
     * @param argumento Long que contiene el argumento por consultar
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarPreguntasViabilidadPorUsuario/{argumento}")
    @ResponseBody
    public GenericoDTO consultarPreguntasDeViabilidadPorUsuario(@PathVariable("argumento") Long argumento) {
        return listaGenerico.get("/bpproyinv/consultar_bppreguntasviabilidaddirigido_por_id_ls_dirigido/" + argumento, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar preguntas asociadas por identificador del
     * proyecto de inversión y por identificador lsDirigido
     *
     * @param idProyInv    Long que contiene el identificador del proyecto de inversión
     * @param idLsDirigido Long que contiene el identificador lsDirigido
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarPreguntasAsociadasPorProyecto/{id}/{idLsDirigido}")
    @ResponseBody
    public GenericoDTO consultarPreguntasAsociadasPorProyecto(@PathVariable("id") Long idProyInv, @PathVariable("idLsDirigido") Long idLsDirigido) {

        return listaGenerico.get("/bpproyinv/consultar_preguntas_viabilidad_por_id_proyecto_y_preguntas_viabilidad/" + idProyInv + "/" + idLsDirigido, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar preguntas de viabilidad
     *
     * @param peticion      objeto BpProyInvPreguntaViaDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvPreguntaRest con la información correspondiente
     */
    @PostMapping("/registrarPreguntasViabilidad")
    @ResponseBody
    public BpProyInvPreguntaViaDTO registrarPreguntasViabilidad(BpProyInvPreguntaViaDTO peticion,
                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        bpProyInvPreguntaRest.agregarUsuario(usuarioSesion);
        return bpProyInvPreguntaRest.post(parametro, new ParameterizedTypeReference<BpProyInvPreguntaViaDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_TODOS_BPPROYINVPREGUNTAVIA, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar archivos de viabilidad por identificador
     * del proyecto de inversión de forma paginada
     *
     * @param draw      int que sirve para ejecutar la consulta
     * @param start     int que indica el numero de registro donde va a retornar la consulta
     * @param length    int cantidad de registos a retornar
     * @param req       peticion http del cliente
     * @param idProyInv Long que contiene el identificador del proyecto de inversión
     * @return una respuesta HTTP con la informacion de la lista de archivos de viabilidad
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listarArchivosViabilidadByPage/{id}")
    public ResponseEntity listarArchivosViabilidadByPage(@RequestParam("draw") int draw,
                                                         @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                         @PathVariable("id") Long idProyInv) {

        BpProyInvFileRespDTO peticion = new BpProyInvFileRespDTO();
        peticion.setIdProyInversion(idProyInv);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);


        if (!search0.equals("")) {
            peticion.setConsecutivo(Long.parseLong(search0));
        }

        if (!search1.equals("")) {
            peticion.setNombre(search1);
        }
        if (!search2.equals("")) {
            peticion.setRealizado(search2);
        }

        peticion.setFecha(search3);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            peticion.setTamanioPagina(Integer.MAX_VALUE);
            peticion.setPagina(pageNo - 1);
        } else {
            peticion.setTamanioPagina(length);
            peticion.setPagina(pageNo - 1);
        }

        peticion.setColumnaOrdenar(name);
        peticion.setTipoOrden(sortDir);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVFILERESP_FILTRADO, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<BpProyInvFileRespDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<BpProyInvFileRespDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);
    }

    /**
     * Implementación del metodo para registrar Archivo de Respaldo
     *
     * @param idArchivo          Long que contiene el identificador del archivo
     * @param file               objeto MultipartFile
     * @param consecutivo        Long que contiene el consecutivo
     * @param realizado          String que contiene el realizado
     * @param fecha              String que con tiene la fecha
     * @param idProyInversion    Long que contiene la versión del proyecto
     * @param nombre             String que contiene el nombre
     * @param version            Long que contiene la versión
     * @param estadoCertificador String que contiene el estado del del certificador
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvFileRes o objeto archivoRegistradoRespaldoBp según corresponda con la información
     * @throws IOException excepcion lectura o escritura archivo
     */
    @PostMapping("/registrarArchivoRespaldo")
    @ResponseBody
    public BpProyInvFileRespDTO registrarArchivoRespaldoBp(@RequestParam(value = "idArchivo", required = false) Long idArchivo, @RequestParam(value = "file", required = false) MultipartFile file, @RequestParam("consecutivo") Long consecutivo,
                                                           @RequestParam("realizado") String realizado, @RequestParam("fecha") String fecha, @RequestParam("idProyInversion") Long idProyInversion, @RequestParam("nombre") String nombre, @RequestParam("version") Long version,
                                                           @RequestParam("estadoCertificador") String estadoCertificador,
                                                           @ModelAttribute("usuarioSesion") String usuarioSesion) throws IOException {
        BpProyInvFileRespDTO peticion = new BpProyInvFileRespDTO();
        Path directorio = Paths.get(ruta);
        String tempFileName = "";
        if (StringUtils.isNotEmpty(file.getOriginalFilename())) {
            tempFileName = directorio.toFile().getAbsolutePath() + File.separator + file.getOriginalFilename();
        }
        bpProyInvFileRes.agregarUsuario(usuarioSesion);
        ParametroGeneralDTO parametroGeneralTamanioMaximo = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        .concat(NHSPDDConstantes.PARAMETRO_GENERAL_MAX_SIZE_ARCHIVOS_VIABILIDAD),
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        if (idArchivo == null) {
            double peso = (file.getSize() / (double) 1048576); //Se obtiene valor en megabytes
            if (peso > Long.parseLong(parametroGeneralTamanioMaximo.getArgumento())) {
                peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                peticion.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_SIZE_ARCHIVO_VIABILIDAD,
                        peticion.getLenguaje()), parametroGeneralTamanioMaximo.getArgumento()));
                return peticion;
            }
            peticion.setConsecutivo(consecutivo);
            peticion.setFecha(fecha);
            peticion.setNombre(nombre);
            peticion.setNombreArchivo(file.getOriginalFilename());
            peticion.setPeso(new BigDecimal(peso).setScale(2, RoundingMode.HALF_EVEN));
            peticion.setRutaTemporal(directorio.toFile().getAbsolutePath() + File.separator);
            peticion.setRealizado(realizado);
            peticion.setIdProyInversion(idProyInversion);
            peticion.setIdArchUcm("-1");
            peticion.setVersion(version);
            peticion.setEstadoCertificador(StringUtils.isNotEmpty(estadoCertificador) && estadoCertificador.equals("1"));
            File archivo = new File(tempFileName);
            if (!archivo.exists() && (!archivo.getParentFile().mkdirs() || !archivo.createNewFile())) {
                spddLogger.mensajeLogger(
                        "No se creó archivo",
                        NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
            }
            try (FileOutputStream fo = new FileOutputStream(tempFileName)) {
                fo.write(file.getBytes());
            } catch (Exception e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                peticion.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
            }

            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return bpProyInvFileRes.post(parametro, new ParameterizedTypeReference<BpProyInvFileRespDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVFILERESP, NHSPDDConstantes.TIPO_CORE);
        } else {
            ParametrosArchivoRespaldoDTO parametrosArchivoRespaldoDTO = new ParametrosArchivoRespaldoDTO();
            parametrosArchivoRespaldoDTO.setIdArchivo(idArchivo);
            parametrosArchivoRespaldoDTO.setConsecutivo(consecutivo);
            parametrosArchivoRespaldoDTO.setFecha(fecha);
            parametrosArchivoRespaldoDTO.setNombre(nombre);
            parametrosArchivoRespaldoDTO.setRealizado(realizado);
            parametrosArchivoRespaldoDTO.setIdProyInversion(idProyInversion);
            parametrosArchivoRespaldoDTO.setVersion(version);
            parametrosArchivoRespaldoDTO.setTempFileName(tempFileName);
            parametrosArchivoRespaldoDTO.setEstadoCertificador(estadoCertificador);
            return archivoRegistradoRespaldoBp(
                    file, directorio, peticion, parametrosArchivoRespaldoDTO);
        }
    }

    /**
     * Implementación del metodo para el archivo registrado de respaldobp
     *
     * @param file                         objeto MultipartFile
     * @param directorio                   Path directorio del archivo de respaldo
     * @param peticion                     objeto BpProyInvFileRespDTO
     * @param parametrosArchivoRespaldoDTO objeto ParametrosArchivoRespaldoDTO
     * @return objeto bpProyInvFileRes con la información correspondiente
     * @throws IOException excepcion lectura o escritura archivo
     */
    private BpProyInvFileRespDTO archivoRegistradoRespaldoBp(
            MultipartFile file, Path directorio, BpProyInvFileRespDTO peticion,
            ParametrosArchivoRespaldoDTO parametrosArchivoRespaldoDTO) throws IOException {
        BpProyInvFileRespDTO auxiliar = bpProyInvFileRes.get("/bpproyinv/obtener__bpproyinvfileresp_por_id/" + parametrosArchivoRespaldoDTO.getIdArchivo(), new ParameterizedTypeReference<BpProyInvFileRespDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        if (StringUtils.isNotEmpty(file.getOriginalFilename())) {
            if (auxiliar.getNombreArchivo() != null && !auxiliar.getNombreArchivo().equalsIgnoreCase(file.getOriginalFilename())) {
                String tempFileNameBorrar = directorio.toFile().getAbsolutePath() + File.separator + file.getOriginalFilename();
                File f = new File(tempFileNameBorrar);
                Files.delete(f.toPath());
            }
            peticion.setNombreArchivo(file.getOriginalFilename());
            peticion.setPeso(BigDecimal.valueOf((file.getSize() / (double) 1048576)).setScale(2, RoundingMode.HALF_EVEN));
        } else {
            peticion.setNombreArchivo(auxiliar.getNombreArchivo());
            peticion.setPeso(auxiliar.getPeso());
        }
        peticion.setIdViabResp(parametrosArchivoRespaldoDTO.getIdArchivo());
        peticion.setConsecutivo(parametrosArchivoRespaldoDTO.getConsecutivo());
        peticion.setFecha(parametrosArchivoRespaldoDTO.getFecha());
        peticion.setNombre(parametrosArchivoRespaldoDTO.getNombre());
        peticion.setRutaTemporal(directorio.toFile().getAbsolutePath() + File.separator);
        peticion.setRealizado(parametrosArchivoRespaldoDTO.getRealizado());
        peticion.setIdArchUcm("-1");
        peticion.setIdProyInversion(parametrosArchivoRespaldoDTO.getIdProyInversion());
        peticion.setVersion(parametrosArchivoRespaldoDTO.getVersion());
        peticion.setEstadoCertificador(StringUtils.isNotEmpty(parametrosArchivoRespaldoDTO.getEstadoCertificador())
                && parametrosArchivoRespaldoDTO.getEstadoCertificador().equals("1"));
        if (StringUtils.isNotEmpty(file.getOriginalFilename())) {
            File archivo = new File(parametrosArchivoRespaldoDTO.getTempFileName());
            if (!archivo.exists() && (!archivo.getParentFile().mkdirs() || archivo.createNewFile())) {
                spddLogger.mensajeLogger(
                        "No se creó archivo",
                        NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
            }
            try (FileOutputStream fo = new FileOutputStream(parametrosArchivoRespaldoDTO.getTempFileName())) {
                fo.write(file.getBytes());
            } catch (Exception e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                peticion.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
            }
        }

        return bpProyInvFileRes.put(peticion, BpProyInvFileRespDTO.class, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVFILERESP, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar archivo por su identificador
     *
     * @param idArchivo     Long que contiene el identificador del achivo
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvFileRes con la información correspondiente
     */
    @GetMapping("/eliminarArchivo/{id}")
    @ResponseBody
    public BpProyInvFileRespDTO eliminarArchivo(@PathVariable("id") Long idArchivo,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        bpProyInvFileRes.agregarUsuario(usuarioSesion);
        return bpProyInvFileRes.delete("/bpproyinv/eliminar_bpproyinvfileresp/" + idArchivo, new ParameterizedTypeReference<BpProyInvFileRespDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar certificacion por identificador del proyecto de inversión
     *
     * @param idProyInv Long que contiene el identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validarCertificacion/{id}")
    @ResponseBody
    public GenericoDTO archivosCertificados(@PathVariable("id") Long idProyInv) {
        return listaGenerico.get("/bpproyinv/certificar_bpproyinvfileresp/" + idProyInv, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar campos viabilidad por el identificador del proyecto de inversión
     *
     * @param idProyInv Long que contiene el identificador del proyecto de inversión
     * @return objeto bpProyInvViabilidadRest con la información correspondiente
     */
    @GetMapping("/consultarCamposViabilidad/{id}")
    @ResponseBody
    public BpProyInvViabilidadDTO consultarCamposViabilidad(@PathVariable("id") Long idProyInv) {
        return bpProyInvViabilidadRest.get("/bpproyinv/obtener_bpproyinvviabilidad_por_idproyInversion/" + idProyInv, new ParameterizedTypeReference<BpProyInvViabilidadDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar campos viabilidad cabeza por el identificador del proyecto de inversión
     *
     * @param idProyInv Long que contiene el identificador del proyecto de inversión
     * @return objeto bpProyInvViabilidadRest con la información correspondiente
     */
    @GetMapping("/consultarCamposViabilidadCabeza/{id}")
    @ResponseBody
    public BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(@PathVariable("id") Long idProyInv) {
        return bpProyInvViabilidadRest.get("/bpproyinv/consultar_viabilidad_cabeza_sector/" + idProyInv, new ParameterizedTypeReference<BpProyInvViabilidadDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar campos viabilidad
     *
     * @param peticion      objeto BpProyInvViabilidadDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvViabilidadRest con la información correspondiente
     */
    @PostMapping("/registrarCamposViabilidad")
    @ResponseBody
    public BpProyInvViabilidadDTO registrarCamposViabilidad(BpProyInvViabilidadDTO peticion,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        bpProyInvViabilidadRest.agregarUsuario(usuarioSesion);
        if (peticion.getIdViabilidad() == null) {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return bpProyInvViabilidadRest.post(parametro, new ParameterizedTypeReference<BpProyInvViabilidadDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVVIABILIDAD, NHSPDDConstantes.TIPO_CORE);
        } else {
            return bpProyInvViabilidadRest.put(peticion, BpProyInvViabilidadDTO.class, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVVIABILIDAD, NHSPDDConstantes.TIPO_CORE);
        }

    }

    /**
     * Implementación del metodo para modificar campos viabilidad
     *
     * @param peticion      objeto BpProyInvViabilidadDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto bpProyInvViabilidadRest con la información correspondiente
     */
    @PostMapping("/modificarCamposViabilidad")
    @ResponseBody
    public BpProyInvViabilidadDTO modificarCamposViabilidad(BpProyInvViabilidadDTO peticion,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        bpProyInvViabilidadRest.agregarUsuario(usuarioSesion);
        return bpProyInvViabilidadRest.put(peticion, BpProyInvViabilidadDTO.class, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVVIABILIDAD, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar tab viabilidad
     *
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param proyectoAportaPOT Indica si el proyecto le aporta a pot
     * @return objeto proyectoRest con la información correspondiente
     */
    @PostMapping("/modificarTabViabilidad/{aportaPot}")
    @ResponseBody
    public BpProyectoInversionDTO modificarTabViabilidad(BpProyectoInversionDTO peticion,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                         @PathVariable("aportaPot") Boolean proyectoAportaPOT) {
        BpProyectoInversionDTO proyectoDto = proyectoRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        proyectoDto.setEsRegistro(1L);

        GenericoDTO archivosCertificados = archivosCertificados(peticion.getIdProyInversion());
        boolean notienecertificado = false;

        if (proyectoAportaPOT && (archivosCertificados == null || archivosCertificados.getLstObjectsDTO() == null || archivosCertificados.getLstObjectsDTO().isEmpty())) {
            proyectoDto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            notienecertificado = true;
        } else {
            if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("14")) {
                String auxiliar = proyectoDto.getPestana().replace("14", "");
                proyectoDto.setPestana(auxiliar);
            }
        }
        proyectoRest.agregarUsuario(usuarioSesion);
        BpProyectoInversionDTO respuesta = proyectoRest.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);
        if (notienecertificado) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
        }
        return respuesta;
    }

    /**
     * Implementación del metodo para limpiar viabilidad
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/viabilidadcleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
