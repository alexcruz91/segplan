package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMetaProductoSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMetaProductoSegRepo;
import co.gov.sdp.spdd.data.model.ip.PddMetaProductoSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  Pdd Meta Producto Seg
 *
 * @author Nicolas Zuluaga
 * @version 1.0 30/10/2020
 */
@Service
public class PddMetaProductoSegRepo extends OperacionesBasicasFacade<PddMetaProductoSeg, Long>
        implements IPddMetaProductoSegServiceRepo, Serializable {

    @Autowired
    IPddMetaProductoSegRepo iPddMetaProductoSegRepo;

    @Override
    public CrudRepository<PddMetaProductoSeg, Long> getRepo() {
        return iPddMetaProductoSegRepo;
    }

    @Override
    public List<PddMetaProductoSeg> obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto)
            throws SpddExceptions {
        return iPddMetaProductoSegRepo.obtenerTodosPddMetaProductoSegPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public List<PddMetaProductoSeg> obtenerPorIdMetaProIndicadorYPlanificacion(Long idIndMetaProducto, Long idPlanificacion) {
        return iPddMetaProductoSegRepo.obtenerPorIdMetaProIndicadorYPlanificacion(idIndMetaProducto, idPlanificacion);
    }
}
