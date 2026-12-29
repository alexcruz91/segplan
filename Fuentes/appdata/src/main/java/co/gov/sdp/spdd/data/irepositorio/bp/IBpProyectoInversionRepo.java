package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.pa.GeoLimit;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proyecto Inversion de la BD
 *
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Transactional
@Repository
public interface IBpProyectoInversionRepo extends PagingAndSortingRepository<BpProyectoInversion, Long>, Serializable {

    /**
     * Metodo que permite buscar los proyectos de inversion por entidad y estado
     *
     * @param argumento     String que representa el argumento de lista simple del estado
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE LOWER(p.idLsEstado.argumento)= LOWER(:argumento) AND p.codigoEntidad.codigoEntidad = :codigoEntidad")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorEstado(String argumento, String codigoEntidad);

    /**
     * Metodo que permite buscar los proyectos de inversion por dos estados
     *
     * @param idLsEstado1 Long que representa el argumento de lista simple del estado 1
     * @param idLsEstado2 Long que representa el argumento de lista simple del estado 2
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.idLsEstado.idArgumento = :estado1 OR p.idLsEstado.idArgumento = :estado2")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionActualizar(@Param("estado1") Long idLsEstado1,
                                                                        @Param("estado2") Long idLsEstado2);

    /**
     * Metodo que permite buscar los proyectos de inversion por entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.codigoEntidad.codigoEntidad=:codigoEntidad")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorEntidad(@Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite buscar los proyectos de inversion por entidad no actualizados
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.codigoEntidad.codigoEntidad=:codigoEntidad AND p.actualizado = 0")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorEntidadNoActualizados(@Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener un proyecto de inversion por su nombre
     *
     * @param nombre String que representa el nombre del proyecto de inversion
     * @return un objeto de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT pi FROM BpProyectoInversion pi WHERE LOWER(pi.nombre)= LOWER(:nombre) AND pi.idLsEstado.argumento <> 'Elimi' ORDER BY pi.codigo,pi.version DESC")
    List<BpProyectoInversion> obtenerPorNombre(@Param("nombre") String nombre);

    /**
     * Metodo que permite obtener los proyectos de inversion po codigo y por pdd ordenados descendentemente por version
     *
     * @param codigo           Long que representa el codigo del proyecto de inversion
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de BpProyectoInversion con la informacion requerida
     */
    @Query("SELECT pi FROM BpProyectoInversion pi WHERE pi.codigo=:codigo AND pi.idPlanDesarrollo.idPlanDesarrollo=:idPlanDesarrollo ORDER BY pi.version DESC")
    List<BpProyectoInversion> obtenerPorCodigoYPDD(@Param("codigo") Long codigo,
                                                   @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todos los proyecto de inversion de version aprobadas y que aun no esten asociados al proyecto de inversion.
     *
     * @param nombreUsuario String que contien el nombre del usurio para filtrar la consulta
     * @return una lista de BpProyectoInversion con la informacion requerida
     */
    @Query("SELECT bp FROM BpProyectoInversion bp WHERE bp.actualizado = 0 AND bp.codigo IS NOT NULL " +
            "AND bp.idProyInversion NOT IN " +
            "(SELECT pro.idProyInversion FROM BpProyectoInversion pro WHERE EXISTS(" +
            "SELECT 1 FROM ProyectosInversionUsuario u WHERE u.idProyInversion.codigoEntidad.codigoEntidad = pro.codigoEntidad.codigoEntidad " +
            "AND u.idProyInversion.codigo = pro.codigo)) " +
            "AND bp.codigoEntidad.codigoEntidad IN (SELECT uent.codigoEntidad.codigoEntidad FROM UsuarioEntidad uent WHERE LOWER(uent.codigoUsuario) = LOWER(:nombreUsuario))" +
            "ORDER BY bp.codigo,bp.version DESC")
    List<BpProyectoInversion> obtenerTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(
            @Param("nombreUsuario") String nombreUsuario);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el versionamiento
     * o copia de informacion de toda informacion del proyecto de inversion especificado.
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @return un Long que contiene el versionamiento del proyecto de inversion
     */
    @Procedure(name = "sp_spdd_crear_ficha_ebi")
    Long realizarVersionamientoDeBpProyectoInversion(@Param("p_idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el versionamiento o
     * copia de informacion de cronograma de tareas del proyecto de inversion especificado al nuevo especificado.
     *
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     */
    @Procedure(name = "sp_spdd_copy_cronograma_tareas")
    void realizarCopiaCronogramaTareasVersionamiento(
            @Param("p_idProyInversion") Long idProyInversion, @Param("p_idProyInversionNuevo") Long idProyInversionNuevo);

    /**
     * Metodo que permite obtener los proyectos de inversion por entidad y por estados actualizados
     *
     * @param idLsEstado1   Long que representa el argumento de lista simple del estado 1
     * @param idLsEstado2   Long que representa el argumento de lista simple del estado 2
     * @param actualizado   Long que representa la Variable o bandera que me indica que el proyecto de inversion esta en
     *                      estado de actualizacion o modificacion
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.codigoEntidad.codigoEntidad = :codigoEntidad AND p.actualizado= :actualizado AND (p.idLsEstado.idArgumento= :estado1 OR p.idLsEstado.idArgumento= :estado2)")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorActualizado(@Param("estado2") Long idLsEstado1,
                                                                            @Param("estado2") Long idLsEstado2, @Param("actualizado") Long actualizado,
                                                                            @Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener algun proyecto que coincida con el nombre poai enviado como parametro
     *
     * @param nombre          String que representa el nombre del POAI
     * @param idProyInversion Long que representa el proyecto de inversion
     * @return un objeto de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT pi FROM BpProyectoInversion pi WHERE pi.nombrePoai = :nombrePoai AND pi.idProyInversion <> :idProyInversion")
    BpProyectoInversion obtenerPorNombrePOAI(@Param("nombrePoai") String nombre, @Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener todos los BpProyectoInversión por codigoEntidad y idPdd y que esten en estado registrado
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT pi FROM BpProyectoInversion pi WHERE pi.codigo=:codigoEntidad AND pi.idPlanDesarrollo.idPlanDesarrollo=:idPlanDesarrollo AND pi.idLsEstado.resultado = 'Registrado'")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(
            @Param("codigo") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo de consulta todos los registros que tengan codigo asignado, filtrado por codigoEntidad y pdd
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idPddSaliente Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.codigoEntidad.codigoEntidad=:codigoEntidad AND p.idPlanDesarrollo.idPlanDesarrollo=:idPddSaliente AND p.codigo IS NOT NULL")
    List<BpProyectoInversion> obtenerTodosParaArmonizacion(@Param("codigoEntidad") String codigoEntidad,
                                                           @Param("idPddSaliente") Long idPddSaliente);

    /**
     * Metodo de consulta todos los registros que tengan codigo asignado, filtrado por codigoEntidad y pdd, que no tengan
     * armonizacion presupuestal y sean inscritos
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param pddId            Long que representa el identificador del plan de desarrollo
     * @param idEstadoProyecto Long que representa el id del estado del proyecto de inversion
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.codigoEntidad.codigoEntidad=:codigoEntidad " +
            "AND p.idPlanDesarrollo.idPlanDesarrollo=:pddId AND p.idLsEstado.idArgumento IN (:idEstadoProyecto) " +
            "AND NOT EXISTS (SELECT b FROM InformacionPresupuestal b WHERE b.codigoDistrital.codigoEntidad = :codigoEntidad AND b.codigoProyecto = p.codigo " +
            "AND b.idPlanDesarrollo.idPlanDesarrollo = :pddId)")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(
            @Param("codigoEntidad") String codigoEntidad, @Param("pddId") Long pddId, @Param("idEstadoProyecto") List<Long> idEstadoProyecto);

    /**
     * Metodo que permite obtener los registros filtrados por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT item FROM BpProyectoInversion item WHERE item.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND item.codigo IS NOT NULL")
    List<BpProyectoInversion> obtenerTodosPorIdPlanDesarrollo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener un registro por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @param codigoProyecto Long que representa el codigo del proyecto
     * @return un objeto de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT item FROM BpProyectoInversion item WHERE item.codigo = :codigoProyecto AND item.codigoEntidad.codigoEntidad = :codigoEntidad")
    BpProyectoInversion obtenerPorCodigoEntidadYCodigo(@Param("codigoEntidad") String codigoEntidad,
                                                       @Param("codigoProyecto") Long codigoProyecto);

    /**
     * Metodo que permite obtener un registro por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @param codigoProyecto Long que representa el codigo del proyecto
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT item FROM BpProyectoInversion item WHERE item.codigo = :codigoProyecto AND item.codigoEntidad.codigoEntidad = :codigoEntidad")
    List<BpProyectoInversion> obtenerTodosPorCodigoEntidadYCodigo(@Param("codigoEntidad") String codigoEntidad,
                                                                  @Param("codigoProyecto") Long codigoProyecto);

    /**
     * Metodo que permite consultar los proyectos de inversion que tienen la inconsistencia 4
     *
     * @return una Lista de Longs con los identificadores del proyecto de inversion
     */
    @Query(value = "SELECT DISTINCT\r\n" + "    pi.id_proy_inversion\r\n" + "    \r\n" + "FROM\r\n"
            + "    SPDD_BP_PROYECTO_INVERSION PI\r\n"
            + "    INNER JOIN SPDD_PDD PD ON(PD.ID_PLAN_DESARROLLO = PI.ID_PLAN_DESARROLLO)\r\n"
            + "    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL IP ON(IP.ID_PLAN_DESARROLLO = PD.ID_PLAN_DESARROLLO)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_ESPECIF PIE ON(PIE.ID_PROY_INVERSION = PI.ID_PROY_INVERSION)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_META_PLAN PIMD ON(PIMD.ID_PROY_OBJ_ESPECIF = PIE.ID_PROY_OBJ_ESPECIF)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PIP ON(PIP.ID_PROY_META_PLAN = PIMD.ID_PROY_META_PLAN)\r\n"
            + "    INNER JOIN (SELECT\r\n" + "                    PIAS.ID_PRODUCTO,\r\n"
            + "                    PIAS.ID_ACTIVIDAD,\r\n" + "                    PIAS.DESCRIPCION,\r\n"
            + "                    PIAS.CONSECUTIVO\r\n" + "                FROM\r\n"
            + "                    SPDD_BP_PROY_INV_ACTIVIDAD PIAS\r\n"
            + "                    INNER JOIN SPDD_REGLA_NEGOCIO_LS RNL ON(RNL.VALOR = PIAS.ID_LS_ESTADO)\r\n"
            + "                WHERE\r\n"
            + "                    RNL.LLAVE='BP_PROY_INV_ACTI_ESTA_VIGENTE') PIA ON(PIA.ID_PRODUCTO = PIP.ID_PRODUCTO)\r\n"
            + "    INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA PAA ON(PAA.ID_ACTIVIDAD NOT IN(PIA.ID_ACTIVIDAD))\r\n"
            + "    INNER JOIN spdd_pa_proy_inv_asociado PAPROY ON (pi.id_proy_inversion = paproy.id_proy_inversion)", nativeQuery = true)
    List<Long> consultarInconsitenciaSinActividadesAsociadas();

    /**
     * Metodo que permite consultar los proyectos de inversion que tienen la inconsistencia 14
     *
     * @return una lista de Long con los identificadores de los proyectos de inversion
     */
    @Query(value = "SELECT\r\n" + "    DISTINCT pi.id_proy_inversion\r\n" + "FROM\r\n"
            + "    SPDD_BP_PROYECTO_INVERSION PI\r\n"
            + "    INNER JOIN SPDD_PDD PD ON(PD.ID_PLAN_DESARROLLO = PI.ID_PLAN_DESARROLLO)\r\n"
            + "    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL IP ON(IP.ID_PLAN_DESARROLLO = PD.ID_PLAN_DESARROLLO)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_ESPECIF PIE ON(PIE.ID_PROY_INVERSION = PI.ID_PROY_INVERSION)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_META_PLAN PIMD ON(PIMD.ID_PROY_OBJ_ESPECIF = PIE.ID_PROY_OBJ_ESPECIF)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PIP ON(PIP.ID_PROY_META_PLAN = PIMD.ID_PROY_META_PLAN)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD PIA ON(PIA.ID_PRODUCTO = PIP.ID_PRODUCTO)\r\n"
            + "    INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA PAA ON(PAA.ID_ACTIVIDAD = PIA.ID_ACTIVIDAD)\r\n"
            + "    INNER JOIN SPDD_PA_ACT_UBICACION PAU ON(PAU.ID_PA_ACTIVIDAD = PAA.ID_PA_ACTIVIDAD)\r\n"
            + "    INNER JOIN SPDD_PA_ACT_UBI_ETARIO AUE ON(AUE.ID_PA_UBICACION = PAU.ID_PA_UBICACION)\r\n"
            + "    INNER JOIN SPDD_BP_PROY_INV_POBLACION BPPIP ON(BPPIP.ID_POBLACION NOT IN(AUE.ID_POBLACION))\r\n"
            + "    INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ALS ON(BPPIP.ID_LS_ETARIO = ALS.ID_ARGUMENTO)\r\n"
            + "    INNER JOIN spdd_pa_proy_inv_asociado PAINV ON(painv.id_proy_inversion = pi.id_proy_inversion)", nativeQuery = true)
    List<Long> consultarInconsistenciasGruposEtarios();

    /**
     * Metodo que permite obtener todos los BpProyectoInversion por idPlanDesarrollo, codigoEntidad y idLsEstado
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idLsEstado       Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @return una lista de tipo BpProyectoInversion de proyectos de inversion
     */
    @Query("SELECT bpi FROM BpProyectoInversion bpi WHERE bpi.idPlanDesarrollo.idPlanDesarrollo=:idPlanDesarrollo AND bpi.codigoEntidad.codigoEntidad=:codigoEntidad AND bpi.idLsEstado.idArgumento=:idLsEstado")
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad,
            @Param("idLsEstado") Long idLsEstado);

    /**
     * Metodo que permite consultar los proyectos de inversion que tienen la inconsistencia 3
     *
     * @return una lista de Long con los identificadores de los proyectos de inversion
     */
    @Query(value = "select DISTINCT proy.id_proy_inversion from spdd_bp_proyecto_inversion proy\r\n"
            + "join spdd_bp_proy_inv_especif obj on obj.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "join spdd_bp_proy_inv_meta_plan meta on meta.id_proy_obj_especif = obj.id_proy_obj_especif\r\n"
            + "join spdd_bp_proy_inv_producto prod on meta.id_proy_meta_plan = meta.id_proy_meta_plan\r\n"
            + "join spdd_bp_proy_inv_actividad act on prod.id_producto = act.id_actividad\r\n"
            + "join spdd_pa_proy_inv_asociado proyA on proy.id_proy_inversion = proyA.ID_PROY_INVERSION\r\n"
            + "join spdd_pa_actividad_asociada actasc on actasc.id_actividad = act.id_actividad\r\n" + "\r\n"
            + "where  actasc.id_pa_actividad not in (select ubi.id_pa_actividad from spdd_pa_act_ubicacion ubi)", nativeQuery = true)
    List<Long> consultarInconsistenciasUbicacionesSinAsociacion();

    /**
     * Metodo que permite obtener los proyectos de inversio que tienen la inconsistencia numero 18
     *
     * @return una lista con los identificadores de los proyectos de inversion
     */
    @Query(value = "Select DISTINCT proy.id_proy_inversion from spdd_bp_proyecto_inversion proy\r\n"
            + "join spdd_bp_proy_inv_especif obj on obj.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "join spdd_bp_proy_inv_meta_plan meta on meta.id_proy_obj_especif = obj.id_proy_obj_especif\r\n"
            + "join spdd_bp_proy_inv_producto prod on prod.id_proy_meta_plan = meta.id_proy_meta_plan\r\n"
            + "join spdd_bp_proy_inv_actividad acti on acti.id_producto = prod.id_producto\r\n"
            + "join spdd_pa_actividad_asociada actiasc on acti.id_actividad = actiasc.id_actividad\r\n"
            + "join spdd_bp_proy_inv_politica pip on pip.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "join spdd_pa_act_ubicacion ubi on ubi.id_pa_actividad = actiasc.id_pa_actividad\r\n"
            + "join spdd_pa_proy_inv_asociado proyasc on proyasc.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "join spdd_pa_act_ubi_politica ubipp on (pip.id_proy_politica not in (ubipp.id_proy_politica))", nativeQuery = true)
    List<Long> consultarIncosistenciasPoliticasPublicas();

    /**
     * Metodo que permite obtener los proyectos de inversion que tienen la inconsistencia número 24
     *
     * @return una lista de identificadores de proyecto de inversion
     */
    @Query(value = "Select DISTINCT proy.id_proy_inversion from spdd_bp_proyecto_inversion proy\r\n"
            + "join spdd_bp_proy_inv_especif obje on obje.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "join spdd_bp_proy_inv_meta_plan meta on meta.id_proy_obj_especif = obje.id_proy_obj_especif\r\n"
            + "join spdd_bp_proy_inv_producto prod on prod.id_proy_meta_plan = meta.id_proy_meta_plan\r\n"
            + "join spdd_bp_proy_inv_actividad acti on acti.id_producto = prod.id_producto\r\n"
            + "join spdd_bp_proy_inv_poblacion pob on pob.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "join spdd_bp_proy_inv_etnico etn on etn.id_poblacion = pob.id_poblacion\r\n"
            + "join spdd_pa_actividad_asociada actiasc on actiasc.id_actividad = acti.id_actividad\r\n"
            + "join spdd_pa_act_ubicacion ubi on ubi.ID_PA_ACTIVIDAD = actiasc.id_pa_actividad\r\n"
            + "join spdd_pa_act_ubi_etario eta on eta.ID_PA_UBICACION = ubi.ID_PA_UBICACION\r\n"
            + "join spdd_pa_act_ubi_etario_grupo etagrp on (etagrp.ID_UBI_ETARIO = eta.ID_UBI_ETARIO and etn.ID_ETNICO not in(etagrp.ID_ETNICO))", nativeQuery = true)
    List<Long> consultarInconsistenciaGruposEtnicos();

    /**
     * Metodo que permite obtener los proyectos de inversion que tienen la inconsistencia número 01Cus046
     *
     * @return una lista de identificadores de proyecto de inversion
     */
    @Query(value = "select distinct proy.id_proy_inversion from spdd_pa_cronograma_tarea tarea\r\n"
            + "join spdd_pa_cronograma cronograma on cronograma.id_pa_cronograma = tarea.id_pa_cronograma\r\n"
            + "join spdd_bp_proyecto_inversion proy on proy.id_proy_inversion = cronograma.id_proy_inversion\r\n"
            + "join spdd_argumento_lista_simple arg_ls on arg_ls.id_argumento = tarea.id_ls_tipo_tarea\r\n"
            + "join spdd_regla_negocio_ls reg_ls on reg_ls.valor = arg_ls.id_argumento\r\n"
            + "where tarea.ponderacion is null\r\n"
            + "and reg_ls.llave like 'PA_TIPO_CRONOGRAMA_NO_DESAGREGA'\r\n"
            + "and level = 3 or level = 2 or level = 1\r\n"
            + "start with tarea.id_tarea_padre is null\r\n"
            + "connect by prior tarea.id_tarea = tarea.id_tarea_padre", nativeQuery = true)
    List<Long> consultarInconsistencia01Cus046();

    /**
     * Metodo que permite obtener los proyectos de inversion que tienen la inconsistencia número 03Cus046
     *
     * @return una lista de identificadores de proyecto de inversion
     */
    @Query(value = "select distinct proy.id_proy_inversion from spdd_pa_cronograma_tarea tarea\r\n"
            + "join spdd_pa_cronograma cronograma on cronograma.id_pa_cronograma = tarea.id_pa_cronograma\r\n"
            + "join spdd_bp_proyecto_inversion proy on proy.id_proy_inversion = cronograma.id_proy_inversion\r\n"
            + "join spdd_argumento_lista_simple arg_ls on arg_ls.id_argumento = tarea.id_ls_tipo_tarea\r\n"
            + "join spdd_regla_negocio_ls reg_ls on reg_ls.valor = arg_ls.id_argumento\r\n"
            + "where reg_ls.llave like 'PA_TIPO_CRONOGRAMA_NO_DESAGREGA'\r\n"
            + "and tarea.id_tarea not in (select p.id_tarea from spdd_pa_cronograma_programa p)", nativeQuery = true)
    List<Long> consultarInconsistencia03Cus046();

    /**
     * Metodo que permite obtener los proyectos de inversion que tienen la inconsistencia número 06Cus046
     *
     * @return una lista de identificadores de proyecto de inversion
     */
    @Query(value = "select DISTINCT proy.id_proy_inversion from spdd_bp_proy_inv_actividad act\r\n"
            + "join spdd_bp_proy_inv_producto prod on prod.id_producto = act.id_producto\r\n"
            + "join spdd_bp_proy_inv_meta_plan meta on meta.id_proy_meta_plan = prod.id_proy_meta_plan\r\n"
            + "join spdd_bp_proy_inv_especif obj on obj.id_proy_obj_especif = meta.id_proy_obj_especif\r\n"
            + "join spdd_bp_proyecto_inversion proy on proy.id_proy_inversion = obj.id_proy_inversion\r\n"
            + "join spdd_pa_cronograma cron on cron.id_proy_inversion = proy.id_proy_inversion\r\n"
            + "where act.id_actividad not in (select act.id_actividad from spdd_pa_cronograma_tarea_act act)", nativeQuery = true)
    List<Long> consultarInconsistencias06Cus046();

    /**
     * Metodo que permite obtener las ubicaciones de la inversion por proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @return una lista con las ubicaciones de inversion
     */
    @Query("SELECT evw FROM GeoLimit evw WHERE evw.idGeoLimit IN( " +
            " SELECT geo.idGeoLimit FROM GeoLimitTx geotx, GeoLimit geo WHERE geo.idGeoLimit = geotx.idGeoLimit " +
            " AND geotx.idProyInversion = ?1) ORDER BY evw.nombre")
    List<GeoLimit> consultarUbicacionesInversionPorIdProyectoInversion(Long idProyectoInversion);

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return una lista con los proyectos de inversion obtenidos
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.nombrePoai IS NOT NULL " +
            "AND p.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND p.actualizado = 0 " +
            "and p.version = (select max(pi.version) from BpProyectoInversion pi where pi.codigo = p.codigo " +
            "and pi.codigoEntidad.codigoEntidad = p.codigoEntidad.codigoEntidad and pi.nombrePoai IS NOT NULL " +
            "AND pi.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND pi.actualizado = 0)")
    List<BpProyectoInversion> consultarBpProyectoInversionConNombrePoai(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por codigo de entidad y id plan de desarrollo, la ultima version
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return una lista con los proyectos de inversion obtenidos
     */
    @Query("SELECT pi FROM BpProyectoInversion pi " +
            "WHERE pi.codigoEntidad.codigoEntidad =:codigoEntidad " +
            "AND pi.idPlanDesarrollo.idPlanDesarrollo=:idPlanDesarrollo " +
            "AND EXISTS (SELECT inf FROM InformacionPresupuestal inf WHERE inf.codigoDistrital.codigoEntidad = pi.codigoEntidad.codigoEntidad AND inf.codigoProyecto = pi.codigo)" +
            "AND pi.version = (select max(pi2.version) from BpProyectoInversion pi2 where pi2.codigo= pi.codigo AND pi2.codigoEntidad = pi.codigoEntidad and pi2.actualizado = 0 " +
            "AND pi2.idPlanDesarrollo.idPlanDesarrollo = pi.idPlanDesarrollo.idPlanDesarrollo)")
    List<BpProyectoInversion> obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Método que obtiene el proyecto de inversión asociado a la actividad en BP
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     */
    @Query("SELECT DISTINCT act.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion FROM BpProyInvActividad act WHERE act.idActividad = :idActividad")
    Long consultarBpProyectoInversionPorIdActividad(@Param("idActividad") Long idActividad);

    /**
     * Método que obtiene los códigos de los proyectos de inversión identificados por sus id
     *
     * @param idProyInversions identificadores de los proyectos de inversion
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID PDD a filtrar
     * @return lista de codigos de los proyectos de inversion
     */
    @Query("select distinct b.codigo from BpProyectoInversion b where b.idProyInversion in :idProyInversions " +
            "and b.codigoEntidad.codigoEntidad = :codigoEntidad and b.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    List<Long> obtenerCodigosPorIdProyectos(Collection<Long> idProyInversions, String codigoEntidad, Long idPlanDesarrollo);

    /**
     * Método que retorna los proyectos historicos que cumples con los parámetros establecidos
     *
     * @param codigos          lista de códigos de los proyectos que se desea obtener el histórico
     * @param planDesarrollo   identificador del plan de desarrollo asociado al proyecto
     * @param codigoEntidad    identificador del código de la entidad del proyecto
     * @param idPlanValidacion identificador del id de plan de validación si aplica
     * @param idPlanApertura   identificador del id de plan apertura si aplica
     * @return lista de id de proyectos historicos que cumples con los parámetros establecidos
     */
    @Query("SELECT DISTINCT P.idProyInversion FROM PaVersionProyecto VP " +
            "JOIN VP.idProyInversion P " +
            "WHERE P.codigo in :codigos " +
            "and P.idPlanDesarrollo.idPlanDesarrollo = :planDesarrollo " +
            "and P.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "and (VP.idPlanValidacion.idValidacion in :idPlanValidacion or VP.idPlanApertura.idApertura in :idPlanApertura)")
    List<Long> obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(List<Long> codigos, Long planDesarrollo, String codigoEntidad, List<Long> idPlanApertura, List<Long> idPlanValidacion);

    /**
     * Consulta todas las versiones registradas del proyecto consultado y los ordena ascendentemente
     *
     * @param idProyInversion  ID proyecto a filtrar
     * @param estadoRegistrado ID argumento Estado registrado
     * @return proyectos registrados encontrados
     */
    @Query("SELECT p FROM BpProyectoInversion p WHERE p.idLsEstado.idArgumento = :estadoRegistrado AND p.codigo = " +
            "(SELECT w.codigo FROM BpProyectoInversion w WHERE w.idProyInversion = :idProyInversion) AND p.codigoEntidad.codigoEntidad = " +
            "(SELECT w.codigoEntidad.codigoEntidad FROM BpProyectoInversion w WHERE w.idProyInversion = :idProyInversion) AND p.idPlanDesarrollo.idPlanDesarrollo = " +
            "(SELECT w.idPlanDesarrollo.idPlanDesarrollo FROM BpProyectoInversion w WHERE w.idProyInversion = :idProyInversion) " +
            "ORDER BY p.idProyInversion ASC")
    List<BpProyectoInversion> consultarProyectosRegistradosPorProyectoAsc(
            @Param("idProyInversion") Long idProyInversion, @Param("estadoRegistrado") Long estadoRegistrado);


    /**
     * Obtiene los proyectos de inversión de POAI asociados al idPlanApertura
     * @param idPlanApertura Id apertura a filtrar
     * @return resultados obtenidos
     */
    @Query("SELECT p.idProyInversion FROM PaPOAIVProyectoHis p WHERE p.idPaPOAIVProy.idApertura = :idPlanApertura")
    List<BpProyectoInversion> obtenerProyectosPOAIHistoricosPorIdApertura(@Param("idPlanApertura") Long idPlanApertura);
}
