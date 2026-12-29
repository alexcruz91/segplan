package co.gov.sdp.spdd.web.pa.controller.reprogramacion.cargue.masivo;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion cargue masivo
 * @author Nicolas Zuluaga
 * @version 1.0 05/01/2021
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "archivoDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReprogramacionCargueMasivoController {
    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<CarguePlanoDTO> carguePlano;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${com.direccion.url.appcore}")
    private String urlCore;

    private RestTemplate rest = new RestTemplate();

    private HttpHeaders headers = new HttpHeaders();

    /**
     * Implementación del metodo para consultar cargue masivo
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/reprogramacion-cargue-masivo")
    public String consultarCargueMasivo(HttpServletRequest request,
                                        RedirectAttributes redirectAttributes, @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion) {

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
                return "pa/reprogramacion/reprogramacion-cargue-masivo/consultar-archivos";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;


    }

    /**
     * Implementación del metodo para obtener datos del archivo plano
     * @param model     modelo necesario para la consulta
     * @return ruta pa/reprogramacion/reprogramacion-cargue-masivo/carga-archivos
     */
    @GetMapping("/reprogramacion-cargar-archivos")
    public String obtenerDatosArchivoPlano(Model model) {

        GenericoDTO modulos = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_MODULOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        GenericoDTO tematicaPA = listaGenerico.get("/administracion_lista_simple/obtener_argumento/cargueMasivoReProgramacion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsPA = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + "MODULO_PA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        List<ArgumentoListaSimpleDTO> lista = new ArrayList<>();
        for (ArgumentoListaSimpleDTO entity : modulos.getListaArgumento()) {
            if (entity.getIdArgumento().equals(idLsPA.getValor())) {
                lista.add(entity);
            }
        }

        model.addAttribute("modulos", lista);
        model.addAttribute("tematicaPA", tematicaPA.getLstObjectsDTO());
        model.addAttribute("idLsPA", idLsPA.getValor());

        return "pa/reprogramacion/reprogramacion-cargue-masivo/carga-archivos";
    }

    /**
     * Implementación del metodo para cargar archivo
     * @param archivoPlano              objeto CargaAchivoDTO
     * @param file                      objeto MultipartFile
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return redirección a la ruta reprogramacion-cargar-archivos
     * @throws IOException              excepcion lectura o escritura archivo
     */
    @PostMapping("/reprogramacion-archivoPlanoCargar")
    public String cargarArchivo(@ModelAttribute CargaAchivoDTO archivoPlano,
                                @RequestParam("file1") MultipartFile file,
                                @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                @ModelAttribute("usuarioSesion") String usuarioSesion,
                                RedirectAttributes redirectAttributes) throws IOException {

        LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();

        archivoPlano.setUsuario(usuarioSesion);
        String tempFileName = new File(".").getAbsolutePath() + file.getOriginalFilename();

        try (

                FileOutputStream fo = new FileOutputStream(tempFileName);) {

            fo.write(file.getBytes());
            map.add("file2", new FileSystemResource(tempFileName));
            map.add("tema", archivoPlano.getTema());
            map.add("modulo", archivoPlano.getModulo());
            map.add("usuario", usuarioSesion);
            map.add("pa", NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
        } catch (Exception e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            archivoPlano.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }

        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + tokenSesionSeguridad);
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(map, headers);

        // Se envía la Información del archivo plano.
        CarguePlanoDTO cargue = rest.postForObject(
                urlCore + NHSPDDConstantes.CORE_CONTROLLER_CARGA_POST_CARGAR_ARCHIVO_PLANO, requestEntity,
                CarguePlanoDTO.class);
        File f = new File(tempFileName);
        Files.delete(f.toPath());
        if (cargue != null) {
            if (!cargue.getListaRegistroArchivoDTO().isEmpty()) {
                redirectAttributes.addFlashAttribute("arch", archivoPlano);
                redirectAttributes.addFlashAttribute("cargue", cargue);
                redirectAttributes.addFlashAttribute("cargueTabla", cargue.getListaRegistroArchivoDTO());
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.REDIRECT_ATTRIBUTE_MSG_RESPUESTA, cargue.getMsgRespuesta());
            } else {
                redirectAttributes.addFlashAttribute(NHSPDDConstantes.REDIRECT_ATTRIBUTE_MSG_RESPUESTA, cargue.getMsgRespuesta());
            }
        }
        return "redirect:/reprogramacion-cargar-archivos";
    }

    /**
     * Implementación del metodo para ver archivo
     * @param model         modelo necesario para la consulta
     * @param archivo       objeto ArchivoProcesadoDTO
     * @return redirección a la ruta reprogramacion-cargar-archivos-planos
     */
    @PostMapping("/reprogramacion-ver-archivo")
    public String verArchivo(Model model, ArchivoProcesadoDTO archivo) {
        model.addAttribute("archivoDTO", archivo);
        return "redirect:/reprogramacion-cargar-archivos-planos";
    }

    /**
     * Implementación del metodo para cargar archivos planos
     * @param archivo       objeto ArchivoProcesadoDTO
     * @param model         modelo necesario para la consulta
     * @return ruta pa/reprogramacion/reprogramacion-cargue-masivo/ver-archivos
     */
    @GetMapping("/reprogramacion-cargar-archivos-planos")
    public String cargarArchivosPlanos1(@ModelAttribute("archivoDTO") ArchivoProcesadoDTO archivo, Model model) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(archivo);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, archivo.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        CarguePlanoDTO res = carguePlano.post(parametro, new ParameterizedTypeReference<CarguePlanoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_CARGA_POST_OBTENER_REGISTROS_CARGADOS_DE_ARCHIVOS_PLANOS, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("mapaConsulta", res.getListaRegistroArchivoDTO());

        return "pa/reprogramacion/reprogramacion-cargue-masivo/ver-archivos";
    }

    /**
     * Implementación del metodo para listar informacion de archivos de manera paginada
     * @param draw               int que sirve para ejecutar la consulta
     * @param start              int que indica el numero de registro donde va a retornar la consulta
     * @param length             int cantidad de registos a retornar
     * @param req                peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista de información de archivos
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @PostMapping("/reprogramacion-listaArchivosByPage")
    public ResponseEntity listarInformacionArchivos(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                    @RequestParam("length") int length, HttpServletRequest req) {

        ArchivoProcesadoDTO archivo = new ArchivoProcesadoDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (!"".equals(search0) && search0.matches("\\d*")) {
            archivo.setIdArchivo(Long.parseLong(search0));
        }

        archivo.setNombreModulo("PA");
        archivo.setNombreListaSimple("cargueMasivoReProgramacion");

        if (!"".equals(search2)) {
            archivo.setNombreTema(search2);
        }
        archivo.setNombreTema(search2);
        archivo.setNombreArchivo(search3);

        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            archivo.setTamanioPagina(Integer.MAX_VALUE);
            archivo.setPagina(pageNo - 1);
        } else {
            archivo.setTamanioPagina(length);
            archivo.setPagina(pageNo - 1);
        }

        if ("nombreModulo".equals(name)) {
            name = "idLsModulo";
        } else if ("nombreTema".equals(name)) {
            name = "idLsTema";
        }
        archivo.setColumnaOrdenar(name);
        archivo.setTipoOrden(sortDir);
        if (!"".equals(search4)) {
            archivo.setFechaCargue(search4);
        }


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(archivo);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, archivo.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_CARGA_GET_OBTENER_ARCHIVOS_PLANOS_TODOS, NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<ArchivoProcesadoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<ArchivoProcesadoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para limpiar reprogramacion cargue masivo
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramacioncarguemasicocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
