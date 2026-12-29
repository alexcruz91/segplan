package co.gov.sdp.spdd.web.ip.controller.reportes;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para los reportes ip
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/08/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReportesIpController {

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenericoRepo;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<RespuestaReporteDTO> respuestaReporteRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> respuestaPlanificacion;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioLsRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${REPORTE_ESTRUCTURA_PDD_POLITICA_PUBLICA}")
    public String reporteEstructuraPddPoliticas;

    @Value("${REPORTE_ESTRUCTURA_PDL}")
    public String reporteEstructuraPdl;

    @Value("${REPORTE_ESTRUCTURA_PDL_CSV}")
    public String reporteEstructuraPdlCSV;

    @Value("${REPORTE_20_11}")
    public String reporte20_11;

    @Value("${REPORTE_20_12}")
    public String reporte20_12;

    @Value("${REPORTE_20_12_CSV}")
    public String reporte20_12_CSV;

    @Value("${REPORTE_20_1_CSV}")
    public String reporte20_1_CSV;

    @Value("${REPORTE_20_1}")
    public String reporte20_1;

    @Value("${REPORTE_20_01F}")
    public String reporte20_01F;

    @Value("${REPORTE_20_02F}")
    public String reporte20_02F;

    @Value("${REPORTE_20_03F}")
    public String reporte20_03F;

    @Value("${REPORTE_20_03F_CSV}")
    public String reporte20_03F_CSV;

    @Value("${REPORTE_20_07}")
    public String reporte20_07;

    @Value("${REPORTE_20_07_CSV}")
    public String reporte20_07_CSV;

    @Value("${REPORTE_20_13}")
    public String reporte20_13;

    @Value("${REPORTE_20_13_CSV}")
    public String reporte20_13_CSV;

    @Value("${REPORTE_20_03}")
    public String reporte20_03;

    @Value("${REPORTE_20_03_CSV}")
    public String reporte20_03_CSV;

    @Value("${REPORTE_20_04}")
    public String reporte20_04;

    @Value("${REPORTE_20_04_CSV}")
    public String reporte20_04_CSV;

    @Value("${REPORTE_20_09}")
    public String reporte20_09;

    @Value("${REPORTE_20_14}")
    public String reporte20_14;

    @Value("${REPORTE_20_15}")
    public String reporte20_15;

    @Value("${REPORTE_20_17}")
    public String reporte20_17;

    @Value("${REPORTE_20_16}")
    public String reporte20_16;

    @Value("${REPORTE_20_19}")
    public String reporte20_19;

    @Value("${REPORTE_20_19_CSV}")
    public String reporte20_19_CSV;

    @Value("${REPORTE_20_21}")
    public String reporte20_21;

    @Value("${REPORTE_20_22}")
    public String reporte20_22;

    @Value("${REPORTE_20_23}")
    public String reporte20_23;

    @Value("${REPORTE_20_24}")
    public String reporte20_24;

    @Value("${REPORTE_20_25}")
    public String reporte20_25;

    @Value("${REPORTE_20_26}")
    public String reporte20_26;

    @Value("${REPORTE_20_20}")
    public String reporte20_20;

    @Value("${REPORTE_20_18}")
    public String reporte20_18;

    @Value("${REPORTE_20_08}")
    public String reporte20_08;

    @Value("${jasper.server.username}")
    private String usernameJasperServer;

    @Value("${jasper.server.password}")
    private String passwordJasperServer;

    @Value("${jasper.server.url}")
    private String urlJasperServer;

    //Nuevos reportes IP
    @Value("${IP_Repo_20.26_PDD}")
    public String reporte20_26_PDD;

    @Value("${IP_Repo_20.26_EJE}")
    public String reporte20_26_EJE;

    @Value("${IP_Repo_20.26_PROGRAMA}")
    public String reporte20_26_PROGRAMA;

    @Value("${IP_Repo_20.26_PROYECTO}")
    public String reporte20_26_PROYECTO;

    @Value("${IP_Repo_20.26_META_RESULTADO}")
    public String reporte20_26_META_RESULTADO;

    @Value("${IP_Repo_20.26_META_PRODUCTO}")
    public String reporte20_26_META_PRODUCTO;

    // Reportes IP CSV
    @Value("${IP_Repo_20.26_PDD_CSV}")
    public String reporte20_26_PDD_CSV;

    @Value("${IP_Repo_20.26_EJE_CSV}")
    public String reporte20_26_EJE_CSV;

    @Value("${IP_Repo_20.26_PROGRAMA_CSV}")
    public String reporte20_26_PROGRAMA_CSV;

    @Value("${IP_Repo_20.26_PROYECTO_CSV}")
    public String reporte20_26_PROYECTO_CSV;

    @Value("${IP_Repo_20.26_META_RESULTADO_CSV}")
    public String reporte20_26_META_RESULTADO_CSV;

    @Value("${IP_Repo_20.26_META_PRODUCTO_CSV}")
    public String reporte20_26_META_PRODUCTO_CSV;

    //Reportes 20.14 IP
    @Value("${IP_Repo_20.14_PDL}")
    public String reporte20_14_PDL;

    @Value("${IP_Repo_20.14_PDL_CSV}")
    public String reporte20_14_CSV_PDL;

    //Reportes 20.16

    @Value("${IP_Repo_20.16.1}")
    public String reporte20_16_1;

    @Value("${IP_Repo_20.16.2}")
    public String reporte20_16_2;

    @Value("${IP_Repo_20.16.3}")
    public String reporte20_16_3;

    @Value("${IP_Repo_20.16.8}")
    public String reporte20_16_8;
    @Value("${IP_Repo_20.16.9}")
    public String reporte20_16_9;

    @Value("${IP_Repo_20.16.10}")
    public String reporte20_16_10;

    @Value("${IP_Repo_20.16.11}")
    public String reporte20_16_11;

    //Reportes 20.16_CSV
    @Value("${IP_Repo_20.16.1_CSV}")
    public String reporte20_16_1_CSV;

    @Value("${IP_Repo_20.16.2_CSV}")
    public String reporte20_16_2_CSV;

    @Value("${IP_Repo_20.16.3_CSV}")
    public String reporte20_16_3_CSV;

    @Value("${IP_Repo_20.16.8_CSV}")
    public String reporte20_16_8_CSV;

    @Value("${IP_Repo_20.16.9_CSV}")
    public String reporte20_16_9_CSV;

    @Value("${IP_Repo_20.16.10_CSV}")
    public String reporte20_16_10_CSV;

    @Value("${IP_Repo_20.16.11_CSV}")
    public String reporte20_16_11_CSV;

    //20.22
    @Value("${IP_Repo_20.22_HIS}")
    public String reporte20_22_HIS;

    @Value("${IP_Repo_20.22}")
    public String reporte20_22_ACT;

    @Value("${IP_Repo_20.22_HIS_CSV}")
    public String reporte20_22_HIS_CSV;

    @Value("${IP_Repo_20.22_CSV}")
    public String reporte20_22_CSV;

    //Transversal
    @Value("${IP_TRANS_Repo_20.21}")
    public String reporteTrans20_21;

    @Value("${IP_TRANS_Repo_20.21_CSV}")
    public String reporteTrans20_21_CSV;
    private static final String CONST_URL_REPORT = "--URL Reporte --";

    /**
     * Implementación del metodo para reportes estructura plan desarrollo
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/estructura_plan_desarrollo
     */
    @GetMapping("/reportes_estructura_plan_desarrollo")
    public String estructuraPlanDesarrollo(Model model) {
        return "reportes/ip/estructura_plan_desarrollo";
    }

    /**
     * Implementación del metodo para reportes estructura pot
     *
     * @param model                modelo necesario para la consulta
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la Seguridad de la consulta
     * @return ruta reportes/ip/estructura_pot
     */
    @GetMapping("/reportes_estructura_pot")
    public String estructurapot(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad) {
        listaGenerico.agregarToken(tokenSesionSeguridad);
        return "reportes/ip/estructura_pot";
    }

    /**
     * Implementación del metodo para reportes programa ejecucion pot
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/programa-ejecucion-pot
     */
    @GetMapping("/reportes-programa-ejecucion-pot")
    public String programaEjecucionPot(Model model) {
        return "reportes/ip/programa-ejecucion-pot";
    }

    /**
     * Implementación del metodo para reportes politica publica
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/politica-publica
     */
    @GetMapping("/reportes-politica-publica")
    public String politicaPublica(Model model) {
        return "reportes/ip/politica-publica";

    }

    /**
     * Implementación del metodo para reportes avance indicadores meta resultado
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/avance-indicadores-meta-resultado
     */
    @GetMapping("/reportes-avance-indicadores-meta-resultado")
    public String avanceIndicadoresMetaResultado(Model model) {
        return "reportes/ip/avance-indicadores-meta-resultado";
    }

    /**
     * Implementación del metodo para reportes estructura plan desarrollo local
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/estructura-plan-desarrollo-local
     */
    @GetMapping("/reportes-estructura-plan-desarrollo-local")
    public String estructuraPlanDesarrolloLocal(Model model) {
        return "reportes/ip/estructura-plan-desarrollo-local";
    }

    /**
     * Implementación del metodo para reportes estructura pdd estructura pot
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/estructura-pdd-estructura-pot
     */
    @GetMapping("/reportes-estructura-pdd-estructura-pot")
    public String estructuraPddEstructuraPot(Model model) {
        return "reportes/ip/estructura-pdd-estructura-pot";
    }

    /**
     * Implementación del metodo para reportes metas plan de desarrollo local y sus indicadores
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/metas-plan-de-desarrollo-local-y-sus-indicadores
     */
    @GetMapping("/reportes-metas-plan-de-desarrollo-local-y-sus-indicadores")
    public String metasPlanDesarrolloLocalYSusIndicadores(Model model) {
        return "reportes/ip/metas-plan-de-desarrollo-local-y-sus-indicadores";
    }

    /**
     * Implementación del metodo para reportes ponderacion pdl
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/ponderacion-pdl
     */
    @GetMapping("/reportes-ponderacion-pdl")
    public String ponderacionPDL(Model model) {
        PdlDTO pdlDTO = new PdlDTO();
        pdlDTO.setPagina(0);
        pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdlDTO);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        GenericoDTO pdls = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pdls", pdls.getLstObjectsDTO());

        return "reportes/ip/ponderacion-pdl";
    }

    /**
     * Implementación del metodo para reportes ppi cuatro años por cada alcaldia local
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/ppi-cuatro-anios-por-cada-alcaldia-local
     */
    @GetMapping("/reportes-ppi-cuatro-anios-por-cada-alcaldia-local")
    public String ppiCuatroAniosPorCadaAlcaldiaLcoal(Model model) {
        PdlDTO pdlDTO = new PdlDTO();
        pdlDTO.setPagina(0);
        pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdlDTO);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        GenericoDTO pdls = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pdls", pdls.getLstObjectsDTO());

        return "reportes/ip/ppi-cuatro-anios-por-cada-alcaldia-local";
    }

    /**
     * Implementación del metodo para reportes resultados recurso global
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/resultados-recurso-global
     */
    @GetMapping("/reportes-resultados-recurso-global")
    public String resultadosRecursosGlobal(Model model) {
        return "reportes/ip/resultados-recurso-global";
    }

    /**
     * Implementación del metodo para reportes linea inversion por alcaldia local
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/linea-inversion-por-alcaldia-local
     */
    @GetMapping("/reportes-linea-inversion-por-alcaldia-local")
    public String lineaInversionPorAlcaldiaLocal(Model model) {
        return "reportes/ip/linea-inversion-por-alcaldia-local";
    }

    /**
     * Implementación del metodo para reportes indicador pmr por alcaldia local
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/indicador-pmr-por-alcaldia-local
     */
    @GetMapping("/reportes-indicador-pmr-por-alcaldia-local")
    public String indicadorPMR_PorAlcaldiaLocal(Model model) {
        return "reportes/ip/indicador-pmr-por-alcaldia-local";
    }

    /**
     * Implementación del metodo para reportes estructura del plan de desarrollo
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/estructura-del-plan-de-desarrollo
     */
    @GetMapping("/reportes-estructura-del-plan-de-desarrollo")
    public String estructuraDelPlanDeDesarrollo(Model model) {
        return "reportes/ip/estructura-del-plan-de-desarrollo";
    }

    /**
     * Implementación del metodo para reportes meta resultado producto plan de desarrollo y sus indicadores
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/meta-resultado-producto-plan-de-desarrollo-y-sus-indicadores
     */
    @GetMapping("/reportes-meta-resultado-producto-plan-de-desarrollo-y-sus-indicadores")
    public String metaResultadoProductoPlanDeDesarrolloYSusIndicadores(Model model) {
        return "reportes/ip/meta-resultado-producto-plan-de-desarrollo-y-sus-indicadores";
    }

    //20.18

    /**
     * Implementación del metodo para reportes ponderacion estructura plan de desarrollo
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/ponderacion-estructura-plan-de-desarrollo
     */
    @GetMapping("/reportes-ponderacion-estructura-plan-de-desarrollo")
    public String ponderacionEstructuraPlanDeDesarrollo(Model model) {
        GenericoDTO pdds = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_PDD_TODOS, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("pdds", pdds.getLstObjectsDTO());

        return "reportes/ip/ponderacion-estructura-plan-de-desarrollo";
    }

    /**
     * Implementación del metodo para reportes plan plurianual de inversiones
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/plan-plurianual-de-inversiones
     */
    @GetMapping("/reportes-plan-plurianual-de-inversiones")
    public String planPlurianualDeInversiones(Model model) {
        return "reportes/ip/plan-plurianual-de-inversiones";
    }

    /**
     * Implementación del metodo para reportes armonizacion presupuestal
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/armonizacion-presupuestal
     */
    @GetMapping("/reportes-armonizacion-presupuestal")
    public String armonizacionPresupuestal(Model model) {
        return "reportes/ip/armonizacion-presupuestal";
    }

    /**
     * Implementación del metodo para reportes resultado recursos sector
     *
     * @param model modelo necesario para la consulta
     * @return vista reportes/ip/resultado-recursos-por-sector.html
     */
    @GetMapping("/reportes-resultado-recursos-sector")
    public String resultadoRecursosPorSector(Model model) {
        GenericoDTO pddTodos = obtenerTodosPDD();
        GenericoDTO sectoresTodos = obtenerTodosSectores();

        model.addAttribute("sectoresTodos", sectoresTodos.getLstObjectsDTO());
        model.addAttribute("pddTodos", pddTodos.getLstObjectsDTO());
        return "reportes/ip/resultado-recursos-por-sector.html";

    }

    /**
     * Implementación del metodo para reportes temas transversales ip
     *
     * @return ruta reportes/ip/temas-transversales-reportes
     */
    @GetMapping("/reportes-temas-transversales-ip")
    public String resultadoTemasTransversalesEntidad() {
        return "reportes/ip/temas-transversales-reportes";

    }

    /**
     * Implementación del metodo para obtener todos pdd
     *
     * @return objeto listaGenerico con la información correspondiente
     */
    private GenericoDTO obtenerTodosPDD() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos sectores
     *
     * @return objeto listaGenerico con la información correspondiente
     */
    private GenericoDTO obtenerTodosSectores() {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ETAPAS_PROYECTO_INVERSION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para ponderacion estructura del plan de desarrollo por ent asociada a ind
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/ponderacion-estructura-del-plan-de-desarrollo-por-ent-asociada-a-ind
     */
    @GetMapping("/reportes-ponderacion-estructura-del-plan-de-desarrollo-por-ent-asociada-a-ind")
    public String ponderacionEstructuraDelPlanDeDesarrolloPorEntAsociadaAInd(Model model) {
        return "reportes/ip/ponderacion-estructura-del-plan-de-desarrollo-por-ent-asociada-a-ind";
    }

    /**
     * Implementación del metodo para reportes seguimiento programas
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/seguimiento-programas-reportes
     */
    @GetMapping("/reportes-seguimiento-programas")
    public String seguimientoProgramasReportes(Model model) {
        return "reportes/ip/seguimiento-programas-reportes";

    }

    /**
     * Implementación del metodo para reportes proyectos recursos srg
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/proyectos-recursos-sgr
     */
    @GetMapping("/reportes-proyectos-recursos-srg")
    public String proyectosRecursosSRG(Model model) {
        return "reportes/ip/proyectos-recursos-sgr";
    }

    /**
     * Implementación del metodo para reportes hoja vida indicadores pdd
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/hoja-vida-indicadores-pdd
     */
    @GetMapping("/reportes-hoja-vida-indicadores-pdd")
    public String hojaVidaIndicadoresPDD(Model model) {
        return "reportes/ip/hoja-vida-indicadores-pdd";

    }

    /**
     * Implementación del metodo para reportes informes avance pdl
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/informes-avance-pdl
     */
    @GetMapping("/reportes-informes-avance-pdl")
    public String informesDeAvancePDL(Model model) {
        return "reportes/ip/informes-avance-pdl";
    }

    /**
     * Implementación del metodo para reportes informes avance pdd
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/informes-avance-plan-desarrollo
     */
    @GetMapping("/reportes-informes-avance-pdd")
    public String informesDeAvancePDD(Model model) {
        return "reportes/ip/informes-avance-plan-desarrollo";

    }

    /**
     * Implementación del metodo para reportes resultado recursos por sector y nivel
     *
     * @param model modelo necesario para la consulta
     * @return ruta reportes/ip/resultados-recursos-por-sector-nivel
     */
    @GetMapping("/reportes-resultado-recursos-por-sector-y-nivel")
    public String informesResultadosRecursosSectorNivel(Model model) {
        return "reportes/ip/resultados-recursos-por-sector-nivel";

    }

    /* Rutas Reportes IP Fernando D Manjarrés P */

    /**
     * Implementación del metodo para politica publica
     *
     * @param model modelo necesario para la consulta
     * @return ruta ip/reporte/politica-publica
     */
    @GetMapping("/politica-publica")
    public String consultarReportePoliticaPublica(Model model) {
        return "ip/reporte/politica-publica";
    }

    /**
     * Implementación del metodo para estructura plan desarrollo local
     *
     * @return ruta ip/reporte/estructura-plan-desarrollo-local
     */
    @GetMapping("/estructura-plan-desarrollo-local")
    public String consultarEstructuraPDL() {
        return "ip/reporte/estructura-plan-desarrollo-local";
    }

    /**
     * Implementación del metodo para metas plan de desarrollo local y sus indicadores
     *
     * @return ruta ip/reporte/metas-plan-de-desarrollo-local-y-sus-indicadores
     */
    @GetMapping("/metas-plan-de-desarrollo-local-y-sus-indicadores")
    public String consultarVistaRepo20_11() {
        return "ip/reporte/metas-plan-de-desarrollo-local-y-sus-indicadores";
    }

    /**
     * Implementación del metodo para ponderacion pdl
     *
     * @return ruta ip/reporte/ponderacion-pdl
     */
    @GetMapping("/ponderacion-pdl")
    public String consultarVistaRepo20_12() {
        return "ip/reporte/ponderacion-pdl";
    }

    /**
     * Implementación del metodo para estructura plan desarrollo
     *
     * @return ruta ip/reporte/estructura_plan_desarrollo
     */
    @GetMapping("/estructura_plan_desarrollo")
    public String consultarVistaRepo20_1() {
        return "ip/reporte/estructura_plan_desarrollo";
    }

    /**
     * Implementación del metodo para resultados recurso global
     *
     * @return ruta ip/reporte/resultados_recurso_global
     */
    @GetMapping("/resultados_recurso_global")
    public String consultarVistaRepo20_1F() {
        return "ip/reporte/resultados_recurso_global";
    }

    /**
     * Implementación del metodo para resultados recurso sector nivel
     *
     * @return ruta ip/reporte/resultados_recurso_sector_nivel
     */
    @GetMapping("/resultados_recurso_sector_nivel")
    public String consultarVistaRepo20_2F() {
        return "ip/reporte/resultados_recurso_sector_nivel";
    }

    /**
     * Implementación del metodo para resultados recurso sector
     *
     * @return ruta ip/reporte/resultados_recurso_sector
     */
    @GetMapping("/resultados_recurso_sector")
    public String consultarVistaRepo20_3F() {
        return "ip/reporte/resultados_recurso_sector";
    }

    /**
     * Implementación del metodo para ppi cuatro (4) años alcaldia local
     *
     * @return ruta ip/reporte/ppi_4anos_alcaldia_local
     */
    @GetMapping("/ppi_4anos_alcaldia_local")
    public String consultarVistaRepo20_13() {
        return "ip/reporte/ppi_4anos_alcaldia_local";
    }

    /**
     * Implementación del metodo para linea inversion alcaldia local
     *
     * @return ruta ip/reporte/linea_inversion_alcaldia_local
     */
    @GetMapping("/linea_inversion_alcaldia_local")
    public String consultarVistaRepo20_14() {
        return "ip/reporte/linea_inversion_alcaldia_local";
    }

    /**
     * Implementación del metodo para indicador pmr alcaldia local
     *
     * @return ruta ip/reporte/indicador_pmr_alcaldia_local
     */
    @GetMapping("/indicador_pmr_alcaldia_local")
    public String consultarVistaRepo20_15() {
        return "ip/reporte/indicador_pmr_alcaldia_local";
    }

    /**
     * Implementación del metodo para metar producto pdd indicadores
     *
     * @return ruta ip/reporte/metar_producto_pdd_indicadores
     */
    @GetMapping("/metar_producto_pdd_indicadores")
    public String consultarVistaRepo20_17() {
        return "ip/reporte/metar_producto_pdd_indicadores";
    }

    /**
     * Implementación del metodo para amortizacion presupuestal
     *
     * @return ruta ip/reporte/amortizacion_presupuestal
     */
    @GetMapping("/amortizacion_presupuestal")
    public String consultarVistaRepo20_20() {
        return "ip/reporte/amortizacion_presupuestal";
    }

    /**
     * Implementación del metodo para estructura pdd estructura pot
     *
     * @return ruta ip/reporte/estructura_pdd_estructura_pot
     */
    @GetMapping("/estructura_pdd_estructura_pot")
    public String consultarVistaRepo20_07() {
        return "ip/reporte/estructura_pdd_estructura_pot";
    }

    /**
     * Implementación del metodo para estructura pot
     *
     * @return ruta ip/reporte/estructura_pot
     */
    @GetMapping("/estructura_pot")
    public String consultarVistaRepo20_03() {
        return "ip/reporte/estructura_pot";
    }

    /**
     * Implementación del metodo para programa ejecucion pot
     *
     * @return ruta ip/reporte/programa_ejecucion_pot
     */
    @GetMapping("/programa_ejecucion_pot")
    public String consultarVistaRepo20_04() {
        return "ip/reporte/programa_ejecucion_pot";
    }

    /**
     * Implementación del metodo para avance indicadores meta resultado
     *
     * @return ruta ip/reporte/avance_indicadores_meta_resultado
     */
    @GetMapping("/avance_indicadores_meta_resultado")
    public String consultarVistaRepo20_09() {
        return "ip/reporte/avance_indicadores_meta_resultado";
    }

    /**
     * Implementación del metodo para ponderacion estructura pdd
     *
     * @return ruta ip/reporte/ponderacion_estructura_pdd
     */
    @GetMapping("/ponderacion_estructura_pdd")
    public String consultarVistaRepo20_16() {
        return "ip/reporte/ponderacion_estructura_pdd";
    }

    /**
     * Implementación del metodo para plan plurianual inversiones
     *
     * @return ruta ip/reporte/plan_plurianual_inversiones
     */
    @GetMapping("/plan_plurianual_inversiones")
    public String consultarVistaRepo20_19() {
        return "ip/reporte/plan_plurianual_inversiones";
    }

    /**
     * Implementación del metodo para temas transversales
     *
     * @return ruta ip/reporte/temas_transversales
     */
    @GetMapping("/temas_transversales")
    public String consultarVistaRepo20_21() {
        return "ip/reporte/temas_transversales";
    }

    /**
     * Implementación del metodo para seguimiento programas
     *
     * @return ruta ip/reporte/seguimiento_programas
     */
    @GetMapping("/seguimiento_programas")
    public String consultarVistaRepo20_22() {
        return "ip/reporte/seguimiento_programas";
    }

    /**
     * Implementación del metodo para proyectos recursos sgr
     *
     * @return ruta ip/reporte/proyectos_recursos_sgr
     */
    @GetMapping("/proyectos_recursos_sgr")
    public String consultarVistaRepo20_23() {
        return "ip/reporte/proyectos_recursos_sgr";
    }

    /**
     * Implementación del metodo para hoja vida indicadores pdd
     *
     * @return ruta ip/reporte/hoja_vida_indicadores_pdd
     */
    @GetMapping("/hoja_vida_indicadores_pdd")
    public String consultarVistaRepo20_24() {
        return "ip/reporte/hoja_vida_indicadores_pdd";
    }

    /**
     * Implementación del metodo para informes avance pdl
     *
     * @return ruta ip/reporte/informes_avance_pdl
     */
    @GetMapping("/informes_avance_pdl")
    public String consultarVistaRepo20_25() {
        return "ip/reporte/informes_avance_pdl";
    }

    /**
     * Implementación del metodo para informes avance pdd
     *
     * @return ruta ip/reporte/informes_avance_pdd
     */
    @GetMapping("/informes_avance_pdd")
    public String consultarVistaRepo20_26() {
        return "ip/reporte/informes_avance_pdd";
    }

    /**
     * Implementación del metodo para balanceo estructura pdd
     *
     * @return ruta ip/reporte/balanceo_estructura_pdd
     */
    @GetMapping("/balanceo_estructura_pdd")
    public String consultarVistaRepo20_18() {
        return "ip/reporte/balanceo_estructura_pdd";
    }

    /**
     * Implementación del metodo para balanceo estructura pdd1
     *
     * @return ruta ip/reporte/balanceo_estructura_pdd1
     */
    @GetMapping("/balanceo_estructura_pdd1")
    public String consultarVistaRepo20_18_1() {
        return "ip/reporte/balanceo_estructura_pdd1";
    }

    /**
     * Implementación del metodo para balanceo estructura pdd2
     *
     * @return ruta ip/reporte/balanceo_estructura_pdd2
     */
    @GetMapping("/balanceo_estructura_pdd2")
    public String consultarVistaRepo20_18_2() {
        return "ip/reporte/balanceo_estructura_pdd2";
    }

    /**
     * Implementación del metodo para balanceo estructura pdd3
     *
     * @return ruta ip/reporte/balanceo_estructura_pdd3
     */
    @GetMapping("/balanceo_estructura_pdd3")
    public String consultarVistaRepo20_18_3() {
        return "ip/reporte/balanceo_estructura_pdd3";
    }

    /**
     * Implementación del metodo para balanceo estructura pdd4
     *
     * @return ruta ip/reporte/balanceo_estructura_pdd4
     */
    @GetMapping("/balanceo_estructura_pdd4")
    public String consultarVistaRepo20_18_4() {
        return "ip/reporte/balanceo_estructura_pdd4";
    }


    /**
     * Metodo general para la exportación de reportes
     *
     * @param reporteDTO parametros necesarios para el reporte
     * @return un objeto de tipo  RespuestaReporteDTO que contiene una respuesta de exito o fracaso
     */
    private RespuestaReporteDTO genericoReportesIP(RespuestaReporteDTO reporteDTO) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(reporteDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return respuestaReporteRest.post(parametro, new ParameterizedTypeReference<RespuestaReporteDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_PA, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Metodo general para la exportación de reportes
     *
     * @param parametros parametros necesarios para la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene una respuesta de exito o fracaso
     */
    private PaAfsPlanificacionDTO obtenerUltimaPlanificacionPorPDDYAnio(PaAfsPlanificacionDTO parametros) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(parametros);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
        return respuestaPlanificacion.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_ULTIMA_PLANIFICACION_FILTROS, NHSPDDConstantes.TIPO_CORE);
    }




    /* Metodos Generar Reportes Reportes IP Fernando D Manjarrés P */

    /**
     * Implementación del metodo para obtener reporte
     *
     * @param idPdds  String que contiene el identificador de pdds
     * @param tabla   String que contiene la información de la tabla
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_reporte-politica-publica/{idPdds}/{tabla}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReportePoliticaPublicaNew(@PathVariable("idPdds") String idPdds, @PathVariable("tabla") String tabla, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_08);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdds);
            urlReporte.append("&TABLA_TEMP=" + tabla);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Estructura_PDD_Política_Pública");
        } catch (Exception ex) {
        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener estructura pdl
     *
     * @param idPdls  String que contiene el identificador de pdls
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_estructura_PDL/{idPdls}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarEstructuraPDLNew(@PathVariable("idPdls") String idPdls, @PathVariable("tipoDoc") String tipoDoc) {

        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporteEstructuraPdl);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporteEstructuraPdl, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporteEstructuraPdlCSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporteEstructuraPdlCSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDL_REPORT, Integer.parseInt(idPdls));
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuesta.setParametros(parameters);
        respuesta.setNombrePlantilla("Estructura_Plan_Desarrollo_Local");

        respuesta.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;

    }

    /**
     * Implementación del metodo para obtener meta pdl indicadores
     *
     * @param idPdls  String que contiene el identificador de pdls
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_meta_PDL_indicadores/{idPdls}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporteMetaPdlIndicadores(@PathVariable("idPdls") String idPdls, @PathVariable("tipoDoc") String tipoDoc) {

        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";

        try {

            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_11);

            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append("&PDL=" + idPdls + NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }

            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);

            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Metas_Plan_Desarrollo_Local_Indicadores");

        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener ponderacion pdl
     *
     * @param idPdls  String que contiene el identificador de pdls
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_ponderacion_PDL/{idPdls}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReportePonderacionPdl(@PathVariable("idPdls") String idPdls, @PathVariable("tipoDoc") String tipoDoc) {

        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_12);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_12, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_12_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_12_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDL_REPORT, Integer.parseInt(idPdls));
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuesta.setParametros(parameters);
        respuesta.setNombrePlantilla("Estructura_PDD");

        respuesta.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;

    }

    /**
     * Implementación del metodo para obtener estructura pdd
     *
     * @param idPdls    String que contiene el identificador de pdls
     * @param idMetar   String que contiene el identificador de metar
     * @param idMetap   String que contiene el identificador de la metap
     * @param idEntidad String que contiene el identificador de entidad
     * @param idSector  String que contiene el identificador del sector
     * @param tipoDoc   String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_estructura_PDD/{idPdls}/{idMetar}/{idMetap}/{idEntidad}/{idSector}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarEstructuraPDDNew(@PathVariable("idPdls") String idPdls, @PathVariable("idMetar") String idMetar, @PathVariable("idMetap") String idMetap, @PathVariable("idEntidad") String idEntidad, @PathVariable("idSector") String idSector, @PathVariable("tipoDoc") String tipoDoc) {

        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_1);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_1, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_1_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_1_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_ENTIDAD_REPORT, idEntidad);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TPDD_REPORT, Integer.parseInt(idPdls));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_METAR_REPORT, StringUtils.isEmpty(idMetar) ? "" : Integer.parseInt(idMetar));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_METAP_REPORT, StringUtils.isEmpty(idMetap) ? "" : Integer.parseInt(idMetap));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_SECTOR_REPORT, idSector);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuesta.setParametros(parameters);
        respuesta.setNombrePlantilla("Estructura_PDD");

        respuesta.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;

    }

    /**
     * Implementación del metodo para generar reporte 2001 F
     *
     * @param idPdds       String que contiene el identificador del pdds
     * @param idVersion    String que contiene el identificador de la version
     * @param idNivel      String que contiene el identificador del nivel
     * @param idComponente String que contiene el identificador del componente
     * @param idSector     String que contiene el identificador del sector
     * @param tipoDoc      String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_01F/{idPdds}/{idVersion}/{idNivel}/{idComponente}/{idSector}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2001FNew(@PathVariable("idPdds") String idPdds, @PathVariable("idVersion") String idVersion, @PathVariable("idNivel") String idNivel, @PathVariable("idComponente") String idComponente, @PathVariable("idSector") String idSector, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        idComponente = idComponente.equals("0") ? "" : idComponente;
        idSector = idSector.equals("0") ? "" : idSector;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            if (idVersion.equals("0")) {
                urlReporte.append(this.reporte20_01F + ".0");
                idVersion = "";
            } else {
                urlReporte.append(this.reporte20_01F + ".1");
            }
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdds);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT_IP + idVersion);
            urlReporte.append("&ATRI" + idNivel + "=" + idComponente);
            urlReporte.append("&SECTOR=" + idSector);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Resultados_Recurso_Global");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para generar reporte 2002 F
     *
     * @param idPdds    String que contiene el identificador del pdds
     * @param idVersion String que contiene el identificador de la version
     * @param idSector  String que contiene el identificador del sector
     * @param tabla     String que contiene la información de la tabla
     * @param tipoDoc   String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_02F/{idPdds}/{idVersion}/{idSector}/{tabla}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2002FNew(@PathVariable("idPdds") String idPdds, @PathVariable("idVersion") String idVersion, @PathVariable("idSector") String idSector, @PathVariable("tabla") String tabla, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        idVersion = idVersion.equals("0") ? "" : idVersion;
        idSector = idSector.equals("0") ? "" : idSector;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_02F);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdds);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT_IP + idVersion);
            urlReporte.append("&SECTOR2=" + idSector);
            urlReporte.append("&TABLA_TEMP=" + tabla);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Resultados_Recursos_por_Sector_y_Nivel");
        } catch (Exception ex) {
        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para generar reporte 2003 F
     *
     * @param idPdds    String que contiene el identificador del pdds
     * @param idVersion String que contiene el identificador de la version
     * @param idSector  String que contiene el identificador del sector
     * @param tabla     String que contiene la información de la tabla
     * @param tipoDoc   String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_03F/{idPdds}/{idVersion}/{idSector}/{tabla}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2003FNew(@PathVariable("idPdds") String idPdds, @PathVariable("idVersion") String idVersion, @PathVariable("idSector") String idSector, @PathVariable("tabla") String tabla, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        idVersion = idVersion.equals("0") ? "" : idVersion;
        idSector = idSector.equals("0") ? "" : idSector;
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_03F);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_03F, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_03F_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_03F_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Integer.valueOf(idPdds));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_TABLA_TEMP_REPORT, tabla);
        if(StringUtils.isNotEmpty(idVersion)){
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_VERSION_REPORT, Integer.valueOf(idVersion));
        }
        if(StringUtils.isNotEmpty(idSector)){
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_SECTOR2_REPORT, idSector);
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        respuesta.setParametros(parameters);
        respuesta.setConexionBD(true);
        respuesta.setNombrePlantilla("Resultados_Recursos_por_Sector");
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;
    }

    /**
     * Implementación del metodo para generar reporte 2007
     *
     * @param idPot   String que contiene el identificador del pot
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_07/{idPot}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2007FNew(@PathVariable("idPot") String idPot, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_07);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_07, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_07_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_07_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_POT, Integer.valueOf(idPot));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        respuesta.setParametros(parameters);
        respuesta.setConexionBD(true);
        respuesta.setNombrePlantilla("Estructura_PDD_Estructura_POT");
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;
    }

    /**
     * Implementación del metodo para generar reporte 2013
     *
     * @param idPdl   String que contiene el identificador del pdl
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_13/{idPdl}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2013New(@PathVariable("idPdl") String idPdl, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_13);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_13, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_13_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_13_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDL_REPORT, Integer.valueOf(idPdl));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        respuesta.setParametros(parameters);
        respuesta.setConexionBD(true);
        respuesta.setNombrePlantilla("PPI_para_los_4_años_por_cada_Alcaldía_Local");
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;
    }

    /**
     * Implementación del metodo para generar reporte 2003
     *
     * @param idPot   String que contiene el identificador del pot
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_03/{idPot}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2003New(@PathVariable("idPot") String idPot, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                respuesta.setSubreportes(Collections.singletonList(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_20_03_SUBREPORT1));
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_03);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_03, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_03_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_03_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_POT, Integer.valueOf(idPot));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        respuesta.setParametros(parameters);
        respuesta.setConexionBD(true);
        respuesta.setNombrePlantilla("Estructura_del_POT");
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;
    }

    /**
     * Implementación del metodo para generar reporte 2004
     *
     * @param idPot     String que contiene el identificador del pot
     * @param idPdd     String que contiene el identificador del pdd
     * @param idEntidad String que contiene el identificador de la entidad
     * @param tipoDoc   String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_04/{idPot}/{idPdd}/{idEntidad}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2004FNew(@PathVariable("idPot") String idPot, @PathVariable("idPdd") String idPdd, @PathVariable("idEntidad") String idEntidad, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String typeDocument = "";
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
        }
        if (tipoDoc.equals("0")) {
            respuesta.setRutaReporte(reporte20_04);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_04, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuesta.setRutaReporte(reporte20_04_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_04_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_POT, Integer.valueOf(idPot));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_PDD_2, Integer.valueOf(idPdd));
        if(!idEntidad.equals("0")){
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ENTIDAD_2, idEntidad);
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        respuesta.setParametros(parameters);
        respuesta.setConexionBD(true);
        respuesta.setNombrePlantilla("Programa_de_Ejecución_del_POT");
        RespuestaReporteDTO report = genericoReportesIP(respuesta);
        respuesta.setCodigoRespuesta(report.getCodigoRespuesta());
        respuesta.setReporteEnBytes(report.getReporteEnBytes());
        return respuesta;
    }

    /**
     * Implementación del metodo para generar reporte 2009
     *
     * @param idPdd   String que contiene el identificador del pdd
     * @param fecha   String que contiene la información de la fecha
     * @param idMetar String que contiene el identificador metar
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/generar_reporte_20_09/{idPdd}/{fecha}/{idMetar}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2009New(@PathVariable("idPdd") String idPdd, @PathVariable("fecha") String fecha, @PathVariable("idMetar") String idMetar, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        fecha = fecha.equals("0") ? "" : fecha;
        idMetar = idMetar.equals("0") ? "" : idMetar;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_09);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append("&FECHA=" + fecha);
            urlReporte.append("&METAR=" + idMetar);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Avance_Indicadores_Meta_Resultado");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener reporte filtro pdd 20.24_PDL
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_linea_inversion_alcaldia_local")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2014New(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String idPdl = String.valueOf(parametrosReporteDTO.getIdPdl());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDL_REPORT, Long.valueOf(idPdl));

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("LINEA_DE_INVERSION_PDL");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_14_PDL);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_14_PDL, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_14_CSV_PDL);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_14_CSV_PDL, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }

        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener indicador pmr alcaldia local
     *
     * @param idPdl   String que contiene el identificador del pdl
     * @param fecha   String que contiene la información de la fecha
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_indicador_pmr_alcaldia_local/{idPdl}/{fecha}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2015FNew(@PathVariable("idPdl") String idPdl, @PathVariable("fecha") String fecha, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            if (fecha.equals("0")) {
                urlReporte.append(this.reporte20_15 + ".0");
            } else {
                urlReporte.append(this.reporte20_15 + ".1");
            }
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append("&PDL=" + idPdl);
            urlReporte.append("&FECHACORTE=" + fecha);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Indicador_PMR_por_Alcaldía_Local");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener metar producto pdd indicadores
     *
     * @param idPdd   String que contiene el identificador del pdd
     * @param tipoDoc String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_metar_producto_pdd_indicadores/{idPdd}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2017FNew(@PathVariable("idPdd") String idPdd, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_17);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Metas_Resultado_Producto_Plan_de_Desarrollo_y_sus_Indicadores");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener amortizacion presupuestal
     *
     * @param idPddS    String que contiene el identificador del pddS
     * @param idPddE    String que contiene el identificador del pddE
     * @param idEntidad String que contiene el identificador de la entidad
     * @param tipoDoc   String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_amortizacion_presupuestal/{idPddS}/{idPddE}/{idEntidad}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2020FNew(@PathVariable("idPddS") String idPddS, @PathVariable("idPddE") String idPddE, @PathVariable("idEntidad") String idEntidad, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        idEntidad = idEntidad.equals("0") ? "" : idEntidad;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_20);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append("&PDDS=" + idPddS);
            urlReporte.append("&PDDE=" + idPddE);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_ENTIDAD_REPORT + idEntidad);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Armonización_Presupuestal");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener reporte filtro pdd 20.16
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_ponderacion_estructura_pdd")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2016FNew(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        if (!parametrosReporteDTO.getIdComponente().equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ATRI_NVL_REPORT, Integer.parseInt(parametrosReporteDTO.getIdComponente()));
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            if (parametrosReporteDTO.getIdNivel() == 1L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_1);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_1, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Propósito");
            } else if (parametrosReporteDTO.getIdNivel() == 2L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_2);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_2, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Programa");
            } else if (parametrosReporteDTO.getIdNivel() == 3L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_3);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_3, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Proyecto");
            } else if (parametrosReporteDTO.getIdNivel() == 8L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_8);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_8, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Meta_Resultado");
            } else if (parametrosReporteDTO.getIdNivel() == 9L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_9);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_9, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Meta_Producto");
            } else if (parametrosReporteDTO.getIdNivel() == 10L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_10);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_10, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Indicadores");
            } else if (parametrosReporteDTO.getIdNivel() == 11L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_11);
                if(!parametrosReporteDTO.getIdComponente().equals("0")){
                    parameters.put(NHSPDDConstantes.CORE_CONTROLER_ATRI_NVL_REPORT, parametrosReporteDTO.getIdComponente());
                }
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_11, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Entidades");
            }
        } else {
            if (parametrosReporteDTO.getIdNivel() == 1L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_1_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_1_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Propósito");
            } else if (parametrosReporteDTO.getIdNivel() == 2L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_2_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_2_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Programa");
            } else if (parametrosReporteDTO.getIdNivel() == 3L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_3_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_3_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Proyecto");
            } else if (parametrosReporteDTO.getIdNivel() == 8L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_8_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_8_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Meta_Resultado");
            } else if (parametrosReporteDTO.getIdNivel() == 9L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_9_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_9_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Meta_Producto");
            } else if (parametrosReporteDTO.getIdNivel() == 10L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_10_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_10_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Indicadores");
            } else if (parametrosReporteDTO.getIdNivel() == 11L) {
                respuestaReporteDTO.setRutaReporte(reporte20_16_11_CSV);
                if(!parametrosReporteDTO.getIdComponente().equals("0")){
                    parameters.put(NHSPDDConstantes.CORE_CONTROLER_ATRI_NVL_REPORT, parametrosReporteDTO.getIdComponente());
                }
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_16_11_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Ponderación_Estructura_PDD_Entidades");
            }
        }

        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);

        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener plan plurianual inversiones
     *
     * @param idPdd    String que contiene el identificador del pdd
     * @param idNivel1 String que contiene el identificador del nivel uno (1)
     * @param idNivel2 String que contiene el identificador del nivel dos (2)
     * @param idNivel8 String que contiene el identificador del nivel ocho (8)
     * @param tipoDoc  String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_plan_plurianual_inversiones/{idPdd}/{idNivel1}/{idNivel2}/{idNivel8}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2019New(@PathVariable("idPdd") String idPdd, @PathVariable("idNivel1") String idNivel1, @PathVariable("idNivel2") String idNivel2, @PathVariable("idNivel8") String idNivel8, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Integer.parseInt(idPdd));
        parameters.put("NVL1", Integer.parseInt(idNivel1));
        parameters.put("NVL2", Integer.parseInt(idNivel2));
        parameters.put("NVL8", Integer.parseInt(idNivel8));
        switch (tipoDoc) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("Plan_plurianual_de_inversiones");
        if (!tipoDoc.equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_19);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_19, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_19_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_19_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }

        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    @PostMapping("/obtener_temas_transversales")
    @ResponseBody
    public RespuestaReporteDTO obtenerTemasTransversalesReport(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String fechaCorte = String.valueOf(parametrosReporteDTO.getFecha());
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String idEntidad = String.valueOf(parametrosReporteDTO.getCodigoEntidad());
        String idTema = String.valueOf(parametrosReporteDTO.getIdTema());
        String idSubtema = String.valueOf(parametrosReporteDTO.getIdSubtema());
        String idUbicacion = String.valueOf(parametrosReporteDTO.getIdUbicacion());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Integer.parseInt(idPdd));
        if(idEntidad != null){
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_ENTIDAD_REPORT, idEntidad);
        }
        if(!idTema.equals("0")){
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_TEMA_REPORT, Integer.parseInt(idTema));
        }
        if (parametrosReporteDTO.getIdSubtema() != null) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_SUB_TEMA_REPORT, Integer.parseInt(idSubtema));
        }
        if(!idUbicacion.equals("0")){
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_ID_UBICACION_REPORT, Integer.parseInt(idUbicacion));
        }

        if (StringUtils.isNotEmpty(fechaCorte)) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, Long.valueOf(fechaCorte));
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("Temas_Transversales");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporteTrans20_21);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporteTrans20_21, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporteTrans20_21_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporteTrans20_21_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     */
    public GenericoDTO getVersionReporteIpPlanificacion(String idPlanificacion) {
        return listaGenericoRepo.get("/reportes/ip/get-ip-version-reportes-idPlanificacion/" + idPlanificacion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener reporte filtro pdd 20.22
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_seguimiento_programas")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2022FNew(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String idVigencia = String.valueOf(parametrosReporteDTO.getIdVigencia());
        String idNivel1 = String.valueOf(parametrosReporteDTO.getIdNivel1());
        String idNivel2 = String.valueOf(parametrosReporteDTO.getIdNivel2());
        String fecha = String.valueOf(parametrosReporteDTO.getFecha());
        String validar = String.valueOf(parametrosReporteDTO.getIdNivel1());

        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(idVigencia));
        if (!idNivel1.equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_REPORT_NIVEL1, Long.valueOf(idNivel1));
        }
        if (!idNivel2.equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_REPORT_NIVEL2, Long.valueOf(idNivel2));
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, Long.valueOf(fecha));
        if (validar.equals("0")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_IP_REPORT_VALIDATE, validar);
        }

        //Identificación de la vigencia
        boolean planApertura = false;
        boolean planValidacion = false;
        GenericoDTO genericoVigencia = getVersionReporteIpPlanificacion(fecha);
        if (genericoVigencia.getLstObjectsDTO() != null && !genericoVigencia.getLstObjectsDTO().isEmpty()) {
            TypeReference<List<PaAfsPlanAperturaDTO>> typeListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
            };
            List<PaAfsPlanAperturaDTO> planAperturaDTOList = mapper.convertValue(genericoVigencia.getLstObjectsDTO(), typeListPaAfsPlanAperturaDTO);

            for (PaAfsPlanAperturaDTO objApertura : planAperturaDTOList) {
                if (objApertura.getIdApertura() != null) {
                    planApertura = true;
                    break;
                }
            }

            TypeReference<List<PaAfsPlanValidacionDTO>> typeListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
            };
            List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTOS = mapper.convertValue(genericoVigencia.getLstObjectsDTO(), typeListPaAfsPlanValidacionDTO);

            for (PaAfsPlanValidacionDTO objValidacion : paAfsPlanValidacionDTOS) {
                if (objValidacion.getIdValidacion() != null) {
                    planValidacion = true;
                    break;
                }
            }
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            if (planApertura) {
                respuestaReporteDTO.setRutaReporte(reporte20_22_ACT);
                respuestaReporteDTO.setSubreportes(Collections.singletonList(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_20_22_SUBREPORT1));
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_22_ACT, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Seguimiento de Programas Versión Actual");
            } else if (planValidacion) {
                respuestaReporteDTO.setRutaReporte(reporte20_22_HIS);
                respuestaReporteDTO.setSubreportes(Collections.singletonList(NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_20_22_HIS_SUBREPORT1));
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_22_HIS, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Seguimiento de Programas Historico");

            }
        } else {
            if (planApertura) {
                respuestaReporteDTO.setRutaReporte(reporte20_22_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_22_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Seguimiento de Programas Versión Actual");
            } else if (planValidacion) {
                respuestaReporteDTO.setRutaReporte(reporte20_22_HIS_CSV);
                spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_22_HIS_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
                respuestaReporteDTO.setNombrePlantilla("Seguimiento de Programas Historico");

            }
        }

        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_IP, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);

        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener proyectos recursos sgr
     *
     * @param idPdd      String que contiene el identificador del pdd
     * @param idNivel2   String que contiene el identificador del nivel dos (2)
     * @param idEntidad  String que contiene el identificador de la entidad
     * @param idRegion   String que contiene el identificador de la region
     * @param idOcad     String que contiene el identificador del Ocad
     * @param idBpin     String que contiene el identificador del Bpin
     * @param idProyecto String que contiene el identificador del proyecto
     * @param idSector   String que contiene el identificador del sector
     * @param fecha      String que contiene la información de la fecha
     * @param tipoDoc    String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_proyectos_recursos_sgr/{idPdd}/{idNivel2}/{idEntidad}/{idRegion}/{idOcad}/{idBpin}/{idProyecto}/{idSector}/{fecha}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2023FNew(@PathVariable("idPdd") String idPdd, @PathVariable("idNivel2") String idNivel2, @PathVariable("idEntidad") String idEntidad, @PathVariable("idRegion") String idRegion, @PathVariable("idOcad") String idOcad, @PathVariable("idBpin") String idBpin, @PathVariable("idProyecto") String idProyecto, @PathVariable("idSector") String idSector, @PathVariable("fecha") String fecha, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        idNivel2 = idNivel2.equals("0") ? "" : idNivel2;
        idEntidad = idEntidad.equals("0") ? "" : idEntidad;
        idRegion = idRegion.equals("0") ? "" : idRegion;
        idOcad = idOcad.equals("0") ? "" : idOcad;
        idBpin = idBpin.equals("0") ? "" : idBpin;
        idProyecto = idProyecto.equals("0") ? "" : idProyecto;
        idSector = idSector.equals("0") ? "" : idSector;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_23);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_NIVEL2_REPORT + idNivel2);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_ENTIDAD_REPORT + idEntidad);
            urlReporte.append("&REGION=" + idRegion);
            urlReporte.append("&OCAD=" + idOcad);
            urlReporte.append("&BPIN=" + idBpin);
            urlReporte.append("&PROYECTO=" + idProyecto);
            urlReporte.append("&SECTOR=" + idSector);
            urlReporte.append("&FECHA_CORTE=" + fecha);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Reporte_proyectos_con_Recursos_de_SGR");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener hoja vida indicadores pdd
     *
     * @param idPdd       String que contiene el identificador del pdd
     * @param idIndicador String que contiene el identificador del indicador
     * @param tipoDoc     String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_hoja_vida_indicadores_pdd/{idPdd}/{idIndicador}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2024New(@PathVariable("idPdd") String idPdd, @PathVariable("idIndicador") String idIndicador, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        idIndicador = idIndicador.equals("0") ? "" : idIndicador;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_24);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append("&INDICADOR=" + idIndicador);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Hoja_de_Vida_Indicadores_PDD");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener informes avance pdl
     *
     * @param idPdl      String que contiene el identificador del pdl
     * @param idVigencia String que contiene el identificador de la vigencia
     * @param fecha      String que contiene la información de la fecha
     * @param tipoDoc    String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_informes_avance_pdl/{idPdl}/{idVigencia}/{fecha}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2024FNew(@PathVariable("idPdl") String idPdl, @PathVariable("idVigencia") String idVigencia, @PathVariable("fecha") String fecha, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        idVigencia = idVigencia.equals("0") ? "" : idVigencia;
        fecha = fecha.equals("0") ? "" : fecha;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_25);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append("&PDL=" + idPdl);
            urlReporte.append("&VIGENCIA=" + idVigencia);
            urlReporte.append("&FECHA_CORTE=" + fecha);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Informes_de_Avance_PDL");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para obtener informes avance pdd
     *
     * @param idPdd      String que contiene el identificador del pdd
     * @param idVigencia String que contiene el identificador de la vigencia
     * @param idNivel1   String que contiene el identificador del nivel uno (1)
     * @param idNivel2   String que contiene el identificador del nivel dos (2)
     * @param idNivel3   String que contiene el identificador del nivel tres (3)
     * @param idMetar    String que contiene el identificador del metar
     * @param idMetap    String que contiene el identificador del metap
     * @param idFecha    String que contiene el identificador de la fecha
     * @param tipoDoc    String que contiene la información del tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_informes_avance_pdd/{idPdd}/{idVigencia}/{idNivel1}/{idNivel2}/{idNivel3}/{idMetar}/{idMetap}/{idFecha}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2026FNew(@PathVariable("idPdd") String idPdd, @PathVariable("idVigencia") String idVigencia, @PathVariable("idNivel1") String idNivel1, @PathVariable("idNivel2") String idNivel2, @PathVariable("idNivel3") String idNivel3, @PathVariable("idMetar") String idMetar, @PathVariable("idMetap") String idMetap, @PathVariable("idFecha") String idFecha, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_26);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append("&VIGENCIA=" + idVigencia);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_NIVEL1_REPORT + idNivel1);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_NIVEL2_REPORT + idNivel2);
            urlReporte.append("&NIVEL3=" + idNivel3);
            urlReporte.append("&METAR=" + idMetar);
            urlReporte.append("&METAP=" + idMetap);
            urlReporte.append("&FECHA=" + idFecha);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            System.out.println(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Informes_de_Avance_Plan_de_Desarrollo");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }


    /**
     * Implementación del metodo para obtener reporte filtro pdd 20.26_PDD
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_reporte_ip_filtro_pdd")
    @ResponseBody
    public RespuestaReporteDTO reporteFiltroPdd(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String vigencia = String.valueOf(parametrosReporteDTO.getYear());
        String fechaCorte = "";
        if (parametrosReporteDTO.getIdPlanificacion() != null && parametrosReporteDTO.getIdPlanificacion() != 0) {
            fechaCorte = parametrosReporteDTO.getFechaCorte();
        }else{
            ReglaNegocioLsDTO reglaNegocioTipoPlanDistrital = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            ReglaNegocioLsDTO reglaNegocioProcesoSeguimiento = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            PaAfsPlanificacionDTO filtros = new PaAfsPlanificacionDTO();
            filtros.setColumnaOrdenar("idPlanificacion");
            filtros.setTipoOrden("DESC");
            filtros.setIdPlanDesarrollo(parametrosReporteDTO.getIdPdd());
            filtros.setVigencia(parametrosReporteDTO.getYear());
            filtros.setIdLsProceso(reglaNegocioProcesoSeguimiento.getValor());
            filtros.setIdLsTipoPlan(reglaNegocioTipoPlanDistrital.getValor());
            PaAfsPlanificacionDTO ultimaPlanificacion = obtenerUltimaPlanificacionPorPDDYAnio(filtros);
            if(ultimaPlanificacion != null){
                parametrosReporteDTO.setIdPlanificacion(ultimaPlanificacion.getIdPlanificacion());
                fechaCorte = ultimaPlanificacion.getFechaReporte();
            }
        }
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(vigencia));
        if (parametrosReporteDTO.getIdPlanificacion() != 0) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PLANIFICACION, parametrosReporteDTO.getIdPlanificacion());
        }
        if (!fechaCorte.equals("")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("FILTRO_PDD");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_26_PDD);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_PDD, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_26_PDD_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_PDD_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener reporte filtro eje 20.26_EJE
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_reporte_ip_filtro_eje")
    @ResponseBody
    public RespuestaReporteDTO reporteFiltroEje(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String fechaCorte = "";
        if (parametrosReporteDTO.getIdPlanificacion() != null && parametrosReporteDTO.getIdPlanificacion() != 0) {
            fechaCorte = parametrosReporteDTO.getFechaCorte();
        }
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String vigencia = String.valueOf(parametrosReporteDTO.getYear());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(vigencia));
        if (parametrosReporteDTO.getIdPlanificacion() != 0) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PLANIFICACION, parametrosReporteDTO.getIdPlanificacion());
        }
        if (parametrosReporteDTO.getIdNivel1() != -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
        }
        if (!fechaCorte.equals("")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("FILTRO_EJE_NIVEL1");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_26_EJE);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_EJE, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_26_EJE_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_EJE_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener reporte filtro programa 20.26_PROGRAMA
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_reporte_ip_filtro_programa")
    @ResponseBody
    public RespuestaReporteDTO reporteFiltroPrograma(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String fechaCorte = "";
        if (parametrosReporteDTO.getIdPlanificacion() != null && parametrosReporteDTO.getIdPlanificacion() != 0) {
            fechaCorte = parametrosReporteDTO.getFechaCorte();
        }
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String vigencia = String.valueOf(parametrosReporteDTO.getYear());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(vigencia));
        if (parametrosReporteDTO.getIdPlanificacion() != 0) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PLANIFICACION, parametrosReporteDTO.getIdPlanificacion());
        }
        if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() != -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL2, parametrosReporteDTO.getIdNivel2());
        } else if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() == -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
        } else if (parametrosReporteDTO.getIdNivel1() == -1 && parametrosReporteDTO.getIdNivel2() != -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL2, parametrosReporteDTO.getIdNivel2());
        }


        if (!fechaCorte.equals("")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("FILTRO_PROGRAMA-NIVEL2");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_26_PROGRAMA);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_PROGRAMA, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_26_PROGRAMA_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_PROGRAMA_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener reporte filtro proyecto 20.26_PROYECTO
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_reporte_ip_filtro_proyecto")
    @ResponseBody
    public RespuestaReporteDTO reporteFiltroProyecto(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String fechaCorte = "";
        if (parametrosReporteDTO.getIdPlanificacion() != null && parametrosReporteDTO.getIdPlanificacion() != 0) {
            fechaCorte = parametrosReporteDTO.getFechaCorte();
        }
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String vigencia = String.valueOf(parametrosReporteDTO.getYear());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(vigencia));
        if (parametrosReporteDTO.getIdPlanificacion() != 0) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PLANIFICACION, parametrosReporteDTO.getIdPlanificacion());
        }
        if (!fechaCorte.equals("")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        }
        if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() != -1 && parametrosReporteDTO.getIdNivel3() != -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL2, parametrosReporteDTO.getIdNivel2());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL3, parametrosReporteDTO.getIdNivel3());
        } else if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() == -1 && parametrosReporteDTO.getIdNivel3() == -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
        } else if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() != -1 && parametrosReporteDTO.getIdNivel3() == -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL2, parametrosReporteDTO.getIdNivel2());
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("FILTRO_PROYECTO-NIVELN");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_26_PROYECTO);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_PROYECTO, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_26_PROYECTO_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_PROYECTO_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener reporte filtro meta resultado 20.26_META_RESULTADO
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_reporte_ip_filtro_meta_resultado")
    @ResponseBody
    public RespuestaReporteDTO reporteFiltroMetaResultado(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String fechaCorte = "";
        if (parametrosReporteDTO.getIdPlanificacion() != null && parametrosReporteDTO.getIdPlanificacion() != 0) {
            fechaCorte = parametrosReporteDTO.getFechaCorte();
        }
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String vigencia = String.valueOf(parametrosReporteDTO.getYear());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(vigencia));
        if (parametrosReporteDTO.getIdPlanificacion() != 0) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PLANIFICACION, parametrosReporteDTO.getIdPlanificacion());
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_META_RESULTADO, parametrosReporteDTO.getIdMetaResultado());
        if (!fechaCorte.equals("")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        }
        if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() != -1 && parametrosReporteDTO.getIdNivel3() != -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL2, parametrosReporteDTO.getIdNivel2());
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL3, parametrosReporteDTO.getIdNivel3());
        } else if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() == -1 && parametrosReporteDTO.getIdNivel3() == -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL1, parametrosReporteDTO.getIdNivel1());
        } else if (parametrosReporteDTO.getIdNivel1() != -1 && parametrosReporteDTO.getIdNivel2() != -1 && parametrosReporteDTO.getIdNivel3() == -1) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_NIVEL2, parametrosReporteDTO.getIdNivel2());
        }

        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("FILTRO_META_RESULTADO");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_26_META_RESULTADO);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_META_RESULTADO, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_26_META_RESULTADO_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_META_RESULTADO_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }

    /**
     * Implementación del metodo para obtener reporte filtro meta producto 20.26_META_PRODUCTO
     *
     * @param parametrosReporteDTO objeto que contiene los parametros necesarios para el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene la informacion requerida
     */
    @PostMapping("/obtener_reporte_ip_filtro_meta_producto")
    @ResponseBody
    public RespuestaReporteDTO reporteFiltroMetaProducto(ReportesParamsDTO parametrosReporteDTO) {
        RespuestaReporteDTO respuestaReporteDTO = new RespuestaReporteDTO();
        String typeDocument = "";

        String fechaCorte = "";
        if (parametrosReporteDTO.getIdPlanificacion() != null && parametrosReporteDTO.getIdPlanificacion() != 0) {
            fechaCorte = parametrosReporteDTO.getFechaCorte();
        }
        String idPdd = String.valueOf(parametrosReporteDTO.getIdPdd());
        String vigencia = String.valueOf(parametrosReporteDTO.getYear());
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT, Long.valueOf(idPdd));
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_VIGENCIA_REPORT, Long.valueOf(vigencia));
        if (parametrosReporteDTO.getIdPlanificacion() != 0) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_PLANIFICACION, parametrosReporteDTO.getIdPlanificacion());
        }
        if (!fechaCorte.equals("")) {
            parameters.put(NHSPDDConstantes.CORE_CONTROLER_FECHA_CORTE, fechaCorte);
        }
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_ID_META_PRODUCTO, parametrosReporteDTO.getIdMetaProducto());


        switch (parametrosReporteDTO.getTipoDoc()) {
            case "0":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_PDF;
                break;
            case "1":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_EXCEL;
                break;
            case "2":
                typeDocument = NHSPDDConstantes.PARAMETER_REPORT_CSV;
                break;
            default:
                break;
        }
        parameters.put(NHSPDDConstantes.PARAMETER_REPORT_PA, true);
        parameters.put(NHSPDDConstantes.SUB_REPORTS_JASPER_SERVE_PA, true);
        parameters.put(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT, typeDocument);
        respuestaReporteDTO.setParametros(parameters);
        respuestaReporteDTO.setNombrePlantilla("FILTRO_META_PRODUCTO");
        if (!parametrosReporteDTO.getTipoDoc().equals("2")) {
            respuestaReporteDTO.setRutaReporte(reporte20_26_META_PRODUCTO);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_META_PRODUCTO, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        } else {
            respuestaReporteDTO.setRutaReporte(reporte20_26_META_PRODUCTO_CSV);
            spddLogger.mensajeLogger(CONST_URL_REPORT + reporte20_26_META_PRODUCTO_CSV, NHSPDDConstantes.SEVERIDAD_INFO, ReportesIpController.class);
        }
        respuestaReporteDTO.setConexionBD(true);
        RespuestaReporteDTO report = genericoReportesIP(respuestaReporteDTO);
        respuestaReporteDTO.setCodigoRespuesta(report.getCodigoRespuesta());
        respuestaReporteDTO.setReporteEnBytes(report.getReporteEnBytes());

        return respuestaReporteDTO;
    }


    /**
     * Implementación del metodo para prueba fer uno (1)
     *
     * @param idPdd        String que contiene el identificador del pdd
     * @param idNivel      String que contiene el nivel1
     * @param idComponente String que contiene el Identificador del componente
     * @param maxi         String que contiene el Nivel maximo
     * @param tipoDoc      String que contiene el Tipo de documento
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/obtener_balanceo_estructura_pdd/{idPdd}/{idNivel}/{idComponente}/{maxi}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReporte2018New(@PathVariable("idPdd") String idPdd, @PathVariable("idNivel") String idNivel, @PathVariable("idComponente") String idComponente, @PathVariable("maxi") String maxi, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        Integer nvl = Integer.parseInt(idNivel);
        Integer maxNvl = Integer.parseInt(maxi);
        idComponente = idComponente.equals("0") ? "" : idComponente;
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            if (nvl > 1 && nvl < 7) {
                if (nvl == maxNvl) {
                    urlReporte.append(this.reporte20_18 + '.' + idNivel + ".1");
                } else {
                    urlReporte.append(this.reporte20_18 + '.' + idNivel + ".0");
                }
            } else {
                urlReporte.append(this.reporte20_18 + '.' + idNivel);
            }
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append("&ATRI_NVL=" + idComponente);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            respuesta.setMensajeRespuesta(urlReporte.toString());
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Balanceo_Estructura_PDD");
        } catch (Exception ex) {
            respuesta.setMensajeRespuesta(ex.getMessage());
            throw new RuntimeException(ex);
        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /**
     * Implementación del metodo para prueba fer uno (1)
     *
     * @param idPdd   String que contiene el identificador del pdd
     * @param tipoDoc String que contiene tipo doc
     * @return objeto respuesta con la información correspondiente
     */
    @GetMapping("/pruebaFer1/{idPdd}/{tipoDoc}")
    @ResponseBody
    public RespuestaReporteDTO generarReportePruebaFer1(@PathVariable("idPdd") String idPdd, @PathVariable("tipoDoc") String tipoDoc) {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        DefaultHttpClient httpClient = new DefaultHttpClient();
        String typeDocument = "";
        try {
            StringBuilder urlReporte = new StringBuilder(this.urlJasperServer);
            urlReporte.append(this.reporte20_17);
            switch (tipoDoc) {
                case "0":
                    typeDocument = "pdf";
                    break;
                case "1":
                    typeDocument = "xlsx";
                    urlReporte.append("_CSV");
                    break;
                case "2":
                    typeDocument = "csv";
                    urlReporte.append("_CSV");
                    break;
            }
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_STANDALONE_REPORT);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_USERNAME_REPORT);
            urlReporte.append(this.usernameJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PASSWORD_REPORT);
            urlReporte.append(this.passwordJasperServer.trim());
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_PDD_REPORT_IP + idPdd);
            urlReporte.append(NHSPDDConstantes.CORE_CONTROLER_OUTPUT_REPORT + typeDocument);
            HttpGet getRequest = new HttpGet(urlReporte.toString());
            HttpResponse response = httpClient.execute(getRequest);
            //verify the valid error code first
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new RuntimeException(NHSPDDConstantes.CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT + statusCode);
            }
            //Now pull back the response object
            HttpEntity httpEntity = response.getEntity();
            InputStream is = httpEntity.getContent(); // Create an InputStream with the response
            byte[] array = IOUtils.toByteArray(is);
            Base64 base64 = new Base64();
            byte[] encodedBytes = base64.encode(array);
            String encodedString = new String(encodedBytes);
            respuesta.setCodigoRespuesta(200);
            respuesta.setReporteEnBytes(encodedString);
            respuesta.setNombrePlantilla("Metas_Resultado_Producto_Plan_de_Desarrollo_y_sus_Indicadores");
        } catch (Exception ex) {

        } finally {
            //Important: Close the connect
            httpClient.getConnectionManager().shutdown();
            return respuesta;
        }
    }

    /* Servicios Filtros Reportes IP Fernando D Manjarrés P */

    /**
     * Implementación del metodo para obtener todos pdd pddactivo reportes ip
     *
     * @param peticion objeto PddDTO
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-todos-pdd-pddactivo-reportes-ip")
    @ResponseBody
    public GenericoDTO resultadoPddsOrdernadosxActivo(PddDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ReportesIpController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_ACTIVO,
                NHSPDDConstantes.TIPO_CORE);


        return res;
    }

    /**
     * Implementación del metodo para obtener todos pdl new
     *
     * @param peticion objeto PdlDTO
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-todos-pdl-new")
    @ResponseBody
    public GenericoDTO resultadoEstructuraPdl(PdlDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ReportesIpController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NEW,
                NHSPDDConstantes.TIPO_CORE);

        return res;

    }

    /**
     * Implementación del metodo para obtener metas resultado reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-metas-resultado-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerMetasResultadoReportes(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(idPdd, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO_PDD,
                NHSPDDConstantes.TIPO_CORE);


        return res;
    }

    /**
     * Implementación del metodo para obtener metas resultado reportes ip por ultimo nivel PDD
     *
     * @param idAtributo String que contiene el identificador del nivel atributo
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-metas-resultado-reportes-ip-por-proy-estrategico/{idAtributo}/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerMetasResultadoReportesPorProyEstrategico(
            @PathVariable("idAtributo") String idAtributo, @PathVariable("idPdd") String idPdd) {
        return listaGenerico.get("/ipplandistrital/obtener_metas_resultado_proy_estrategico/" + idAtributo + "/" + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener metas producto reportes ip
     *
     * @param idMetar String que contiene el identificador del metar
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-metas-producto-reportes-ip/{idMetar}")
    @ResponseBody
    public GenericoDTO obtenerMetasResultadoProductoReportes(@PathVariable("idMetar") String idMetar) {
        GenericoDTO res = listaGenerico.post(idMetar, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_PRODUCTO_RESULTADO_PDD,
                NHSPDDConstantes.TIPO_CORE);


        return res;
    }

    /**
     * Implementación del metodo para obtener entidades reportes ip
     *
     * @param idMetap String que contiene el identificador del meta tab
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-entidades-reportes-ip/{idMetap}")
    @ResponseBody
    public GenericoDTO obtenerEntidadesReportes(@PathVariable("idMetap") String idMetap) {
        GenericoDTO res = listaGenerico.post(idMetap, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ENTIDADES_PRODUCTO,
                NHSPDDConstantes.TIPO_CORE);


        return res;
    }

    /**
     * Implementación del metodo para obtener sectores reportes ip
     *
     * @param idMetap String que contiene el identificador del meta tab
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-sectores-reportes-ip/{idMetap}")
    @ResponseBody
    public GenericoDTO obtenerSectoresReportes(@PathVariable("idMetap") String idMetap) {
        GenericoDTO res = listaGenerico.post(idMetap, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SECTORES_PRODUCTO,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para obtener programas gobierno reportes ip
     *
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-programas-gobierno-reportes-ip")
    @ResponseBody
    public GenericoDTO obtenerProgramasGobiernoF01() {
        GenericoDTO res = listaGenerico.post(
                null,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PROGRAMAS_GOBIERNO,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener versiones reportes ip
     *
     * @param idPdg String que contiene el identificador del pdg
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-versiones-reportes-ip/{idPdg}")
    @ResponseBody
    public GenericoDTO obtenerVersionesF01(@PathVariable("idPdg") String idPdg) {
        GenericoDTO res = listaGenerico.post(
                idPdg,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VERSIONES,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener niveles reportes ip f01
     *
     * @param idPdg String que contiene el identificador del pdg
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-niveles-reportes-ip-f01/{idPdg}")
    @ResponseBody
    public GenericoDTO obtenerNivelesF0101(@PathVariable("idPdg") String idPdg) {
        GenericoDTO res = listaGenerico.post(
                idPdg,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES_F01,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener niveles reportes ip
     *
     * @param idPdg String que contiene el identificador del pdg
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-niveles-reportes-ip/{idPdg}")
    @ResponseBody
    public GenericoDTO obtenerNivelesF01(@PathVariable("idPdg") String idPdg) {
        GenericoDTO res = listaGenerico.post(
                idPdg,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener componentes reportes ip
     *
     * @param para String que contiene la información de para
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-componentes-reportes-ip/{para}")
    @ResponseBody
    public GenericoDTO obtenerComponentesF01(@PathVariable("para") String para) {
        GenericoDTO res = listaGenerico.post(
                para,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_COMPONENTES,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener sectores reportes ip f01
     *
     * @param idPdg String que contiene el identificador del pdg
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-sectores-reportes-ip-f01/{idPdg}")
    @ResponseBody
    public GenericoDTO obtenerSectoresF01(@PathVariable("idPdg") String idPdg) {
        GenericoDTO res = listaGenerico.post(
                idPdg,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener sectores reportes ip f01
     *
     * @param idPdg String que contiene el identificador del pdg
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-sectores-reportes-ip-list-front/{idPdg}")
    @ResponseBody
    public GenericoDTO obtenerSectoresListFront(@PathVariable("idPdg") String idPdg) {
        return listaGenerico.post(
                idPdg,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES_LIST_FRONT,
                NHSPDDConstantes.TIPO_CORE
        );
    }

    /**
     * Implementación del metodo para obtener pots reportes ip
     *
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-pots-reportes-ip")
    @ResponseBody
    public GenericoDTO obtenerPots07() {
        GenericoDTO res = listaGenerico.post(
                null,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_POTS,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener pddxpot reportes ip
     *
     * @param idPot String que contiene el identificador del pot
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-pddXpot-reportes-ip/{idPot}")
    @ResponseBody
    public GenericoDTO obtenerPdd04(@PathVariable("idPot") String idPot) {
        GenericoDTO res = listaGenerico.post(
                idPot,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDS_X_POT,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener entidadxpot reportes ip
     *
     * @param idPot String que contiene el identificador del pot
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-entidadXpot-reportes-ip/{idPot}")
    @ResponseBody
    public GenericoDTO obtenerEntidad04(@PathVariable("idPot") String idPot) {
        GenericoDTO res = listaGenerico.post(
                idPot,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_X_POT,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener fechas corte reportes ip
     *
     * @param para String que contiene la información de para
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-fechas-corte-reportes-ip/{para}")
    @ResponseBody
    public GenericoDTO obtenerFechaCorte09(@PathVariable("para") String para) {
        GenericoDTO res = listaGenerico.post(
                para,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_FECHA_CORTE,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener fechas corte seguimiento distrital
     *
     * @param pdd      Long que contiene el pdd
     * @param vigencia Long que contiene la vigencia
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-fechas-corte-seguimiento-distrital/{pdd}/{vigencia}")
    @ResponseBody
    public GenericoDTO obtenerFechaCorteSeguimientoDistrital(@PathVariable("pdd") Long pdd, @PathVariable("vigencia") Long vigencia) {
        return listaGenerico.get("/ipplandistrital/get-pa-select-seguimiento-distrital/" + pdd + "/" + vigencia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener fechas corte seguimiento por pdd codigo entidad
     *
     * @param pdd           Long que contiene el pdd
     * @param codigoEntidad String que contiene el codigo de Entidad
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-fechas-corte-seguimiento-por-pdd-codigoEntidad/{pdd}/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO obtenerPlanificacionSeguimientoPorPDDYEntidad(@PathVariable("pdd") Long pdd, @PathVariable("codigoEntidad") String codigoEntidad) {
        return listaGenerico.get("/ipplandistrital/get-pa-select-seguimiento-por-pdd-codigoEntidad/" + pdd + "/" + codigoEntidad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener fechas corte seguimiento distrital por pdd codigo entidad
     *
     * @param pdd           Long que contiene el pdd
     * @param codigoEntidad String que contiene el codigo de Entidad
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-fechas-corte-seguimiento-distrital-por-pdd-codigoEntidad/{pdd}/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO obtenerPlanificacionSeguimientoDistritalPorPDDYEntidad(@PathVariable("pdd") Long pdd, @PathVariable("codigoEntidad") String codigoEntidad) {
        return listaGenerico.get("/ipplandistrital/get-pa-select-seguimiento-distrital-por-pdd-codigoEntidad/" + pdd + "/" + codigoEntidad,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener fechas corte seguimiento local
     *
     * @param pdd        Long que contiene el pdd
     * @param vigencia   Long que contiene la vigencia
     * @param esAlcaldia Boolean que define si es alcaldía
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-fechas-corte-seguimiento-local/{pdd}/{vigencia}/{esAlcaldia}")
    @ResponseBody
    public GenericoDTO obtenerFechaCorteSeguimientoLocal(
            @PathVariable("pdd") Long pdd, @PathVariable("vigencia") Long vigencia,
            @PathVariable("esAlcaldia") Boolean esAlcaldia) {
        return listaGenerico.get("/ipplandistrital/get-pa-select-seguimiento-local/" + pdd + "/" + vigencia + "/" + esAlcaldia,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener pdd entrante cero (0) reportes ip
     *
     * @param idPddS String que contiene el identificador del pdds
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-pdd-entrante0-reportes-ip/{idPddS}")
    @ResponseBody
    public GenericoDTO obtenerPddE20(@PathVariable("idPddS") String idPddS) {
        GenericoDTO res = listaGenerico.post(
                idPddS,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDE_X_PDDS,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener componentes dos (2) reportes ip
     *
     * @param para String que contiene la información de para
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-componentes2-reportes-ip/{para}")
    @ResponseBody
    public GenericoDTO obtenerComponentes16(@PathVariable("para") String para) {
        GenericoDTO res = listaGenerico.post(
                para,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ATRIB_X_NVL,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener nivel1 r19 reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-nivel1-r19-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerNivel1_19(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NVL1_REPO19,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener nivel2 r19 reportes ip
     *
     * @param idNivel1 String que contiene la información del nivel uno (1)
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-nivel2-r19-reportes-ip/{idNivel1}")
    @ResponseBody
    public GenericoDTO obtenerNivel2_19(@PathVariable("idNivel1") String idNivel1) {
        GenericoDTO res = listaGenerico.post(
                idNivel1,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NVL2_REPO19,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener nivel8 r19 reportes ip
     *
     * @param idNivel8 String que contiene la información del nivel ocho (8)
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-nivel8-r19-reportes-ip/{idNivel8}")
    @ResponseBody
    public GenericoDTO obtenerNivel8_19(@PathVariable("idNivel8") String idNivel8) {
        GenericoDTO res = listaGenerico.post(
                idNivel8,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NVL8_REPO19,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener entidadxpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-entidadXpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerEntidades21(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO21,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener entidad reporte 2023 ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-entidad-reporte-20-23-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerEntidades23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener temaxpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-temaXpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerTemas21(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_TEMAS_REPO21,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener subtemaxtema reportes ip
     *
     * @param para String que contiene la información de para
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-subtemaXtema-reportes-ip/{para}")
    @ResponseBody
    public GenericoDTO obtenerSubtemas21(@PathVariable("para") String para) {
        GenericoDTO res = listaGenerico.post(
                para,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SUBTEMAS_REPO21,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener ubicacionxpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-ubicacionXpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerUbicaciones21(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_UBICACIONES_REPO21,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener vigenciaxpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-vigenciaXpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerVigencias22(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VIGENCIAS_REPO22,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener nivel2xpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-nivel2Xpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerNivel2_23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVEL2_X_PDD_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener regionxpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-regionXpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerRegion23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGION_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener ocad reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-ocad-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerOcad23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OCAD_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener bpin reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-bpin-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerBpin23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_BPIN_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener proyecto_sgr reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-proyecto_sgr-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerProyect23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PROY_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener sector_sgr reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-sector_sgr-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerSector23(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_SECTOR_REPO23,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener indicadores xpdd reportes ip
     *
     * @param idPdd String que contiene el identificador del pdd
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-indicadoresXpdd-reportes-ip/{idPdd}")
    @ResponseBody
    public GenericoDTO obtenerIndicadores24(@PathVariable("idPdd") String idPdd) {
        GenericoDTO res = listaGenerico.post(
                idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_INDICADOR_REPO24,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener vigencias xpdl reportes ip
     *
     * @param idPdl String que contiene el identificador del pdl
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-vigenciasXpdl-reportes-ip/{idPdl}")
    @ResponseBody
    public GenericoDTO obtenerVigencias25(@PathVariable("idPdl") String idPdl) {
        GenericoDTO res = listaGenerico.post(
                idPdl,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VIGENCIAS_REPO25,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener nivel tres (3) xpdd reportes ip
     *
     * @param idNivel2 String que contiene información del nivel dos (2)
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-nivel3Xpdd-reportes-ip/{idNivel2}")
    @ResponseBody
    public GenericoDTO obtenerNivel3_26(@PathVariable("idNivel2") String idNivel2) {
        GenericoDTO res = listaGenerico.post(
                idNivel2,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_NIVEL3_REPO26,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener pdd saliente reportes ip
     *
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-pdd-saliente-reportes-ip")
    @ResponseBody
    public GenericoDTO obtenerPddSaliente20() {
        GenericoDTO res = listaGenerico.post(
                null,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDS_REPO20,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener pdd entrante reportes ip
     *
     * @param idPddS String que contiene el identificador del pdds
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-pdd-entrante-reportes-ip/{idPddS}")
    @ResponseBody
    public GenericoDTO obtenerPddEntrante20(@PathVariable("idPddS") String idPddS) {
        GenericoDTO res = listaGenerico.post(
                idPddS,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_PDDE_REPO20,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener entidades amortiz reportes ip
     *
     * @param para String que contiene información de para
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/obtener-entidades-amortiz-reportes-ip/{para}")
    @ResponseBody
    public GenericoDTO obtenerEntidades20(@PathVariable("para") String para) {
        GenericoDTO res = listaGenerico.post(
                para,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO20,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para obtener entidades afs
     *
     * @return objeto entidades con la información correspondiente
     */
    @GetMapping("/obtener-entidades-afs")
    @ResponseBody
    public List<EntidadSeguridadDTO> obtenerEntidadesAFS() {
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = api.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                }, NHSPDDConstantes.TIPO_SEGURIDAD);
        return entidades.getObjetos();
    }

    /**
     * Implementación del metodo para insertar entidades temp
     *
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/insertar-entidades-temp")
    @ResponseBody
    public GenericoDTO insertarEntidadesTemp() {
        GenericoDTO res = listaGenerico.post(
                null,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_INSERTAR_ENTIDADES_TEMP,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

    /**
     * Implementación del metodo para eliminar entidades temp
     *
     * @param tabla String que contiene información de la tabla
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/eliminar-entidades-temp/{tabla}")
    @ResponseBody
    public GenericoDTO eliminarEntidadesTemp(@PathVariable("tabla") String tabla) {
        GenericoDTO res = listaGenerico.post(
                tabla,
                new ParameterizedTypeReference<GenericoDTO>() {
                },
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ENTIDADES_TEMP,
                NHSPDDConstantes.TIPO_CORE
        );
        return res;
    }

}

