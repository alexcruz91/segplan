package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IReporteEntidadServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IReporteSectorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IReporteEntidadRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IReporteSectorRepo;
import co.gov.sdp.spdd.data.model.pa.ReporteEntidad;
import co.gov.sdp.spdd.data.model.pa.ReporteSector;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad ReporteSector
 *
 * @author Freddy Sabogal
 * @version 1.0 06/05/2022
 */
@Service
public class ReporteSectorRepo extends OperacionesBasicasFacade<ReporteSector, String> implements IReporteSectorServiceRepo, Serializable {

    @Autowired
    IReporteSectorRepo reporteSectorRepo;

    @Override
    public CrudRepository<ReporteSector, String> getRepo() {
        return reporteSectorRepo;
    }

    @Override
    public void eliminarTodos() {
        reporteSectorRepo.eliminarTodos();
    }
}
