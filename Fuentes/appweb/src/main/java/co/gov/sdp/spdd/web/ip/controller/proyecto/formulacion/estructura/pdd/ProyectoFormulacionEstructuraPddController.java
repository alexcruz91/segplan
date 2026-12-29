package co.gov.sdp.spdd.web.ip.controller.proyecto.formulacion.estructura.pdd;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para proyecto formulacion estructura pdd
 *
 * @author eleal@sumset.com
 * @version 1.0 21/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class ProyectoFormulacionEstructuraPddController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddNivelAtributoAuxiliarDTO> pddNivelAtributoAuxiliarDTO;

    @Autowired
    private MetodosRest<PddMetaResultadoDTO> pddMetaResultadoDTORest;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidadRest;

    @Autowired
    private MetodosRest<RespuestaDTO> respuestaRes;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRes;

    @Autowired
    private MetodosRest<PotDTO> potRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Value("${ROL_COORDINADOR_FORMULACION}")
    String rolCoordinadorFormulacion;

    /**
     * Implementación del metodo para ver programas formulacion estructura
     *
     * @param model                  Model modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/ver-programas-formulacion-estructura")
    public String verProgramasFormulacionEstructura(Model model,
                                                    @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                    @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                    HttpServletRequest request, RedirectAttributes redirectAttributes) {

        listaGenerico.agregarToken(tokenSesionSeguridad);

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());

                return "ip/proyecto-formulacion-estructura-pdd/consultar-proyectos-formulacion-estructura.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementación del metodo para obtener formulacion estructura pdd
     *
     * @param model                  modelo necesario para la consulta
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion    String que contiene el nombre del Usuario que esta realizando la consulta
     * @param pddDTO                 objeto PddDTO
     * @return redirección a la tura ver-formulacion-estructura-pdd
     */
    @PostMapping("/obtener-formulacion-estructura-pdd")
    public String obtenerFormulacionEtructuraPdd(Model model,
                                                 @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                 @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                 @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                 @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, PddDTO pddDTO) {
        model.addAttribute("pddDTO", pddDTO);

        GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());

        return "redirect:/ver-formulacion-estructura-pdd";
    }

    /**
     * Implementación del metodo para ver formulacion estructura pdd
     *
     * @param model      modelo necesario para la consulta
     * @param pddDTO     objeto PddDTO
     * @param rolDetalle Lista de roles del usuario logueado
     * @return vista ip/proyecto-formulacion-estructura-pdd/ver-proyecto-formulacion-estructura.html
     */
    @GetMapping("ver-formulacion-estructura-pdd")
    public String verFormulacionEstructuraPdd(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO,
                                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        int esCoordinadorFormulacion = 0;
        for (RolDetalle detalle : rolDetalle) {
            if (detalle.getAuthority().contains(rolCoordinadorFormulacion)) {
                esCoordinadorFormulacion = 1;
                break;
            }
        }

        PddDTO planSeleccionado = pddRest.get("/ipplandistrital/obtener_pdd_por_id/" + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO tematicasCompromiso = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TEMATICAS_POR_ID_PLAN + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO compro = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDD_COMPROMISO_POR_ID_PLAN + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO problematicas = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO numNiveles = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("problematicas", problematicas.getLstObjectsDTO());
        model.addAttribute("compromisoDTO", compro.getLstObjectsDTO());
        model.addAttribute("tematicaCompromiso", tematicasCompromiso.getLstObjectsDTO());
        model.addAttribute("numNiveles", numNiveles.getLstObjectsDTO());
        model.addAttribute("idLsPDDFo", estadoPddFo.getValor());
        model.addAttribute("planSeleccionado", planSeleccionado); //Para validar si está en version 3 - Ajustada-Final
        model.addAttribute("esCoordinadorFormulacion", esCoordinadorFormulacion);
        return "ip/proyecto-formulacion-estructura-pdd/ver-proyecto-formulacion-estructura.html";
    }

    /**
     * Implementación del metodo para obtener niveles estructura pdd
     *
     * @param idMetaResultado Long que contiene el identificador correspondiente
     * @return objeto pddNivelAtributoAuxiliarDTO con la información correspondiente
     */
    @GetMapping("/obtener-niveles-estructura-pdd-meta-resultado-aa/{id}")
    @ResponseBody
    public PddNivelAtributoAuxiliarDTO obtenerNivelesEstructuraPdd(@PathVariable("id") Long idMetaResultado) {

        return pddNivelAtributoAuxiliarDTO.get(
                "/ipformulacion/obtener_pddnivelatributo_nivel_uno_y_dos_por_idmetaresultado/" + idMetaResultado,
                new ParameterizedTypeReference<PddNivelAtributoAuxiliarDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos los pdd nivel estructura pdd
     *
     * @param pdd Long que contiene el identificador pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-pdd-nive-estructura-pdd/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosPddNivelEstructuraPdd(@PathVariable("id") Long pdd) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener todos los pdd nivel atributo por identificador del nivel
     *
     * @param idNivel Long que contiene el identificador del nivel
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-todos-pdd-nivel-atributo-por-id-nivel/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosPddNivelAtributoPorIdNivelEstructuraPdd(@PathVariable("id") Long idNivel) {

        PddNivelAtributoDTO dto = new PddNivelAtributoDTO();
        dto.setIdPddNivel(idNivel);
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(dto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, dto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener pdd nivel atributo nivel uno y dos
     * por identificador del proyecto estrategico
     *
     * @param idProyEstrategico Long que contiene el idemtificador correspondiente
     * @return objeto pddNivelAtributoAuxiliarDTO con la información correspondiente
     */
    @GetMapping("/obtener-pdd-nivel-atributo-nivel-uno-y-dos-por-id-proyecto-estrategicoa/{id}")
    @ResponseBody
    public PddNivelAtributoAuxiliarDTO obtenerPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(
            @PathVariable("id") Long idProyEstrategico) {

        return pddNivelAtributoAuxiliarDTO
                .get("/ipformulacion/obtener_pddnivelatributo_nivel_uno_y_dos_por_idproyectoestrategico/"
                        + idProyEstrategico, new ParameterizedTypeReference<PddNivelAtributoAuxiliarDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar asociacion estructura pdd meta resultado
     *
     * @param pddMetaResultadoDTO objeto PddMetaResultadoDTO
     * @param redirectAttributes  objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddMetaResultadoDTORest con la información correspondiente
     */
    @PostMapping("/editarAsociacionEstructuraPddMetaResultado")
    @ResponseBody
    public PddMetaResultadoDTO modificarAsociacionEstructuraPddMetaResultado(PddMetaResultadoDTO pddMetaResultadoDTO,
                                                                             RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        PddMetaResultadoDTO pddMetaResultadoDTOConsulta = pddMetaResultadoDTORest.get(
                "/ipformulacion/consultar_meta_resultado_por_id/" + pddMetaResultadoDTO.getIdMetaResultado(),
                new ParameterizedTypeReference<PddMetaResultadoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        pddMetaResultadoDTOConsulta.setIdProyEstrategico(pddMetaResultadoDTO.getIdProyEstrategico());

        pddMetaResultadoDTORest.agregarUsuario(usuarioSesion);
        return pddMetaResultadoDTORest.put(pddMetaResultadoDTOConsulta,
                PddMetaResultadoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO_CAPITULO8,
                NHSPDDConstantes.TIPO_CORE);
    }

    // Cuarta Pestaña

    /**
     * Implementación del metodo para obtener tabla estructura plan desarrollo por entidad
     *
     * @param idEntidad        Long que contiene el identificador de la entidad
     * @param idPlanDesarrollo Long que contiene el identificador de plan de desarrollo
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-tabla-estructura-plan-desarrollo-por-entidad-pestanaCuatro/{id}/{idPlanDesarrollo}")
    @ResponseBody
    public GenericoDTO obtenerTablaEstructuraPlanDeDesarrolloPorEntidad(@PathVariable("id") String idEntidad,
                                                                        @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo) {

        String parametro = "";
        PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
        if (!idEntidad.equals("null")) {
            pddMpEntidadDTO.setCodigoEntidad(idEntidad);
        }
        pddMpEntidadDTO.setIdPlanDesarrollo(idPlanDesarrollo);

        try {
            parametro = mapper.writeValueAsString(pddMpEntidadDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            pddMpEntidadDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDMPENTIDAD_CON_ESTRUCTURA_PLAN_DE_DESARROLLO_POR_CODIGOENTIDAD,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener sectores
     *
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-sectores-estructura-pdd-pestana-cuatro")
    @ResponseBody
    public GenericoDTO obtenerSectores() {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener entidades por sectores
     *
     * @param codigoSector String que contiene el codigo sector
     * @return objeto enti con la informacuón correspondiente
     */
    @GetMapping("/obtener-entidades-por-sectores-estructura-pdd-pestana-cuatro/{id}")
    @ResponseBody
    public List<EntidadSeguridadDTO> obtenerEntidadesPorSectores(@PathVariable("id") String codigoSector) {

        RespuestaApiDTO<EntidadSeguridadDTO> enti = entidadRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR + codigoSector,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);
        return enti.getObjetos();
    }

    /**
     * Implementación del metodo para validar consistencia integral informacion pestana cuatro
     *
     * @param idPlanDesarrollo Long que contiene el identificador correspondiente
     * @return objeto listaFinal con la información correspondiente
     */
    @GetMapping("/validar-consistencia-integral-informacion-pestana-cuatro/{id}")
    @ResponseBody
    public List<PddMpEntidadDTO> validarConsistenciaIntegralInformacionPestanaCuatro(
            @PathVariable("id") Long idPlanDesarrollo) {

        GenericoDTO techosHacienda = listaGenerico.get(
                "/ipformulacion/consultar_pdd_techo_hacienda/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        TypeReference<List<PddTechoHaciendaDTO>> typePddTechoHaciendaDTO = new TypeReference<List<PddTechoHaciendaDTO>>() {
        };
        List<PddTechoHaciendaDTO> listatypePddTechcoHaciendaDTO = mapper.convertValue(techosHacienda.getLstObjectsDTO(),
                typePddTechoHaciendaDTO);

        GenericoDTO sValidacion = listaGenerico.get(
                "/ipformulacion/consultar_pdd_todos_mp_entidad_por_id_plan_desarrollo/" + idPlanDesarrollo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        TypeReference<List<PddMpEntidadDTO>> typePddMetaProductoDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };
        List<PddMpEntidadDTO> listatypePddMetaProductoDTO = mapper.convertValue(sValidacion.getLstObjectsDTO(),
                typePddMetaProductoDTO);

        List<PddMpEntidadDTO> listaFinal = new ArrayList<>();

        // Aqui se tienen 3 listas, listaTechoHacienda, listaPddMetaProducto y una lista
        // final

        PddMpEntidadDTO aux;

        // Se maneja el DTO PddMpEntidadDTO para manejar la información

        // Agrego toda la información de techos hacienda en el DTO
        for (int i = 0; i < listatypePddTechcoHaciendaDTO.size(); i++) {
            aux = new PddMpEntidadDTO();
            aux.setCodigoEntidad(listatypePddTechcoHaciendaDTO.get(i).getCodigoEntidad());

            aux.setVigenciaMpEntAnualiza1(listatypePddTechcoHaciendaDTO.get(i).getVigencia());

            if (listatypePddTechcoHaciendaDTO.get(i).getVigencia5() != null)
                aux.setVigenciaMpEntAnualiza2(listatypePddTechcoHaciendaDTO.get(i).getVigencia5());
            else if (listatypePddTechcoHaciendaDTO.get(i).getVigencia4() != null)
                aux.setVigenciaMpEntAnualiza2(listatypePddTechcoHaciendaDTO.get(i).getVigencia4());
            else if (listatypePddTechcoHaciendaDTO.get(i).getVigencia3() != null)
                aux.setVigenciaMpEntAnualiza2(listatypePddTechcoHaciendaDTO.get(i).getVigencia3());
            else if (listatypePddTechcoHaciendaDTO.get(i).getVigencia2() != null)
                aux.setVigenciaMpEntAnualiza2(listatypePddTechcoHaciendaDTO.get(i).getVigencia2());
            else if (listatypePddTechcoHaciendaDTO.get(i).getVigencia1() != null)
                aux.setVigenciaMpEntAnualiza2(listatypePddTechcoHaciendaDTO.get(i).getVigencia1());
            else
                aux.setVigenciaMpEntAnualiza2(listatypePddTechcoHaciendaDTO.get(i).getVigencia());

            aux.setNombreEntidad(listatypePddTechcoHaciendaDTO.get(i).getNombreEntidad());
            aux.setValorMpEntAnualiza1(new BigDecimal("0"));
            aux.setValorMpEntAnualiza2(new BigDecimal(listatypePddTechcoHaciendaDTO.get(i).getStrTotal()));
            listaFinal.add(aux);
        }

        boolean aux2;
        // Sumo todos los totales
        for (PddMpEntidadDTO pddMpEntidadDTO : listatypePddMetaProductoDTO) {
            aux2 = false;
            // Agrego información al DTO
            for (PddMpEntidadDTO mpEntidadDTO : listaFinal) {
                if (pddMpEntidadDTO.getCodigoEntidad()
                        .equals(mpEntidadDTO.getCodigoEntidad())) {
                    aux2 = true;
                    if (pddMpEntidadDTO.getTotalAnualizacion() != null)
                        mpEntidadDTO.setValorMpEntAnualiza1(mpEntidadDTO.getValorMpEntAnualiza1()
                                .add(pddMpEntidadDTO.getTotalAnualizacion()));
                }
            }

            if (!aux2) {
                aux = new PddMpEntidadDTO();
                aux.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                aux.setNombreEntidad(pddMpEntidadDTO.getNombreEntidad());
                aux.setVigenciaMpEntAnualiza1(pddMpEntidadDTO.getVigenciaMpEntAnualiza1());
                aux.setTotalAnualizacion(pddMpEntidadDTO.getTotalAnualizacion());
                if (pddMpEntidadDTO.getTotalAnualizacion() != null)
                    aux.setValorMpEntAnualiza1(pddMpEntidadDTO.getTotalAnualizacion());
                else
                    aux.setValorMpEntAnualiza1(new BigDecimal("0"));
                aux.setValorMpEntAnualiza2(new BigDecimal("0"));
                listaFinal.add(aux);
            }

        }

        for (int i = 0; i < listaFinal.size(); i++) {
            listaFinal.get(i).setValorMpEntAnualiza3(
                    listaFinal.get(i).getValorMpEntAnualiza1().subtract(listaFinal.get(i).getValorMpEntAnualiza2()));
        }

        return listaFinal;
    }

    /**
     * Implementación del metodo para obtener pot por su identificador
     *
     * @param idPot Long que contiene el identificador del pot
     * @return objeto potRest con la información correspondiente
     */
    @GetMapping("/obtenerPot/{id}")
    @ResponseBody
    public PotDTO obtenerPotPorId(@PathVariable("id") Long idPot) {
        return potRest.get("/ippot/obtener_por_id/" + idPot, new ParameterizedTypeReference<PotDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener ruta pot por su identificador
     *
     * @param idNivelPot Long que contiene el odentificador correspondiente
     * @return objeto potRest con la información correspondiente
     */
    @GetMapping("/obtenerRutaPot/{id}")
    @ResponseBody
    public PotDTO obtenerRutaPotObra(@PathVariable("id") Long idNivelPot) {
        return potRest.get("/ippot/obtener_ruta_arbol_pot/" + idNivelPot, new ParameterizedTypeReference<PotDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar tab uno (1)
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return objeto respuestaRes con la información correspondiente
     */
    @GetMapping("/validarTab1/{id}")
    @ResponseBody
    public RespuestaDTO validarTabPdd(@PathVariable("id") Long idProblematica) {
        return respuestaRes.get("/ipformulacion/validacion_de_mr_pdd_cap_8/" + idProblematica,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar tab tres (3)
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return objeto respuestaRes con la información correspondiente
     */
    @GetMapping("/validarTab3/{id}")
    @ResponseBody
    public RespuestaDTO validarTabPot(@PathVariable("id") Long idProblematica) {
        return respuestaRes.get("/ipformulacion/validacion_de_mp_entidad_cap_8/" + idProblematica,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar tab dos (2)
     *
     * @param idProblematica Long que contiene el identificador de la problematica
     * @return objeto respuestaRes con la información correspondiente
     */
    @GetMapping("/validarTab2/{id}")
    @ResponseBody
    public RespuestaDTO validarTabMp(@PathVariable("id") Long idProblematica) {
        return respuestaRes.get("/ipformulacion/validacion_de_mp_cap_8/" + idProblematica,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener regla por identificador del argumento
     *
     * @param id Long que contiene el identificador del argumento
     * @return objeto reglaNegocioRes con la información correspondiente
     */
    @GetMapping("/obtenerReglaPorIdArgumento/{idArgumento}")
    @ResponseBody
    public ReglaNegocioLsDTO obtenerReglaPorIdArgumento(@PathVariable("idArgumento") Long id) {
        return reglaNegocioRes.get("/administracion_lista_simple/obtener_regla_negocio_ls_valor/" + id,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar proyecto formulacion estructura pdd
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/proyectoformulacionestructurapddcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
