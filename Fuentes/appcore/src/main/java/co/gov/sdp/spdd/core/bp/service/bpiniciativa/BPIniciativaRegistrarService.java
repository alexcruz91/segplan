package co.gov.sdp.spdd.core.bp.service.bpiniciativa;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCondicionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaEtarioDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaUbicacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Servicio que contiene los metodos para registrar las iniciativas
 *
 * @author Pedro Pabon
 * @version 1.0 08/08/2022
 */
@Service
public class BPIniciativaRegistrarService implements IBPIniciativaRegistrarService {

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIp;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> listaEntidad;

    @Override
    public BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddDTO pddVigente = sessionFacadeIp.consultarPddVigente();
        ConsecutivoDTO consecutivo = sessionFacadeAFS.obtenerConsecutivosPorPlanYEntidad(
                pddVigente.getIdPlanDesarrollo(), peticion.getCodigoEntidad(), "Iniciativa Ciudadana");
        peticion.setCodigoIn(consecutivo.getSecuencia());
        consecutivo.setSecuencia(peticion.getCodigoIn() + 1);
        sessionFacadeAFS.guardarConsecutivo(consecutivo);
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
        peticion.setFechaCodigo(date.format(new Date()));
        BpIniciativaCiudadanaDTO respuesta = sessionFacadeBP.guardarIniciativaCiudadana(peticion);
        String[] split = peticion.getGruposEtarios().split(";");
        List<String> gruposEtarios = Arrays.asList(split);
        AtomicReference<String> idsGruposEtarios = new AtomicReference<>("");
        AtomicReference<String> nombresGruposEtarios = new AtomicReference<>("");
        gruposEtarios.forEach(g -> {
            if (!g.equals("")) {
                try {
                    BpIniciativaEtarioDTO etarios = new BpIniciativaEtarioDTO();
                    etarios.setIdLsEtario(Long.parseLong(g));
                    etarios.setIdIniciativa(respuesta.getIdIniciativa());
                    sessionFacadeBP.guardarGruposEtarios(etarios);
                    ArgumentoListaSimpleDTO grupo = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(g));
                    if (idsGruposEtarios.get().isEmpty()) {
                        idsGruposEtarios.set(g);
                        nombresGruposEtarios.set(grupo.getResultado());
                    } else {
                        idsGruposEtarios.updateAndGet(v -> v + "," + g);
                        nombresGruposEtarios.updateAndGet(v -> v + "," + grupo.getResultado());
                    }
                } catch (SpddExceptions e) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                }
            }
        });
        String[] splitCondiciones = peticion.getCodicionesPoblacionales().split(";");
        List<String> condicionesPoblacionales = Arrays.asList(splitCondiciones);
        AtomicReference<String> nombresCondicionesPoblacionales = new AtomicReference<>("");
        condicionesPoblacionales.forEach(c -> {
            if (!c.equals("")) {
                BpIniciativaCondicionDTO condicion = new BpIniciativaCondicionDTO();
                condicion.setIdLsCondicion(Long.parseLong(c));
                condicion.setIdIniciativa(respuesta.getIdIniciativa());
                try {
                    sessionFacadeBP.guardarIniciativaCondicion(condicion);
                    ArgumentoListaSimpleDTO condicionDTO = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(c));
                    if (nombresCondicionesPoblacionales.get().isEmpty()) {
                        nombresCondicionesPoblacionales.set(condicionDTO.getResultado());
                    } else {
                        nombresCondicionesPoblacionales.updateAndGet(v -> v + "," + condicionDTO.getResultado());
                    }
                } catch (SpddExceptions e) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                }
            }
        });

        ReglaNegocioLsDTO reglaLsLocalidad = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(String.format("%s%s", NHSPDDConstantes.PREFIJO_REGLA_LS_LOCALIDADES, peticion.getCodigoEntidad()));

        TypeReference<List<TerritorializacionDTO>> type = new TypeReference<List<TerritorializacionDTO>>() {
        };

        List<TerritorializacionDTO> lista = mapper.convertValue(
                sessionFacadeAFS.obtenerTerritoriosPorIdLocalidad(reglaLsLocalidad.getValor()).getLstObjectsDTO(),
                type);

        AtomicReference<String> nombreBarrio = new AtomicReference<>("");
        AtomicReference<String> nombreVereda = new AtomicReference<>("");
        AtomicReference<Long> idBarrio = new AtomicReference<>();
        AtomicReference<Long> idVereda = new AtomicReference<>();
        AtomicReference<Long> idLcTerritorializacion = new AtomicReference<>();
        AtomicReference<Long> idLcTerritorializacionUpr = new AtomicReference<>();
        AtomicReference<Long> idLsUpz = new AtomicReference<>();
        AtomicReference<Long> idLsUpr = new AtomicReference<>();
        AtomicReference<String> nombreUpz = new AtomicReference<>();
        AtomicReference<String> nombreUpr = new AtomicReference<>();
        if (peticion.getIdLsUpr() != null) {
            if (peticion.getIdLsUpr() == -2) {
                List<TerritorializacionDTO> upr = lista.stream().filter(x -> x.getIdLsUpr() != -1)
                        .collect(Collectors.toList());
                upr.forEach(up -> {
                    if (up.getIdTerritorializacion() != null) {
                        BpIniciativaUbicacionDTO ubicacion = new BpIniciativaUbicacionDTO();
                        ubicacion.setIdIniciativa(respuesta.getIdIniciativa());
                        ubicacion.setIdTerritorializacion(up.getIdTerritorializacion());
                        try {
                            sessionFacadeBP.guardarUbicacionIniciativaCiudadana(ubicacion);
                            ArgumentoListaSimpleDTO barrio = sessionFacadeAFS.consultarArgumentoListaSimplePorId(up.getIdLsVereda());
                            nombreVereda.set(barrio.getResultado());
                            idVereda.set(up.getIdLsVereda());
                            idLcTerritorializacionUpr.set(up.getIdTerritorializacion());
                            idLsUpr.set(up.getIdLsUpr());
                            ArgumentoListaSimpleDTO nombreUpLs = sessionFacadeAFS.consultarArgumentoListaSimplePorId(up.getIdLsUpr());
                            nombreUpr.set(nombreUpLs.getResultado());
                        } catch (SpddExceptions e) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        }

                    }
                });
            } else {
                BpIniciativaUbicacionDTO ubicacion = new BpIniciativaUbicacionDTO();
                TerritorializacionDTO territorializacionDTO = new TerritorializacionDTO(lista.get(0).getIdLsLocalidad(),
                        peticion.getIdLsBarrio(), peticion.getIdLsUpz(), peticion.getIdLsUpr(),
                        peticion.getIdLsVereda());
                TerritorializacionDTO aux = sessionFacadeAFS
                        .consultarTerritorializacionPorLsVeredaYLsUpr(territorializacionDTO);
                ubicacion.setIdTerritorializacion(aux.getIdTerritorializacion());
                ubicacion.setIdIniciativa(respuesta.getIdIniciativa());
                ArgumentoListaSimpleDTO barrio = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsVereda());
                nombreVereda.set(barrio.getResultado());
                idVereda.set(peticion.getIdLsVereda());
                idLcTerritorializacionUpr.set(aux.getIdTerritorializacion());
                idLsUpr.set(aux.getIdLsUpr());
                ArgumentoListaSimpleDTO nombreUpLs = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsUpr());
                nombreUpr.set(nombreUpLs.getResultado());
                sessionFacadeBP.guardarUbicacionIniciativaCiudadana(ubicacion);
            }
        }
        if (peticion.getIdLsUpz() != null) {
            if (peticion.getIdLsUpz() == -2) {
                List<TerritorializacionDTO> upz = lista.stream().filter(x -> x.getIdLsUpz() != -1)
                        .collect(Collectors.toList());
                upz.forEach(up -> {
                    if (up.getIdTerritorializacion() != null) {
                        BpIniciativaUbicacionDTO ubicacion = new BpIniciativaUbicacionDTO();
                        ubicacion.setIdIniciativa(respuesta.getIdIniciativa());
                        ubicacion.setIdTerritorializacion(up.getIdTerritorializacion());
                        try {
                            sessionFacadeBP.guardarUbicacionIniciativaCiudadana(ubicacion);
                            ArgumentoListaSimpleDTO barrio = sessionFacadeAFS.consultarArgumentoListaSimplePorId(up.getIdLsBarrio());
                            nombreBarrio.set(barrio.getResultado());
                            idBarrio.set(up.getIdLsBarrio());
                            idLcTerritorializacion.set(up.getIdTerritorializacion());
                            idLsUpz.set(up.getIdLsUpz());
                            ArgumentoListaSimpleDTO nombreUpzs = sessionFacadeAFS.consultarArgumentoListaSimplePorId(up.getIdLsUpz());
                            nombreUpr.set(nombreUpzs.getResultado());
                        } catch (SpddExceptions e) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        }
                    }
                });
            } else {
                BpIniciativaUbicacionDTO ubicacion = new BpIniciativaUbicacionDTO();
                TerritorializacionDTO territorializacionDTO = new TerritorializacionDTO(lista.get(0).getIdLsLocalidad(),
                        peticion.getIdLsBarrio(), peticion.getIdLsUpz(), peticion.getIdLsUpr(),
                        peticion.getIdLsVereda());

                TerritorializacionDTO aux = sessionFacadeAFS
                        .consultarTerritorializacionPorLsBarrioYLsUpzYLsLocalidad(territorializacionDTO);
                ubicacion.setIdTerritorializacion(aux.getIdTerritorializacion());
                ubicacion.setIdIniciativa(respuesta.getIdIniciativa());

                ArgumentoListaSimpleDTO barrio = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsBarrio());
                nombreBarrio.set(barrio.getResultado());
                idBarrio.set(peticion.getIdLsBarrio());
                idLcTerritorializacion.set(aux.getIdTerritorializacion());
                idLsUpz.set(aux.getIdLsUpz());

                ArgumentoListaSimpleDTO nombreUpzs = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsUpz());
                nombreUpz.set(nombreUpzs.getResultado());

                sessionFacadeBP.guardarUbicacionIniciativaCiudadana(ubicacion);
            }
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BP_ASIGNAR_INICIATIVA_CIUDADANA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()) + " " + respuesta.getCodigoIn() + " "
                        + "para la iniciativa ciudadana");

        respuesta.setGruposEtarios(idsGruposEtarios.get());
        respuesta.setNombreGruposEtarios(nombresGruposEtarios.get());
        respuesta.setIdLsBarrio(idBarrio.get());
        respuesta.setNombreBarrio(nombreBarrio.get());
        respuesta.setIdLcTerritorializacionUpz(idLcTerritorializacion.get());
        respuesta.setIdLcTerritorializacionUpr(idLcTerritorializacion.get());
        respuesta.setIdLsUpr(idLsUpr.get());
        respuesta.setIdLsUpz(idLsUpz.get());
        respuesta.setNombreUpr(nombreUpr.get());
        respuesta.setNombreUpz(nombreUpz.get());
        respuesta.setIdLsLocalidad(peticion.getIdLsLocalidad());
        respuesta.setIdLsVereda(idVereda.get());
        respuesta.setNombreVereda(nombreVereda.get());
        respuesta.setCodicionesPoblacionales(peticion.getCodicionesPoblacionales());
        respuesta.setNombrePoblaciones(nombresCondicionesPoblacionales.get());
        respuesta.setCondicionPoblacional(respuesta.getNombrePoblaciones());

        RespuestaApiDTO<EntidadSeguridadDTO> entidades = listaEntidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                        + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        peticion.setLocalidad(entidades.getObjetos().get(0).getNombre());

        if (peticion.getIdLcLineaInv() != null) {
            LineaDeInversionDTO lineaDeInversionDTO = sessionFacadeAFS.consultarLineaDeInversionPorId(peticion.getIdLcLineaInv());
            respuesta.setIdLcLineaInv(peticion.getIdLcLineaInv());
            respuesta.setNombreLineaInversion(lineaDeInversionDTO.getDescripcion());
            respuesta.setNombreSector(lineaDeInversionDTO.getNombreSector());
            respuesta.setConceptoLineaInversion(lineaDeInversionDTO.getConcepto());
        }

        ArgumentoListaSimpleDTO origenMod = sessionFacadeAFS.consultarArgumentoListaSimplePorId(respuesta.getIdLsOrigen());
        respuesta.setNombreOrigen(origenMod.getResultado());

        ArgumentoListaSimpleDTO estadoIniciativa = sessionFacadeAFS.consultarArgumentoListaSimplePorId(respuesta.getIdLsEstadoInicia());
        respuesta.setNombreEstado(estadoIniciativa.getResultado());

        BpIniciativaCiudadanaDTO creada = sessionFacadeBP
                .consultarBpIniciativaCiudadanaPorId(respuesta.getIdIniciativa());

        //Ya LC
        auditoria.crearAuditoria(creada.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_BP,
                NHSPDDConstantes.EVENTO_CREAR_INICIATIVA_CIUDADANA);

        return respuesta;
    }
}
