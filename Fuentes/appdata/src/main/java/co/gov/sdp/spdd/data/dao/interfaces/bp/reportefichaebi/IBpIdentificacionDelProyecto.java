package co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi;

import java.util.List;

import co.gov.sdp.spdd.data.model.bp.reporteebi.ReporteDifFichaEbi;
import co.gov.sdp.spdd.data.utils.reportefichaebi.SeccionesProyecto;

/**
 * Interface de service repo que esta relacionado a BpIndentificacion del proyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
public interface IBpIdentificacionDelProyecto {

	/**
	 * Método que consulta las diferentes secciones de la ficha EBI y las compara
	 * @param codigoEntidad	   String que identifica a la entidad
	 * @param codigo           Long que representa el codigo del proyecto
	 * @param ultimaVersion	   Long que representa a la ultima version de la planificacion
	 * @param penultimaVersion Long que representa a la penultima version de la planificacion
	 * @param vistaDatos	   String que representa la vista con los datos necesarios
	 * @param seccion	       Objeto tipo SeccionesProyecto que contiene la informacion para filtrar
	 * @return Lista que contiene las compararaciones entre los dos listados de campos
	 */
	List<ReporteDifFichaEbi> consultarSeccionesProyecto(String codigoEntidad,Long codigo, Long ultimaVersion, Long penultimaVersion, String vistaDatos, SeccionesProyecto seccion);

}
