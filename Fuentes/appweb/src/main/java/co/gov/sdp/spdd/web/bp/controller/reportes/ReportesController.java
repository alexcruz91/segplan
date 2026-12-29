package co.gov.sdp.spdd.web.bp.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.report.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite controlar las peticiones que se necesiten para los reportes
 * @author Bryan Muñoz
 * @version 1.0 14/04/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReportesController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    MetodosRest<RespuestaReporteDTO> respuestaResporteRest;

    @Autowired
    MetodosRest<ArrayList<IniciativaCiudadanaDTO>> iniciativa;
    @Autowired
    MetodosRest<ArrayList<FichaEbiBuscarDto>> fichaebi;

    @Autowired
    MetodosRest<ArrayList<Localidad>> localidad;
    @Autowired
    MetodosRest<ArrayList<ProyectoInversionDto>> proyectos;
    @Autowired
    MetodosRest<ArrayList<Nivel1Dto>> nivel1;
    @Autowired
    MetodosRest<ArrayList<Nivel2Dto>> nivel2;
    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioLsRest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    /**
     * Implementación del metodo para consultar proyecto especifico
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param entidad           String que contiene la entidad
     * @param rolDetalle        lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return ruta bp/reporte/reporte-proyecto-especifico
     */
    @GetMapping("/reporte-proyecto-especifico")
    public String consultarProyectoEspecifico(Model model, @ModelAttribute("usuarioSesion") String usuarioSesion,
                                              @ModelAttribute("codigoEntidadUsuario") String entidad,
                                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        int esAdmin = 0;
        int esProfesional = 0;
        for (int i = 0; i < rolDetalle.size(); i++) {
            if (rolDetalle.get(i).getAuthority().contains(rolProfesional)) {
                esProfesional = 1;

            } else if (rolDetalle.get(i).getAuthority().contains(rolAdminAfs)) {
                esAdmin = 1;
            }
        }

        GenericoDTO listaEntidades;
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

        if (esProfesional == 1 || esAdmin == 1) {

            listaEntidades = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {

            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(usuario);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                    NHSPDDConstantes.TIPO_CORE);


        }
        model.addAttribute("entidades", listaEntidades.getLstObjectsDTO());

        return "bp/reporte/reporte-proyecto-especifico";
    }

    /**
     * Implementación del metodo para consultar proyectos de inversion por entidad
     *
     * @param codigoEntidad String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param rolDetalle Lista de roles del usuario logueado
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarProyectosInversionReportesEntidad/{codigoEnti}")
    @ResponseBody
    public GenericoDTO consultarProyectosPorEntidad(
            @PathVariable("codigoEnti") String codigoEntidad,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        ReglaNegocioLsDTO estadoInscrito = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO estadoRegistrado = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        BpProyectoInversionDTO proyectoInv = new BpProyectoInversionDTO();
        boolean esOperador = rolDetalle.stream().anyMatch(k->k.getAuthority().contains(rolOperador));
        proyectoInv.setEsOperador(esOperador);

        proyectoInv.setTipoOrden("DESC");
        proyectoInv.setColumnaOrdenar("version");
        proyectoInv.setEntidadesConcatenadas(codigoEntidad);
        proyectoInv.setIdLsEstadoConcatenado(String.format(NHSPDDConstantes.STRING_FORMAT_DSD, estadoInscrito.getValor(),
                NHSPDDConstantes.CARACTER_PUNTOYCOMA, estadoRegistrado.getValor()));


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyectoInv);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                    proyectoInv.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ReportesController.class);
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar fichaEBI
     * @return redireción a la ruta reporte-consolidado-fichasEBI-bp
     */
    @GetMapping("/reporte-ficha-ebi")
    public String consultarFichaEBI() {
        return "redirect:/reporte-consolidado-fichasEBI-bp";
    }

    /**
     * Implementación del metodo para consultar proyecto registrado
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param entidad           String que contiene la entidad
     * @param rolDetalle        lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return ruta bp/reporte/reporte-proyecto-registrado
     */
    @GetMapping("/reporte-proyecto-registrado")
    public String consultarProyectoRegistrado(Model model, @ModelAttribute("usuarioSesion") String usuarioSesion,
                                              @ModelAttribute("codigoEntidadUsuario") String entidad,
                                              @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {


        int esAdmin = 0;
        int esProfesional = 0;
        for (int i = 0; i < rolDetalle.size(); i++) {
            if (rolDetalle.get(i).getAuthority().contains(rolProfesional)) {
                esProfesional = 1;

            } else if (rolDetalle.get(i).getAuthority().contains(rolAdminAfs)) {
                esAdmin = 1;
            }
        }

        GenericoDTO listaEntidades;
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);

        if (esProfesional == 1 || esAdmin == 1) {

            listaEntidades = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS,
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {

            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(usuario);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                    NHSPDDConstantes.TIPO_CORE);


        }
        ArrayList<ReglaNegocioLsDTO> listaEstados = new ArrayList<>();

        ReglaNegocioLsDTO estadoRegistrado = reglaNegocioLsRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {},
                NHSPDDConstantes.TIPO_CORE);
        listaEstados.add(estadoRegistrado);
        ReglaNegocioLsDTO estadoInscrito = reglaNegocioLsRest.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {},
                NHSPDDConstantes.TIPO_CORE);
        listaEstados.add(estadoInscrito);


        GenericoDTO sectoresAL = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        model.addAttribute("sectoresAL", sectoresAL.getLstObjectsDTO());
        model.addAttribute("estadosPI", listaEstados);
        model.addAttribute("entidades", listaEntidades.getLstObjectsDTO());
        return "bp/reporte/reporte-proyecto-registrado";
    }

    /**
     * Implementación del metodo para consultar iniciativas ciudadanas
     * @param model     modelo necesario para la consulta
     * @return ruta bp/reporte/reporte-iniciativas-ciudadanas
     */
    @GetMapping("/reporte-iniciativas-ciudadanas")
    public String consultarIniciativasCiudadanas(Model model) {

        GenericoDTO pddTodos = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_PDD_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("pddTodos", pddTodos.getLstObjectsDTO());
        return "bp/reporte/reporte-iniciativas-ciudadanas";
    }

    /**
     * Implementación del metodo para generar reporte por identificador de la iniciativa ciudadana
     * @param idIniciativa      Long que contiene el identificador de la iniciativa ciudadana
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/obtener_reporte_iniciativa_ciudadana/{idIniciativa}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteIniciativaCiudadana(@PathVariable("idIniciativa") Long idIniciativa) {
        return respuestaResporteRest.get("/bpreporte/obtener_reporte_iniciativa_ciudadana/" + idIniciativa,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener reportes de estado proyectos
     * @param nombreReporte     String que contiene la información del nombre del reporte
     * @param idSector          String que contiene la información del sector
     * @param idEntidad         String que contiene la información de la entidad
     * @param idEstado          Long que contiene el identificador del estado
     * @param idNivel1          Long que contiene el identificador del nivel uno
     * @param idNivel2          Long que contiene el identificador del nivel dos
     * @param idEmpresa         Long que contiene el identificador de la empresa
     * @return objeto respuestaResporteRest con la información correspondiente
     */
    @GetMapping("/obtener_reportes-estado-proyectos/{nombreReporte}/{idSector}/{idEntidad}/{idEstado}/{idNivel1}/{idNivel2}/{idEmpresa}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteIniciativaCiudadana(@PathVariable("nombreReporte") String nombreReporte,
                                                                 @PathVariable("idSector") String idSector,
                                                                 @PathVariable("idEntidad") String idEntidad,
                                                                 @PathVariable("idEstado") Long idEstado,
                                                                 @PathVariable("idNivel1") Long idNivel1,
                                                                 @PathVariable("idNivel2") Long idNivel2,
                                                                 @PathVariable("idEmpresa") Long idEmpresa) {
        return respuestaResporteRest.get("/bpreporte/obtener_reportes-estado-proyectos/" + nombreReporte + "/" + idSector + "/" + idEntidad + "/" + idEstado + "/" + idNivel1 + "/" + idNivel2 + "/" + idEmpresa,
                new ParameterizedTypeReference<RespuestaReporteDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para buscar reporte de iniciativa ciudadana
     * @param idLocalidad           Long que contiene el identificador de la localidad
     * @param idOrigen              Long que contiene el identificador del origen
     * @param idPlanDesarrollo      Long que contiene el identificador del plan de desarrollo
     * @param idSector              Long que contiene el identificador del sector
     * @param idLineaInversion      Long que contiene el identificador de la línea de inversión
     * @param idViabilidad          Long que contiene el identificador de la viabilidad
     * @return objeto iniciativa con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_iniciativa_ciudadana_buscar/{idLocalidad}/{idOrigen}/{idPlanDesarrollo}/{idSector}/{idLineaInversion}/{idViabilidad}")
    @ResponseBody
    public List<IniciativaCiudadanaDTO> buscarIniciativaCiudadana(@PathVariable("idLocalidad") Long idLocalidad,
                                                                  @PathVariable("idOrigen") Long idOrigen,
                                                                  @PathVariable("idPlanDesarrollo") Long idPlanDesarrollo,
                                                                  @PathVariable("idSector") Long idSector,
                                                                  @PathVariable("idLineaInversion") Long idLineaInversion,
                                                                  @PathVariable("idViabilidad") Long idViabilidad) {
        return iniciativa.get("/bpreporte/core_controller_bpreporte_reporte_iniciativa_ciudadana_buscar/" + idLocalidad + "/" + idOrigen + "/" + idPlanDesarrollo + "/" + idSector + "/" + idLineaInversion + "/" + idViabilidad,
                new ParameterizedTypeReference<ArrayList<IniciativaCiudadanaDTO>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de fichaEbi a buscar
     * @param response          HTTP para conexión a jasperserver
     * @param idSector          String que contiene la informaciín del sector
     * @param idEntidad         Long que contiene el identificador de la entidad
     * @param idEstado          Long que contiene el identificador del estado
     * @param idProyecto        Long que contiene el identificador del ṕroyecto
     * @param idPlan            Long que contiene el identificador del plan
     * @param idNivel1          Long que contiene el identificador del nivel uno
     * @param idNivel2          Long que contiene el identificador del nivel dos
     * @param palabraClave      String que contiene la palabra clave
     * @param check1            Long que contiene el identificador del chech uno
     * @param check2            Long que contiene el identificador del chech dos
     * @param check3            Long que contiene el identificador del chech tres
     * @param check4            Long que contiene el identificador del chech cuatro
     * @return objeto fichaebi con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_ficha_ebi_buscar/{idSector}/{idEntidad}/{idEstado}/{idProyecto}/{idPlan}/{idNivel1}/{idNivel2}/{palabraClave}/{check1}/{check2}/{check3}/{check4}")
    @ResponseBody
    public List<FichaEbiBuscarDto> reporteFichaEbiBuscar(HttpServletResponse response,
                                                         @PathVariable("idSector") String idSector,
                                                         @PathVariable("idEntidad") Long idEntidad,
                                                         @PathVariable("idEstado") Long idEstado,
                                                         @PathVariable("idProyecto") Long idProyecto,
                                                         @PathVariable("idPlan") Long idPlan,
                                                         @PathVariable("idNivel1") Long idNivel1,
                                                         @PathVariable("idNivel2") Long idNivel2,
                                                         @PathVariable("palabraClave") String palabraClave,
                                                         @PathVariable("check1") Long check1,
                                                         @PathVariable("check2") Long check2,
                                                         @PathVariable("check3") Long check3,
                                                         @PathVariable("check4") Long check4
    ) {
        return fichaebi.get("/bpreporte/core_controller_bpreporte_reporte_ficha_ebi_buscar/" + idSector + "/" + idEntidad + "/" + idEstado + "/" + idProyecto + "/" + idPlan + "/" + idNivel1 + "/" + idNivel2 + "/" + palabraClave + "/" + check1 + "/" + check2 + "/" + check3 + "/" + check4,
                new ParameterizedTypeReference<ArrayList<FichaEbiBuscarDto>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar cargar localidad
     * @param response      HTTP para conexión a jasperserver
     * @return objeto localidad con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_cargar_localidad")
    @ResponseBody
    public List<Localidad> reporteFichaEbiBuscar(HttpServletResponse response) {
        return localidad.get("/bpreporte/core_controller_bpreporte_reporte_cargar_localidad",
                new ParameterizedTypeReference<ArrayList<Localidad>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de estado del proyecto a buscar
     * @param response      HTTP para conexión a jasperserver
     * @param idSector      String que contiene el sector
     * @param idEntidad     String que contiene la entidad
     * @param idEstado      Long que contiene el identificador del estado
     * @param idNivel1      Long que contiene el identificador del nivel uno
     * @param idNivel2      Long que contiene el identificador del nivel dos
     * @param empresa       Long que contiene el identificador de la empresa
     * @return objeto proyectos con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_estado_proyecto_buscar/{idSector}/{idEntidad}/{idEstado}/{idNivel1}/{idNivel2}/{empresa}")
    @ResponseBody
    public List<ProyectoInversionDto> reporteEstadoProyectoBuscar(HttpServletResponse response,
                                                                  @PathVariable("idSector") String idSector,
                                                                  @PathVariable("idEntidad") String idEntidad,
                                                                  @PathVariable("idEstado") Long idEstado,
                                                                  @PathVariable("idNivel1") Long idNivel1,
                                                                  @PathVariable("idNivel2") Long idNivel2,
                                                                  @PathVariable("empresa") Long empresa
    ) {
        return proyectos.get("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_buscar/" + idSector + "/" + idEntidad + "/" + idEstado + "/" + idNivel1 + "/" + idNivel2 + "/" + empresa,
                new ParameterizedTypeReference<ArrayList<ProyectoInversionDto>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de estado del proyecto Nivel1
     * @param response      HTTP para conexión a jasperserver
     * @return objeto nivel1 con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_estado_proyecto_nivel_1")
    @ResponseBody
    public List<Nivel1Dto> reporteEstadoProyectoNivel1(HttpServletResponse response
    ) {
        return nivel1.get("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_nivel_1",
                new ParameterizedTypeReference<ArrayList<Nivel1Dto>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de estado del proyecto Nivel1 por identificador idPdd
     * @param response      HTTP para conexión a jasperserver
     * @param idPdd         Long que contiene el identificador idPdd
     * @return objeto nivel1 con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_estado_proyecto_nivel_1_pdd/{idPdd}")
    @ResponseBody
    public List<Nivel1Dto> reporteEstadoProyectoNivel1(HttpServletResponse response, @PathVariable("idPdd") Long idPdd
    ) {
        return nivel1.get("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_nivel_1_pdd/" + idPdd,
                new ParameterizedTypeReference<ArrayList<Nivel1Dto>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para generar reporte de estado del proyecto Nivel2
     * @param response      HTTP para conexión a jasperserver
     * @param idNivel2      Long que contiene el identificador del nivel dos
     * @return objeto nivel2 con la información correspondiente
     */
    @GetMapping("/core_controller_bpreporte_reporte_estado_proyecto_nivel_2/{idNivel2}")
    @ResponseBody
    public List<Nivel2Dto> reporteEstadoProyectoNivel2(HttpServletResponse response, @PathVariable("idNivel2") Long idNivel2
    ) {
        return nivel2.get("/bpreporte/core_controller_bpreporte_reporte_estado_proyecto_nivel_2/" + idNivel2,
                new ParameterizedTypeReference<ArrayList<Nivel2Dto>>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reportes
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/reportescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }


}
