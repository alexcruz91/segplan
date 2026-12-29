package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IpaIndicadorAnualizaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaIndicadorAnualizaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorAnualizaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndicadorAnualizaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaIndicadorAnualizaHisRepo extends OperacionesBasicasFacade<PaIndicadorAnualizaHis, Long>
        implements IpaIndicadorAnualizaHisServiceRepo, Serializable {

    @Autowired
    IPaIndicadorAnualizaHisRepo iPaIndicadorAnualizaRepo;

    @Override
    public CrudRepository<PaIndicadorAnualizaHis, Long> getRepo() {
        return iPaIndicadorAnualizaRepo;
    }

    @Override
    public List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(Long idPaIndicador, Long idPlanAperturaAnterior)
            throws SpddExceptions {
        return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(idPaIndicador, idPlanAperturaAnterior);
    }

    @Override
    public List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(idPaIndicador, idPlanValidacionAnterior);
    }

    @Override
    public PaIndicadorAnualizaHis obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(idPaIndicador, vigencia);
    }

    @Override
    public List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaListHis(idPaIndicador, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaIndSeguimientoHis> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(Long idPaIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return iPaIndicadorAnualizaRepo.obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(idPaIndicador, idPlanValidacionAnterior);
    }
}
