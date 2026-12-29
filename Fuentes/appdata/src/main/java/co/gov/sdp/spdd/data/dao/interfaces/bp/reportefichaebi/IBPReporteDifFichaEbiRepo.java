package co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi;

/**
 * Interface de service repo que esta relacionado a BpReporte DifFicha que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
public interface IBPReporteDifFichaEbiRepo {

	/**
	 * Método que crea el reporte de diferencias entre dos versiones de fichas EBI
	 * @param codigoEntidad  String que identifica a la entidad
	 * @param codigo	     Long que representa el codigo del proyecto
	 * @param versionInicial String que representa la version inicial del proyecto
	 * @param versionFinal   String que representa la version final del proyecto
	 * @return un valor booleano dependiendo si se genera errores al crear el reporte
	 */
	boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal);

}
