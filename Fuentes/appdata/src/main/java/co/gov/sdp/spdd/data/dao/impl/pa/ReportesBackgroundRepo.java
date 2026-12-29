package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IReportesBackgroundServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IReportesBackgroundRepo;
import co.gov.sdp.spdd.data.model.pa.ReportesBackground;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.io.Serializable;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ReportesBackground
 *
 * @author Freddy Sabogal
 * @version 1.0 25/11/2024
 */
@Service
public class ReportesBackgroundRepo extends OperacionesBasicasFacade<ReportesBackground, Long>
        implements IReportesBackgroundServiceRepo, Serializable {

    @Autowired
    IReportesBackgroundRepo iReportesBackgroundRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<ReportesBackground, Long> getRepo() {
        return iReportesBackgroundRepo;
    }

    @Override
    public void actualizarEstadosCleanReporteBackground() {
        iReportesBackgroundRepo.actualizarEstadosCleanReporteBackground();
    }

    @Override
    public boolean existeSolicitudEnProcesoReporteBackground(String usuarioDestinatario, String filtrosUtilizados) {
        return iReportesBackgroundRepo.existeSolicitudEnProcesoReporteBackground(usuarioDestinatario, filtrosUtilizados);
    }
}
