package co.gov.sdp.spdd.core.pa.service.paubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Ubicacion. Permite que el controlador pueda utilizar los
 * servicios de Eliminar
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class PAUbicacionEliminarService implements IPAUbicacionEliminarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public GenericoDTO eliminarUbicacionDeActividad(Long id) throws SpddExceptions, JsonProcessingException {
        GenericoDTO respuesta = new GenericoDTO();
        PaActUbicacionDTO paActUbicacionDTO = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(id);
        if (paActUbicacionDTO != null && paActUbicacionDTO.getIdPaUbicacion() != null) {
            paActUbicacionDTO = sessionFacadePA.obtenerAsociacionGEOUbicacion(paActUbicacionDTO);
            boolean asociacion = validarAsociacionesUbicacion(paActUbicacionDTO);

            if (asociacion) {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_ELIMINAR_UBICACION_CONTIENE_ASOCICIONES,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }

            eliminarAsociacionesGEO(paActUbicacionDTO);

            sessionFacadePA.eliminarUbicacionDeActividad(id);

            //3 Mayo
            auditoria.crearAuditoria(paActUbicacionDTO.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_UBI_DE_ACTIVIDAD);

            return respuesta;
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTIVIDAD_NO_EXISTENTE_REGISTRO_UBICACION,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }

    }

    /**
     * Funcion que permite validar Asociaciones Ubicacion
     *
     * @param paActUbicacionDTO un objeto de PaActUbicacionDTO con la información necesaria para la validacion
     * @return un boleano que contiene true o false dependiendo la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarAsociacionesUbicacion(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions {
        boolean asociacion = false;
        GenericoDTO genericoDTO = sessionFacadePA.
                consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());

        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty())
            asociacion = true;

        genericoDTO = sessionFacadePA.
                obtenerTodosPaActUbiEquipamentoPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());

        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty())
            asociacion = true;

        List<PaActUbiEtarioDTO> etario = sessionFacadePA.
                obtenerGrupoEtarioPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());

        if (etario != null && !etario.isEmpty())
            asociacion = true;

        genericoDTO = sessionFacadePA.
                obtenerTodosPaActUbiPoliticaPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());

        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty())
            asociacion = true;

        genericoDTO = sessionFacadePA.
                obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(paActUbicacionDTO.getIdPaUbicacion());

        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty())
            asociacion = true;

        genericoDTO = sessionFacadePA.
                consultarTodosPaActUbiTransvPorIdUbicacion(paActUbicacionDTO.getIdPaUbicacion());

        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty())
            asociacion = true;

        return asociacion;
    }

    @Override
    public void eliminarAsociacionesGEO(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions {
        if (paActUbicacionDTO.getGeoPgActTx() != null && !paActUbicacionDTO.getGeoPgActTx().isEmpty()) {
            for (GeoUbicacionPgActTxDTO pgActTemp : paActUbicacionDTO.getGeoPgActTx()) {
                eliminarLocalidadesDepartamentosPg(pgActTemp);
                sessionFacadePA.eliminarGeoUbicacionPgActTx(pgActTemp.getIdUbicPgTx());
            }
        }

        if (paActUbicacionDTO.getGeoPtActTx() != null && !paActUbicacionDTO.getGeoPtActTx().isEmpty()) {
            for (GeoUbicacionPtActTxDTO ptActTemp : paActUbicacionDTO.getGeoPtActTx()) {
                eliminarLocalidadesDepartamentosPt(ptActTemp);
                sessionFacadePA.eliminarGeoUbicacionPtActTx(ptActTemp.getIdUbicPtTx());
            }
        }

        if (paActUbicacionDTO.getGeoPlActTx() != null && !paActUbicacionDTO.getGeoPlActTx().isEmpty()) {
            for (GeoUbicacionPlActTxDTO plActTemp : paActUbicacionDTO.getGeoPlActTx()) {
                eliminarLocalidadesDepartamentosPl(plActTemp);
                sessionFacadePA.eliminarGeoUbicacionPlActTx(plActTemp.getIdUbicPlTx());
            }
        }
    }

    /**
     * Elimina localidades y departmaentos pgActTemp
     *
     * @param pgActTemp objeto de tipo GeoUbicacionPgActTxDTO que contiene el elemento a eliminar
     */
    private void eliminarLocalidadesDepartamentosPg(GeoUbicacionPgActTxDTO pgActTemp) {
        sessionFacadePA.eliminarUbiDetalleDepartamentosPg(pgActTemp.getIdUbicPgTx());
        sessionFacadePA.eliminarUbiDetalleLocalidadesPg(pgActTemp.getIdUbicPgTx());
    }

    /**
     * Elimina localidades y departmaentos ptActTemp
     *
     * @param ptActTemp objeto de tipo GeoUbicacionPgActTxDTO que contiene el elemento a eliminar
     */
    private void eliminarLocalidadesDepartamentosPt(GeoUbicacionPtActTxDTO ptActTemp) {
        sessionFacadePA.eliminarUbiDetalleDepartamentosPt(ptActTemp.getIdUbicPtTx());
        sessionFacadePA.eliminarUbiDetalleLocalidadesPt(ptActTemp.getIdUbicPtTx());
    }

    /**
     * Elimina localidades y departmaentos plActTemp
     *
     * @param plActTemp objeto de tipo GeoUbicacionPgActTxDTO que contiene el elemento a eliminar
     */
    private void eliminarLocalidadesDepartamentosPl(GeoUbicacionPlActTxDTO plActTemp) {
        sessionFacadePA.eliminarUbiDetalleDepartamentosPl(plActTemp.getIdUbicPlTx());
        sessionFacadePA.eliminarUbiDetalleLocalidadesPl(plActTemp.getIdUbicPlTx());
    }
}
