package co.gov.sdp.spdd.data.irepositorio.ip;

import co.gov.sdp.spdd.data.model.ip.Pdd;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd de la BD
 *
 * @author Alexander Leal
 * @version 1.0 18/02/20
 */
@Repository
public interface IPddRepo extends CrudRepository<Pdd, Long>, Serializable {

    /**
     * Metodo de consulta a la base de datos que obtiene todos los ProyectosInversion sin asociar
     *
     * @return un listado de tipo Pdd que contiene todos los planes de desarrollo
     */
    @Query("SELECT p FROM Pdd p ORDER BY p.idPlanDesarrollo DESC")
    public List<Pdd> obtenerTodosPdd();

    /**
     * Metodo que permite consultar los PDD de un estado en especifico
     *
     * @param idEstado Long que representa el identificador del estado por el cual se quiere hacer la busqueda
     * @return una lista de entidades PDD correspondientes a la busqueda o null en caso contrario
     */
    @Query("SELECT p FROM Pdd p WHERE p.idLsEstadoPlan.idArgumento= :estado ORDER BY p.idPlanDesarrollo DESC")
    public List<Pdd> obtenerPorEstado(@Param("estado") Long idEstado);

    /**
     * Metodo que permite consultar un PDD por el identifcador
     *
     * @param idPlan Long que represneta el identificador del plan de desarrollo a buscar
     * @return un objeto de Pdd con la informacion correspondiente
     */
    @Query("SELECT p FROM Pdd p WHERE p.idPlanDesarrollo= :plan")
    public Pdd obtenerPorId(@Param("plan") Long idPlan);

    /**
     * Metodo que permite obtenre todos los PDD en orden ascendente
     *
     * @return un listado de todos los planes de desarrollo ordenados de manera ascendente
     */
    @Query("SELECT p FROM Pdd p ORDER BY p.idPlanDesarrollo ASC")
    public List<Pdd> obtenerTodosOrdenadosASC();

    /**
     * Metodo que permite obtener el bloqueo de Carga de un pdd
     *
     * @param id Long que contiene el id del pdd para filtrar la consulta
     * @return un Long que contien el bloqueo de carga del plan de desarrollo filtrado
     */
    @Query("SELECT p FROM Pdd p WHERE p.idPlanDesarrollo= :id")
    public Long obtenerBloqueoCarga(@Param("id") Long id);

    /**
     * Metodo que permite obtener los pdd por una version especifica
     *
     * @param version          String que contiene la version para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id Plan Desarrollo para filtrar la consulta
     * @return un objeto de tipo Pdd que contiene el plan de desarrollo filtrado
     */
    @Query("SELECT p FROM Pdd p WHERE p.version LIKE :version AND p.idPlanDesarrollo = :idPlanDesarrollo")
    public Pdd obtenertPorVersionYId(@Param("version") String version, @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener los pdd por estado Vigente y Finalizado
     *
     * @param vigente    Long que contiene la vigente para filtrar la consulta
     * @param finalizado Long que contiene el finalizado para filtrar la consulta
     * @return un listado de tipo Pdd que contiene todos los planes de desarrollo filtrados
     */
    @Query("SELECT p FROM Pdd p WHERE p.idLsEstadoPlan.idArgumento IN (:vigente,:finalizado) ORDER BY p.yearInicio DESC, p.idPlanDesarrollo DESC")
    public List<Pdd> obtenerPorEstadoVigenteyFinalizado(@Param("vigente") Long vigente, @Param("finalizado") Long finalizado);

    /**
     * Metodo que permite ejecutar el SP_ACTUALIZA_V_PDD_NIVEL para actualizar los PDD y niveles para VC
     */
    @Procedure(name = "SP_ACTUALIZA_V_PDD_NIVEL")
    void actualizarVPlanDesarrolloNivel();

    /**
     * Indica si la estructura del PDD contiene una localidad asociada
     *
     * @param idPlanDesarrollo ID PDD a filtrar
     * @param codigoEntidad Codigo localidad a filtrar
     * @return true si contiene localidad, false si no contiene localidad
     */
    @Query("SELECT CASE WHEN (COUNT(indent) > 0) THEN TRUE ELSE FALSE END FROM PddMpIndicadorEntidad indent WHERE indent.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "AND indent.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    boolean pddContieneLocalidad(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad);
}
