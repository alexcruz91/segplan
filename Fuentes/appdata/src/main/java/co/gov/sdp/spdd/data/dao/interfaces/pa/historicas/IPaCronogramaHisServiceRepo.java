package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Cronograma His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaCronogramaHisServiceRepo extends IOperacionesBasicasFacade<PaCronogramaHis, Long>, Serializable {

    /**
     * Metodo que permite Consultar Cronograma Por Proyecto Inversion His
     * @param idProyectoInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     * @param vigencia            Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaCronogramaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronogramaHis ConsultarCronogramaPorProyectoInversionHis(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite buscar por vigencia
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaCronogramaHis que contiene la informacion filtrada
     */
    List<PaCronogramaHis> findByVigenciaHis(Long vigencia);

}
