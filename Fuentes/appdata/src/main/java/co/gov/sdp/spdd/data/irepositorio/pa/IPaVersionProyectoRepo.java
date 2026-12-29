package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaVersionProyecto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Version Proyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Jaider Pinto
 * @version 1.0 27/01/2023
 */
public interface IPaVersionProyectoRepo extends CrudRepository<PaVersionProyecto, Long> {
    /**
     * Método que permite obtener las versiones de proyecto por id de apertura y
     * que pertenecen a ciertos proyectos de inversion
     *
     * @param idPlanApertura id del plan de apertura
     * @param idsProyectosInversion ids de los proyectos de inversion
     * @return lista de versiones de proyecto
     */
    @Query("SELECT vp FROM PaVersionProyecto vp WHERE vp.idPlanApertura.idApertura = :idPlanApertura AND vp.idProyInversion.idProyInversion IN " +
            "(SELECT pro.idProyInversion FROM BpProyectoInversion pro WHERE EXISTS(" +
            "SELECT u.idProyInversion.codigoEntidad FROM ProyectosInversionUsuario u WHERE u.idProyInversion.codigoEntidad.codigoEntidad = pro.codigoEntidad.codigoEntidad " +
            "AND u.idProyInversion.idProyInversion IN (:idsProyectosInversion)) " +
            "AND EXISTS(SELECT u.idProyInversion.codigo FROM ProyectosInversionUsuario u WHERE u.idProyInversion.codigo = pro.codigo " +
            "AND u.idProyInversion.idProyInversion IN (:idsProyectosInversion))) ")
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdAperturaYProyectosInversion(Long idPlanApertura, List<Long> idsProyectosInversion);

    /**
     * Método que permite obtener las versiones de proyecto por id de apertura
     *
     * @param idPlanApertura id del plan de apertura
     * @return lista de versiones de proyecto
     */
    @Query("SELECT vp FROM PaVersionProyecto vp WHERE vp.idPlanApertura.idApertura = :idPlanApertura ORDER BY vp.idProyInversion.idProyInversion desc")
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdApertura(Long idPlanApertura);

    /**
     * Método que permite obtener las versiones de proyecto por id de validacion y
     * que pertenecen a ciertos proyectos de inversion
     *
     * @param idPlanValidacion id del plan de validacion
     * @param idsProyectosInversion ids de los proyectos de inversion
     * @return lista de versiones de proyecto
     */
    @Query("SELECT vp FROM PaVersionProyecto vp WHERE vp.idPlanValidacion.idValidacion = :idPlanValidacion AND vp.idProyInversion.idProyInversion IN " +
            "(SELECT pro.idProyInversion FROM BpProyectoInversion pro WHERE EXISTS(" +
            "SELECT u.idProyInversion.codigoEntidad FROM ProyectosInversionUsuario u WHERE u.idProyInversion.codigoEntidad.codigoEntidad = pro.codigoEntidad.codigoEntidad " +
            "AND u.idProyInversion.idProyInversion IN (:idsProyectosInversion)) " +
            "AND EXISTS(SELECT u.idProyInversion.codigo FROM ProyectosInversionUsuario u WHERE u.idProyInversion.codigo = pro.codigo " +
            "AND u.idProyInversion.idProyInversion IN (:idsProyectosInversion))) ")
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdValidacionYProyectosInversion(Long idPlanValidacion, List<Long> idsProyectosInversion);

    /**
     * Método que permite obtener las versiones de proyecto por id de validacion
     *
     * @param idPlanValidacion id del plan de validacion
     * @return lista de versiones de proyecto
     */
    @Query("SELECT vp FROM PaVersionProyecto vp WHERE vp.idPlanValidacion.idValidacion = :idPlanValidacion")
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdValidacion(Long idPlanValidacion);


    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * segun el tipo de plan, el proceso, el año y el plan de desarrollo de la planificacion
     *
     * @param idLsTipoPlan id del tipo de plan de la planificacion
     * @param idLsProceso id del proceso de la planificacion
     * @param anio año de la planificacion
     * @param idPlanDesarrollo id del plan de desarrollo de la planificacion
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT vp.idProyInversion.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idPlanApertura pa " +
            "inner join pa.idPlanificacion p " +
            "WHERE p.idLsTipoPlan.idArgumento = :idLsTipoPlan " +
            "AND p.idLsProceso.idArgumento = :idLsProceso " +
            "AND p.vigencia = :anio " +
            "AND p.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    List<Long> obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(Long idLsTipoPlan, Long idLsProceso, Long anio, Long idPlanDesarrollo);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * segun el proceso, el año y el plan de desarrollo de la planificacion y las entidades
     *
     * @param idLsProceso id del proceso de la planificacion
     * @param anio año de la planificacion
     * @param idPlanDesarrollo id del plan de desarrollo de la planificacion
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT vp.idProyInversion.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idPlanApertura pa " +
            "inner join pa.idPlanificacion p " +
            "WHERE p.idLsProceso.idArgumento = :idLsProceso " +
            "AND p.vigencia = :anio " +
            "AND p.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo " +
            "AND pa.codigoEntidad.codigoEntidad IN :codigosEntidad")
    List<Long> obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(Long idLsProceso, Long anio, Long idPlanDesarrollo, List<String> codigosEntidad);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * segun el proceso y el año de la planificacion y los proyectos de inversion
     *
     * @param idLsProceso id del proceso de la planificacion
     * @param anio año de la planificacion
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT pi.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idProyInversion pi " +
            "inner join vp.idPlanApertura pa " +
            "inner join pa.idPlanificacion p " +
            "WHERE p.idLsProceso.idArgumento = :idLsProceso " +
            "AND p.vigencia = :anio " +
            "AND pi.codigo IN (select pi1.codigo from BpProyectoInversion pi1 where pi1.idProyInversion IN :proyectos)" +
            "And p.idPlanDesarrollo.idPlanDesarrollo in (select pi2.idPlanDesarrollo.idPlanDesarrollo from BpProyectoInversion pi2 where pi2.idProyInversion IN :proyectos) " +
            "AND pa.codigoEntidad.codigoEntidad in (select pi3.codigoEntidad.codigoEntidad from BpProyectoInversion pi3 where pi3.idProyInversion IN :proyectos)"
    )
    List<Long> obtenerProyectosHistoricosPorProcesoYAnioYProyecto(Long idLsProceso, Long anio, List<Long> proyectos);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * en fase de seguimiento segun la planificacion
     *
     * @param idPlanificacion id de la planificacion
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT vp.idProyInversion.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idPlanValidacion pv " +
            "inner join pv.idPlanificacion p " +
            "WHERE p.idPlanificacion = :idPlanificacion")
    List<Long> obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(Long idPlanificacion);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * en fase de seguimiento segun la planificacion y las entidades
     *
     * @param idPlanificacion id de la planificacion
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT vp.idProyInversion.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idPlanValidacion pv " +
            "inner join pv.idPlanificacion p " +
            "WHERE p.idPlanificacion = :idPlanificacion " +
            "AND pv.codigoEntidad.codigoEntidad IN :codigosEntidad")
    List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * en fase de seguimiento segun la planificacion y los proyectos de inversion
     *
     * @param idPlanificacion id de la planificacion
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT pi.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idProyInversion pi " +
            "inner join vp.idPlanValidacion pv " +
            "inner join pv.idPlanificacion p " +
            "WHERE p.idPlanificacion = :idPlanificacion " +
            "AND pi.codigo IN (select pi1.codigo from BpProyectoInversion pi1 where pi1.idProyInversion IN :proyectos) " +
            "And pv.codigoEntidad.codigoEntidad IN (select pi2.codigoEntidad.codigoEntidad from BpProyectoInversion pi2 where pi2.idProyInversion IN :proyectos)")
    List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * en una fase de apertura segun la planificacion
     *
     * @param idPlanificacion id de la planificacion
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT vp.idProyInversion.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idPlanApertura pa " +
            "inner join pa.idPlanificacion p " +
            "WHERE p.idPlanificacion = :idPlanificacion")
    List<Long> obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(Long idPlanificacion);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * en una fase de apertura segun la planificacion y las entidades
     *
     * @param idPlanificacion id de la planificacion
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT vp.idProyInversion.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idPlanApertura pa " +
            "inner join pa.idPlanificacion p " +
            "WHERE p.idPlanificacion = :idPlanificacion " +
            "AND pa.codigoEntidad.codigoEntidad IN :codigosEntidad")
    List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad);

    /**
     * Método que permite obtener los ids de los proyectos de inversion que se encuentran en una version de proyecto
     * en una fase de apertura segun la planificacion y los proyectos de inversion
     *
     * @param idPlanificacion id de la planificacion
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids de los proyectos de inversion
     */
    @Query("SELECT pi.idProyInversion FROM PaVersionProyecto vp " +
            "inner join vp.idProyInversion pi " +
            "inner join vp.idPlanApertura pa " +
            "inner join pa.idPlanificacion p " +
            "WHERE p.idPlanificacion = :idPlanificacion " +
            "AND pi.codigo IN (select pi1.codigo from BpProyectoInversion pi1 where pi1.idProyInversion IN :proyectos) " +
            "And pa.codigoEntidad.codigoEntidad IN (select pi2.codigoEntidad.codigoEntidad from BpProyectoInversion pi2 where pi2.idProyInversion IN :proyectos)")
    List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos);
}
