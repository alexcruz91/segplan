package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Nivel Atrib Ppi de la BD
 * @author Alexander Leal
 * @version 1.0 14/02/20
 */
@Transactional
@Repository
public interface IPddNivelAtributoRepo extends PagingAndSortingRepository<PddNivelAtributo, Long>, Serializable {

    /**
     * Metodo que permite Obtener Libres pdd Nivel Atributo
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return lista que contiene los pdd libres con nivel atributo
     */
    @Query("SELECT n from PddNivelAtributo n WHERE n.idAtributo NOT IN(SELECT c.idComponenteGestion FROM ComponenteGestionUsuario c) " +
            "and n.idPddNivel.idPddNivel IN (SELECT m FROM PddNivel m WHERE m.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND m.codNivel = 2) " +
            "ORDER BY n.numero ASC")
    public List<PddNivelAtributo> pddNivelAtributoObtenerLibres(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio del numero y del identificador del nivel al que esta relacionado
     * @param numero          Long que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre para filtrar la consulta
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE LOWER(pddna.numero)= LOWER(:numero) AND pddna.idPddNivel.idPddNivel=:pddNivel AND pddna.idAtributoPadre.idAtributo=:atributoPadre")
    public PddNivelAtributo obtenerPorNumeroYIdPddNivel(@Param("numero") Long numero, @Param("pddNivel") Long idPddNivel, @Param("atributoPadre") Long idAtributoPadre);

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio de la denominacion,  del identificador del nivel al que esta relacionado
     * y el identificador atributo padre
     * @param denominacion    String que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE LOWER(pddna.denominacion)= LOWER(:denominacion) AND pddna.idPddNivel.idPddNivel=:pddNivel AND pddna.idAtributoPadre.idAtributo = :atributoPadre")
    public PddNivelAtributo obtenerPorDenominacionYIdPddNivelYIdAtributoPadre(@Param("denominacion") String denominacion, @Param("pddNivel") Long idPddNivel, @Param("atributoPadre") Long idAtributoPadre);

    /**
     * Metodo que permite obetner un PddNivelAtributo por medio de la denominacion y del identificador del nivel al que esta relacionado
     * @param denominacion String que representa el numero del nivel atributo
     * @param idPddNivel   Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE LOWER(pddna.denominacion)= LOWER(:denominacion) AND pddna.idPddNivel.idPddNivel=:pddNivel")
    public PddNivelAtributo obtenerPorDenominacionYIdPddNivel(@Param("denominacion") String denominacion, @Param("pddNivel") Long idPddNivel);

    /**
     * Modulo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente y paginado
     * @param idPddNivel        Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param paginador         Objeto de tipo pageable que contiene la informacion para paginar
     * @return un objeto de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPddNivel=:pddNivel")
    public Page<PddNivelAtributo> obtenerTodosPorIdPddNivelPaginado(@Param("pddNivel") Long idPddNivel, Pageable paginador);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente y paginados
     * @param idPddNivel        Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param paginador         Objeto de tipo pageable que contiene la informacion para paginar
     * @param idsFiltroNivelDos Lista de IDs de nivel dos para filtrar (Gerencia-Seguimiento de programas)
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPddNivel=:pddNivel " +
            "AND pddna.idAtributo IN (SELECT sub.idAtributoPadre.idAtributo FROM PddNivelAtributo sub WHERE sub.idAtributo IN (:idsFiltroNivelDos))")
    Page<PddNivelAtributo> obtenerTodosPorIdPddNivelPaginadoRelacionNivelDos(
            @Param("pddNivel") Long idPddNivel, Pageable paginador, @Param("idsFiltroNivelDos") List<Long> idsFiltroNivelDos);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente
     * @param idPddNivel    Long que representa el identificador del nivel que se quieren obtener los atributos
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPddNivel=:pddNivel ORDER BY pddna.numero ASC")
    public List<PddNivelAtributo> obtenerTodosPorIdPddNivel(@Param("pddNivel") Long idPddNivel);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo de un nivel en especifico en orden ascendente que tenga relación con el nivel 2
     * @param idPddNivel    Long que representa el identificador del nivel que se quieren obtener los atributos
     * @param idPddNivelDos Lista de elementos Long que representa el nivel 2 para gerencia (seguimiento de programas)
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPddNivel=:pddNivel " +
            "AND pddna.idAtributo IN (SELECT sub.idAtributoPadre.idAtributo FROM PddNivelAtributo sub WHERE sub.idAtributo IN (:idPddNivelDos)) " +
            "ORDER BY pddna.numero ASC")
    List<PddNivelAtributo> obtenerTodosPorIdPddNivelYRelacionNivel2(
            @Param("pddNivel") Long idPddNivel, @Param("idPddNivelDos") List<Long> idPddNivelDos);

    /**
     * Metod que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre paginado
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param paginador         Objeto de tipo pageable que contiene la informacion para paginar
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre")
    public Page<PddNivelAtributo> obtenerTodosPorIAtributoPadrePaginado(@Param("atributoPadre") Long idAtributoPadre, Pageable paginador);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre paginado y idsFiltroNivelDos
     * @param idAtributoPadre   Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param paginador         Objeto de tipo pageable que contiene la informacion para paginar
     * @param idsFiltroNivelDos Lista que filtra aquellos que tienen relación con nivel 2 (Null si no es necesario el filtro)
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre " +
            "AND pddna.idAtributo IN (:idsFiltroNivelDos)")
    Page<PddNivelAtributo> obtenerTodosPorIAtributoPadrePaginadoRelacionNivelDos(
            @Param("atributoPadre") Long idAtributoPadre, Pageable paginador, @Param("idsFiltroNivelDos") List<Long> idsFiltroNivelDos);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre   Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre ORDER BY pddna.numero ASC")
    public List<PddNivelAtributo> obtenerTodosPorIAtributoPadre(@Param("atributoPadre") Long idAtributoPadre);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que corresponden al nivel atributo padre y idsFiltroNivelDos
     * @param idAtributoPadre   Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @param idsFiltroNivelDos Lista que filtra aquellos que tienen relación con nivel 2 (Null si no es necesario el filtro)
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre " +
            "AND pddna.idAtributo IN (:idsFiltroNivelDos) ORDER BY pddna.numero ASC")
    List<PddNivelAtributo> obtenerTodosPorIAtributoPadreYRelacionNivel2(
            @Param("atributoPadre") Long idAtributoPadre, @Param("idsFiltroNivelDos") List<Long> idsFiltroNivelDos);

    /**
     * Metodo que permite obtener todos los PddNivelAtributo que esten desbalanceados, es decir que el campo sumPond sea diferente de 100
     * @param idPlanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :pdd ORDER BY pddna.idPddNivel.codNivel,pddna.numero ASC")
    public List<PddNivelAtributo> obtenerTodosDesbalanceados(@Param("pdd") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener un PddNivelAtributo por el numero del PddNivelAtributo del codigo de nivel 1 del PddNivel
     * @param numero           Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param idPlanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
     * @return un objeto PddNivelAtributo con la informacion correspondiente
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.numero= :numero AND pddna.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :pdd AND pddna.idPddNivel.codNivel=1 ")
    public PddNivelAtributo obtenerPorNumeroDePrimerNivelDeIdPlanDesarrollo(@Param("numero") Long numero, @Param("pdd") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener un PddNivelAtributo por el numero del PddNivelAtributo, el codigo_numero del PddNivel y el identificador del pddnivelAtributo
     * @param numero          Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param codigoNumero    Long que represnta el codigoNumero del PddNivel al que esta asociado el PddNivelAtributo
     * @param idAtributoPadre Long que representa el identificador del atributopadre al que esta relacionado
     * @return un objeto PddNivelAtributo con la informacion correspondiente
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.numero= :numero AND pddna.idPddNivel.codNivel=:codigoNum AND pddna.idAtributoPadre.idAtributo=:atributoPadre")
    public PddNivelAtributo obtenerPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(@Param("numero") Long numero, @Param("codigoNum") Long codigoNumero, @Param("atributoPadre") Long idAtributoPadre);

    /**
     * Metodo que permite obtener la ponderacion total de todos los PddNivelAtributo de un nivel en especifico
     * @param idPddNivel Long que representa el identificador del nivel que se quieren obtener los atributos
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    @Query("SELECT SUM(pddna.ponderacion) FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPddNivel=:pddNivel")
    public Float obtenerPonderacionTotalDeTodosPorIdPddNivel(@Param("pddNivel") Long idPddNivel);

    /**
     * Metodo que permite obtener la ponderacion total de todos los PddNivelAtributo que corresponden al nivel atributo padre
     * @param idAtributoPadre Long que representa el identificador del nivel atributo padre por el cual se va a buscar
     * @return un Float que corresponde a la suma de las ponderaciones de todos los PddNivelAtributo
     */
    @Query("SELECT SUM(pddna.ponderacion) FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre")
    public Float obtenerPonderacionTotalDeTodosPorIAtributoPadre(@Param("atributoPadre") Long idAtributoPadre);

    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su padre y segun la entidad.
     * (Esta consulta se utiliza en el capitulo 16 de IP para traer los pddNivelAtributo filtrados por la entidad cuando
     * esta es seleccionada y por el AtributoPadre seleccionado)
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @param codigoEntidad   String que representa el identificador de la entidad
     * @return una lista de pddNivelAtributo
     */
//    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre AND pddna.idAtributoPadre.idAtributo IN (SELECT entppi.idAtributo.idAtributo FROM PddNivelAtribEntPpi entppi WHERE entppi.codigoEntidad.codigoEntidad = :codigoEntidad) ORDER BY pddna.numero ASC")
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idAtributoPadre.idAtributo=:atributoPadre AND pddna.idAtributo IN (SELECT entppi.idAtributo.idAtributo FROM PddNivelAtribEntPpi entppi WHERE entppi.codigoEntidad.codigoEntidad = :codigoEntidad) ORDER BY pddna.numero ASC")
    public List<PddNivelAtributo> obtenerTodosPorIdAtributoPadreYCodigoEntidad(@Param("atributoPadre") Long idAtributoPadre, @Param("codigoEntidad") String codigoEntidad);


    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su nivel y segun la entidad.
     * (Esta consulta se utiliza en el capitulo 16 de IP para traer los todos pddNivelAtributo filtrados por la entidad
     * cuando esta es seleccionada, para mostrar todos los Atributos que pueden ser seleccionados como padre)
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param codigoEntidad   String que representa el identificador de la entidad
     * @return una lista de pddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.idPddNivel.idPddNivel=:idPddNivel AND pddna.idAtributo IN (SELECT entppi.idAtributo.idAtributo FROM PddNivelAtribEntPpi entppi WHERE entppi.codigoEntidad.codigoEntidad = :codigoEntidad) ORDER BY pddna.numero ASC")
    public List<PddNivelAtributo> obtenerTodosPorIdPddNivelYCodigoEntidad(@Param("idPddNivel") Long idPddNivel,
                                                                          @Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener un pddNivelAtributo por su numero y por su identificador de pdlNivel. Como el retorno
     * es un solo objeto este metodo esta construido para obtener solo pddNivelAtributo de primer nivel pro su numero y
     * por su identificador PddNivel de primer nivel.
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPddNivel          Long que represneta el identificador del pdd nivel de primer nivel del pdd que se requiere
     * @return un objeto de tipo PddNivelAtributo
     */
    @Query("SELECT pddna FROM PddNivelAtributo pddna WHERE pddna.numero = :numeroNivelAtributo AND pddna.idPddNivel.idPddNivel = :idPddNivel")
    public PddNivelAtributo obtenerPorNumeroDePddNivelAtributoYIdPddNivel(
            @Param("numeroNivelAtributo") Long numeroNivelAtributo, @Param("idPddNivel") Long idPddNivel);

    /**
     * Metodo que permite obtener todos los pddNivelAtributo asociados a un pdd y de un nivel especifico
     * @param idPlanDesarrollo Long que representa el ID plan distrital a filtrar
     * @param idPddNivel       Long que representa el ID nivel atributo a filtrar
     * @return una lista de tipo PddNivelAtributo con los resultados obtenidos
     */
    @Query("SELECT pna FROM PddNivelAtributo pna WHERE pna.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND pna.idPddNivel.codNivel = :idPddNivel")
    public List<PddNivelAtributo> obtenerTodosPddNivelAtributoPorIdPddYPorNivel(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idPddNivel") Long idPddNivel);

    /**
     * Metodo que consulta un nivel atributo por su ID y plan distrital para verificar que exista dicha relación
     * @param idPlanDesarrollo Long que representa el ID plan distrital a filtrar
     * @param idAtributo          Long que representa el ID nivel atributo a filtrar
     * @return un objeto tipo PddNivelAtributo con el resultado obtenido
     */
    @Query("SELECT atr FROM PddNivelAtributo atr WHERE atr.idAtributo = :idAtributo AND atr.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    PddNivelAtributo consultarPddNivelAtributoPorIdYPDD(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idAtributo") Long idAtributo);
}
