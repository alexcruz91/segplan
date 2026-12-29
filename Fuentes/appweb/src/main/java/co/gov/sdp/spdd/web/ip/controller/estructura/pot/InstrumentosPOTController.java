package co.gov.sdp.spdd.web.ip.controller.estructura.pot;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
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
 * Clase que maneja los metodos y las peticiones necesarias para instrumentos Pot
 * @author Bryan Muñoz
 * @version 1.0 08/05/2020
 */
@Controller
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "potDTO",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class InstrumentosPOTController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PotInstrumentoDTO> listaInstrumento;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    private static final String CONSULTAR_INSTRUMENTOS_POT = "redirect:/consultar-instrumentos-pot";
    private static final String CONST_MENSAJE_INSTRUMENTO = "messageInstrumento";

    /**
     * Implementación del metodo para ver instrumentos
     * @param pot       objeto PotDTO
     * @param model     modelo necesario para la consulta
     * @return ruta que contenga CONSULTAR_INSTRUMENTOS_POT
     */
    @PostMapping("/ver-instrumentos")
    public String verInstrumentosPOT(PotDTO pot, Model model) {
        model.addAttribute("potDTO", pot);
        return CONSULTAR_INSTRUMENTOS_POT;
    }

    /**
     * Implementación del metodo para consultar instrumentos pot
     * @param model         modelo necesario para la consulta
     * @param potDTO        objeto PotDTO
     * @return ruta ip/estructura-pot/instrumentos-pot
     */
    @GetMapping("/consultar-instrumentos-pot")
    public String consultarInstrumentosPOT(Model model, @ModelAttribute("potDTO") PotDTO potDTO) {
        model.addAttribute("potDTOGet", potDTO);

        GenericoDTO primerNivel = listaGenerico.get("/administracion_lista_simple/obtener_argumento/Primer nivel",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO segundoNivel = listaGenerico.get("/administracion_lista_simple/obtener_argumento/Segundo nivel",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tercerNivel = listaGenerico.get("/administracion_lista_simple/obtener_argumento/Tercer nivel",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO nivel = listaGenerico.get("/administracion_lista_simple/obtener_argumento/NivelInstrumentos",
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);


        ReglaNegocioLsDTO idLsNivel1 = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "NIVEL_INSTRUMENTO_1",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsNivel2 = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "NIVEL_INSTRUMENTO_2",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO idLsNivel3 = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "NIVEL_INSTRUMENTO_3",
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("idNivel1Instrumento", idLsNivel1.getValor());
        model.addAttribute("idNivel2Instrumento", idLsNivel2.getValor());
        model.addAttribute("idNivel3Instrumento", idLsNivel3.getValor());
        model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
        model.addAttribute("primerNivel", primerNivel.getLstObjectsDTO());
        model.addAttribute("segundoNivel", segundoNivel.getLstObjectsDTO());
        model.addAttribute("tercerNivel", tercerNivel.getLstObjectsDTO());
        model.addAttribute("nivelInstrumento", nivel.getLstObjectsDTO());

        return "ip/estructura-pot/instrumentos-pot";
    }

    /**
     * Implementación del metodo para listar Pot instrumento
     * @param draw          int que sirve para ejecutar la consulta
     * @param start         int que indica el numero de registro donde va a retornar la consulta
     * @param length        int cantidad de registos a retornar
     * @param req           peticion http del cliente
     * @param idPot         Long que contiene el identificador Pot
     * @return una respuesta HTTP con la informacion de la lista Pot instrumento
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaPotInstrumentoByPage/{idPot}")
    public ResponseEntity listarPotInstrumento(int draw, int start, int length, HttpServletRequest req,
                                               @PathVariable("idPot") Long idPot) {
        PotInstrumentoDTO potDTO = new PotInstrumentoDTO();
        potDTO.setIdPot(idPot);
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);

        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
        int pageNo = (start) / length + 1;


        if (!search0.equals("")) {
            potDTO.setCodigoPotInstrumento(Long.parseLong(search0));
        }

        if (!search1.equals("")) {
            potDTO.setStringLsNivelInst(search1);
        }
        if (!search2.equals("")) {
            potDTO.setStringLsDenominacion(search2);
        }


        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            potDTO.setTamanioPagina(Integer.MAX_VALUE);
            potDTO.setPagina(0);
        } else {
            potDTO.setTamanioPagina(length);
            potDTO.setPagina(pageNo - 1);
        }
        potDTO.setColumnaOrdenar(name);
        potDTO.setTipoOrden(sortDir);

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(potDTO);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, InstrumentosPOTController.class);
        }
        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_INSTUMENTO_POR_ID_POT, NHSPDDConstantes.TIPO_CORE);

        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PotInstrumentoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PotInstrumentoDTO> dataTable = new DataTable<>();
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar editar Pot instrumentos
     * @param pot                       objeto PotInstrumentoDTO
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return ruta que contenga CONSULTAR_INSTRUMENTOS_POT o objeto res con la información correspondiente
     */
    @PostMapping("/agregarEditarPotInstrumentos")
    public String agregarPotInstrumento(PotInstrumentoDTO pot, RedirectAttributes redirectAttributes,
                                        @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";

        listaGenerico.agregarUsuario(usuarioSesion);
        if (pot.getIdInstrumentoPot() == null) {

            try {
                parametro = mapper.writeValueAsString(pot);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pot.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, InstrumentosPOTController.class);
            }
            GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_REGISTRAR_POT_INSTUMENTO,
                    NHSPDDConstantes.TIPO_CORE);

            redirectAttributes.addFlashAttribute(CONST_MENSAJE_INSTRUMENTO, res.getMsgRespuesta());
            return CONSULTAR_INSTRUMENTOS_POT;

        } else {
            PotInstrumentoDTO res = listaInstrumento.put(pot, PotInstrumentoDTO.class,
                    NHSPDDConstantes.CORE_CONTROLLER_IP_POT_MODIFICAR_POT_INSTUMENTO, NHSPDDConstantes.TIPO_CORE);

            redirectAttributes.addFlashAttribute(CONST_MENSAJE_INSTRUMENTO, res.getMsgRespuesta());

            return CONSULTAR_INSTRUMENTOS_POT;
        }


    }

    /**
     * Implementación del metodo para eliminar pot instrumento
     * @param id                        String que contiene el identificador correspondiente
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return ruta que contenga CONSULTAR_INSTRUMENTOS_POT
     */
    @GetMapping("/eliminarPot/{idInstrumento}")
    public String eliminarPotInstrumnto(@PathVariable("idInstrumento") String id, RedirectAttributes redirectAttributes) {

        PotInstrumentoDTO res = listaInstrumento.delete("/ippot/eliminar_pot_instrumento/" + id,
                new ParameterizedTypeReference<PotInstrumentoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        redirectAttributes.addFlashAttribute(CONST_MENSAJE_INSTRUMENTO, res.getMsgRespuesta());

        return CONSULTAR_INSTRUMENTOS_POT;

    }

    /**
     * Implementación del metodo para limpiar instrumentos pot
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/instrumentospotcontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
