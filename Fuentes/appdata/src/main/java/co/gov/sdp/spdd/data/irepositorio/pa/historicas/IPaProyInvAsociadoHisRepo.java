package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaProyInvAsociadoHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Proy Inv Asociado His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 01/09/22
 */
@Repository
public interface IPaProyInvAsociadoHisRepo extends CrudRepository<PaProyInvAsociadoHis, Long>, Serializable {

    /**
     * Metodo que consulta los historicos de ponderacion de PA asociados al proyecto de inversion
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return una lista de tipo PaProyInvAsociadoHis con la iformacion correspondiente
     */
    @Query("SELECT p FROM PaProyInvAsociadoHis p WHERE p.idProyInversion.idProyInversion = :idProyInversion")
    List<PaProyInvAsociadoHis> obtenerPorProyectoInversion(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    string que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @param idPlanApertura   ID Plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociadoHis con la iformacion correspondiente
     */
    @Query("SELECT ppia FROM PaProyInvAsociadoHis ppia WHERE ppia.codigo = :codigoProyecto " +
            "AND ppia.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "AND ppia.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo " +
            "AND ppia.idPaProyInv.apertura = :idPlanApertura")
    PaProyInvAsociadoHis obtenerProyectoInversionAsociado(@Param("codigoProyecto") Long codigoProyecto,
                                                          @Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo,
                                                          @Param("idPlanApertura") Long idPlanApertura);

    /**
     * Metodo que consulta la ponderacion historica por proyecto y plan apertura
     * @param idProyInversion Long que representa el ID proyecto inversion a filtrar
     * @param idPlanApertura  Long que representa elID plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociadoHis con la iformacion correspondiente
     */
    @Query("SELECT c FROM PaProyInvAsociadoHis c WHERE c.idProyInversion.idProyInversion = :idProyInversion " +
            "AND c.idPaProyInv.apertura = :idPlanApertura")
    PaProyInvAsociadoHis obtenerProyectoInversionAsociadoPorIdProyInvHis(@Param("idProyInversion") Long idProyInversion,
                                                                         @Param("idPlanApertura") Long idPlanApertura);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaProyInvAsociado por plan de
     * desarrollo y entidad
     *
     * @param idPlanDesarrollo       Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad          String que representa el codigo de la entidad
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    @Query("SELECT ppia FROM PaProyInvAsociadoHis ppia WHERE ppia.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo " +
            "AND ppia.codigoEntidad.codigoEntidad =:codigoEntidad " +
            "AND ppia.idPaProyInv.apertura = :idPlanAperturaAnterior")
    List<PaProyInvAsociadoHis> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    @Query("SELECT pv " +
            "FROM PaProyInvAsociadoHis pv " +
            "JOIN pv.idProyInversion pro " +
            "JOIN PaAfsPlanApertura ape on ape.idApertura=pv.idPaProyInv.apertura " +
            "JOIN ape.idPlanificacion plan " +
            "WHERE pro.codigo = :codigoProyecto " +
            "  AND pro.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo " +
            "  AND pro.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "  AND plan.fechaReporte <= ( " +
            "        SELECT plan2.fechaReporte " +
            "        FROM PaAfsPlanValidacion val " +
            "        JOIN val.idPlanificacion plan2 " +
            "        WHERE val.idValidacion = :idValidacion " +
            "    ) " +
            "  AND plan.vigencia = ( " +
            "        SELECT plan2.vigencia " +
            "        FROM PaAfsPlanValidacion val " +
            "        JOIN val.idPlanificacion plan2 " +
            "        WHERE val.idValidacion = :idValidacion " +
            "    ) " +
            "ORDER BY pro.idProyInversion DESC " )
   List<PaProyInvAsociadoHis> obtenerProyectoInversionAsociadoSeguimiento(
           @Param("codigoProyecto") Long codigoProyecto, @Param("codigoEntidad") String codigoEntidad,
           @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idValidacion") Long idValidacion);
}
