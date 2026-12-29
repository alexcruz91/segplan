package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.ConstantesUCM;
import co.gov.sdp.nhspdd.common.util.GestionarArchivosUcm;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Funcionalidad de archivos UCM con con Quartz
 *
 * @author Alexander Chiran
 * @version 1.0 16/05/2021
 */
public class UCMQuartzJob implements Job {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ISessionFacadeBP sessionFacadeBP;
    @Autowired
    ObjectMapper objectMapper;

    @Value("${ucmUrlAuth}")
    String ucmUrlAuth;
    @Value("${ucmUsername}")
    String ucmUsername;
    @Value("${ucmPassword}")
    String ucmPassword;
    @Value("${ucmUrlService}")
    String ucmUrlService;
    @Value("${ucmSecurityGroup}")
    String ucmSecurityGroup;
    @Value("${ucmFichaEbi}")
    String ucmFichaEbi;
    @Value("${ucmAnexos}")
    String ucmAnexos;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        spddLogger.mensajeLogger("UCM QuartzJob--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                UCMQuartzJob.class);

        List<String> estadosBuscar = Arrays.asList(ConstantesUCM.PENDIENTE, ConstantesUCM.PENDIENTE_UCM);
        Optional<List<ArchivoUcm>> listaArchivoUcm = sessionFacadeBP.consultarArchivoUcmFichaEbi(estadosBuscar);
        GestionarArchivosUcm gestionarArchivoUcm = new GestionarArchivosUcm();
        if (listaArchivoUcm.isPresent()) {
            spddLogger.mensajeLogger("UCM QuartzJob número de archivos encontrados: " + listaArchivoUcm.get().size(), NHSPDDConstantes.SEVERIDAD_INFO,
                    UCMQuartzJob.class);
            for (ArchivoUcm ar : listaArchivoUcm.get()) {
                try {
                    GestionArchivoUcmDTO gestionArchivoUcmDTO = inicializarObjeto(ar);
                    GestionArchivoUcmDTO respuestaGestionArchivoUcm = gestionarArchivoUcm.enviarArchivoUcm(gestionArchivoUcmDTO);
                    ar.setCheckInMensaje(respuestaGestionArchivoUcm.getMsgRespuesta());
                    ar.setCheckInCodigoMensaje(respuestaGestionArchivoUcm.getCodigoRespuesta());

                    if (!tieneEstadosInvalido(respuestaGestionArchivoUcm)
                            && respuestaGestionArchivoUcm.getIdUcm() > 0) {
                        ar.setEstadoEnvio(ConstantesUCM.ENVIADO);
                        ar.setIdUcm(respuestaGestionArchivoUcm.getIdUcm());
                        // Se actualiza el Id UCM a las tablas correspondientes
                        // del proyecto
                        actualizarProyecto(ar, respuestaGestionArchivoUcm);
                        // Se elimina el archivo del FileSystem
                        borrarArchivo(ar.getRutaDocumento());
                    } else if (respuestaGestionArchivoUcm.getMsgRespuesta().equals(ConstantesUCM.DOCUMENTO_NO_EXISTE)) {
                        ar.setEstadoEnvio("DOCUM_NO_EXISTE");
                    }
                    //Se actualiza la tabla SPDD_ARCHIVO_UCM el cual es el repositorio de los archivos a Enviar
                    sessionFacadeBP.actualizarArchivoUcmFichaEbi(ar);

                } catch (Exception e) {
                    spddLogger.mensajeLogger(e.toString(), NHSPDDConstantes.SEVERIDAD_ERROR,
                            UCMQuartzJob.class);
                }
            }

        }
        spddLogger.mensajeLogger("Job: QuartzJob", NHSPDDConstantes.SEVERIDAD_INFO,
                UCMQuartzJob.class);
    }

    /**
     * Valida si el DTO tiene estados invalidos de UCM porque el doc no existe o falló paso a UCM
     *
     * @param respuestaGestionArchivoUcm DTO a validar
     * @return validacion obtenida
     */
    private boolean tieneEstadosInvalido(GestionArchivoUcmDTO respuestaGestionArchivoUcm) {
        return respuestaGestionArchivoUcm.getMsgRespuesta().equals(ConstantesUCM.DOCUMENTO_NO_EXISTE)
                || respuestaGestionArchivoUcm.getMsgRespuesta().equals(ConstantesUCM.PENDIENTE_UCM);
    }

    /**
     * Inicializa el objeto a enviar a UCM
     *
     * @param ar archivo
     * @return Un objeto DTO con la informacion correspondiente
     */
    private GestionArchivoUcmDTO inicializarObjeto(ArchivoUcm ar) {
        GestionArchivoUcmDTO gestionArchivoUcmDTO = new GestionArchivoUcmDTO(ar.getRutaDocumento(), ar.getTipoDocumento(), ar.getIdDocumento(), ar.getNombreDocumento(), ar.getCodigoEntidad(), ar.getNombreEntidadAl(),
                ar.getCodigoProyecto(), ar.getNombreProyecto(), ar.getCategoria(), ar.getConsecutivoArchivo(), ar.getNombreEntidadA(), ar.getVersionFichaEbi(), null, null, null, null, null, 0, null, null,
                ar.getIdProyInversion(), ar.getIdEstudio(), ar.getIdArchivoArbol(), ar.getIdArchivoFormula(), ar.getIdViabilidaResponsable());
        gestionArchivoUcmDTO.setUrlAuth(ucmUrlAuth);
        gestionArchivoUcmDTO.setUrlService(ucmUrlService);
        gestionArchivoUcmDTO.setUserNameUcm(ucmUsername);
        gestionArchivoUcmDTO.setPasswordUcm(ucmPassword);
        gestionArchivoUcmDTO.setSecurityGroupUcm(ucmSecurityGroup);
        return gestionArchivoUcmDTO;
    }

    /**
     * Borra el documento de la carpeta temporal
     *
     * @param rutaDocumento String que contiene la ruta del archivo
     */
    private void borrarArchivo(String rutaDocumento) {
        try {
            File f = new File(rutaDocumento);           //file to be delete
            Files.delete(f.toPath());
            spddLogger.mensajeLogger("Job: QuartzJob borrado exitoso: " + rutaDocumento, NHSPDDConstantes.SEVERIDAD_INFO,
                    UCMQuartzJob.class);
        } catch (Exception e) {
            spddLogger.mensajeLogger("Job: QuartzJob borrado fallido: " + rutaDocumento, NHSPDDConstantes.SEVERIDAD_ERROR,
                    UCMQuartzJob.class);
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
    }

    /**
     * Actualiza los  ID_UCM en las diferentes estructuras
     *
     * @param archivo                    objeto de tipo ArchivoUcm que contiene el archivo con la informacion del proyecto
     * @param respuestaGestionArchivoUcm objeto de tipo GestionArchivoUcmDTO que contiene la gestion del archivo Ucm
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void actualizarProyecto(ArchivoUcm archivo, GestionArchivoUcmDTO respuestaGestionArchivoUcm) throws SpddExceptions {
        try {
            if (archivo.getTipoDocumento().equals(ucmAnexos) && archivo.getCategoria().equals("Arbol_Problemas") && archivo.getIdArchivoArbol() != null) {
                spddLogger.mensajeLogger("Entra a actualizarProyecto 1 ---------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                        UCMQuartzJob.class);
                BpProyInvFileArbolDTO bpProyInvFileArbolDTO = sessionFacadeBP.obtenerBpProyInvFileArbolPorID(archivo.getIdArchivoArbol());
                bpProyInvFileArbolDTO.setIdArchUcm(String.valueOf(respuestaGestionArchivoUcm.getIdUcm()));
                sessionFacadeBP.guardarBpProyInvFileArbol(bpProyInvFileArbolDTO);
            }
            if (archivo.getTipoDocumento().equals(ucmFichaEbi)) {
                spddLogger.mensajeLogger("Entra a actualizarProyecto 2 ---------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                        UCMQuartzJob.class);
                BpProyectoInversionDTO idProyecto = new BpProyectoInversionDTO();
                idProyecto.setIdProyInversion(archivo.getIdProyInversion());
                BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarBpProyectoInversion(idProyecto);
                bpProyectoInversionDTO.setIdArchUcm(respuestaGestionArchivoUcm.getIdUcm() + "");
                sessionFacadeBP.guardarProyectoInversionIndentificacionProyecto(bpProyectoInversionDTO);
            } else if (archivo.getIdEstudio() != null && archivo.getCategoria().equals("Estudios_Respaldo") && archivo.getTipoDocumento().equals(ucmAnexos)) {
                spddLogger.mensajeLogger("Entra a actualizarProyecto 3 ---------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                        UCMQuartzJob.class);
                BpProyInvFileEstudioDTO bpProyInvFileEstudio = sessionFacadeBP.obtenerBpProyInvFileEstudio(archivo.getIdEstudio());
                bpProyInvFileEstudio.setIdArchUcm(respuestaGestionArchivoUcm.getIdUcm() + "");
                sessionFacadeBP.guardarBpProyInvFileEstudio(bpProyInvFileEstudio);
            } else if (archivo.getIdArchivoFormula() != null && archivo.getTipoDocumento().equals(ucmAnexos) && archivo.getCategoria().equals("Formulacion")) {
                spddLogger.mensajeLogger("Entra a actualizarProyecto 4 ---------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                        UCMQuartzJob.class);
                BpProyInvFileFormulaDTO fileFormula = sessionFacadeBP.consultarProyInvFileFormulaPorId(archivo.getIdArchivoFormula());
                fileFormula.setIdArchUcm(respuestaGestionArchivoUcm.getIdUcm() + "");
                sessionFacadeBP.guardarBpPrroyInvFileFormula(fileFormula);
            } else if (archivo.getIdViabilidaResponsable() != null && archivo.getCategoria().equals("Estudios_Viabilidad")) {
                spddLogger.mensajeLogger("Entra a actualizarProyecto 5 ---------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                        UCMQuartzJob.class);
                BpProyInvFileRespDTO bpProyInvFileRespDTO2 = sessionFacadeBP.consultarBpProyInvFileRespPorId(archivo.getIdViabilidaResponsable());
                bpProyInvFileRespDTO2.setIdArchUcm(respuestaGestionArchivoUcm.getIdUcm() + "");
                sessionFacadeBP.guardarBpProyInvFileResp(bpProyInvFileRespDTO2);
            }
        } catch (Exception e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }

    }

}
