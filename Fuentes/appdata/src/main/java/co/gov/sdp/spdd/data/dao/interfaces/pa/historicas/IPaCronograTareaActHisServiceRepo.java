package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Cronogra Tarea Act His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaCronograTareaActHisServiceRepo extends IOperacionesBasicasFacade<PaCronograTareaActHis, Long>, Serializable {

    /**
     * Metodo para consultar las actividades relacionadas a un cronograma tarea
     * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronograTareaActHis que contiene la informacion filtrada
     */
    List<PaCronograTareaActHis> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior);
}
