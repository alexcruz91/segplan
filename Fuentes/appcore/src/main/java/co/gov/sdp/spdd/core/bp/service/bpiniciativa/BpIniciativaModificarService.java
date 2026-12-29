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
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBpIniciativaModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Servicio que contiene los metodos para modificar las iniciativas
 *
 * @author Pedro Pabon
 * @version 1.0 08/08/2022
 */
@Service
public class BpIniciativaModificarService implements IBpIniciativaModificarService {

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> listaEntidad;

    @Override
    @Transactional
    public BpIniciativaCiudadanaDTO modificarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        final BpIniciativaCiudadanaDTO respuesta = sessionFacadeBP
                .consultarBpIniciativaCiudadanaPorId(peticion.getIdIniciativa());

        if (respuesta != null) {
            final BpIniciativaCiudadanaDTO peticionOriginal = sessionFacadeBP
                    .consultarBpIniciativaCiudadanaPorId(peticion.getIdIniciativa());

            if (peticion.getIdLcLineaInv() != null) {
                LineaDeInversionDTO lineaDeInversionDTOMod = sessionFacadeAFS.consultarLineaDeInversionPorId(peticion.getIdLcLineaInv());
                respuesta.setIdLcLineaInv(peticion.getIdLcLineaInv());
                respuesta.setNombreLineaInversion(lineaDeInversionDTOMod.getDescripcion());
                respuesta.setNombreSector(lineaDeInversionDTOMod.getNombreSector());
                respuesta.setConceptoLineaInversion(lineaDeInversionDTOMod.getConcepto());
            }

            ArgumentoListaSimpleDTO origenMod = sessionFacadeAFS.consultarArgumentoListaSimplePorId(respuesta.getIdLsOrigen());
            respuesta.setNombreOrigen(origenMod.getResultado());

            sessionFacadeBP.guardarIniciativaCiudadana(peticion);
            sessionFacadeBP.eliminarGruposEtarios(peticion.getIdIniciativa());
            sessionFacadeBP.eliminarUbicaciones(peticion.getIdIniciativa());
            sessionFacadeBP.eliminarTodasCondicionIniciativa(peticion.getIdIniciativa());
            String[] split = peticion.getGruposEtarios().split(";");
            List<String> gruposEtarios = Arrays.asList(split);
            AtomicReference<String> idsGruposEtarios = new AtomicReference<>("");
            AtomicReference<String> nombresGruposEtarios = new AtomicReference<>("");
            gruposEtarios.forEach(g -> {
                if (!g.equals("")) {
                    BpIniciativaEtarioDTO etarios = new BpIniciativaEtarioDTO();
                    etarios.setIdLsEtario(Long.parseLong(g));
                    etarios.setIdIniciativa(respuesta.getIdIniciativa());
                    try {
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
            TypeReference<List<TerritorializacionDTO>> type = new TypeReference<List<TerritorializacionDTO>>() {
            };

            ReglaNegocioLsDTO reglaLsLocalidad = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(String.format("%s%s", NHSPDDConstantes.PREFIJO_REGLA_LS_LOCALIDADES, peticion.getCodigoEntidad()));

            GenericoDTO generico = sessionFacadeAFS.obtenerTerritoriosPorIdLocalidad(reglaLsLocalidad.getValor());

            List<TerritorializacionDTO> lista = mapper.convertValue(generico.getLstObjectsDTO(), type);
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
                    TerritorializacionDTO territorializacionDTO = new TerritorializacionDTO(
                            lista.get(0).getIdLsLocalidad(), peticion.getIdLsBarrio(), peticion.getIdLsUpz(),
                            peticion.getIdLsUpr(), peticion.getIdLsVereda());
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
                    TerritorializacionDTO territorializacionDTO = new TerritorializacionDTO(
                            lista.get(0).getIdLsLocalidad(), peticion.getIdLsBarrio(), peticion.getIdLsUpz(),
                            peticion.getIdLsUpr(), peticion.getIdLsVereda());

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
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BP_INCIATIVA_CIUDADANA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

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

            EntidadDTO entidadLocalidad = sessionFacadeAFS.consultarEntidad(respuesta.getCodigoEntidad());
            respuesta.setLocalidad(entidadLocalidad.getNombreEntidad());

            BpIniciativaCiudadanaDTO modificada = sessionFacadeBP.consultarBpIniciativaCiudadanaPorId(respuesta.getIdIniciativa());

            //Ya LC
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificada),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                    NHSPDDConstantes.EVENTO_MODIFICAR_INICIATIVA_CIUDADANA);

        } else {
            BpIniciativaCiudadanaDTO respuestaAux = new BpIniciativaCiudadanaDTO();
            respuestaAux.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuestaAux.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuestaAux;
        }
        return respuesta;
    }

    /**
     * Metodo que setea los valores de las listas para auditoría
     *
     * @param peticion DTO a setear
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarListasEnIniciativaDTO(final BpIniciativaCiudadanaDTO peticion) throws SpddExceptions {
        List<BpIniciativaEtarioDTO> gruposEtarios = sessionFacadeBP.consultarGruposEtariosPorIniciativa(peticion.getIdIniciativa());
        if (gruposEtarios != null) {
            gruposEtarios.forEach(grupo -> {
                if (peticion.getGruposEtarios() == null) {
                    peticion.setNombreGruposEtarios(grupo.getNombreEtario());
                    peticion.setGruposEtarios("" + grupo.getIdLsEtario());
                } else {
                    peticion.setNombreGruposEtarios(peticion.getNombreGruposEtarios() + "," + grupo.getNombreEtario());
                    peticion.setGruposEtarios(peticion.getGruposEtarios() + "," + grupo.getIdLsEtario());
                }
            });
        }
        List<BpIniciativaCondicionDTO> condicionesPoblacionales = sessionFacadeBP.obtenerCondicionesPorIniciativa(peticion.getIdIniciativa());
        if (condicionesPoblacionales != null) {
            condicionesPoblacionales.forEach(condicion -> {
                if (peticion.getCondicionPoblacional() == null) {
                    peticion.setCodicionesPoblacionales("" + condicion.getIdLsCondicion());
                    peticion.setCondicionPoblacional(condicion.getNombreCondicion());
                } else {
                    peticion.setCodicionesPoblacionales(peticion.getCodicionesPoblacionales() + "," + condicion.getIdLsCondicion());
                    peticion.setCondicionPoblacional(peticion.getCondicionPoblacional() + "," + condicion.getNombreCondicion());
                }
            });
        }
        List<BpIniciativaUbicacionDTO> ubicaciones = sessionFacadeBP.consultarUbicacionesGruposEtariosPorIniciativa(peticion.getIdIniciativa());
        if (ubicaciones != null) {
            ubicaciones.forEach(ubicacion -> {
                if (peticion.getIdLsUpr() == null || peticion.getIdLsUpr() < 0L) {
                    peticion.setIdLsUpr(ubicacion.getIdLsUpr());
                }
                if (peticion.getIdLsUpz() == null || peticion.getIdLsUpz() < 0L) {
                    peticion.setIdLsUpz(ubicacion.getIdLsUpz());
                }
                if (peticion.getIdLsBarrio() == null || peticion.getIdLsBarrio() < 0L) {
                    peticion.setIdLsBarrio(ubicacion.getIdLsBarrio());
                }
                if (peticion.getIdLsVereda() == null || peticion.getIdLsVereda() < 0L) {
                    peticion.setIdLsVereda(ubicacion.getIdLsVereda());
                }
                if (peticion.getNombreBarrio() == null || peticion.getNombreBarrio().equals("NA")) {
                    peticion.setNombreBarrio(ubicacion.getNombreBarrio());
                }
                if (peticion.getNombreVereda() == null || peticion.getNombreVereda().equals("NA")) {
                    peticion.setNombreVereda(ubicacion.getNombreVereda());
                }
                if (peticion.getNombreUpz() == null || peticion.getNombreUpz().equals("NA")) {
                    peticion.setNombreUpz(ubicacion.getNombreUpz());
                }
                if (peticion.getNombreUpr() == null || peticion.getNombreUpr().equals("NA")) {
                    peticion.setNombreUpr(ubicacion.getNombreUpr());
                }
            });
        }
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = listaEntidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                        + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        peticion.setLocalidad(entidades.getObjetos().get(0).getNombre());

        peticion.setNombrePoblaciones(peticion.getCodicionesPoblacionales());
    }

}
