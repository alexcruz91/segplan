package co.gov.sdp.spdd.core.bp.service.bpiniciativa;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCondicionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaEtarioDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaUbicacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que contiene los metodos para eliminar las iniciativas
 *
 * @author Pedro Pabon
 * @version 1.0 08/08/2022
 */
@Service
public class BPIniciativaEliminarService implements IBPIniciativaEliminarService {

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> listaEntidad;

    @Override
    public BpIniciativaCiudadanaDTO eliminarIniciativaCiudadana(Long idIniciativa)
            throws SpddExceptions, JsonProcessingException {
        BpIniciativaCiudadanaDTO respuesta = sessionFacadeBP.consultarBpIniciativaCiudadanaPorId(idIniciativa);
        BpIniciativaCiudadanaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            llenarListasEnIniciativaDTO(respuesta);
            sessionFacadeBP.eliminarGruposEtarios(idIniciativa);
            sessionFacadeBP.eliminarUbicaciones(idIniciativa);
            sessionFacadeBP.eliminarTodasCondicionIniciativa(idIniciativa);
            sessionFacadeBP.eliminarIniciativaCiudadana(idIniciativa);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_INICIATIVA_CIUDADANA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));

            respuesta.setNombrePoblaciones(respuesta.getCodicionesPoblacionales());

            //Ya LC
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_BP,
                    NHSPDDConstantes.EVENTO_ELIMINAR_INICIATIVA_CIUDADANA);

        } else {
            respuesta = new BpIniciativaCiudadanaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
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
                if (peticion.getGruposEtarios() != null) {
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
                if (peticion.getCondicionPoblacional() != null) {
                    peticion.setCondicionPoblacional("" + condicion.getIdLsCondicion());
                    peticion.setCodicionesPoblacionales(condicion.getNombreCondicion());
                } else {
                    peticion.setCondicionPoblacional(peticion.getCondicionPoblacional() + "," + condicion.getIdLsCondicion());
                    peticion.setCodicionesPoblacionales(peticion.getCodicionesPoblacionales() + "," + condicion.getNombreCondicion());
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
    }
}
