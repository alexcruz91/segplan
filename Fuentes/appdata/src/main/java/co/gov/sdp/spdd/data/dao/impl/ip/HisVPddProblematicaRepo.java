package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddProblematicaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddProblematicaRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddProblematica;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pdd Problematica
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddProblematicaRepo extends OperacionesBasicasFacade<HisVPddProblematica, Long>
        implements IHisVPddProblematicaServiceRepo, Serializable {

    @Autowired
    IHisVPddProblematicaRepo iHisVPddProblematicaRepo;

    @Override
    public CrudRepository<HisVPddProblematica, Long> getRepo() {
        return iHisVPddProblematicaRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddProblematica> lista) {
        iHisVPddProblematicaRepo.saveAll(lista);
    }
}
