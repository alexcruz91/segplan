package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.EstadoServicioDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz.sdh.ControllerService;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoRegistrar;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Clase que contiene los metodos para la administracion de SDHQuartzJob
 *
 * @author Richard Costa
 * @version 1.0 18/06/2021
 */
public class SDHQuartzJob implements Job {

    /**
     * Inyeccion del servicio controlador
     */
    @Autowired
    ControllerService controllerService;

    /**
     * Inyeccion de ISessionFacadeAFS
     */
    @Autowired
    private ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Inyeccion del logueo para plan de desarrollo AFS
     */
    @Autowired
    private SPDDLogger spddLogger;

    // Servicio de registro para informacion presupuestal
    /**
     * Inyeccion del servicio registrar informacion presupuestal
     */
    @Autowired
    private IInformacionPresupuestalPresupuestoRegistrar registrar;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        try {
            spddLogger.mensajeLogger("SDHQuartzJob entra--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO, SDHQuartzJob.class);
            StringBuilder entidadesErrores = new StringBuilder("");
            List<InformacionPresupuestal> listaInformacionPresupuestalDTO = controllerService.consultarInformacion();
            for (InformacionPresupuestal informacionPresupuestal : listaInformacionPresupuestalDTO) {
                registrar.adicionarInformacionPresupuestalSdh(informacionPresupuestal, entidadesErrores);
            }
            if(!entidadesErrores.toString().equals("")){
                insercionnEstadoServicio(entidadesErrores.toString());
            }else{
                insercionnEstadoServicio("Consultado");
            }
            spddLogger.mensajeLogger("SDHQuartzJob sale--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO, SDHQuartzJob.class);

        } catch (Exception e) {
            spddLogger.mensajeLogger(e.toString(), NHSPDDConstantes.SEVERIDAD_ERROR, SDHQuartzJob.class);
            e.getStackTrace();
            insercionnEstadoServicio("Error: " + e.getMessage());
        }

    }

    /**
     * Metodo que permite realizar la insercion de un Estado de servicio
     *
     * @param estado String que contiene el estado del servicio a insertar
     */
    public void insercionnEstadoServicio(String estado) {
        spddLogger.mensajeLogger("Entra a registrar estado incersionEstadoServicio--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO, SDHQuartzJob.class);
        EstadoServicioDTO respuesta = new EstadoServicioDTO();
        try {
            Format formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            Date fechaActual = Calendar.getInstance().getTime();
            String fecha = formatter.format(fechaActual);
            EstadoServicioDTO estadoDTO =
                    new EstadoServicioDTO(null, (estado.length() > 2000 ? estado.substring(0, 2000) : estado), fecha, fecha, "Servicio de Hacienda", "Consultar Informacion Presupuestal");
            sessionFacadeAFS.guardarEstadoServicio(estadoDTO);
            spddLogger.mensajeLogger("sale a registrar estado incersionEstadoServicio--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO, SDHQuartzJob.class);
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, SDHQuartzJob.class);

        }
    }
}
