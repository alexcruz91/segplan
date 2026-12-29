package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaCrpActividadSegHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaCrpActividadSegHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCrpActividadSegHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaCrpActividadSegHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaCrpActividadSegHisRepo extends OperacionesBasicasFacade<PaCrpActividadSegHis, Long>
        implements IPaCrpActividadSegHisServiceRepo, Serializable {

    @Autowired
    IPaCrpActividadSegHisRepo paCrpActividadSegRepo;

    @Override
    public CrudRepository<PaCrpActividadSegHis, Long> getRepo() {
        return paCrpActividadSegRepo;
    }

    @Override
    public List<PaCrpActividadSegHis> obtenerTodosPorIdPaCrpActividadSegHis(Long idPaActividad) throws SpddExceptions {
        return paCrpActividadSegRepo.obtenerTodosPorIdPaCrpActividadSegHis(idPaActividad);
    }

    @Override
    public PaCrpActividadSegHis obtenerTodosPorIdPaCrpActividadIdCrpHis(Long idPaActividad, Long idCrp, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paCrpActividadSegRepo.obtenerTodosPorIdPaCrpActividIdCrpHis(idPaActividad, idCrp, idPlanValidacionAnterior);
    }

}
