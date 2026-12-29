package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddArmonizacionProyServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddArmonizacionProyRepo;
import co.gov.sdp.spdd.data.model.ip.PddArmonizacionProy;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad Pdd Armonizacion Proy
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
@Service
public class PddArmonizacionProyRepo extends OperacionesBasicasFacade<PddArmonizacionProy, Long>
        implements IPddArmonizacionProyServiceRepo, Serializable {

    @Autowired
    IPddArmonizacionProyRepo pddArmonizacionProyRepository;

    @Override
    public CrudRepository<PddArmonizacionProy, Long> getRepo() {
        return pddArmonizacionProyRepository;
    }

    @Override
    public List<PddArmonizacionProy> guardarListaPddArmonizacionProy(List<PddArmonizacionProy> lista) throws SpddExceptions {
        return (List<PddArmonizacionProy>) pddArmonizacionProyRepository.saveAll(lista);
    }

    @Override
    public List<PddArmonizacionProy> obtenerTodosPorIdEntArmoniza(Long idEntArmoniza) throws SpddExceptions {
        return pddArmonizacionProyRepository.obtenerTodosPorIdEntArmonizacion(idEntArmoniza);
    }

    @Override
    public List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizaYContinua(Long idEntArmoniza, Short continua)
            throws SpddExceptions {
        return pddArmonizacionProyRepository.obtenerTodosPorIdEntArmonizacionYContinua(idEntArmoniza, continua);
    }

    @Override
    public PddArmonizacionProy obtenerPorId(Long id) throws SpddExceptions {
        return pddArmonizacionProyRepository.obtenerPorId(id);
    }

    @Override
    public List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizacionYProyNuevo(Long idEntArmoniza, Short proyNuevo)
            throws SpddExceptions {
        return pddArmonizacionProyRepository.obtenerTodosPorIdEntArmonizacionYProyNuevo(idEntArmoniza, proyNuevo);
    }

    @Override
    public PddArmonizacionProy armonizacionContinuaPorProyectoEntidadYPDD(Long idPddSaliente, String codigoEntidad, Long codigoProyecto) throws SpddExceptions {
        return pddArmonizacionProyRepository.armonizacionContinuaPorProyectoEntidadYPDD(idPddSaliente, codigoEntidad, codigoProyecto);
    }
}
