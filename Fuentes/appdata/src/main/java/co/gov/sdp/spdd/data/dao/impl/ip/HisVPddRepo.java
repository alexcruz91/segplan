package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPdd;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pdd general
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddRepo extends OperacionesBasicasFacade<HisVPdd, Long> implements IHisVPddServiceRepo, Serializable {

    @Autowired
    IHisVPddRepo iHisVPddRepo;

    @Override
    public CrudRepository<HisVPdd, Long> getRepo() {
        return iHisVPddRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPdd> lista) {
        iHisVPddRepo.saveAll(lista);
    }

    @Override
    public void guardarHistorico(Long idPlanDesarrollo, String version) throws SpddExceptions {
        iHisVPddRepo.guardarHistorico(idPlanDesarrollo, version);
    }

    @Override
    public List<HisVPdd> obtenerVersionesAsociadasAPDDPorIdPDD(Long idPlanDesarrollo) throws SpddExceptions {
        return iHisVPddRepo.obtenerVersionesAsociadasAPDDPorIdPDD(idPlanDesarrollo);
    }

    @Override
    public void copiaAPlanDeAccion(Long idPlanDesarrollo, String version) throws SpddExceptions {
        iHisVPddRepo.copiaAPlanDeAccion(idPlanDesarrollo, version);
    }

    @Override
    public HisVPdd consultarHisPddPorIdYversion(Long id, String version) throws SpddExceptions {
        return iHisVPddRepo.consultarHisPddPorIdYversion(id, version);
    }

}
