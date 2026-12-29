package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCronogramaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCronogramaRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronograma;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCronograma
 *
 * @author eleal@sumset.com
 * @version 1.0 02/12/2020
 */
@Service
public class PaCronogramaRepo extends OperacionesBasicasFacade<PaCronograma, Long>
        implements IPaCronogramaServiceRepo, Serializable {

    @Autowired
    IPaCronogramaRepo iPaCronogramaRepo;

    @Override
    public CrudRepository<PaCronograma, Long> getRepo() {
        return iPaCronogramaRepo;
    }

    @Override
    public PaCronograma ConsultarCronogramaPorProyectoInversion(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions {
        return iPaCronogramaRepo.ConsultarCronogramaPorProyectoInversion(idProyectoInversion, vigencia);
    }

    @Override
    public List<PaCronograma> findByVigencia(Long vigencia) {
        return iPaCronogramaRepo.findByVigencia(vigencia);
    }

    @Override
    public void copiarSeguimientoCronograma(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        iPaCronogramaRepo.copiarSeguimientoCronograma(idProyectoInversion, vigencia, idValidacion);
    }
}
