package co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IPotProyectoInstrummentoController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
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

/**
 * Clase que maneja los metodos de peticiones post,get,put y delete de pot proyecto instrumento
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion","urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class PotProyectoInstrumentoController implements IPotProyectoInstrummentoController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PotProyectoInstrumentoDTO> potProyectoInstrumento;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    private static final String REDIRECT = "redirect:/consultar-pot";

    /**
     * Implementacion del metodo consultarPOT
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IPotProyectoInstrummentoController
     */
    @GetMapping("/consultar-pot")
    @Override
    public String consultarPOT(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
                               @ModelAttribute("usuarioSesion") String usuarioSesion,
                               @ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
                               @ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
                               @ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request) {


        for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
            if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
                    request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

                GenericoDTO potProyecto = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_OBRA_ULTIMO_NIVEL_POT_VIGENTE,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);

                GenericoDTO instrumento = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_INSTRUMENTO_DE_POT_VIGENTE,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);


                GenericoDTO consultaPot = listaGenerico.get(
                        NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_POTPROYECTO,
                        new ParameterizedTypeReference<GenericoDTO>() {
                        }, NHSPDDConstantes.TIPO_CORE);


                model.addAttribute("potProyecto", potProyecto.getLstObjectsDTO());
                model.addAttribute("instrumentos", instrumento.getLstObjectsDTO());
                model.addAttribute("listaPot", consultaPot.getLstObjectsDTO());
                return "afs/listas/consultar-pot";
            }

        }
        return NHSPDDConstantes.REDIRECT_HOME;

    }

    /**
     * Implementacion del metodo registrarPOT
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IPotProyectoInstrummentoController
     */
    @PostMapping("/crear_pot")
    @Override
    public String registrarPOT(PotProyectoInstrumentoDTO proyecto, Model model, RedirectAttributes redirectAttributes,
                               @ModelAttribute("usuarioSesion") String usuarioSesion) {
        model.addAttribute("proyecto", new PotProyectoInstrumentoDTO());
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(proyecto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, proyecto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PotProyectoInstrumentoController.class);
        }
        potProyectoInstrumento.agregarUsuario(usuarioSesion);
        PotProyectoInstrumentoDTO pot = potProyectoInstrumento.post(parametro, new ParameterizedTypeReference<PotProyectoInstrumentoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_REGISTRAR_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_POTPROYECTO,
                NHSPDDConstantes.TIPO_CORE);
        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, pot.getMsgRespuesta());
        return REDIRECT;
    }

    /**
     * Implementacion del metodo editarPOT
     *
     * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IPotProyectoInstrummentoController
     */
    @PostMapping("/editar_ProyectosPOT")
    @Override
    public String editarPOT(PotProyectoInstrumentoDTO potProyecto, Model model, RedirectAttributes redirectAttributes,
                            @ModelAttribute("usuarioSesion") String usuarioSesion) {
        model.addAttribute("proyecto", new PotProyectoInstrumentoDTO());
        potProyectoInstrumento.agregarUsuario(usuarioSesion);
        PotProyectoInstrumentoDTO pot = potProyectoInstrumento.put(potProyecto, PotProyectoInstrumentoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_POTPROYECTO,
                NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, pot.getMsgRespuesta());
        return REDIRECT;
    }

    /**
     * Implementación del metodo para listar Pot proyecto instrumento por página
     * @param draw 			int que sirve para ejecutar la consulta
     * @param start 		int que sirve para ejecutar la consulta
     * @param length 		int que sirve para ejecutar la consulta
     * @param req 			respuesta http del servidor
     * @return una respuesta HTTP con la informacion de Pot proyecto instrumento
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaPotProyectoInstrumentoByPage")
    public ResponseEntity listarPotProyectoInstrumento(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                       @RequestParam("length") int length, HttpServletRequest req) {

        PotProyectoInstrumentoDTO potProyectoInstrumentoDTO = new PotProyectoInstrumentoDTO();

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if ("".equals(search3)) {
            potProyectoInstrumentoDTO.setEstado(null);
        } else {
            potProyectoInstrumentoDTO.setEstado(Integer.parseInt(search3));
        }
        if ("".equals(search0)) {
            potProyectoInstrumentoDTO.setIdProyectoInstrumento(null);
            potProyectoInstrumentoDTO.setNombrePotProyecto(search1);
            potProyectoInstrumentoDTO.setNombreInstrumento(search2);
        } else {
            potProyectoInstrumentoDTO.setIdProyectoInstrumento(Long.parseLong(search0));
            potProyectoInstrumentoDTO.setNombrePotProyecto(search1);
            potProyectoInstrumentoDTO.setNombreInstrumento(search2);
        }

        int pageNo = (start) / length + 1;
        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            potProyectoInstrumentoDTO.setTamanioPagina(Integer.MAX_VALUE);
            potProyectoInstrumentoDTO.setPagina(pageNo - 1);
        } else {
            potProyectoInstrumentoDTO.setTamanioPagina(length);
            potProyectoInstrumentoDTO.setPagina(pageNo - 1);
        }

        if ("nombrePotProyecto".equals(name)) {
            name = "idPotProyecto";
        }
        if ("nombreInstrumento".equals(name)) {
            name = "idPotInstrumento";
        }
        if ("stringEstado".equals(name)) {
            name = "estado";
        }

        potProyectoInstrumentoDTO.setColumnaOrdenar(name);
        potProyectoInstrumentoDTO.setTipoOrden(sortDir);


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(potProyectoInstrumentoDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potProyectoInstrumentoDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, PotProyectoInstrumentoController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PotProyectoInstrumentoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest,
                res.getTotal());

        DataTable<PotProyectoInstrumentoDTO> dataTable = new DataTable<>();

        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para obtener instrumentos agregados por identicación de Obra Pot
     * @param idObraPot     Long con el identificador de ObraPot
     * @return objeto potProyectoInstrumento con la información correspondiente
     */
    @GetMapping("/obtenerInstrumentosAgregados/{id}")
    @ResponseBody
    public PotProyectoInstrumentoDTO consultarInstrumentosAgregados(@PathVariable("id") Long idObraPot) {
        return potProyectoInstrumento.get("/administracion_lista_compuesta/obtener_pot_proyecto_instrumento_agrupados_por_idpotporyecto/" + idObraPot
                , new ParameterizedTypeReference<PotProyectoInstrumentoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para limpiar Pot proyecto instrumento
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/PotProyectoIntrumentocontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
