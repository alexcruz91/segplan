package co.gov.sdp.spdd.core.icontroller.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;

/**
 * Interfaz del controlador ReporteEntidadAdministracionController donde se establece
 * los metodos a usar en el proyecto
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
public interface IReporteEntidadAdministracionController {
	
	/**
	 * Registra un ReporteEntidad y notifica por correo al responsable
	 * @param reporte Objeto con los datos que se van a registrar
	 * @return La respuesta de la acción realizada
	 */
	GenericoDTO registrarReporteEntidad(ReporteEntidadDTO reporte);
	
	/**
	 * Actualiza los datos de un ReporteEntidad y notifica por correo al responsable
	 * @param reporte Objeto con los datos que se van a actualizar
	 * @return La respuesta de la acción realizada
	 */
	GenericoDTO actualizarReporteEntidad(ReporteEntidadDTO reporte);
	
	/**
	 * Elimina un ReporteEntidad y notifica por correo al responsable
	 * @param reporte Objeto con los datos que se van a eliminar
	 * @return un objeto de tipo GenericoDTO con la informacion correspodiente al filtro o paginado
	 */
	GenericoDTO eliminarReporteEntidad(ReporteEntidadDTO reporte);

}
