package co.gov.sdp.spdd.data.irepositorio.bp;

import java.math.BigDecimal;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Actividad de la BD
 * @author eleal@sumset.com
 * @version 1.0 01/06/2020
 */
@Transactional
@Repository
public interface IBpProyInvActividadRepo extends CrudRepository<BpProyInvActividad, Long> {

    /**
     * Metodo que permite obtener todas los BpProyInvActividad que no esten retiradas por medio del identificador del producto
     * @param idProducto Long que representa el identificador del prouducto
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     */
    @Query("SELECT pia FROM BpProyInvActividad pia WHERE pia.idProducto.idProducto = :idProducto ORDER BY pia.consecutivo ASC")
    public List<BpProyInvActividad> obtenerTodosPorIdProducto(@Param("idProducto") Long idProducto);

    /**
     * Metodo que permite obtener un BpProyInvActividad por medio de la unicidad de los campos de consecutivo, proceso,
     * magnitud, identificador de la unidad de medidad e identificador del producto
     * @param consecutivo      Long que representa el consecutivo
     * @param proceso          String que representa el proceso
     * @param magnitud         Big Decimal que representa la magnitud
     * @param idLsUnidadMedida Long que representa el identificador de la unidad de medidad
     * @param idProducto       Long que representa el identificador del producto
     * @return un objeto de tipo BpProyInvActividad con la informacion correspondiente
     */
    @Query("SELECT pia FROM BpProyInvActividad pia WHERE pia.consecutivo = :consecutivo AND LOWER(pia.proceso) = LOWER(:proceso) AND pia.magnitud = :magnitud AND pia.idLsUnidadMedida.idArgumento = :idUnidad AND pia.idProducto.idProducto = :idProducto AND pia.idLsEstado.idArgumento <> (SELECT rn.valor.idArgumento FROM ReglaNegocioLs rn WHERE rn.llave = 'BP_PROY_INV_ACTI_ESTA_RETIRA')")
    public BpProyInvActividad obtenerPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(@Param("consecutivo") Long consecutivo, @Param("proceso") String proceso, @Param("magnitud") BigDecimal magnitud, @Param("idUnidad") Long idLsUnidadMedida, @Param("idProducto") Long idProducto);

    /**
     * Metodo que permite obtener todos las actividades de un proyecto de inversion
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @return una lista de BpProyInvActividad
     */
    @Query("SELECT pia FROM BpProyInvActividad pia WHERE pia.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion ORDER BY pia.consecutivo ASC")
    public List<BpProyInvActividad> obtenerTodosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite buscar u obtener una actividad por el proceso y la descripcion pero dentro de los registro
     * relacionados a un poryecto de inversion en especifico
     * @param proceso         String que representa el proceso por el cual se va a filtrar
     * @param descripcion     String que representa la descripcion por la cual se va a filtrar
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo BpProyInvActividad
     */
    @Query("SELECT pia FROM BpProyInvActividad pia WHERE LOWER(pia.proceso) = LOWER(:proceso) AND LOWER(pia.descripcion) = LOWER(:descripcion) AND pia.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion AND pia.idLsEstado.idArgumento <> (SELECT rn.valor.idArgumento FROM ReglaNegocioLs rn WHERE rn.llave = 'BP_PROY_INV_ACTI_ESTA_RETIRA')")
    public BpProyInvActividad obtenerPorProcesoYDescripcionDeProyectoInversion(@Param("proceso") String proceso, @Param("descripcion") String descripcion, @Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener todas las actividades VIGENTES asociadas a un proyecto de inversión
     * @param idProyInversion   Long que representa el id del proyecto
     * @param idLsEstadoVigente Long que representa el id estado vigente
     * @return una lista de actividades VIGENTES asociadas
     */
    @Query("SELECT pia FROM BpProyInvActividad pia WHERE pia.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND pia.idLsEstado.idArgumento = :idLsEstadoVigente " +
            "ORDER BY pia.consecutivo ASC")
    List<BpProyInvActividad> obtenerTodosPorIdProyInversionVigentes(@Param("idProyInversion") Long idProyInversion,
                                                                    @Param("idLsEstadoVigente") Long idLsEstadoVigente);

    /**
     * Metodo que permite obtener todas las actividades VIGENTES asociadas a un proyecto de inversión ASOCIADAS A PA
     * @param idProyInversion   Long que representa el id del proyecto
     * @param idLsEstadoVigente Long que representa el id estado vigente
     * @return una lista de actividades VIGENTES asociadas
     */
    @Query("SELECT pia FROM BpProyInvActividad pia, PaActividadAsociada pa WHERE pia.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND pia.idLsEstado.idArgumento = :idLsEstadoVigente AND pa.idActividad.idActividad = pia.idActividad " +
            "ORDER BY pia.consecutivo ASC")
    List<BpProyInvActividad> obtenerTodosPorIdProyInversionVigentesAsociadasPA(@Param("idProyInversion") Long idProyInversion,
                                                                               @Param("idLsEstadoVigente") Long idLsEstadoVigente);

    /**
     * Consulta todas las actividades asociadas a la relacion entre objetivo especifico y meta plan
     *
     * @param idProyMetaPlan ID proy meta plan a filtrar
     * @return lista de actividades obtenidas
     */
    @Query("SELECT act FROM BpProyInvActividad act WHERE act.idProducto.idProyMetaPlan.idProyMetaPlan = :idProyMetaPlan")
    List<BpProyInvActividad> consutarTodosBpProyInvActividadPorIdProyMetaPlan(@Param("idProyMetaPlan") Long idProyMetaPlan);
}
