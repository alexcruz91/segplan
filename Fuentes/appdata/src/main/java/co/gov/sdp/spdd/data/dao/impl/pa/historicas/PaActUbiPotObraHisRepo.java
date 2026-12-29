package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiPotObraHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiPotObraHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPotObraHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiPotObraHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiPotObraHisRepo extends OperacionesBasicasFacade<PaActUbiPotObraHis, Long>
        implements IPaActUbiPotObraHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiPotObraHisRepo IPaActUbiPotObraRepository;

    @Override
    public CrudRepository<PaActUbiPotObraHis, Long> getRepo() {

        return IPaActUbiPotObraRepository;
    }

    @Override
    public List<PaActUbiPotObraHis> obtenerPorIdNivelHis(Long idNivel) {

        List<PaActUbiPotObraHis> lista = IPaActUbiPotObraRepository.obtenerPorIdNivelHis(idNivel);

        return lista;
    }

    @Override
    public PaActUbiPotObraHis obtenerPorIdPaUbicacionHis(Long idPaUbicacion, Long idPiObraPot) {
        return IPaActUbiPotObraRepository.obtenerPorIdPaUbicacionHis(idPaUbicacion, idPiObraPot);
    }

    @Override
    public List<PaActUbiPotObraHis> obtenerPorIdPaActUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) {

        return IPaActUbiPotObraRepository.obtenerPorIdPaActUbicacionHis(idPaUbicacion,idPlanAperturaAnterior);
    }

    @Override
    public List<PaActUbiPotObraHis> obtenerTodosPorIdPaActividadHis(Long idPaActividad) {

        return IPaActUbiPotObraRepository.obtenerPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public List<PaActUbiPotObraHis> consultarPaActUbiPotObraPorIdPiObraPotHis(Long idPiObraPot) {
        return IPaActUbiPotObraRepository.consultarPaActUbiPotObraPorIdPiObraPotHis(idPiObraPot);
    }
}
