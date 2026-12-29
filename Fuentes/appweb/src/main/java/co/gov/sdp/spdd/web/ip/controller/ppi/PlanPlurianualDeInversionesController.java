package co.gov.sdp.spdd.web.ip.controller.ppi;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para plan plurianual de inversiones
 * @author eleal@sumset.com
 * @version 1.0 14/07/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PlanPlurianualDeInversionesController {

    @Value("${ROL_AFS}")
    private String rolAdmin;

    @Autowired
    MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PddMpEntidadDTO> restPddMpEntidadDTO;

    @Autowired
    private MetodosRest<PddMetaProductoDTO> restPddMetaProductoDTO;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    /**
     * Implementación del metodo para ver planes plurianual inversiones
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios
     *                                      para la consulta
     * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
     */
    @GetMapping("/ver-planes-plurianual-inversiones")
    public String verPlanesPluriAnualInversiones(Model model,
                                                 @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion,
                                                 @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                                 @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                                 @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
                                                 RedirectAttributes redirectAttributes) {

        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
                    && request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                ReglaNegocioLsDTO estadoPddBlo = reglaNegocioRest.get(
                        NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDD_ESTADO_BLOQUEADO",
                        new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);


                model.addAttribute("idLsEstadoBlo", estadoPddBlo.getValor());
                model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());

                return "ip/plan-plurianual-de-inversiones/consultar-planes-plurianual-inversion.html";
            }
        }
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
        return NHSPDDConstantes.REDIRECT_HOME;
    }

    /**
     * Implementación del metodo para bloquear meta producto ppi
     * @param idPdd             Long que contiene el identificador ppd
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto metaProductos con la información correspondiente
     */
    @PostMapping("/bloquear-meta-producto-ppi/{idPdd}")
    @ResponseBody
    public GenericoDTO bloquearPPI(@PathVariable("idPdd") Long idPdd,
                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        GenericoDTO metaProductos = listaGenerico.get(
                "/ipplandistrital/obtener_todos_meta_producto_por_dos_rutas/" + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        TypeReference<List<PddMetaProductoDTO>> typePddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
        };
        List<PddMetaProductoDTO> listaPddMetaProductos = mapper.convertValue(metaProductos.getLstObjectsDTO(),
                typePddMetaProductoDTO);

        restPddMetaProductoDTO.agregarUsuario(usuarioSesion);
        for (int i = 0; i < listaPddMetaProductos.size(); i++) {
            listaPddMetaProductos.get(i).setBloqueaPpi(1L);
            restPddMetaProductoDTO.put(listaPddMetaProductos.get(i), PddMetaProductoDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_PRODUCTO,
                    NHSPDDConstantes.TIPO_CORE);
        }
        return metaProductos;
    }

    /**
     * Implementación del metodo para obtener plan plurianualidad pdd
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
     *                                      realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
     *                                      realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param pddDTO                        objeto PddDTO
     * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return vista ip/plan-plurianual-de-inversiones/ver-plan-plurianualidad-pdd.html
     */
    @GetMapping("/obtener-plan-plurianualidad-pdd")
    public String obtenerPlanPlurianualidadPdd(Model model,
                                               @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, PddDTO pddDTO,
                                               RedirectAttributes redirectAttributes) {
        model.addAttribute("pddDTO", pddDTO);
        model.addAttribute("rolAdmin", rolAdmin);
        redirectAttributes.addFlashAttribute("pddDTO", pddDTO);
        model.addAttribute("rolUsuario", respuestaAutenticacion);
        redirectAttributes.addFlashAttribute("rolAdmin", rolAdmin);
        redirectAttributes.addFlashAttribute("rolUsuario", respuestaAutenticacion);

        GenericoDTO entidadesBD = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
        model.addAttribute("listaEntidadesNoAl", entidadesBD.getLstObjectsDTO());

        return "ip/plan-plurianual-de-inversiones/ver-plan-plurianualidad-pdd.html";
    }

    /**
     * Implementación del metodo para consultar entidades por meta producto
     * @param idMetaProducto        Long que contiene el identificador para Meta producto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-entidades-por-meta-producto/{idMetaPorducto}")
    @ResponseBody
    public GenericoDTO consultarEntidadesMeptaProducto(@PathVariable("idMetaPorducto") Long idMetaProducto) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_todos_pdd_mp_entidad_y_anualizacion_por_id_meta_producto/" + idMetaProducto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar anualizaciones ppi
     * @param peticion          objeto PddMpEntidadDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddMpEntidadDTO con la información correspondiente
     */
    @PostMapping("eliminar-anualizaciones-ppi")
    @ResponseBody
    public PddMpEntidadDTO eliminarAnualizacionPPI(PddMpEntidadDTO peticion,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restPddMpEntidadDTO.agregarUsuario(usuarioSesion);
        return restPddMpEntidadDTO.post(parametro, new ParameterizedTypeReference<PddMpEntidadDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para anualizar entidades ppi
     * @param pddMpEntidadDTO       objeto PddMpEntidadDTO
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restPddMpEntidadDTO con la información correspondiente
     */
    @PostMapping("anualizar-entidades-ppi")
    @ResponseBody
    public PddMpEntidadDTO anualizarEntidadesPPI(PddMpEntidadDTO pddMpEntidadDTO,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {
        pddMpEntidadDTO.setEstado(1L);
        String parametro = "";
        restPddMpEntidadDTO.agregarUsuario(usuarioSesion);
        try {
            parametro = mapper.writeValueAsString(pddMpEntidadDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        if (pddMpEntidadDTO.getIdMpEntidad() != null) {
            return restPddMpEntidadDTO.put(pddMpEntidadDTO, PddMpEntidadDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI,
                    NHSPDDConstantes.TIPO_CORE);
        } else {
            return restPddMpEntidadDTO.post(parametro, new ParameterizedTypeReference<PddMpEntidadDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI,
                    NHSPDDConstantes.TIPO_CORE);
        }
    }

    /**
     * Implementación del metodo para listar meta productos
     * @param draw          int que sirve para ejecutar la consulta
     * @param start         int que indica el numero de registro donde va a retornar la consulta
     * @param length        int cantidad de registos a retornar
     * @param req           peticion http del cliente
     * @param idppd         Long que contiene el identificador ppd
     * @return una respuesta HTTP con la informacion de la lista Meta productos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/lista-meta-productos-by-page/{idPlanDesarrollo}")
    public ResponseEntity listarMetaProducto(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                             @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idPlanDesarrollo") Long idppd) {

        PddMetaProductoDTO pddMetaProducto = new PddMetaProductoDTO();
        pddMetaProducto.setIdPlanDesarrollo(idppd);

        String sSearch0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (sSearch0.equals("")) {
            pddMetaProducto.setComplemento(null);
        } else {
            pddMetaProducto.setComplemento(sSearch0);
        }
        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddMetaProducto.setTamanioPagina(Integer.MAX_VALUE);
            pddMetaProducto.setPagina(pageNo - 1);
        } else {
            pddMetaProducto.setTamanioPagina(length);
            pddMetaProducto.setPagina(pageNo - 1);
        }
        pddMetaProducto.setColumnaOrdenar(name);
        pddMetaProducto.setTipoOrden(sortDir);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddMetaProducto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddMetaProductoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddMetaProductoDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para consultar metas de producto por identificador pdd
     * @param idPdd     Long que contiene el identificador Pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultar-metas-de-producto-por-id-pdd/{idPdd}")
    @ResponseBody
    public GenericoDTO consultarMetaProductosPorIdPdd(@PathVariable("idPdd") Long idPdd) {
        return listaGenerico.get(
                "/ipplandistrital/obtener_todos_meta_producto_por_dos_rutas/" + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para validar meta producto sin presupuesto por idPdd
     * @param idPdd     Long que contiene el identificador Pdd
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/validar-meta-producto-sin-presupuesto-por-idPdd/{idPdd}")
    @ResponseBody
    public GenericoDTO validarPresupuestoMetaProductoPorIdPdd(@PathVariable("idPdd") Long idPdd) {
        return listaGenerico.get(
                "/ipplandistrital/validar_pddmetaproducto_sin_presupuesto/" + idPdd,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para bloquear plan plurianual de inversiones
     * @param idPdd     Long que contiene el identificador Pdd
     * @return objeto restPddMetaProductoDTO con la información correspondiente
     */
    @GetMapping("/bloquear_plan_plurianual_de_inversiones/{idPdd}")
    @ResponseBody
    public PddMetaProductoDTO obtenerMetaProductoPorId(@PathVariable("idMetaProducto") Long idPdd) {
        return restPddMetaProductoDTO.get("/ipplandistrital/bloquear_plan_plurianual_de_inversiones/" + idPdd,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener nivel atributos por nivel
     * @param peticion      objeto PddNivelAtributoDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_nivel_atributos_por_nivel")
    @ResponseBody
    public GenericoDTO obtenerNivelAtributosPorIdNive(PddNivelAtributoDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar plan plurianual de inversiones
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/planplurianualdeinversionescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
