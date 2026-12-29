package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPReporteDifFichaEbiService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase que contiene los metodos y servicos para la administracion del reporte DifFicha
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */

@Service
public class BPReporteDifFichaEbiService implements IBPReporteDifFichaEbiService {


    @Autowired
    private ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ReportsComponent reportesComponent;

    /**
     * Método que crea el reporte de diferencias entre dos versiones de fichas EBI
     */
    @Override
    public boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal) throws SpddExceptions {
        return sessionFacadeBP.crearReporteDiferenciaFichaEbi(codigoEntidad, codigo, versionInicial, versionFinal);
    }


}
