package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAvanceRecursoProyPlServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IPaAvanceRecursoProyPlRepo;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaAvanceRecursoProyPl
 *
 * @author Freddy Sabogal
 * @version 1.0 10/08/2022
 */
@Service
public class PaAvanceRecursoProyPlRepo extends OperacionesBasicasFacade<PaAvanceRecursoProyPl, Long> implements IPaAvanceRecursoProyPlServiceRepo, Serializable {

    @Autowired
    private IPaAvanceRecursoProyPlRepo iPaAvanceRecursoProyPlRepo;

    private static final long serialVersionUID = 1L;

    @Override
    public CrudRepository<PaAvanceRecursoProyPl, Long> getRepo() {
        return iPaAvanceRecursoProyPlRepo;
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(List<Long> idGeoUbiPl) {
        return iPaAvanceRecursoProyPlRepo.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(idGeoUbiPl);
    }
}
