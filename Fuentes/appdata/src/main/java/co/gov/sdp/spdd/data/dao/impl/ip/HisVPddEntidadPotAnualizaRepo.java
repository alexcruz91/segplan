package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddEntidadPotAnualizaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddEntidadPotAnualizaRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddEntidadPotAnualiza;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad de His V Pdd Entidad Pot Anualiza
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddEntidadPotAnualizaRepo extends OperacionesBasicasFacade<HisVPddEntidadPotAnualiza, Long>
        implements IHisVPddEntidadPotAnualizaServiceRepo, Serializable {

    @Autowired
    IHisVPddEntidadPotAnualizaRepo iHisVPddEntidadPotAnualizaRepo;

    @Override
    public CrudRepository<HisVPddEntidadPotAnualiza, Long> getRepo() {
        return iHisVPddEntidadPotAnualizaRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddEntidadPotAnualiza> lista) {
        iHisVPddEntidadPotAnualizaRepo.saveAll(lista);
    }

}
