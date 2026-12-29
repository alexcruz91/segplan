package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de registro para los reportes de entidad
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
public interface IReporteEntidadAdministracionRegistrar {

    /**
     * registra un dato de reporte entidad
     *
     * @param reporte DTO con datos necesarios para registrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO registrarReporteEntidad(ReporteEntidadDTO reporte) throws SpddExceptions;
}
