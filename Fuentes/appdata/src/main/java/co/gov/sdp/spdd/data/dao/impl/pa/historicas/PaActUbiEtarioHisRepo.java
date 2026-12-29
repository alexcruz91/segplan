package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiEtarioHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiEtarioHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiEtarioHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiEtarioHisRepo extends OperacionesBasicasFacade<PaActUbiEtarioHis, Long>
        implements IPaActUbiEtarioHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiEtarioHisRepo paActUbiEtarioRepository;

    @Override
    public CrudRepository<PaActUbiEtarioHis, Long> getRepo() {
        return paActUbiEtarioRepository;
    }

    @Override
    public List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdUbicacionHis(Long idPaUbicacion) {
        return paActUbiEtarioRepository.obtenerGrupoEtarioPorIdUbicacionHis(idPaUbicacion);
    }

    @Override
    public List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdPaActividadHis(Long idPaActividad) {

        return paActUbiEtarioRepository.obtenerGrupoEtarioPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioHis(Long idPaActividad, Long idPoblacion, Long idPlanAperturaAnterior) {

        return paActUbiEtarioRepository.obtenerTotalPorActividadYGrupoEtarioHis(idPaActividad, idPoblacion, idPlanAperturaAnterior);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSegHis(Long idPaActividad, Long idPoblacion) {

        return paActUbiEtarioRepository.obtenerTotalPorActividadYGrupoEtarioSegHis(idPaActividad, idPoblacion);
    }

    @Override
    public List<PaActUbiEtarioHis> obtenerGrupoEtarioPorActividadHis(Long idActividad) {
        return paActUbiEtarioRepository.obtenerGrupoEtarioPorActividadHis(idActividad);
    }

    @Override
    public PaActUbiEtarioHis obtenerPorIdUbiEtarioYValidacion(Long idUbiEtario, Long idPlanValidacionAnterior) {
        return paActUbiEtarioRepository.obtenerPorIdUbiEtarioYValidacion(idUbiEtario, idPlanValidacionAnterior);
    }
}
