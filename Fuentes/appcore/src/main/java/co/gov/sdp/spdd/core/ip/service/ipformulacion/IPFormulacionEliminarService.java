package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionEliminarService;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP.
 * Permite que el controlador pueda utilizar los servicios de eliminar
 *
 * @author DANIEL
 * @version 1.0 27/02/2020
 */
@Service
public class IPFormulacionEliminarService extends TipoReferenciaConversion implements IIPFormulacionEliminarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    IAdministraciosPPIService tablasPPI;

    @Override
    public PddMetaDTO eliminarPddMeta(Long id) throws SpddExceptions, JsonProcessingException {

        PddMetaDTO respuesta = sessionFacadeIP.consultarPddMetaPorId(id);
        PddMetaDTO eliminado = SerializationUtils.clone(respuesta);
        GenericoDTO resultado = sessionFacadeIP.consultarObrasConcretasPorMetas(id);
        if (respuesta != null) {
            if (resultado.getLstObjectsDTO().isEmpty()) {
                sessionFacadeIP.elimanrPDDMeta(id);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_META);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddMetaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddObraConcretaDTO eliminarPddObraConcreta(Long id) throws SpddExceptions, JsonProcessingException {

        PddObraConcretaDTO respuesta = sessionFacadeIP.consultarObraConcretaPorId(id);
        PddObraConcretaDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta != null) {

            sessionFacadeIP.eliminarPddObraConcreta(id);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_OBRA_CONCRETA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //13Abril
            auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_OBRA_CONCRETA);
        } else {
            respuesta = new PddObraConcretaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddCompromisoEspecificoDTO eliminarPddCompromisoEspecifico(Long idPddCompromisoEspecifico)
            throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO respuesta = sessionFacadeIP
                .consultarPddCompromisoEspecificoPorID(idPddCompromisoEspecifico);
        PddCompromisoEspecificoDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            GenericoDTO metasDTO = sessionFacadeIP.consultarMetasCompromisoEstrategico(idPddCompromisoEspecifico);
            if (metasDTO.getLstObjectsDTO().isEmpty()) {
                sessionFacadeIP.eliminarPddCompromisoEspecifico(idPddCompromisoEspecifico);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_COMP_ESPECIFICO);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_COMPROMISO_ESPECIFICO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddCompromisoEspecificoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddPrbPoblacionDTO eliminarPrbPoblacion(Long idPoblacion) throws SpddExceptions, JsonProcessingException {
        PddPrbPoblacionDTO respuesta = sessionFacadeIP.consultarPrbPoblacionPorId(idPoblacion);
        PddPrbPoblacionDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadeIP.eliminarPrbPolacion(idPoblacion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_PBR_POBLACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //13Abril
            auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_PRB_POBLACION);
        } else {
            respuesta = new PddPrbPoblacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddPrbIndicadorDTO eliminarPrbIndicador(Long idProbInd) throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdProbInd(idProbInd);
        PddPrbIndicadorDTO respuesta = sessionFacadeIP.consultarPrbIndicadorPorId(idProbInd);
        PddPrbIndicadorDTO eliminado = SerializationUtils.clone(respuesta);
        PddPrbIndicadorDTO auxAuditoria = sessionFacadeIP.consultarPrbIndicadorPorId(idProbInd);
        GenericoDTO lista = sessionFacadeIP.consultarPddMetaResultado(peticion);
        if (respuesta != null) {
            if (lista.getLstObjectsDTO().isEmpty()) {
                sessionFacadeIP.eliminarPrbIndicador(idProbInd);

                PddIndicadorDTO pddIndicadorDTOAux = sessionFacadeIP
                        .consultarPddIndicadorPorId(respuesta.getIdIndicador());

                if (pddIndicadorDTOAux != null && pddIndicadorDTOAux.getIdIndicador() != null
                        && pddIndicadorDTOAux.getIdArchivo() != null && pddIndicadorDTOAux.getIdArchivo().equals(-1L)) {
                    sessionFacadeIP.eliminarPddIndicador(pddIndicadorDTOAux.getIdIndicador());
                }

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELMINAR_PDD_PRB_INDICADOR_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_PRB_INDICADOR);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELMINAR_PDD_PRB_INDICADOR_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            respuesta = new PddPrbIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMpEntidadDTO eliminarPddMpEntidad(Long idMpEntidad) throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO respuesta = sessionFacadeIP.obtenerMpEntidadPorId(idMpEntidad);
        PddMpEntidadDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdMpEntidad() != null) {

            GenericoDTO res = sessionFacadeIP.consultarTodosPddMpEntidadPotPorIdMpEntidad(respuesta.getIdMpEntidad());
            GenericoDTO res2 = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(idMpEntidad);

            // Trae los pots
            TypeReference<List<PddMpEntidadPotDTO>> typeListaPddMpEntidadPotDTO = new TypeReference<List<PddMpEntidadPotDTO>>() {
            };
            List<PddMpEntidadPotDTO> listaPddMpEntidadDTO = objectMapper.convertValue(res.getLstObjectsDTO(),
                    typeListaPddMpEntidadPotDTO);

            if (listaPddMpEntidadDTO.isEmpty()) {
                // Trae las anualizaciones
                TypeReference<List<PddMpEntidadAnualizarDTO>> typeListaPddMpEntidadAnualiazar = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
                };
                List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizar = objectMapper
                        .convertValue(res2.getLstObjectsDTO(), typeListaPddMpEntidadAnualiazar);

                if (!listaPddMpEntidadAnualizar.isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));

                } else {
                    sessionFacadeIP.eliminarMpEntidad(idMpEntidad);

                    GenericoDTO genericoPddNivelAtribEntPpi = sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(respuesta.getCodigoEntidad());
                    List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = objectMapper
                            .convertValue(genericoPddNivelAtribEntPpi.getLstObjectsDTO(), typeReferenceListPddNivelAtribEntPpiDTO);

                    for (PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTOTemp : listaPddNivelAtribEntPpiDTO) {
                        if (pddNivelAtribEntPpiDTOTemp.getMonto().equals(new BigDecimal(0))) {
                            sessionFacadeIP.eliminarPddNivelAtribEntPpi(pddNivelAtribEntPpiDTOTemp.getIdNivelEntPpi());

                            PddNivelAtribPpiDTO pddNivelAtribPpiDTOTemporal = sessionFacadeIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(pddNivelAtribEntPpiDTOTemp.getIdAtributo(), pddNivelAtribEntPpiDTOTemp.getVigencia());
                            if (pddNivelAtribPpiDTOTemporal.getMonto().equals(new BigDecimal(0))) {
                                sessionFacadeIP.eliminarPddNivelAtribPpi(pddNivelAtribPpiDTOTemporal.getIdNivelPpi());
                            }
                        }
                    }

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                    //13Abril
                    auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                            NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD);
                }

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_MP_ENTIDAD_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            respuesta = new PddMpEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddTechoHaciendaDTO eliminarPddTechoHacienda(PddTechoHaciendaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddTechoHaciendaDTO respuesta = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho1());
        PddTechoHaciendaDTO eliminado;
        PddTechoHaciendaDTO respuestaAux;
        if (respuesta != null) {

            // Logica
            if (peticion.getIdTecho1() != null) {
                respuestaAux = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho1());
                eliminado = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());
                sessionFacadeIP.eliminarTechoHaciendad(peticion.getIdTecho1());
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);

            }
            if (peticion.getIdTecho2() != null) {
                respuestaAux = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho2());
                eliminado = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());
                sessionFacadeIP.eliminarTechoHaciendad(peticion.getIdTecho2());
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
            }
            if (peticion.getIdTecho3() != null) {
                respuestaAux = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho3());
                eliminado = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());
                sessionFacadeIP.eliminarTechoHaciendad(peticion.getIdTecho3());
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
            }
            if (peticion.getIdTecho4() != null) {
                respuestaAux = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho4());
                eliminado = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());
                sessionFacadeIP.eliminarTechoHaciendad(peticion.getIdTecho4());
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
            }
            if (peticion.getIdTecho5() != null) {
                respuestaAux = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho5());
                eliminado = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());
                sessionFacadeIP.eliminarTechoHaciendad(peticion.getIdTecho5());
                //13Abril
                auditoria.crearAuditoria(eliminado.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
            }
            // Logica fin

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PddTechoHaciendaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    /**
     * Metodo que permite eliminar Pdd Mp Entidad Pot
     *
     * @param idMpEntPot long que contiene el id para filtrar la eliminacion
     * @return objeto de tipo PddMpEntidadPotDTO que contiene la informacion eliminada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PddMpEntidadPotDTO eliminarPddMpEntidadPot(Long idMpEntPot) throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO respuesta = sessionFacadeIP.consultarPddMpEntidadPotPorId(idMpEntPot);
        PddMpEntidadPotDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadeIP.eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(idMpEntPot);

            sessionFacadeIP.eliminarPddMpEntidadPot(idMpEntPot);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_MP_ENTIDAD_POT,
                    PaqueteMensajeEnum.MENSAJES, null));
            //13Abril
            auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD_POT);
        } else {
            respuesta = new PddMpEntidadPotDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMpEntidadAnualizarDTO eliminarPddMpEntidadAnualizar(Long idPddMpEntidadAnualizar)
            throws SpddExceptions, JsonProcessingException {
        PddMpEntidadAnualizarDTO respuesta = sessionFacadeIP.obtenerPddMpEntidadAnualizarPorId(idPddMpEntidadAnualizar);
        PddMpEntidadAnualizarDTO eliminado = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadeIP.eliminarPddMpEntidadAnualizar(idPddMpEntidadAnualizar);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_MP_ENTIDAD_ANUALIZAR_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
            //13Abril
            auditoria.crearAuditoria(eliminado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD_ANUALIZAR);
        } else {
            respuesta = new PddMpEntidadAnualizarDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public void eliminarDatosTablasPPi(PddMpEntidadAnualizarDTO peticion) throws SpddExceptions {
        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(pddMpEntidadDTO.getIdMetaProducto());
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());
        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            PddNivelAtributoDTO aux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
            do {
                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                        .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(), peticion.getVigencia());
                if (pddNivelAtribPpiDTO != null) {
                    BigDecimal monto = peticion.getValor();
                    pddNivelAtribPpiDTO.setMonto(pddNivelAtribPpiDTO.getMonto().subtract(monto));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                }
                aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());
            } while (aux.getIdAtributoPadre() != null);
        }

    }

}
