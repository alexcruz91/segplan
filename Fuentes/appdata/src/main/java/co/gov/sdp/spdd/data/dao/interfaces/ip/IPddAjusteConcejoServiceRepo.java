package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddAjusteConcejo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Ajuste Consejo de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 06/07/2020
 */
public interface IPddAjusteConcejoServiceRepo extends IOperacionesBasicasFacade<PddAjusteConcejo, Long> {

    /**
     * Metodo que permite obtener Todos Pdd Ajuste Concejo Por Id Pdd
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return lista que contiene todos los ajustes de pdd filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddAjusteConcejo> obtenerTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;


    /**
     * Metodo que permite filtrar Por Campo
     * @param pddAjusteConcejoDTO objeto de tipo PddAjusteConcejoDTO con los datos necesarios para el filtro
     * @param inicio              long que indica la pagina
     * @param limite              Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddAjusteConcejoDTO pddAjusteConcejoDTO, Long inicio, Integer limite) throws SpddExceptions;

}
