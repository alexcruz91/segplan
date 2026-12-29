package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de modificicacion para los reportes de entidad
 *
 * @author Tatiana Vanessa huertas Bolaños
 * @version 1.0 14/04/2022
 */
public interface IReporteEntidadAdministracionModificar {

    /**
     * modifica un registro de reporte entidad
     *
     * @param reporte DTO con datos necesarios para modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO modificarReporteEntidad(ReporteEntidadDTO reporte) throws SpddExceptions;
}
