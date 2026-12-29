package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddPrbPoblacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddPrbPoblacionRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddPrbPoblacion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pdd Prb Poblacion
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddPrbPoblacionRepo extends OperacionesBasicasFacade<HisVPddPrbPoblacion, Long>
        implements IHisVPddPrbPoblacionServiceRepo, Serializable {

    @Autowired
    IHisVPddPrbPoblacionRepo iHisVPddPrbPoblacionRepo;

    @Override
    public CrudRepository<HisVPddPrbPoblacion, Long> getRepo() {
        return iHisVPddPrbPoblacionRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddPrbPoblacion> lista) {
        iHisVPddPrbPoblacionRepo.saveAll(lista);
    }

}
