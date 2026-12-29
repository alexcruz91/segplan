package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaProyInvAsociado;

/**
 * Interface repo que esta relacionado al Pa Proy Inv Asociado que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 24/08/20
 */
@Transactional
@Repository
public interface IPaProyInvAsociadoRepo extends PagingAndSortingRepository<PaProyInvAsociado, Long>, Serializable {

    /**
     * Metodo que me obtiene la informacion de un proyecto de inversion asociado a PA
     * @param codigo   Long que representa el identificador proyecto de inversion
     * @param version  Long que representa la Version actual cargada n PA
     * @return un objeto de tipo PaProyInvAsociado con la informacion consultada
     */
    @Query("SELECT ppia FROM PaProyInvAsociado ppia WHERE ppia.codigo = :codigo  AND ppia.version = :version")
    public PaProyInvAsociado obtenerPorVersionVigenciaYCodigo(@Param("codigo") Long codigo,
                                                              @Param("version") Long version);

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador del plan de desarrollo y la vigencia o año de sociacion
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    string que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociado con la iformacion correspondiente
     */
    @Query("SELECT ppia FROM PaProyInvAsociado ppia WHERE ppia.codigo = :codigoProyecto AND ppia.codigoEntidad.codigoEntidad = :codigoEntidad AND ppia.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo ")
    public PaProyInvAsociado obtenerProyectoInversionAsociado(@Param("codigoProyecto") Long codigoProyecto,
                                                              @Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversión a plan de accion por medio del
     * identificador de un proyecto de inversion
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociado con la informacion correspondiente
     */
    @Query("SELECT ppia FROM PaProyInvAsociado ppia WHERE ppia.idProyInversion.idProyInversion =:idProyInversion")
    public PaProyInvAsociado obtenerProyectoInversionAsociadoPorIdProyInv(
            @Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener todos PaProyInvAsociado por plan de desarrollo y entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return una lista de tipo PaProyInvAsociado que contiene la informacion filtrada
     */
    @Query("SELECT ppia FROM PaProyInvAsociado ppia WHERE ppia.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo AND ppia.codigoEntidad.codigoEntidad =:codigoEntidad")
    public List<PaProyInvAsociado> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener todos los PaProyInvAsociado por plan de desarrollo, PROYECTO INVERSION y entidad
     * @param idPlanDesarrollo    Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad       String que representa el codigo de la entidad
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de tipo PaProyInvAsociado que contiene la informacion filtrada
     */
    @Query("SELECT ppia FROM PaProyInvAsociado ppia WHERE ppia.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo AND ppia.codigoEntidad.codigoEntidad =:codigoEntidad " +
            "AND ppia.idProyInversion.idProyInversion = :idProyectoInversion")
    public List<PaProyInvAsociado> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadYProyectoInversion(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad,
            @Param("idProyectoInversion") Long idProyectoInversion);

}
