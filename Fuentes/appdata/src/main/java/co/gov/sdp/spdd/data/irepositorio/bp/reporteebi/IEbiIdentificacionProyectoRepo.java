package co.gov.sdp.spdd.data.irepositorio.bp.reporteebi;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ReporteDifFichaEbi;

/**
 * Interface de repo que esta relacionado a Ebi Identificacion Proyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 08/05/21
 */
@Repository
public interface IEbiIdentificacionProyectoRepo  extends CrudRepository<ReporteDifFichaEbi, Long>{

	/**
	 * Metodo que permite borrar el reporte anterior
	 * @param codigo           Long que representa el codigo del proyecto
	 * @param ultimaVersion	   Long que representa a la ultima version de la planificacion
	 * @param penultimaVersion Long que representa a la penultima version de la planificacion
	 * @param codEntidad	   String que identifica a la entidad
	 */
	@Transactional
	@Modifying
	@Query("delete from ReporteDifFichaEbi r where r.codigo=:codigo and version1=:ultimaVersion and version2=:penultimaVersion and codigoEntidad=:codEntidad")
	void borrarReporteAnterior(@Param("codigo")Long codigo, @Param("ultimaVersion")Long ultimaVersion, 
			@Param("penultimaVersion")Long penultimaVersion, @Param("codEntidad")String codEntidad);

}
