package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVProyecto;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVProyectoHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa POAI VProyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */

@Repository
public interface IPaPOAIVProyectoRepo extends CrudRepository<PaPOAIVProyecto, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return una lista de tipo PaPOAIVProyecto que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT ppvp FROM PaPOAIVProyecto ppvp WHERE ppvp.idPaPOAICopia.idPOAIProyecto.idPOAIProyecto =:idPOAIProyecto")
    public List<PaPOAIVProyecto> obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(
            @Param("idPOAIProyecto") Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que obtiene la copia poai por proyecto y por plan apertura anterior
     *
     * @param idProyInversion        Long que representa el ID proyecto inversion a consultar
     * @param idPlanAperturaAnterior Long que representa el ID plan apertura a consultar
     * @param vigencia               Long que representa la Vigencia POAI a filtrar
     * @return una lista de tipo PaPOAIVProyectoHis que contiene la informacion filtrada
     */
    @Query("SELECT proy FROM PaPOAIVProyectoHis proy WHERE proy.idProyInversion.idProyInversion = :idProyInversion " +
            "AND proy.idPaPOAIVProy.idApertura = :idPlanAperturaAnterior AND proy.vigencia = :vigencia " +
            "ORDER BY proy.idPaPOAIVProy.idPaPOAIVProy DESC")
    List<PaPOAIVProyectoHis> obtenerTodosPorIdProyInversionYPlanAperturaHis(
            @Param("idProyInversion") Long idProyInversion, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior,
            @Param("vigencia") Long vigencia);

    /**
     * Obtiene los proyectos de inversion de POAI por plan apertura anterior
     *
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @param vigencia               Vigencia a filtrar
     * @return lista de proyectos obtenidos
     */
    @Query("SELECT p FROM PaPOAIVProyectoHis p WHERE p.idPaPOAIVProy.idApertura = :idPlanAperturaAnterior " +
            "AND p.vigencia = :vigencia " +
            "AND p.idPaPOAIVProy.idPaPOAIVProy = (SELECT MAX(m.idPaPOAIVProy.idPaPOAIVProy) FROM PaPOAIVProyectoHis m " +
            "WHERE m.vigencia = p.vigencia " +
            "AND p.idPaPOAIVProy.idApertura = m.idPaPOAIVProy.idApertura " +
            "AND m.idProyInversion.codigoEntidad.codigoEntidad = p.idProyInversion.codigoEntidad.codigoEntidad " +
            "AND m.idProyInversion.codigo = p.idProyInversion.codigo AND m.idPlanDesarrollo.idPlanDesarrollo = p.idPlanDesarrollo.idPlanDesarrollo)")
    List<PaPOAIVProyectoHis> obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por año, plan desarrollo y entidad
     *
     * @param anio             año de la vigencia
     * @param idPlanDesarrollo id del plan de desarrollo
     * @param codigosEntidad   lista de codigos de las entidades
     * @return lista de ids de proyectos de inversion
     */
    @Query("SELECT p.idProyInversion.idProyInversion FROM PaPOAIVProyecto p WHERE p.vigencia = :anio AND p.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND p.codigoEntidad.codigoEntidad IN :codigosEntidad " +
            "and p.idProyInversion.version = (select max(P1.idProyInversion.version) from PaPOAIVProyecto P1 where P1.idPlanDesarrollo = p.idPlanDesarrollo " +
            "and P1.codigoEntidad = p.codigoEntidad and P1.codigoProyecto = p.codigoProyecto and P1.vigencia = p.vigencia)")
    List<Long> obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(Long anio, Long idPlanDesarrollo, List<String> codigosEntidad);

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por año y proyecto
     *
     * @param anio      año de la vigencia
     * @param proyectos lista de ids de proyectos de inversion
     * @return lista de ids de proyectos de inversion
     */
    @Query("SELECT P.idProyInversion.idProyInversion FROM PaPOAIVProyecto P WHERE P.vigencia = :anio " +
            "AND (P.idPlanDesarrollo, P.codigoEntidad, P.codigoProyecto) IN (" +
            "select PI.idPlanDesarrollo, PI.codigoEntidad, PI.codigo from BpProyectoInversion PI where (PI.idPlanDesarrollo, PI.codigoEntidad, PI.codigo) in (select PO.idPlanDesarrollo, PO.codigoEntidad, PO.codigo from BpProyectoInversion PO where PO.idProyInversion in :proyectos) " +
            ") and P.idProyInversion.version = (select max(P1.idProyInversion.version) from PaPOAIVProyecto P1 where P1.idPlanDesarrollo = P.idPlanDesarrollo " +
            "and P1.codigoEntidad = P.codigoEntidad and P1.codigoProyecto = P.codigoProyecto and P1.vigencia = P.vigencia)")
    List<Long> obtenerProyectosVaPoaiPorAnioYProyecto(Long anio, List<Long> proyectos);

    /**
     * Obtiene la lista de copia POAI por id apertura
     *
     * @param idPlanApertura id plan apertura a filtrar
     * @return resultados obtenidos
     */
    @Query("SELECT c FROM PaPOAIVProyecto c where version.idApertura = :idPlanApertura")
    List<PaPOAIVProyecto> obtenerTodosPaPOAIVProyectoPorIdApertura(@Param("idPlanApertura") Long idPlanApertura);
}
