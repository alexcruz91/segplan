package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCronograma;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Cronograma que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 02/12/2020
 */
public interface IPaCronogramaServiceRepo extends IOperacionesBasicasFacade<PaCronograma, Long>, Serializable {

    /**
     * Metodo que permite Consultar Cronograma Por Proyecto Inversion
     * @param idProyectoInversion Long que representa el ID proyecto inversion a consultar los cronogramas
     * @param vigencia            Long que representa la Vigencia a consultar para la ejecución y la programación del cronograma
     * @return un objeto de tipo PaCronograma que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronograma ConsultarCronogramaPorProyectoInversion(Long idProyectoInversion, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite buscar por vigencia
     * @param vigencia Long que representa la Vigencia a consultar para la ejecución y la programación del cronograma
     * @return una lista de tipo PaCronograma que contiene la informacion filtrada
     */
    List<PaCronograma> findByVigencia(Long vigencia);

    /**
     * Motodo que realiza el traspaso de la informacion de lo ejecutado de un cronograma a lo programado
     * @param idProyectoInversion Long que representa el ID proyecto inversion a consultar los cronogramas
     * @param vigencia            Long que representa la Vigencia a consultar para la ejecución y la programacion del cronograma
     * @param idValidacion        Long que representa la Planificacion para extraer los meses que se van a utilizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarSeguimientoCronograma(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions;
}
