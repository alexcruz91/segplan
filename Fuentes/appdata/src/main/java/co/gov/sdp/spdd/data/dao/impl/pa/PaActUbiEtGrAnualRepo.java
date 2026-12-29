package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiEtGrAnualServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiEtGrAnualRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtGrAnual;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiEtGrAnual
 *
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/2020
 */
@Service
public class PaActUbiEtGrAnualRepo extends OperacionesBasicasFacade<PaActUbiEtGrAnual, Long>
        implements IPaActUbiEtGrAnualServiceRepo, Serializable {

    @Autowired
    IPaActUbiEtGrAnualRepo paActUbiEtGrAnualRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaActUbiEtGrAnual, Long> getRepo() {
        return paActUbiEtGrAnualRepo;
    }

    @Override
    public List<PaActUbiEtGrAnual> obtenerAnualidadGrupoPorUbicacion(Long idPaUbicacion) {

        return paActUbiEtGrAnualRepo.obtenerAnualidadGrupoPorUbicacion(idPaUbicacion);
    }

    @Override
    public PaActUbiEtGrAnual obtenerPorIdEtGrupoYVigencia(Long idEtGrupo, Long vigencia) {
        return paActUbiEtGrAnualRepo.obtenerPorIdEtGrupoYVigencia(idEtGrupo, vigencia);
    }

    @Override
    public List<PaActUbiEtGrAnual> obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(Long idEtGrupo) throws SpddExceptions {
        return paActUbiEtGrAnualRepo.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(idEtGrupo);
    }

}
