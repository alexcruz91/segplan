package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMetaResultadoSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMetaResultadoSegRepo;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultadoSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Meta Resultado Seg
 *
 * @author eleal@sumset.com
 * @version 1.0 23/10/2020
 */
@Service
public class PddMetaResultadoSegRepo extends OperacionesBasicasFacade<PddMetaResultadoSeg, Long>
        implements IPddMetaResultadoSegServiceRepo, Serializable {

    @Autowired
    IPddMetaResultadoSegRepo iPddMetaResultadoSegRepo;

    @Override
    public CrudRepository<PddMetaResultadoSeg, Long> getRepo() {
        return iPddMetaResultadoSegRepo;
    }

    @Override
    public List<PddMetaResultadoSeg> obtenerTodosPddMetaResultadoSegPorIdMetaResultado(Long idMetaResultado)
            throws SpddExceptions {
        return iPddMetaResultadoSegRepo.obtenerTodosPddMetaResultadoSegPorIdMetaResultado(idMetaResultado);
    }

}
