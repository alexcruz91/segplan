package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiPoliticaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiPoliticaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoliticaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiPoliticaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiPoliticaHisRepo extends OperacionesBasicasFacade<PaActUbiPoliticaHis, Long>
        implements IPaActUbiPoliticaHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiPoliticaHisRepo iPaActUbiPoliticaRepo;

    @Override
    public List<PaActUbiPoliticaHis> obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior) {
        return iPaActUbiPoliticaRepo.obtenerTodosPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public CrudRepository<PaActUbiPoliticaHis, Long> getRepo() {
        return iPaActUbiPoliticaRepo;
    }

    @Override
    public PaActUbiPoliticaHis obtenerPorIdProyPoliticaYIdPaUbicacionHis(Long idProyPolitica, Long idPaUbicacion) {
        return iPaActUbiPoliticaRepo.obtenerPorIdProyPoliticaYIdPaUbicacionHis(idProyPolitica, idPaUbicacion);

    }

    @Override
    public List<PaActUbiPoliticaHis> consultarPaActUbiPoliticaPorPoliticaHis(Long idProyPolitica) {
        return iPaActUbiPoliticaRepo.consultarPaActUbiPoliticaPorPoliticaHis(idProyPolitica);
    }

    @Override
    public List<PaActUbiPoliticaHis> obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(Long idPaActividad) {
        return iPaActUbiPoliticaRepo.obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(idPaActividad);
    }
}
