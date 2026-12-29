package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de eliminacion para los reportes de entidad
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
public interface IReporteEntidadAdministracionEliminar {

    /**
     * Elimina un registro de reporte entidad
     *
     * @param reporte DTO con datos necesarios para eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO eliminarReporteEntidad(ReporteEntidadDTO reporte) throws SpddExceptions;
}
