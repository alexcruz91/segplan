package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteSectorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de eliminacion para los reportes de sector
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
public interface IReporteSectorAdministracionEliminar {

    /**
     * Elimina un registro de reporte sector
     *
     * @param reporte DTO con datos necesarios para eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO eliminarReporteSector(ReporteSectorDTO reporte) throws SpddExceptions;

}
