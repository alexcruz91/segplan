package co.gov.sdp.spdd.core.ip.service.ippot;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotObraEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ippot.IIPPotIConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IPPot
 * Permite que el controlador pueda utilizar los servicios de consultar IPPot
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@Service
public class IPPotConsultarService implements IIPPotIConsultarService {

    /**
     * inyeccion del Session Facade del modulo ip
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public GenericoDTO potObtenerPaginado(PotDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPotPorFiltro(peticion);
        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, null, null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotObraPorIdNivelPotPaginado(PotObraDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotObraPorIdNivelPotPaginado(peticion);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        TypeReference<List<PotObraDTO>> typeListaPotObraDTO = new TypeReference<List<PotObraDTO>>() {
        };
        List<PotObraDTO> listaPotObraDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPotObraDTO);

        if (listaPotObraDTO != null && !listaPotObraDTO.isEmpty()) {
            listaPotObraDTO.forEach(potObraDTOAux -> {
                StringBuilder codigosEntidadesConcatenado = new StringBuilder("");
                StringBuilder nombresEntidadesConcatenado = new StringBuilder("");
                StringBuilder codigosYNombresEntidadesConcatenados = new StringBuilder("");
                String separado = "";

                GenericoDTO genericoPotObraEntidad;
                try {
                    genericoPotObraEntidad = sessionFacadeIP.consultarTodosPotObraEntidadPorIdPotObra(potObraDTOAux.getIdObraProyPot());

                    TypeReference<List<PotObraEntidadDTO>> typeListaPotObraEntidadDTO = new TypeReference<List<PotObraEntidadDTO>>() {
                    };
                    List<PotObraEntidadDTO> listaPotObraEntidadDTO = objectMapper.convertValue(genericoPotObraEntidad.getLstObjectsDTO(), typeListaPotObraEntidadDTO);
                    for (PotObraEntidadDTO potObraEntidadDTOAux : listaPotObraEntidadDTO) {

                        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + potObraEntidadDTOAux.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                        codigosEntidadesConcatenado.append(String.format("%s%s", separado, potObraEntidadDTOAux.getCodigoEntidad()));

                        nombresEntidadesConcatenado.append(String.format("%s%s", separado, entidades.getObjetos().get(0).getNombre()));
                        codigosYNombresEntidadesConcatenados.append(String.format("%s%s-%s", separado, potObraEntidadDTOAux.getCodigoEntidad(), entidades.getObjetos().get(0).getNombre()));
                        separado = ";";
                    }
                    potObraDTOAux.setCodigoEntidadConcatenados(codigosEntidadesConcatenado.toString());
                    potObraDTOAux.setNombreEntidadConcatenados(nombresEntidadesConcatenado.toString());
                    potObraDTOAux.setCodigoYNombreEntidadConcatenados(codigosYNombresEntidadesConcatenados.toString());
                } catch (SpddExceptions e) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_OBRA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null, null);
                }
            });

            if (respuesta.getCodigoRespuesta() != null && respuesta.getCodigoRespuesta().equals(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO)) {
                return respuesta;
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(listaPotObraDTO));
        }
        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_OBRA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null, null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotInstrumentoFiltrado(PotInstrumentoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotInstrumentoFiltrado(peticion);
        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_INTRUMENTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null, null);
        return respuesta;
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para mostrar el
     * mensaje correspondiente en cada uno de los casos para la respuesta de las
     * peticiones
     *
     * @param respuesta             objeto al cual se le va a setiar el mensaje
     * @param codigoRespuesta       objeto de tipo Integer que representa el codigo
     *                              de la respuesta
     * @param msgRespuesta          String que representa el mensaje de respuesta
     *                              que se va a retornar
     * @param paqueteMensaje        objeto de tipo PaqueteMensajeEnum que representa
     *                              el paquete donde se encuentra el mensaje
     * @param lenguaje              String que contiene el lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta, PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    @Override
    public GenericoDTO consultarTodosRamaPotPorIdPot(Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPotRamaPorIdPot(idPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_RAMA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerPotRamaPorIdPotNumeroRamaDesc(idPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_RAMA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdRamaPot(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosNivelPotPorIdRamaPot(idRamaPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdRamaPotDesc(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosNivelPotPorIdRamaPotDesc(idRamaPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdNivel(Long idNivelPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosNivelPotPorIdNivel(idNivelPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosNivelPotPorIdNivelDesc(Long idNivelPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosNivelPotPorIdNivelDesc(idNivelPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotObraPorPot(PotObraDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotObra(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigente() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotObraDeUltimoNivelDePotVigente();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(codigoEntidad);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarObrasPotPorEntidad(String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarObrasPotPorEntidad(codigoEntidad);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotOrdenadosPorCodigoPot() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosOrdenadosPorCodigoPot();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PotDTO consultarPotPorId(Long idPot) throws SpddExceptions {
        PotDTO respuesta = sessionFacadeIP.consultarPotPorId(idPot);

        if (respuesta != null && respuesta.getIdPot() != null) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        } else {
            respuesta = new PotDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        }
        return respuesta;
    }

    @Override
    public PotDTO consultarRutaObraPot(Long idNivelPot) throws SpddExceptions {
        PotDTO respuesta = new PotDTO();
        String ruta = idNivelPot.toString();
        String concatena = ",";
        PotNivelDTO aux = sessionFacadeIP.obtenerNivelPotPorId(idNivelPot);
        respuesta.setIdRama(aux.getIdRamaPot());

        while (aux != null && aux.getIdNivelPadre() != null) {
            ruta = String.format("%s%s%s", ruta, concatena, aux.getIdNivelPadre().toString());
            aux = sessionFacadeIP.obtenerNivelPotPorId(aux.getIdNivelPadre());
        }
        respuesta.setRuta(ruta);
        return respuesta;
    }

    @Override
    public PotDTO consultarPotVigente() throws SpddExceptions {
        GenericoDTO potVigente = sessionFacadeIP.consultarTodosPOTPorEstado(NHSPDDConstantes.POT_ESTADO_VIGENTE);
        PotDTO respuesta = new PotDTO();
        if (potVigente.getLstObjectsDTO().isEmpty()) {
            return respuesta;
        } else {
            TypeReference<List<PotDTO>> typeListaPotDTO = new TypeReference<List<PotDTO>>() {
            };
            List<PotDTO> listaPot = objectMapper.convertValue(potVigente.getLstObjectsDTO(), typeListaPotDTO);
            return listaPot.get(0);
        }

    }

    @Override
    public RespuestaDTO validarEstructuraPot(Long idPot) throws SpddExceptions {
        TypeReference<List<PotRamaDTO>> typeListaPotDTO = new TypeReference<List<PotRamaDTO>>() {
        };
        StringBuilder respuesta = new StringBuilder();

        RespuestaDTO res = new RespuestaDTO();
        GenericoDTO listaRamas = sessionFacadeIP.consultarPotRamaPorIdPot(idPot);
        if (!listaRamas.getLstObjectsDTO().isEmpty()) {
            List<PotRamaDTO> listaRamasPot = objectMapper.convertValue(listaRamas.getLstObjectsDTO(), typeListaPotDTO);
            for (PotRamaDTO potRamaDTO : listaRamasPot) {
                GenericoDTO listaNivelesVacios = sessionFacadeIP.obtenerTodosNivelesPotVaciosPorRamaPot(potRamaDTO.getIdPotRama());
                if (!listaNivelesVacios.getLstObjectsDTO().isEmpty()) {
                    respuesta.append("-Rama").append(potRamaDTO.getNumeroRama()).append("</br>");
                }
            }
        }
        if ("".equals(respuesta.toString())) {
            res.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            res.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_ARBOL_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            res.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            res.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_ARBOL_POT_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null) + "</br>" + respuesta);
        }
        return res;
    }

    @Override
    public GenericoDTO consultarEstructuraPotPorIdNivel(Long idNivelPot) throws SpddExceptions {

        GenericoDTO respuest = new GenericoDTO();
        PotDTO respuesta = new PotDTO();
        List<PotNivelDTO> listaRuta = new ArrayList<>();
        PotNivelDTO aux = sessionFacadeIP.obtenerNivelPotPorId(idNivelPot);
        listaRuta.add(aux);
        respuesta.setIdRama(aux.getIdRamaPot());

        while (aux != null && aux.getIdNivelPadre() != null) {

            aux = sessionFacadeIP.obtenerNivelPotPorId(aux.getIdNivelPadre());
            listaRuta.add(aux);
        }
        respuest.setLstObjectsDTO(new ArrayList<>(listaRuta));

        return respuest;

    }

    @Override
    public GenericoDTO consultarNivelesObraProyectoPorRamaPot(Long idRamaPot) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarNivelesObraProyectoPorRamaPot(idRamaPot);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPotInstrumentoDePotVigente() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotInstrumentoDePotPorEstado(NHSPDDConstantes.POT_ESTADO_VIGENTE);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

}
