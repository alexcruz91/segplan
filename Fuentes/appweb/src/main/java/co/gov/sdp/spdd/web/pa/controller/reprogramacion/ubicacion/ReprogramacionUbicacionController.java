package co.gov.sdp.spdd.web.pa.controller.reprogramacion.ubicacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.EntidadesPAUtil;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion ubicacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/01/2021
 */

@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "codigoUsuario", "rolDetalle", "capitulo",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})

public class ReprogramacionUbicacionController {

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddDTO> pddRest;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    MetodosRest<ParametroGeneralDTO> parametroRest;

    @Autowired
    private MetodosRest<EntidadDTO> listaEntidad;

    @Autowired
    private MetodosRest<PaActUbiEtarioAnualDTO> listaPaActUbiEtarioAnualDTO;

    @Autowired
    private MetodosRest<PaActUbiEtarioGrupoDTO> listaPaActUbiEtarioGrupoDTO;

    @Autowired
    private MetodosRest<PaActUbiPoliticaDTO> listaPaActUbiPoliticaDTO;

    @Autowired
    private MetodosRest<PaActUbiEquipamentoDTO> listaPaActUbiEquipamentoDTO;

    @Autowired
    private MetodosRest<PaActUbiEtarioDTO> paActUbiEtarioRest;

    @Value("${CODIGO_INTERNO}")
    private String codInterno;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Value("${URL_VISOR_PA}")
    private String urlVisorPA;

    @Value("${URL_IR_VISOR}")
    private String urlIrVisorPA;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    private EntidadesPAUtil entidadesPAUtil;

    /**
     * Implementación del metodo para reprogramacion actualizacion ubicacion
     *
     * @param model                modelo necesario para la consulta
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la Seguridad de la consulta
     * @param idCapitulo           String que contiene el identificador del capitulo
     * @return redireccion a la ruta consultar-reprogramacion-actualizacion-ubicacion
     */
    @GetMapping("/reprogramacion-actualizacion-ubicacion/{id}")
    public String reprogramacionUbicacionController(Model model,
                                                    @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                    @PathVariable("id") String idCapitulo) {

        listaGenerico.agregarToken(tokenSesionSeguridad);
        model.addAttribute("capitulo", idCapitulo);
        return "redirect:/consultar-reprogramacion-actualizacion-ubicacion";

    }

    /**
     * Implementación del metodo para consultar reprogramacion actualizacion ubicacion
     *
     * @param tokenSesionSeguridad   String que contiene el token de Sesion para la Seguridad de la consulta
     * @param rolDetalle             lista RolDetalle Listado de roles con Detalle para realizar
     *                               la consulta
     * @param model                  modelo necesario para la consulta
     * @param codigoEntidadUsuario   String que contiene el codigo de Entidad del Usuario para
     *                               realizar la consulta
     * @param respuestaAutenticacion objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param idCapitulo             String que contiene el identificador del capitulo
     * @param usuarioSesion          String que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param redirectAttributes     objeto RedirectAttributes que contiene atributos necesarios
     *                               para la consulta
     * @return vista pa/reprogramacion/reprogramacion-ubicacion/seleccionar-proyecto.html
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @GetMapping("/consultar-reprogramacion-actualizacion-ubicacion")
    public String reprogramacionActualizacionUbicacionController(
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle, Model model,
            @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
            @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
            @ModelAttribute("capitulo") String idCapitulo, @ModelAttribute("usuarioSesion") String usuarioSesion,
            RedirectAttributes redirectAttributes) throws JsonProcessingException {

        boolean esAdmin = false;
        boolean esProfesional = false;
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolProfesional)) {
                esProfesional = true;
            }
            if (rolDetalle2.getAuthority().contains(rolAdmin)) {
                esAdmin = true;
            }
        }
        ReglaNegocioLsDTO reglaSuspendida = reglaNegocioRest.get("/administracion_lista_simple/obtener_regla_negocio_ls_llave/PA_ACTIVIDAD_ASOCIADA_SUSPENDIDA"
                , new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO reglaFinalizadoNoContinua = reglaNegocioRest.get("/administracion_lista_simple/obtener_regla_negocio_ls_llave/PA_ACTIVIDAD_ASOCIADA_NO_CONTINUA"
                , new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO reglaFinalizadoCumplimiento = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_ACT_FINALIZADO_CUMPLIMIENTO
                , new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("reglaSuspendidad", reglaSuspendida.getValor());
        model.addAttribute("reglaFinalizadoNoContinua", reglaFinalizadoNoContinua.getValor());
        model.addAttribute("reglaFinalizadoCumplimiento", reglaFinalizadoCumplimiento.getValor());
        ParametroGeneralDTO anioVigente = parametroRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE
                        + NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE,
                new ParameterizedTypeReference<ParametroGeneralDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("anioVigente", anioVigente.getArgumento());
        model.addAttribute("esProfesional", esProfesional);
        model.addAttribute("esAdmin", esAdmin);
        GenericoDTO categoriasEquipamento = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("categoriasEquipamento", categoriasEquipamento.getLstObjectsDTO());

        GenericoDTO gruposEtarios = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("listaGruposEtarios", gruposEtarios.getLstObjectsDTO());
        GenericoDTO listaEstadosPa = listaGenerico.get(
                "/administracion_lista_simple/obtener_argumento/EstadosActividadPlanAccion",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        GenericoDTO listaSectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());
        model.addAttribute("listaEstadosPA", listaEstadosPa.getLstObjectsDTO());
        ReglaNegocioLsDTO tipoAnualizacionActividad = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

        ReglaNegocioLsDTO tipoPoblacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_POBLACION_INDIRECTA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {

                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO tipoProgramacion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO estadoEjecucion = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipologiaSuma = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PA_ACT_UBI_ETARIO_ANUAL_SUMA",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipologiaCreciente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CRECI,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipologiaDecreciente = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_DECRE,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("tipologiaSuma", tipologiaSuma.getValor());
        model.addAttribute("tipologiaDecreciente", tipologiaDecreciente.getValor());
        model.addAttribute("tipologiaCreciente", tipologiaCreciente.getValor());

        ReglaNegocioLsDTO gestionRecursos = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_GESTION_RECURSOS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO gestionProductos = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_GESTION_PRODUCTOS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO gestionEjecucionReserva = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_EJECUCION_RESERVAS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        ReglaNegocioLsDTO gestionEntregaProducto = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ENTREGA_PRODUCTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionGestionRecursos = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_GESTION_RECURSOS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionGestionProductos = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_GESTION_PRODUCTOS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionEjecucionReservas = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_EJECUCION_RESERVAS,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionEntregaProducto = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ENTREGA_PRODUCTO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionVigenciaPosterior = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_PROGRAMADO_POSTERIOR,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoProgramacionNormal = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_PROGRAMACION_NORMAL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("relgaEjecucion", estadoEjecucion.getValor());
        model.addAttribute("tipoAnualizacionActividad", tipoAnualizacionActividad.getValor());
        model.addAttribute("reglaPoblacion", tipoPoblacion.getValor());
        model.addAttribute("reglaProgramacion", tipoProgramacion.getValor());
        model.addAttribute("tipoProgramacionNormal", tipoProgramacionNormal.getValor());
        model.addAttribute("tipoProgramacionEjecucionReservas", tipoProgramacionEjecucionReservas.getValor());
        model.addAttribute("tipoProgramacionEntregaProducto", tipoProgramacionEntregaProducto.getValor());
        model.addAttribute("tipoProgramacionGestionProductos", tipoProgramacionGestionProductos.getValor());
        model.addAttribute("tipoProgramacionGestionRecursos", tipoProgramacionGestionRecursos.getValor());
        model.addAttribute("tipoProgramacionVigenciaPosterior", tipoProgramacionVigenciaPosterior.getValor());

        model.addAttribute(NHSPDDConstantes.ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO, listaSectores.getLstObjectsDTO());

        model.addAttribute("reglaRecursos", gestionRecursos.getValor());
        model.addAttribute("reglaProductos", gestionProductos.getValor());
        model.addAttribute("reglaEjecucionReservas", gestionEjecucionReserva.getValor());
        model.addAttribute("reglaEntregaProducto", gestionEntregaProducto.getValor());
        model.addAttribute("reglaProductos", gestionProductos.getValor());

        GenericoDTO listaTipologiaPoblacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPOLOGIA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("listaTopologia", listaTipologiaPoblacion.getLstObjectsDTO());

        EntidadDTO enti;
        ReglaNegocioLsDTO clasificacionAL = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("AL", clasificacionAL.getValor());
        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        UsuarioEntidadDTO usuario = new UsuarioEntidadDTO();
        usuario.setCodigoUsuarioBusqueda(usuarioSesion);
        String parametro = mapper.writeValueAsString(usuario);
        GenericoDTO listaEntidades = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO,
                NHSPDDConstantes.TIPO_CORE);

        GenericoDTO paValidarIngresoDTO = new GenericoDTO();
        paValidarIngresoDTO.setRolusuario(respuestaAutenticacion.getCodigoRol());
        if (idCapitulo.equals("1")) {
            paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
        } else {
            paValidarIngresoDTO.setTipoPlanAccion(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);
        }

        paValidarIngresoDTO.setLstObjectsDTO(listaEntidades.getLstObjectsDTO());
        PddDTO pddVigente = pddRest.get(NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE,
                new ParameterizedTypeReference<PddDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
        paValidarIngresoDTO.setIdPlanDesarrollo(pddVigente.getIdPlanDesarrollo());

        String parametro2 = mapper.writeValueAsString(paValidarIngresoDTO);
        GenericoDTO respuestaValidacion = listaGenerico.post(parametro2, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO,
                NHSPDDConstantes.TIPO_CORE);

        if (respuestaValidacion.getLstObjectsDTO() == null || respuestaValidacion.getLstObjectsDTO().isEmpty()) {
            model.addAttribute("messagePermisosNew", "De acuerdo con la planificación del sistema para la opción, no se encuentra dentro del tiempo habilitado para el ingreso de información.");
        }

        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = entidadesPAUtil.obtenerEntidadesParaAsignarPA(usuarioSesion);
        model.addAttribute("entidades", listaUsuarioEntidadDTO);

        model.addAttribute("clasificacion", enti.getStringClasificacion());
        PdlDTO pdlDTO = new PdlDTO();
        pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
        pdlDTO.setPagina(0);
        parametro = mapper.writeValueAsString(pdlDTO);
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL, NHSPDDConstantes.TIPO_CORE);
        PddDTO pdd = new PddDTO();
        parametro = mapper.writeValueAsString(pdd);

        GenericoDTO listaPDD = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA, NHSPDDConstantes.TIPO_CORE);
        model.addAttribute("listaPDD", listaPDD.getLstObjectsDTO());
        model.addAttribute("listaPdl", res.getLstObjectsDTO());

        model.addAttribute("clasificacion", enti.getIdLsClasificacion());

        if (codigoEntidadUsuario.equals(NHSPDDConstantes.CODIGO_USUARIO_INTERNO_VALIDACION)) {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_POR_ID + codInterno,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        } else {
            enti = listaEntidad.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE + codigoEntidadUsuario,
                    new ParameterizedTypeReference<EntidadDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
        }
        model.addAttribute("esUsuarioAlcaldia", enti.getIdLsClasificacion().equals(clasificacionAL.getValor()));

        model.addAttribute("visor", urlVisorPA);
        model.addAttribute("irVisor", urlIrVisorPA);
        model.addAttribute("token", tokenSesionSeguridad);
        model.addAttribute("usuario", usuarioSesion);

        boolean tienePermisosRegistrarTransversales = false;
        for (int j = 0; j < respuestaAutenticacion.getListaPermisos().size(); j++) {
            if (respuestaAutenticacion.getListaPermisos().get(j).getNombre() != null &&
                    respuestaAutenticacion.getListaPermisos().get(j).getNombre().equals(NHSPDDConstantes.PERMISO_REGISTRAR_TRANSVERSALES_PA)) {
                tienePermisosRegistrarTransversales = true;
                break;
            }
        }
        model.addAttribute("tienePermisosRegistrarTransversales", tienePermisosRegistrarTransversales);

        return "pa/reprogramacion/reprogramacion-ubicacion/seleccionar-proyecto.html";

    }

    /**
     * Implementación del metodo para consultar actividades asociadas por proyecto de inversion seguimiento
     *
     * @param idProyInv              Long que contiene el identificador del proyecto de inversion
     * @param idPlanAperturaAnterior Long que contiene el identificador del plan de apertura anterior
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-actividades-asociadas-por-proy-inversion-seguimiento/{id}/{idPlanAperturaAnterior}")
    @ResponseBody
    public GenericoDTO consultarActividadesAsociadasPorProyInversionSeguimiento(
            @PathVariable("id") Long idProyInv, @PathVariable("idPlanAperturaAnterior") Long idPlanAperturaAnterior) {
        return listaGenerico.get("/pareprogramacion/consultar_act_asociadas_por_pi/" + idProyInv + "/" + idPlanAperturaAnterior,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar anualizacion grupo etario reprogramacion
     *
     * @param peticion      objeto PaActUbiEtarioAnualDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioAnualDTO con la información correspondiente
     */
    @PostMapping("/eliminar-anualizacion-grupo-etario-reprogramacion")
    @ResponseBody
    public PaActUbiEtarioAnualDTO eliminarAnualizacionGrupoEtarioReprogramacion(PaActUbiEtarioAnualDTO peticion,
                                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioAnualDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioAnualDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioAnualDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_ANUA_GRUPO_ETARIO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar gscs poblacion reprogramacion
     *
     * @param peticion      objeto PaActUbiEtarioGrupoDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaPaActUbiEtarioGrupoDTO con la información correspondiente
     */
    @PostMapping("/eliminar-gscs-poblacion-reprogramacion")
    @ResponseBody
    public PaActUbiEtarioGrupoDTO eliminarGSCSPoblacionReprogramacion(PaActUbiEtarioGrupoDTO peticion,
                                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
        }
        listaPaActUbiEtarioGrupoDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEtarioGrupoDTO.post(parametro, new ParameterizedTypeReference<PaActUbiEtarioGrupoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_CGS_POBLACION_REPROGRAMACION,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa act ubi politica reprogramacion
     *
     * @param idPaActUbiPolitica  Long que contiene el identificador de pa act ubi politica
     * @param idPaUbicacion       Long que contiene el identificador de pa ubicación
     * @param idProyInv           Long que contiene el identificador del proyecto de inversion
     * @param tipoPlanAccion      String que contiene la información del tipo del plan de accion
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param planificacionActual Planificacion actual a filtrar
     * @return objeto listaPaActUbiPoliticaDTO con la información correspondiente
     */
    @GetMapping("/eliminar-pa-act-ubi-politica-reprogramacion/{id}/{id2}/{idProyInv}/{tipoPlanAccion}/{planificacionActual}")
    @ResponseBody
    public PaActUbiPoliticaDTO eliminarPaActUbiPoliticaReProgramacion(
            @PathVariable("id") Long idPaActUbiPolitica, @PathVariable("id2") Long idPaUbicacion,
            @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
            @PathVariable("planificacionActual") Long planificacionActual, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaPaActUbiPoliticaDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiPoliticaDTO.delete(
                "/pareprogramacion/eliminar_politica_publica/" + idPaActUbiPolitica + "/" + idPaUbicacion + "/" + idProyInv + "/" + tipoPlanAccion + "/" + planificacionActual,
                new ParameterizedTypeReference<PaActUbiPoliticaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar pa act ubi equipamento
     *
     * @param idUbiEquip          Long que contiene el identificador de ubi equipo
     * @param idPaUbicacion       Long que contiene el identificador de pa ubicacion
     * @param idProyInv           Long que contiene el identificador del proyecto de inversion
     * @param idPlanAccion        String que contiene el identificador del plan de accion
     * @param usuarioSesion       String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param planificacionActual Planificacion actual a filtrar
     * @return objeto listaPaActUbiEquipamentoDTO con la información correspondiente
     */
    @GetMapping("/eliminar-pa-act-ubi-equipamento/{id}/{id2}/{idProyInv}/{idPlanAccion}/{planificacionActual}")
    @ResponseBody
    public PaActUbiEquipamentoDTO eliminarPaActUbiEquipamento(
            @PathVariable("id") Long idUbiEquip, @PathVariable("id2") Long idPaUbicacion, @PathVariable("idProyInv") Long idProyInv,
            @PathVariable("idPlanAccion") String idPlanAccion, @PathVariable("planificacionActual") Long planificacionActual,
            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        listaPaActUbiEquipamentoDTO.agregarUsuario(usuarioSesion);
        return listaPaActUbiEquipamentoDTO.delete(
                "/pareprogramacion/eliminar_equipamento_ubi/" + idUbiEquip + "/" + idPaUbicacion + "/" + idProyInv + "/" + idPlanAccion + "/" + planificacionActual,
                new ParameterizedTypeReference<PaActUbiEquipamentoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar grupo etario
     *
     * @param idUbiEtario    Long que contiene el identificador de ubi etario
     * @param idProyInv      Long que contiene el identificador del proyecto de inversion
     * @param tipoPlanAccion String que contiene la información del tipo del plan de accion
     * @param usuarioSesion  String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto paActUbiEtarioRest con la información correspondiente
     */
    @GetMapping("/eliminar-etario-poblacion/{id}/{idProyInv}/{tipoPlanAccion}")
    @ResponseBody
    public PaActUbiEtarioDTO eliminarGrupoEtario(@PathVariable("id") Long idUbiEtario, @PathVariable("idProyInv") Long idProyInv, @PathVariable("tipoPlanAccion") String tipoPlanAccion,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {
        paActUbiEtarioRest.agregarUsuario(usuarioSesion);
        return paActUbiEtarioRest.delete("/pareprogramacion/eliminar_pa_act_ubi_etario_por_id/" + idUbiEtario + "/" + idProyInv + "/" + tipoPlanAccion, new ParameterizedTypeReference<PaActUbiEtarioDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar reprogramacion ubicacion
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/reprogramacionubicacioncleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
