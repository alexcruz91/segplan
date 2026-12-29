package co.gov.sdp.spdd.data.dao.impl.bp.reportefichaebi;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IReporteDifFichaEbiServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.reporteebi.IEbiIdentificacionProyectoRepo;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ReporteDifFichaEbi;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * el modulo de Reporte Dif Ficha Ebi
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
@Service
public class ReporteDifFichaEbiServiceRepo extends OperacionesBasicasFacade<ReporteDifFichaEbi, Long> implements IReporteDifFichaEbiServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;

    @Autowired
    IEbiIdentificacionProyectoRepo ebiIdentificacionProyectoRepo;

    @Override
    public CrudRepository<ReporteDifFichaEbi, Long> getRepo() {
        return ebiIdentificacionProyectoRepo;
    }

    @Override
    public void guardarLista(List<ReporteDifFichaEbi> reporteDifFichaEbi) {
        if (reporteDifFichaEbi != null && !reporteDifFichaEbi.isEmpty()) {
            ebiIdentificacionProyectoRepo.saveAll(reporteDifFichaEbi);
        }
    }

    @Override
    public void borrarReporteAnterior(Long codigo, Long ultimaVersion, Long penultimaVersion, String codEntidad) {
        ebiIdentificacionProyectoRepo.borrarReporteAnterior(codigo, ultimaVersion, penultimaVersion, codEntidad);
    }

}
