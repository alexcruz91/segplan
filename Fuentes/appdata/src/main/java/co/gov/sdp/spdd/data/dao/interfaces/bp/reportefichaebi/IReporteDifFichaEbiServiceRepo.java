package co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.bp.reporteebi.ReporteDifFichaEbi;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Reporte DifFicha que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
public interface IReporteDifFichaEbiServiceRepo extends IOperacionesBasicasFacade<ReporteDifFichaEbi, Long>, Serializable {

	/**
	 * Metodo que permite guardar toda los elementos de la lista
	 * @param reporteDifFichaEbi List que contien una lista de registros de ReporteDifFichaEbi
	 */
	void guardarLista(List<ReporteDifFichaEbi> reporteDifFichaEbi);

	/**
	 * Metodo que permite borrar el reporte anterior
	 * @param codigo           Long que representa el codigo del proyecto
	 * @param ultimaVersion	   Long que representa a la ultima version de la planificacion
	 * @param penultimaVersion Long que representa a la penultima version de la planificacion
	 * @param codEntidad	   String que identifica a la entidad
	 */
	void borrarReporteAnterior(Long codigo, Long ultimaVersion, Long penultimaVersion, String codEntidad);

}
