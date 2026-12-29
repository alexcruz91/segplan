package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteSectorDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * Quartz para el proceso automático que actualiza las tablas de entidades/sectores para reportes
 *
 * @author Freddy Sabogal
 * @version 1.0 06/05/2022
 */
public class UpdateTablasReportesQuartzJob implements Job {

    @Autowired
    private SPDDLogger spddLogger;

    @Autowired
    private ISessionFacadePA sessionFacadePA;

    @Autowired
    private AppCoreUtil appCoreUtil;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            List<EntidadSeguridadDTO> listaEntidades = appCoreUtil.publicoObtenerTodasEntidadesSeguridad();
            if (listaEntidades != null && !listaEntidades.isEmpty()) {
                sessionFacadePA.eliminarTodosReporteEntidad();
                listaEntidades.forEach(entidadSeguridadDTO -> {
                    try {
                        ReporteEntidadDTO peticion = new ReporteEntidadDTO();
                        peticion.setCodigoDistrital(entidadSeguridadDTO.getCodigoDistrital());
                        peticion.setCodigoSector(entidadSeguridadDTO.getSector().getCodigoSector());
                        peticion.setSigla(entidadSeguridadDTO.getSigla());
                        peticion.setNombre(entidadSeguridadDTO.getNombre());
                        sessionFacadePA.guardarReporteEntidad(peticion);
                    } catch (SpddExceptions e) {
                        spddLogger.mensajeLogger("Error listaEntidades quartz: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, UpdateTablasReportesQuartzJob.class);
                    }
                });
            }
            List<SectorSeguridadDTO> listaSectores = appCoreUtil.publicoObtenerTodosSectoresSeguridad();
            if (listaSectores != null && !listaSectores.isEmpty()) {
                sessionFacadePA.eliminarTodosReporteSector();
                listaSectores.forEach(sectorSeguridadDTO -> {
                    try {
                        ReporteSectorDTO peticion = new ReporteSectorDTO();
                        peticion.setDescripcion(sectorSeguridadDTO.getDescripcion());
                        peticion.setCodigoSector(sectorSeguridadDTO.getCodigoSector());
                        sessionFacadePA.guardarReporteSector(peticion);
                    } catch (SpddExceptions e) {
                        spddLogger.mensajeLogger("Error listaEntidades quartz: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, UpdateTablasReportesQuartzJob.class);
                    }
                });
            }
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger("Error UpdateTablasReportesQuartzJob quartz: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, UpdateTablasReportesQuartzJob.class);
        }
    }
}
