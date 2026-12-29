package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPot;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Entidad Pot de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 02/07/2020
 */
public interface IPddMpEntidadPotServiceRepo extends IOperacionesBasicasFacade<PddMpEntidadPot, Long> {

    /**
     * Metodo que permite consultar Todos los Pdd Mp Entidad Pot Por Id Mp Entidad
     * @param idMpEntidad Long para filtrar la consulta
     * @return lista con todos los pdd mp entidad pot filtrados
     */
    List<PddMpEntidadPot> consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad);

    /**
     * Metodo que permite obtener Entidad Por Id Mp Entidad Y Id Obra Proy Pot
     * @param idMpEntidad   Long que contiene el id para filtrar la consulta
     * @param idObraProyPot Long que represnta el identifica de la PotObra para filtrar la consulta
     * @return objeto de tipo PddMpEntidadPotAnualiza que contiene la entidad filtrada
     */
    PddMpEntidadPot obtenerEntidadPorIdMpEntidadYIdObraProyPot(Long idMpEntidad, Long idObraProyPot);

    /**
     * Metodo que permite obtener Pdd Mp Entidad Por Obra Pot
     * @param idObraProyPot Long que represnta el identifica de la PotObra para filtrar la consulta
     * @return Lista que contiene los Pdd Mp Entidad filtrados
     */
    List<PddMpEntidadPot> obtenerPddMpEntidadPorObraPot(Long idObraProyPot);

    /**
     * Este metodo permite obtener todos los mpEntidadPot por idPdd
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return lista que contiene todos los pdd mp entidad filtrados
     */
    List<PddMpEntidadPot> obtenerTodosPddMpEntidadPotPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
}
