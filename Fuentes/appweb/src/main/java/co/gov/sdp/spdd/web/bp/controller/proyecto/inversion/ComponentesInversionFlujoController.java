package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para los componentes de inversion de flujo
 * @author eleal@sumset.com
 * @version 1.0 23/06/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "proyecto", "rolDetalle", "proyecto",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ComponentesInversionFlujoController {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<BpProyInvComponenteDTO> restBpProyInvComponente;

    @Autowired
    private MetodosRest<BpProyInvCompAppDTO> restBpProyInvComponenteApp;

    @Autowired
    private MetodosRest<BpProyInvPosteriorDTO> restBpProyInvPosterior;

    @Autowired
    private MetodosRest<BpProyInvFuturaDTO> restBpProyInvFutura;

    @Autowired
    private MetodosRest<BpProyectoInversionDTO> restBpProyectoInversion;

    @Autowired
    BpUtil bpUtil;

    /**
     * Implementación del metodo para obtener componentes de inversion de flujo financiero
     * @param idProyectoInversion       Long que contiene el identificador del proyecto de inversion
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/" +
            "obtenerComponentesInversionFlujoFinanciero/{id}")
    @ResponseBody
    public GenericoDTO obtenerComponentesInversionFlujoFinanciero(@PathVariable("id") Long idProyectoInversion) {

        BpProyInvComponenteDTO bpProyInvComponenteDTO = new BpProyInvComponenteDTO();
        bpProyInvComponenteDTO.setIdProyInversion(idProyectoInversion);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpProyInvComponenteDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener los componentes de inversion de flujo financiero tipo App
     * por identificador del proyecto de inversión
     * @param idProyectoInversion       Long que representa al identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerComponentesInversionFlujoFinancieroTipoAPP/{id}")
    @ResponseBody
    public GenericoDTO obtenerComponentesInversionFlujoFinancieroTipoApp(@PathVariable("id") Long idProyectoInversion) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_BP_PROY_INV_ID_PROYINVERSION + idProyectoInversion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos las proyecciones de años posteriores
     * por identificador del proyecto de inversión
     * @param idProyectoInversion       Long que representa al identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosProyeccionAniosPosteriores/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosProyeccionAniosPosteriores(@PathVariable("id") Long idProyectoInversion) {

        BpProyInvPosteriorDTO bpProyInvPosteriorDTO = new BpProyInvPosteriorDTO();
        bpProyInvPosteriorDTO.setIdProyInversion(idProyectoInversion);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpProyInvPosteriorDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POSTERIOR_ASOCIADOS_A_PROY_INV,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todas las vigencias futuras por identificador del proyecto de inversión
     * @param idProyectoInversion       Long que representa al identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosVigenciasFuturas/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosVigenciasFuturas(@PathVariable("id") Long idProyectoInversion) {

        BpProyInvFuturaDTO bpProyInvFuturaDTO = new BpProyInvFuturaDTO();
        bpProyInvFuturaDTO.setIdProyInversion(idProyectoInversion);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(bpProyInvFuturaDTO);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_FUTURA_ASOCIADOS_A_PROY_INV,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos los productos mgs asociados a proyecto
     * inversión por identificador del proyecto de inversión
     * @param idProyectoInversion       Long que representa al identificador del proyecto de inversión
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosProductosMGAsociadosAProyectoInversion/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosProductosMGAsociadosAProyectoInversion(@PathVariable("id") Long idProyectoInversion) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_OBTNER_TODOS_BP_INV_PROYINVERSION_PRODUCTO_ID_PROYECTOINV + idProyectoInversion,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todas las actividades asociadas a producto
     * mga por identificador del producto
     * @param idProducto        Long que representa al identificador del producto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosActividadesAsociadasAProductoMGA/{id}")
    @ResponseBody
    public GenericoDTO obtenerTodosActividadesAsociadasAProductoMGA(@PathVariable("id") Long idProducto) {

        return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_INATIVIDAD_ID_PRODUCTO + idProducto,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos insumos agregar componente de tipo no app
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtenerTodosInsumosAgregarComponenteTipoNoApp")
    @ResponseBody
    public GenericoDTO obtenerTodosInsumosAgregarComponenteTipoNoApp() {

        return listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_CONSULTAR_BP_PROY_INV_COMP_APP_ID_PROYECTOINV,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para registrar editar componente de inversion
     * @param peticion          objeto BpProyInvComponenteDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvComponente con la información correspondiente
     */
    @PostMapping("/registrarEditarComponenteInversion")
    @ResponseBody
    public BpProyInvComponenteDTO registrarEditarComponenteInversion(BpProyInvComponenteDTO peticion,
                                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) {
        restBpProyInvComponente.agregarUsuario(usuarioSesion);
        if (peticion.getIdComponenteInv() == null) {

            // guardar
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            return restBpProyInvComponente.post(parametro, new ParameterizedTypeReference<BpProyInvComponenteDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV,
                    NHSPDDConstantes.TIPO_CORE);
        }

        // editar

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restBpProyInvComponente.post(parametro, new ParameterizedTypeReference<BpProyInvComponenteDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar editar componente de inversion tipo app
     * @param peticion          objeto BpProyInvCompAppDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvComponenteApp con la información correspondiente
     */
    @PostMapping("/registrarEditarComponenteInversionTipoApp")
    @ResponseBody
    public BpProyInvCompAppDTO registrarEditarComponenteInversionTipoApp(BpProyInvCompAppDTO peticion,
                                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        restBpProyInvComponenteApp.agregarUsuario(usuarioSesion);
        return restBpProyInvComponenteApp.post(parametro, new ParameterizedTypeReference<BpProyInvCompAppDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVCOMPAPP,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Metodo que permite editar el valor numerico (0,1) para saber si un proyecto de inversion tiene vigencias futuras,
     * tambien cambia el campo observaciones relacionadas a los componentes de inversion
     * @param peticion          objeto BpProyectoInversionDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyectoInversion con la información correspondiente
     */
    @PostMapping("/editarTieneVigenciasFuturasAProyectoInversion")
    @ResponseBody
    public BpProyectoInversionDTO editarTieneVigenciasFuturasAProyectoInversion(BpProyectoInversionDTO peticion,
                                                                                @ModelAttribute("usuarioSesion") String usuarioSesion) {

        listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_MODIFICAR_COMPONENTES_SIN_GUARDAR + peticion.getIdProyInversion(), new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.TIPO_CORE);
        BpProyectoInversionDTO proyectoDto = restBpProyectoInversion.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + peticion.getIdProyInversion(),
                new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("8")) {

            String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "8");
            proyectoDto.setPestana(auxiliar);
        }

        restBpProyectoInversion.agregarUsuario(usuarioSesion);
        restBpProyectoInversion.put(proyectoDto, BpProyectoInversionDTO.class,
                "/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restBpProyectoInversion.post(parametro, new ParameterizedTypeReference<BpProyectoInversionDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_TIENE_VIGENCIAS_FUTURAS_EL_PROYECTOINV,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar editar proyeccion año posterior
     * @param peticion          objeto BpProyInvPosteriorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvPosterior con la información correspondiente
     */
    @PostMapping("/registrarEditarProyeccionAnioPosterior")
    @ResponseBody
    public BpProyInvPosteriorDTO registrarEditarProyeccionAnioPosterior(BpProyInvPosteriorDTO peticion,
                                                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvPosterior.agregarUsuario(usuarioSesion);
        if (peticion.getIdPosterior() == null) {

            // guardar
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            return restBpProyInvPosterior.post(parametro, new ParameterizedTypeReference<BpProyInvPosteriorDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_BP_AGREGAR_PROY_INV_POSTERIOR,
                    NHSPDDConstantes.TIPO_CORE);
        }

        // editar

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restBpProyInvPosterior.post(parametro, new ParameterizedTypeReference<BpProyInvPosteriorDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_PROY_INV_POSTERIOR,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar editar vigencia futura
     * @param peticion          objeto BpProyInvFuturaDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvFutura con la información correspondiente
     */
    @PostMapping("/registrarEditarVigenciaFutura")
    @ResponseBody
    public BpProyInvFuturaDTO registrarEditarVigenciaFutura(BpProyInvFuturaDTO peticion,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvFutura.agregarUsuario(usuarioSesion);
        if (peticion.getIdFuturas() == null) {

            // guardar
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            return restBpProyInvFutura.post(parametro, new ParameterizedTypeReference<BpProyInvFuturaDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_BP_AGREGAR_PROY_INV_FUTURA,
                    NHSPDDConstantes.TIPO_CORE);
        }

        // editar

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return restBpProyInvFutura.post(parametro, new ParameterizedTypeReference<BpProyInvFuturaDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_BP_MODIFICAR_PROY_INV_FUTURA,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar componente de inversion por su identificador
     * @param id                Long que representa al identificador del componente de inversion
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvComponenteApp con la información correspondiente
     */
    @GetMapping("/eliminarComponenteInversion/{id}")
    @ResponseBody
    public BpProyInvCompAppDTO eliminarComponenteInversion(@PathVariable("id") Long id,
                                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvComponenteApp.agregarUsuario(usuarioSesion);
        return restBpProyInvComponenteApp.post("",
                new ParameterizedTypeReference<BpProyInvCompAppDTO>() {
                }, "/bpproyinv/eliminar_proy_inv_componente_inv_por_id/" + id, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar componente de inversion tipo app por su identificador
     * @param id                Long que representa al identificador del componente de inversion tipo app
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvComponenteApp con la información correspondiente
     */
    @GetMapping("/eliminarComponenteInversionTipoApp/{id}")
    @ResponseBody
    public BpProyInvCompAppDTO eliminarComponenteInversionTipoApp(@PathVariable("id") Long id,
                                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvComponenteApp.agregarUsuario(usuarioSesion);
        return restBpProyInvComponenteApp.delete("/bpproyinv/eliminar_todos_bp_proy_inv_comp_app/" + id,
                new ParameterizedTypeReference<BpProyInvCompAppDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar proyeccion del año posterior por su identificador
     * @param id                Long que representa al identificador de la proyección del año posterior
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvPosterior con la información correspondiente
     */
    @GetMapping("/eliminarProyeccionAnioPosterior/{id}")
    @ResponseBody
    public BpProyInvPosteriorDTO eliminarProyeccionAnioPosterior(@PathVariable("id") Long id,
                                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvPosterior.agregarUsuario(usuarioSesion);
        return restBpProyInvPosterior.post("",
                new ParameterizedTypeReference<BpProyInvPosteriorDTO>() {
                }, "/bpproyinv/eliminar_proy_inv_posterior_por_id/" + id, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar vigencia futura por su identificador
     * @param id                Long que representa al identificador de la vigencia futura
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto restBpProyInvFutura con la información correspondiente
     */
    @GetMapping("/eliminarVigenciaFutura/{id}")
    @ResponseBody
    public BpProyInvFuturaDTO eliminarVigenciaFutura(@PathVariable("id") Long id,
                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) {

        restBpProyInvFutura.agregarUsuario(usuarioSesion);
        return restBpProyInvFutura.post("",
                new ParameterizedTypeReference<BpProyInvFuturaDTO>() {
                }, "/bpproyinv/eliminar_proy_inv_futura_por_id/" + id, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para obtener todos los ejecutados de años anteriores
     * @param peticion      objeto BpProyectoInversionDTO
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/obtenerTodosEjecutadoAniosAnteriores")
    @ResponseBody
    public GenericoDTO obtenerTodosEjecutadoAniosAnteriores(BpProyectoInversionDTO peticion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_OBTENER_TODOS_INFORMACIONPRESUPUESTAL_DE_ANIOS_ANTERIORES_DE_PROYECTOINVERSION, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar componentes de inversion de flujo
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/componentesinversionflujocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }
}
