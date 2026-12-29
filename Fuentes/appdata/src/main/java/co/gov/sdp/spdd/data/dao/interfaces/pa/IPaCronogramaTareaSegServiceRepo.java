package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Cronograma Tarea Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 05/11/2021
 */
public interface IPaCronogramaTareaSegServiceRepo
        extends IOperacionesBasicasFacade<PaCronogramaTareaSeg, Long>, Serializable {
    /**
     * Metodo que obtiene el max(version)
     * @param idTarea Long que representa el ID tarea a buscar
     * @return Long con el maximo obtenido
     */
    Long obtenerMaxVersionPorIdTarea(Long idTarea);

    /**
     * Metodo que obtiene el max(version) de PA_CRONOGRAMA_SEG
     * @param idPaCronograma Long que representa el ID cronograma a buscar
     * @return Long con el maximo obtenido
     */
    Long obtenerMaxVersionCronogramaPorIdCronograma(Long idPaCronograma);
}
