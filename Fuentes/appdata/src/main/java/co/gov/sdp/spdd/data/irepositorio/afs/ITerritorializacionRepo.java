package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.Territorializacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface de repo que esta relacionado a Territorializacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface ITerritorializacionRepo extends CrudRepository<Territorializacion, Long>, Serializable {

    /**
     * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta localidad, barrio, Upz
     *
     * @param idLsBarrio    Long que representa el identificador Ls del barrio
     * @param idLsUpz       Long que representa el identificador Ls de la Upz
     * @param idLsLocalidad Long que representa el identificador Ls de la Localidad
     * @return un objeto de tipo Territorializacion
     */
    @Query("SELECT c FROM Territorializacion c WHERE c.idLsLocalidad.idArgumento= :localidad AND c.idLsBarrio.idArgumento= :barrio AND c.idLsUpz.idArgumento = :upz")
    public Territorializacion findByIdLsBarrioAndIdLsUpzAndIdLsLocalidad(@Param("barrio") Long idLsBarrio,
                                                                         @Param("upz") Long idLsUpz, @Param("localidad") Long idLsLocalidad);

    /**
     * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta vereda, UPL, Localidad
     *
     * @param idLsVereda    Long que representa el identificador Ls de la vereda
     * @param idLsUpr       Long que representa el identificador Ls de la Upr
     * @param idLsLocalidad Long que representa el identificador Ls de la Localidad
     * @return un objeto de tipo Territorializacion - Territorializacion
     */
    @Query("SELECT c FROM Territorializacion c WHERE c.idLsVereda.idArgumento= :vereda AND c.idLsUpr.idArgumento = :upr AND c.idLsLocalidad.idArgumento= :localidad")
    public Territorializacion findByIdLsVeredaAndIdLsUpr(@Param("vereda") Long idLsVereda, @Param("upr") Long idLsUpr,
                                                         @Param("localidad") Long idLsLocalidad);

    /**
     * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta vereda, UPL, Localidad
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return una lista de tipo Territorializacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT DISTINCT t FROM Territorializacion t WHERE t.idLsLocalidad.resultado= :localidad")
    public List<Territorializacion> obtenerPorLocalidad(@Param("localidad") String localidad) throws SpddExceptions;

    /**
     * Metod de peticion que permite obtener informacion de localizacion teniendo encuenta vereda, UPL, Localidad
     *
     * @param idLocalidad Long que representa el identificador Ls de la Localidad
     * @return una lista de tipo Territorializacion que contiene la informacion filtrada
     */
    @Query("Select t from Territorializacion t where t.idLsLocalidad.idArgumento= :idLocalidad")
    public List<Territorializacion> obtenerPorIdLocalidad(@Param("idLocalidad") Long idLocalidad);

    /**
     * Metodo que permite obtener todos los identificadores de las UPR relacionadas a la localidad
     *
     * @param idLocalidad Long que representa el identificador de la localidad
     * @return una lista de tipo Long que contiene la informacion filtrada
     */
    @Query("Select DISTINCT t.idLsUpr.idArgumento from Territorializacion t where t.idLsLocalidad.idArgumento= :idLocalidad AND t.idLsUpr.idArgumento <> -1")
    public List<Long> obtenerTodosIdLsUprPorIdLocalidad(@Param("idLocalidad") Long idLocalidad);

    /**
     * Metodo que permite obtener todos los identificadores de las UPZ relacionadas a la localidad
     *
     * @param idLocalidad Long que representa el identificador de la localidad
     * @return una lista de tipo Long que contiene la informacion filtrada
     */
    @Query("Select DISTINCT t.idLsUpz.idArgumento from Territorializacion t where t.idLsLocalidad.idArgumento= :idLocalidad AND t.idLsUpz.idArgumento <> -1")
    public List<Long> obtenerTodosIdLsUpzPorIdLocalidad(@Param("idLocalidad") Long idLocalidad);


}
