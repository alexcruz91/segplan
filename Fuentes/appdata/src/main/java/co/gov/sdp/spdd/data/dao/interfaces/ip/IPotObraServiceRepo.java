package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PotObra;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pot Obra que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IPotObraServiceRepo extends IOperacionesBasicasFacade<PotObra, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PotObra correspondientes a un nivel pot
     *
     * @param idNivelPot Long que representa el identificador del NivelPot por el cual se quiere filtrar
     * @param paginador  objeto de tipo Pageable que contiene la informacion para paginar
     * @return una objeto de tipo Page de PotObra con la informacion correspondiente
     */
    Page<PotObra> obtenerTodosPaginadoPorIdNivelPot(Long idNivelPot, Pageable paginador);

    /**
     * Metodo que permite obtener un PotObra por medio de su codigo y id nivel
     *
     * @param codigo     Long que reprsenta el codigo pro el cual se va a buscar
     * @param idNivelPot Long que representa el identificador del nivel por el cual se va a buscar
     * @return un objeto de tipo PotObra con la informacion correspondiente.
     */
    PotObra obtenerPorCodigoYIdNivelPot(Long codigo, Long idNivelPot);

    /**
     * Metodo que permite obtener Pot Obra Por Pot
     *
     * @param pot      Long que contiene el pot para filtrar la consulta
     * @param pageable objeto de tipo Pageable que contiene informacion para filtrar la consulta
     * @return un Page de tipo PotObra que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    Page<PotObra> obtenerPotObraPorPot(Long pot, Pageable pageable) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente
     *
     * @return una lista de PotObra con la informacion correspondiente
     */
    List<PotObra> obtenerTodosDeUltimoNivelDePotVigente();

    /**
     * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente por entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de PotObra con la informacion correspondiente
     */
    List<PotObra> obtenerTodosDeUltimoNivelDePotVigentePorCodigoEntidad(String codigoEntidad);

    /**
     * Consulta el siguiente consecutivo de la obra pot teniendo en cuenta todas las obras/proyecto del POT
     *
     * @param idPotNivel ID nivel pot a filtrar
     * @return resultado obtenido
     */
    Long consultarSiguienteConsecutivoPotObra(Long idPotNivel);
}
