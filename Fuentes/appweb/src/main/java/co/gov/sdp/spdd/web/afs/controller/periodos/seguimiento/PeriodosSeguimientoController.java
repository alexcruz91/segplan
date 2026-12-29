package co.gov.sdp.spdd.web.afs.controller.periodos.seguimiento;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para PeriodosSeguimientoController
 * @author eleal@sumset.com
 * @version 1.0 08/10/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PeriodosSeguimientoController {

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private MetodosRest<ParametroGeneralDTO> parametroGeneralRest;

    @Autowired
    private MetodosRest<PaAfsPlanificacionDTO> paAfsPlanificacionRest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioLsRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Value("${ROL_AFS}")
    private String rolAdminAfs;

    /**
     * Implementación del metodo para administrar planificaciones
     * @param model                         modelo necesario para la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto
     * @param tokenSesionSeguridad          String con información del token session de seguridad
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param rolDetalle                    RolDetalle Listado de roles con Detalle para realizar la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/administrar-planificaciones")
    public String administrarPlanificaciones(
            Model model, @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, HttpServletRequest request,
            RedirectAttributes redirectAttributes,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle) {

        boolean tienePermisosCrearPlanificacion = false;
        boolean tienePermisosModificarPlanificacion = false;

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getNombre() != null &&
                    respuestaAutenticacion.getListaPermisos().get(i).getNombre().equals(NHSPDDConstantes.PERMISO_MODIFICAR_PLANIFICACION)) {
                tienePermisosModificarPlanificacion = true;
            } else if (respuestaAutenticacion.getListaPermisos().get(i).getNombre() != null &&
                    respuestaAutenticacion.getListaPermisos().get(i).getNombre().equals(NHSPDDConstantes.PERMISO_CREAR_PLANIFICACION)) {
                tienePermisosCrearPlanificacion = true;
            }
        }

        if (tienePermisosCrearPlanificacion || tienePermisosModificarPlanificacion) {
            listaGenerico.agregarToken(tokenSesionSeguridad);

            PddDTO pdd2 = new PddDTO();
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(pdd2);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            GenericoDTO pdd = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);

            PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                    new ParameterizedTypeReference<PddDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            GenericoDTO listaSimpleTipoPlan = listaGenerico.get("/administracion_lista_simple/obtener_argumento/TipoPlan",
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            GenericoDTO listaSimpleTipoSeguimiento = listaGenerico.get(
                    "/administracion_lista_simple/obtener_argumento/TipoSeguimiento",
                    new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ParametroGeneralDTO parametroGeneralAnioVigente = parametroGeneralRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                            .concat(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE),
                    new ParameterizedTypeReference<ParametroGeneralDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            List<Long> anioVigente = new ArrayList<>();
            anioVigente.add(Long.valueOf(parametroGeneralAnioVigente.getArgumento()));
            anioVigente.add(Long.parseLong(parametroGeneralAnioVigente.getArgumento()) + 1L);

            ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO reglaNegocioTipoPlanDistrital = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO reglaNegocioProcesoProgramacion = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO reglaNegocioProcesoSeguimiento = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO reglaNegocioProcesoPoai = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO reglaNegocioTipoSeguimientoCompleto = reglaNegocioLsRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            .concat(NHSPDDConstantes.REGLA_LS_TIPO_SEGUIMIENTO_COMPLETO),
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            model.addAttribute("allTipoSeguimiento", listaSimpleTipoSeguimiento.getLstObjectsDTO());
            model.addAttribute("allTipoPlan", listaSimpleTipoPlan.getLstObjectsDTO());
            model.addAttribute("pddVigente", pdd.getLstObjectsDTO());
            model.addAttribute("pddVigenteReal", pddVigente);
            model.addAttribute("vigencias", anioVigente);
            model.addAttribute("tipoPlanLocal", reglaNegocioTipoPlanLocal);
            model.addAttribute("tipoPlanDistrital", reglaNegocioTipoPlanDistrital);
            model.addAttribute("procesoProgramacion", reglaNegocioProcesoProgramacion);
            model.addAttribute("procesoSeguimiento", reglaNegocioProcesoSeguimiento);
            model.addAttribute("procesoPoai", reglaNegocioProcesoPoai);
            model.addAttribute("tipoSeguimientoCompleto", reglaNegocioTipoSeguimientoCompleto);
            model.addAttribute("tienePermisosCrearPlanificacion", tienePermisosCrearPlanificacion);
            model.addAttribute("tienePermisosModificarPlanificacion", tienePermisosModificarPlanificacion);

            return "afs/periodos-seguimiento/administrar-planificaciones.html";
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para administrar planificaciones tabla planificacion
     * @param draw            int que sirve para ejecutar la consulta
     * @param start           int que indica el numero de registro donde va a retornar la consulta
     * @param length          int cantidad de registos a retornar
     * @param req             peticion http del cliente
     * @return una respuesta HTTP con la informacion de la lista de planificaciones
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/administrar-planificaciones-tabla-planificacion")
    public ResponseEntity obtenerTodasPlanificacionesPAConPddVigente(@RequestParam("draw") int draw,
                                                                     @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req) {

        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            paAfsPlanificacionDTO.setVigencia(null);
        } else {
            try {
                paAfsPlanificacionDTO.setVigencia(Long.valueOf(search0));
            } catch (Exception e) {
                paAfsPlanificacionDTO.setVigencia(Long.MIN_VALUE);
            }
        }
        if (search1.equals("")) {
            paAfsPlanificacionDTO.setNombrePlanDesarrollo(null);
        } else {
            paAfsPlanificacionDTO.setNombrePlanDesarrollo(search1);
        }
        if (search2.equals("")) {
            paAfsPlanificacionDTO.setResultadoLsTipoPlan(null);
        } else {
            paAfsPlanificacionDTO.setResultadoLsTipoPlan(search2);
        }
        if (search3.equals("")) {
            paAfsPlanificacionDTO.setResultadoLsProceso(null);
        } else {
            paAfsPlanificacionDTO.setResultadoLsProceso(search3);
        }
        if (search4.equals("")) {
            paAfsPlanificacionDTO.setFechaReporte(null);
        } else {
            paAfsPlanificacionDTO.setFechaReporte(search4);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            paAfsPlanificacionDTO.setTamanioPagina(Integer.MAX_VALUE);
            paAfsPlanificacionDTO.setPagina(0);
        } else {
            paAfsPlanificacionDTO.setTamanioPagina(length);
            paAfsPlanificacionDTO.setPagina(pageNo - 1);
        }

        paAfsPlanificacionDTO.setColumnaOrdenar(name);
        paAfsPlanificacionDTO.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(paAfsPlanificacionDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            paAfsPlanificacionDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PeriodosSeguimientoController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_PA_AFS_PLANIFICACION_CON_PDD_VIGENTE,
                NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PaAfsPlanificacionDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PaAfsPlanificacionDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para registrar planificacion
     * @param paAfsPlanificacionDTO     objeto PaAfsPlanificacionDTO
     * @param usuarioSesion             String con información del usuario de sesión
     * @return objeto paAfsPlanificacionRest con la información correspondiente
     */
    @PostMapping("/registrar_planificacion")
    @ResponseBody
    public PaAfsPlanificacionDTO registrarPlanificacion(PaAfsPlanificacionDTO paAfsPlanificacionDTO,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paAfsPlanificacionRest.agregarUsuario(usuarioSesion);
        // registrar
        if (paAfsPlanificacionDTO.getIdPlanificacion() == null) {

            String parametro = "";

            try {
                parametro = mapper.writeValueAsString(paAfsPlanificacionDTO);
            } catch (JsonProcessingException e) {

                e.printStackTrace();
            }

            return paAfsPlanificacionRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanificacionDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_REGISTRAR_PA_AFS_PLANIFICACION,
                    NHSPDDConstantes.TIPO_CORE);
        } else {
            return paAfsPlanificacionRest.put(paAfsPlanificacionDTO, PaAfsPlanificacionDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_ACTUALIZAR_PA_AFS_PLANIFICACION,
                    NHSPDDConstantes.TIPO_CORE);
        }

    }

    /**
     * Implementación del metodo para obtener consecutivo planificacion
     * @return PaAfsPlanificacionDTO correspondiente
     */
    @GetMapping("/obtener-consecutivo-planificacion")
    @ResponseBody
    public PaAfsPlanificacionDTO obtenerConsecutivo() {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        GenericoDTO listaconsecutivoPlanificacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_PA_AFS_PLANIFICACION_ORDEN_CONSECUTIVO_DESC,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        long consecutivo;
        TypeReference<List<PaAfsPlanificacionDTO>> typePaAfsPlanificacionDTO = new TypeReference<List<PaAfsPlanificacionDTO>>() {
        };
        List<PaAfsPlanificacionDTO> conseciutivoPlanificacion = mapper
                .convertValue(listaconsecutivoPlanificacion.getLstObjectsDTO(), typePaAfsPlanificacionDTO);
        if (!conseciutivoPlanificacion.isEmpty()) {
            consecutivo = conseciutivoPlanificacion.get(0).getConsecutivo() + 1L;
            respuesta.setConsecutivo(consecutivo);
        } else {
            consecutivo = 1L;
            respuesta.setConsecutivo(consecutivo);
        }
        return respuesta;
    }

    /**
     * Implementación del metodo para obtener lista simple planificacion por idPlanDesarrollo y idLsTipoPlan
     * @param idPlanDesarrollo      Long con información del idPlanDesarrollo
     * @param idLsTipoPlan          Long con información del idLsTipoPlan
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener-lista_simple-planificacion/{idPdd}/{idLsTipoPlan}")
    @ResponseBody
    public GenericoDTO obtenerListaSimpleProceso(@PathVariable("idPdd") Long idPlanDesarrollo,
                                                 @PathVariable("idLsTipoPlan") Long idLsTipoPlan) {

        return listaGenerico.get(
                "/paafsplanificacion/validacion_select_tipo_proceso/" + idPlanDesarrollo + "/" + idLsTipoPlan,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar preiodos seguimiento
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/preiodosseguimientocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
