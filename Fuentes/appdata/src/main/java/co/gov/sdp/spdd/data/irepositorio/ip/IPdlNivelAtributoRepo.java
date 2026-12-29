package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.PdlNivelAtributo;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdl Nivel Atributo de la BD
 * @author Bryan Munoz
 * @version 1.0 04/05/20
 */
@Transactional
@Repository
public interface IPdlNivelAtributoRepo extends PagingAndSortingRepository<PdlNivelAtributo, Long>, Serializable {

	/**
     * Metodo que permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden ascendente
     * @param idPdlNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param paginador  objeto de tipo Pageable que contiene la informacion para paginar
     * @return un objeto de tipo PdlNivelAtributo que contiene la informacion correspondiente
	 */
	@Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.idPdlNivel.idPdlNivel=:pdlNivel")
	public Page<PdlNivelAtributo> obtenerTodosPorIdPdlNivelAtributoPaginado(@Param("pdlNivel") Long idPdlNivel, Pageable paginador);
	
	/**
	 * Metodo que permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden ascendente
	 * @param idPdlNivel Long que representa el identificador del nivel que se quieren obtener los atributos
	 * @return una lista de tipo PdlNivelAtributo
	 */
	@Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.idPdlNivel.idPdlNivel=:pdlNivel ORDER BY pdlna.numero ASC")
	public List<PdlNivelAtributo> obtenerTodosPorIdPdlNivel(@Param("pdlNivel") Long idPdlNivel);
	
    /**
     * Metodo que permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param paginador       objeto de tipo Pageable que contiene la informacion para paginar
     * @return un objeto de tipo PdlNivelAtributo que contiene la informacion correspondiente
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.idAtributoPadre.idAtributo=:atributoPadre")
    public Page<PdlNivelAtributo> obtenerTodosPorIdAtributoPadrePaginado(@Param("atributoPadre") Long idAtributoPadre, Pageable paginador);
    
    /**
     * Metodo que permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return una lista de tipo PdlNivelAtributo
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.idAtributoPadre.idAtributo=:atributoPadre ORDER BY pdlna.numero ASC")
    public List<PdlNivelAtributo> obtenerTodosPorIdAtributoPadre(@Param("atributoPadre") Long idAtributoPadre);
    
    /**
     * Metodo que permite obtener un PdlNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     * @param denominacion String que representa la denominacion del nivel atributo
     * @param idPdlNivel   Long que representa el identificador del pdlNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PdlNivelAtributo con la informacion correspondiente.
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE LOWER(pdlna.denominacion) = LOWER(:denomi) AND pdlna.idPdlNivel.idPdlNivel = :pdlNivel")
    public PdlNivelAtributo obtenerPorDenominacionYIdPdlNivel(@Param("denomi") String denominacion, @Param("pdlNivel") Long idPdlNivel);
    
    /**
     * Metodo que permite obetner un PdlNivelAtributo por medio del numeoro, el identificador del nivel y el identificador
     * del pdl atributo padre al que esta relacionado
     * @param numero          Long que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre para filtrar la consulta
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE LOWER(pdlna.numero)= LOWER(:numero) AND pdlna.idPdlNivel.idPdlNivel=:idPdlNivel AND pdlna.idAtributoPadre.idAtributo=:atributoPadre")
    public PdlNivelAtributo obtenerPorNumeroYIdPddNivelYIdAtributoPadre(@Param("numero") Long numero,@Param("idPdlNivel") Long idPddNivel, @Param("atributoPadre") Long idAtributoPadre);
    
    /**
     * Metodo que permite consultar todos los PddMetaProducto que estan desbalanceados para el plan de desarrollo local
     * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
     * @return una lista de tipo PddMetaProducto con la informacion correspondientes.
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.idPdlNivel.idPlanLocal.idPlanLocal = :pdl " +
            "ORDER BY pdlna.idPdlNivel.codNivel,pdlna.numero ASC ")
    public List<PdlNivelAtributo> obtenerTodosDesbalanceados(@Param("pdl") Long idPlanLocal);
    
    /**
     * Metodo que permite obtener un pdlNivelAtributo por el numero o consecutivo que tiene, y por el numero o consecutivo de su nivelAtributo padre.
     * @param numeroNivelAtributo      Long que representa el numeor o consecutivo del nivel atributo
     * @param numeroNivelAtributoPadre Long que representa el numeor o consecutivo del nivel atributo padre
     * @param idPlanLocal              Long que represneta el identificador del plan local del cual se desea consultar el pdl nivel atributo
     * @return un objeto tipo PdlNivelAtributo con la informacion correspondientes.
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.numero = :numeroNivelAtributo AND pdlna.idAtributoPadre.numero = :numeroNivelAtributoPadre AND pdlna.idPdlNivel.idPlanLocal.idPlanLocal = :idPlanLocal")
    public PdlNivelAtributo obtenerPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(@Param("numeroNivelAtributo") Long numeroNivelAtributo, @Param("numeroNivelAtributoPadre") Long numeroNivelAtributoPadre, @Param("idPlanLocal") Long idPlanLocal);
    
    /**
     * Metodo que permite obtener un pdlNivelAtributo por su numero y por su identificador de pdlNivel.
     * Como el retorno es un solo objeto este metodo esta construido para obtener solo pdlNivelAtributo
     * de primer nivel pro su numero y por su identificador PdlNivel de primer nivel.
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo 
     * @param idPdlNivel          Long que represneta el identificador del pdl nivel de primer nivel del pdl que se requiere
     * @return un objeto tipo PdlNivelAtributo con la informacion correspondientes.
     */
    @Query("SELECT pdlna FROM PdlNivelAtributo pdlna WHERE pdlna.numero = :numeroNivelAtributo AND pdlna.idPdlNivel.idPdlNivel = :idPdlNivel")
    public PdlNivelAtributo obtenerPorNumeroDePdlNivelAtributoYIdPdlNivel(@Param("numeroNivelAtributo") Long numeroNivelAtributo, @Param("idPdlNivel") Long idPdlNivel);
    
    /**
     * Metodo que permite obtener la ponderacion total de todos los PdlNivelAtributo de un nivel en especifico
     * @param idPdlNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    @Query("SELECT SUM(pdlna.ponderacion) FROM PdlNivelAtributo pdlna WHERE pdlna.idPdlNivel.idPdlNivel=:idPdlNivel")
    public Float obtenerPonderacionTotalDeTodosPorIdPddNivel(@Param("idPdlNivel") Long idPdlNivel);
    
    /**
     * Metodo que permite obtener la ponderacion total de todos los PdlNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    @Query("SELECT SUM(pdlna.ponderacion) FROM PdlNivelAtributo pdlna WHERE pdlna.idAtributoPadre.idAtributo=:atributoPadre")
    public Float obtenerPonderacionTotalDeTodosPorIAtributoPadre(@Param("atributoPadre") Long idAtributoPadre);

}
