package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddCompromisoEspecificoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddCompromisoEspecificoRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddCompromisoEspecifico;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad His V Plan de desarrollo Compromiso Especifico
 *
 * @author eleal@sumset.com
 * @version 1.0 07/07/2020
 */
@Service
public class HisVPddCompromisoEspecificoRepo extends OperacionesBasicasFacade<HisVPddCompromisoEspecifico, Long>
        implements IHisVPddCompromisoEspecificoServiceRepo, Serializable {

    @Autowired
    IHisVPddCompromisoEspecificoRepo iHisVpddCompromisoEspecificoRepo;

    @Override
    public CrudRepository<HisVPddCompromisoEspecifico, Long> getRepo() {
        return iHisVpddCompromisoEspecificoRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddCompromisoEspecifico> lista) {
        iHisVpddCompromisoEspecificoRepo.saveAll(lista);
    }

}
