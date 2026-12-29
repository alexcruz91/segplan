package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFlujoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvFlujoRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvPoblacionRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvFlujo
 *
 * @author eleal@sumset.com
 * @version 1.0 23/06/2020
 */
@Service
public class BpProyInvFlujoRepo extends OperacionesBasicasFacade<BpProyInvFlujo, Long> implements IBpProyInvFlujoServiceRepo, Serializable {

    @Autowired
    IBpProyInvFlujoRepo bpProyInvFlujoRepository;

    @Override
    public CrudRepository<BpProyInvFlujo, Long> getRepo() {
        return bpProyInvFlujoRepository;
    }

    @Override
    public List<BpProyInvFlujo> obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idBpProyInvComponente)
            throws SpddExceptions {
        return bpProyInvFlujoRepository.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idBpProyInvComponente);
    }

    @Override
    public void eliminarTodos(List<BpProyInvFlujo> listaBpProyInvFlujo) throws SpddExceptions {
        bpProyInvFlujoRepository.deleteAll(listaBpProyInvFlujo);
    }

}
