package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiEtarioServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiEtarioRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad PaActUbiEtario
 *
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/2020
 */
@Service
public class PaActUbiEtarioRepo extends OperacionesBasicasFacade<PaActUbiEtario, Long> implements IPaActUbiEtarioServiceRepo, Serializable {

    @Autowired
    IPaActUbiEtarioRepo paActUbiEtarioRepository;

    @Override
    public CrudRepository<PaActUbiEtario, Long> getRepo() {
        return paActUbiEtarioRepository;
    }

    @Override
    public List<PaActUbiEtario> obtenerGrupoEtarioPorIdUbicacion(Long idPaUbicacion) {
        return paActUbiEtarioRepository.obtenerGrupoEtarioPorIdUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiEtario> obtenerGrupoEtarioPorIdPaActividad(Long idPaActividad) {

        return paActUbiEtarioRepository.obtenerGrupoEtarioPorIdPaActividad(idPaActividad);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion) {

        return paActUbiEtarioRepository.obtenerTotalPorActividadYGrupoEtario(idPaActividad, idPoblacion);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSeg(Long idPaActividad, Long idPoblacion) {

        return paActUbiEtarioRepository.obtenerTotalPorActividadYGrupoEtarioSeg(idPaActividad, idPoblacion);
    }

    @Override
    public List<PaActUbiEtario> obtenerGrupoEtarioPorActividad(Long idActividad) {
        return paActUbiEtarioRepository.obtenerGrupoEtarioPorActividad(idActividad);
    }

    @Override
    public List<PaActUbiEtarioSeg> obtenerGrupoEtarioSegPorIdUbicacion(Long idPaUbicacion) {
        return paActUbiEtarioRepository.obtenerGrupoEtarioSegPorIdUbicacion(idPaUbicacion);
    }

    @Override
    public void eliminarPaActUbiEtarioSegPorId(Long idUbiEtario) {
        paActUbiEtarioRepository.eliminarPaActUbiEtarioSegPorId(idUbiEtario);
    }

    @Override
    public void eliminarEtarAnualSegPorUbiEtarioSeg(Long idUbiEtario) {
        paActUbiEtarioRepository.eliminarEtarAnualSegPorUbiEtarioSeg(idUbiEtario);
    }

    @Override
    public void eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(Long idUbiEtario) {
        paActUbiEtarioRepository.eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(idUbiEtario);
    }

    @Override
    public void eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(Long idUbiEtario) {
        paActUbiEtarioRepository.eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(idUbiEtario);
    }
}
