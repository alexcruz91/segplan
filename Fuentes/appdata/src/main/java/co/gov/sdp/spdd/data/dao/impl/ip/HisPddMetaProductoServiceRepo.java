package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisPddMetaProductoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisPddMetaProductoRepo;
import co.gov.sdp.spdd.data.model.ip.HisPddMetaProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;

@Service
public class HisPddMetaProductoServiceRepo extends OperacionesBasicasFacade<HisPddMetaProducto, Long> implements IHisPddMetaProductoServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;


    @Autowired
    private transient IHisPddMetaProductoRepo iHisPddMetaProductoRepo;

    @Override
    public void actualizarPonderacionHisPddMetaProducto(Long idMetaProducto, Float ponderacion, String anioVigente) {
        iHisPddMetaProductoRepo.actualizarPonderacionHisPddMetaProducto(idMetaProducto, ponderacion, anioVigente);
    }

    @Override
    public void eliminarRegistrosHistoricos(Long idMetaProducto) {
        iHisPddMetaProductoRepo.eliminarRegistrosHistoricos(idMetaProducto);
    }

    @Override
    public void agregarRegistrosHistoricosMetaProducto(Long idMetaProducto, Float ponderacion, Float magnitud) {
        iHisPddMetaProductoRepo.agregarRegistrosHistoricosMetaProducto(idMetaProducto, ponderacion, magnitud);
    }

    @Override
    public CrudRepository<HisPddMetaProducto, Long> getRepo() {
        return iHisPddMetaProductoRepo;
    }
}