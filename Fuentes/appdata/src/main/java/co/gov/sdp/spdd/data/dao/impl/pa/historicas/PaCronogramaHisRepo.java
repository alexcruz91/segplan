package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaCronogramaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaCronogramaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaCronogramaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaCronogramaHisRepo extends OperacionesBasicasFacade<PaCronogramaHis, Long>
        implements IPaCronogramaHisServiceRepo, Serializable {

    @Autowired
    IPaCronogramaHisRepo iPaCronogramaRepo;

    @Override
    public CrudRepository<PaCronogramaHis, Long> getRepo() {
        return iPaCronogramaRepo;
    }

    @Override
    public PaCronogramaHis ConsultarCronogramaPorProyectoInversionHis(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions {
        return iPaCronogramaRepo.ConsultarCronogramaPorProyectoInversionHis(idProyectoInversion, vigencia);
    }

    @Override
    public List<PaCronogramaHis> findByVigenciaHis(Long vigencia) {
        return iPaCronogramaRepo.findByVigencia(vigencia);
    }

}
