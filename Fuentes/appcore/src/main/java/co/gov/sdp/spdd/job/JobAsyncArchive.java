package co.gov.sdp.spdd.job;

import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.core.bp.iservice.bpreporte.IBPReporteConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.jasperreports.engine.JRException;
import org.bouncycastle.util.encoders.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * Job ejecucion secundaria para la creacion de archivos masivos para el modulo
 * de Reporte Ficha Ebi
 *
 * @author Adan Quintero
 * @version 1.0 21/09/2021
 */
@Component
public class JobAsyncArchive {
    @Autowired
    IPAProgramacionRegistrarService paProgramacionRegistrarService;

    @Autowired
    ComponentGeneratePDF componentGeneratePDF;

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    IBPReporteConsultarService bpReporteConsultarService;

    @Autowired
    IBPProyInvConsultarService bPProyInvConsultarService;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Value("${rutaDocumentoUCM}")
    String rutaDocumentoUCM;

    /**
     * Funcion para programar el tipo fijo sch
     *
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws JRException    excepción de consumo de jasperserver
     */
    @Scheduled(fixedRate = 600000)
    public void fixedRateSch() throws SQLException, SpddExceptions, IOException, JRException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        Date now = new Date();
        sdf.format(now);
        ArrayList<JobFichaEbi> listjobFichaEbi = paProgramacionRegistrarService.consultaConFichaEbiSP();
        for (JobFichaEbi job : listjobFichaEbi) {


            String[] numberId = job.getIdProyInversion().replace("[", "").replace("]", "").split(",");
            String[] numberEntidad = job.getNombreEntidad().replace("[", "").replace("]", "").split(",");
            String[] idUcmArbolProblemas = job.getIdArchivoUCMArbol().replace("[", "").replace("]", "").split(",");
            String[] idUcmFormulacion = job.getIdArchivoUCMFormulacion().replace("[", "").replace("]", "").split(",");
            String[] adjuntosFicha = job.getAdjunto().replace("[", "").replace("]", "").split(",");
            String rutaFolderPrivada = rutaDocumentoUCM + System.currentTimeMillis();
            componentGeneratePDF.makeTemporalFolder(rutaFolderPrivada);

            for (int i = 0; i < numberId.length; ++i) {
                GestionArchivoUcmDTO dtoArbolProblemas = new GestionArchivoUcmDTO();
                dtoArbolProblemas.setIdUcm(Long.parseLong(idUcmArbolProblemas[i]));
                GestionArchivoUcmDTO dtoFormulacion = new GestionArchivoUcmDTO();
                dtoFormulacion.setIdUcm(Long.parseLong(idUcmFormulacion[i]));

                RespuestaReporteDTO fichaEbi = bpReporteConsultarService.obtenerReporteProyectoEspecificoFichaEBI(null,
                        Long.parseLong(numberId[i]), job.getVersion(), Integer.parseInt(job.getAplicaMeta()));


                componentGeneratePDF.makeTemporalFile(rutaFolderPrivada + "/1.pdf", fichaEbi.getReporteEnBytes());
                if (adjuntosFicha[i].equals("1")) {


                    if (Integer.parseInt(idUcmFormulacion[i]) >= 1) {
                        GestionArchivoUcmDTO respuestaFormulacion = bPProyInvConsultarService.consultarArchivosUcm(dtoFormulacion);
                        componentGeneratePDF.makeTemporalFile(rutaFolderPrivada + "/2.pdf", Base64.toBase64String(respuestaFormulacion.getContenFile()));
                    }

                    if (Integer.parseInt(idUcmArbolProblemas[i]) >= 1) {
                        GestionArchivoUcmDTO respuestaArbolProblemas = bPProyInvConsultarService.consultarArchivosUcm(dtoArbolProblemas);
                        componentGeneratePDF.makeTemporalFile(rutaFolderPrivada + "/3.pdf", Base64.toBase64String(respuestaArbolProblemas.getContenFile()));
                    }
                    RespuestaReporteDTO participacionCiudadana = bpReporteConsultarService
                            .obtenerReporteParticipacionCiudadanaPorID(null, Long.parseLong(numberId[i]));

                    componentGeneratePDF.makeTemporalFile(rutaFolderPrivada + "/4.pdf", participacionCiudadana.getReporteEnBytes());

                }
                componentGeneratePDF.unirPdfName(rutaFolderPrivada, i + " Unidos", false, job);
            }
            componentGeneratePDF.unirPdfName(rutaFolderPrivada, "Unidos_Final", true, job);
            job.setUrlDescargaPrivada(rutaFolderPrivada + "/Unidos_Final.pdf");
            paProgramacionRegistrarService.spActualizaMaestro(job);
            paProgramacionRegistrarService.notificaDescargaSP(job.getRol());
        }
    }

    /**
     * Funcion que programa el calculo de los indicadores
     * para que se ejecuten todos los dias a las 03:00am automaticamente
     */
    @Scheduled(cron = "0 0 3 * * ?")
    public void calculoDeIndicadores() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        Date now = new Date();
        sdf.format(now);
        try {
            sessionFacadePA.calcularIndicadoresVC();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
