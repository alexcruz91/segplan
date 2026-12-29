package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddTechoHaciendaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddTechoHaciendaRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pdd Techo Hacienda
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddTechoHaciendaRepo extends OperacionesBasicasFacade<HisVPddTechoHacienda, Long>
        implements IHisVPddTechoHaciendaServiceRepo, Serializable {

    @Autowired
    IHisVPddTechoHaciendaRepo iHisVPddTechoHaciendaRepo;

    @Override
    public CrudRepository<HisVPddTechoHacienda, Long> getRepo() {
        return iHisVPddTechoHaciendaRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddTechoHacienda> lista) {
        iHisVPddTechoHaciendaRepo.saveAll(lista);
    }

}
