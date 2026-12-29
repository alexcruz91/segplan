package co.gov.sdp.spdd.web.bp.controller.reportes;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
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
import java.util.Arrays;
import java.util.Base64;

/**
 * Clase que permite controlar los componentes para generar pdf
 * @author Adan Quintero
 * @version 1.0 09/12/2020
 */
@Component
public class ComponentGeneratePDF {

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Implementación del metodo para hacer un directorio temporal
     * @param rutaFolder        String que contiene la ruta del directorio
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
     * Implementación del metodo para hacer un archivo temporal
     * @param ruta          String que contiene la ruta del directorio
     * @param pdfBytes      String que contiene la cantidad de Bytes del archivo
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
     * Implementación del metodo para unir pdf
     * @param rutaFolder        String que contiene la ruta del directorio
     */
    public void unirPdf(String rutaFolder) {
        try {
            PDFMergerUtility mergePdf = new PDFMergerUtility();
            File file = new File(rutaFolder);
            File[] filesInFolder;
            filesInFolder = file.listFiles();
            assert filesInFolder != null;
            Arrays.stream(filesInFolder).sorted().forEach(string ->{
                try{
                    mergePdf.addSource(string);
                }catch (Exception e){
                    e.printStackTrace();
                }
            });
            mergePdf.setDestinationFileName(rutaFolder + "/Unidos.pdf");
            mergePdf.mergeDocuments(MemoryUsageSetting.setupTempFileOnly());
        } catch (Exception e) {
            spddLogger.mensajeLogger("Error combinando los pdf:--"+ e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        }
    }

    /**
     * Implementación del metodo para unir nombre del pdf
     * @param rutaFolder        String que contiene la ruta del directorio
     * @param nombre            String que contiene el nombre del archivo
     * @param last              Boolean last
     */
    public void unirPdfName(String rutaFolder, String nombre, boolean last) {
        try {
            PDFMergerUtility mergePdf = new PDFMergerUtility();
            File fileFol = new File(rutaFolder);
            File[] filesInFolder;
            filesInFolder = fileFol.listFiles();
            assert filesInFolder != null;
            Arrays.stream(filesInFolder).sorted().forEach(string ->{
                try{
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
                }catch (Exception e){
                    e.printStackTrace();
                }
            });
            mergePdf.setDestinationFileName(rutaFolder + "/" + nombre + ".pdf");
            mergePdf.mergeDocuments(MemoryUsageSetting.setupMainMemoryOnly());
        } catch (Exception e) {
            spddLogger.mensajeLogger("Error combinando los pdf:--"+ e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, ComponentGeneratePDF.class);
        }
    }

    /**
     * Implementación del metodo para borrar carpeta temporal
     * @param nameFolder        String que contiene el nombre del directorio
     * @throws IOException      excepcion lectura o escritura archivo
     */
    public void deleteTemporalFolder(String nameFolder) throws IOException {
        File folder = new File(nameFolder);
        FileUtils.deleteDirectory(folder);
    }
}
