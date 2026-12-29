package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbicacionHis;

/**
 * Interface repo que esta relacionado al Pa Act Ubicacion His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */

@Transactional
@Repository
public interface IPaActUbicacionHisRepo extends CrudRepository<PaActUbicacionHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los Pa Act Ubicacion His por id PaActividad
     * @param idPaActividad Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT DISTINCT(pauh) FROM PaActUbicacionHis pauh WHERE pauh.idPaActividad.idPaActividad.idPaActividad =:idPaActividad")
    public List<PaActUbicacionHis> obtenerTodosPaActUbicacionHisPorIdPaActividad(
            @Param("idPaActividad") Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que me permite obtener todas las Pa Act Ubicacion por el id Pa Actividad historicas
     * @param idPaActividad          Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     */
    @Query("SELECT pauh FROM PaActUbicacionHis pauh WHERE pauh.idPaActividad.idPaActividad.idPaActividad =:idPaActividad AND pauh.idPaUbicacion.version = :idPlanAperturaAnterior ORDER BY pauh.idPaUbicacion.idPaUbicacion DESC")
    List<PaActUbicacionHis> obtenerTodosPorIdPaActividadHis(
            @Param("idPaActividad") Long idPaActividad, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Todos Por Id Pa Actividad His Validacion
     * @param idPaActividad            Long que contiene el id Pa de la actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     */
    @Query("SELECT DISTINCT pauh FROM PaActUbicacionHis pauh WHERE pauh.idPaActividad.idPaActividad.idPaActividad =:idPaActividad AND pauh.idValidacion = :idPlanValidacionAnterior ORDER BY pauh.idPaUbicacion.idPaUbicacion DESC")
    List<PaActUbicacionHis> obtenerTodosPorIdPaActividadHisValidacion(
            @Param("idPaActividad") Long idPaActividad, @Param("idPlanValidacionAnterior")  Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Por Id Pa Ubicacion Y Version
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbicacionHis que contiene la informacion requerida
     */
    @Query("SELECT pauh FROM PaActUbicacionHis pauh WHERE pauh.idPaUbicacion.idPaUbicacion =:idPaUbicacion AND pauh.idPaUbicacion.version = :idPlanAperturaAnterior ORDER BY pauh.idPaUbicacion.idPaUbicacion DESC")
    PaActUbicacionHis obtenerPorIdPaUbicacionYVersion(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Por Id Pa Ubicacion Y Validacion
     * @param idPaUbicacion            Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbicacionHis que contiene la informacion requerida
     */
    @Query("SELECT pauh FROM PaActUbicacionHis pauh WHERE pauh.idPaUbicacion.idPaUbicacion =:idPaUbicacion " +
            "AND pauh.idValidacion = :idPlanValidacionAnterior " +
            "AND pauh.idPaUbicacion.version = (" +
            "SELECT MAX(pauh.idPaUbicacion.version) FROM PaActUbicacionHis pauh WHERE pauh.idPaUbicacion.idPaUbicacion =:idPaUbicacion " +
            "AND pauh.idValidacion = :idPlanValidacionAnterior " +
            ") ORDER BY pauh.idPaUbicacion.idPaUbicacion DESC")
    PaActUbicacionHis obtenerPorIdPaUbicacionYValidacion(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que me permite consultar las ubicaciones relacioandas a las actividades asociadas
     * SIEMPRE QUE ESTÉN PROGRAMADAS de acuerdo al año de vigencia del parámetro general HISTORICAS
     * @param idPaActividad            Long que contiene el id Pa de la actividad para filtrar la consulta
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     */
    @Query("SELECT DISTINCT pau FROM PaActUbiDesagregacHis paud JOIN paud.idDesagrega paudaa " +
            "JOIN paudaa.idPaUbicacion pau WHERE pau.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paud.vigencia = :anioVigente " +
            "AND (paud.magnitud IS NOT NULL OR paud.recursos IS NOT NULL) " +
            "AND EXISTS(SELECT 1 FROM PaActUbiSegMagHis w " +
            "WHERE w.idPaUbicacion.idPaUbicacion.idPaUbicacion = pau.idPaUbicacion.idPaUbicacion AND w.idUbiSeg.version = :idPlanValidacionAnterior)  " +
            "AND pau.idPaUbicacion.version = (" +
            "SELECT MAX(pau2.idPaUbicacion.version) FROM PaActUbiDesagregacHis paud2 JOIN paud2.idDesagrega paudaa2 " +
            "JOIN paudaa2.idPaUbicacion pau2 WHERE pau2.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paud2.vigencia = :anioVigente AND pau2.idPaUbicacion.idPaUbicacion = pau.idPaUbicacion.idPaUbicacion " +
            "AND (paud2.magnitud IS NOT NULL OR paud2.recursos IS NOT NULL) " +
            "AND EXISTS(SELECT 1 FROM PaActUbiSegMagHis w " +
            "WHERE pau2.idPaUbicacion.idPaUbicacion = w.idPaUbicacion.idPaUbicacion.idPaUbicacion AND w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            ") " +
            "ORDER BY pau.idPaUbicacion.idPaUbicacion DESC")
    List<PaActUbicacionHis> obtenerTodosProgramadasPorIdPaActividadYAnioVigenteHis(
            @Param("idPaActividad") Long idPaActividad, @Param("anioVigente") Long anioVigente,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada Por Id Pa Actividad Not In Programada Magnitud His
     * @param idPaActividad             Long que contiene el id Pa de la actividad para filtrar la consulta
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @param idPlanValidacionAnterior  Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     */
    @Query("SELECT DISTINCT pau FROM PaActUbiEtarioHis paud JOIN paud.idPaUbicacion pau " +
            "WHERE pau.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND pau.idPaUbicacion.idPaUbicacion NOT IN (:idsUbicacionesDescartadas) " +
            "AND pau.idPaUbicacion.idPaUbicacion in (SELECT w.idPaUbicacion.idPaUbicacion.idPaUbicacion FROM PaActUbiSegMagHis w WHERE w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            "AND pau.idPaUbicacion.version = (" +
            "SELECT MAX(pau.idPaUbicacion.version) FROM PaActUbiEtarioHis paud JOIN paud.idPaUbicacion pau " +
            "WHERE pau.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND pau.idPaUbicacion.idPaUbicacion NOT IN (:idsUbicacionesDescartadas) " +
            "AND pau.idPaUbicacion.idPaUbicacion in (SELECT w.idPaUbicacion.idPaUbicacion.idPaUbicacion FROM PaActUbiSegMagHis w WHERE w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            ") " +
            "ORDER BY pau.idPaUbicacion.idPaUbicacion DESC")
    List<PaActUbicacionHis> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(
            @Param("idPaActividad") Long idPaActividad,
            @Param("idsUbicacionesDescartadas") List<Long> idsUbicacionesDescartadas,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);


    /**
     * Metodo que permite obtener los id de ubicaciones actuales
     * @param idPlanDesarrollo String que representa el id de plan de desarrollo para filtrar
     * @param idEntidad        String que representa el id de entidad para filtrar
     * @param idProyecto       String que representa el id proyecto para filtrar informacion
     * @param equipamiento     String que representa el id de equipamiento para filtrar
     * @param depMuni          String que representa el departamento y municipio separados por / para filtrar
     * @param upr              String que representa el upr para filtrar
     * @param upz              String que representa el upz para filtrar
     * @param localidad        String que representa la localidad para filtrar
     * @return una lista de objetos con informacion encontrada
     */
    @Query( value="SELECT DISTINCT ubic_his.ID_PA_UBICACION AS ubicacion "+
        "FROM SPDD_PDD pdd "+
        "INNER JOIN SPDD_BP_PROYECTO_INVERSION proyecto_inversion "+
        "ON proyecto_inversion.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "INNER JOIN SPDD_REPORTE_ENTIDAD entidad "+
        "ON entidad.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD "+
        "INNER JOIN SPDD_BP_PROY_INV_ESPECIF proyecto_objetivo_especifico "+
        "ON proyecto_objetivo_especifico.ID_PROY_INVERSION = "+
        "proyecto_inversion.ID_PROY_INVERSION "+
        "INNER JOIN SPDD_BP_PROY_INV_META_PLAN meta_plan "+
        "ON meta_plan.ID_PROY_OBJ_ESPECIF = "+
        "proyecto_objetivo_especifico.ID_PROY_OBJ_ESPECIF "+
        "INNER JOIN SPDD_PDD_META_PRODUCTO meta_producto "+
        "ON meta_producto.ID_META_PRODUCTO = meta_plan.ID_META_PRODUCTO "+
        "INNER JOIN SPDD_PA_ACT_UBICACION ubic_his "+
        "ON meta_producto.ID_META_PRODUCTO = ubic_his.ID_META_PLAN "+
        "INNER JOIN SPDD_PA_ACT_UBI_EQUIPAMENTO ubi_equipamento "+
        "ON ubi_equipamento.ID_PA_UBICACION = ubic_his.ID_PA_UBICACION "+
        "INNER JOIN V_DATOS_UBICACION vdu "+
        "ON vdu.ID_PA_UBICACION = ubic_his.ID_PA_UBICACION "+
        "WHERE proyecto_inversion.VERSION = (SELECT MAX(VERSION) FROM "+
        "SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = proyecto_inversion.CODIGO AND "+
        "CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD AND ACTUALIZADO = 0) "+
        "AND (proyecto_inversion.CODIGO_ENTIDAD = :idEntidad) "+
        "AND pdd.ID_PLAN_DESARROLLO = :idPlanDesarrollo "+
        "AND (proyecto_inversion.ID_PROY_INVERSION = :idProyecto OR :idProyecto = 0) "+
        "AND (ubi_equipamento.ID_EQUIPAMENTO = :equipamiento OR 0= :equipamiento) "+
        "AND (vdu.DEP_MUNI= :depMuni OR '0/0'= :depMuni) "+
        "AND (vdu.UPR= :upr OR '0'= :upr) "+
        "AND (vdu.UPZ= :upz OR '0'= :upz) "+
        "AND (vdu.LOCALIDAD =:localidad OR '0'= :localidad) "+
        "ORDER BY ubicacion" ,
        nativeQuery=true)
     List<Integer> consultarPaUiIdUbicacionEquipamientoActual(
            @Param("idPlanDesarrollo") String idPlanDesarrollo,
            @Param("idEntidad") String idEntidad,
            @Param("idProyecto") String idProyecto,
            @Param("equipamiento") String equipamiento,
            @Param("depMuni") String depMuni,
            @Param("upr") String upr,
            @Param("upz") String upz,
            @Param("localidad") String localidad);

    /**
     * Metodo que permite obtener los id de ubicaciones historicas
     * @param idPlanDesarrollo String que representa el id de plan de desarrollo para filtrar
     * @param idProyecto       String que representa el id proyecto para filtrar informacion
     * @param equipamiento     String que representa el id de equipamiento para filtrar
     * @param version          Lista de tipo Long con las versiones para filtrar
     * @param validacion       Lista de tipo Long con las validaciones obtenidas por la entidad para filtrar
     * @param depMuni          String que representa el departamento y municipio separados por / para filtrar
     * @param upr              String que representa el upr para filtrar
     * @param upz              String que representa el upz para filtrar
     * @param localidad        String que representa la localidad para filtrar
     * @return una lista de objetos con informacion encontrada
     */
        @Query(value="SELECT DISTINCT ubic_his.ID_PA_UBICACION AS ubicacion "+
        "FROM SPDD_PDD pdd "+
        "INNER JOIN SPDD_BP_PROYECTO_INVERSION proyecto_inversion "+
        "ON proyecto_inversion.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "INNER JOIN SPDD_REPORTE_ENTIDAD entidad "+
        "ON entidad.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD "+
        "INNER JOIN SPDD_BP_PROY_INV_ESPECIF proyecto_objetivo_especifico "+
        "ON proyecto_objetivo_especifico.ID_PROY_INVERSION = "+
        "proyecto_inversion.ID_PROY_INVERSION "+
        "INNER JOIN SPDD_BP_PROY_INV_META_PLAN meta_plan "+
        "ON meta_plan.ID_PROY_OBJ_ESPECIF = "+
        "proyecto_objetivo_especifico.ID_PROY_OBJ_ESPECIF "+
        "INNER JOIN SPDD_PDD_META_PRODUCTO meta_producto "+
        "ON meta_producto.ID_META_PRODUCTO = meta_plan.ID_META_PRODUCTO "+
        "INNER JOIN SPDD_PA_ACT_UBICACION_HIS ubic_his "+
        "ON meta_producto.ID_META_PRODUCTO = ubic_his.ID_META_PLAN "+
        "INNER JOIN SPDD_PA_ACT_UBI_EQUIPAMENT_HIS ubi_equipamento "+
        "ON ubi_equipamento.ID_PA_UBICACION = ubic_his.ID_PA_UBICACION "+
        "AND ubi_equipamento.VERSION_UBI = ubic_his.VERSION "+
        "INNER JOIN V_DATOS_UBICACION vdu "+
        "ON vdu.ID_PA_UBICACION = ubic_his.ID_PA_UBICACION "+
        "WHERE proyecto_inversion.VERSION = (SELECT MAX(VERSION) FROM "+
        "SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = proyecto_inversion.CODIGO AND "+
        "CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD AND ACTUALIZADO = 0) "+
        "AND pdd.ID_PLAN_DESARROLLO = :idPlanDesarrollo "+
        "AND (ubic_his.VERSION IN (:version) OR ubic_his.ID_VALIDACION IN (:validacion)) "+
        "AND (proyecto_inversion.ID_PROY_INVERSION = :idProyecto OR :idProyecto=0) "+
        "AND (ubi_equipamento.ID_EQUIPAMENTO = :equipamiento OR 0= :equipamiento) "+
        "AND (vdu.DEP_MUNI=:depMuni OR '0/0'= :depMuni) "+
        "AND (vdu.UPR= :upr OR '0'= :upr) "+
        "AND (vdu.UPZ= :upz OR '0'= :upz) "+
        "AND (vdu.LOCALIDAD =:localidad OR '0'= :localidad) "+
        "ORDER BY ubicacion", 
        nativeQuery=true)
        List<Integer> consultarPaUiIdUbicacionEquipamientoHistorico(
        @Param("idPlanDesarrollo") String idPlanDesarrollo,
        @Param("idProyecto") String idProyecto,
        @Param("equipamiento") String equipamiento,
        @Param("version") List<Long> version,
        @Param("validacion") List<Long> validacion,
        @Param("depMuni") String depMuni,
        @Param("upr") String upr,
        @Param("upz") String upz,
        @Param("localidad") String localidad);


    /**
     * Metodo que permite obtener id de ubicaciones historicas reporte por plan de desarrollo ui
     * @param idPlanDesarrollo String que representa el id de plan de desarrollo para filtrar
     * @param idMeta           String que representa el id de meta para filtrar
     * @param nivel1           String que representa el nivel tipo 1 para filtrar
     * @param nivel2           String que representa el nivel tipo 2 para filtrar
     * @param nivel3           String que representa el nivel tipo 3 para filtrar
     * @param nivel4           String que representa el nivel tipo 4 para filtrar
     * @param nivel5           String que representa el nivel tipo 5 para filtrar
     * @param nivel6           String que representa el nivel tipo 6 para filtrar
     * @param nivel7           String que representa el nivel tipo 7 para filtrar
     * @param version          Lista de tipo Long con las versiones para filtrar
     * @param validacion       Lista de tipo Long con las validaciones obtenidas por la entidad para filtrar
     * @return una lista de objetos con informacion encontrada
     */
        @Query(value="SELECT DISTINCT ubic_his.ID_PA_UBICACION AS ubicacion "+
        "FROM (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS "+
        "COD_NIVEL,   fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1 , "+
        "fatri1.NUMERO AS COD_SUBNIVEL1,  (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS "+
        "NIVEL2, fatri2.ID_ATRIBUTO AS ID_SUBNIVEL2,  (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  fatri2.NUMERO AS COD_SUBNIVEL2, "+
        "(CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS      NIVEL3, "+
        "(CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "+
        "(CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS     NIVEL4, "+
        "(CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "+
        "(CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5, "+
        "(CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "+
        "(CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6, "+
        "(CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "+
        "(CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7, "+
        "(CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "+
        "FROM SPDD_PDD_NIVEL fnivel      INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL =        fatri1.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO =        fatri2.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO =        fatri3.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO =        fatri4.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO =        fatri5.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO =        fatri6.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO =        fatri7.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL "+
        "WHERE fnivel.ID_PLAN_DESARROLLO = :idPlanDesarrollo) PDD_NIVELES, "+
        "(SELECT PDL.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS    COD_NIVEL, "+
        "fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1 ,      fatri1.NUMERO AS COD_SUBNIVEL_1, "+
        "(CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS   NIVEL2, "+
        "(CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - "+
        "'||fatri2.DENOMINACION END) AS SUB_NIVEL2, "+
        "fatri2.NUMERO AS COD_SUBNIVEL2, "+
        "fatri2.ID_ATRIBUTO AS ID_SUBNIVEL2, "+
        "(CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS "+
        "NIVEL3, "+
        "(CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - "+
        "'||fatri3.DENOMINACION END) AS SUB_NIVEL3, "+
        "(CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS "+
        "NIVEL4, "+
        "(CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - "+
        "'||fatri4.DENOMINACION END) AS SUB_NIVEL4, "+
        "(CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS "+
        "NIVEL5, "+
        "(CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - "+
        "'||fatri5.DENOMINACION END) AS SUB_NIVEL5, "+
        "(CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS "+
        "NIVEL6, "+
        "(CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - "+
        "'||fatri6.DENOMINACION END) AS SUB_NIVEL6, "+
        "(CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS "+
        "NIVEL7,  "+
        "(CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - "+
        "'||fatri7.DENOMINACION END) AS SUB_NIVEL7 "+
        "FROM SPDD_PDL_NIVEL fnivel "+
        "INNER JOIN SPDD_PDL PDL ON PDL.ID_PLAN_LOCAL = fnivel.ID_PLAN_LOCAL "+
        "INNER JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PDL.ID_PLAN_DESARROLLO "+
        "INNER JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDL_NIVEL = "+
        "fatri1.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = "+
        "fatri2.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel2 ON fatri2.ID_PDL_NIVEL = fnivel2.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = "+
        "fatri3.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel3 ON fatri3.ID_PDL_NIVEL = fnivel3.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = "+
        "fatri4.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel4 ON fatri4.ID_PDL_NIVEL = fnivel4.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = "+
        "fatri5.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel5 ON fatri5.ID_PDL_NIVEL = fnivel5.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = "+
        "fatri6.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel6 ON fatri6.ID_PDL_NIVEL = fnivel6.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = "+
        "fatri7.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel7 ON fatri7.ID_PDL_NIVEL = fnivel7.ID_PDL_NIVEL ) "+
        "PDL_NIVELES, "+
        "SPDD_PDD pdd "+
        "INNER JOIN SPDD_BP_PROYECTO_INVERSION proyecto_inversion "+
        "ON proyecto_inversion.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "LEFT JOIN SPDD_BP_PROY_INV_ATRIB_PDL proy_atrib_pdl "+
        "ON proyecto_inversion.ID_PROY_INVERSION = proy_atrib_pdl.ID_PROY_INVERSION "+
        "LEFT JOIN SPDD_BP_PROY_INV_ATRIB_PDD proy_atrib_pdd "+
        "ON proyecto_inversion.ID_PROY_INVERSION = "+
        "proy_atrib_pdd.ID_PROY_INVERSION "+
        "INNER JOIN SPDD_REPORTE_ENTIDAD entidad "+
        "ON entidad.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD "+
        "INNER JOIN SPDD_BP_PROY_INV_ESPECIF proyecto_objetivo_especifico "+
        "ON proyecto_objetivo_especifico.ID_PROY_INVERSION = "+
        "proyecto_inversion.ID_PROY_INVERSION "+
        "INNER JOIN SPDD_BP_PROY_INV_META_PLAN meta_plan "+
        "ON meta_plan.ID_PROY_OBJ_ESPECIF = "+
        "proyecto_objetivo_especifico.ID_PROY_OBJ_ESPECIF  "+
        "INNER JOIN SPDD_PDD_META_PRODUCTO meta_producto "+
        "ON meta_producto.ID_META_PRODUCTO = meta_plan.ID_META_PRODUCTO "+
        "INNER JOIN SPDD_PA_ACT_UBICACION_HIS ubic_his "+
        "ON meta_producto.ID_META_PRODUCTO = ubic_his.ID_META_PLAN "+
        "WHERE PDD_NIVELES.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "AND PDL_NIVELES.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "AND (PDD_NIVELES.ID_SUBNIVEL2 = proy_atrib_pdd.ID_ATRIBUTO "+
        "OR (proy_atrib_pdl.ID_ATRIBUTO = PDL_NIVELES.ID_SUBNIVEL2 AND "+
        "PDD_NIVELES.COD_SUBNIVEL2 = PDL_NIVELES.COD_SUBNIVEL2)) "+
        "AND proyecto_inversion.VERSION = (SELECT MAX(VERSION) FROM "+
        "SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = proyecto_inversion.CODIGO AND "+
        "CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD AND ACTUALIZADO = 0) "+
        "AND (ubic_his.VERSION IN (:version) OR ubic_his.ID_VALIDACION IN (:validacion)) "+
        "AND (meta_producto.ID_META_PRODUCTO =:idMeta OR :idMeta =0) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL1 = :nivel1 OR 0 = :nivel1) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL2 = :nivel2 OR 0 = :nivel2) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL3 = :nivel3 OR 0 = :nivel3) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL4 = :nivel4 OR 0 = :nivel4) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL5 = :nivel5 OR 0 = :nivel5) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL6 = :nivel6 OR 0 = :nivel6) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL7 = :nivel7 OR 0 = :nivel7) "+
        "ORDER BY ubicacion", 
        nativeQuery=true)
        List<Integer> consultarPaUiIdUbicacionPDHistorico(
        @Param("idPlanDesarrollo") String idPlanDesarrollo,
        @Param("idMeta") String idMeta,
        @Param("nivel1") String nivel1,
        @Param("nivel2") String nivel2,
        @Param("nivel3") String nivel3,
        @Param("nivel4") String nivel4,
        @Param("nivel5") String nivel5,
        @Param("nivel6") String nivel6,
        @Param("nivel7") String nivel7,
        @Param("version") List<Long> version,
        @Param("validacion") List<Long> validacion);


    /**
     * Metodo que permite obtener id de ubicaciones actual reporte por plan de desarrollo Actual
     * @param idPlanDesarrollo String que representa el id de plan de desarrollo para filtrar
     * @param idMeta           String que representa el id de meta para filtrar
     * @param nivel1           String que representa el nivel tipo 1 para filtrar
     * @param nivel2           String que representa el nivel tipo 2 para filtrar
     * @param nivel3           String que representa el nivel tipo 3 para filtrar
     * @param nivel4           String que representa el nivel tipo 4 para filtrar
     * @param nivel5           String que representa el nivel tipo 5 para filtrar
     * @param nivel6           String que representa el nivel tipo 6 para filtrar
     * @param nivel7           String que representa el nivel tipo 7 para filtrar
     * @return una lista de objetos con informacion encontrada
     */
        @Query(value="SELECT DISTINCT ubic_his.ID_PA_UBICACION AS ubicacion "+
        "FROM (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS "+
        "COD_NIVEL, fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1 , "+
        "fatri1.NUMERO AS COD_SUBNIVEL1, "+
        "(CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2, fatri2.ID_ATRIBUTO AS ID_SUBNIVEL2, "+
        "(CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2, "+
        "fatri2.NUMERO AS COD_SUBNIVEL2, "+
        "(CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS "+
        "NIVEL3, "+
        "(CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "+
        "(CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS "+
        "NIVEL4, "+
        "(CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "+
        "(CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS "+
        "NIVEL5, "+
        "(CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "+
        "(CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS "+
        "NIVEL6, "+
        "(CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "+
        "(CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS "+
        "NIVEL7, "+
        "(CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "+
        "FROM SPDD_PDD_NIVEL fnivel "+
        "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL "+
        "LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL "+
        "WHERE fnivel.ID_PLAN_DESARROLLO = :idPlanDesarrollo) PDD_NIVELES, "+
        "(SELECT PDL.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS "+
        "COD_NIVEL, fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1 , fatri1.NUMERO AS COD_SUBNIVEL_1, "+
        "(CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2, "+
        "(CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2, "+
        "fatri2.NUMERO AS COD_SUBNIVEL2,fatri2.ID_ATRIBUTO AS ID_SUBNIVEL2,(CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3, "+
        "(CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, "+
        "(CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4, "+
        "(CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, "+
        "(CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5, "+
        "(CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, "+
        "(CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6, "+
        "(CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, "+
        "(CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "+
        "(CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7 "+
        "FROM SPDD_PDL_NIVEL fnivel INNER JOIN SPDD_PDL PDL ON PDL.ID_PLAN_LOCAL = fnivel.ID_PLAN_LOCAL "+
        "INNER JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PDL.ID_PLAN_DESARROLLO INNER JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDL_NIVEL = "+
        "fatri1.ID_PDL_NIVEL LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel2 ON fatri2.ID_PDL_NIVEL = fnivel2.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = "+
        "fatri3.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel3 ON fatri3.ID_PDL_NIVEL = fnivel3.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = "+
        "fatri4.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel4 ON fatri4.ID_PDL_NIVEL = fnivel4.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = "+
        "fatri5.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel5 ON fatri5.ID_PDL_NIVEL = fnivel5.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = "+
        "fatri6.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel6 ON fatri6.ID_PDL_NIVEL = fnivel6.ID_PDL_NIVEL "+
        "LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = "+
        "fatri7.ID_ATRIBUTO_PADRE "+
        "LEFT JOIN SPDD_PDL_NIVEL fnivel7 ON fatri7.ID_PDL_NIVEL = fnivel7.ID_PDL_NIVEL ) "+
        "PDL_NIVELES, "+
        "SPDD_PDD pdd "+
        "INNER JOIN SPDD_BP_PROYECTO_INVERSION proyecto_inversion "+
        "ON proyecto_inversion.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "LEFT JOIN SPDD_BP_PROY_INV_ATRIB_PDL proy_atrib_pdl "+
        "ON proyecto_inversion.ID_PROY_INVERSION = proy_atrib_pdl.ID_PROY_INVERSION "+
        "LEFT JOIN SPDD_BP_PROY_INV_ATRIB_PDD proy_atrib_pdd "+
        "ON proyecto_inversion.ID_PROY_INVERSION = "+
        "proy_atrib_pdd.ID_PROY_INVERSION "+
        "INNER JOIN SPDD_REPORTE_ENTIDAD entidad "+
        "ON entidad.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD "+
        "INNER JOIN SPDD_BP_PROY_INV_ESPECIF proyecto_objetivo_especifico "+
        "ON proyecto_objetivo_especifico.ID_PROY_INVERSION = "+
        "proyecto_inversion.ID_PROY_INVERSION "+
        "INNER JOIN SPDD_BP_PROY_INV_META_PLAN meta_plan "+
        "ON meta_plan.ID_PROY_OBJ_ESPECIF = "+
        "proyecto_objetivo_especifico.ID_PROY_OBJ_ESPECIF "+
        "INNER JOIN SPDD_PDD_META_PRODUCTO meta_producto "+
        "ON meta_producto.ID_META_PRODUCTO = meta_plan.ID_META_PRODUCTO "+
        "INNER JOIN SPDD_PA_ACT_UBICACION ubic_his "+
        "ON meta_producto.ID_META_PRODUCTO = ubic_his.ID_META_PLAN "+
        "WHERE PDD_NIVELES.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "AND PDL_NIVELES.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "+
        "AND (PDD_NIVELES.ID_SUBNIVEL2 = proy_atrib_pdd.ID_ATRIBUTO "+
        "OR (proy_atrib_pdl.ID_ATRIBUTO = PDL_NIVELES.ID_SUBNIVEL2 AND "+
        "PDD_NIVELES.COD_SUBNIVEL2 = PDL_NIVELES.COD_SUBNIVEL2)) "+
        "AND proyecto_inversion.VERSION = (SELECT MAX(VERSION) FROM "+
        "SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = proyecto_inversion.CODIGO AND "+
        "CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD AND ACTUALIZADO = 0) "+
        "AND (meta_producto.ID_META_PRODUCTO = :idMeta OR :idMeta =0) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL1 = :nivel1 OR 0 = :nivel1 ) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL2 = :nivel2 OR 0 = :nivel2 ) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL3 = :nivel3 OR 0 = :nivel3 ) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL4 = :nivel4 OR 0 = :nivel4 ) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL5 = :nivel5 OR 0 = :nivel5 ) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL6 = :nivel6 OR 0 = :nivel6 ) "+
        "AND (PDD_NIVELES.COD_SUBNIVEL7 = :nivel7 OR 0 = :nivel7 ) "+
        "ORDER BY ubicacion", 
        nativeQuery=true)
        List<Integer> consultarPaUiIdUbicacionPDActual(
        @Param("idPlanDesarrollo") String idPlanDesarrollo,
        @Param("idMeta") String idMeta,
        @Param("nivel1") String nivel1,
        @Param("nivel2") String nivel2,
        @Param("nivel3") String nivel3,
        @Param("nivel4") String nivel4,
        @Param("nivel5") String nivel5,
        @Param("nivel6") String nivel6,
        @Param("nivel7") String nivel7);


    /**
     * Metodo que permite obtener codigo y tipo de ubicaciones por id de ubicacion
     * @param idUbicacion Lista de tipo long con los id de plan de desarrollo para filtrar
     * @return una lista de objetos con informacion encontrada
     */
    @Query( value="WITH TBL_UBI AS (" +
            "    SELECT TO_NUMBER(REGEXP_SUBSTR(:concatenados, '[^,]+', 1, LEVEL)) AS VALOR " +
            "    FROM DUAL " +
            "    CONNECT BY LEVEL <= LENGTH(:concatenados) - LENGTH(REPLACE(:concatenados, ',', '')) + 1" +
            ")" +
            "SELECT * FROM "
        +" (SELECT DISTINCT UBI.ID_PA_UBICACION, TX.COD_UBICACION, 'pg' AS TIPO "
        +" FROM SPDD_PA_ACT_UBICACION UBI "
        +" INNER JOIN SPDD_GEO_UBICACION_PG_ACT_TX TX ON TX.COD_ACTIVITY = "
        +" UBI.ID_PA_UBICACION "
        +" UNION ALL "
        +" SELECT DISTINCT UBI.ID_PA_UBICACION, TX.COD_UBICACION, 'pt' AS TIPO "
        +" FROM SPDD_PA_ACT_UBICACION UBI "
        +" INNER JOIN SPDD_GEO_UBICACION_PT_ACT_TX TX ON TX.COD_ACTIVITY = "
        +" UBI.ID_PA_UBICACION "
        +" UNION ALL "
        +" SELECT DISTINCT UBI.ID_PA_UBICACION, TX.COD_UBICACION, 'pl' AS TIPO "
        +" FROM SPDD_PA_ACT_UBICACION UBI "
        +" INNER JOIN SPDD_GEO_UBICACION_PL_ACT_TX TX ON TX.COD_ACTIVITY = "
        +" UBI.ID_PA_UBICACION) "
        +" WHERE EXISTS(SELECT 1 FROM TBL_UBI WHERE TBL_UBI.VALOR = ID_PA_UBICACION) ",
        nativeQuery=true)
        List<Object> consultarPaUiCodUbicacion(
        @Param("concatenados") String concatenados);
}
