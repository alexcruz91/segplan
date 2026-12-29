package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAvanceRecursoProyPtServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IPaAvanceRecursoProyPtRepo;
import co.gov.sdp.spdd.data.model.pa.PaAvanceRecursoProyPt;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaAvanceRecursoProyPt
 *
 * @author Freddy Sabogal
 * @version 1.0 10/08/2022
 */
@Service
public class PaAvanceRecursoProyPtRepo extends OperacionesBasicasFacade<PaAvanceRecursoProyPt, Long> implements IPaAvanceRecursoProyPtServiceRepo, Serializable {

    @Autowired
    private IPaAvanceRecursoProyPtRepo iPaAvanceRecursoProyPtRepo;

    private static final long serialVersionUID = 1L;

    @Override
    public CrudRepository<PaAvanceRecursoProyPt, Long> getRepo() {
        return iPaAvanceRecursoProyPtRepo;
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(List<Long> idGeoUbiPt) {
        return iPaAvanceRecursoProyPtRepo.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(idGeoUbiPt);
    }
}
