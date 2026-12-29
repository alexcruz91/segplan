package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddRangoPonderacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la medición
 * @author Bryan Muñoz
 * @version 1.0 28/04/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "tipoPdd",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class MedicionController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<PddRangoPonderacionDTO> rangoRest;

    @Autowired
    ObjectMapper obj;

    private RestTemplate rest = new RestTemplate();

    private HttpHeaders headers = new HttpHeaders();

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    private static final String CONST_RANGO = "rango";
    private static final String CONST_ID_RANGO = "idRango";
    private static final String CONST_DESCRIPCION = "descripcion";
    private static final String CONST_ID_PLAN_DESARROLLO = "idPlanDesarrollo";
    @Value("${com.direccion.url.appcore}")
    private String urlCore;

    /**
     * Implementación del metodo para obtener medicion pdd
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param model                         modelo necesario para la consulta
     * @param pddDTO                        objeto PddDTO
     * @return redirección a la ruta ver-medicion-pdd
     */
    @PostMapping("/obtener-medicion-pdd")
    public String obtenerMedicionPDD(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                     @ModelAttribute("usuarioSesion") String usuarioSesion,
                                     @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                     @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                     @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, Model model, PddDTO pddDTO) {


        model.addAttribute("pddDTO", pddDTO);


        return "redirect:/ver-medicion-pdd";
    }

    /**
     * Implementación del metodo para ver medicion pdd
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return vista ip/componentes-estructura-pdd/rangos/ver-medicion-pdd.html
     */
    @GetMapping("/ver-medicion-pdd")
    public String verMedicionPdd(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO) {
        GenericoDTO rangos = listaGenerico.get("/ipplandistrital/obtener_rango_ponderacion_por_id_pdd/" + pddDTO.getIdPlanDesarrollo(), new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
        model.addAttribute("rangos", rangos.getLstObjectsDTO());

        return "ip/componentes-estructura-pdd/rangos/ver-medicion-pdd.html";
    }

    /**
     * Implementación del metodo para agregar rango
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario
     *                                      para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param file                          objeto MultipartFile
     * @param pddRangoPonderacionDTO        objeto PddRangoPonderacionDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return redirección a la ruta ver-medicion-pdd
     * @throws IOException                  excepcion lectura o escritura archivo
     */
    @PostMapping("/agregar-rango")
    public String agregarRango(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, @RequestParam("file") MultipartFile file,
                               PddRangoPonderacionDTO pddRangoPonderacionDTO, RedirectAttributes redirectAttributes) throws IOException {
        LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        String tempFileName = new File(".").getAbsolutePath() + file.getOriginalFilename();


        try (

                FileOutputStream fo = new FileOutputStream(tempFileName);) {
            fo.write(file.getBytes());
            map.add("logo", new FileSystemResource(tempFileName));
            map.add(CONST_RANGO, pddRangoPonderacionDTO.getRango());
            map.add(CONST_DESCRIPCION, pddRangoPonderacionDTO.getDescripcion());
            map.add(CONST_ID_PLAN_DESARROLLO, pddRangoPonderacionDTO.getIdPlanDesarrollo());
            if (pddRangoPonderacionDTO.getIdRango() != null) {
                map.add(CONST_ID_RANGO, pddRangoPonderacionDTO.getIdRango());
            }


        } catch (Exception e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddRangoPonderacionDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + tokenSesionSeguridad);
        headers.remove(NHSPDDConstantes.USUARIO_SESSION);
        headers.add(NHSPDDConstantes.USUARIO_SESSION, usuarioSesion);
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(map, headers);
        if (pddRangoPonderacionDTO.getIdRango() != null) {
            PddRangoPonderacionDTO res = rest.postForObject(
                    urlCore + NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_RANGO_PONDERACION,
                    requestEntity, PddRangoPonderacionDTO.class);
            assert res != null;
            redirectAttributes.addFlashAttribute("respuesta", res.getMsgRespuesta());
        } else {
            PddRangoPonderacionDTO res = rest.postForObject(
                    urlCore + NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_RANGO_PONDERACION,
                    requestEntity, PddRangoPonderacionDTO.class);
            assert res != null;
            redirectAttributes.addFlashAttribute("respuesta", res.getMsgRespuesta());
        }


        File f = new File(tempFileName);
        Files.delete(f.toPath());
        return "redirect:/ver-medicion-pdd";
    }

    /**
     * Implementación del metodo para registrar rango ajax
     * @param tokenSesionSeguridad      String que contiene el token de Sesion para la Seguridad de la consulta
     * @param idRango                   Long que contiene el identificador del rango
     * @param idPlanDesarrollo          Long que contiene el identificador del plan de desarrollo
     * @param descripcion               String que contiene la información de la descripción
     * @param rango                     String que contiene la información del rango
     * @param file                      objeto MultipartFile
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto res con la información correspondiente
     * @throws IOException              excepcion lectura o escritura archivo
     */
    @PostMapping("/agregarRangoAjax")
    @ResponseBody
    public PddRangoPonderacionDTO registrarRangoAjax(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, @RequestParam(required = false) Long idRango,
                                                     @RequestParam("idPlanDesarrollo") Long idPlanDesarrollo, @RequestParam("descripcion") String descripcion,
                                                     @RequestParam("rango") String rango, @RequestParam(value = "file", required = false) MultipartFile file,
                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) throws IOException {
        LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + tokenSesionSeguridad);
        headers.remove(NHSPDDConstantes.USUARIO_SESSION);
        headers.add(NHSPDDConstantes.USUARIO_SESSION, usuarioSesion);
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(map, headers);
        String tempFileName = "";
        if (file != null) {
            String base64 = Base64.getEncoder().encodeToString(file.getBytes());
            if(base64.length()>4000){ // Restriccion acordada debido a error en reportes IP
                PddRangoPonderacionDTO res = new PddRangoPonderacionDTO();
                res.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
                res.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_LOGO, ""));
                return res;
            }
            tempFileName = new File(".").getAbsolutePath() + file.getOriginalFilename();
            try (

                    FileOutputStream fo = new FileOutputStream(tempFileName);) {
                fo.write(file.getBytes());
                map.add("logo", new FileSystemResource(tempFileName));
                map.add(CONST_RANGO, rango);
                map.add(CONST_DESCRIPCION, descripcion);
                map.add(CONST_ID_PLAN_DESARROLLO, idPlanDesarrollo);
                if (idRango != null) {
                    map.add(CONST_ID_RANGO, idRango);
                }


            } catch (Exception e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                                ""),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
            }

        } else {
            map.add(CONST_RANGO, rango);
            map.add(CONST_DESCRIPCION, descripcion);
            map.add(CONST_ID_PLAN_DESARROLLO, idPlanDesarrollo);
            if (idRango != null) {
                map.add(CONST_ID_RANGO, idRango);
            }
        }
        if (idRango == null) {
            PddRangoPonderacionDTO res = rest.postForObject(
                    urlCore + NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_RANGO_PONDERACION,
                    requestEntity, PddRangoPonderacionDTO.class);
            if (file != null) {
                File f = new File(tempFileName);
                Files.delete(f.toPath());
            }
            return res;
        } else {
            PddRangoPonderacionDTO res = rest.postForObject(
                    urlCore + NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_RANGO_PONDERACION,
                    requestEntity, PddRangoPonderacionDTO.class);
            if (file != null) {
                File f = new File(tempFileName);
                Files.delete(f.toPath());
            }
            return res;
        }

    }

    /**
     * Implementación del metodo para consultar rangos Pdd
     * @param idPdd     Long que contiene el identificador del Pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarRangosPdd/{idPdd}")
    @ResponseBody
    public GenericoDTO consultarRangosPdd(@PathVariable("idPdd") Long idPdd) {
        return listaGenerico.get("/ipplandistrital/obtener_rango_ponderacion_por_id_pdd/" + idPdd, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar rango por identificador
     * @param idRango           Long que contiene el identificador del rango
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto rangoRest con la información correspondiente
     */
    @GetMapping("/eliminar-rango/{id}")
    @ResponseBody
    public PddRangoPonderacionDTO eliminarRango(@PathVariable("id") Long idRango, RedirectAttributes model,
                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {
        rangoRest.agregarUsuario(usuarioSesion);
        return rangoRest.delete("/ipplandistrital/eliminar_rango_ponderacion/" + idRango, new ParameterizedTypeReference<PddRangoPonderacionDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar medicion
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/medicioncontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }


}
