package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.RolDetalle;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la cadena de valor
 *
 * @author eleal@sumset.com
 * @version 1.0 16/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle",
        "urlManualUsuario", "urlManualUsuarioPA", "urlManualUsuarioBP", "urlManualUsuarioIP", "urlManualUsuarioAFS"})
public class CadenaValorController {

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> listaProyecto;

    @Autowired
    private MetodosRest<BpProyInvEspecifDTO> restEspecifico;

    @Autowired
    private MetodosRest<BpProyInvMetaPlanDTO> restMeta;

    @Autowired
    private MetodosRest<BpProyInvProductoDTO> restProducto;

    @Autowired
    private MetodosRest<BpProyInvActividadDTO> restActividaad;

    @Autowired
    private MetodosRest<RespuestaDTO> restRespuesta;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> dto;

    @Autowired
    private BpUtil bpUtil;

    @Value("${ROL_AFS}")
    private String rolAfs;

    /**
     * Implementación del metodo para agregar editar objetivo general
     *
     * @param proyecto      objeto BpProyectoInversionDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @PostMapping("/agregarEditarObjetivoGeneral")
    @ResponseBody
    public BpProyectoInversionDTO editarObjetivoGeneral(BpProyectoInversionDTO proyecto,
                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaProyecto.agregarUsuario(usuarioSesion);
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        proyectoDto.setObjetivo(proyecto.getObjetivo());

        return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

    }


    /**
     * Implementación del metodo para agregar objetivo especifico cadena valor
     *
     * @param proyecto      objeto BpProyInvEspecifDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restEspecifico con la información correspondiente
     */
    @PostMapping("/agregarObjetivoEspecificoCadenaValor")
    @ResponseBody
    public BpProyInvEspecifDTO agregarObjetivoEspecifico(BpProyInvEspecifDTO proyecto,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            proyecto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, CadenaValorController.class);
        }
        restEspecifico.agregarUsuario(usuarioSesion);
        return restEspecifico.post(parametro, new ParameterizedTypeReference<BpProyInvEspecifDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_ESPECIF, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar todos los objetivos especificos por identificación del proyecto
     *
     * @param tokenSesionSeguridad String que contiene el token de Sesion para la Seguridad de la consulta
     * @param id                   String que contiene el identificador del proyecto
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/listarObjetivosEspecificosTodos/{idProyecto}")
    @ResponseBody
    public GenericoDTO consultarObjetivosEspecifico(
            @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, @PathVariable("idProyecto") String id) {
        dto.agregarToken(tokenSesionSeguridad);
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ESPECIFICO_ID_INVERSION + id,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Implementación del metodo para eliminar objetivo especifico cadena valor
     *
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param idEspecifico  String que contiene el identificador del objetivo especifico
     * @return respuesta de eliminación
     */
    @DeleteMapping("/eliminarObjEspecCadenaValor/{idEspecifico}")
    @ResponseBody
    public BpProyInvEspecifDTO eliminarObjEspecCadenaValor(@ModelAttribute("usuarioSesion") String usuarioSesion,
                                                           @PathVariable("idEspecifico") String idEspecifico) {
        restEspecifico.agregarUsuario(usuarioSesion);
        return restEspecifico.delete(NHSPDDConstantes.CORE_CONTROLLER_PETICION_ELIMINAR_BP_PROYECTO_ESPECIFICO_ID_INVERSION + idEspecifico,
                new ParameterizedTypeReference<BpProyInvEspecifDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Implementación del metodo para agregar meta plan cadenavalor
     *
     * @param meta          objeto BpProyInvMetaPlanDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restMeta con la información correspondiente
     */
    @PostMapping("/agregarMetaPlanCadenaValor")
    @ResponseBody
    public BpProyInvMetaPlanDTO registrarMetaPlan(BpProyInvMetaPlanDTO meta,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, CadenaValorController.class);
        }
        restMeta.agregarUsuario(usuarioSesion);
        if (meta.getIdProyMetaPlan() != null) {
            return restMeta.put(meta, BpProyInvMetaPlanDTO.class
                    , NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_META_PLAN, NHSPDDConstantes.TIPO_CORE);
        }
        return restMeta.post(parametro, new ParameterizedTypeReference<BpProyInvMetaPlanDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_META_PLAN, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar metas plan select cadena valor por identificación
     * del proyecto y por el código de entidad
     *
     * @param id     Long que contiene el identificador del proyecto
     * @param codigo String que contiene informacion sobre el codigo de entidad
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/consultarMetasPlanSelectCadenaValor/{idProyecto}/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO consultarMetasPlan(@PathVariable("idProyecto") String id, @PathVariable("codigoEntidad") String codigo) {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_META_PRODUCTO + id + "/" + codigo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar indicadores mp cadena valor por identificador
     * de la meta del producto y por código de entidad
     *
     * @param id     Long que contiene el identificador de la meta producto
     * @param codigo String que contiene informacion sobre el codigo de entidad
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/consultarIndicadoresMpCadenaValor/{idMetaProducto}/{codigoEntidad}")
    @ResponseBody
    public GenericoDTO consultarIndicadoresMetaPlan(@PathVariable("idMetaProducto") Long id, @PathVariable("codigoEntidad") String codigo) {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_META_PRODUCTO_INDICADOR + id + "/" + codigo,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    @DeleteMapping("/eliminarMetaPlanCadenaValor/{idProyMetaPlan}")
    @ResponseBody
    public BpProyInvMetaPlanDTO eliminarMetaPlan(@ModelAttribute("usuarioSesion") String usuarioSesion,
                                                 @PathVariable("idProyMetaPlan") String idProyMetaPlan) {
        restMeta.agregarUsuario(usuarioSesion);
        return restMeta.delete(NHSPDDConstantes.CORE_CONTROLLER_PETICION_ELIMINAR_BP_PROYECTO_INVERSION_META_PLAN + idProyMetaPlan,
                new ParameterizedTypeReference<BpProyInvMetaPlanDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para lista simple de denominacion de cadena
     *
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/listaSimpleDenominacionCadena")
    @ResponseBody
    public GenericoDTO selectListSimpleDenominacion() {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_DENOMINACION_ACTIVIDADES,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para lista simple unidad medida
     *
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/listaSimpleUnidadMedida")
    @ResponseBody
    public GenericoDTO selectListUnidadMedida() {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar metas de plan por identificador del
     * objetivo especifico de forma paginada
     *
     * @param id String que contiene el identificador del objetivo especifico
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/consultarMetasPlanByPageCadenaValor/{idObjetivoEspecifico}")
    @ResponseBody
    public GenericoDTO consultarMetasByPage(@PathVariable("idObjetivoEspecifico") String id) {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_RELACION_PDD_META_PRODUCTO + id,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar meta de productos por identificador del plan de meta de forma paginada
     *
     * @param id String que contiene el identificador de la meta plan
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/consultarMetaProductosByPageCadenaValor/{idMetaPlan}")
    @ResponseBody
    public GenericoDTO consultarMetaProductos(@PathVariable("idMetaPlan") String id) {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_BP_ID_PROYECTO_META_PLAN + id,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para agregar meta de producto de cadena de valor
     *
     * @param producto      objeto BpProyInvProductoDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restProducto con la información correspondiente
     */
    @PostMapping("/agregarMetaProductoCadenaValor")
    @ResponseBody
    public BpProyInvProductoDTO registrarMetaProducto(BpProyInvProductoDTO producto,
                                                      @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, CadenaValorController.class);
        }
        restProducto.agregarUsuario(usuarioSesion);
        if (producto.getIdProducto() != null) {
            return restProducto.put(producto, BpProyInvProductoDTO.class, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_PRODUCTO, NHSPDDConstantes.TIPO_CORE);
        }
        return restProducto.post(parametro, new ParameterizedTypeReference<BpProyInvProductoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_PRODUCTO, NHSPDDConstantes.TIPO_CORE);


    }

    @DeleteMapping("/eliminarProductoMgaCadenaValor/{idProducto}")
    @ResponseBody
    public BpProyInvProductoDTO eliminarProducto(@ModelAttribute("usuarioSesion") String usuarioSesion,
                                                 @PathVariable("idProducto") String idProducto) {
        restProducto.agregarUsuario(usuarioSesion);
        return restProducto.delete(NHSPDDConstantes.CORE_CONTROLLER_PETICION_ELIMINAR_BP_PROYECTO_INVERSION_PRODUCTO + idProducto,
                new ParameterizedTypeReference<BpProyInvProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para consultar actividades por identificador del producto de forma paginada
     *
     * @param id String que contiene el identificador del producto
     * @return objeto dto con la información correspondiente
     */
    @GetMapping("/consultarActividadesByPageCadena/{idProducto}")
    @ResponseBody
    public GenericoDTO consultarActividadesCadenaValor(@PathVariable("idProducto") String id) {
        return dto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_INATIVIDAD_ID_PRODUCTO + id,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar actividad de cadena de valor
     *
     * @param actividad     objeto BpProyInvActividadDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restActividaad con la información correspondiente
     */
    @PostMapping("/registrarActividadCadenaValor")
    @ResponseBody
    public BpProyInvActividadDTO registrarActividadCadena(BpProyInvActividadDTO actividad,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        if (actividad.getDescripcion() != null) {
            actividad.setDescripcion(actividad.getDescripcion().replace("\r\n", " "));
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(actividad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                            actividad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, CadenaValorController.class);
        }
        restActividaad.agregarUsuario(usuarioSesion);
        return restActividaad.post(parametro, new ParameterizedTypeReference<BpProyInvActividadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_ACTIVIDAD, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para modificar actividad de cadena de valor
     *
     * @param rolDetalle    lista RolDetalle Listado de roles con Detalle para
     * @param actividad     objeto BpProyInvActividadDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restActividaad con la información correspondiente
     */
    @PostMapping("/modificarActividadCadenaValor")
    @ResponseBody
    public BpProyInvActividadDTO modificarActividadCadena(
            @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
            BpProyInvActividadDTO actividad, @ModelAttribute("usuarioSesion") String usuarioSesion) {
        if (actividad.getDescripcion() != null) {
            actividad.setDescripcion(actividad.getDescripcion().replace("\r\n", " "));
        }
        for (RolDetalle rolDetalle2 : rolDetalle) {
            if (rolDetalle2.getAuthority().contains(rolAfs)) {
                actividad.setEsAdmin(true);
            }
        }
        restActividaad.agregarUsuario(usuarioSesion);
        return restActividaad.put(actividad, BpProyInvActividadDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_ACTIVIDAD, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para conocer si una actividad BP tiene PA asociado
     *
     * @param actividad objeto BpProyInvActividadDTO
     * @return codigoRespuesta 400 si tiene PA asociado
     */
    @PostMapping("/actividadTienePAAsociado")
    @ResponseBody
    public BpProyInvActividadDTO actividadTienePAAsociado(BpProyInvActividadDTO actividad) {
        return restActividaad.put(actividad, BpProyInvActividadDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_ACTIVIDAD_TIENE_PA_ASOCIADO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar actividad de cadena de valor por identificación
     *
     * @param id            Long que contiene el identificador de la actividad
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restActividaad con la información correspondiente
     */
    @GetMapping("/eliminarActividadCadenaValor/{idActividad}")
    @ResponseBody
    public BpProyInvActividadDTO eliminarActividadCadena(@PathVariable("idActividad") String id,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restActividaad.agregarUsuario(usuarioSesion);
        return restActividaad.delete("/bpproyinv/eliminar_bp_proyecto_inversion_actividad/" + id,
                new ParameterizedTypeReference<BpProyInvActividadDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar objetivo especifico de cadena
     *
     * @param especifico    objeto BpProyInvEspecifDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restEspecifico con la información correspondiente
     */
    @PostMapping("/modificarObjetivoEspecificoCadena")
    @ResponseBody
    public BpProyInvEspecifDTO modificarObjetivoEspecifico(BpProyInvEspecifDTO especifico,
                                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restEspecifico.agregarUsuario(usuarioSesion);
        return restEspecifico.put(especifico, BpProyInvEspecifDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_ESPECIF, NHSPDDConstantes.TIPO_CORE);
    }


    /**
     * Implementación del metodo para validar ramas de cadena de valor
     *
     * @param id Long que contiene el identificador idProyInv
     * @return objeto restRespuesta con la información correspondiente
     */
    @GetMapping("/validarRamasCadenaValor/{idProyInv}")
    @ResponseBody
    public RespuestaDTO validarRamasCadenaValor(@PathVariable("idProyInv") String id) {
        return restRespuesta.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDAR_REGLAS_NEGOCIO_CADENA_VALOR + id,
                new ParameterizedTypeReference<RespuestaDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para modificar pestaña cadena por identificador del proyecto
     *
     * @param id            Long que contiene el identificador del proyecto
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaProyecto con la información correspondiente
     */
    @GetMapping("/modificarPestaniaCadena/{idProyecto}")
    @ResponseBody
    public BpProyectoInversionDTO modificarPestaniaCadena(@PathVariable("idProyecto") Long id,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        BpProyectoInversionDTO proyectoDto = listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + id,
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        listaProyecto.agregarUsuario(usuarioSesion);
        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("6")) {
            String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "6");
            proyectoDto.setPestana(auxiliar);
        }

        return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar cadena de valor
     *
     * @param sessionStatus objeto de tipo SessionStatus
     */
    @RequestMapping("/cadenavalorcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
