package co.gov.sdp.spdd.core.service.presupuesto;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoConsultar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IInformacionPresupuestalServiceRepo;
import co.gov.sdp.spdd.data.mapper.InformacionPresupuestalMapper;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Implementacion de las funcionalidades de consulta para el modulo de
 * presupuesto
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class InformacionPresupuestalPresupuestoConsultar implements IInformacionPresupuestalPresupuestoConsultar {

    // Servicio Repositorio de informacion presupuestal
    @Autowired
    IInformacionPresupuestalServiceRepo informacionPresupuestalServiceRepo;

    // Mapper de informacion presupuestal
    @Autowired
    InformacionPresupuestalMapper informacionPresupuestalMapper;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    /**
     * Auditoria
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public GenericoDTO obtenerInformacionPresupuestalTodos() throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<InformacionPresupuestal> lista = informacionPresupuestalServiceRepo.obtenerTodos();
        List<InformacionPresupuestalDTO> listaRespuesta = informacionPresupuestalMapper
                .informacionPresupuestalEntitiesToDTO(lista);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_TODOS_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaginado(InformacionPresupuestalDTO peticion) throws SpddExceptions, JsonProcessingException {
        GenericoDTO respuesta = sessionFacadeAFS.consultarInformacionPresupuestalPorFiltro(peticion);
        GenericoDTO respuestaOriginal = SerializationUtils.clone(respuesta);

        String formatoDeseado = "##,###,###,###,###,###,##0.00";
        DecimalFormat formateador = new DecimalFormat(formatoDeseado, DecimalFormatSymbols.getInstance(Locale.GERMANY));

        BigDecimal apropiacionDefinitivaStringSumatoria = new BigDecimal(0);
        BigDecimal ejecucionVigenciaStringSumatoria = new BigDecimal(0);
        BigDecimal girosVigenciaStringSumatoria = new BigDecimal(0);
        BigDecimal recursosSuspendidosStringSumatoria = new BigDecimal(0);
        BigDecimal constitucionReservaStringSumatoria = new BigDecimal(0);
        BigDecimal apropiacionReservaStringSumatoria = new BigDecimal(0);
        BigDecimal ejecucionGiroReservasStringSumatoria = new BigDecimal(0);

        sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_CANTIDAD_NIVELES_2);

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            TypeReference<List<InformacionPresupuestalDTO>> type = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), type);

            for (InformacionPresupuestalDTO infoAux : listaInformacionPresupuestalDTO) {

                List<BpProyectoInversionDTO> proyecto = sessionFacadeBP.obtenerTodosBpProyectoInversionPorCodigoEntidadYCodigo(infoAux.getCodigoDistrital(), infoAux.getCodigoProyecto());

                if (proyecto != null && !proyecto.isEmpty()) {
                    infoAux.setNombreProyecto(proyecto.get(proyecto.size() - 1).getNombreProyecto());
                }

                if (infoAux.getCodigoN3() != null) {
                    PddNivelAtributoDTO nivel3;
                    PddNivelAtributoDTO nivel2;
                    PddNivelAtributoDTO nivel1;

                    //AJUSTE REALIZADO POR RCOSTA - Ctl. 20601
                    PddNivelAtributoDTO nivelAux = sessionFacadeIP.consultarPddNivelAtributoPorId(infoAux.getCodigoN3());
                    if (nivelAux.getCodigoPddNivel() == 3) {
                        nivel3 = sessionFacadeIP.consultarPddNivelAtributoPorId(infoAux.getCodigoN3());
                        nivel2 = sessionFacadeIP.consultarPddNivelAtributoPorId(nivel3.getIdAtributoPadre());
                        nivel1 = sessionFacadeIP.consultarPddNivelAtributoPorId(nivel2.getIdAtributoPadre());
                    } else if (nivelAux.getCodigoPddNivel() == 2) {
                        nivel2 = sessionFacadeIP.consultarPddNivelAtributoPorId(infoAux.getCodigoN3());
                        nivel1 = sessionFacadeIP.consultarPddNivelAtributoPorId(nivel2.getIdAtributoPadre());

                        nivel3 = new PddNivelAtributoDTO();
                        nivel3.setCodigoPddNivel(0L);
                    } else {
                        nivel1 = sessionFacadeIP.consultarPddNivelAtributoPorId(infoAux.getCodigoN3());

                        nivel2 = new PddNivelAtributoDTO();
                        nivel2.setCodigoPddNivel(0L);

                        nivel3 = new PddNivelAtributoDTO();
                        nivel3.setCodigoPddNivel(0L);
                    }
                    infoAux.setCodigoN1Aux(completarCantidadCaracteresConCero(nivel1.getNumero(), 2));
                    infoAux.setIdCodigoN1Aux(nivel1.getIdAtributo());

                    infoAux.setCodigoN2Aux(completarCantidadCaracteresConCero(nivel2.getNumero(), 2));
                    infoAux.setIdCodigoN2Aux(nivel2.getIdAtributo());

                    infoAux.setCodigoN3Aux(completarCantidadCaracteresConCero(nivel3.getNumero(), 4));
                    infoAux.setIdCodigoN3Aux(nivel3.getIdAtributo());
                }

                apropiacionDefinitivaStringSumatoria = apropiacionDefinitivaStringSumatoria.add(infoAux.getApropiacionDefinitiva() != null ? infoAux.getApropiacionDefinitiva() : new BigDecimal(0));
                ejecucionVigenciaStringSumatoria = ejecucionVigenciaStringSumatoria.add(infoAux.getEjecucionVigencia() != null ? infoAux.getEjecucionVigencia() : new BigDecimal(0));
                girosVigenciaStringSumatoria = girosVigenciaStringSumatoria.add(infoAux.getGirosVigencia() != null ? infoAux.getGirosVigencia() : new BigDecimal(0));
                recursosSuspendidosStringSumatoria = recursosSuspendidosStringSumatoria.add(infoAux.getRecursosSuspendidos() != null ? infoAux.getRecursosSuspendidos() : new BigDecimal(0));
                constitucionReservaStringSumatoria = constitucionReservaStringSumatoria.add(infoAux.getConstitucionReserva() != null ? infoAux.getConstitucionReserva() : new BigDecimal(0));
                apropiacionReservaStringSumatoria = apropiacionReservaStringSumatoria.add(infoAux.getApropiacionReserva() != null ? infoAux.getApropiacionReserva() : new BigDecimal(0));
                ejecucionGiroReservasStringSumatoria = ejecucionGiroReservasStringSumatoria.add(infoAux.getEjecucionGiroReservas() != null ? infoAux.getEjecucionGiroReservas() : new BigDecimal(0));
            }

            respuesta.setApropiacionDefinitivaStringSumatoria(String.format("$%s", formateador.format(apropiacionDefinitivaStringSumatoria)));
            respuesta.setEjecucionVigenciaStringSumatoria(String.format("$%s", formateador.format(ejecucionVigenciaStringSumatoria)));
            respuesta.setGirosVigenciaStringSumatoria(String.format("$%s", formateador.format(girosVigenciaStringSumatoria)));
            respuesta.setRecursosSuspendidosStringSumatoria(String.format("$%s", formateador.format(recursosSuspendidosStringSumatoria)));
            respuesta.setConstitucionReservaStringSumatoria(String.format("$%s", formateador.format(constitucionReservaStringSumatoria)));
            respuesta.setApropiacionReservaStringSumatoria(String.format("$%s", formateador.format(apropiacionReservaStringSumatoria)));
            respuesta.setEjecucionGiroReservasStringSumatoria(String.format("$%s", formateador.format(ejecucionGiroReservasStringSumatoria)));

            respuesta.setLstObjectsDTO(new ArrayList<>(listaInformacionPresupuestalDTO));
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_TODOS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        } else {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_NO_SE_ENCONTRARON_COINCIDENCIAS, PaqueteMensajeEnum.MENSAJES, null));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        //5 Mayo
        auditoria.crearAuditoria(respuestaOriginal.toString(), "", "CONSULTAR_AFS", "CONSULTAR_INFO_PRESUPUESTAL");
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerInformacionPresupuestalPorPlanDesarrollo(Long id) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<InformacionPresupuestal> lista = informacionPresupuestalServiceRepo
                .obtenerInformacionPresupuestalPorPlanDesarrollo(id);
        List<InformacionPresupuestalDTO> listaRespuesta = informacionPresupuestalMapper
                .informacionPresupuestalEntitiesToDTO(lista);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESARROLLO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerInformacionPresupuestalPorEntidad(Long id) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<InformacionPresupuestal> lista = informacionPresupuestalServiceRepo
                .obtenerInformacionPresupuestalPorEntidad(id);
        List<InformacionPresupuestalDTO> listaRespuesta = informacionPresupuestalMapper
                .informacionPresupuestalEntitiesToDTO(lista);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_ENTIDAD,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPorArchivoInfo(Long id) {
        GenericoDTO respuesta = sessionFacadeAFS.obtenerArchivoInfoPresupuestal(id);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_TODOS_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Funcion que permite completar Cantidad Caracteres Con Cero
     * @param numero Long que contiene el numero a completar
     * @param cantidadCaracteres int que contiene la cantidad de ceros a agregar
     * @return String que contiene el numero modificado
     */
    private String completarCantidadCaracteresConCero(Long numero, int cantidadCaracteres) {
        String numeroString = String.valueOf(numero);
        StringBuilder numeroStringAux = new StringBuilder();

        if (numeroString.length() < cantidadCaracteres) {
            for (int i = 0; i < cantidadCaracteres - numeroString.length(); i++) {
                numeroStringAux.append("0");
            }
        }

        return String.format("%s%s", numeroStringAux.toString(), numeroString);

    }
}
