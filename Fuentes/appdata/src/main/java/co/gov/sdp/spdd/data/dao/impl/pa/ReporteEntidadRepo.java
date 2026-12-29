package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IReporteEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IReporteEntidadRepo;
import co.gov.sdp.spdd.data.model.pa.ReporteEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad ReporteEntidad
 *
 * @author Freddy Sabogal
 * @version 1.0 06/05/2022
 */
@Service
public class ReporteEntidadRepo extends OperacionesBasicasFacade<ReporteEntidad, String> implements IReporteEntidadServiceRepo, Serializable {

    @Autowired
    IReporteEntidadRepo reporteEntidadRepo;

    @Override
    public CrudRepository<ReporteEntidad, String> getRepo() {
        return reporteEntidadRepo;
    }

    @Override
    public void eliminarTodos() {
        reporteEntidadRepo.eliminarTodos();
    }
}
