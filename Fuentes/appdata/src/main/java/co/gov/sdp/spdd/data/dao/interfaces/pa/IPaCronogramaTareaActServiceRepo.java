package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Cronograma Tarea Act que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 26/11/2020
 */
public interface IPaCronogramaTareaActServiceRepo
        extends IOperacionesBasicasFacade<PaCronogramaTareaAct, Long>, Serializable {

    /**
     * Metodo para consultar las actividades relacionadas a un cronograma tarea
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaAct que contiene la informacion filtrada
     */
    List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea);
}
