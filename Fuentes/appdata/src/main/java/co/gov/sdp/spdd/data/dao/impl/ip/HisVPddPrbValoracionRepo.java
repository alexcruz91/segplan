package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddPrbValoracionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddPrbValoracionRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddPrbValoracion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pdd Prb Valoracion
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddPrbValoracionRepo extends OperacionesBasicasFacade<HisVPddPrbValoracion, Long>
        implements IHisVPddPrbValoracionServiceRepo, Serializable {

    @Autowired
    IHisVPddPrbValoracionRepo iHisVPddPrbValoracionRepo;

    @Override
    public CrudRepository<HisVPddPrbValoracion, Long> getRepo() {
        return iHisVPddPrbValoracionRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddPrbValoracion> lista) {
        iHisVPddPrbValoracionRepo.saveAll(lista);
    }

}
