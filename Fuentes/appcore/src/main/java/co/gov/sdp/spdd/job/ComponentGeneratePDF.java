package co.gov.sdp.spdd.job;

import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionRegistrarService;
import org.apache.commons.io.FileUtils;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Base64;

/**
 * Funciones para la creacion y combinacion de archivos pdf para el modulo de
 * Reporte Ficha Ebi
 *
 * @author Adan Quintero
 * @version 1.0 21/09/2021
 */
@Component
public class ComponentGeneratePDF {

    @Autowired
    IPAProgramacionRegistrarService paProgramacionRegistrarService;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Funcion que permite crear una carpeta temportal
     *
     * @param rutaFolder String que contiene la ruta donde se va a alojar la carpeta
     */
    public void makeTemporalFolder(String rutaFolder) {
        File folder = new File(rutaFolder);
        if (folder.mkdirs()) {
            spddLogger.mensajeLogger("Carpeta Creada Correctamente" + folder.getName(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        } else {
            spddLogger.mensajeLogger("No se pudo crear la carpeta" + folder.getName(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        }
    }

    /**
     * Funcion que permite crear un archivo temportal
     *
     * @param ruta     String que contiene la ruta donde se va a alojar el archivo
     * @param pdfBytes String que contiene el peso del archivo en bytes
     */
    public void makeTemporalFile(String ruta, String pdfBytes) {
        File file = new File(ruta);
        try (FileOutputStream fos = new FileOutputStream(file)) {
            byte[] decoder = Base64.getDecoder().decode(pdfBytes);
            fos.write(decoder);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * Funcion que permite unir un pdf
     *
     * @param rutaFolder String que contiene la ruta donde se va a alojar la carpeta
     */
    public void unirPdf(String rutaFolder) {
        try {
            PDFMergerUtility mergePdf = new PDFMergerUtility();
            File file = new File(rutaFolder);
            File[] filesInFolder;
            filesInFolder = file.listFiles();
            assert filesInFolder != null;
            Arrays.stream(filesInFolder).sorted().forEach(string -> {
                try {
                    mergePdf.addSource(string);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            spddLogger.mensajeLogger("/Unidos.pdf" + rutaFolder, NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
            mergePdf.setDestinationFileName(rutaFolder + "/Unidos.pdf");
            mergePdf.mergeDocuments(MemoryUsageSetting.setupMainMemoryOnly());
        } catch (Exception e) {
            spddLogger.mensajeLogger("Error combinando los pdf:--" + e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        }
    }

    /**
     * Funcion que permite unir el nombre de dos pdfs
     *
     * @param rutaFolder String que contiene la ruta donde se alojan los pdfs
     * @param nombre     String que contiene el nombre del pdf
     * @param last       Boolean que contiene el  ultimo nombre del pdf
     * @param job        objeto de tipo JobFichaEbi necesario para ejecutar la funcion
     * @throws SQLException excepcion general de Segplan
     */
    public void unirPdfName(String rutaFolder, String nombre, boolean last, JobFichaEbi job) throws SQLException {
        try {
            PDFMergerUtility mergePdf = new PDFMergerUtility();
            File fileFol = new File(rutaFolder);
            File[] filesInFolder;
            filesInFolder = fileFol.listFiles();
            assert filesInFolder != null;
            Arrays.stream(filesInFolder).sorted().forEach(string -> {
                try {
                    int longitud = string.toString().length();
                    String cadenaFinal = string.toString().substring(longitud - 10, longitud);
                    if (last) {
                        if (cadenaFinal.equals("Unidos.pdf")) {
                            mergePdf.addSource(string);
                        }
                    } else {
                        if (!cadenaFinal.equals("Unidos.pdf")) {
                            mergePdf.addSource(string);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            spddLogger.mensajeLogger(rutaFolder + "/" + nombre + ".pdf", NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
            mergePdf.setDestinationFileName(rutaFolder + "/" + nombre + ".pdf");
            mergePdf.mergeDocuments(MemoryUsageSetting.setupMainMemoryOnly());
        } catch (Exception e) {
            spddLogger.mensajeLogger("Error combinando los pdf:--" + e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
            paProgramacionRegistrarService.spActualizaConError(job);
        }
    }

    /**
     * Metodo que permite eliminar una carpeta temporal
     *
     * @param nameFolder String que contiene el nombre de la carpeta a eliminar
     * @throws IOException excepción al intentar leer o escribir en un archivo
     */
    public void deleteTemporalFolder(String nameFolder) throws IOException {
        File folder = new File(nameFolder);
        if (Files.deleteIfExists(Paths.get(nameFolder))) {
            spddLogger.mensajeLogger("El directorio " + nameFolder + " ha sido borrado correctamente" + folder.getName(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        } else {
            spddLogger.mensajeLogger("El directorio " + nameFolder + " no se ha podido borrar" + folder.getName(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        }
        FileUtils.deleteDirectory(folder);
    }
}
