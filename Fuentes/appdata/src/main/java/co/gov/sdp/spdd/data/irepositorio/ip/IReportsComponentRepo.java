package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pot;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Reports Component Repo de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/20
 */

public interface IReportsComponentRepo extends CrudRepository<Pdd, Long>, Serializable {

	/**
	 * Metodo que permite obtener la estructura con niveles del POT para poder mandejar los datos a nivel de reporte
	 * @param id long que contiene el id para filtrar la consulta
	 * @return una lista con el registro encontrado
	 */
	@Query(value = "SELECT p.id_pot p,r.id_rama_pot r, " + "n.numero_nivel n, " + "n.descripcion, "
			+ "n.id_nivel_padre, " + "n.id_nivel_pot, " + "r.nombre "
			+ "FROM SPDD_POT p, SPDD_POT_RAMA r, SPDD_POT_NIVEL n "
			+ "WHERE r.id_pot = p.id_pot AND r.id_rama_pot = n.id_rama_pot AND p.id_pot = ?1 "
			+ "START WITH n.id_nivel_padre is null "
			+ "CONNECT BY PRIOR n.id_nivel_pot = n.id_nivel_padre "
			+ "ORDER SIBLINGS BY r.id_rama_pot ", nativeQuery = true)
	List<Object[]> estructuraNivelPOT(Long id);

//----------------------------------------------------------------------------------------------
	/**
	 * Metodo que permite obtener los recursos de un pdd por nivel
	 * @param idPdd   Long que contiene el para id del plan de desarrollo filtrar la consulta
	 * @param idVersion String que contiene la version para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT pdd.id_plan_desarrollo,entidad.codigo_entidad, pddnvl.cod_nivel, pddnvl.descripcion, pddnvlatribentppi.vigencia, pddnvlatribentppi.monto  "
			+ "FROM spdd_pdd pdd  "
			+ "INNER JOIN spdd_pdd_nivel pddnvl ON pdd.id_plan_desarrollo = pddnvl.id_plan_desarrollo "
			+ "INNER JOIN spdd_pdd_nivel_atributo pddnvlatrib ON pddnvl.id_pdd_nivel = pddnvlatrib.id_pdd_nivel "
			+ "INNER JOIN spdd_pdd_nivel_atrib_ent_ppi pddnvlatribentppi ON pddnvlatrib.id_atributo = pddnvlatribentppi.id_atributo "
			+ "INNER JOIN spdd_entidad entidad ON pddnvlatribentppi.codigo_entidad = entidad.codigo_entidad "
			+ "WHERE (pddnvl.cod_nivel = 1 OR pddnvl.cod_nivel = 2) AND pdd.id_plan_desarrollo = :id AND (pdd.version LIKE :version AND pdd.version IS NOT NULL)", nativeQuery = true)
	List<Object[]> obtenerPddRecursosNivel(@Param("id") Long idPdd, @Param("version") String idVersion);

	/**
	 * Metodo que permite obtener los recursos de un pdd por nivel con versiones cerradas
	 * @param idPdd   Long que contiene el para id del plan de desarrollo filtrar la consulta
	 * @param version String que contiene la version para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT pddhis.id_plan_desarrollo,entidad.codigo_entidad, nvlhis.cod_nivel, nvlhis.descripcion, ppi.vigencia, ppi.monto "
			+ "FROM spdd_his_v_pdd pddhis  "
			+ "INNER JOIN spdd_his_v_pdd_nivel nvlhis ON pddhis.id_his_plan_desarrollo = nvlhis.id_his_plan_desarrollo "
			+ "INNER JOIN spdd_his_v_pdd_nivel_atributo nvlatribhis ON nvlhis.id_pdd_nivel = nvlatribhis.id_pdd_nivel "
			+ "INNER JOIN spdd_his_v_pdd_niv_atr_ent_ppi ppi ON nvlatribhis.id_atributo = ppi.id_atributo "
			+ "INNER JOIN spdd_entidad entidad ON entidad.codigo_entidad = ppi.codigo_entidad "
			+ "WHERE (nvlhis.cod_nivel = 1 OR nvlhis.cod_nivel = 2) AND pddhis.id_plan_desarrollo = :id AND (pddhis.version LIKE :version AND pddhis.version IS NOT NULL)", nativeQuery = true)
	List<Object[]> obtenerPddRecursosNivelHis(@Param("id") Long idPdd, @Param("version") String version);

	/**
	 * Metodo que permite obtener los recursos de un pdd por nivel con versiones cerradas
	 * @param idPdd   Long que contiene el para id del plan de desarrollo filtrar la consulta
	 * @param versionFnal String que contiene la version para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT pdd.id_plan_desarrollo, entidad.codigo_entidad, pdd.version, entidadanual.vigencia, entidadanual.valor  "
			+ "FROM spdd_pdd pdd "
			+ "INNER JOIN spdd_pdd_nivel nivel ON nivel.id_plan_desarrollo = pdd.id_plan_desarrollo "
			+ "INNER JOIN spdd_pdd_nivel_atributo atributo ON atributo.id_pdd_nivel = nivel.id_pdd_nivel "
			+ "INNER JOIN spdd_pdd_meta_resultado mr ON atributo.id_atributo = mr.id_proy_estrategico "
			+ "INNER JOIN spdd_pdd_meta_producto mp ON mp.id_meta_resultado = mr.id_meta_resultado "
			+ "INNER JOIN spdd_pdd_mp_entidad mpentidad ON mpentidad.id_meta_producto = mp.id_meta_producto "
			+ "INNER JOIN spdd_pdd_mp_entidad_anualizar entidadanual ON mpentidad.id_mp_entidad = entidadanual.id_mp_entidad "
			+ "INNER JOIN spdd_entidad entidad ON mpentidad.codigo_entidad = entidad.codigo_entidad "
			+ "WHERE pdd.id_plan_desarrollo = :idPdd AND (pdd.version LIKE :version OR pdd.version IS NOT NULL)", nativeQuery = true)
	List<Object[]> obtenerPddRecursosSector(@Param("idPdd") Long idPdd, @Param("version") String versionFnal);

	/**
	 * Metodo que permite obtener los recursos de un pdd por sector con una version cerrada
	 * @param idPdd       Long que contiene el para id del plan de desarrollo filtrar la consulta
	 * @param versionFnal String que contiene la version final para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT pdd.id_plan_desarrollo, entidad.codigo_entidad, pdd.version, entidadanual.vigencia, entidadanual.valor "
			+ "FROM spdd_his_v_pdd pdd "
			+ "INNER JOIN spdd_his_v_pdd_nivel nivel ON pdd.id_his_plan_desarrollo = nivel.id_his_plan_desarrollo "
			+ "INNER JOIN spdd_his_v_pdd_nivel_atributo atributo ON atributo.id_pdd_nivel = nivel.id_pdd_nivel "
			+ "INNER JOIN spdd_his_v_pdd_meta_resultado mr ON mr.id_proy_estrategico = atributo.id_atributo "
			+ "INNER JOIN spdd_his_v_pdd_meta_producto mp ON mr.id_meta_resultado = mp.id_meta_resultado "
			+ "INNER JOIN spdd_his_v_pdd_mp_entidad mpentidad ON mpentidad.id_meta_producto = mp.id_meta_producto "
			+ "INNER JOIN spdd_his_v_pdd_mp_ent_anual entidadanual ON mpentidad.id_mp_entidad = entidadanual.id_mp_entidad "
			+ "INNER JOIN spdd_entidad entidad ON entidad.codigo_entidad = mpentidad.codigo_entidad "
			+ "WHERE pdd.id_plan_desarrollo = :idPdd AND (pdd.version LIKE :version OR pdd.version IS NOT NULL)", nativeQuery = true)
	List<Object[]> obtenerPddRecursosSectorHis(@Param("idPdd") Long idPdd, @Param("version") String versionFnal);

	/**
	 * Metodo que permite obtener las metas resultados de ultimo nivel de un pdd
	 * @param idProyectoEstrategico Long que contiene el id para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT   " + 
			"mr.id_proy_estrategico, " + 
			"mr.complemento META_RESULTADO, " + 
			"mp.complemento META_PRODUCTO, " + 
			"indicador.origen ORIGEN_INDICADOR, " + 
			"mpentidad.codigo_entidad, " + 
			"prb.descripcion DES_PROBLE, " + 
			"TO_CHAR(prb.causas) CAU_PROBLE, " + 
			"prb.id_problematica ID_PROBLE, " + 
			"SUM(entidadanual.valor) VALOR_TOTAL " + 
			"FROM " + 
			"spdd_pdd_meta_resultado mr " + 
			"INNER JOIN spdd_pdd_meta_producto mp ON (mr.id_meta_resultado = mp.id_meta_resultado) " + 
			"LEFT JOIN spdd_pdd_prb_indicador prbindicador ON (mr.id_prob_ind = prbindicador.id_prob_ind) " + 
			"LEFT JOIN spdd_pdd_indicador indicador ON (prbindicador.id_indicador = indicador.id_indicador) " + 
			"LEFT JOIN spdd_pdd_problematica prb ON (prbindicador.id_problematica = prb.id_problematica) " + 
			"LEFT JOIN spdd_pdd_mp_entidad mpentidad ON (mp.id_meta_producto = mpentidad.id_meta_producto)  " + 
			"LEFT JOIN spdd_pdd_mp_entidad_anualizar entidadanual ON (mpentidad.id_mp_entidad = entidadanual.id_mp_entidad)  " + 
			"LEFT JOIN spdd_entidad entidad ON (entidad.codigo_entidad = mpentidad.codigo_entidad) " + 
			"WHERE " + 
			"mr.id_proy_estrategico = :idProyectoEstrategico " + 
			"GROUP BY  " + 
			"mr.id_proy_estrategico, " + 
			"mr.complemento,  " + 
			"mp.complemento, " + 
			"indicador.origen, " + 
			"mpentidad.codigo_entidad, " + 
			"prb.descripcion, " + 
			"prb.id_problematica, " + 
			"TO_CHAR(prb.causas)", nativeQuery = true)
	List<Object[]> obtenerMetaResultadoPorProyectoEstrategico(@Param("idProyectoEstrategico") Long idProyectoEstrategico);


	/**
	 * Metodo que me trae toda la info que se utiliza en el método de etructura pdd estructura pot
	 * @param idPot Long que representa el identificador del port a consultar
	 * @return una lista con la informacion obtenida
	 */
	@Query(value = "SELECT" + 
			" sp.nombre_plan," + 
			" spn.cod_nivel," + 
			" sp.id_plan_desarrollo," + 
			" sp.nombre_plan," + 
			" spna.proyecto_estrategico," + 
			" spmp.complemento," + 
			" spo.codigo," + 
			" spo.obra " + 
			" FROM SPDD_PDD sp" + 
			" INNER JOIN SPDD_PDD_NIVEL spn ON spn.id_plan_desarrollo=sp.id_plan_desarrollo" + 
			" INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna  ON spna.id_pdd_nivel=spn.id_pdd_nivel" + 
			" INNER JOIN SPDD_PDD_META_RESULTADO spmr  ON spmr.id_proy_estrategico=spna.id_atributo" + 
			" INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.id_meta_resultado=spmr.id_meta_resultado" + 
			" INNER JOIN SPDD_PDD_MP_ENTIDAD spme ON spme.id_meta_producto=spmp.id_meta_producto" + 
			" INNER JOIN SPDD_PDD_MP_ENTIDAD_POT spmep ON spmep.id_mp_entidad=spme.id_mp_entidad" + 
			" INNER JOIN SPDD_POT_OBRA spo ON spo.id_obra_proy_pot=spmep.id_obra_proy_pot" + 
			" INNER JOIN SPDD_POT_NIVEL spn1 ON spn1.id_nivel_pot=spo.id_nivel_pot" + 
			" INNER JOIN SPDD_POT_RAMA pr ON pr.id_rama_pot=spn1.id_rama_pot" + 
			" INNER JOIN SPDD_POT p ON p.id_pot=pr.id_pot" + 
			" WHERE spn1.es_obra=1 AND p.id_pot = :idPot", nativeQuery = true)
	List<Object[]> obtenerInfoEstructuraPddEstructuraPot(@Param("idPot") Long idPot);

	/**
	 * Metodo que permite obtener los meta resultados de ultimo nivel de un pdd con una version cerrada
	 * @param idProyectoEstrategico Long que contiene el id para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT   " + 
			"mr.id_proy_estrategico, " + 
			"mr.complemento META_RESULTADO, " + 
			"mp.complemento META_PRODUCTO, " + 
			"indicador.origen ORIGEN_INDICADOR, " + 
			"mpentidad.codigo_entidad, " + 
			"prb.descripcion DES_PROBLE, " + 
			"TO_CHAR(prb.causas) CAU_PROBLE, " + 
			"prb.id_problematica ID_PROBLE, " + 
			"SUM(entidadanual.valor) VALOR_TOTAL " + 
			"FROM " + 
			"spdd_pdd_meta_resultado mr " + 
			"INNER JOIN spdd_his_v_pdd_meta_producto mp ON (mr.id_meta_resultado = mp.id_meta_resultado) " + 
			"LEFT JOIN spdd_his_v_pdd_prb_indicador prbindicador ON (mr.id_prob_ind = prbindicador.id_prob_ind) " + 
			"LEFT JOIN spdd_his_v_pdd_indicador indicador ON (prbindicador.id_indicador = indicador.id_indicador) " + 
			"LEFT JOIN spdd_his_v_pdd_problematica prb ON (prbindicador.id_problematica = prb.id_problematica) " + 
			"LEFT JOIN spdd_his_v_pdd_mp_entidad mpentidad ON (mp.id_meta_producto = mpentidad.id_meta_producto)  " + 
			"LEFT JOIN spdd_his_v_pdd_mp_ent_anual entidadanual ON (mpentidad.id_mp_entidad = entidadanual.id_mp_entidad)  " + 
			"LEFT JOIN spdd_entidad entidad ON (entidad.codigo_entidad = mpentidad.codigo_entidad) " + 
			"WHERE " + 
			"mr.id_proy_estrategico = :idProyectoEstrategico " + 
			"GROUP BY  " + 
			"mr.id_proy_estrategico, " + 
			"mr.complemento,  " + 
			"mp.complemento, " + 
			"indicador.origen, " + 
			"mpentidad.codigo_entidad, " + 
			"prb.descripcion, " + 
			"prb.id_problematica, " + 
			"TO_CHAR(prb.causas) ", nativeQuery = true)
	List<Object[]> obtenerMetaResultadoPorProyectoEstrategicoHis(@Param("idProyectoEstrategico") Long idProyectoEstrategico);
	
	
	/**
	 * Metodo que permite obtener la estructura de los niveles del pdl por el identificador del pdl
	 * @param idPlanLocal Long que representa el identificador del plan local para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT pdl.id_plan_local, pdl.nombre_plan, nvl.cod_nivel, nvl.descripcion , nvlatr.id_atributo,  " + 
			"nvlatr.id_atributo_padre, nvlatr.denominacion,nvlatr.proyecto_estrategico, nvlatr.sum_pond " + 
			"FROM SPDD_PDL pdl " + 
			"INNER JOIN SPDD_PDL_NIVEL nvl ON pdl.id_plan_local = nvl.id_plan_local " + 
			"INNER JOIN SPDD_PDL_NIVEL_ATRIBUTO nvlatr ON nvl.id_pdl_nivel = nvlatr.id_pdl_nivel " + 
			"WHERE pdl.id_plan_local LIKE :idPlanLocal " + 
			"START WITH nvlatr.id_atributo_padre IS NULL " + 
			"CONNECT BY PRIOR nvlatr.id_atributo = nvlatr.id_atributo_padre", nativeQuery = true)
	List<Object[]> obtenerEstructuraNivelesPDLPorIdPDL(@Param("idPlanLocal")Long idPlanLocal);
	
	/**
	 *
	 * Metodo que permite obtener la estructura desde el meta resultado hasta entidad por id proyecto estrategico local
	 * @param idProyectoEstrategicoLocal Long que representa el identificador del plan local para filtrar la consulta
	 * @return una lista de objetos que contiene la inforacion filtrada
	 */
	@Query(value = "SELECT  mr.id_meta_resultado, mr.complemento, indicador.cod_indicador, indicador.nombre, " + 
			"mp1.id_meta_producto, mp1.complemento AS complementomp, indicadormp.cod_indicador AS cod_indicadormp, indicadormp.nombre AS nombreindicador, mpentidad.codigo_entidad, " + 
			"prbindicador.id_prob_ind, mpindicador.id_meta_prod_ind " + 
			"FROM spdd_pdd_mr_pdl mrpdl " + 
			"INNER JOIN spdd_pdd_meta_resultado mr ON mrpdl.id_meta_resultado = mr.id_meta_resultado " + 
			"INNER JOIN spdd_pdd_meta_producto mp1 ON mr.id_meta_resultado = mp1.id_meta_resultado " + 
			"INNER JOIN spdd_pdd_prb_indicador prbindicador ON mr.id_prob_ind = prbindicador.id_prob_ind " + 
			"INNER JOIN spdd_pdd_indicador indicador ON prbindicador.id_indicador = indicador.id_indicador " + 
			"INNER JOIN spdd_pdd_mp_indicador mpindicador ON mp1.id_meta_producto = mpindicador.id_meta_producto " + 
			"INNER JOIN spdd_pdd_indicador indicadormp ON mpindicador.id_indicador = indicadormp.id_indicador " + 
			"INNER JOIN spdd_pdd_mp_entidad mpentidad ON mp1.id_meta_producto = mpentidad.id_meta_producto " + 
			"INNER JOIN spdd_entidad entidad ON entidad.codigo_entidad = mpentidad.codigo_entidad " + 
			"WHERE mrpdl.id_proy_estrategico_local = :idProyectoEstrategicoLocal", nativeQuery = true)
	List<Object[]> obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(@Param("idProyectoEstrategicoLocal") Long idProyectoEstrategicoLocal);

}
