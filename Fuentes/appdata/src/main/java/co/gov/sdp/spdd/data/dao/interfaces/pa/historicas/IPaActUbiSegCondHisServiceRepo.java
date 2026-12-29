package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegCondHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Seg Cond His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiSegCondHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegCondHis, Long>, Serializable {


    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Cond Por Id Seg Pob His
     * @param idSegPob                 Long que contiene el id SegPob para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPobHis(Long idSegPob, Long idPlanValidacionAnterior);

}
