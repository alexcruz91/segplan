package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvMetaPlanServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvMetaPlanRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMetaPlan;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvMetaPlan
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
@Service
public class BpProyInvMetaPlanRepo extends OperacionesBasicasFacade<BpProyInvMetaPlan, Long> implements IBpProyInvMetaPlanServiceRepo, Serializable {

    @Autowired
    IBpProyInvMetaPlanRepo bpProyInvMetaPlanRepository;

    @Override
    public CrudRepository<BpProyInvMetaPlan, Long> getRepo() {
        return bpProyInvMetaPlanRepository;
    }

    @Override
    public List<BpProyInvMetaPlan> obtenerTodosPorIdProyObjEspecif(Long idProyObjEspecif) {
        return bpProyInvMetaPlanRepository.obtenerTodosPorIdProyObjEspecif(idProyObjEspecif);
    }

    @Override
    public BpProyInvMetaPlan obtenerPorIdProyObjEspecifYIdMetaProducto(Long idProyObjEspecif, Long idMetaProducto) {
        return bpProyInvMetaPlanRepository.obtenerPorIdProyObjEspecifYIdMetaProducto(idProyObjEspecif, idMetaProducto);
    }

    @Override
    public List<BpProyInvMetaPlan> obtenerTodosPorIdMetaProducto(Long idMetaProducto) {
        return bpProyInvMetaPlanRepository.obtenerTodosPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public List<BpProyInvMetaPlan> obtenerTodosPorIdProyInversion(Long idProyInversion) {
        return bpProyInvMetaPlanRepository.obtenerTodosPorIdProyInversion(idProyInversion);
    }

    @Override
    public List<BpProyInvMetaPlan> consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(Long idProyObjEspecif, Long idMetaProducto, Long idProyMetaPlan) {
        return bpProyInvMetaPlanRepository.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(idProyObjEspecif, idMetaProducto, idProyMetaPlan);
    }
}
