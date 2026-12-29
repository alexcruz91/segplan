package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalConsultarService;
import co.gov.sdp.spdd.data.irepositorio.afs.IComponenteGestionUsuarioRepo;
import co.gov.sdp.spdd.data.model.afs.ComponenteGestionUsuario;
import co.gov.sdp.spdd.data.model.view.VPlanificacionesEntidad;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP
 * Capítulos 10, 11, 14, 15, 16 y 17. Permite que el controlador pueda utilizar
 * los servicios de consultar
 *
 * @author DANIEL, SEBASTIAN, BRYAN
 * @version 1.0 02/03/2020
 */
@Service
public class IPPlanDistritalConsultarService extends TipoReferenciaConversion
        implements IIPPlanDistritalConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Inyeccion del SessionFacade del modulo BP
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    HttpServletRequest request;
    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    IComponenteGestionUsuarioRepo componenteGestionUsuarioRepo;

    private static final String CONST_BR = "</br>";
    private static final String CONST_BR_FORMAT = "</br>%s%s %s: %s ";

    private static final String CONST_BREAKING_SPACE = "&nbsp;";

    private static final String CONST_META_RESULTADO = "</br>%sMeta Resultado %s:%s ";

    private static final String CONST_META_PRODUCTO = "</br>%sMeta Producto %s: %s ";

    private static final String CONST_INDICADOR = "</br>%sIndicador %s:%s ";

    private static final String CONST_PLANIFICACION_ID = "idPlanificacion";

    @Override
    public GenericoDTO pddObtenerPaginado(PddDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO pddObtenerPaginadoPa(PddDTO peticion) throws SpddExceptions {
        ReglaNegocioLsDTO estadoVigente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("PDD_ESTADO_VIGENTE");
        ReglaNegocioLsDTO estadoFinalizado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("PDD_ESTADO_FINALIZADO");
        peticion.setTipoOrden("desc");
        peticion.setColumnaOrdenar("idPlanDesarrollo");
        peticion.setIdLsEstadosConcat(estadoVigente.getValor() + NHSPDDConstantes.CARACTER_PUNTOYCOMA + estadoFinalizado.getValor());
        GenericoDTO respuesta = sessionFacadeIP.consultarPddPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PddDTO consultarPddPorId(Long id) throws SpddExceptions {
        PddDTO respuesta = sessionFacadeIP.consultarPddPorID(id);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPddNivelPorIdPlanDesarrolloDistrital(Long idPlan) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(idPlan);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPdlPorFiltro(PdlDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPdlPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDL_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPlanDesarrolloLocal() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPlanDesarrolloLocal();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDL_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PdlDTO consultarPlanDesarrolloLocalPorId(Long idPlanLocal) throws SpddExceptions {
        PdlDTO respuesta = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPlanLocal);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDL_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelPorIdPlanLocal(Long idPlanLocal) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(idPlanLocal);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDL_NIVEL_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(PddNivelAtributoDTO peticion)
            throws SpddExceptions {
        List<Long> idsFiltroNivelDos = null;
        if (peticion.isFiltrarRelacionNivelDos()) {
            List<ComponenteGestionUsuario> lista = componenteGestionUsuarioRepo.findByUsuario(peticion.getUsuarioSesion());
            idsFiltroNivelDos = lista.stream().mapToLong(m -> m.getIdComponenteGestion().getIdAtributo()).boxed().collect(Collectors.toList());
        }
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdPddNivelPaginado(peticion, idsFiltroNivelDos);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarEstructuraPddNivelAtributoPorIdPddNivelPaginadoHastaMP(PddNivelAtributoDTO peticion) throws SpddExceptions {
        List<Long> idsFiltroNivelDos = null;
        if (peticion.isFiltrarRelacionNivelDos()) {
            List<ComponenteGestionUsuario> lista = componenteGestionUsuarioRepo.findByUsuario(peticion.getUsuarioSesion());
            idsFiltroNivelDos = lista.stream().mapToLong(m -> m.getIdComponenteGestion().getIdAtributo()).boxed().collect(Collectors.toList());
        }
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdPddNivelPaginado(peticion, idsFiltroNivelDos);
        List<PddNivelAtributoDTO> listaPddNivelAtributos = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListaPddNivelAtributoDTO);
        List<PddMetaProductoDTO> listaMetasProductoEncontradas;
        List<PddNivelAtributoDTO> listaEstructuraEncontrada = new ArrayList<>();
        PddNivelDTO nivel = sessionFacadeIP.consultarPddNivelPorID(peticion.getIdPddNivel());
        GenericoDTO genericoNivelesPDD = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(nivel.getIdPlanDesarrollo());
        boolean tieneDosNiveles = genericoNivelesPDD.getLstObjectsDTO().size() == 2;
        for (PddNivelAtributoDTO nivelAtributoDTO : listaPddNivelAtributos) {
            if (tieneDosNiveles) {
                listaMetasProductoEncontradas = sessionFacadeIP.consultarMetasResultadoProductoPorNivelAtributoPropositoDosNiveles(nivelAtributoDTO.getIdAtributo());
            } else {
                listaMetasProductoEncontradas = sessionFacadeIP.consultarMetasResultadoProductoPorNivelAtributoProposito(nivelAtributoDTO.getIdAtributo());
            }
            if (!listaMetasProductoEncontradas.isEmpty()) {

                PddMetaProductoDTO metaProductoDTO = listaMetasProductoEncontradas.get(0);
                PddNivelAtributoDTO nivelMetaProducto = new PddNivelAtributoDTO();
                nivelMetaProducto.setIdAtributo(metaProductoDTO.getIdMetaProducto());
                listaEstructuraEncontrada.add(nivelMetaProducto);

                PddMetaResultadoDTO metaResultadoDTO = sessionFacadeIP.consultarPddMetaResultadoPorId(metaProductoDTO.getIdMetaResultado());
                PddNivelAtributoDTO nivelMetaResultado = new PddNivelAtributoDTO();
                nivelMetaResultado.setIdAtributo(metaResultadoDTO.getIdMetaResultado());
                nivelMetaProducto.setDenominacion(metaResultadoDTO.getComplemento());
                listaEstructuraEncontrada.add(nivelMetaResultado);

                PddNivelAtributoDTO proyectoEstrategicoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(metaResultadoDTO.getIdProyEstrategico());
                listaEstructuraEncontrada.add(proyectoEstrategicoDTO);

                PddNivelAtributoDTO programaDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(proyectoEstrategicoDTO.getIdAtributoPadre());
                listaEstructuraEncontrada.add(programaDTO);

                listaEstructuraEncontrada.add(nivelAtributoDTO);


                break;
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEstructuraEncontrada));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        respuesta.setBooleanGeneral(tieneDosNiveles);

        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddMetaResultadoProyectoEstrategico(PddMetaResultadoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddMetaResultado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_META_RESULTADO_POR_PROYECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(PdlDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP
                .consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(peticion.getIdPlanDesarrollo());

        List<PddMetaResultadoDTO> listaPddMetaResultadoDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeReferenceListaPddMetaResultadoDTO);

        // Se obtinen todos los pddNivel del pdd al cual esta relacionado el pdl, esto
        // para saber la informacion del pddNivel 1
        GenericoDTO genericoPddNivelDTO = sessionFacadeIP
                .consultarPddNivelPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        PddNivelDTO pddNivelDTONivel1 = objectMapper.convertValue(genericoPddNivelDTO.getLstObjectsDTO().get(1),
                typeReferencePddNivelDTO);

        // Se obtiene la informacion del nivelAtributo de nivel 1 por medio del nivel
        // atributo de ultimo nivel enviado por parametro.
        PdlNivelAtributoDTO pdlNivelAtributoDTODeNivel1Seleccionado = sessionFacadeIP
                .consultarPdlNivelAtributoPorId(peticion.getIdPdlNivelAtributoSeleccionado());
        boolean iterar = true;
        while (iterar) {
            if (pdlNivelAtributoDTODeNivel1Seleccionado.getIdAtributoPadre() == null || pdlNivelAtributoDTODeNivel1Seleccionado.getCodigoPdlNivel().equals(2L)) {
                iterar = false;
            }

            if (iterar) {
                pdlNivelAtributoDTODeNivel1Seleccionado = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(pdlNivelAtributoDTODeNivel1Seleccionado.getIdAtributoPadre());
            }
        }
        Long numeroNivelAtributo = pdlNivelAtributoDTODeNivel1Seleccionado.getNumero();

        // Se obtiene el nivelAtributo de nivel 1 del pdd correspondiente al nivel
        // atributo de nivel 1 seleccionado en pdl
        PddNivelAtributoDTO pddNivelAtributoDTODeNivel1Seleecionado = sessionFacadeIP
                .consultarPddNivelAtributoPorNumeroDePddNivelAtributoYIdPddNivel(numeroNivelAtributo,
                        pddNivelDTONivel1.getIdPddNivel());

        List<PddMetaResultadoDTO> listaPddMetaResultadoDTORespectoAlNivelAtributoSeleccionado = new ArrayList<>();

        // Se recorre todas las metas resultados para determinar cual corresponde con el
        // nivelAtributo selecciondo segun el pdd
        for (PddMetaResultadoDTO pddMetaResultadoDTOTemp : listaPddMetaResultadoDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOAux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTOTemp.getIdProyEstrategico());
            iterar = true;
            while (iterar) {
                if (pddNivelAtributoDTOAux.getIdAtributoPadre() == null || pddNivelAtributoDTOAux.getCodigoPddNivel().equals(2L)) {
                    iterar = false;
                }

                if (iterar) {
                    pddNivelAtributoDTOAux = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoDTOAux.getIdAtributoPadre());
                }
            }

            if (pddNivelAtributoDTOAux.getIdAtributo().equals(pddNivelAtributoDTODeNivel1Seleecionado.getIdAtributo())
                    && (pddMetaResultadoDTOTemp.getEsFormulacion().equals(0L)
                    || pddMetaResultadoDTOTemp.getEsFormulacion().equals(2L))) {
                listaPddMetaResultadoDTORespectoAlNivelAtributoSeleccionado.add(pddMetaResultadoDTOTemp);
            }
        }

        List<PddMetaResultadoDTO> metasResultadoCreadas = sessionFacadeIP.consultarMRCreadasPDL(peticion.getIdPlanLocal());
        if(CollectionUtils.isNotEmpty(metasResultadoCreadas)){
            listaPddMetaResultadoDTORespectoAlNivelAtributoSeleccionado.addAll(metasResultadoCreadas);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMetaResultadoDTORespectoAlNivelAtributoSeleccionado));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(PddNivelAtributoDTO peticion)
            throws SpddExceptions {
        PddNivelAtributoDTO pddNivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdAtributoPadre());
        PddNivelDTO pddNivelDTO = sessionFacadeIP.consultarPddNivelPorID(pddNivelAtributoDTO.getIdPddNivel());
        List<Long> idsFiltroNivelDos = null;
        if (pddNivelDTO.getCodNivel().equals(1L) && peticion.isFiltrarRelacionNivelDos()) { //Si es nivel 1
            List<ComponenteGestionUsuario> lista = componenteGestionUsuarioRepo.findByUsuario(peticion.getUsuarioSesion());
            idsFiltroNivelDos = lista.stream().mapToLong(m -> m.getIdComponenteGestion().getIdAtributo()).boxed().collect(Collectors.toList());
        }
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(peticion, idsFiltroNivelDos);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddIndicadorMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarIndicadoresMetaResultado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_META_RESULTADO_INDICADOR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarMetaProductoPorMR(PddMetaProductoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarMetaProductoPorMR(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_META_PRODUCTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(PdlNivelAtributoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDL_NIVEL_ATRIBUTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarIndicadoresMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarIndicadorMetaProducto(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_META_PRODUCTO_INDICADOR_CORRECTO, peticion.getLenguaje()));
        return respuesta;
    }


    @Override
    public GenericoDTO consultarMpIndicadoresPorIdMetaProductoYEntidad(Long idMetaProducto, String codigoEntidad)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
        peticionMpIndicadorEntidadDTO.setIdMetaProducto(idMetaProducto);
        peticionMpIndicadorEntidadDTO.setCodigoEntidad(codigoEntidad);

        GenericoDTO genericoPddMpIndicadorEntidad = sessionFacadeIP
                .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);

        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                genericoPddMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

        HashMap<Long, PddMpIndicadorDTO> mapaMpIndicadorDTORespuesta = new HashMap<>();

        for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO : listaPddMpIndicadorEntidadDTO) {

            if (!mapaMpIndicadorDTORespuesta.containsKey(pddMpIndicadorEntidadDTO.getIdMetaProdInd())) {
                PddMpIndicadorDTO pddMpIndicadorDTOAuxiliar = sessionFacadeIP.obtenerIndicadorMp(pddMpIndicadorEntidadDTO.getIdMetaProdInd());

                mapaMpIndicadorDTORespuesta.put(pddMpIndicadorDTOAuxiliar.getIdMetaProdInd(), pddMpIndicadorDTOAuxiliar);
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(mapaMpIndicadorDTORespuesta.values()));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(PdlNivelAtributoDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPdlNivelAtributoPorIdAtributoPadre(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDL_NIVEL_ATRIBUTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosMpEntidad(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarIndicadorEntidadMetaProducto(peticion);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<PddMpIndicadorEntidadDTO>> type = new TypeReference<List<PddMpIndicadorEntidadDTO>>() {
        };
        List<PddMpIndicadorEntidadDTO> resultado = new ArrayList<>();
        List<PddMpIndicadorEntidadDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), type);
        for (PddMpIndicadorEntidadDTO indicadorEntidad : lista) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + indicadorEntidad.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            String nombreEntidad = entidades.getObjetos().get(0).getNombre();

            if (entidades.getObjetos().get(0).getCodigoEntidad() != null
                    && !entidades.getObjetos().get(0).getCodigoEntidad().equals("")) {
                indicadorEntidad.setNombreEntidad(nombreEntidad);
            } else {
                indicadorEntidad.setNombreEntidad(NHSPDDConstantes.CORE_SEGURIDAD_ENTIDAD_PLANEACION);
            }
            resultado.add(indicadorEntidad);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(resultado));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_MP_ENTIDADES_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosRangoPonderacion() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosRangoPonderacion();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_RANGO_PONDERACION, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarRangoPonderacionPorIdPdd(Long idRango) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerPddRangoPonderacionPorIdPdd(idRango);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_RANGO_PONDERACION, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(Long idPlanDesarrollo) throws SpddExceptions {
        ArbolCompromisoDTO respuesta = sessionFacadeIP.consultarNivelesComponentesDesbalanceados(idPlanDesarrollo);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_DESARROLLO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(Long idPlanLocal) throws SpddExceptions {
        ArbolCompromisoDTO respuesta = sessionFacadeIP.consultarNivelesComponentesDesbalanceadosParaPdl(idPlanLocal);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_DESARROLLO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosIndicadoresMetaProducto() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosMetaProductosEntidades();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_MP_ENTIDADES_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public PdlDTO consultarPdlVigente(String codigoEntidad) throws SpddExceptions {
        PdlDTO respuesta = sessionFacadeIP.consultarPdlVigente(codigoEntidad);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDL_VIGENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddAjusteConcejoPorIdPdd(idPlanDesarrollo);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_MP_ENTIDADES_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadConEntidadYAnualizacionPorIdMetaProducto(Long idMetaProducto)
            throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeIP.consultarTodasMpEntidadPorIdMetaProducto(idMetaProducto);
        PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.obtenerMetaProductoPorId(idMetaProducto);

        TypeReference<List<PddMpEntidadDTO>> typeListaPddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };
        List<PddMpEntidadDTO> listaPddMpEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListaPddMpEntidadDTO);

        GenericoDTO aux;

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        sector.agregarToken(token.substring(6));

        for (PddMpEntidadDTO lista : listaPddMpEntidadDTO) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + lista.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            if (entidades.getObjetos().get(0).getCodigoSector() != null) {
                RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                + entidades.getObjetos().get(0).getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                        });
                lista.setSectorEntidad(sectores.getObjetos().get(0).getDescripcion());
            }

            lista.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

            aux = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(lista.getIdMpEntidad());

            TypeReference<List<PddMpEntidadAnualizarDTO>> typeListaPddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
            };
            List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO = objectMapper
                    .convertValue(aux.getLstObjectsDTO(), typeListaPddMpEntidadAnualizarDTO);

            // Se pasan a llenar los campos

            lista.setEsFormulacion(metaProductoDTO.getEsFormulacion());
            lista.setBloquearPPI(metaProductoDTO.getBloqueaPpi());

            switch (listaPddMpEntidadAnualizarDTO.size()) {
                case 1:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                    lista.setTotalAnualizacion(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                    break;
                case 2:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                    lista.setTotalAnualizacion(listaPddMpEntidadAnualizarDTO.get(0).getValor()
                            .add(listaPddMpEntidadAnualizarDTO.get(1).getValor()));

                    break;
                case 3:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                    lista.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                    lista.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getValor());

                    lista.setTotalAnualizacion((listaPddMpEntidadAnualizarDTO.get(0).getValor()
                            .add(listaPddMpEntidadAnualizarDTO.get(1).getValor()))
                            .add(listaPddMpEntidadAnualizarDTO.get(2).getValor()));

                    break;
                case 4:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                    lista.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                    lista.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getValor());

                    lista.setVigenciaMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getVigencia());
                    lista.setValorMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getValor());

                    lista.setTotalAnualizacion(((listaPddMpEntidadAnualizarDTO.get(0).getValor()
                            .add(listaPddMpEntidadAnualizarDTO.get(1).getValor()))
                            .add(listaPddMpEntidadAnualizarDTO.get(2).getValor()))
                            .add(listaPddMpEntidadAnualizarDTO.get(3).getValor()));

                    break;
                case 5:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                    lista.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                    lista.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getValor());

                    lista.setVigenciaMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getVigencia());
                    lista.setValorMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getValor());

                    lista.setVigenciaMpEntAnualiza5(listaPddMpEntidadAnualizarDTO.get(4).getVigencia());
                    lista.setValorMpEntAnualiza5(listaPddMpEntidadAnualizarDTO.get(4).getValor());

                    lista.setTotalAnualizacion((((listaPddMpEntidadAnualizarDTO.get(0).getValor()
                            .add(listaPddMpEntidadAnualizarDTO.get(1).getValor()))
                            .add(listaPddMpEntidadAnualizarDTO.get(2).getValor()))
                            .add(listaPddMpEntidadAnualizarDTO.get(3).getValor()))
                            .add(listaPddMpEntidadAnualizarDTO.get(4).getValor()));

                    break;
                default:
                    break;

            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddAjusteConsejoPorFiltro(pddAjusteConcejoDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPddTemaTransversalPorFiltro(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddTemaTransversalPorFiltro(pddTemaTransversalDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddSubtemaTransversalPorFiltro(pddSubtemaTransversalDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(Long idSubtema) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddSubtemaEntidadPorIdSubtema(idSubtema);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<PddSubtemaEntidadDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<PddSubtemaEntidadDTO>>() {
        };
        List<PddSubtemaEntidadDTO> listaPddSubtemaEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListaPddSubtemaEntidadDTO);
        listaPddSubtemaEntidadDTO.forEach(iterador -> {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + iterador.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            iterador.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

        });
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddSubtemaEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<PddSubtemaEntidadDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<PddSubtemaEntidadDTO>>() {
        };
        List<PddSubtemaEntidadDTO> listaPddSubtemaEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListaPddSubtemaEntidadDTO);
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        for (PddSubtemaEntidadDTO pddSubtemaEntidadDTO : listaPddSubtemaEntidadDTO) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddSubtemaEntidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            if (!entidades.getObjetos().isEmpty()) {
                if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                    pddSubtemaEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                } else {
                    pddSubtemaEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddSubtemaEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(Long idTema, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.obtenerPorIdTemaIdPlanificacionSeg(idTema, idPlanificacion);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<PddSubtemaEntidadDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<PddSubtemaEntidadDTO>>() {
        };
        List<PddSubtemaEntidadDTO> listaPddSubtemaEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListaPddSubtemaEntidadDTO);
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        for (PddSubtemaEntidadDTO pddSubtemaEntidadDTO : listaPddSubtemaEntidadDTO) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddSubtemaEntidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            if (!entidades.getObjetos().isEmpty()) {
                if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                    pddSubtemaEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                } else {
                    pddSubtemaEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddSubtemaEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerEntidadPorIdTema(idTema);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<PddSubtemaEntidadDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<PddSubtemaEntidadDTO>>() {
        };
        List<PddSubtemaEntidadDTO> listaPddSubtemaEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListaPddSubtemaEntidadDTO);
        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
        for (PddSubtemaEntidadDTO pddSubtemaEntidadDTO : listaPddSubtemaEntidadDTO) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddSubtemaEntidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            if (!entidades.getObjetos().isEmpty()) {
                if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                    pddSubtemaEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                } else {
                    pddSubtemaEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getCodigoEntidad());
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddSubtemaEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }


    @Override
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(Long idSubtema) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarTodosPaActUbiTransvPorIdSubtema(idSubtema);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PA_ACT_UBI_TRANSV_POR_ID_SUBTEMA_EXITOSO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PddDTO obtenerBloqueoCarga(Long id) throws SpddExceptions {
        return sessionFacadeIP.consultarPddPorID(id);
    }

    @Override
    public GenericoDTO validarCierreVersiones(Long idPlanDesarrollo) throws SpddExceptions {

        List<PddMetaResultadoDTO> listatypePddMetaResultadoDTO = sessionFacadeIP
                .obtenerTodosMetaResultadoPorIdPdd(idPlanDesarrollo);

        GenericoDTO respuesta = new GenericoDTO();

        PddMetaProductoDTO auxMetaProducto = new PddMetaProductoDTO();
        for (PddMetaResultadoDTO metaResultadoDTO : listatypePddMetaResultadoDTO) {

            auxMetaProducto.setIdMetaResultado(metaResultadoDTO.getIdMetaResultado());

            // Meta productos asociados
            GenericoDTO metaProductosAsociados = sessionFacadeIP
                    .consultarTodosMetaProductosAsociadosAMetaRFiltrado(auxMetaProducto);

            TypeReference<List<PddMetaProductoDTO>> typePddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
            };
            List<PddMetaProductoDTO> listatypePddMetaProductoDTO = objectMapper
                    .convertValue(metaProductosAsociados.getLstObjectsDTO(), typePddMetaProductoDTO);

            if (!listatypePddMetaProductoDTO.isEmpty()) {
                PddMpIndicadorDTO auxPddMpIndiador = new PddMpIndicadorDTO();
                for (PddMetaProductoDTO metaProducto : listatypePddMetaProductoDTO) {
                    auxPddMpIndiador.setIdMetaProducto(metaProducto.getIdMetaProducto());

                    // Indicadores Asociados
                    GenericoDTO indicadorMpAsociados = sessionFacadeIP
                            .consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(auxPddMpIndiador);

                    if (indicadorMpAsociados.getLstObjectsDTO().isEmpty()) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(
                                "Meta Producto sin indicador asociado: " + metaProducto.getComplemento());
                        return respuesta;

                    }
                    PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
                    auxPddMpAnualizarDTO.setIdMetaProducto(metaProducto.getIdMetaProducto());

                    // Anualizaciones Asociados
                    GenericoDTO anualizarAsociado = sessionFacadeIP
                            .consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(auxPddMpAnualizarDTO);
                    if (anualizarAsociado.getLstObjectsDTO().isEmpty()) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta("Meta Producto sin anualizar: " + metaProducto.getComplemento());
                        return respuesta;
                    }
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        "Meta Resultado sin Meta Producto asociada: " + metaResultadoDTO.getComplemento());
                return respuesta;
            }

        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_COMO_VAMOS_A_SOLUCIONAR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddIndicadorCargadoDeArchivo();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodospdlNivelAtributoFiltrado(PdlNivelAtributoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodospdlNivelAtributoFiltrado(peticion);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPddNivelAtributofiltrados(PddNivelAtributoDTO pddNivelAtributoDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosPddNivelAtributofiltrados(pddNivelAtributoDTO);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(PddMrPdlDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(peticion);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public PddMrPdlDTO consultarMetaResultadoParaPdlporId(Long idPddMrPdl) throws SpddExceptions {
        PddMrPdlDTO respuesta = sessionFacadeIP.consultarPddMrPdlPorId(idPddMrPdl);
        if (respuesta.getIdPddMrPdl() != null) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosMetaProductoPorDosRutas(idPlanDesarrollo);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAnualizacionEntidadesPorIdMPYVIgencias(Long idMetaProducto) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        // obtener el MP
        PddMetaProductoDTO metaP = sessionFacadeIP.obtenerMetaProductoPorId(idMetaProducto);
        // obtener PDD asociado a MP
        PddDTO pddDto = sessionFacadeIP.consultarPddPorID(metaP.getIdPlanDesarrollo());

        if (pddDto != null && pddDto.getIdPlanDesarrollo() != null) {

            List<PddMpEntidadAnualizarDTO> anualizaciones = new ArrayList<>();

            BigDecimal totalMagnitud = new BigDecimal(0);
            BigDecimal totalValor = new BigDecimal(0);

            for (int i = Integer.parseInt(pddDto.getYearInicio()); i <= Integer.parseInt(pddDto.getYearFinal()); i++) {
                PddMpEntidadAnualizarDTO aux = new PddMpEntidadAnualizarDTO();
                aux.setStringMagnitud(sessionFacadeIP
                        .totalizarMagnitudPorIdMpyVigencia(idMetaProducto, String.valueOf(i)).toString());
                totalMagnitud = totalMagnitud
                        .add(sessionFacadeIP.totalizarMagnitudPorIdMpyVigencia(idMetaProducto, String.valueOf(i)));
                aux.setStringValor(sessionFacadeIP
                        .totalizarValorDeMpEntidadAnualizarPorIdMpyVigencia(idMetaProducto, String.valueOf(i))
                        .toString());
                totalValor = totalValor.add(sessionFacadeIP
                        .totalizarValorDeMpEntidadAnualizarPorIdMpyVigencia(idMetaProducto, String.valueOf(i)));
                aux.setVigencia(String.valueOf(i));
                anualizaciones.add(aux);
            }

            respuesta.setStringTotalMagnitud(totalMagnitud.toString());
            respuesta.setStringTotalValor(totalValor.toPlainString());
            respuesta.setLstObjectsDTO(new ArrayList<>(anualizaciones));
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REALIZAR_PDD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;

    }

    @Override
    public RespuestaDTO validarPddMetaProductoSinPresupuesto(Long idPlanDesarrollo) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        GenericoDTO genericoMetaProductos = obtenerTodosMetaProductoPorDosRutas(idPlanDesarrollo);
        TypeReference<List<PddMetaProductoDTO>> typeListaPddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
        };
        List<PddMetaProductoDTO> listaPddMetaProductoDTO = objectMapper
                .convertValue(genericoMetaProductos.getLstObjectsDTO(), typeListaPddMetaProductoDTO);

        TypeReference<List<PddMpEntidadDTO>> typeListaPddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };

        StringBuilder cadenaRespuesta = new StringBuilder("");
        StringBuilder registrosHijos;

        for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {
            GenericoDTO genericoPddMpEntidad = consultarTodosPddMpEntidadConEntidadYAnualizacionPorIdMetaProducto(
                    pddMetaProductoDTOTemp.getIdMetaProducto());
            List<PddMpEntidadDTO> listaPddMpEntidadDTO = objectMapper
                    .convertValue(genericoPddMpEntidad.getLstObjectsDTO(), typeListaPddMpEntidadDTO);

            registrosHijos = new StringBuilder("");
            for (PddMpEntidadDTO pddMpEntidadDTOTemp : listaPddMpEntidadDTO) {

                if (pddMpEntidadDTOTemp.getTotalAnualizacion() == null
                        || pddMpEntidadDTOTemp.getTotalAnualizacion().equals(new BigDecimal(0))) {
                    registrosHijos.append(String.format("</br>&nbsp;&nbsp;&nbsp;• %s/%s",
                            pddMpEntidadDTOTemp.getSectorEntidad(), pddMpEntidadDTOTemp.getNombreEntidad()));
                }
            }

            if (!registrosHijos.toString().equals("")) {
                cadenaRespuesta.append(String.format("</br>• %s, %s, %s, %s: %s",
                        pddMetaProductoDTOTemp.getNombreVerbo(), pddMetaProductoDTOTemp.getMagnitud().toString(),
                        pddMetaProductoDTOTemp.getNombreUnidadMedida(), pddMetaProductoDTOTemp.getComplemento(),
                        registrosHijos.toString()));
            }

        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(cadenaRespuesta.toString());

        return respuesta;
    }

    @Override
    public RespuestaDTO validarTemasYSubTemas(PddTemaTransversalDTO pddTemaTransversalDTO) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();

        StringBuilder validadorTemas = new StringBuilder("");
        StringBuilder validadorSubtemas = new StringBuilder("");
        StringBuilder cadenaRespuesta = new StringBuilder("");
        PddSubtemaTransversalDTO parametro1 = new PddSubtemaTransversalDTO();
        GenericoDTO genericoTemas = sessionFacadeIP.consultarTodosPddTemaTransversalPorFiltro(pddTemaTransversalDTO);
        TypeReference<List<PddTemaTransversalDTO>> typeListaPddTemaTransversalDTO = new TypeReference<List<PddTemaTransversalDTO>>() {
        };
        TypeReference<List<PddSubtemaTransversalDTO>> typeListaPddSubtemaTransversalDTO = new TypeReference<List<PddSubtemaTransversalDTO>>() {
        };
        TypeReference<List<PddSubtemaEntidadDTO>> typeListaPddSubtemaEntidadDTO = new TypeReference<List<PddSubtemaEntidadDTO>>() {
        };
        List<PddTemaTransversalDTO> listaPddTemaTransversalDTO = objectMapper
                .convertValue(genericoTemas.getLstObjectsDTO(), typeListaPddTemaTransversalDTO);
        if (!listaPddTemaTransversalDTO.isEmpty()) {
            for (PddTemaTransversalDTO listaTemas : listaPddTemaTransversalDTO) {
                parametro1.setIdTema(listaTemas.getIdTema());
                GenericoDTO genericoSubTema = sessionFacadeIP.consultarTodosPddSubtemaTransversalPorFiltro(parametro1);
                List<PddSubtemaTransversalDTO> listaPddSubTemaTransversalDTO = objectMapper
                        .convertValue(genericoSubTema.getLstObjectsDTO(), typeListaPddSubtemaTransversalDTO);
                if (listaPddSubTemaTransversalDTO.isEmpty()) {
                    validadorTemas
                            .append(String.format("<li class=\"text-break\"> %s </li>", listaTemas.getDescripcion()));
                } else {
                    for (PddSubtemaTransversalDTO listaSubtemas : listaPddSubTemaTransversalDTO) {
                        GenericoDTO genericoSubTemaEntidad = sessionFacadeIP
                                .consultarTodosPddSubtemaEntidadPorIdSubtema(listaSubtemas.getIdSubtema());
                        List<PddSubtemaEntidadDTO> listaPddSubTemaEntidadDTO = objectMapper
                                .convertValue(genericoSubTemaEntidad.getLstObjectsDTO(), typeListaPddSubtemaEntidadDTO);
                        if (listaPddSubTemaEntidadDTO.isEmpty()) {
                            validadorSubtemas.append(String.format("<li class=\"text-break\"> %s - %s </li>",
                                    listaTemas.getDescripcion(), listaSubtemas.getDescripcion()));
                        }
                    }
                }
            }
            if (!validadorTemas.toString().equals("")) {
                if (!validadorSubtemas.toString().equals("")) {
                    cadenaRespuesta.append(String.format(
                            "<ul> <div class=\"texto\"> %s: </div> %s </ul>  <ul> <div class=\"texto\"> %s: </div> %s </ul>",
                            NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_VALIDACION_PDD_TEMA_TRANSVERSAL_SIN_SUB_TEMAS,
                                    PaqueteMensajeEnum.ERRORES, null),
                            validadorTemas.toString(),
                            NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_VALIDACION_PDD_SUB_TEMA_SIN_ENTIDADES,
                                    PaqueteMensajeEnum.ERRORES, null),
                            validadorSubtemas.toString()));
                } else {
                    cadenaRespuesta.append(String.format("<ul> <div class=\"texto\"> %s: </div> %s </ul>",
                            NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_VALIDACION_PDD_TEMA_TRANSVERSAL_SIN_SUB_TEMAS,
                                    PaqueteMensajeEnum.ERRORES, null),
                            validadorTemas.toString()));
                }
            } else if (!validadorSubtemas.toString().equals("")) {
                cadenaRespuesta.append(String.format("<ul> <div class=\"texto\"> %s: </div> %s  </ul>",
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_PDD_SUB_TEMA_SIN_ENTIDADES,
                                PaqueteMensajeEnum.ERRORES, null),
                        validadorSubtemas.toString()));
            }

        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(cadenaRespuesta.toString());

        return respuesta;
    }

    @Override
    public PddMetaProductoDTO obtenerMetaProductoPorId(Long idMetaProducto) throws SpddExceptions {

        PddMetaProductoDTO respuesta = sessionFacadeIP.consultarPddMetaProductoPorId(idMetaProducto);

        if (respuesta != null && respuesta.getIdMetaProducto() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PDD_META_PRODUCTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PddMetaProductoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    private StringBuilder respuestaAuxPdd;
    private StringBuilder respuestaAuxPddTemporal;
    private boolean esInvalidoPdd;
    private List<PddNivelDTO> listaNivelesPdd;

    @Override
    public RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdd(Long idPlanDesarrollo)
            throws SpddExceptions {
        RespuestaDTO resp = new RespuestaDTO();

        // Variables para pdd
        StringBuilder respuestaPdd = new StringBuilder("");

        GenericoDTO genericoPddNiveles = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(idPlanDesarrollo);
        listaNivelesPdd = objectMapper.convertValue(genericoPddNiveles.getLstObjectsDTO(),
                typeReferenceListaPddNivelDTO);

        GenericoDTO genericoPddNivelAtributo = sessionFacadeIP
                .consultarTodosPddNivelAtributoPorIdPddNivel(listaNivelesPdd.get(0).getIdPddNivel());

        for (Object objAux : genericoPddNivelAtributo.getLstObjectsDTO()) {
            respuestaAuxPddTemporal = new StringBuilder("");
            respuestaAuxPdd = new StringBuilder("");
            esInvalidoPdd = false;
            recorrerEstructuraPddRecursivo(objAux);

            if (esInvalidoPdd) {
                respuestaPdd.append(respuestaAuxPdd.toString());
            }
        }

        resp.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        if (!"".equals(respuestaPdd.toString())) {
            resp.setMsgRespuesta(respuestaPdd.toString());
        } else {
            resp.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_SIN_COMPONENTES_CON_PONDERACION_CERO_Y_SUBNIVELES_PONDERADOS,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return resp;
    }

    /**
     * Metodo que permite recorrer Estructura Pdd Recursivo
     *
     * @param obj parametro de tipo objeto necesaria para ejecutar la funcion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void recorrerEstructuraPddRecursivo(Object obj) throws SpddExceptions {
        GenericoDTO hijos = new GenericoDTO();

        if (obj instanceof PddMpIndicadorEntidadDTO) {
            return;
        }
        validarNivelesConPonderacionEnCeroYComponentesDeNivelInferiorPonderadosParaPdd(obj);

        if (obj instanceof PddNivelAtributoDTO) {
            if (((PddNivelAtributoDTO) obj).getProyectoEstrategico().equals(0L)) {
                PddNivelAtributoDTO pddNivelAtributoDTOAux = new PddNivelAtributoDTO();
                pddNivelAtributoDTOAux.setIdAtributoPadre(((PddNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP
                        .consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(pddNivelAtributoDTOAux, null);
            } else {
                PddMetaResultadoDTO pddMetaResultadoDTOAux = new PddMetaResultadoDTO();
                pddMetaResultadoDTOAux.setIdProyEstrategico(((PddNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarPddMetaResultado(pddMetaResultadoDTOAux);
            }
        } else if (obj instanceof PddMetaResultadoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
            pddMetaProductoDTOAux.setIdMetaResultado(((PddMetaResultadoDTO) obj).getIdMetaResultado());
            pddMetaProductoDTOAux.setEsPdl(0L);
            hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);
        } else if (obj instanceof PddMetaProductoDTO) {
            PddMpIndicadorDTO pddMpIndicadorDTOAux = new PddMpIndicadorDTO();
            pddMpIndicadorDTOAux.setIdMetaProducto(((PddMetaProductoDTO) obj).getIdMetaProducto());
            hijos = sessionFacadeIP.consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTOAux);
        } else if (obj instanceof PddMpIndicadorDTO) {
            PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOAux = new PddMpIndicadorEntidadDTO();
            pddMpIndicadorEntidadDTOAux.setIdMetaProdInd(((PddMpIndicadorDTO) obj).getIdMetaProdInd());
            hijos = sessionFacadeIP.consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(
                    pddMpIndicadorEntidadDTOAux.getIdMetaProdInd());
        }

        for (Object objAux : hijos.getLstObjectsDTO()) {
            recorrerEstructuraPddRecursivo(objAux);
        }

        if (!"".equals(respuestaAuxPddTemporal.toString())) {
            respuestaAuxPddTemporal.delete(respuestaAuxPddTemporal.lastIndexOf(CONST_BR),
                    respuestaAuxPddTemporal.length());
        }
    }

    /**
     * Metodo que permite validar para la estructura del PDD cada uno de los niveles
     * que su ponderacion no sea cero y que tenga niveles inferiores ponderados, si
     * es asi genera una concatenacion de los niveles para mostrarlos en un mensaje
     *
     * @param obj parametro de tipo objeto necesaria para ejecutar la funcion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void validarNivelesConPonderacionEnCeroYComponentesDeNivelInferiorPonderadosParaPdd(Object obj)
            throws SpddExceptions {
        GenericoDTO hijos;
        if (obj instanceof PddNivelAtributoDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOAux = (PddNivelAtributoDTO) obj;

            String nombreNivel = "";
            Long numeroNivel = 0L;
            for (PddNivelDTO pddNivelDTOTemp : listaNivelesPdd) {
                if (pddNivelDTOTemp.getIdPddNivel().equals(pddNivelAtributoDTOAux.getIdPddNivel())) {
                    nombreNivel = pddNivelDTOTemp.getDescripcion();
                    numeroNivel = pddNivelDTOTemp.getCodNivel();
                }
            }

            String tabulador = construirTabulador(numeroNivel);

            if (pddNivelAtributoDTOAux.getProyectoEstrategico().equals(0L)) {
                if (numeroNivel.equals(1L)) {
                    respuestaAuxPdd.append(String.format("</br>•%s%s %s: %s ", tabulador, nombreNivel,
                            pddNivelAtributoDTOAux.getNumero().toString(), pddNivelAtributoDTOAux.getDenominacion()));
                } else {
                    respuestaAuxPddTemporal.append(String.format(CONST_BR_FORMAT, tabulador, nombreNivel,
                            pddNivelAtributoDTOAux.getNumero().toString(), pddNivelAtributoDTOAux.getDenominacion()));
                }
            } else {
                if ((pddNivelAtributoDTOAux.getPonderacion() != null
                        && pddNivelAtributoDTOAux.getPonderacion().equals(0.0F))
                        && (pddNivelAtributoDTOAux.getSumPond() != null
                        && !pddNivelAtributoDTOAux.getSumPond().equals(0.0F))) {
                    PddMetaResultadoDTO pddMetaResultadoDTOAux = new PddMetaResultadoDTO();
                    pddMetaResultadoDTOAux.setIdProyEstrategico(pddNivelAtributoDTOAux.getIdAtributo());
                    pddMetaResultadoDTOAux.setEsFormulacion(0L);
                    hijos = sessionFacadeIP.consultarPddMetaResultado(pddMetaResultadoDTOAux);

                    if (hijos.getLstObjectsDTO().isEmpty()) {
                        if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                            respuestaAuxPdd.append(respuestaAuxPddTemporal);
                        }

                        respuestaAuxPdd.append(String.format(CONST_BR_FORMAT, tabulador, nombreNivel,
                                pddNivelAtributoDTOAux.getNumero().toString(),
                                pddNivelAtributoDTOAux.getDenominacion()));

                    } else {
                        if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                            respuestaAuxPdd.append(respuestaAuxPddTemporal);
                        }

                        List<PddMetaResultadoDTO> listaPddMetaResultadoDTO = objectMapper
                                .convertValue(hijos.getLstObjectsDTO(), typeReferenceListaPddMetaResultadoDTO);

                        respuestaAuxPdd
                                .append(String.format("</br>%s%s %s: %s ..... <span style=\"color:red;\">0,0</span> ",
                                        tabulador, nombreNivel, pddNivelAtributoDTOAux.getNumero().toString(),
                                        pddNivelAtributoDTOAux.getDenominacion()));

                        String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                        for (PddMetaResultadoDTO pddMetaResultadoDTOTemp : listaPddMetaResultadoDTO) {

                            respuestaAuxPdd.append(String.format("</br>%sMeta Resultado %s:%s ..... %s ", tabuladorTemp,
                                    pddMetaResultadoDTOTemp.getIdMetaResultado().toString(),
                                    pddMetaResultadoDTOTemp.getComplemento(),
                                    pddMetaResultadoDTOTemp.getPonderacion() != null
                                            ? pddMetaResultadoDTOTemp.getPonderacion().toString()
                                            : "-"));
                        }

                        respuestaAuxPdd.append(CONST_BR);
                        esInvalidoPdd = true;
                        respuestaAuxPddTemporal = new StringBuilder("");
                    }
                } else {
                    respuestaAuxPddTemporal.append(String.format(CONST_BR_FORMAT, tabulador, nombreNivel,
                            pddNivelAtributoDTOAux.getNumero().toString(), pddNivelAtributoDTOAux.getDenominacion()));
                }
            }
        } else if (obj instanceof PddMetaResultadoDTO) {
            Long numeroNivel = (long) (listaNivelesPdd.size() + 1);
            String tabulador = construirTabulador(numeroNivel);

            PddMetaResultadoDTO pddMetaResultadoDTOAux = (PddMetaResultadoDTO) obj;

            if ((pddMetaResultadoDTOAux.getPonderacion() != null
                    && pddMetaResultadoDTOAux.getPonderacion().equals(0.0F))
                    && (pddMetaResultadoDTOAux.getSumPond() != null
                    && !pddMetaResultadoDTOAux.getSumPond().equals(0.0F))) {
                PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
                pddMetaProductoDTOAux.setIdMetaResultado(pddMetaResultadoDTOAux.getIdMetaResultado());
                pddMetaProductoDTOAux.setEsFormulacion(0L);
                hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);

                if (hijos.getLstObjectsDTO().isEmpty()) {
                    if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                        respuestaAuxPdd.append(respuestaAuxPddTemporal);
                    }

                    respuestaAuxPdd.append(String.format(CONST_META_RESULTADO, tabulador,
                            pddMetaResultadoDTOAux.getIdMetaResultado().toString(),
                            pddMetaResultadoDTOAux.getComplemento()));
                } else {
                    if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                        respuestaAuxPdd.append(respuestaAuxPddTemporal);
                    }

                    List<PddMetaProductoDTO> listaPddMetaProductoDTO = objectMapper
                            .convertValue(hijos.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);

                    respuestaAuxPdd.append(
                            String.format("</br>%sMeta Resultado %s:%s ..... <span style=\"color:red;\">0,0</span> ",
                                    tabulador, pddMetaResultadoDTOAux.getIdMetaResultado().toString(),
                                    pddMetaResultadoDTOAux.getComplemento()));

                    String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                    for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {
                        respuestaAuxPdd.append(String.format("</br>%sMeta Producto %s: %s ..... %s ", tabuladorTemp,
                                pddMetaProductoDTOTemp.getIdMetaProducto().toString(),
                                pddMetaProductoDTOTemp.getComplemento(),
                                pddMetaProductoDTOTemp.getPonderacion() != null
                                        ? pddMetaProductoDTOTemp.getPonderacion().toString()
                                        : "-"));
                    }

                    respuestaAuxPdd.append(CONST_BR);

                    esInvalidoPdd = true;

                    respuestaAuxPddTemporal = new StringBuilder("");
                }
            } else {
                respuestaAuxPddTemporal.append(String.format(CONST_META_RESULTADO, tabulador,
                        pddMetaResultadoDTOAux.getIdMetaResultado().toString(),
                        pddMetaResultadoDTOAux.getComplemento()));
            }
        } else if (obj instanceof PddMetaProductoDTO) {
            Long numeroNivel = (long) (listaNivelesPdd.size() + 2);
            String tabulador = construirTabulador(numeroNivel);

            PddMetaProductoDTO pddMetaProductoDTOAux = (PddMetaProductoDTO) obj;

            if ((pddMetaProductoDTOAux.getPonderacion() != null
                    && pddMetaProductoDTOAux.getPonderacion().equals(0.0F))
                    && (pddMetaProductoDTOAux.getSumPond() != null
                    && !pddMetaProductoDTOAux.getSumPond().equals(0.0F))) {
                PddMpIndicadorDTO pddMpIndicadorDTOAux = new PddMpIndicadorDTO();
                pddMpIndicadorDTOAux.setIdMetaProducto(pddMetaProductoDTOAux.getIdMetaProducto());
                pddMpIndicadorDTOAux.setEsFormulacion(0L);
                hijos = sessionFacadeIP
                        .consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTOAux);

                if (hijos.getLstObjectsDTO().isEmpty()) {
                    if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                        respuestaAuxPdd.append(respuestaAuxPddTemporal);
                    }

                    respuestaAuxPdd.append(String.format(CONST_META_PRODUCTO, tabulador,
                            pddMetaProductoDTOAux.getIdMetaProducto().toString(),
                            pddMetaProductoDTOAux.getComplemento()));
                } else {
                    if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                        respuestaAuxPdd.append(respuestaAuxPddTemporal);
                    }

                    List<PddMpIndicadorDTO> listaPddMpIndicadorDTO = objectMapper.convertValue(hijos.getLstObjectsDTO(),
                            typeReferenceListaPddMpIndicadorDTO);

                    respuestaAuxPdd.append(
                            String.format("</br>%sMeta Producto %s: %s ..... <span style=\"color:red;\">0,0</span> ",
                                    tabulador, pddMetaProductoDTOAux.getIdMetaProducto().toString(),
                                    pddMetaProductoDTOAux.getComplemento()));

                    String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                    for (PddMpIndicadorDTO pddMpIndicadorDTOTemp : listaPddMpIndicadorDTO) {
                        respuestaAuxPdd.append(String.format("</br>%sIndicador %s: %s ..... %s ", tabuladorTemp,
                                pddMpIndicadorDTOTemp.getIdMetaProdInd().toString(),
                                pddMpIndicadorDTOTemp.getNombreIndicador(),
                                pddMpIndicadorDTOTemp.getPonderacionMpIndicador() != null
                                        ? pddMpIndicadorDTOTemp.getPonderacionMpIndicador().toString()
                                        : "-"));
                    }

                    respuestaAuxPdd.append(CONST_BR);

                    esInvalidoPdd = true;

                    respuestaAuxPddTemporal = new StringBuilder("");
                }

            } else {
                respuestaAuxPddTemporal.append(String.format(CONST_META_PRODUCTO, tabulador,
                        pddMetaProductoDTOAux.getIdMetaProducto().toString(), pddMetaProductoDTOAux.getComplemento()));
            }
        } else if (obj instanceof PddMpIndicadorDTO) {
            Long numeroNivel = (long) (listaNivelesPdd.size() + 3);
            String tabulador = construirTabulador(numeroNivel);

            PddMpIndicadorDTO pddMpIndicadorDTOAux = (PddMpIndicadorDTO) obj;

            if ((pddMpIndicadorDTOAux.getPonderacionMpIndicador() != null
                    && pddMpIndicadorDTOAux.getPonderacionMpIndicador().equals(0.0F))
                    && (pddMpIndicadorDTOAux.getSumPond() != null
                    && !pddMpIndicadorDTOAux.getSumPond().equals(0.0F))) {
                PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOAux = new PddMpIndicadorEntidadDTO();
                pddMpIndicadorEntidadDTOAux.setIdMetaProdInd(pddMpIndicadorDTOAux.getIdMetaProdInd());
                hijos = consultarTodosMpEntidad(pddMpIndicadorEntidadDTOAux);

                if (hijos.getLstObjectsDTO().isEmpty()) {
                    if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                        respuestaAuxPdd.append(respuestaAuxPddTemporal.toString());
                    }

                    respuestaAuxPdd.append(String.format(CONST_INDICADOR, tabulador,
                            pddMpIndicadorDTOAux.getIdMetaProdInd().toString(),
                            pddMpIndicadorDTOAux.getNombreIndicador()));
                } else {
                    if (!respuestaAuxPdd.toString().contains(respuestaAuxPddTemporal.toString())) {
                        respuestaAuxPdd.append(respuestaAuxPddTemporal);
                    }

                    List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper
                            .convertValue(hijos.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

                    respuestaAuxPdd.append(
                            String.format("</br>%sIndicador %s: %s ..... <span style=\"color:red;\">0,0</span> ",
                                    tabulador, pddMpIndicadorDTOAux.getIdMetaProdInd().toString(),
                                    pddMpIndicadorDTOAux.getNombreIndicador()));

                    String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                    for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {
                        respuestaAuxPdd.append(String.format("</br>%sEntidad  %s:%s ..... %s ", tabuladorTemp,
                                pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad().toString(),
                                pddMpIndicadorEntidadDTOTemp.getNombreEntidad(),
                                pddMpIndicadorEntidadDTOTemp.getPonderacion() != null
                                        ? pddMpIndicadorEntidadDTOTemp.getPonderacion().toString()
                                        : "-"));
                    }

                    respuestaAuxPdd.append(CONST_BR);

                    esInvalidoPdd = true;

                    respuestaAuxPddTemporal = new StringBuilder("");
                }
            } else {
                respuestaAuxPddTemporal.append(String.format(CONST_INDICADOR, tabulador,
                        pddMpIndicadorDTOAux.getIdMetaProdInd().toString(), pddMpIndicadorDTOAux.getNombreIndicador()));
            }
        }
    }

    /**
     * Metodo que permite construir la cantidad de tabulaciones que se van a
     * realizar dependiendo del numero del nivel que se pase como parametro, esto
     * quiere decir que si se esta en el nivel 2 entonces serian dos tabulaciones y
     * asi con los demas niveles, a excepcion del nivel 1 que no se realiza
     * tabulacion por que ya tiene un punto o viñeta que indica el inicio.
     *
     * @param numeroNivel Long que representa el numero del nivel en el que nos
     *                    encontramos.
     * @return un string con las tabulaciones concatenadas
     */
    private String construirTabulador(Long numeroNivel) {
        String tabulador = "";
        if (!numeroNivel.equals(1L)) {
            for (Long i = 0L; i < numeroNivel; i++) {

                tabulador = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
            }
        }

        return tabulador;
    }

    // Variables para pdl
    private StringBuilder respuestaAuxPdl;
    private StringBuilder respuestaAuxPdlTemporal;
    private boolean esInvalidoPdl;
    private List<PdlNivelDTO> listaNivelesPdl;

    @Override
    public RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdl(Long idPlanLocal)
            throws SpddExceptions {
        RespuestaDTO resp = new RespuestaDTO();

        StringBuilder respuestaPdl = new StringBuilder("");

        GenericoDTO genericoPdlNiveles = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(idPlanLocal);
        listaNivelesPdl = objectMapper.convertValue(genericoPdlNiveles.getLstObjectsDTO(),
                typeReferenceListaPdlNivelDTO);

        PdlNivelAtributoDTO pdlNivelAtributoPeticionAux = new PdlNivelAtributoDTO();
        pdlNivelAtributoPeticionAux.setIdPdlNivel(listaNivelesPdl.get(0).getIdPdlNivel());
        GenericoDTO genericoPdlNivelAtributo = sessionFacadeIP
                .consultarTodospdlNivelAtributoFiltrado(pdlNivelAtributoPeticionAux);

        for (Object objAux : genericoPdlNivelAtributo.getLstObjectsDTO()) {
            respuestaAuxPdlTemporal = new StringBuilder("");
            respuestaAuxPdl = new StringBuilder("");
            esInvalidoPdl = false;
            recorrerEstructuraPdlRecursivo(objAux);

            if (esInvalidoPdl) {
                respuestaPdl.append(respuestaAuxPdl.toString());
            }
        }

        resp.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        if (!"".equals(respuestaPdl.toString())) {
            resp.setMsgRespuesta(respuestaPdl.toString());
        } else {
            resp.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_SIN_COMPONENTES_CON_PONDERACION_CERO_Y_SUBNIVELES_PONDERADOS,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return resp;
    }

    /**
     * Metodo que permite hacer el recorrido de toda la estructura del plan de
     * desarrollo local distrital del capitulo 15 para PDD
     *
     * @param obj objeto que se ira recorriendo
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void recorrerEstructuraPdlRecursivo(Object obj) throws SpddExceptions {
        GenericoDTO hijos = new GenericoDTO();

        if (obj instanceof PddMpIndicadorEntidadDTO) {
            return;
        }


        validarNivelesConPonderacionEnCeroYComponentesDeNivelInferiorPonderadosParaPdl(obj);

        if (obj instanceof PdlNivelAtributoDTO) {
            if (((PdlNivelAtributoDTO) obj).getProyectoEstrategico().equals(0L)) {
                PdlNivelAtributoDTO pdlNivelAtributoDTOAux = new PdlNivelAtributoDTO();
                pdlNivelAtributoDTOAux.setIdAtributoPadre(((PdlNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarTodosPdlNivelAtributoPorIdAtributoPadre(pdlNivelAtributoDTOAux);
            } else {
                PddMrPdlDTO pddMrPdlDTOAux = new PddMrPdlDTO();
                pddMrPdlDTOAux.setIdProyEstrategicoLocal(((PdlNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(pddMrPdlDTOAux);
            }
        } else if (obj instanceof PddMrPdlDTO) {
            PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
            pddMetaProductoDTOAux.setIdPddMrPdl(((PddMrPdlDTO) obj).getIdPddMrPdl());
            pddMetaProductoDTOAux.setEsPdl(1L);
            hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);
        } else if (obj instanceof PddMetaProductoDTO) {
            PddMpIndicadorDTO pddMpIndicadorDTOAux = new PddMpIndicadorDTO();
            pddMpIndicadorDTOAux.setIdMetaProducto(((PddMetaProductoDTO) obj).getIdMetaProducto());
            hijos = sessionFacadeIP.consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTOAux);
        } else if (obj instanceof PddMpIndicadorDTO) {
            PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOAux = new PddMpIndicadorEntidadDTO();
            pddMpIndicadorEntidadDTOAux.setIdMetaProdInd(((PddMpIndicadorDTO) obj).getIdMetaProdInd());
            hijos = sessionFacadeIP.consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(
                    pddMpIndicadorEntidadDTOAux.getIdMetaProdInd());
        }

        for (Object objAux : hijos.getLstObjectsDTO()) {
            recorrerEstructuraPdlRecursivo(objAux);

        }

        if (!"".equals(respuestaAuxPdlTemporal.toString())) {
            respuestaAuxPdlTemporal.delete(respuestaAuxPdlTemporal.lastIndexOf(CONST_BR),
                    respuestaAuxPdlTemporal.length());
        }
    }

    /**
     * Metodo que permite validar para la estructura del PDL cada uno de los niveles
     * que su ponderacion no sea cero y que tenga niveles inferiores ponderados, si
     * es asi genera una concatenacion de los niveles para mostrarlos en un mensaje
     *
     * @param obj objeto a validar
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void validarNivelesConPonderacionEnCeroYComponentesDeNivelInferiorPonderadosParaPdl(Object obj)
            throws SpddExceptions {
        GenericoDTO hijos;
        if (obj instanceof PdlNivelAtributoDTO) {
            PdlNivelAtributoDTO pdlNivelAtributoDTOAux = (PdlNivelAtributoDTO) obj;

            String nombreNivel = "";
            Long numeroNivel = 0L;
            for (PdlNivelDTO pdlNivelDTOTemp : listaNivelesPdl) {
                if (pdlNivelDTOTemp.getIdPdlNivel().equals(pdlNivelAtributoDTOAux.getIdPdlNivel())) {
                    nombreNivel = pdlNivelDTOTemp.getDescripcion();
                    numeroNivel = pdlNivelDTOTemp.getCodNivel();
                }
            }

            String tabulador = construirTabulador(numeroNivel);

            if (pdlNivelAtributoDTOAux.getProyectoEstrategico().equals(0L)) {
                if (numeroNivel.equals(1L)) {
                    respuestaAuxPdl.append(String.format("</br>•%s%s %s: %s", tabulador, nombreNivel,
                            pdlNivelAtributoDTOAux.getNumero().toString(), pdlNivelAtributoDTOAux.getDenominacion()));
                } else {
                    respuestaAuxPdlTemporal.append(String.format("</br>%s%s %s: %s", tabulador, nombreNivel,
                            pdlNivelAtributoDTOAux.getNumero().toString(), pdlNivelAtributoDTOAux.getDenominacion()));
                }

            } else {
                if ((pdlNivelAtributoDTOAux.getPonderacion() != null
                        && pdlNivelAtributoDTOAux.getPonderacion().equals(0.0F))
                        && (pdlNivelAtributoDTOAux.getSumPond() != null
                        && !pdlNivelAtributoDTOAux.getSumPond().equals(0.0F))) {
                    PddMrPdlDTO pddMrPdlDTOAux = new PddMrPdlDTO();
                    pddMrPdlDTOAux.setIdProyEstrategicoLocal(pdlNivelAtributoDTOAux.getIdAtributo());
                    pddMrPdlDTOAux.setEsFormulacion(0L);
                    hijos = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(pddMrPdlDTOAux);

                    if (hijos.getLstObjectsDTO().isEmpty()) {
                        if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                            respuestaAuxPdl.append(respuestaAuxPdlTemporal.toString());
                        }

                        respuestaAuxPdl.append(String.format("</br>%s%s %s: %s", tabulador, nombreNivel,
                                pdlNivelAtributoDTOAux.getNumero().toString(),
                                pdlNivelAtributoDTOAux.getDenominacion()));
                    } else {
                        if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                            respuestaAuxPdl.append(respuestaAuxPdlTemporal.toString());
                        }

                        List<PddMrPdlDTO> listaPddMrPdlDTO = objectMapper.convertValue(hijos.getLstObjectsDTO(),
                                typeReferenceListaPddMrPdlDTO);

                        respuestaAuxPdl
                                .append(String.format("</br>%s%s %s: %s ..... <span style=\"color:red;\">0,0</span> ",
                                        tabulador, nombreNivel, pdlNivelAtributoDTOAux.getNumero().toString(),
                                        pdlNivelAtributoDTOAux.getDenominacion()));

                        String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                        for (PddMrPdlDTO pddMrPdlDTODTOTemp : listaPddMrPdlDTO) {
                            respuestaAuxPdl.append(String.format("%sMeta Resultado %s:%s ..... %s ", tabuladorTemp,
                                    pddMrPdlDTODTOTemp.getIdMetaResultado().toString(),
                                    pddMrPdlDTODTOTemp.getComplemento(),
                                    pddMrPdlDTODTOTemp.getPonderacion() != null
                                            ? pddMrPdlDTODTOTemp.getPonderacion().toString()
                                            : "-"));
                        }

                        respuestaAuxPdl.append(CONST_BR);

                        esInvalidoPdl = true;

                        respuestaAuxPdlTemporal = new StringBuilder("");
                    }
                } else {
                    respuestaAuxPdlTemporal.append(String.format(CONST_BR_FORMAT, tabulador, nombreNivel,
                            pdlNivelAtributoDTOAux.getNumero().toString(), pdlNivelAtributoDTOAux.getDenominacion()));
                }

            }
        } else if (obj instanceof PddMrPdlDTO) {
            Long numeroNivel = (long) (listaNivelesPdl.size() + 1);
            String tabulador = construirTabulador(numeroNivel);

            PddMrPdlDTO pddMetaResultadoDTOAux = (PddMrPdlDTO) obj;

            if ((pddMetaResultadoDTOAux.getPonderacion() != null
                    && pddMetaResultadoDTOAux.getPonderacion().equals(0.0F))
                    && (pddMetaResultadoDTOAux.getSumPondPddMrPdl() != null
                    && !pddMetaResultadoDTOAux.getSumPondPddMrPdl().equals(0.0F))) {
                PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
                pddMetaProductoDTOAux.setIdPddMrPdl(pddMetaResultadoDTOAux.getIdPddMrPdl());
                pddMetaProductoDTOAux.setEsFormulacion(0L);
                hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);

                if (hijos.getLstObjectsDTO().isEmpty()) {
                    if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                        respuestaAuxPdl.append(respuestaAuxPdlTemporal.toString());
                    }

                    respuestaAuxPdl.append(String.format(CONST_META_RESULTADO, tabulador,
                            pddMetaResultadoDTOAux.getIdMetaResultado().toString(),
                            pddMetaResultadoDTOAux.getComplemento()));
                } else {
                    if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                        respuestaAuxPdl.append(respuestaAuxPdlTemporal.toString());
                    }

                    List<PddMetaProductoDTO> listaPddMetaProductoDTO = objectMapper
                            .convertValue(hijos.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);

                    respuestaAuxPdl.append(
                            String.format("</br>%sMeta Resultado %s:%s ..... <span style=\"color:red;\">0,0</span> ",
                                    tabulador, pddMetaResultadoDTOAux.getIdMetaResultado().toString(),
                                    pddMetaResultadoDTOAux.getComplemento()));

                    String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                    for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {
                        respuestaAuxPdl.append(String.format("</br>%sMeta Producto %s: %s ..... %s ", tabuladorTemp,
                                pddMetaProductoDTOTemp.getIdMetaProducto().toString(),
                                pddMetaProductoDTOTemp.getComplemento(),
                                pddMetaProductoDTOTemp.getPonderacion() != null
                                        ? pddMetaProductoDTOTemp.getPonderacion().toString()
                                        : "-"));
                    }

                    respuestaAuxPdl.append(CONST_BR);

                    esInvalidoPdl = true;

                    respuestaAuxPdlTemporal = new StringBuilder("");
                }
            } else {
                respuestaAuxPdlTemporal.append(String.format(CONST_META_RESULTADO, tabulador,
                        pddMetaResultadoDTOAux.getIdMetaResultado().toString(),
                        pddMetaResultadoDTOAux.getComplemento()));
            }
        } else if (obj instanceof PddMetaProductoDTO) {
            Long numeroNivel = (long) (listaNivelesPdl.size() + 2);
            String tabulador = construirTabulador(numeroNivel);

            PddMetaProductoDTO pddMetaProductoDTOAux = (PddMetaProductoDTO) obj;

            if ((pddMetaProductoDTOAux.getPonderacion() != null
                    && pddMetaProductoDTOAux.getPonderacion().equals(0.0F))
                    && (pddMetaProductoDTOAux.getSumPond() != null
                    && !pddMetaProductoDTOAux.getSumPond().equals(0.0F))) {
                PddMpIndicadorDTO pddMpIndicadorDTOAux = new PddMpIndicadorDTO();
                pddMpIndicadorDTOAux.setIdMetaProducto(pddMetaProductoDTOAux.getIdMetaProducto());
                pddMpIndicadorDTOAux.setEsFormulacion(0L);
                hijos = sessionFacadeIP
                        .consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTOAux);

                if (hijos.getLstObjectsDTO().isEmpty()) {
                    if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                        respuestaAuxPdl.append(respuestaAuxPdlTemporal.toString());
                    }

                    respuestaAuxPdl.append(String.format(CONST_META_PRODUCTO, tabulador,
                            pddMetaProductoDTOAux.getIdMetaProducto().toString(),
                            pddMetaProductoDTOAux.getComplemento()));
                } else {
                    if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                        respuestaAuxPdl.append(respuestaAuxPdlTemporal.toString());
                    }

                    List<PddMpIndicadorDTO> listaPddMpIndicadorDTO = objectMapper.convertValue(hijos.getLstObjectsDTO(),
                            typeReferenceListaPddMpIndicadorDTO);

                    respuestaAuxPdl.append(
                            String.format("</br>%sMeta Producto %s: %s ..... <span style=\"color:red;\">0,0</span> ",
                                    tabulador, pddMetaProductoDTOAux.getIdMetaProducto().toString(),
                                    pddMetaProductoDTOAux.getComplemento()));

                    String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                    for (PddMpIndicadorDTO pddMpIndicadorDTOTemp : listaPddMpIndicadorDTO) {
                        respuestaAuxPdl.append(String.format("</br>%sIndicador %s: %s ..... %s ", tabuladorTemp,
                                pddMpIndicadorDTOTemp.getIdMetaProdInd().toString(),
                                pddMpIndicadorDTOTemp.getNombreIndicador(),
                                pddMpIndicadorDTOTemp.getPonderacionMpIndicador() != null
                                        ? pddMpIndicadorDTOTemp.getPonderacionMpIndicador().toString()
                                        : "-"));
                    }

                    respuestaAuxPdl.append(CONST_BR);

                    esInvalidoPdl = true;

                    respuestaAuxPdlTemporal = new StringBuilder("");
                }

            } else {
                respuestaAuxPdlTemporal.append(String.format(CONST_META_PRODUCTO, tabulador,
                        pddMetaProductoDTOAux.getIdMetaProducto().toString(), pddMetaProductoDTOAux.getComplemento()));
            }
        } else if (obj instanceof PddMpIndicadorDTO) {
            Long numeroNivel = (long) (listaNivelesPdl.size() + 3);
            String tabulador = construirTabulador(numeroNivel);

            PddMpIndicadorDTO pddMpIndicadorDTOAux = (PddMpIndicadorDTO) obj;

            if ((pddMpIndicadorDTOAux.getPonderacionMpIndicador() != null
                    && pddMpIndicadorDTOAux.getPonderacionMpIndicador().equals(0.0F))
                    && (pddMpIndicadorDTOAux.getSumPond() != null
                    && !pddMpIndicadorDTOAux.getSumPond().equals(0.0F))) {
                PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOAux = new PddMpIndicadorEntidadDTO();
                pddMpIndicadorEntidadDTOAux.setIdMetaProdInd(pddMpIndicadorDTOAux.getIdMetaProdInd());
                hijos = consultarTodosMpEntidad(pddMpIndicadorEntidadDTOAux);

                if (hijos.getLstObjectsDTO().isEmpty()) {
                    if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                        respuestaAuxPdl.append(respuestaAuxPdlTemporal);
                    }

                    respuestaAuxPdl.append(String.format(CONST_INDICADOR, tabulador,
                            pddMpIndicadorDTOAux.getIdMetaProdInd().toString(),
                            pddMpIndicadorDTOAux.getNombreIndicador()));
                } else {
                    if (!respuestaAuxPdl.toString().contains(respuestaAuxPdlTemporal.toString())) {
                        respuestaAuxPdl.append(respuestaAuxPdlTemporal);
                    }

                    List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper
                            .convertValue(hijos.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

                    respuestaAuxPdl.append(
                            String.format("</br>%sIndicador %s: %s ..... <span style=\"color:red;\">0,0</span> ",
                                    tabulador, pddMpIndicadorDTOAux.getIdMetaProdInd().toString(),
                                    pddMpIndicadorDTOAux.getNombreIndicador()));

                    String tabuladorTemp = String.format("%s%s", tabulador, CONST_BREAKING_SPACE);
                    for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {
                        respuestaAuxPdl.append(String.format("</br>%sEntidad  %s:%s ..... %s ", tabuladorTemp,
                                pddMpIndicadorEntidadDTOTemp.getIdMpIndEntidad().toString(),
                                pddMpIndicadorEntidadDTOTemp.getNombreEntidad(),
                                pddMpIndicadorEntidadDTOTemp.getPonderacion() != null
                                        ? pddMpIndicadorEntidadDTOTemp.getPonderacion().toString()
                                        : "-"));
                    }

                    respuestaAuxPdl.append(CONST_BR);

                    esInvalidoPdl = true;

                    respuestaAuxPdlTemporal = new StringBuilder("");
                }
            } else {
                respuestaAuxPdlTemporal.append(String.format(CONST_INDICADOR, tabulador,
                        pddMpIndicadorDTOAux.getIdMetaProdInd().toString(), pddMpIndicadorDTOAux.getNombreIndicador()));
            }
        }
    }

    @Override
    public RespuestaDTO validarCapitulo8CierreDeVersiones(Long idPlanDesarrollo) throws SpddExceptions {

        RespuestaDTO respuesta = new RespuestaDTO();

        List<PddMetaResultadoDTO> listaMetaResultado = sessionFacadeIP
                .obtenerTodosMetaResultadoPorIdPdd(idPlanDesarrollo);

        GenericoDTO listaMetaProductoGenerico = sessionFacadeIP
                .obtenerMetaProductoPorIdPddRutaProblematica(idPlanDesarrollo);

        List<PddMetaProductoDTO> listaMetaProducto = objectMapper
                .convertValue(listaMetaProductoGenerico.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);

        List<PddMpEntidadDTO> listaMpEntidad = sessionFacadeIP.obtenerTodosMpEntidadPorIdPdd(idPlanDesarrollo);

        GenericoDTO listaTechoHaciendaGenerico = sessionFacadeIP
                .consultarTodosPddTechoHaciendaPorIdProyecto(idPlanDesarrollo);

        List<PddTechoHaciendaDTO> listaTechoHacienda = objectMapper
                .convertValue(listaTechoHaciendaGenerico.getLstObjectsDTO(), typeReferenceListPddTechoHaciendaDTO);

        // Validación primera pestaña
        if (!listaMetaResultado.isEmpty()) {
            for (PddMetaResultadoDTO pddMetaResultadoDTO : listaMetaResultado) {
                if (pddMetaResultadoDTO.getIdProyEstrategico() == null) {
                    // Error pestaña 1, falta asociar un metaResultado a un nivelAtributo
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta("Error en la pestaña 1");
                    return respuesta;
                }
            }
        }

        // Validación segunda pestaña

        List<PddMpEntidadDTO> listaMpEntidadAux;

        GenericoDTO listMpEntidadAnualizarAuxGenerico;
        List<PddMpEntidadAnualizarDTO> listMpEntidadAnualizarAux;

        if (!listaMetaProducto.isEmpty()) {
            for (PddMetaProductoDTO pddMetaProductoDTO : listaMetaProducto) {
                listaMpEntidadAux = sessionFacadeIP
                        .obtenerTodasMpEntidadesPorIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
                if (!listaMpEntidadAux.isEmpty()) {

                    for (PddMpEntidadDTO mpEntidadAux : listaMpEntidadAux) {

                        listMpEntidadAnualizarAuxGenerico = sessionFacadeIP
                                .consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(
                                        mpEntidadAux.getIdMpEntidad());
                        listMpEntidadAnualizarAux = objectMapper.convertValue(
                                listMpEntidadAnualizarAuxGenerico.getLstObjectsDTO(),
                                typeReferenceListPddMpEntidadAnualizarDTO);

                        if (listMpEntidadAnualizarAux.isEmpty()) {
                            // Error pestaña 2, falta anualizar entidades responsables de la metaProducto
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta("Error en la pestaña 2, metaProducto sin entidad asociada");
                            return respuesta;
                        }
                    }

                } else {
                    // Error pestaña 2, falta asociar entidad responsable de la meta producto
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta("Error en la pestaña 2, entidad responsable sin anualizar");
                    return respuesta;
                }
            }
        }

        // Validación cuarta pestaña

        List<PddMpEntidadDTO> listaMpEntidadAux2 = new ArrayList<>();
        PddMpEntidadDTO mpEntidadAux;
        GenericoDTO listaPddMpEntidadAnualizarAuxGenerico;
        List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarAux;
        boolean bandera;

        // Aqui agrupo las anualizaciones de todos los mPEntidad
        if (!listaMpEntidad.isEmpty()) {

            for (PddMpEntidadDTO pddMpEntidadDTO : listaMpEntidad) {

                bandera = false;

                listaPddMpEntidadAnualizarAuxGenerico = sessionFacadeIP
                        .consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(pddMpEntidadDTO.getIdMpEntidad());
                listaPddMpEntidadAnualizarAux = objectMapper.convertValue(
                        listaPddMpEntidadAnualizarAuxGenerico.getLstObjectsDTO(),
                        typeReferenceListPddMpEntidadAnualizarDTO);

                mpEntidadAux = new PddMpEntidadDTO();

                mpEntidadAux.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                mpEntidadAux.setNombreEntidad(pddMpEntidadDTO.getNombreEntidad());

                if (!listaPddMpEntidadAnualizarAux.isEmpty()) {
                    mpEntidadAux.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarAux.get(0).getValor());
                    mpEntidadAux.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarAux.get(0).getVigencia());
                }
                if (listaPddMpEntidadAnualizarAux.size() >= 2) {
                    mpEntidadAux.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarAux.get(1).getValor());
                    mpEntidadAux.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarAux.get(1).getVigencia());
                }
                if (listaPddMpEntidadAnualizarAux.size() >= 3) {
                    mpEntidadAux.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarAux.get(2).getValor());
                    mpEntidadAux.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarAux.get(2).getVigencia());
                }
                if (listaPddMpEntidadAnualizarAux.size() >= 4) {
                    mpEntidadAux.setValorMpEntAnualiza4(listaPddMpEntidadAnualizarAux.get(3).getValor());
                    mpEntidadAux.setVigenciaMpEntAnualiza4(listaPddMpEntidadAnualizarAux.get(3).getVigencia());
                }
                if (listaPddMpEntidadAnualizarAux.size() >= 5) {
                    mpEntidadAux.setValorMpEntAnualiza5(listaPddMpEntidadAnualizarAux.get(4).getValor());
                    mpEntidadAux.setVigenciaMpEntAnualiza5(listaPddMpEntidadAnualizarAux.get(4).getVigencia());
                }

                if (listaMpEntidadAux2.isEmpty()) {

                    if (mpEntidadAux.getValorMpEntAnualiza1() == null)
                        mpEntidadAux.setValorMpEntAnualiza1(new BigDecimal(0));
                    if (mpEntidadAux.getValorMpEntAnualiza2() == null)
                        mpEntidadAux.setValorMpEntAnualiza2(new BigDecimal(0));
                    if (mpEntidadAux.getValorMpEntAnualiza3() == null)
                        mpEntidadAux.setValorMpEntAnualiza3(new BigDecimal(0));
                    if (mpEntidadAux.getValorMpEntAnualiza4() == null)
                        mpEntidadAux.setValorMpEntAnualiza4(new BigDecimal(0));
                    if (mpEntidadAux.getValorMpEntAnualiza5() == null)
                        mpEntidadAux.setValorMpEntAnualiza5(new BigDecimal(0));

                    listaMpEntidadAux2.add(mpEntidadAux);
                } else {
                    for (PddMpEntidadDTO mpEntidadDTO : listaMpEntidadAux2) {

                        if (mpEntidadDTO.getCodigoEntidad().equals(mpEntidadAux.getCodigoEntidad())) {

                            if (mpEntidadAux.getValorMpEntAnualiza1() != null)
                                mpEntidadDTO.setValorMpEntAnualiza1(mpEntidadDTO
                                        .getValorMpEntAnualiza1().add(mpEntidadAux.getValorMpEntAnualiza1()));
                            if (mpEntidadAux.getValorMpEntAnualiza2() != null)
                                mpEntidadDTO.setValorMpEntAnualiza2(mpEntidadDTO
                                        .getValorMpEntAnualiza2().add(mpEntidadAux.getValorMpEntAnualiza2()));
                            if (mpEntidadAux.getValorMpEntAnualiza3() != null)
                                mpEntidadDTO.setValorMpEntAnualiza3(mpEntidadDTO
                                        .getValorMpEntAnualiza3().add(mpEntidadAux.getValorMpEntAnualiza3()));
                            if (mpEntidadAux.getValorMpEntAnualiza4() != null)
                                mpEntidadDTO.setValorMpEntAnualiza4(mpEntidadDTO
                                        .getValorMpEntAnualiza4().add(mpEntidadAux.getValorMpEntAnualiza4()));
                            if (mpEntidadAux.getValorMpEntAnualiza5() != null)
                                mpEntidadDTO.setValorMpEntAnualiza5(mpEntidadDTO
                                        .getValorMpEntAnualiza5().add(mpEntidadAux.getValorMpEntAnualiza5()));
                            bandera = true;
                            break;
                        }
                    }

                    if (!bandera) {

                        if (mpEntidadAux.getValorMpEntAnualiza1() == null)
                            mpEntidadAux.setValorMpEntAnualiza1(new BigDecimal(0));
                        if (mpEntidadAux.getValorMpEntAnualiza2() == null)
                            mpEntidadAux.setValorMpEntAnualiza2(new BigDecimal(0));
                        if (mpEntidadAux.getValorMpEntAnualiza3() == null)
                            mpEntidadAux.setValorMpEntAnualiza3(new BigDecimal(0));
                        if (mpEntidadAux.getValorMpEntAnualiza4() == null)
                            mpEntidadAux.setValorMpEntAnualiza4(new BigDecimal(0));
                        if (mpEntidadAux.getValorMpEntAnualiza5() == null)
                            mpEntidadAux.setValorMpEntAnualiza5(new BigDecimal(0));

                        listaMpEntidadAux2.add(mpEntidadAux);
                    }
                }
            }
        }

        // Aqui se anexa todas los techoHacia al DTO mPEntidad
        for (PddMpEntidadDTO pddMpEntidadDTO : listaMpEntidadAux2) {
            for (PddTechoHaciendaDTO pddTechoHaciendaDTO : listaTechoHacienda) {

                if (pddMpEntidadDTO.getCodigoEntidad().equals(pddTechoHaciendaDTO.getCodigoEntidad())) {

                    if (pddMpEntidadDTO.getVigenciaMpEntAnualiza1() != null
                            && pddTechoHaciendaDTO.getVigencia() != null && pddMpEntidadDTO
                            .getVigenciaMpEntAnualiza1().equals(pddTechoHaciendaDTO.getVigencia())) {
                        pddMpEntidadDTO
                                .setStringValorMpEntAnualiza1(pddTechoHaciendaDTO.getRecursos().toString());
                    }

                    if (pddMpEntidadDTO.getVigenciaMpEntAnualiza2() != null
                            && pddTechoHaciendaDTO.getVigencia() != null && pddMpEntidadDTO
                            .getVigenciaMpEntAnualiza2().equals(pddTechoHaciendaDTO.getVigencia())) {
                        pddMpEntidadDTO
                                .setStringValorMpEntAnualiza2(pddTechoHaciendaDTO.getRecursos().toString());
                    }

                    if (pddMpEntidadDTO.getVigenciaMpEntAnualiza3() != null
                            && pddTechoHaciendaDTO.getVigencia() != null && pddMpEntidadDTO
                            .getVigenciaMpEntAnualiza3().equals(pddTechoHaciendaDTO.getVigencia())) {
                        pddMpEntidadDTO
                                .setStringValorMpEntAnualiza3(pddTechoHaciendaDTO.getRecursos().toString());
                    }

                    if (pddMpEntidadDTO.getVigenciaMpEntAnualiza4() != null
                            && pddTechoHaciendaDTO.getVigencia() != null && pddMpEntidadDTO
                            .getVigenciaMpEntAnualiza4().equals(pddTechoHaciendaDTO.getVigencia())) {
                        pddMpEntidadDTO
                                .setStringValorMpEntAnualiza4(pddTechoHaciendaDTO.getRecursos().toString());
                    }

                    if (pddMpEntidadDTO.getVigenciaMpEntAnualiza5() != null
                            && pddTechoHaciendaDTO.getVigencia() != null && pddMpEntidadDTO
                            .getVigenciaMpEntAnualiza5().equals(pddTechoHaciendaDTO.getVigencia())) {
                        pddMpEntidadDTO
                                .setStringValorMpEntAnualiza5(pddTechoHaciendaDTO.getRecursos().toString());
                    }

                }
            }
        }

        bandera = false;

        // Aqui se valida que los techos y los mPEntidadAnualizar coincidan
        for (PddMpEntidadDTO pddMpEntidadDTO : listaMpEntidadAux2) {
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza1() == null
                    && pddMpEntidadDTO.getValorMpEntAnualiza1().compareTo(new BigDecimal(0)) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza2() == null
                    && pddMpEntidadDTO.getValorMpEntAnualiza2().compareTo(new BigDecimal(0)) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza3() == null
                    && pddMpEntidadDTO.getValorMpEntAnualiza3().compareTo(new BigDecimal(0)) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza4() == null
                    && pddMpEntidadDTO.getValorMpEntAnualiza4().compareTo(new BigDecimal(0)) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza5() == null
                    && pddMpEntidadDTO.getValorMpEntAnualiza5().compareTo(new BigDecimal(0)) != 0)
                bandera = true;

            if (pddMpEntidadDTO.getStringValorMpEntAnualiza1() != null
                    && pddMpEntidadDTO.getValorMpEntAnualiza1()
                    .compareTo(new BigDecimal(pddMpEntidadDTO.getStringValorMpEntAnualiza1())) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza2() != null
                    && pddMpEntidadDTO.getValorMpEntAnualiza2()
                    .compareTo(new BigDecimal(pddMpEntidadDTO.getStringValorMpEntAnualiza2())) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza3() != null
                    && pddMpEntidadDTO.getValorMpEntAnualiza3()
                    .compareTo(new BigDecimal(pddMpEntidadDTO.getStringValorMpEntAnualiza3())) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza4() != null
                    && pddMpEntidadDTO.getValorMpEntAnualiza4()
                    .compareTo(new BigDecimal(pddMpEntidadDTO.getStringValorMpEntAnualiza4())) != 0)
                bandera = true;
            if (pddMpEntidadDTO.getStringValorMpEntAnualiza5() != null
                    && pddMpEntidadDTO.getValorMpEntAnualiza5()
                    .compareTo(new BigDecimal(pddMpEntidadDTO.getStringValorMpEntAnualiza5())) != 0)
                bandera = true;

            if (bandera) {
                // Error pestaña 4, mpEntidadAnualizar y techoshacienda no coinciden
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta("Error pestaña 4, mpEntidadAnualizar y techoshacienda no coinciden");
                return respuesta;
            }
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_VALIDACION_CAPITULO8_CIERRE_DE_VERSIONES_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                null));
        return respuesta;

    }

    /**
     * Metodo que permite obtener todas las entidades relacionadas a PotObras de
     * ultimo nivel del pot en estado vigente, y las permite retornar en un hashmap
     *
     * @return un HashMap con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private HashMap<String, EntidadDTO> obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotVigente()
            throws SpddExceptions {
        GenericoDTO genericoEntidadesDePotObraDeUltimoNivelDePotVigente = sessionFacadeAFS
                .obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotEnEstado(NHSPDDConstantes.POT_ESTADO_VIGENTE);
        List<EntidadDTO> listaEntidadesDePotObraDeUltimoNivelDePotVigente = objectMapper.convertValue(
                genericoEntidadesDePotObraDeUltimoNivelDePotVigente.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        HashMap<String, EntidadDTO> hashMapEntidadesDePotObraDeUltimoNivelDePotVigente = new HashMap<>();

        for (EntidadDTO entidadDTOTemp : listaEntidadesDePotObraDeUltimoNivelDePotVigente) {
            if (!hashMapEntidadesDePotObraDeUltimoNivelDePotVigente.containsKey(entidadDTOTemp.getCodigoEntidad())) {
                hashMapEntidadesDePotObraDeUltimoNivelDePotVigente.put(entidadDTOTemp.getCodigoEntidad(),
                        entidadDTOTemp);
            }
        }

        return hashMapEntidadesDePotObraDeUltimoNivelDePotVigente;

    }

    @Override
    public GenericoDTO obtenerTemasPorCodigoEntidad(String codigoEntidad, Long idPdd, boolean esAlcaldia) throws SpddExceptions {
        if (esAlcaldia) {
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPdd);
            idPdd = pdlDTO.getIdPlanDesarrollo();
        }
        GenericoDTO respuesta = sessionFacadeIP.obtenerTemasPorCodigoEntidadYPDD(codigoEntidad, idPdd);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTemasPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTemasPorIdPdd(idPlanDesarrollo);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerIndicadoresMetaProducto(Long idMetaProducto) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

        // lista PddMpIndicador
        GenericoDTO listaPddMpIndicadorGenerica = sessionFacadeIP
                .obtenerTodosMPIndicadorPorIdMetaProducto(idMetaProducto);
        List<PddMpIndicadorDTO> listaPddMpIndicador = objectMapper
                .convertValue(listaPddMpIndicadorGenerica.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);

        // lista PddMpIndicadorEntidad
        GenericoDTO listaPddMpIndicadorEntidadDTOGenerica;
        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO;

        Long anioVigente = Long.parseLong(parametroAnioVigente.getArgumento().trim());

        if (!listaPddMpIndicador.isEmpty()) {

            // Recorrido de MPIndicador
            for (PddMpIndicadorDTO pddMpIndicadorDTO : listaPddMpIndicador) {

                pddMpIndicadorDTO.setProgramacion(new BigDecimal("0"));
                pddMpIndicadorDTO.setEjecucion(new BigDecimal("0"));
                pddMpIndicadorDTO.setAvance(new BigDecimal("0"));

                pddMpIndicadorDTO
                        .setTipoAgregacion(pddMpIndicadorDTO.getStringLsAgregacionMpIndicaro());

                listaPddMpIndicadorEntidadDTOGenerica = sessionFacadeIP
                        .consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(
                                pddMpIndicadorDTO.getIdMetaProdInd());
                listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                        listaPddMpIndicadorEntidadDTOGenerica.getLstObjectsDTO(),
                        typeReferenceListPddMpIndicadorEntidadDTO);
                // Recorrido de MPIndicadorEntidad
                for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO : listaPddMpIndicadorEntidadDTO) {

                    BigDecimal avanceEntidad = sessionFacadePA.obtenerTranscurridoPorMPIndicador(
                            anioVigente, pddMpIndicadorEntidadDTO.getIdPlanDesarrollo(), pddMpIndicadorEntidadDTO.getIdMetaProdInd(),
                            0L, pddMpIndicadorEntidadDTO.getCodigoEntidad(), 1);
                    pddMpIndicadorDTO.setAvance(pddMpIndicadorDTO.getAvance().add(avanceEntidad));
                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpIndicador));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAvanceDeEntidades(Long idIndMetaProducto) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        // Lista de PaIndSeguimiento
        GenericoDTO listaGenericaPaIndSeguimiento = sessionFacadePA
                .obtenerTodosPaIndSeguimientoPorIdMpIndicador(idIndMetaProducto);
        List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper
                .convertValue(listaGenericaPaIndSeguimiento.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

        PaIndicadorDTO paIndicadorDTO;

        PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO;

        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

        if (!listaPaIndSeguimiento.isEmpty()) {

            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));

            ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);

            for (PaIndSeguimientoDTO segDTO : listaPaIndSeguimiento) {
                paIndicadorDTO = sessionFacadePA
                        .obtenerPaIndicadorPorId(segDTO.getIdPaIndicador());

                PaIndicadorAnualizaDTO paIndicadorAnualizaDTO =
                        sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(paIndicadorDTO.getIdPaIndicador(),
                                Long.parseLong(parametroAnioVigente.getArgumento().trim()));

                if (paIndicadorAnualizaDTO != null && paIndicadorAnualizaDTO.getMagnitud() != null) {
                    segDTO.setMagnitudPaIndicador(paIndicadorAnualizaDTO.getMagnitud());
                }

                pddMpIndicadorEntidadDTO = sessionFacadeIP
                        .consultarIndicadorEntidadPorId(paIndicadorDTO.getIdMpIndEntidad());

                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddMpIndicadorEntidadDTO.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                String nombreEntidad;
                if (parametroEntidadSDP.getArgumento().equals(entidadDTO.getCodigoDistrital())) {
                    nombreEntidad = entidadDTO.getNombre();
                } else {
                    nombreEntidad = entidadDTO.getCodigoEntidad();
                }
                segDTO.setCodigoEntidad(pddMpIndicadorEntidadDTO.getCodigoEntidad());
                segDTO.setEntidades(nombreEntidad);

                PaAfsPlanValidacionDTO validacion = sessionFacadePA.obtenerPaAfsPlanValidacionPorId(segDTO.getVersion());

                segDTO.setAvanceEjec(
                        sessionFacadePA.obtenerTranscurridoPorMPIndicador(
                                segDTO.getVigencia(), pddMpIndicadorEntidadDTO.getIdPlanDesarrollo(), paIndicadorDTO.getIdMetaProdInd(),
                                validacion.getIdPlanificacion(), pddMpIndicadorEntidadDTO.getCodigoEntidad(), 0));

            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPaIndSeguimiento));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAvanceDeEntidadesFecha(Long idIndMetaProducto, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoSegDTO> metaProductoSegDTO = sessionFacadeIP.obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(idIndMetaProducto, idPlanificacion);
        respuesta.setLstObjectsDTO(new ArrayList<>(metaProductoSegDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));


        return respuesta;
    }

    @Override
    public PddDTO obtenerPddEntrante() throws SpddExceptions {
        PddDTO respuesta = sessionFacadeIP.consultarPddVigente();

        if (respuesta.getIdPlanDesarrollo() != null) {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_ESTADO_FORMULACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_ESTADO_FORMULACION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddDTO obtenerPddSaliente() throws SpddExceptions {
        PddDTO respuesta = sessionFacadeIP.consultarPddAnterior();

        if (respuesta.getIdPlanDesarrollo() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_VIGENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_VIGENTE_INEXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerIndicadoresMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        // Lista de PddMrIndicador
        GenericoDTO listaGenerica = sessionFacadeIP
                .obtenerTodosPddMrindicadorPorIdMetaResultado(peticion.getIdMetaResultado());
        List<PddMRIndicadorDTO> lista = objectMapper.convertValue(listaGenerica.getLstObjectsDTO(),
                typeReferenceListPddMRIndicadorDTO);

        // Lista de PddMrIndicadorSegDTO
        GenericoDTO listaMrIndicadorSeg;
        List<PddMrIndicadorSegDTO> lista2;

        PddIndicadorDTO indicador;

        for (PddMRIndicadorDTO pddMRIndicadorDTO : lista) {

            listaMrIndicadorSeg = sessionFacadeIP.obtenerTodosPddMrIndicadorSegPorIdIndMr(pddMRIndicadorDTO.getIdIndProxy());
            lista2 = objectMapper.convertValue(listaMrIndicadorSeg.getLstObjectsDTO(),
                    typeReferenceListPddMrIndicadorSegDTO);

            indicador = sessionFacadeIP.consultarPddIndicadorPorId(pddMRIndicadorDTO.getIdIndicador());

            if (indicador.getNombre() != null)
                pddMRIndicadorDTO.setNombre(indicador.getNombre());
            if (indicador.getDescripcion() != null)
                pddMRIndicadorDTO.setDescripcion(indicador.getDescripcion());
            if (indicador.getPeriodicidad() != null)
                pddMRIndicadorDTO.setPeriodicidad(indicador.getPeriodicidad());
            if (indicador.getFuenteExterna() != null)
                pddMRIndicadorDTO.setFuenteExterna(indicador.getFuenteExterna());
            if (indicador.getFuente() != null)
                pddMRIndicadorDTO.setFuente(indicador.getFuente());
            if (indicador.getLineaBase() != null)
                pddMRIndicadorDTO.setLineaBase(indicador.getLineaBase());
            if (indicador.getLineaBaseDesc() != null)
                pddMRIndicadorDTO.setLineaBaseDesc(indicador.getLineaBaseDesc());
            if (indicador.getMagnitudLb() != null)
                pddMRIndicadorDTO.setMagnitudLb(indicador.getMagnitudLb());

            if (peticion.getFechaCreacion() != null) {
                for (PddMrIndicadorSegDTO pddMrIndicadorSegDTO : lista2) {
                    if (pddMrIndicadorSegDTO.getFechaRegistro().equals(peticion.getFechaCreacion())) {
                        pddMRIndicadorDTO.setAvance(new BigDecimal(String.valueOf(pddMrIndicadorSegDTO.getAvance())));
                    }
                }
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_MR_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerRegistrarTodosArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        EntidadDTO consultaEntidad = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
        ParametroGeneralDTO parametroFechaLimiteArmonizacion = sessionFacadeAFS.consultarParametroGeneralPorNombre(
                NHSPDDConstantes.CONSTANTE_NOMBRE_PARAMETRO_GENERAL_FECHA_LIMITE_ARMONIZACION);
        int diaCorteInfoPresupuestal = Integer.parseInt(parametroFechaLimiteArmonizacion.getArgumento().split("-")[0]);
        long mesDeCorteInfoPrespuestal = Long.parseLong(parametroFechaLimiteArmonizacion.getArgumento().split("-")[1])
                + 1;
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null) {
            PddEntArmonizacionDTO consultaEstadoArmonizacionAbierto = sessionFacadeIP
                    .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                            pddSaliente.getIdPlanDesarrollo());
            if (consultaEntidad != null && consultaEntidad.getCodigoEntidad() != null) {
                if (consultaEstadoArmonizacionAbierto != null
                        && consultaEstadoArmonizacionAbierto.getIdEntArmoniza() != null) {
                    respuesta = sessionFacadeIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(
                            consultaEstadoArmonizacionAbierto.getIdEntArmoniza(), new Short("-1"));
                    respuesta.setParametroSistemaFechaLimiteArmonizacion(diaCorteInfoPresupuestal + "/"
                            + mesDeCorteInfoPrespuestal + "/" + pddSaliente.getYearInicio());
                    respuesta.setValidacionResponsable(consultaEstadoArmonizacionAbierto.getValidacionResponsable());
                    respuesta.setIdEntArmoniza(consultaEstadoArmonizacionAbierto.getIdEntArmoniza());
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    PddDTO pddEntrante = sessionFacadeIP.consultarPddVigente();

                    if (pddEntrante != null && pddEntrante.getIdPlanDesarrollo() != null) {
                        peticion.setIdPlanDesarrollo(pddSaliente.getIdPlanDesarrollo());
                        peticion.setIdPddEntrante(pddEntrante.getIdPlanDesarrollo());
                        peticion.setEstado(Short.parseShort("1"));
                        PddEntArmonizacionDTO registroEventoArmonizacionEntidad = sessionFacadeIP
                                .guardarPddEntArmonizacion(peticion);
                        if (registroEventoArmonizacionEntidad != null
                                && registroEventoArmonizacionEntidad.getIdEntArmoniza() != null) {
                            GenericoDTO genericoProyectosEntidad = sessionFacadeBP
                                    .consultarTodosBpProyectoInversionParaArmonizacion(peticion.getCodigoEntidad(),
                                            pddSaliente.getIdPlanDesarrollo());
                            List<BpProyectoInversionDTO> listaProyectosEntidad = objectMapper.convertValue(
                                    genericoProyectosEntidad.getLstObjectsDTO(),
                                    typeReferenceListBpProyectoInversionDTO);
                            HashMap<Long, BpProyectoInversionDTO> mapaBpProyectosArmonizacion = new HashMap<>();
                            for (BpProyectoInversionDTO item : listaProyectosEntidad) {
                                if (mapaBpProyectosArmonizacion.get(item.getCodigoProyecto()) == null) {
                                    BpProyectoInversionDTO proyectoParaArmonizacion = new BpProyectoInversionDTO();
                                    proyectoParaArmonizacion.setCodigoEntidad(item.getCodigoEntidad());
                                    proyectoParaArmonizacion.setCodigoProyecto(item.getCodigoProyecto());
                                    proyectoParaArmonizacion.setActualizado(0L);
                                    proyectoParaArmonizacion.setTipoOrden("DESC");
                                    proyectoParaArmonizacion.setColumnaOrdenar("version");
                                    GenericoDTO consultaVersionesOficialesProyecto = sessionFacadeBP
                                            .consultarBpProyectoInversionPorFiltro(proyectoParaArmonizacion);
                                    if (consultaVersionesOficialesProyecto.getLstObjectsDTO().isEmpty()) {
                                        spddLogger.mensajeLogger("INCIDENCIA_LUIS_ERROR_PROYECTOS_ARMONIZACION_LISTA_VACIA_PROYECTO_OFICIAL_NO_ENCONTRADO", NHSPDDConstantes.SEVERIDAD_INFO, IPPlanDistritalConsultarService.class);
                                    }
                                    proyectoParaArmonizacion = objectMapper.convertValue(
                                            consultaVersionesOficialesProyecto.getLstObjectsDTO().get(0),
                                            typeReferenceBpProyectoInversionDTO);
                                    mapaBpProyectosArmonizacion.put(item.getCodigoProyecto(), proyectoParaArmonizacion);
                                }
                            }
                            // ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                            // informacion presupuestal
                            GenericoDTO genericoInforPresupuestalArmonizacionEntidad = sessionFacadeAFS
                                    .obtenerTodosInformacionPresupuestalPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(
                                            peticion.getCodigoEntidad(), pddSaliente.getIdPlanDesarrollo());
                            List<InformacionPresupuestalDTO> listaInforPresupuestalArmonizacionEntidad = objectMapper
                                    .convertValue(genericoInforPresupuestalArmonizacionEntidad.getLstObjectsDTO(),
                                            typeReferenceInformacionPresupuestarDTO);
                            HashMap<Long, PddArmonizacionProyDTO> mapaProyectosArmonizacion = new HashMap<>();
                            for (Map.Entry<Long, BpProyectoInversionDTO> key : mapaBpProyectosArmonizacion.entrySet()) {
                                PddArmonizacionProyDTO nuevo = new PddArmonizacionProyDTO();
                                nuevo.setCodigoProyecto(mapaBpProyectosArmonizacion.get(key.getKey()).getCodigoProyecto());
                                nuevo.setDenominacion(mapaBpProyectosArmonizacion.get(key.getKey()).getNombreProyecto());
                                nuevo.setIdEntArmoniza(registroEventoArmonizacionEntidad.getIdEntArmoniza());
                                nuevo.setProyNuevo(Short.parseShort("-1"));
                                mapaProyectosArmonizacion.put(key.getKey(), nuevo);
                            }
                            for (InformacionPresupuestalDTO infoP : listaInforPresupuestalArmonizacionEntidad) {
                                if (mapaProyectosArmonizacion.get(infoP.getCodigoProyecto()) != null) {
                                    PddArmonizacionProyDTO aux = mapaProyectosArmonizacion
                                            .get(infoP.getCodigoProyecto());
                                    if (infoP.getEjecucionVigencia() != null) {
                                        aux.setEjecucion(infoP.getEjecucionVigencia()
                                                .add(new BigDecimal(aux.getEjecucion())).toString());
                                    }
                                    if (infoP.getApropiacionDefinitiva() != null) {
                                        aux.setPresupuesto(infoP.getApropiacionDefinitiva()
                                                .add(new BigDecimal(aux.getPresupuesto())).toString());
                                    }
                                }
                            }
                            for (Map.Entry<Long, PddArmonizacionProyDTO> key : mapaProyectosArmonizacion.entrySet()) {
                                PddArmonizacionProyDTO aux = mapaProyectosArmonizacion.get(key.getKey());
                                aux.setSaldo(new BigDecimal(aux.getPresupuesto())
                                        .subtract(new BigDecimal(aux.getEjecucion())).toString());
                            }
                            List<PddArmonizacionProyDTO> listaRegistrosArmonizacion = new ArrayList<>(
                                    mapaProyectosArmonizacion.values());
                            List<PddArmonizacionProyDTO> listaRegistrosParaCreacion = new ArrayList<>();
                            for (PddArmonizacionProyDTO item : listaRegistrosArmonizacion) {
                                if (!item.getPresupuesto().equals("0")) {
                                    listaRegistrosParaCreacion.add(item);
                                }
                            }
                            GenericoDTO genericoDTORegistrosCreados = sessionFacadeIP
                                    .guardarListaPddArmonizacionProy(listaRegistrosParaCreacion);
                            List<PddArmonizacionProyDTO> listaRegistrosCreados = objectMapper.convertValue(
                                    genericoDTORegistrosCreados.getLstObjectsDTO(),
                                    typeReferenceListPddArmonizacionProyDTO);
                            respuesta.setIdEntArmoniza(registroEventoArmonizacionEntidad.getIdEntArmoniza());
                            respuesta.setLstObjectsDTO(new ArrayList<>(listaRegistrosCreados));
                            respuesta.setParametroSistemaFechaLimiteArmonizacion(diaCorteInfoPresupuestal + "/"
                                    + mesDeCorteInfoPrespuestal + "/" + pddSaliente.getYearInicio());
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                        } else {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_REGISTRO_EVENTO_ARMONIZACION_ENTIDAD_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                        }
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_OBTENER_PDD_ESTADO_FORMULACION_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                    }

                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_ENTIDAD_NO_ENCONTRADA,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_VIGENTE_O_PDD_FORMULACION_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Metas Resultado Por Id Meta Resultado
     *
     * @param idMetaResultado ID de la meta resultado a filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerMetasResultadoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        GenericoDTO listaMetaResultadoSeg = sessionFacadeIP
                .obtenerTodosPddMetaResultadoSegPorIdMetaResultado(idMetaResultado);
        listaMetaResultadoSeg.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        listaMetaResultadoSeg.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_META_RESULTADO_SEG_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return listaMetaResultadoSeg;
    }

    @Override
    public GenericoDTO obtenerSeguimientoGeneralDeRegalias(Long idNivelAtributo) throws SpddExceptions {
        GenericoDTO listaGenericaPddProyectoSgr = sessionFacadeIP
                .obtenerTodosPddProyectoSgrPorIdNivelAtributo(idNivelAtributo);
        listaGenericaPddProyectoSgr.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        listaGenericaPddProyectoSgr.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_PROYECTO_SGR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return listaGenericaPddProyectoSgr;
    }

    @Override
    public GenericoDTO obtenerSeguimientoGeneralDeRegaliasAvance(Long idProySgr) throws SpddExceptions {
        GenericoDTO listaGenericaPddProyectoSgr = sessionFacadeIP
                .obtenerTodosPddProyectoSgrAvancePorIdProySgr(idProySgr);
        listaGenericaPddProyectoSgr.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        listaGenericaPddProyectoSgr.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_PROYECTO_SGR_AVANCE_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return listaGenericaPddProyectoSgr;
    }

    @Override
    public GenericoDTO obtenerTodosPddAmonizacionProyPorIdEntArmonizaYContinua(Long idEntArmoniza, short continua)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP
                .obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYContinua(idEntArmoniza, continua);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ARMONIZACION_PROY_POR_ID_ENT_ARMONIZA_Y_CONTINUA_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(
                peticion.getIdPlanDesarrollo(), peticion.getIdLsProceso());
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ARMONIZACION_PROY_POR_ID_ENT_ARMONIZA_Y_CONTINUA_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosPddMetaProductoSegPorIdMetaProducto(idMetaProducto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_META_PRODUCTO_SEG_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosPddMrIndicadorSegPorIdIndMr(idIndMr);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_MR_INDICADOR_SEG_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPddArmonizacionProySaldoLibreAfectacion(PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        EntidadDTO consultaEntidad = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null) {
            PddEntArmonizacionDTO consultaEstadoArmonizacionAbierto = sessionFacadeIP
                    .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                            pddSaliente.getIdPlanDesarrollo());
            if (consultaEntidad != null && consultaEntidad.getCodigoEntidad() != null) {
                if (consultaEstadoArmonizacionAbierto != null
                        && consultaEstadoArmonizacionAbierto.getIdEntArmoniza() != null) {
                    respuesta = sessionFacadeIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYContinua(
                            consultaEstadoArmonizacionAbierto.getIdEntArmoniza(), Short.parseShort("1"));
                    respuesta.setEstadoPddEntArmonizacion(consultaEstadoArmonizacionAbierto.getEstado().toString());
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ARMONIZACION_PROY_DISTRIBUCION_SALDO_LIBRE_AFECTACION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_ENTIDAD_NO_ENCONTRADA,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_DISTRIBUCION_SALDO_LIBRE_AFECTACION_PDD_SALIENTE_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddMetaProductoDTO obtenerEstructuraPddMetaProducto(Long idMetaProducto) throws SpddExceptions {

        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP.obtenerMetaProductoPorId(idMetaProducto);

        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());

        PddNivelAtributoDTO pddNivelAtributoDTO;
        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            pddNivelAtributoDTO = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
        } else {
            pddMetaProductoDTO = new PddMetaProductoDTO();
            pddMetaProductoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            pddMetaProductoDTO.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ESTRUCTURA_PDD_META_PRODUCTO_ERROR,
                            PaqueteMensajeEnum.MENSAJES, null));
            return pddMetaProductoDTO;
        }

        String nivelesConcatenados = "";

        String concatena = "";

        nivelesConcatenados = String.format("%s%s%s", nivelesConcatenados, concatena,
                pddNivelAtributoDTO.getIdAtributo());
        concatena = ";";

        boolean aux = true;
        while (aux) {

            if (pddNivelAtributoDTO.getIdAtributoPadre() != null) {
                pddNivelAtributoDTO = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(pddNivelAtributoDTO.getIdAtributoPadre());
                nivelesConcatenados = String.format("%s%s%s", nivelesConcatenados, concatena,
                        pddNivelAtributoDTO.getIdAtributo());
            } else {
                aux = false;
            }

        }

        pddMetaProductoDTO.setFiltroNivelesConcatenados(nivelesConcatenados);
        pddMetaProductoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        pddMetaProductoDTO.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ESTRUCTURA_PDD_META_PRODUCTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return pddMetaProductoDTO;
    }

    @Override
    public PddMetaResultadoDTO obtenerEstructuraPddMetaResultado(Long idMetaResultado) throws SpddExceptions {

        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);

        PddNivelAtributoDTO pddNivelAtributoDTO;
        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            pddNivelAtributoDTO = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
        } else {
            pddMetaResultadoDTO = new PddMetaResultadoDTO();
            pddMetaResultadoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            pddMetaResultadoDTO.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ESTRUCTURA_PDD_META_RESULTADO_ERROR,
                            PaqueteMensajeEnum.MENSAJES, null));
            return pddMetaResultadoDTO;
        }

        StringBuilder nivelesConcatenados;

        nivelesConcatenados = new StringBuilder(pddNivelAtributoDTO.getIdAtributo() + ",");

        boolean aux = true;
        while (aux) {

            if (pddNivelAtributoDTO.getIdAtributoPadre() != null) {
                pddNivelAtributoDTO = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(pddNivelAtributoDTO.getIdAtributoPadre());
                nivelesConcatenados.append(pddNivelAtributoDTO.getIdAtributo()).append(",");
            } else {
                aux = false;
            }

        }

        pddMetaResultadoDTO.setFiltroNivelesConcatenados(nivelesConcatenados.toString());
        pddMetaResultadoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        pddMetaResultadoDTO.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ESTRUCTURA_PDD_META_RESULTADO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));

        return pddMetaResultadoDTO;
    }

    @Override
    public PddNivelAtributoDTO obtenerPddNivelAtributoPorId(Long idAtributo) throws SpddExceptions {
        PddNivelAtributoDTO pddNivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(idAtributo);
        pddNivelAtributoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        pddNivelAtributoDTO.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_NIVEL_ATRIBUO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return pddNivelAtributoDTO;
    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdIndMetaYPlanificacion(Long idIndMeta, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(idIndMeta, idPlanificacion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo, boolean esGerencia) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosPddMetaProductoPorIdPddRutaNivel(idPlanDesarrollo);
        String usuarioSesion = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);
        if (esGerencia) {
            List<PddMetaProductoDTO> listaNueva = new ArrayList<>();
            List<ComponenteGestionUsuario> componenteGestionUsuarios = componenteGestionUsuarioRepo.findByUsuario(usuarioSesion);
            List<PddMetaProductoDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);
            lista.forEach(metaProducto -> {
                try {
                    PddMetaResultadoDTO metaResultadoDTO = sessionFacadeIP.consultarPddMetaResultadoPorId(metaProducto.getIdMetaResultado());
                    PddNivelAtributoDTO nivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(metaResultadoDTO.getIdProyEstrategico());
                    do {
                        final PddNivelAtributoDTO finalNivelAtributoDTO = nivelAtributoDTO;
                        if (componenteGestionUsuarios.stream().anyMatch(
                                p -> p.getIdComponenteGestion().getIdAtributo().equals(finalNivelAtributoDTO.getIdAtributo()))) {
                            listaNueva.add(metaProducto);
                            break;
                        }
                        nivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(nivelAtributoDTO.getIdAtributoPadre());
                    } while (nivelAtributoDTO.getIdAtributoPadre() != null);
                } catch (SpddExceptions e) {
                    e.printStackTrace();
                }
            });
            respuesta.setLstObjectsDTO(new ArrayList<>(listaNueva));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionParaAgregacionArmonizacion(PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddDTO pddEntrante = sessionFacadeIP.consultarPddVigente();
        List<BpProyectoInversionDTO> listaRespuesta = new ArrayList<>();
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null) {
            ReglaNegocioLsDTO reglaNegocioInscrito = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
            ReglaNegocioLsDTO reglaNegocioRegistrado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);
            List<Long> estados = new ArrayList<>();
            estados.add(reglaNegocioInscrito.getValor());
            estados.add(reglaNegocioRegistrado.getValor());
            GenericoDTO genericoBancoProyectosEntidadRepetidos = sessionFacadeBP
                    .consultarTodosBpProyectoInversionParaArmonizacioPorEstadoProyecto(peticion.getCodigoEntidad(),
                            pddEntrante.getIdPlanDesarrollo(), estados);
            List<BpProyectoInversionDTO> listaBancoProyectosEntidadRepetidos = objectMapper.convertValue(
                    genericoBancoProyectosEntidadRepetidos.getLstObjectsDTO(),
                    typeReferenceListBpProyectoInversionDTO);
            HashMap<Long, BpProyectoInversionDTO> mapaBancoProyectosEntidadUnicos = new HashMap<>();
            for (BpProyectoInversionDTO item : listaBancoProyectosEntidadRepetidos) {
                if (item.getCodigoProyecto() != null) {
                    mapaBancoProyectosEntidadUnicos.putIfAbsent(item.getCodigoProyecto(), item);
                }
            }

            PddEntArmonizacionDTO procesoArmonizacionEntidad = sessionFacadeIP
                    .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                            pddSaliente.getIdPlanDesarrollo());
            if (procesoArmonizacionEntidad != null && procesoArmonizacionEntidad.getIdEntArmoniza() != null) {
                if (procesoArmonizacionEntidad.getEstado().compareTo(new Short("1")) == 0) {
                    GenericoDTO genericoProyectosArmonizacion = sessionFacadeIP
                            .obtenerTodosPddArmonizacionProyPorIdEntArmonizacion(
                                    procesoArmonizacionEntidad.getIdEntArmoniza());
                    List<PddArmonizacionProyDTO> listaProyectosArmonizacion = objectMapper.convertValue(
                            genericoProyectosArmonizacion.getLstObjectsDTO(),
                            typeReferenceListPddArmonizacionProyDTO);
                    HashMap<Long, PddArmonizacionProyDTO> mapaListaProyectosArmonizacion = new HashMap<>();
                    for (PddArmonizacionProyDTO item : listaProyectosArmonizacion) {
                        mapaListaProyectosArmonizacion.putIfAbsent(item.getCodigoProyecto(), item);
                    }
                    for (Map.Entry<Long, BpProyectoInversionDTO> key : mapaBancoProyectosEntidadUnicos.entrySet()) {
                        if (mapaListaProyectosArmonizacion.get(key.getKey()) == null) {
                            listaRespuesta.add(key.getValue());
                        }
                    }
                    respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_PROYECTOS_PARA_AGREGACION_ARMONIZACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_PROYECTOS_PARA_AGREGACION_ARMONIZACION_PROCESO_CERRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PROYECTOS_PARA_AGREGACION_ARMONIZACION_PROCESO_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_PROYECTOS_DEL_BANCO_PARA_AGREGACION_ARMONIZACION_PDD_SALIENTE_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        respuesta.setMsgRespuesta("");
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosArmonizacionEntidadParaConsulta(PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ParametroGeneralDTO parametroFechaLimiteArmonizacion = sessionFacadeAFS.consultarParametroGeneralPorNombre(
                NHSPDDConstantes.CONSTANTE_NOMBRE_PARAMETRO_GENERAL_FECHA_LIMITE_ARMONIZACION);
        int diaCorteInfoPresupuestal = Integer.parseInt(parametroFechaLimiteArmonizacion.getArgumento().split("-")[0]);
        long mesDeCorteInfoPrespuestal = Long.parseLong(parametroFechaLimiteArmonizacion.getArgumento().split("-")[1])
                + 1;
        PddEntArmonizacionDTO consultaPddEntArmonizacion = sessionFacadeIP
                .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                        peticion.getIdPlanDesarrollo());
        if (consultaPddEntArmonizacion != null && consultaPddEntArmonizacion.getIdEntArmoniza() != null) {
            GenericoDTO saldoLibre = sessionFacadeIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(
                    consultaPddEntArmonizacion.getIdEntArmoniza(), new Short("-1"));
            GenericoDTO distribucionSaldoLibre = sessionFacadeIP
                    .obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYContinua(
                            consultaPddEntArmonizacion.getIdEntArmoniza(), Short.parseShort("1"));
            respuesta.setParametroSistemaFechaLimiteArmonizacion(diaCorteInfoPresupuestal + "/"
                    + mesDeCorteInfoPrespuestal + "/" + consultaPddEntArmonizacion.getYearInicioPdd());
            respuesta.setValidacionResponsable(consultaPddEntArmonizacion.getValidacionResponsable());
            respuesta.setLstObjectsDTO(saldoLibre.getLstObjectsDTO());
            respuesta.setLstObjectsDTO2(distribucionSaldoLibre.getLstObjectsDTO());
            respuesta.setEstadoPddEntArmonizacion(consultaPddEntArmonizacion.getEstado().toString());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_ENTIDAD_NO_ENCONTRADA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosDistribucionSaldoLibreAfectacionEntidadParaConsulta(PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PddEntArmonizacionDTO consultaPddEntArmonizacion = sessionFacadeIP
                .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                        peticion.getIdPlanDesarrollo());
        if (consultaPddEntArmonizacion != null && consultaPddEntArmonizacion.getIdEntArmoniza() != null) {
            respuesta = sessionFacadeIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYContinua(
                    consultaPddEntArmonizacion.getIdEntArmoniza(), Short.parseShort("1"));
            respuesta.setEstadoPddEntArmonizacion(consultaPddEntArmonizacion.getEstado().toString());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_ENTIDAD_NO_ENCONTRADA,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddArmonizacionProyPorCodigoEntidad(
            String codigoEntidad, Long idPlanDesarrolloSaliente) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(idPlanDesarrolloSaliente);
        EntidadDTO consultaEntidad = sessionFacadeAFS.consultarEntidad(codigoEntidad);
        ParametroGeneralDTO parametroFechaLimiteArmonizacion = sessionFacadeAFS.consultarParametroGeneralPorNombre(
                NHSPDDConstantes.CONSTANTE_NOMBRE_PARAMETRO_GENERAL_FECHA_LIMITE_ARMONIZACION);
        int diaCorteInfoPresupuestal = Integer.parseInt(parametroFechaLimiteArmonizacion.getArgumento().split("-")[0]);
        long mesDeCorteInfoPrespuestal = Long.parseLong(parametroFechaLimiteArmonizacion.getArgumento().split("-")[1])
                + 1;
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null) {
            PddEntArmonizacionDTO consultaEstadoArmonizacionAbierto = sessionFacadeIP
                    .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(codigoEntidad,
                            pddSaliente.getIdPlanDesarrollo());
            if (consultaEntidad != null && consultaEntidad.getCodigoEntidad() != null) {
                if (consultaEstadoArmonizacionAbierto != null
                        && consultaEstadoArmonizacionAbierto.getIdEntArmoniza() != null) {
                    respuesta = sessionFacadeIP.obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(
                            consultaEstadoArmonizacionAbierto.getIdEntArmoniza(), new Short("-1"));
                    respuesta.setParametroSistemaFechaLimiteArmonizacion(diaCorteInfoPresupuestal + "/"
                            + mesDeCorteInfoPrespuestal + "/" + pddSaliente.getYearInicio());
                    respuesta.setValidacionResponsable(consultaEstadoArmonizacionAbierto.getValidacionResponsable());
                    respuesta.setIdEntArmoniza(consultaEstadoArmonizacionAbierto.getIdEntArmoniza());
                    respuesta.setEstadoPddEntArmonizacion(consultaEstadoArmonizacionAbierto.getEstado().toString());
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_ENTIDAD_NO_ENCONTRADA,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_VIGENTE_O_PDD_FORMULACION_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddEntArmonizacionDTO consultarPddEntArmonizacionPorIdPlanDesarrollo(Long idPlanDesarrollo)
            throws SpddExceptions {
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        GenericoDTO genericoPddEntArmonizacionDTO = sessionFacadeIP
                .consultarTodosPddEntArmonizacionPorIdPlanDesarrollo(idPlanDesarrollo);

        if (!genericoPddEntArmonizacionDTO.getLstObjectsDTO().isEmpty()) {
            respuesta = objectMapper.convertValue(genericoPddEntArmonizacionDTO.getLstObjectsDTO().get(0),
                    typeReferencePddEntArmonizacionDTO);

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarEstructuraDelPlanDesarrolloIdProyectoEstrategico(Long idProyectoEstrategico)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> listaRespuesta = new ArrayList<>();

        PddNivelAtributoDTO pddNivelAtributoIterador = sessionFacadeIP
                .consultarPddNivelAtributoPorId(idProyectoEstrategico);

        if (pddNivelAtributoIterador != null && pddNivelAtributoIterador.getIdAtributo() != null) {

            listaRespuesta = appCoreUtil
                    .consultarEstructuraDePlanDesarrolloPorIdProyectoEstrategicoAppCoreUtil(idProyectoEstrategico);

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarEstructuraDelPlanDesarrolloLocalPorIdProyectoEstrategicoLocal(
            Long idProyectoEstrategicoLocal) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PdlNivelAtributoDTO> listaRespuesta = new ArrayList<>();

        PdlNivelAtributoDTO pdlNivelAtributoIterador = sessionFacadeIP
                .consultarPdlNivelAtributoPorId(idProyectoEstrategicoLocal);

        if (pdlNivelAtributoIterador != null && pdlNivelAtributoIterador.getIdAtributo() != null) {

            listaRespuesta = appCoreUtil
                    .consultarEstructuraDePlanLocalPorIdProyectoEstrategicoLocalAppCoreUtil(idProyectoEstrategicoLocal);

            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoDeNivel1DePlanDesarrolloRelacionadosAEntidad(Long idPlanDesarrollo,
                                                                                                  String codigoEntidad) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTORespuesta = new ArrayList<>();

        if (idPlanDesarrollo != null && codigoEntidad != null && !"".equals(codigoEntidad)) {
            PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
            peticionMpIndicadorEntidadDTO.setIdPlanDesarrollo(idPlanDesarrollo);
            peticionMpIndicadorEntidadDTO.setCodigoEntidad(codigoEntidad);

            GenericoDTO genericoPddMpIndicadorEntidad = sessionFacadeIP
                    .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);

            List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                    genericoPddMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

            List<PddNivelAtributoDTO> listaPddNivelAtributoDTOEstructuraPdd;
            HashMap<Long, PddNivelAtributoDTO> mapaPddNivelAtributoDTO = new HashMap<>();

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                listaPddNivelAtributoDTOEstructuraPdd = appCoreUtil
                        .consultarEstructuraDePlanDesarrolloPorIdProyectoEstrategicoAppCoreUtil(
                                pddMpIndicadorEntidadDTOTemp.getIdProyectoEstrategico());
                PddNivelAtributoDTO pddNivelAtributoDTOAuxiliar = listaPddNivelAtributoDTOEstructuraPdd.get(0);
                if (!mapaPddNivelAtributoDTO.containsKey(pddNivelAtributoDTOAuxiliar.getIdAtributo())) {
                    mapaPddNivelAtributoDTO.put(pddNivelAtributoDTOAuxiliar.getIdAtributo(),
                            pddNivelAtributoDTOAuxiliar);
                }
            }

            listaPddNivelAtributoDTORespuesta = new ArrayList<>(mapaPddNivelAtributoDTO.values());
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddNivelAtributoDTORespuesta));
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoDeNivelNDePlanDesarrolloRelacionadosAEntidad(
            PddNivelAtributoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTORespuesta = new ArrayList<>();

        if (peticion.getIdPlanDesarrollo() != null && peticion.getIdPddNivel() != null
                && peticion.getCodigoEntidad() != null && !"".equals(peticion.getCodigoEntidad())) {
            PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
            peticionMpIndicadorEntidadDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
            peticionMpIndicadorEntidadDTO.setCodigoEntidad(peticion.getCodigoEntidad());

            GenericoDTO genericoPddMpIndicadorEntidad = sessionFacadeIP
                    .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);

            List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                    genericoPddMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

            List<PddNivelAtributoDTO> listaPddNivelAtributoDTOEstructuraPdd;
            HashMap<Long, PddNivelAtributoDTO> mapaPddNivelAtributoDTO = new HashMap<>();

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                listaPddNivelAtributoDTOEstructuraPdd = appCoreUtil
                        .consultarEstructuraDePlanDesarrolloPorIdProyectoEstrategicoAppCoreUtil(
                                pddMpIndicadorEntidadDTOTemp.getIdProyectoEstrategico());

                for (PddNivelAtributoDTO pddNivelAtributoDTOTemp : listaPddNivelAtributoDTOEstructuraPdd) {

                    PddNivelAtributoDTO pddNivelAtributoDTOAuxiliar = new PddNivelAtributoDTO();

                    if ((pddNivelAtributoDTOTemp.getIdPddNivel().equals(peticion.getIdPddNivel())
                            && peticion.getIdAtributoPadre() == null)
                            || (pddNivelAtributoDTOTemp.getIdPddNivel().equals(peticion.getIdPddNivel())
                            && peticion.getIdAtributoPadre() != null && peticion.getIdAtributoPadre()
                            .equals(pddNivelAtributoDTOTemp.getIdAtributoPadre()))) {

                        pddNivelAtributoDTOAuxiliar = pddNivelAtributoDTOTemp;

                    }

                    if (pddNivelAtributoDTOAuxiliar.getIdAtributo() != null
                            && !mapaPddNivelAtributoDTO.containsKey(pddNivelAtributoDTOAuxiliar.getIdAtributo())) {
                        mapaPddNivelAtributoDTO.put(pddNivelAtributoDTOAuxiliar.getIdAtributo(),
                                pddNivelAtributoDTOAuxiliar);
                    }

                }
            }

            listaPddNivelAtributoDTORespuesta = new ArrayList<>(mapaPddNivelAtributoDTO.values());
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddNivelAtributoDTORespuesta));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoDeNivel1DePlanLocalRelacionadosAEntidad(Long idPlanLocal,
                                                                                             String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTORespuesta = new ArrayList<>();

        if (idPlanLocal != null && codigoEntidad != null && !"".equals(codigoEntidad)) {
            PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
            peticionMpIndicadorEntidadDTO.setIdPlanLocal(idPlanLocal);
            peticionMpIndicadorEntidadDTO.setCodigoEntidad(codigoEntidad);

            GenericoDTO genericoPddMpIndicadorEntidad = sessionFacadeIP
                    .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);

            List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                    genericoPddMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

            List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTOEstructuraPdl;
            HashMap<Long, PdlNivelAtributoDTO> mapaPdlNivelAtributoDTO = new HashMap<>();

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                listaPdlNivelAtributoDTOEstructuraPdl = appCoreUtil
                        .consultarEstructuraDePlanLocalPorIdProyectoEstrategicoLocalAppCoreUtil(
                                pddMpIndicadorEntidadDTOTemp.getIdProyectoEstrategicoLocal());
                PdlNivelAtributoDTO pdlNivelAtributoDTOAuxiliar = listaPdlNivelAtributoDTOEstructuraPdl.get(0);
                if (!mapaPdlNivelAtributoDTO.containsKey(pdlNivelAtributoDTOAuxiliar.getIdAtributo())) {
                    mapaPdlNivelAtributoDTO.put(pdlNivelAtributoDTOAuxiliar.getIdAtributo(),
                            pdlNivelAtributoDTOAuxiliar);
                }
            }

            listaPdlNivelAtributoDTORespuesta = new ArrayList<>(mapaPdlNivelAtributoDTO.values());
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPdlNivelAtributoDTORespuesta));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPdlNivelAtributoDeNivelNDePlanLocalRelacionadosAEntidad(
            PdlNivelAtributoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTORespuesta = new ArrayList<>();

        if (peticion.getIdPlanLocal() != null && peticion.getIdPdlNivel() != null && peticion.getCodigoEntidad() != null
                && !"".equals(peticion.getCodigoEntidad())) {
            PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
            peticionMpIndicadorEntidadDTO.setIdPlanLocal(peticion.getIdPlanLocal());
            peticionMpIndicadorEntidadDTO.setCodigoEntidad(peticion.getCodigoEntidad());

            GenericoDTO genericoPddMpIndicadorEntidad = sessionFacadeIP
                    .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);

            List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                    genericoPddMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

            List<PdlNivelAtributoDTO> listaPdlNivelAtributoDTOEstructuraPdl;
            HashMap<Long, PdlNivelAtributoDTO> mapaPdlNivelAtributoDTO = new HashMap<>();

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                listaPdlNivelAtributoDTOEstructuraPdl = appCoreUtil
                        .consultarEstructuraDePlanLocalPorIdProyectoEstrategicoLocalAppCoreUtil(
                                pddMpIndicadorEntidadDTOTemp.getIdProyectoEstrategicoLocal());

                for (PdlNivelAtributoDTO pdlNivelAtributoDTOTemp : listaPdlNivelAtributoDTOEstructuraPdl) {

                    PdlNivelAtributoDTO pdlNivelAtributoDTOAuxiliar = new PdlNivelAtributoDTO();

                    if ((pdlNivelAtributoDTOTemp.getIdPdlNivel().equals(peticion.getIdPdlNivel())
                            && peticion.getIdAtributoPadre() == null)
                            || (pdlNivelAtributoDTOTemp.getIdPdlNivel().equals(peticion.getIdPdlNivel())
                            && peticion.getIdAtributoPadre() != null && peticion.getIdAtributoPadre()
                            .equals(pdlNivelAtributoDTOTemp.getIdAtributoPadre()))) {

                        pdlNivelAtributoDTOAuxiliar = pdlNivelAtributoDTOTemp;
                    }

                    if (pdlNivelAtributoDTOAuxiliar.getIdAtributo() != null
                            && !mapaPdlNivelAtributoDTO.containsKey(pdlNivelAtributoDTOAuxiliar.getIdAtributo())) {
                        mapaPdlNivelAtributoDTO.put(pdlNivelAtributoDTOAuxiliar.getIdAtributo(),
                                pdlNivelAtributoDTOAuxiliar);
                    }
                }


            }

            listaPdlNivelAtributoDTORespuesta = new ArrayList<>(mapaPdlNivelAtributoDTO.values());
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPdlNivelAtributoDTORespuesta));
        return respuesta;
    }


    @Override
    public GenericoDTO pddObtenerPDDsOrdenadoxActivo(PddDTO peticion) throws SpddExceptions {
        return sessionFacadeIP.consultarPDDsOrdenadoxActivo(peticion);
    }

    @Override
    public GenericoDTO pdlObtenerPDLsNew(PdlDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPdlsNew(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDL_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }


    @Override
    public GenericoDTO consultarMetasResultadoxPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionFacadeIP.consultarMetasResultadoxPdd(idPlanDesarrollo);
    }

    @Override
    public GenericoDTO consultarMetasResultadoxProyEstrategico(Long idAtributo, Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.consultarMetasResultadoxProyEstrategico(idAtributo, idPdd);
    }

    @Override
    public GenericoDTO consultarMetasResultadoProducto(Long idMetar) throws SpddExceptions {
        return sessionFacadeIP.consultarMetasResultadoProducto(idMetar);
    }

    @Override
    public GenericoDTO consultarEntidadesMetaResultadoProducto(Long idMetap) throws SpddExceptions {
        return sessionFacadeIP.consultarEntidadesMetaResultadoProducto(idMetap);
    }

    @Override
    public GenericoDTO consultarSectoresMetaResultadoProducto(Long idMetap) throws SpddExceptions {
        return sessionFacadeIP.consultarMetasResultadoProducto(idMetap);
    }

    @Override
    public GenericoDTO obtenerProgramasGobiernoF01Sv() throws SpddExceptions {
        return sessionFacadeIP.obtenerProgramasGobiernoF01Ss();
    }

    @Override
    public GenericoDTO obtenerVersionesF01Sv(Long idPdg) throws SpddExceptions {
        return sessionFacadeIP.obtenerVersionesF01Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerNivelesF01Sv(Long idPdg) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivelesF01Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerNivelesF0101Sv(Long idPdg) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivelesF0101Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerComponentesF01Sv(String para) throws SpddExceptions {
        return sessionFacadeIP.obtenerComponentesF01Ss(para);
    }

    @Override
    public GenericoDTO obtenerSectoresF01Sv(Long idPdg) throws SpddExceptions {
        return sessionFacadeIP.obtenerSectoresF01Ss(idPdg);
    }

    @Override
    public GenericoDTO obtenerSectores(Long idPdg) throws SpddExceptions {
        return sessionFacadeIP.obtenerSectores(idPdg);
    }

    @Override
    public GenericoDTO obtenerPots07Sv() throws SpddExceptions {
        return sessionFacadeIP.obtenerPots07Ss();
    }

    @Override
    public GenericoDTO obtenerPdd04Sv(Long idPot) throws SpddExceptions {
        return sessionFacadeIP.obtenerPdd04Ss(idPot);
    }

    @Override
    public GenericoDTO obtenerEntidad04Sv(Long idPot) throws SpddExceptions {
        return sessionFacadeIP.obtenerEntidad04Ss(idPot);
    }

    @Override
    public GenericoDTO obtenerFechaCorte09Sv(String para) throws SpddExceptions {
        return sessionFacadeIP.obtenerFechaCorte09Ss(para);
    }

    @Override
    public GenericoDTO obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ReglaNegocioLsDTO reglaSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        ReglaNegocioLsDTO reglaSegDistrital = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);
        List<PaAfsPlanificacionDTO> fechaCorte = sessionFacadePA.obtenerFechaCorteSeguimientoDistrital(pdd, vigencia, reglaSeguimiento.getValor(), reglaSegDistrital.getValor());
        respuesta.setLstObjectsDTO(new ArrayList<>(fechaCorte));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaAfsPlanificacionDTO> fechaCorte = sessionFacadePA.obtenerPlanificacionSeguimientoPorPDDYEntidad(pdd, codigoEntidad);
        respuesta.setLstObjectsDTO(new ArrayList<>(fechaCorte));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPlanificacionSeguimientoDistritalPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        ReglaNegocioLsDTO reglaNegocioTipoPlanDistrital = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);
        List<PaAfsPlanificacionDTO> fechaCorte = sessionFacadePA.obtenerPlanificacionSeguimientoPorTipoPlanPDDYEntidad(pdd, codigoEntidad, reglaNegocioTipoPlanDistrital.getValor());
        respuesta.setLstObjectsDTO(new ArrayList<>(fechaCorte));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerFechaCorteSeguimientoLocal(Long pdd, Long vigencia, boolean esAlcaldia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        PdlDTO pdlDTO = new PdlDTO();
        if (esAlcaldia) {
            pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(pdd);
            pdd = pdlDTO.getIdPlanDesarrollo();
        }
        ReglaNegocioLsDTO reglaSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        ReglaNegocioLsDTO reglaSegLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
        List<PaAfsPlanificacionDTO> fechaCorte = sessionFacadePA.obtenerFechaCorteSeguimientoLocal(pdd, vigencia, reglaSeguimiento.getValor(), reglaSegLocal.getValor(), pdlDTO.getCodigoEntidad());
        respuesta.setLstObjectsDTO(new ArrayList<>(fechaCorte));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPddE20Sv(Long idPddS) throws SpddExceptions {
        return sessionFacadeIP.obtenerPddE20Ss(idPddS);
    }

    @Override
    public GenericoDTO obtenerComponentes16Sv(String para) throws SpddExceptions {
        return sessionFacadeIP.obtenerComponentes16Ss(para);
    }

    @Override
    public GenericoDTO obtenerNivel1_19Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivel1_19Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerNivel2_19Sv(Long idNivel1) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivel2_19Ss(idNivel1);
    }

    @Override
    public GenericoDTO obtenerNivel8_19Sv(Long idNivel8) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivel8_19Ss(idNivel8);
    }

    @Override
    public GenericoDTO obtenerEntidades23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerEntidades23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerEntidades21Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerEntidades21Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerTemas21Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerTemas21Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerSubtemas21Sv(String para) throws SpddExceptions {
        return sessionFacadeIP.obtenerSubtemas21Ss(para);
    }

    @Override
    public GenericoDTO obtenerUbicaciones21Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerUbicaciones21Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerVigencias22Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerVigencias22Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerNivel2_23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivel2_23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerRegion23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerRegion23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerOcad23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerOcad23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerBpin23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerBpin23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerProyect23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerProyect23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerSector23Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerSector23Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerIndicadores24Sv(Long idPdd) throws SpddExceptions {
        return sessionFacadeIP.obtenerIndicadores24Ss(idPdd);
    }

    @Override
    public GenericoDTO obtenerVigencias25Sv(Long idPdl) throws SpddExceptions {
        return sessionFacadeIP.obtenerVigencias25Ss(idPdl);
    }

    @Override
    public GenericoDTO obtenerNivel3_26Sv(Long idNivel2) throws SpddExceptions {
        return sessionFacadeIP.obtenerNivel3_26Ss(idNivel2);
    }

    @Override
    public GenericoDTO obtenerPddSaliente20Sv() throws SpddExceptions {
        return sessionFacadeIP.obtenerPddSaliente20Ss();
    }

    @Override
    public GenericoDTO obtenerPddEntrante20Sv(Long idPddS) throws SpddExceptions {
        return sessionFacadeIP.obtenerPddEntrante20Ss(idPddS);
    }

    @Override
    public GenericoDTO obtenerEntidades20Sv(String para) throws SpddExceptions {
        return sessionFacadeIP.obtenerEntidades20Ss(para);
    }

    @Override
    public GenericoDTO insertarEntidadesTempSv() throws SpddExceptions {
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        return sessionFacadeIP.insertarEntidadesTempSs(entidades.getObjetos());
    }

    @Override
    public GenericoDTO eliminarEntidadesTempSv(String tabla) throws SpddExceptions {
        return sessionFacadeIP.eliminarEntidadesTempSs(tabla);
    }

    @Override
    public GenericoDTO validarIngresoPlanAccion(GenericoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<UsuarioEntidadDTO> usuarioEntidadRespuesta = new ArrayList<>();
        List<UsuarioEntidadDTO> aux = objectMapper.convertValue(peticion.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
        for (UsuarioEntidadDTO object : aux) {
            boolean fechaValida = validarFechaIngresoPlanAccion(object.getCodigoEntidad(), peticion);
            respuesta.setMsgRespuesta(respuesta.getMsgRespuesta() + "//" + peticion.getMsgRespuesta());
            if (fechaValida) {
                usuarioEntidadRespuesta.add(object);
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(usuarioEntidadRespuesta));

        return respuesta;
    }

    @Override
    public GenericoDTO validarIngresoPlanAccionSinEntidad(GenericoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<Boolean> lista = new ArrayList<>();
        boolean fechaValida = validarFechaIngresoPlanAccionSinEntidad(peticion);
        respuesta.setMsgRespuesta(respuesta.getMsgRespuesta() + "//" + peticion.getMsgRespuesta());
        if (fechaValida) {
            lista.add(true);
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionValida(GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        if(peticion.getIdPlanLocal() != null){
            PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            paAfsPlanificacionDTO.setIdPlanDesarrollo(pdl.getIdPlanDesarrollo());
        }else{
            paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        }
        paAfsPlanificacionDTO.setVigencia(peticion.getVigenciaPlanificacionAnterior());
        if (peticion.getTipoPlanificacion() != null) {
            paAfsPlanificacionDTO.setIdLsTipoPlan(peticion.getTipoPlanificacion());
        }
        if (peticion.getCodigoEntidadFiltroPlanificacionValida() != null) {
            GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
            if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                    PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                    boolean entidadEncontrada = false;
                    String[] codigosSplit = peticion.getCodigoEntidadFiltroPlanificacionValida().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    for (String codigoEntidadSplit : codigosSplit) {
                        if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                            PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidadSplit, planificacionDTO.getIdPlanificacion());
                            if (paAfsPlanAperturaDTO.getIdPlanificacion() != null && paAfsPlanAperturaDTO.getEstado().equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO)) {
                                planificacionDTO.setIdVersionValidacion(paAfsPlanAperturaDTO.getIdApertura());
                                entidadEncontrada = true;
                            }
                        } else {
                            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidadSplit);
                            if (paAfsPlanValidacionDTO.getIdPlanificacion() != null && paAfsPlanValidacionDTO.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO)) {
                                planificacionDTO.setIdVersionValidacion(paAfsPlanValidacionDTO.getIdValidacion());
                                entidadEncontrada = true;
                            }
                        }
                        if (entidadEncontrada) {
                            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                            ZonedDateTime fechaInicio = null;
                            ZonedDateTime fechaFin = null;

                            //validacion de acuerdo al usuario
                            if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                            } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                                        && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                                } else {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                                }
                            } else {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                            }

                            ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                            if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                                respuesta = planificacionDTO;
                            }
                        }
                    }
                }
            }
        } else {
            List<UsuarioEntidadDTO> listaUsuarios = objectMapper.convertValue(peticion.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
            for (UsuarioEntidadDTO usuarioEntidadDTO : listaUsuarios) {
                String codigoEntidad = usuarioEntidadDTO.getCodigoEntidad();
                //se consultan los planes de accion de acuerdo a la opcion a ingresar

                GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                    for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                        PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                        boolean entidadEncontrada = false;
                        if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                            PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                            if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                entidadEncontrada = true;
                                planificacionDTO.setIdVersionValidacion(paAfsPlanAperturaDTO.getIdApertura());
                            }
                        } else {
                            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidad);
                            if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                                entidadEncontrada = true;
                                planificacionDTO.setIdVersionValidacion(paAfsPlanValidacionDTO.getIdValidacion());
                            }
                        }
                        if (entidadEncontrada) {
                            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                            ZonedDateTime fechaInicio = null;
                            ZonedDateTime fechaFin = null;

                            //validacion de acuerdo al usuario
                            if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                            } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                                        && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                                } else {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                                }
                            } else {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                            }

                            ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                            if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                                respuesta = planificacionDTO;
                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionValidaFechas(GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        paAfsPlanificacionDTO.setVigencia(peticion.getVigenciaPlanificacionAnterior());
        if (peticion.getTipoPlanificacion() != null) {
            paAfsPlanificacionDTO.setIdLsTipoPlan(peticion.getTipoPlanificacion());
        }
        if (peticion.getCodigoEntidadFiltroPlanificacionValida() != null) {
            GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
            if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                    PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                    boolean entidadEncontrada = false;
                    String[] codigosSplit = peticion.getCodigoEntidadFiltroPlanificacionValida().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    for (String codigoEntidadSplit : codigosSplit) {
                        if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                            PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidadSplit, planificacionDTO.getIdPlanificacion());
                            if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                entidadEncontrada = true;
                            }
                        } else {
                            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidadSplit);
                            if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                                entidadEncontrada = true;
                            }
                        }
                        if (entidadEncontrada) {
                            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                            ZonedDateTime fechaInicio = null;
                            ZonedDateTime fechaFin = null;

                            //validacion de acuerdo al usuario
                            if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                            } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                                        && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                                } else {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                                }
                            } else {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                            }

                            ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                            if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                                respuesta = planificacionDTO;
                            }
                        }
                    }
                }
            }
        } else {
            List<UsuarioEntidadDTO> listaUsuarios = objectMapper.convertValue(peticion.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
            for (UsuarioEntidadDTO usuarioEntidadDTO : listaUsuarios) {
                String codigoEntidad = usuarioEntidadDTO.getCodigoEntidad();
                //se consultan los planes de accion de acuerdo a la opcion a ingresar

                GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                    for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                        PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                        boolean entidadEncontrada = false;
                        if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                            PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                            if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                entidadEncontrada = true;
                            }
                        } else {
                            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidad);
                            if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                                entidadEncontrada = true;
                            }
                        }
                        if (entidadEncontrada) {
                            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                            ZonedDateTime fechaInicio = null;
                            ZonedDateTime fechaFin = null;

                            //validacion de acuerdo al usuario
                            if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                            } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                                        && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                                } else {
                                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                                }
                            } else {
                                fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                                fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                            }

                            ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                            if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                                respuesta = planificacionDTO;
                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVersionPorEntidadPlanificacion(Long idArgumento, String codigoEntidad, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta;
        ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        if (!idArgumento.equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
            respuesta = sessionFacadePA.obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion);
            List<PaAfsPlanAperturaDTO> planAperturaDTOList = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);
            respuesta.setLstObjectsDTO(new ArrayList<>(planAperturaDTOList));
        } else {
            respuesta = sessionFacadePA.obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion, codigoEntidad);
            List<PaAfsPlanValidacionDTO> planValidacionLista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
            respuesta.setLstObjectsDTO(new ArrayList<>(planValidacionLista));
        }
        return respuesta;
    }

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idArgumento     id regla para filtrar
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    @Override
    public GenericoDTO obtenerVersionPorIdPlanificacion(Long idArgumento, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta;
        ReglaNegocioLsDTO reglaNegocioPlanificacionSeguimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);
        if (!idArgumento.equals(reglaNegocioPlanificacionSeguimiento.getValor())) {
            respuesta = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
            List<PaAfsPlanAperturaDTO> planAperturaDTOList = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);
            respuesta.setLstObjectsDTO(new ArrayList<>(planAperturaDTOList));
        } else {
            respuesta = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
            List<PaAfsPlanValidacionDTO> planValidacionLista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
            respuesta.setLstObjectsDTO(new ArrayList<>(planValidacionLista));
        }
        return respuesta;
    }

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    @Override
    public GenericoDTO obtenerVersionIpPorIdPlanificacion(Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuestaAperura;
        GenericoDTO respuestaValidacion;
        respuestaAperura = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
        List<PaAfsPlanAperturaDTO> planAperturaDTOList = objectMapper.convertValue(respuestaAperura.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);
        respuestaAperura.setLstObjectsDTO(new ArrayList<>(planAperturaDTOList));

        respuestaValidacion = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
        List<PaAfsPlanValidacionDTO> planValidacionLista = objectMapper.convertValue(respuestaValidacion.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
        respuestaValidacion.setLstObjectsDTO(new ArrayList<>(planValidacionLista));

        if (!respuestaAperura.getLstObjectsDTO().isEmpty()) {
            return respuestaAperura;
        } else {
            return respuestaValidacion;
        }
    }

    @Override
    public GenericoDTO obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtnerVPlanificacionEntidadPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVTipoValidacionPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionAperturaPorEntidadPDDAnio(codigoEntidad, idPlanDesarrollo, tipo, vigencia);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionAperturaPorEntidadPDD(codigoEntidad, idPlanDesarrollo);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtnerVPlanificacionApertura(codigoEntidad, idPlanDesarrollo, fecha, tipo, vigencia);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionesEntidadPorCodigoPlan(codigoEntidad, idPlanDesarrollo);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionesVersionValidacion(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionVersionValidacionEntidadPdd(codigoEntidad, idPlanDesarrollo, idPlanificacion);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(codigoEntidad, idPlanDesarrollo, idPlanificacion);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<VPlanificacionesEntidad> planEstidad = sessionFacadePA.obtenerVPlanificacionesVersionValidacionSeguimiento(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
        respuesta.setLstObjectsDTO(new ArrayList<>(planEstidad));
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionValidaSinEntidad(GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                ZonedDateTime fechaInicio = null;
                ZonedDateTime fechaFin = null;

                //validacion de acuerdo al usuario
                if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                    fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                    fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                    if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                            && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                    } else {
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                    }
                } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_GERENCIA_N2)) {
                    if (planificacionDTO.getFechaInicioN2() != null && planificacionDTO.getHoraInicioN2() != null
                            && planificacionDTO.getFechaFinN2() != null && planificacionDTO.getHoraFinN2() != null) {
                        fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioN2() + " " + planificacionDTO.getHoraInicioN2(), formatter.withZone(zonaHoraria));
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                    }
                } else {
                    fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                }

                ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                if (fechaInicio != null && fechaFin != null && fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                    respuesta = planificacionDTO;
                }
            }
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanAperturaDTO obtenerPlanificacionAnterior(GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        PaAfsPlanAperturaDTO respuesta = new PaAfsPlanAperturaDTO();
        if(peticion.getTipoPlanAccion() != null && peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)){
            paAfsPlanificacionDTO.setFiltrarPAValidacion(true);
        }else{
            paAfsPlanificacionDTO.setFiltrarPAApertura(true);
        }
        if (peticion.getTipoPlanAccion() != null) {
            ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
            paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
            paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
            paAfsPlanificacionDTO.setVigencia(peticion.getVigenciaPlanificacionAnterior());
            paAfsPlanificacionDTO.setColumnaOrdenar(CONST_PLANIFICACION_ID);
            paAfsPlanificacionDTO.setTipoOrden("desc");
            if (peticion.getTipoPlanificacion() != null) {
                paAfsPlanificacionDTO.setIdLsTipoPlan(peticion.getTipoPlanificacion());
            }
            if (peticion.getCodigoEntidadFiltroPlanificacionValida() != null) {
                String[] codigosSplit = peticion.getCodigoEntidadFiltroPlanificacionValida().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                for (String codigoEntidadSplit : codigosSplit) {
                    paAfsPlanificacionDTO.setCodigoEntidad(codigoEntidadSplit);
                    GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                    if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                        for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                            PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                            if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidadSplit, planificacionDTO.getIdPlanificacion());
                                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                    return paAfsPlanAperturaDTO;
                                }
                            }
                        }
                    }
                }
            } else {
                List<UsuarioEntidadDTO> listaUsuarios = objectMapper.convertValue(peticion.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
                for (UsuarioEntidadDTO usuarioEntidadDTO : listaUsuarios) {
                    String codigoEntidad = usuarioEntidadDTO.getCodigoEntidad();
                    //se consultan los planes de accion de acuerdo a la opcion a ingresar

                    paAfsPlanificacionDTO.setCodigoEntidad(codigoEntidad);
                    GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                    if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                        for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                            PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                            if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                    return paAfsPlanAperturaDTO;
                                }
                            }
                        }
                    }
                }
            }
        } else {

            PaAfsPlanificacionDTO planificacionDTO2 = sessionFacadePA.obtenerPlanificacionRecientePorEntidadYDesagregacion(peticion.getCodigoEntidadFiltroPlanificacionValida());
            if (planificacionDTO2 != null) {
                paAfsPlanificacionDTO.setIdPlanificacion(planificacionDTO2.getIdPlanificacion());
                paAfsPlanificacionDTO.setColumnaOrdenar(CONST_PLANIFICACION_ID);
                paAfsPlanificacionDTO.setTipoOrden("desc");
                if (peticion.getTipoPlanificacion() != null) {
                    paAfsPlanificacionDTO.setIdLsTipoPlan(peticion.getTipoPlanificacion());
                }
                if (peticion.getCodigoEntidadFiltroPlanificacionValida() != null) {
                    String[] codigoSplit = peticion.getCodigoEntidadFiltroPlanificacionValida().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    for (String codigoEntidadSplit : codigoSplit) {
                        paAfsPlanificacionDTO.setCodigoEntidad(codigoEntidadSplit);
                        GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                                //Se garantiza que no sean de Seguimiento
                                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidadSplit, planificacionDTO.getIdPlanificacion());
                                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                    return paAfsPlanAperturaDTO;
                                }
                            }
                        }
                    }
                } else {
                    List<UsuarioEntidadDTO> listaUsuarios = objectMapper.convertValue(peticion.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
                    for (UsuarioEntidadDTO usuarioEntidadDTO : listaUsuarios) {
                        String codigoEntidad = usuarioEntidadDTO.getCodigoEntidad();
                        paAfsPlanificacionDTO.setCodigoEntidad(codigoEntidad);
                        //se consultan los planes de accion de acuerdo a la opcion a ingresar

                        GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                                if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                                    PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                                    if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                                        return paAfsPlanAperturaDTO;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanValidacionDTO obtenerPlanValidacionAnterior(GenericoDTO peticion) throws SpddExceptions {
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        PaAfsPlanValidacionDTO respuesta = new PaAfsPlanValidacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        paAfsPlanificacionDTO.setVigencia(peticion.getVigenciaPlanificacionAnterior());
        paAfsPlanificacionDTO.setColumnaOrdenar(CONST_PLANIFICACION_ID);
        paAfsPlanificacionDTO.setTipoOrden("desc");
        if (peticion.getTipoPlanificacion() != null) {
            paAfsPlanificacionDTO.setIdLsTipoPlan(peticion.getTipoPlanificacion());
        }
        if (peticion.getCodigoEntidadFiltroPlanificacionValida() != null) {
            GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
            if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                    PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                    if (peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                        PaAfsPlanValidacionDTO paAfsPlanValidacionDTO =
                                sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
                                        planificacionDTO.getIdPlanificacion(), peticion.getCodigoEntidadFiltroPlanificacionValida());
                        if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                            return paAfsPlanValidacionDTO;
                        }
                    }
                }
            }
        } else {
            List<UsuarioEntidadDTO> listaUsuarios = objectMapper.convertValue(peticion.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
            for (UsuarioEntidadDTO usuarioEntidadDTO : listaUsuarios) {
                String codigoEntidad = usuarioEntidadDTO.getCodigoEntidad();
                //se consultan los planes de accion de acuerdo a la opcion a ingresar

                GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                    for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                        PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                        if (peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                            PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(planificacionDTO.getIdPlanificacion(), codigoEntidad);
                            if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                                return paAfsPlanValidacionDTO;
                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO obtenerVigenciaPlanDesarrolloYTipoProceso(PaAfsPlanificacionDTO peticion) throws SpddExceptions, ParseException {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();

        if (peticion.getIdPlanLocal() != null) {
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            peticion.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
        }

        GenericoDTO listaPaAfsPlanificacionGenerica = sessionFacadePA
                .consultarTodosPlanificacionPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        List<PaAfsPlanificacionDTO> listaPaAfsPlanificacion = objectMapper.convertValue(
                listaPaAfsPlanificacionGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);

        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMATO_FECHA_FILTRO);
        Date fechaActual = new Date();

        Date fechaInicio;
        Date fechaFinal;

        ReglaNegocioLsDTO reglaNegocioTipoProceso = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(peticion.getResultadoLsProceso());

        if (peticion.getTipoUsuario() == 0) {
            for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {
                if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProceso.getValor())) {
                    fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioEal() + " "
                            + paAfsPlanificacionDTO.getHoraInicioEal() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);
                    fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinalEal() + " "
                            + paAfsPlanificacionDTO.getHoraFinalEal() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);
                    if (fechaInicio.before(fechaActual) && fechaFinal.after(fechaActual)) {
                        respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                    }
                }
            }
        } else if (peticion.getTipoUsuario() == 1) {
            for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {
                if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProceso.getValor())) {
                    fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioEal() + " "
                            + paAfsPlanificacionDTO.getHoraInicioSdp() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);

                    fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinalSdp() + " "
                            + paAfsPlanificacionDTO.getHoraFinalSdp() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);

                    if (fechaInicio.before(fechaActual) && fechaFinal.after(fechaActual)) {
                        respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                    }
                }
            }
        } else if (peticion.getTipoUsuario() == 2) {
            for (PaAfsPlanificacionDTO paAfsPlanificacionDTO : listaPaAfsPlanificacion) {
                if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProceso.getValor())) {
                    if (paAfsPlanificacionDTO.getFechaInicioN2() != null) {
                        fechaInicio = date.parse(paAfsPlanificacionDTO.getFechaInicioN2() + " "
                                + paAfsPlanificacionDTO.getHoraInicioN2() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);

                        fechaFinal = date.parse(paAfsPlanificacionDTO.getFechaFinN2() + " "
                                + paAfsPlanificacionDTO.getHoraFinN2() + NHSPDDConstantes.FECHA_HORA_INICIAL_AUX);

                        if (fechaInicio.before(fechaActual) && fechaFinal.after(fechaActual)) {
                            respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                        }
                    } else {
                        respuesta.setVigencia(paAfsPlanificacionDTO.getVigencia());
                    }
                }
            }
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite validar Fecha Ingreso Plan Accion
     *
     * @param codigoEntidad String que contiene el codigo de la entidad
     * @param peticion      objeto de tipo GenericoDTO que contiene la informacion para realizar la validacion
     * @return un boleano que contiene un false o true dependiendo la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarFechaIngresoPlanAccion(String codigoEntidad, GenericoDTO peticion) throws SpddExceptions {
        boolean esValido = false;
        boolean entidadEncontrada = false;
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        //se consultan los planes de accion de acuerdo a la opcion a ingresar
        StringBuilder respuesta = new StringBuilder();
        GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                entidadEncontrada = false;
                if (!peticion.getTipoPlanAccion().equals(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO)) {
                    PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, planificacionDTO.getIdPlanificacion());
                    if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                        entidadEncontrada = true;
                    }
                } else {
                    PaAfsPlanValidacionDTO paAfsPlanValidacionDTO = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(planificacionDTO.getIdPlanificacion(), codigoEntidad);
                    if (paAfsPlanValidacionDTO.getIdPlanificacion() != null) {
                        entidadEncontrada = true;
                    }
                }

                respuesta.append("Entidad encontrada:").append(entidadEncontrada).append(" codEntidad ").append(codigoEntidad).append("||| ");

                if (entidadEncontrada) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                    ZonedDateTime fechaInicio = null;
                    ZonedDateTime fechaFin = null;

                    //validacion de acuerdo al usuario
                    if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                        fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                    } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                        fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                        if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                                && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                            fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                        } else {
                            fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                        }
                    } else {
                        fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    }

                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                    respuesta.append("Fecha inicial: ").append(fechaInicio).append("||| ");

                    respuesta.append("Fecha final: ").append(fechaFin).append("||| ");
                    respuesta.append("Fecha actual: ").append(zonedDateTime).append("||| ");

                    spddLogger.mensajeLogger(respuesta.toString(), NHSPDDConstantes.SEVERIDAD_INFO, IPPlanDistritalConsultarService.class);


                    if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                        esValido = true;
                        respuesta.append("VALIDO INGRESO ").append(esValido);
                    }
                }
            }
        }
        peticion.setMsgRespuesta(respuesta.toString());
        return esValido;
    }

    /**
     * Metodo que permite validar Fecha Ingreso Plan Accion Sin Entidad
     *
     * @param peticion objeto de tipo GenericoDTO que contiene la informacion para realizar la validacion
     * @return un boleano que contiene un false o true dependiendo la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarFechaIngresoPlanAccionSinEntidad(GenericoDTO peticion) throws SpddExceptions {
        boolean esValido = false;
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        paAfsPlanificacionDTO.setIdLsProceso(tipoPlanAccion.getValor());
        paAfsPlanificacionDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        //se consultan los planes de accion de acuerdo a la opcion a ingresar
        StringBuilder respuesta = new StringBuilder();
        GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                ZonedDateTime fechaInicio = null;
                ZonedDateTime fechaFin = null;

                //validacion de acuerdo al usuario
                if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_PROFESIONAL_SPDD)) {
                    fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_ADMINISTRADOR_AFS)) {
                    fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                    if (planificacionDTO.getFechaFinN2() != null && !planificacionDTO.getFechaFinN2().equals("")
                            && planificacionDTO.getHoraFinN2() != null && !planificacionDTO.getHoraFinN2().equals("")) {
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                    } else {
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalSdp() + " " + planificacionDTO.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
                    }
                } else if (peticion.getRolusuario().equals(NHSPDDConstantes.ROL_GERENCIA_N2)) {
                    if (planificacionDTO.getFechaInicioN2() != null && planificacionDTO.getHoraInicioN2() != null
                            && planificacionDTO.getFechaFinN2() != null && planificacionDTO.getHoraFinN2() != null) {
                        fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioN2() + " " + planificacionDTO.getHoraInicioN2(), formatter.withZone(zonaHoraria));
                        fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                    }
                } else {
                    fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioEal() + " " + planificacionDTO.getHoraInicioEal(), formatter.withZone(zonaHoraria));
                    fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                }

                ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);

                respuesta.append("Fecha inicial: ").append(fechaInicio).append("||| ");

                respuesta.append("Fecha final: ").append(fechaFin).append("||| ");
                respuesta.append("Fecha actual: ").append(zonedDateTime).append("||| ");


                if (fechaInicio != null && fechaFin != null && fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {
                    esValido = true;
                    respuesta.append("VALIDO INGRESO ").append(true);
                }
            }
        }
        peticion.setMsgRespuesta(respuesta.toString());
        return esValido;
    }

}
