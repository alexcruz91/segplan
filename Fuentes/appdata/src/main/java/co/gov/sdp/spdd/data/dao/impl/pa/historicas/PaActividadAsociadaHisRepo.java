package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActividadAsociadaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActividadAsociadaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActividadAsociadaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion del servicio que permite la inyeccion del reporsitorio Actividad Asociada His
 *
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */

@Service
public class PaActividadAsociadaHisRepo extends OperacionesBasicasFacade<PaActividadAsociadaHis, Long>
        implements IPaActividadAsociadaHisServiceRepo, Serializable {

    @Autowired
    IPaActividadAsociadaHisRepo iPaActividadAsociadaHisRepo;

    @Override
    public CrudRepository<PaActividadAsociadaHis, Long> getRepo() {

        return iPaActividadAsociadaHisRepo;
    }

    @Override
    public void copiarPOAI(Long idProyInversion, Long idLsEtapa, Long idPlanApertura, Long vigencia) throws SpddExceptions {
        iPaActividadAsociadaHisRepo.copiarPOAI(idProyInversion, idLsEtapa, idPlanApertura, vigencia);
    }

    @Override
    public void copiarHistoricoTablasPA(Long idPlanificacion, Long idLsEtapa, Long idProyectoInversion, Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions {
        iPaActividadAsociadaHisRepo.copiarHistoricoTablasPA(idLsEtapa, idPlanificacion, idProyectoInversion, idPlanDesarrollo, codigoEntidad, vigencia);
    }

    @Override
    public List<PaActividadAsociadaHis> obtenerTodosPaActividadAsociadaHisPorVersion(Long version)
            throws SpddExceptions {

        return iPaActividadAsociadaHisRepo.obtenerTodosPaActividadAsociadaHisPorVersion(version);
    }

    @Override
    public List<PaActividadAsociadaHis> obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(
            Long idProyInversion, Long version) throws SpddExceptions {

        return iPaActividadAsociadaHisRepo.obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(idProyInversion,
                version);
    }

    @Override
    public PaActividadAsociadaHis obtenerPorIdActividadYPlanApertura(Long idActividad, Long idPlanAperturaAnterior) {
        return iPaActividadAsociadaHisRepo.obtenerPorIdActividadYPlanApertura(idActividad, idPlanAperturaAnterior);
    }

    @Override
    public PaActividadAsociadaHis obtenerPorIdPaActividadYVersion(Long idPaActividad, Long idPlanAperturaAnterior) {
        return iPaActividadAsociadaHisRepo.obtenerPorIdPaActividadYVersion(idPaActividad, idPlanAperturaAnterior);
    }

    @Override
    public PaActividadAsociadaHis obtenerPorIdPaActividadYValidacion(Long idPaActividad, Long idPlanValidacionAnterior) {
        return iPaActividadAsociadaHisRepo.obtenerPorIdPaActividadYValidacion(idPaActividad, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActividadAsociadaHis> obtenerActividadAsociadaPorIdsProyIndHisValidacion(List<Long> idsProyInvInd, Long idPlanValidacionAnterior) {
        return iPaActividadAsociadaHisRepo.obtenerActividadAsociadaPorIdsProyIndHisValidacion(idsProyInvInd, idPlanValidacionAnterior);
    }

    @Override
    public PaActividadAsociadaHis obtenerProgramadaPorIdActividadHis(Long idActividad, Long anioVigente, Long idPlanValidacionAnterior) {
        return iPaActividadAsociadaHisRepo.obtenerProgramadaPorIdActividadHis(idActividad, anioVigente, idPlanValidacionAnterior);
    }

    @Override
    public PaActividadAsociadaHis obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(Long idActividad, String descripcion, Long anioVigente, Long idPlanValidacionAnterior) {
        return iPaActividadAsociadaHisRepo.obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(idActividad, descripcion, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActividadAsociadaHis> consultarPaActividadAsociadaPorIdProyInversionHis(Long idProyInversion, Long idPlanValidacionAnterior) {
        return iPaActividadAsociadaHisRepo.consultarPaActividadAsociadaPorIdProyInversionHis(idProyInversion, idPlanValidacionAnterior);
    }

    @Override
    public void copiarHistoricoTablasSeguimiento(Long idValidacion, Long idProyInversion, Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions {
        iPaActividadAsociadaHisRepo.copiarHistoricoTablasSeguimiento(idValidacion, idProyInversion, idPlanDesarrollo, codigoEntidad, vigencia);
    }

    @Override
    public List<PaActividadAsociadaHis> obtenerTodosPorIdProyInversionVersionMasReciente(Long idProyInversion) throws SpddExceptions {
        return iPaActividadAsociadaHisRepo.obtenerTodosPorIdProyInversionVersionMasReciente(idProyInversion);
    }
}
