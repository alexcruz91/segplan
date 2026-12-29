package co.gov.sdp.spdd.core.bp.service.bpiniciativa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Servicio que contiene los metodos para consultar las iniciativas
 *
 * @author Pedro Pabon
 * @version 1.0 08/08/2022
 */
@Service
public class BPIniciativaConsultarService implements IBPIniciativaConsultarService {

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public GenericoDTO obtenerTodasLaIniciativasCiudadanas(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions, ParseException {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosIniciativaDeTablaOriginalPorFiltro(peticion);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        TypeReference<List<BpIniciativaCiudadanaDTO>> typeBpIniciativaCiudadanaDTO = new TypeReference<List<BpIniciativaCiudadanaDTO>>() {
        };
        List<BpIniciativaCiudadanaDTO> listaBpIniciativaCiudadanaDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeBpIniciativaCiudadanaDTO);

        TypeReference<List<BpProyInvIniciativaDTO>> typeBpProyInvIniciativaDTO = new TypeReference<List<BpProyInvIniciativaDTO>>() {
        };

        listaBpIniciativaCiudadanaDTO.forEach(bpIniciativaCiudadanaDTOAux -> {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + bpIniciativaCiudadanaDTOAux.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            bpIniciativaCiudadanaDTOAux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

            try {
                GenericoDTO respuestaProyectosInversionDTO = sessionFacadeBP.consultarTodosBpProyInvIniciativaPorIdIniciativa(bpIniciativaCiudadanaDTOAux.getIdIniciativa());

                // Mapa y llave que me permite saber cuales proyecto de inversion ya fueron agregados sin importar la version
                HashMap<String, BpProyectoInversionDTO> proyectosInversionConcatenados = new HashMap<>();
                String llaveProyectoInversion = "";

                StringBuilder codigosPiConcatenados = new StringBuilder("");
                if (!respuestaProyectosInversionDTO.getLstObjectsDTO().isEmpty()) {
                    List<BpProyInvIniciativaDTO> listaBpProyInvIniciativaDTO = objectMapper.convertValue(respuestaProyectosInversionDTO.getLstObjectsDTO(), typeBpProyInvIniciativaDTO);
                    String concatenador = "";
                    for (BpProyInvIniciativaDTO bpProyInvIniciativaDTOAux : listaBpProyInvIniciativaDTO) {

                        BpProyectoInversionDTO bpProyectoInversionDTOAux = sessionFacadeBP.consultarProyInvPorId(bpProyInvIniciativaDTOAux.getIdProyInversion());

                        if (bpProyectoInversionDTOAux.getCodigoProyecto() != null) {
                            llaveProyectoInversion = String.format("%s_%s_%s", bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanLocal());

                            if (!proyectosInversionConcatenados.containsKey(llaveProyectoInversion)) {
                                codigosPiConcatenados.append(String.format("%s %s", concatenador, bpProyectoInversionDTOAux.getCodigoProyecto()));
                                concatenador = NHSPDDConstantes.CARACTER_COMA;

                                proyectosInversionConcatenados.put(llaveProyectoInversion, bpProyectoInversionDTOAux);
                            }
                        }

                    }
                }

                bpIniciativaCiudadanaDTOAux.setCodigosPiConcatenados(codigosPiConcatenados.toString());

            } catch (SpddExceptions e) {
                e.printStackTrace();
            }
        });

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpIniciativaCiudadanaDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PRESENTACION_INICIATIVA_CIUDADANA,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override

    public BpIniciativaCiudadanaDTO consultaDetallaIniciativaCiudadana(Long idIniciativa) throws SpddExceptions {

        BpIniciativaCiudadanaDTO respuesta = sessionFacadeBP.consultarBpIniciativaCiudadanaPorId(idIniciativa);

        if (respuesta != null && respuesta.getIdIniciativa() != null) {
            List<BpIniciativaEtarioDTO> gruposEtarios = sessionFacadeBP.consultarGruposEtariosPorIniciativa(idIniciativa);
            StringBuilder concat = new StringBuilder();
            StringBuilder nombres = new StringBuilder();
            String split = "";
            String splitComa = "";
            for (BpIniciativaEtarioDTO gruposEtario : gruposEtarios) {

                concat.append(split).append(gruposEtario.getIdLsEtario());
                nombres.append(splitComa).append(gruposEtario.getNombreEtario());
                split = ";";
                splitComa = ",";
            }
            respuesta.setGruposEtarios(concat.toString());
            respuesta.setNombreGruposEtarios(nombres.toString());
            List<BpIniciativaUbicacionDTO> ubicaciones = sessionFacadeBP
                    .consultarUbicacionesGruposEtariosPorIniciativa(idIniciativa);
            List<BpIniciativaUbicacionDTO> upz = new ArrayList<>();
            List<BpIniciativaUbicacionDTO> upr = new ArrayList<>();
            ubicaciones.forEach(u -> {
                if (u.getNombreUpr().equalsIgnoreCase("NA")) {
                    upz.add(u);
                } else {
                    upr.add(u);
                }
            });

            if (upz.size() == 1) {
                respuesta.setIdLcTerritorializacionUpz(upz.get(0).getIdTerritorializacion());
                respuesta.setNombreUpz(upz.get(0).getNombreUpz());
                respuesta.setNombreBarrio(upz.get(0).getNombreBarrio());
                respuesta.setIdLsBarrio(upz.get(0).getIdLsBarrio());
                respuesta.setIdLsUpz(upz.get(0).getIdLsUpz());
            } else if (upz.size() > 1) {
                respuesta.setIdLcTerritorializacionUpz(-2L);
                respuesta.setNombreUpz("Todas las Upz");
            }
            if (upr.size() == 1) {
                respuesta.setIdLcTerritorializacionUpr(upr.get(0).getIdTerritorializacion());
                respuesta.setNombreUpr(upr.get(0).getNombreUpr());
                respuesta.setNombreVereda(upr.get(0).getNombreVereda());
                respuesta.setIdLsVereda(upr.get(0).getIdLsVereda());
                respuesta.setIdLsUpr(upr.get(0).getIdLsUpr());
            } else if (upr.size() > 1) {
                respuesta.setIdLcTerritorializacionUpr(-2L);
                respuesta.setNombreUpr("Todas las Upr");
            }
            List<BpIniciativaCondicionDTO> condicion = sessionFacadeBP.obtenerCondicionesPorIniciativa(idIniciativa);
            concat = new StringBuilder();
            nombres = new StringBuilder();
            split = "";
            splitComa = "";
            for (BpIniciativaCondicionDTO bpIniciativaCondicionDTO : condicion) {

                concat.append(split).append(bpIniciativaCondicionDTO.getIdLsCondicion());
                nombres.append(splitComa).append(bpIniciativaCondicionDTO.getNombreCondicion());
                split = ";";
                splitComa = ",";
            }
            respuesta.setCodicionesPoblacionales(concat.toString());
            respuesta.setNombrePoblaciones(nombres.toString());

            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + respuesta.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        } else {
            respuesta = new BpIniciativaCiudadanaDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvIniciativaPorIdIniciativa(Long idIniciativa) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvIniciativaPorIdIniciativa(idIniciativa);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }


}
