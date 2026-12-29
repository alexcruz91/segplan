package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaCronogramaTareaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaCronogramaTareaHisRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaTareaHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaCronogramaTareaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaCronogramaTareaHisRepo extends OperacionesBasicasFacade<PaCronogramaTareaHis, Long>
        implements IPaCronogramaTareaHisServiceRepo, Serializable {

    @Autowired
    IPaCronogramaTareaHisRepo IPaCronogramaTareaRepository;

    @Override
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasPorProyectoInversionHis(Long idProyInversion, Long idPlanAperturaAnterior) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionHis(idProyInversion, idPlanAperturaAnterior);
    }

    @Override
    public List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(Long idProyInversion) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(idProyInversion);
    }

    @Override
    public CrudRepository<PaCronogramaTareaHis, Long> getRepo() {
        return IPaCronogramaTareaRepository;
    }

    @Override
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(Long idProyInversion,
                                                                                                Long vigencia, Long idPlanAperturaAnterior) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(idProyInversion, idPlanAperturaAnterior);
    }

    @Override
    public List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(Long idProyInversion, Long vigencia) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(idProyInversion);
    }

    @Override
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarHis(Long idProyInversion,
                                                                              Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasDesagregarHis(idProyInversion,
                idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior);
    }

    @Override
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarSeguimientoHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasDesagregarSeguimientoHis(idProyInversion,
                idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior);
    }

    @Override
    public List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea) {
        return IPaCronogramaTareaRepository.consultarCronogramaTareaActividadPorTareaHis(idPaCronogramaTarea);
    }

    @Override
    public List<PaCronograTareaActHis> consultarCronogramaTareaActividadPorTareaSeguimientoHis(Long idPaCronogramaTarea, Long idPlanValidacionAnterior) {
        return IPaCronogramaTareaRepository.consultarCronogramaTareaActividadPorTareaSeguimientoHis(idPaCronogramaTarea, idPlanValidacionAnterior);
    }

    @Override
    public List<PaCronogramaTareaHis> consultarTareaPorTareaPadreHis(Long idTareaPadre, Long idPlanAperturaAnterior) {
        return IPaCronogramaTareaRepository.consultarTareaPorTareaPadreHis(idTareaPadre, idPlanAperturaAnterior);
    }

    @Override
    public PaCronogramaTareaHis consultarCronogramaTareaPorIdHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior) {
        return IPaCronogramaTareaRepository.consultarCronogramaTareaPorIdHis(idPaCronogramaTarea, idPlanAperturaAnterior);
    }

    @Override
    public PaCronogramaTareaHis consultarCronogramaTareaPorIdHisValidacion(Long idTarea, Long idPlanValidacionAnterior) {
        return IPaCronogramaTareaRepository.consultarCronogramaTareaPorIdHisValidacion(idTarea, idPlanValidacionAnterior);
    }

    @Override
    public PaCronogramaTareaSeg consultarCronogramaTareaSegPorIdHis(Long idPaCronogramaTarea) {
        return IPaCronogramaTareaRepository.consultarCronogramaTareaSegPorIdHis(idPaCronogramaTarea);
    }

    @Override
    public List<PaCronogramaTareaHis> listarTareasDePrimerNivelHis(Long idProyInversion) {

        return IPaCronogramaTareaRepository.listarTareasDePrimerNivelHis(idProyInversion);
    }

    @Override
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarSinVigenciaHis(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) {
        return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasDesagregarSinVigenciaHis(idProyInversion,
                idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior);
    }
}
