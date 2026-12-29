package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAvanceRecursoProyPgServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IPaAvanceRecursoProyPgRepo;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaAvanceRecursoProyPg
 *
 * @author Freddy Sabogal
 * @version 1.0 10/08/2022
 */
@Service
public class PaAvanceRecursoProyPgRepo extends OperacionesBasicasFacade<PaAvanceRecursoProyPg, Long> implements IPaAvanceRecursoProyPgServiceRepo, Serializable {

    @Autowired
    private IPaAvanceRecursoProyPgRepo iPaAvanceRecursoProyPgRepo;

    private static final long serialVersionUID = 1L;

    @Override
    public CrudRepository<PaAvanceRecursoProyPg, Long> getRepo() {
        return iPaAvanceRecursoProyPgRepo;
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(List<Long> idGeoUbiPg) {
        return iPaAvanceRecursoProyPgRepo.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(idGeoUbiPg);
    }
}
