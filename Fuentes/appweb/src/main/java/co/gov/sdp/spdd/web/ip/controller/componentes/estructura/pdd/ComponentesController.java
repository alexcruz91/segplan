package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.archivos.planos.ArchivosPlanosController;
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
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Clase que maneja los metodos y las peticiones necesarias para los componentes
 * @author Bryan Muñoz
 * @version 1.0 28/04/2020
 */
@SessionAttributes({"tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
        "nombreUsuarioSesion", "pddDTO", "rolDetalle",
        "urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
@Controller
public class ComponentesController {

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

    @Autowired
    private MetodosRest<PddNivelAtributoDTO> pddRest;

    @Autowired
    private MetodosRest<PddMetaResultadoDTO> metaRest;

    @Autowired
    private MetodosRest<PddIndicadorDTO> indicadorRest;

    @Autowired
    private MetodosRest<PddMRIndicadorDTO> indicador2Rest;

    @Autowired
    private MetodosRest<PddMpIndicadorDTO> indicadorProductoRest;

    @Autowired
    private MetodosRest<PddMetaProductoDTO> productoRest;

    @Autowired
    private MetodosRest<PddMpIndicadorEntidadDTO> entidadRest;

    @Value("${RUTA_HV_INDICADOR}")
    private String rutaHvIndicador;

    @Value("${ROL_GERENCIA}")
    private String rolGerencia;

    /**
     * Implementación del metodo para obtener componentes pdd
     * @param token         String que contiene el token de Sesion para la Seguridad de la consulta
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return redirección a la ruta ver-componentes-pdd
     */
    @PostMapping("/obtener-componentes-pdd")
    public String obtenerComponentesPDD(@ModelAttribute("tokenSesionSeguridad") String token, Model model,
                                        PddDTO pddDTO) {

        listaGenerico.agregarToken(token);
        pddRest.agregarToken(token);
        model.addAttribute("pddDTO", pddDTO);
        return "redirect:/ver-componentes-pdd";
    }

    /**
     * Implementación del metodo para ver componentes pdd
     * @param model         modelo necesario para la consulta
     * @param pddDTO        objeto PddDTO
     * @return ruta ip/componentes-estructura-pdd/componentes/componentes-niveles
     */
    @GetMapping("/ver-componentes-pdd")
    public String verComponentesPDD(Model model, @ModelAttribute("pddDTO") PddDTO pddDTO) {
        GenericoDTO numNiveles = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + pddDTO.getIdPlanDesarrollo(),
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO genero = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GENERO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO verbo = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_VERBO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO unidadMedida = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO tipoAnualizacion = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        ReglaNegocioLsDTO tipoAnualizacionSuma = reglaNegocioRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        + NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA,
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INICIATIVA,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO estadoIndicador = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INDICADOR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO agregacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_AGREGACION,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO indicadorProblematicaMeta = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO indicadorProblematica = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO_MAS_OPCION_OTROINDICADOR,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        GenericoDTO entidadesBD = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        model.addAttribute("entidades", entidadesBD.getLstObjectsDTO());
        model.addAttribute("genero", genero.getLstObjectsDTO());
        model.addAttribute("verbo", verbo.getLstObjectsDTO());
        model.addAttribute("unidadMedida", unidadMedida.getLstObjectsDTO());
        model.addAttribute("anualizacion", tipoAnualizacion.getLstObjectsDTO());
        model.addAttribute("estado", estado.getLstObjectsDTO());
        model.addAttribute("estadoIndicador", estadoIndicador.getLstObjectsDTO());
        model.addAttribute("agregacion", agregacion.getLstObjectsDTO());
        model.addAttribute("indicadorProblematica", indicadorProblematica.getLstObjectsDTO());
        model.addAttribute("indicadorProblematicaMeta", indicadorProblematicaMeta.getLstObjectsDTO());
        model.addAttribute("tipologiaSuma", tipoAnualizacionSuma.getValor());

        if (!numNiveles.getLstObjectsDTO().isEmpty()) {

            PddNivelAtributoDTO pddNivel = new PddNivelAtributoDTO();

            TypeReference<PddNivelDTO> type = new TypeReference<PddNivelDTO>() {
            };
            PddNivelDTO list = mapper.convertValue(numNiveles.getLstObjectsDTO().get(0), type);

            pddNivel.setIdPddNivel(list.getIdPddNivel());
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(pddNivel);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                        pddNivel.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
            }

            GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                    NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO tipoAgregacion = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            + "MP_INDICADOR_AGREGACION_NO_AGREGA",
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO tipoAgregacionAgrega = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                            + "MP_INDICADOR_AGREGACION_AGREGA",
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO estadoPddFo = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);

            ReglaNegocioLsDTO estadoPddVi = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);


            ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
                    NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
                    new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);


            model.addAttribute("idLsEstadoFo", estadoPddFo.getValor());
            model.addAttribute("idLsEstadoVi", estadoPddVi.getValor());
            model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
            model.addAttribute("llaveTipoAgregar", tipoAgregacion.getValor());
            model.addAttribute("llaveTipoAgregarAgregar", tipoAgregacionAgrega.getValor());
            model.addAttribute("numNiveles", numNiveles.getLstObjectsDTO());
            model.addAttribute("ejesDTO", res.getLstObjectsDTO());
        }

        return "ip/componentes-estructura-pdd/componentes/componentes-niveles";
    }

    /**
     * Implementación del metodo para listar programa compromisos
     * @param draw          int que sirve para ejecutar la consulta
     * @param start         int que indica el numero de registro donde va a retornar la consulta
     * @param length        int cantidad de registos a retornar
     * @param req           peticion http del cliente
     * @param idActual      Long que contiene el identificador del nivel Pdd
     * @param nivel         Long que contiene el nivel
     * @return una respuesta HTTP con la informacion de la lista de programa compromisos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaNivelActualByPage/{idPddNivel}/{nivel}")
    public ResponseEntity listarProgramaCompromisos(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                                    @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idPddNivel") Long idActual,
                                                    @PathVariable("nivel") Long nivel) {

        PddNivelAtributoDTO pddDTO = new PddNivelAtributoDTO();
        GenericoDTO res = new GenericoDTO();
        pddDTO.setIdPddNivel(idActual);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {

            pddDTO.setNumero(null);
        } else {
            if (search0.matches("\\d+")) {
                pddDTO.setNumero(Long.parseLong(search0));
            } else {
                pddDTO.setNumero(null);
            }

        }
        if (search1.equals("")) {
            pddDTO.setDenominacion(null);
        } else {
            pddDTO.setDenominacion(search1);
        }
        if (search2.equals("")) {

            pddDTO.setPondracionStringFiltro(null);
        } else {
            if (!search2.contains(".")) {
                search2 = search2.replace(",", ".");

                pddDTO.setPondracionStringFiltro(search2);

            } else {
                pddDTO.setPondracionStringFiltro("null");
            }
        }
        if (search3.equals("")) {
            pddDTO.setNombreGerente(null);
        } else {
            pddDTO.setNombreGerente(search3);
        }
        if (search4.equals("")) {
            pddDTO.setCorreoGerente(null);
        } else {
            pddDTO.setCorreoGerente(search4);
        }
        if (search5.equals("")) {
            pddDTO.setStringIdLsGeneroGerente(null);
        } else {
            pddDTO.setStringIdLsGeneroGerente(search5);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            pddDTO.setTamanioPagina(Integer.MAX_VALUE);
            pddDTO.setPagina(0);
        } else {
            pddDTO.setTamanioPagina(length);
            pddDTO.setPagina(pageNo - 1);
        }

        pddDTO.setColumnaOrdenar(name);
        pddDTO.setTipoOrden(sortDir);

        String parametro = "";

        if (nivel == 1) {
            try {
                parametro = mapper.writeValueAsString(pddDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                        pddDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
            }

            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_FILTRADO,
                    NHSPDDConstantes.TIPO_CORE);

        } else if (nivel >= 2) {
            pddDTO.setIdPddNivel(null);
            pddDTO.setIdAtributoPadre(idActual);
            try {
                parametro = mapper.writeValueAsString(pddDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                        pddDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
            }
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_FILTRADO,
                    NHSPDDConstantes.TIPO_CORE);

        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddNivelAtributoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddNivelAtributoDTO> dataTable = new DataTable<>();
        if (res.getTotalPonderacion() != null) {
            dataTable.setTotalPonderacion(res.getTotalPonderacion());
        } else if (res.getTotalPonderacion() == null) {
            dataTable.setTotalPonderacion(0.0F);
        }
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar arbol seguir
     * @param idNivel       Long que contiene el identificador del nivel
     * @param nivel         Long que contiene el nivel
     * @param model         modelo necesario para la consulta
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/agregarArbolSeguir/{idPddNivel}/{nivel}")
    @ResponseBody
    public GenericoDTO agregarNivelActualArbol(@PathVariable("idPddNivel") Long idNivel,
                                               @PathVariable("nivel") Long nivel, Model model) {
        PddNivelAtributoDTO pddDTO = new PddNivelAtributoDTO();
        GenericoDTO res = new GenericoDTO();
        String parametro = "";
        if (nivel == 1) {
            pddDTO.setIdPddNivel(idNivel);
            try {
                parametro = mapper.writeValueAsString(pddDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                        pddDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
            }

            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL,
                    NHSPDDConstantes.TIPO_CORE);

        } else if (nivel >= 2) {
            pddDTO.setIdPddNivel(null);
            pddDTO.setIdAtributoPadre(idNivel);
            try {
                parametro = mapper.writeValueAsString(pddDTO);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
                        pddDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
            }
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_ATRIBUTO_PADRE,
                    NHSPDDConstantes.TIPO_CORE);

        }

        return res;

    }

    /**
     * Implementación del metodo para consultar hijos
     * @param idNivel                       Long que contiene el identificador del nivel Pdd
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param rolDetalle                    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param esSeguimientoProgramas        Boolean
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/consultarHijos/{idNivelPdd}/{esSeguimientoProgramas}")
    @ResponseBody
    public GenericoDTO consultarHijos(@PathVariable("idNivelPdd") Long idNivel,
                                      @ModelAttribute("usuarioSesion") String usuarioSesion,
                                      @ModelAttribute("rolDetalle") List<RolDetalle> rolDetalle,
                                      @PathVariable(value = "esSeguimientoProgramas", required = false) boolean esSeguimientoProgramas) {
        PddNivelAtributoDTO pdd = new PddNivelAtributoDTO();
        pdd.setIdAtributoPadre(idNivel);
        pdd.setUsuarioSesion(usuarioSesion);
        if (esSeguimientoProgramas) {
            boolean esGerencia = false;
            for (RolDetalle rolDetalle2 : rolDetalle) {
                if (rolDetalle2.getAuthority().contains(rolGerencia)) {
                    esGerencia = true;
                    break;
                }
            }
            pdd.setFiltrarRelacionNivelDos(esGerencia);
        }
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pdd);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdd.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_ATRIBUTO_PADRE,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para agregar Nivel uno (1)
     * @param pddNivel          objeto PddNivelAtributoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddRest con la información correspondiente
     */
    @PostMapping("/agregarNivel1")
    @ResponseBody
    public PddNivelAtributoDTO agregarNivel1(PddNivelAtributoDTO pddNivel,
                                             @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(pddNivel);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pddNivel.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        pddRest.agregarUsuario(usuarioSesion);
        return pddRest.post(parametro, new ParameterizedTypeReference<PddNivelAtributoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_NIVEL_ATRIBUTO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar Nivel uno (1)
     * @param pddNivel          objeto PddNivelAtributoDTO
     * @param model             modelo necesario para la consulta
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddRest con la información correspondiente
     */
    @PostMapping("/editarNivel1")
    @ResponseBody
    public PddNivelAtributoDTO editarNivel1(PddNivelAtributoDTO pddNivel, Model model,
                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        pddRest.agregarUsuario(usuarioSesion);
        return pddRest.put(pddNivel, PddNivelAtributoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_NIVEL_ATRIBUTO,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar nivel uno (1)
     * @param id                String que contiene el identificador del registro
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto pddRest con la información correspondiente
     */
    @GetMapping("/eliminar-nivel/{idRegistro}")
    @ResponseBody
    public PddNivelAtributoDTO eliminarNivel1(@PathVariable("idRegistro") String id,
                                              @ModelAttribute("usuarioSesion") String usuarioSesion) {
        pddRest.agregarUsuario(usuarioSesion);
        return pddRest.delete("/ipplandistrital/eliminar_pdd_nivel_atributo/" + id,
                new ParameterizedTypeReference<PddNivelAtributoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para consultar Meta resultado
     * @param idAtributo        Long que contiene el identificador del atributo
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarMetaResultado/{idAtributo}")
    @ResponseBody
    public GenericoDTO consultaMetaResultado(@PathVariable("idAtributo") Long idAtributo) {
        PddMetaResultadoDTO meta = new PddMetaResultadoDTO();
        GenericoDTO res;
        meta.setIdProyEstrategico(idAtributo);
        meta.setPagina(0);
        meta.setTamanioPagina(Integer.MAX_VALUE);
        meta.setEsFormulacion(0L);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_META_RESULTADO_POR_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para agregar listar Meta resultados
     * @param draw              int que sirve para ejecutar la consulta
     * @param start             int que indica el numero de registro donde va a retornar la consulta
     * @param length            int cantidad de registos a retornar
     * @param req               peticion http del cliente
     * @param idAtributo        Long que contiene el identificador del atributo
     * @return una respuesta HTTP con la informacion de la lista de Meta resultados
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaMetaResultadoByPage/{idAtributo}")
    public ResponseEntity listarMetaResultados(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                               @RequestParam("length") int length, HttpServletRequest req, @PathVariable("idAtributo") Long idAtributo) {

        PddMetaResultadoDTO meta = new PddMetaResultadoDTO();

        meta.setIdProyEstrategico(idAtributo);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String search10 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
        String search11 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_11);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {

            meta.setIdMetaResultadoFiltro(null);
        } else {
            meta.setIdMetaResultadoFiltro(search0);

        }
        if (search1.equals("")) {
            meta.setNombreVerbo(null);
        } else {
            meta.setNombreVerbo(search1);
        }
        if (!search2.equals("")) {
            meta.setMagnitudString(search2.replace(',', '.'));

        }
        if (search3.equals("")) {
            meta.setNombreUnidadMedida(null);
        } else {
            meta.setNombreUnidadMedida(search3);
        }
        if (search4.equals("")) {
            meta.setComplemento(null);
        } else {
            meta.setComplemento(search4);
        }

        meta.setNombreIndicador(search5);

        meta.setTipoIndicador(search6);

        if (search7.equals("")) {
            meta.setNombreTipoAnulacion(null);
        } else {
            meta.setNombreTipoAnulacion(search7);
        }
        if (!search8.equals("")) {

            if (!search8.contains(".")) {
                search8 = search8.replace(",", ".");
                meta.setPondracionStringFiltro(search8);
            } else {
                meta.setPondracionStringFiltro("null");
            }

        } else {
            meta.setPondracionStringFiltro(null);
        }
        if (search9.equals("")) {
            meta.setNombreEstedo(null);
        } else {
            meta.setNombreEstedo(search9);
        }
        if (search10.equals("")) {
            meta.setEsPdd(null);
        } else {
            meta.setEsPdd(Long.parseLong(search10));
        }


        if (!search11.equals("") && !search11.matches("\\d+")) {
            meta.setFechaCreacion(search11);
        }

        meta.setEsFormulacion(0L);
        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            meta.setTamanioPagina(Integer.MAX_VALUE);
            meta.setPagina(pageNo - 1);
        } else {
            meta.setTamanioPagina(length);
            meta.setPagina(pageNo - 1);
        }

        meta.setColumnaOrdenar(name);
        meta.setTipoOrden(sortDir);
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(meta);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_META_RESULTADO_POR_PROYECTO,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddMetaResultadoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddMetaResultadoDTO> dataTable = new DataTable<>();
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());

        dataTable.setTotalPonderacion(res.getTotalPonderacion());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar Meta resultado
     * @param meta              objeto PddMetaResultadoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaGenerico con la información correspondiente
     */
    @PostMapping("/agregarMetaResultado")
    @ResponseBody
    public GenericoDTO agregarMetaResultad(PddMetaResultadoDTO meta,
                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {

        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(meta);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, meta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        listaGenerico.agregarUsuario(usuarioSesion);
        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_META_RESULTADO, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar Meta resultado
     * @param meta              objeto PddMetaResultadoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto metaRest con la información correspondiente
     */
    @PostMapping("/editarMetaResultado")
    @ResponseBody
    public PddMetaResultadoDTO editarMetaResultad(PddMetaResultadoDTO meta,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {

        metaRest.agregarUsuario(usuarioSesion);
        return metaRest.put(meta, PddMetaResultadoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar Meta resultado
     * @param id                Long que contiene el identificador del Meta resultado
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto metaRest con la información correspondiente
     */
    @GetMapping("/eliminarMetaResultado/{idMetaResultado}")
    @ResponseBody
    public PddMetaResultadoDTO eliminarMetaResultado(@PathVariable("idMetaResultado") Long id,
                                                     @ModelAttribute("usuarioSesion") String usuarioSesion) {
        metaRest.agregarUsuario(usuarioSesion);
        return metaRest.delete("/ipplandistrital/eliminar_meta_resultado/" + id,
                new ParameterizedTypeReference<PddMetaResultadoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar indicadores
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaResultado       Long que contiene el identificador del Meta producto
     * @return una respuesta HTTP con la informacion de la lista de indicadores
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaIndicadoresByPage/{idMetaResultado}")
    public ResponseEntity listarIndicadores(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                            @RequestParam("length") int length, HttpServletRequest req,
                                            @PathVariable("idMetaResultado") Long idMetaResultado) {

        PddMRIndicadorDTO indicador = new PddMRIndicadorDTO();
        GenericoDTO res = new GenericoDTO();
        indicador.setIdMetaResultado(idMetaResultado);

        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            indicador.setIdIndProxy(null);
        } else {
            if (search0.matches("\\d+")) {
                indicador.setIdIndProxy(Long.parseLong(search0));
            } else {
                indicador.setIdIndProxy(Long.MAX_VALUE);
            }
        }
        // ----------------------------------
        if (search1.equals("")) {
            indicador.setDenominacion(null);
        } else {
            indicador.setDenominacion(search1);
        }
        // ----------------------------------
        if (!search2.equals("")) {
            indicador.setMagnitudString(search2.replace(',', '.'));
        }
        // ----------------------------------
        if (search3.equals("")) {
            indicador.setPeriodicidad(null);
        } else {
            indicador.setPeriodicidad(search3);
        }
        // ----------------------------------
        if (search4.equals("")) {
            indicador.setFuenteExterna(null);
        } else {
            indicador.setFuenteExterna(Long.parseLong(search4));
        }
        // ----------------------------------
        if (search5.equals("")) {
            indicador.setFuente(null);
        } else {
            indicador.setFuente(search5);
        }
        // ----------------------------------
        if (search6.equals("")) {
            indicador.setLineaBase(null);
        } else {
            indicador.setLineaBase(Long.parseLong(search6));
        }
        // ----------------------------------
        if (!search7.equals("")) {
            indicador.setMagnitudLbString(search7.replace(',', '.'));

        }
        // ----------------------------------
        if (search8.equals("")) {
            indicador.setLineaBaseDesc(null);
        } else {
            indicador.setLineaBaseDesc(search8);
        }

        //----------------------------------
        if (!search9.equals("") && !search9.matches("\\d+")) {

            indicador.setFechaCreacion(search9);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            indicador.setTamanioPagina(Integer.MAX_VALUE);
            indicador.setPagina(pageNo - 1);
        } else {
            indicador.setTamanioPagina(length);
            indicador.setPagina(pageNo - 1);
        }

        indicador.setColumnaOrdenar(name);
        indicador.setTipoOrden(sortDir);
        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(indicador);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        if (idMetaResultado != null) {
            res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADOR_META_RESULTADO,
                    NHSPDDConstantes.TIPO_CORE);

        }
        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);
        Page<PddMRIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
        DataTable<PddMRIndicadorDTO> dataTable = new DataTable<>();
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para agregar indicador Meta resultado
     * @param indicador         objeto PddIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicadorRest con la información correspondiente
     */
    @PostMapping("/agregarIndicadorMetaResultado")
    @ResponseBody
    public PddIndicadorDTO agregarIndicadorMetaResultado(PddIndicadorDTO indicador,
                                                         @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(indicador);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        indicadorRest.agregarUsuario(usuarioSesion);
        return indicadorRest.post(parametro, new ParameterizedTypeReference<PddIndicadorDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_RESULTADO_INDICADOR,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para editar indicador Meta resultado
     * @param indicador         objeto PddIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto editarIndicadorMetaProducto con la información correspondiente
     */
    @PostMapping("/editarIndicadorMetaResultado")
    @ResponseBody
    public PddIndicadorDTO editarIndicadorMetaResultad(PddIndicadorDTO indicador,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        return editarIndicadorMetaProducto(indicador,usuarioSesion);

    }

    /**
     * Implementación del metodo para eliminar indicador Meta resultado
     * @param id                Long que contiene el indicador
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicador2Rest con la información correspondiente
     */
    @GetMapping("/eliminarIndicadorMetaResultado/{idIndicador}")
    @ResponseBody
    public PddMRIndicadorDTO eliminarIndicadorMetaResultado(@PathVariable("idIndicador") Long id,
                                                            @ModelAttribute("usuarioSesion") String usuarioSesion) {

        indicador2Rest.agregarUsuario(usuarioSesion);
        return indicador2Rest.delete("/ipplandistrital/eliminar_meta_resultado_indicador/" + id,
                new ParameterizedTypeReference<PddMRIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar meta producto
     * @param draw              int que sirve para ejecutar la consulta
     * @param start             int que indica el numero de registro donde va a retornar la consulta
     * @param length            int cantidad de registos a retornar
     * @param req               peticion http del cliente
     * @param idAtributo        Long que contiene el identificador del Meta producto
     * @return una respuesta HTTP con la informacion de la lista del Meta producto
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaMetaProductoByPage/{idMetaResultado}")
    public ResponseEntity listarMetaProducto(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                             @RequestParam("length") int length, HttpServletRequest req,
                                             @PathVariable("idMetaResultado") Long idAtributo) {

        PddMetaProductoDTO producto = new PddMetaProductoDTO();

        producto.setIdMetaResultado(idAtributo);
        producto.setEsPdl(0L);
        producto.setEsFormulacion(0L);
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String search10 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (search0.equals("")) {
            producto.setIdMetaProductoFiltro(null);
        } else {
            producto.setIdMetaProductoFiltro(search0);
        }

        if (search1.equals("")) {
            producto.setNombreVerbo(null);
        } else {
            producto.setNombreVerbo(search1);
        }

        if (!search2.equals("")) {
            producto.setMagnitusString(search2.replace(',', '.'));
        }

        if (search3.equals("")) {
            producto.setNombreUnidadMedida(null);
        } else {
            producto.setNombreUnidadMedida(search3);
        }

        if (search4.equals("")) {
            producto.setComplemento(null);
        } else {
            producto.setComplemento(search4);
        }

        if (search5.equals("")) {
            producto.setNombreIdTipoAnualizacion(null);
        } else {
            producto.setNombreIdTipoAnualizacion(search5);
        }

        if (!search6.equals("")) {

            if (!search6.contains(".")) {
                search6 = search6.replace(",", ".");

                producto.setPondracionStringFiltro(search6);

            } else {
                producto.setPondracionStringFiltro("null");
            }
        } else {
            producto.setPondracionStringFiltro(null);
        }
        if (search7.equals("")) {
            producto.setNombreEstado(null);
        } else {
            producto.setNombreEstado(search7);
        }
        if (search8.equals("")) {
            producto.setEsPdd(null);
        } else {
            producto.setEsPdd(Long.parseLong(search8));

        }
        if (search9.equals("")) {
            producto.setObservaciones(null);
        } else {
            producto.setObservaciones(search9);
        }


        if (search10.equals("")) {
            producto.setFechaCreacion(null);
        } else {

            producto.setFechaCreacion(search10);
        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            producto.setTamanioPagina(Integer.MAX_VALUE);
            producto.setPagina(pageNo - 1);
        } else {
            producto.setTamanioPagina(length);
            producto.setPagina(pageNo - 1);
        }

        producto.setColumnaOrdenar(name);
        producto.setTipoOrden(sortDir);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(producto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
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

        dataTable.setTotalPonderacion(res.getTotalPonderacion());
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para consultar Meta productos
     * @param idMeta        Long que contiene el identificador de la Meta
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarMetaProductos/{idMetaResultado}")
    @ResponseBody
    public GenericoDTO consultarMetaProductos(@PathVariable("idMetaResultado") Long idMeta) {
        PddMetaProductoDTO producto = new PddMetaProductoDTO();
        GenericoDTO res;
        producto.setIdMetaResultado(idMeta);
        producto.setEsFormulacion(0L);
        producto.setEsPdl(0L);
        producto.setPagina(0);
        producto.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para agregar Meta producto
     * @param producto          objeto PddMetaProductoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto productoRest con la información correspondiente
     */
    @PostMapping("/agregarMetaProducto")
    @ResponseBody
    public PddMetaProductoDTO agregarMetaProducto(PddMetaProductoDTO producto,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        productoRest.agregarUsuario(usuarioSesion);
        return productoRest.post(parametro, new ParameterizedTypeReference<PddMetaProductoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar Meta producto
     * @param producto          objeto PddMetaProductoDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto productoRest con la información correspondiente
     */
    @PostMapping("/editarMetaProducto")
    @ResponseBody
    public PddMetaProductoDTO editarMetaProducto(PddMetaProductoDTO producto,
                                                 @ModelAttribute("usuarioSesion") String usuarioSesion) {

        productoRest.agregarUsuario(usuarioSesion);
        return productoRest.put(producto, PddMetaProductoDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_PRODUCTO,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar Meta producto por su identificador
     * @param id                Long que contiene el identificador del producto
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto productoRest con la información correspondiente
     */
    @GetMapping("/eliminarMetaProducto/{idProducto}")
    @ResponseBody
    public PddMetaProductoDTO eliminarMetaProducto(@PathVariable("idProducto") Long id,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {

        productoRest.agregarUsuario(usuarioSesion);
        return productoRest.delete("/ipplandistrital/eliminar_meta_producto/" + id,
                new ParameterizedTypeReference<PddMetaProductoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar anualización
     * @param draw              int que sirve para ejecutar la consulta
     * @param start             int que indica el numero de registro donde va a retornar la consulta
     * @param length            int cantidad de registos a retornar
     * @param req               peticion http del cliente
     * @param idAtributo        Long que contiene el identificador del Meta producto
     * @return una respuesta HTTP con la informacion de la lista de anualización
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaAnualizacionEntidadesByPage/{idMetaProducto}")
    public ResponseEntity listarAnualizacion(@RequestParam("draw") int draw, @RequestParam("start") int start,
                                             @RequestParam("length") int length, HttpServletRequest req,
                                             @PathVariable("idMetaProducto") Long idAtributo) {
        PddMetaProductoDTO producto = new PddMetaProductoDTO();

        producto.setIdMetaResultado(idAtributo);

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            producto.setTamanioPagina(Integer.MAX_VALUE);
            producto.setPagina(pageNo - 1);
        } else {
            producto.setTamanioPagina(length);
            producto.setPagina(pageNo - 1);
        }

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(producto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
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
     * Implementación del metodo para listar indicadores Meta productos
     * @param draw                  int que sirve para ejecutar la consulta
     * @param start                 int que indica el numero de registro donde va a retornar la consulta
     * @param length                int cantidad de registos a retornar
     * @param req                   peticion http del cliente
     * @param idMetaProducto        Long que contiene el identificador del Meta producto
     * @return una respuesta HTTP con la informacion de la lista de indicadores Meta productos
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @PostMapping("/listaIndicadoresProductosByPage/{idMetaProducto}")
    public ResponseEntity listarIndicadoresMetaProducto(@RequestParam("draw") int draw,
                                                        @RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req,
                                                        @PathVariable("idMetaProducto") Long idMetaProducto) {

        PddMpIndicadorDTO producto = new PddMpIndicadorDTO();

        producto.setIdMetaProducto(idMetaProducto);
        producto.setEsFormulacion(0L);
        String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
        String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
        String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
        String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
        String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
        String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
        String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
        String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
        String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
        String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
        String search10 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
        String search11 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_11);
        String search12 = req.getParameter("columns[12][search][value]");
        String search13 = req.getParameter("columns[13][search][value]");
        int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
        String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
        String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

        if (!"".equals(search0) && search0.matches("\\d+")) {
            producto.setIdMetaProdIndFiltro(search0);
        } else {
            producto.setIdMetaProdIndFiltro(null);
        }
        producto.setNombreIndicador(search1);
        if (!"".equals(search2)) {
            producto.setMagnitudString(search2.replace(',', '.'));
        }
        producto.setPeriodicidad(search3);
        producto.setNombreEstado(search4);
        producto.setStringLsAgregacionMpIndicaro(search5);

        if (!"".equals(search6)) {
            producto.setLongFuenteExterna(Long.parseLong(search6));
        } else {
            producto.setLongFuenteExterna(null);
        }

        producto.setFuente(search7);
        if (!"".equals(search8)) {
            producto.setLongLineaBase(Long.parseLong(search8));
        } else {
            producto.setLongLineaBase(null);
        }

        if (!"".equals(search9)) {
            producto.setMagnitudLbString(search9.replace(',', ','));
        }
        producto.setLineaBaseDesc(search10);
        if (!"".equals(search11)) {
            producto.setEsPdd(Long.parseLong(search11));
        } else {
            producto.setEsPdd(null);
        }

        if (!"".equals(search12)) {
            if (!search12.contains(".")) {
                search12 = search12.replace(",", ".");
                producto.setPonderacionMpIndicadorStringFiltro(search12);

            } else {
                producto.setPonderacionMpIndicadorStringFiltro("null");
            }
        } else {
            producto.setPonderacionMpIndicadorStringFiltro(null);

        }

        if (!"".equals(search13) && !search13.matches("\\d+")) {
            producto.setFechaCreacion(search13);

        }

        int pageNo = (start) / length + 1;

        if (length == -1) {
            length = Integer.MAX_VALUE;
            pageNo = 1;
            producto.setTamanioPagina(Integer.MAX_VALUE);
            producto.setPagina(pageNo - 1);
        } else {
            producto.setTamanioPagina(length);
            producto.setPagina(pageNo - 1);
        }

        producto.setColumnaOrdenar(name);
        producto.setTipoOrden(sortDir);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(producto);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR,
                NHSPDDConstantes.TIPO_CORE);

        if (length == -1) {
            length = res.getTotal().intValue();
        }
        Pageable pageRequest = PageRequest.of(pageNo, length);

        Page<PddMpIndicadorDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

        DataTable<PddMpIndicadorDTO> dataTable = new DataTable<>();
        dataTable.setTotalPonderacion(res.getTotalPonderacion());
        dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
        dataTable.setData(responseData.getContent());
        dataTable.setRecordsTotal(res.getTotal());
        dataTable.setRecordsFiltered(res.getTotal());
        dataTable.setDraw(draw);
        dataTable.setStart(start);

        return ResponseEntity.ok(dataTable);

    }

    /**
     * Implementación del metodo para consultar meta productos por  indicadores
     * @param idProducto        Long que contiene el identificador del producto
     * @return objeto res con la información correspondiente
     */
    @GetMapping("/consultarMetaProductosIndicadores/{idMetaProducto}")
    @ResponseBody
    public GenericoDTO consultarMetaProductosIndicadores(@PathVariable("idMetaProducto") Long idProducto) {
        PddMpIndicadorDTO producto = new PddMpIndicadorDTO();
        GenericoDTO res;
        producto.setIdMetaProducto(idProducto);
        producto.setPagina(0);
        producto.setEsFormulacion(0L);
        producto.setTamanioPagina(Integer.MAX_VALUE);
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR,
                NHSPDDConstantes.TIPO_CORE);

        return res;
    }

    /**
     * Implementación del metodo para agregar indicador meta producto
     * @param producto          objeto PddIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicadorProductoRest con la información correspondiente
     */
    @PostMapping("/agregarIndicadorMetaProducto")
    @ResponseBody
    public PddMpIndicadorDTO agregarIndicadorMetaProducto(PddIndicadorDTO producto,
                                                          @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        indicadorProductoRest.agregarUsuario(usuarioSesion);
        return indicadorProductoRest.post(parametro, new ParameterizedTypeReference<PddMpIndicadorDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_INDICADOR,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar indicador meta producto
     * @param indicador         objeto PddIndicadorDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto indicadorRest con la información correspondiente
     */
    @PostMapping("/editarIndicadorMetaProducto")
    @ResponseBody
    public PddIndicadorDTO editarIndicadorMetaProducto(PddIndicadorDTO indicador,
                                                       @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(indicador);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        indicadorRest.agregarUsuario(usuarioSesion);
        return indicadorRest.post(parametro, new ParameterizedTypeReference<PddIndicadorDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_INDICADOR_Y_PRB_INDICADOR,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para eliminar meta producto indicador por su identificador
     * @param id                Long que contiene el identificador del indicador
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return Un objeto de tipo PddMpIndicadorDTO con la informacion requerida
     */
    @GetMapping("/eliminarMetaProductoIndicador/{idIndicador}")
    @ResponseBody
    public PddMpIndicadorDTO eliminarMetaProductoIndicador(@PathVariable("idIndicador") Long id,
                                                           @ModelAttribute("usuarioSesion") String usuarioSesion) {

        indicadorProductoRest.agregarUsuario(usuarioSesion);
        return indicadorProductoRest.delete("/ipplandistrital/eliminar_meta_producto_indicador/" + id,
                new ParameterizedTypeReference<PddMpIndicadorDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para listar entidades
     * @param idMetaProducto        Long que contiene el identificador del Meta preoducto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/listaEntidadesByPage/{idIndicador}")
    @ResponseBody
    public GenericoDTO listarEntidades(@PathVariable("idIndicador") Long idMetaProducto) {

        PddMpIndicadorEntidadDTO entidad = new PddMpIndicadorEntidadDTO();

        entidad.setIdMetaProdInd(idMetaProducto);
        entidad.setPagina(0);
        entidad.setTamanioPagina(Integer.MAX_VALUE);

        String parametro = "";

        try {
            parametro = mapper.writeValueAsString(entidad);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, entidad.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }

        return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_ENTIDADES,
                NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para agregar entidad
     * @param producto          objeto PddMpIndicadorEntidadDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/agregarEntidad")
    @ResponseBody
    public PddMpIndicadorEntidadDTO agregarEntidad(PddMpIndicadorEntidadDTO producto,
                                                   @ModelAttribute("usuarioSesion") String usuarioSesion) {
        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(producto);

        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
        }
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.post(parametro, new ParameterizedTypeReference<PddMpIndicadorEntidadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_MP_INDICADOR_ENTIDAD, NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para editar entidad
     * @param producto          objeto PddMpIndicadorEntidadDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/editarEntidad")
    @ResponseBody
    public PddMpIndicadorEntidadDTO editarEntidad(PddMpIndicadorEntidadDTO producto,
                                                  @ModelAttribute("usuarioSesion") String usuarioSesion) {

        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.put(producto, PddMpIndicadorEntidadDTO.class,
                NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_MP_INDICADOR_ENTIDAD,
                NHSPDDConstantes.TIPO_CORE);
    }

    /**
     * Implementación del metodo para eliminar entidad
     * @param peticion          objeto PddMpIndicadorEntidadDTO
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadRest con la información correspondiente
     */
    @PostMapping("/eliminarEntidad")
    @ResponseBody
    public PddMpIndicadorEntidadDTO eliminarEntidad(PddMpIndicadorEntidadDTO peticion,
                                                    @ModelAttribute("usuarioSesion") String usuarioSesion) {


        String parametro = "";
        try {
            parametro = mapper.writeValueAsString(peticion);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        entidadRest.agregarUsuario(usuarioSesion);
        return entidadRest.post(parametro, new ParameterizedTypeReference<PddMpIndicadorEntidadDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_MP_INDICADOR_ENTIDAD, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para obtener anualización entidades por id mpy vigencias
     * @param idMetaProducto        Long que contiene el identificador del Meta preoducto
     * @return objeto listaGenerico con la información correspondiente
     */
    @GetMapping("/obtener_todos_mp_anualizar_total_magnitud_y_valor_por_vigencia_y_id_mp/{idMetaProducto}")
    @ResponseBody
    public GenericoDTO obtenerAnualizacionEntidadesPorIdMPYVIgencias(
            @PathVariable("idMetaProducto") Long idMetaProducto) {

        return listaGenerico
                .get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_MP_ANUALIZAR_POR_VIGENCIA_ID_MP
                        + idMetaProducto, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

    }

    /**
     * Implementación del metodo para registrar archivo hvindmp
     * @param file              objero MultipartFile
     * @param idIndicador       Long que contiene el identificador del indicador
     * @param nombreArchivo     String con el nombre del archivo
     * @return objeto respuesta con la información correspondiente
     * @throws IOException      excepcion lectura o escritura archivo
     */
    @PostMapping("/registrarArchivoHVIndMP")
    @ResponseBody
    public PddIndicadorDTO registrarArchivoRespaldoBp(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam("idIndicador") Long idIndicador, @RequestParam("nombreArchivo") String nombreArchivo) throws IOException {
        PddIndicadorDTO peticion = new PddIndicadorDTO();

        Path directorio = Paths.get(rutaHvIndicador);

        String tempFileName = directorio.toFile().getAbsolutePath() + File.separator + file.getOriginalFilename();

        peticion.setNombreArchivo(file.getOriginalFilename());
        peticion.setIdIndicador(idIndicador);
        try (FileOutputStream fo = new FileOutputStream(tempFileName)) {
            fo.write(file.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ArchivosPlanosController.class);
        }

        if (!"null".equals(nombreArchivo)) {
            String tempFileNameBorrar = directorio.toFile().getAbsolutePath() + File.separator + nombreArchivo;
            File f = new File(tempFileNameBorrar);
            Files.delete(f.toPath());


            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            PddIndicadorDTO respuesta = indicadorRest.post(parametro, new ParameterizedTypeReference<PddIndicadorDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ASOCIAR_ARCHIVO_INDICADOR, NHSPDDConstantes.TIPO_CORE);
            respuesta.setDescripcion("El documento se ha modificado con éxito");
            return respuesta;
        } else {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            PddIndicadorDTO respuesta = indicadorRest.post(parametro, new ParameterizedTypeReference<PddIndicadorDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_ASOCIAR_ARCHIVO_INDICADOR, NHSPDDConstantes.TIPO_CORE);
            respuesta.setDescripcion("El documento se ha cargado con éxito");
            return respuesta;
        }


    }

    /**
     * Implementación del metodo para limpiar componentes
     * @param sessionStatus     objeto de tipo SessionStatus
     */
    @RequestMapping("/componentescontrollercleanup")
    public void cleanUp(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
    }

}
