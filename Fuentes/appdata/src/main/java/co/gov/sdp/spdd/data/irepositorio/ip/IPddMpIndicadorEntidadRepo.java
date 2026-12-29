package co.gov.sdp.spdd.data.irepositorio.ip;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorEntidad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Indicador Anualizar de la BD
 *
 * @author Bryan Munoz
 * @version 1.0 07/05/20
 */
@Repository
public interface IPddMpIndicadorEntidadRepo extends PagingAndSortingRepository<PddMpIndicadorEntidad, Long> {

    /**
     * Metodo que permite obtener Todos los Indicadores Meta Entidad
     *
     * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
     * @param page          Objeto de tipo Pageable que contiene informacion para filtrar la consulta
     * @return un objeto tipo PddMpIndicadorEntidad que contiene los indicadores filtrados
     */
    @Query("SELECT ie FROM PddMpIndicadorEntidad ie WHERE ie.idMetaProdInd.idMetaProdInd= :idMetaProdInd")
    Page<PddMpIndicadorEntidad> obtenerEntidadesPorIndicadorProducto(@Param("idMetaProdInd") Long idMetaProdInd,
                                                                     Pageable page);

    /**
     * Metodo que permite validar Indicador Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
     * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
     * @return objeto de tipo PddMpIndicadorEntidad que contiene la validacion
     */
    @Query("SELECT ie FROM PddMpIndicadorEntidad ie WHERE ie.codigoEntidad.codigoEntidad= :codigoEntidad AND ie.idMetaProdInd.idMetaProdInd= :idMeta")
    PddMpIndicadorEntidad validarIndicadorEntidadPorEntidadEIndicadorMetaProducto(
            @Param("codigoEntidad") String codigoEntidad, @Param("idMeta") Long idMetaProdInd);

    /**
     * Metodo que permite sumar Ponderaciones Entidades Meta Producto
     *
     * @param idMetaProdInd Long que contiene el id para filtrar la consulta
     * @return Float que contiene la suma de las ponderaciones
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT SUM(ie.ponderacion) FROM PddMpIndicadorEntidad ie WHERE ie.idMetaProdInd.idMetaProdInd = :id")
    public Float sumarPonderacionesEntidadesIndicadorMp(@Param("id") Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite obtenertodos los PddMpIndicadorEntidad asociados a un MPIndicador
     *
     * @param idMetaProdInd Long que contiene el id para filtrar la consulta
     * @return Lista que contiene todos los asociados amp indicador
     */
    @Query("SELECT ie FROM PddMpIndicadorEntidad ie WHERE ie.idMetaProdInd.idMetaProdInd=:idMetaProdInd")
    public List<PddMpIndicadorEntidad> obtenerTodosAsociadosAMPIndicador(@Param("idMetaProdInd") Long idMetaProdInd);

    /**
     * Metodo que permite llamar al proceso almacenado en BD que calcula la ponderacion para todos los MpIndicadorEntidad
     *
     * @param p_idMetaProdIndicador Long que representa el identificador del meta producto indicador al cual estan
     *                              asociados todos los registros
     */
    @Procedure(name = "sp_spdd_cal_pond_mpindent")
    void calcular_ponderacion_pddmpindicadorentidad(@Param("p_idMetaProdIndicador") Long p_idMetaProdIndicador);

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad por idMetaProducto
     *
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return una lista que contiene los Pdd Mp Indicadores de Entidad filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT mpie FROM PddMpIndicadorEntidad mpie WHERE mpie.idMetaProdInd.idMetaProducto.idMetaProducto= :idMetaProducto")
    public List<PddMpIndicadorEntidad> obtenerPddMpIndicadorEntidadPorIdMetaProducto(
            @Param("idMetaProducto") Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad asociados a un pdd por medio de la estructura
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de PddMpIndicadorEntidad
     */
    @Query("SELECT mpie FROM PddMpIndicadorEntidad mpie WHERE mpie.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    public List<PddMpIndicadorEntidad> obtenerTodosPorIdPlanDesarrolloParaFuncionBalanceo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener el indicador entidad por el ID de la meta prod ind y el codigo de entidad
     *
     * @param idMetaProdInd Long que representa el ID del indicador
     * @param codigoEntidad String que representa el Codigo de la entidad
     * @return un Objeto de tipo PddMpIndicadorEntidad con el registro encontrado
     */
    @Query("SELECT mpie FROM PddMpIndicadorEntidad mpie WHERE mpie.idMetaProdInd.idMetaProdInd = :idMetaProdInd AND mpie.codigoEntidad.codigoEntidad = :codigoEntidad")
    PddMpIndicadorEntidad consultarMpIndicadorEntidadPorMetaProdIndYEntidad(
            @Param("idMetaProdInd") Long idMetaProdInd, @Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener el indicador entidad por el ID de la meta prod ind
     *
     * @param idMetaProdInd Long que representa el ID del indicador
     * @return un Objeto de tipo PddMpIndicadorEntidad con el registro encontrado
     */
    @Query("SELECT mpie FROM PddMpIndicadorEntidad mpie WHERE mpie.idMetaProdInd.idMetaProdInd = :idMetaProdInd")
    List<PddMpIndicadorEntidad> consultarMpIndicadorEntidadPorMetaProdInd(@Param("idMetaProdInd") Long idMetaProdInd);
}
