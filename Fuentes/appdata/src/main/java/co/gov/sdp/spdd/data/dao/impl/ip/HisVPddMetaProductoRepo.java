package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMetaProductoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMetaProductoRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMetaProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Meta Producto
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMetaProductoRepo extends OperacionesBasicasFacade<HisVPddMetaProducto, Long>
        implements IHisVPddMetaProductoServiceRepo, Serializable {

    @Autowired
    IHisVPddMetaProductoRepo iHisVPddMetaProductoRepo;

    @Override
    public CrudRepository<HisVPddMetaProducto, Long> getRepo() {
        return iHisVPddMetaProductoRepo;
    }

    @Override
    public void guardarHistorial(List<HisVPddMetaProducto> lista) {
        iHisVPddMetaProductoRepo.saveAll(lista);
    }

}
