package co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para registrar la planificacion de alertas IAFS
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
public interface IAFSPlanificaAlertaRegistrarService {

    /**
     * Guardar entidad a plan validacion
     *
     * @param peticion DTO con datos a guardar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPlanValidacionDTO guardarEntidadPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * guardar plan apertura
     *
     * @param paAfsPlanAperturaDTO DTO con datos a guardar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPlanAperturaDTO guardarPlanApertura(PaAfsPlanAperturaDTO paAfsPlanAperturaDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * modificar plan apertura
     *
     * @param paAfsPlanAperturaDTO DTO con datos a guardar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPlanAperturaDTO modificarPlanApertura(PaAfsPlanAperturaDTO paAfsPlanAperturaDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * registrar planificacion
     *
     * @param peticion DTO con datos a guardar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPlanificacionDTO registrarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * actualizar planificacion
     *
     * @param peticion DTO con datos a guardar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPlanificacionDTO actualizarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo general para la exportación de reportes
     *
     * @param parametros parametros necesarios para la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general segplan
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPlanificacionDTO obtenerUltimaPlanificacionPorFiltros(PaAfsPlanificacionDTO parametros)
            throws SpddExceptions, JsonProcessingException;
}
