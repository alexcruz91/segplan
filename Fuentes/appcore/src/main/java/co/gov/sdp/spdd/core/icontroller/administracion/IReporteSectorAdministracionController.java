package co.gov.sdp.spdd.core.icontroller.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteSectorDTO;

/**
 * Interfaz del controlador ReporteSectorAdministracionController donde se establece
 * los metodos a usar en el proyecto
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
public interface IReporteSectorAdministracionController {
	
	/**
	 * Registra un ReporteSector y notifica por correo al responsable
	 * @param reporte Objeto con los datos que se van a registrar
	 * @return La respuesta de la acción realizada
	 */
	GenericoDTO registrarReporteSector(ReporteSectorDTO reporte);
	
	/**
	 * Actualiza los datos de un ReporteSector y notifica por correo al responsable
	 * @param reporte Objeto con los datos que se van a actualizar
	 * @return La respuesta de la acción realizada
	 */
	GenericoDTO actualizarReporteSector(ReporteSectorDTO reporte);
	
	/**
	 * Elimina un ReporteSector y notifica por correo al responsable
	 * @param reporte Objeto con los datos que se van a eliminar
	 * @return un objeto de tipo GenericoDTO con la informacion correspodiente al filtro o paginado
	 */
	GenericoDTO eliminarReporteSector(ReporteSectorDTO reporte);

}
