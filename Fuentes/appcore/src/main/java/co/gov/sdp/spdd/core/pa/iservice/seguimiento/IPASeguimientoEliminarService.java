package co.gov.sdp.spdd.core.pa.iservice.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Iterface que contiene la declaracion de metodos de eliminacion de Seguimiento IPA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
public interface IPASeguimientoEliminarService {

    /**
     * Elimina registro de Grupos/situaciones/condiciones/sectores
     *
     * @param idSegCond id del registro a eliminar
     * @return respuesta
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiSegCondDTO eliminarPaActUbiSegCond(Long idSegCond) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo encargado de eliminar el seguimiento de una tarea asociado a las vigencias de la planificación.
     *
     * @param idTarea  ID tarea a consultar
     * @param idValidacionActual Plan validacion a filtrar
     * @return respuesta de la eliminación
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un PaIndSeguimientoDTO por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @return seguimientos actuales
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO eliminarPaIndSegPorId(Long idSegInd) throws SpddExceptions;
}
