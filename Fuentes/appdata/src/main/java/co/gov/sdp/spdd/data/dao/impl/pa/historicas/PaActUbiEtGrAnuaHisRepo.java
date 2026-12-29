package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiEtGrAnuaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiEtGrAnuaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtGrAnuaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiEtGrAnuaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiEtGrAnuaHisRepo extends OperacionesBasicasFacade<PaActUbiEtGrAnuaHis, Long>
        implements IPaActUbiEtGrAnuaHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiEtGrAnuaHisRepo paActUbiEtGrAnualRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaActUbiEtGrAnuaHis, Long> getRepo() {
        return paActUbiEtGrAnualRepo;
    }

    @Override
    public List<PaActUbiEtGrAnuaHis> obtenerAnualidadGrupoPorUbicaciónHis(Long idPaUbicacion) {

        return paActUbiEtGrAnualRepo.obtenerAnualidadGrupoPorUbicacionHis(idPaUbicacion);
    }

    @Override
    public PaActUbiEtGrAnuaHis obtenerPorIdEtGrupoYVigenciaHis(Long idEtGrupo, Long vigencia) {
        return paActUbiEtGrAnualRepo.obtenerPorIdEtGrupoYVigenciaHis(idEtGrupo, vigencia);
    }

    @Override
    public List<PaActUbiEtGrAnuaHis> obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(Long idEtGrupo, Long idPlanAperturaAnterior) throws SpddExceptions {
        return paActUbiEtGrAnualRepo.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(idEtGrupo, idPlanAperturaAnterior);
    }

}
