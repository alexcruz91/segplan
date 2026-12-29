package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaCronogramaProgramaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaCronogramaProgramaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaProgramaHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaCronogramaProgramaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaCronogramaProgramaHisRepo extends OperacionesBasicasFacade<PaCronogramaProgramaHis, Long>
        implements IPaCronogramaProgramaHisServiceRepo, Serializable {

    @Autowired
    IPaCronogramaProgramaHisRepo paCronogramaProgramaRepository;

    @Override
    public CrudRepository<PaCronogramaProgramaHis, Long> getRepo() {
        return paCronogramaProgramaRepository;
    }

    @Override
    public List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaHis(Long idTarea) {
        return paCronogramaProgramaRepository.obtenerTodosPorIdTareaHis(idTarea);
    }

    @Override
    public List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior) {
        return paCronogramaProgramaRepository.obtenerTodosPorIdTareaYVigenciaHis(idTarea, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaYVigenciaHisValidacion(Long idTarea, Long vigencia, Long idPlanValidacionAnterior) {
        return paCronogramaProgramaRepository.obtenerTodosPorIdTareaYVigenciaHisValidacion(idTarea, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaCronogramaProgramaHis> obtenerTodosSegPorIdTareaYVigenciaPosteriorHis(Long idTarea, Long vigencia, Long idPlanValidacionAnterior) {
        return paCronogramaProgramaRepository.obtenerTodosSegPorIdTareaYVigenciaPosteriorHis(idTarea, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia) {
        return paCronogramaProgramaRepository.obtenerTodosSegPorIdTareaYVigenciaHis(idTarea, vigencia);
    }

    @Override
    public PaCronogramaProgramaHis obtenerPorIdTareaYVigenciaYMesHis(Long idTarea, Long vigencia, Long mes) {
        return paCronogramaProgramaRepository.obtenerPorIdTareaYVigenciaYMesHis(idTarea, vigencia, mes);
    }
}
