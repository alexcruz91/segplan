package co.gov.sdp.nhspdd.common.util;

import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import com.stellent.checkin.*;
import com.stellent.getfile.GetFile;
import com.stellent.getfile.GetFileByIDResult;
import com.stellent.getfile.GetFileByNameResult;
import com.stellent.getfile.GetFileSoap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.xml.ws.BindingProvider;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Map;

/**
 * Clase para gestionar archivos relacionados con UCM
 *
 * @author Freddy Sabogal
 * @version 1.0 15/07/2022
 */
public class GestionarArchivosUcm {

    Logger loggerGestion = LogManager.getLogger(GestionarArchivosUcm.class);
    private static final String CONST_FILE = "file:///";

    /**
     * Metodo para enviar documentos a servicio soap
     *
     * @param gestionArchivoUcmDTO DTO con datos a enviar
     * @return respuesta obtenida
     */
    public GestionArchivoUcmDTO enviarArchivoUcm(GestionArchivoUcmDTO gestionArchivoUcmDTO) {

        File file = null;
        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();
        Path rutaRelativaDocumento = Paths.get(gestionArchivoUcmDTO.getRutaDocumento());
        loggerGestion.info("Ruta relativa: " + rutaRelativaDocumento.toAbsolutePath());
        file = new File(rutaRelativaDocumento.toAbsolutePath().toString());
        if (file.exists()) {
            try {

                File rutaWsdl = this.obtenerCheckInWsdlTemporal();
                byte[] imageBytes = getBytesFromFile(file);

                CheckInUniversalResult objCheckInUniversalResult;
                String dDocName = "";
                String dDocTitle = file.getName().replace(".pdf", "");
                String dDocType = gestionArchivoUcmDTO.getTipoDocumento();
                String dDocAuthor = gestionArchivoUcmDTO.getUserNameUcm();
                String dSecurityGroup = gestionArchivoUcmDTO.getSecurityGroupUcm();
                String dDocAccount = "";
                IdcPropertyList customDocMetaData = obtenerMetadata(gestionArchivoUcmDTO);
                IdcFile primaryFile = new IdcFile();
                primaryFile.setFileName(file.getName());
                primaryFile.setFileContent(imageBytes);

                URL local = new URL(CONST_FILE + rutaWsdl.getAbsolutePath());

                CheckIn servicio = new CheckIn(local);
                CheckInSoap puerto = servicio.getCheckInSoap();

                BindingProvider stub = (BindingProvider) puerto;
                Map<String, Object> requestCtx = stub.getRequestContext();
                obtenerAutorizacion(requestCtx, gestionArchivoUcmDTO);

                objCheckInUniversalResult = puerto.checkInUniversal(dDocName, dDocTitle, dDocType, dDocAuthor,
                        dSecurityGroup, dDocAccount, customDocMetaData, primaryFile, null, null);
                respuesta.setMsgRespuesta(objCheckInUniversalResult.getStatusInfo().getStatusMessage());
                respuesta.setCodigoRespuesta(objCheckInUniversalResult.getStatusInfo().getStatusCode());
                respuesta.setIdUcm(objCheckInUniversalResult.getDID());

                CheckOutResult resultCheckOut = puerto.checkOut(objCheckInUniversalResult.getDID(), null);
                loggerGestion.info("ESTADO MSG DEL checkOut {} ", resultCheckOut.getStatusInfo().getStatusMessage());
                loggerGestion.info("ESTADO COD DEL checkOut {} ", resultCheckOut.getStatusInfo().getStatusCode());

                //Se elimina el archivo WSDL temporal
                Files.delete(rutaWsdl.toPath());

            } catch (Exception e) {
                respuesta.setMsgRespuesta(ConstantesUCM.PENDIENTE_UCM);
                loggerGestion.error(e);
            }
        } else {
            respuesta.setMsgRespuesta(ConstantesUCM.DOCUMENTO_NO_EXISTE);
        }
        return respuesta;
    }

    /**
     * Metodo para enviar documentos a servicio soap
     *
     * @param gestionArchivoUcmDTO DTO con datos a enviar
     * @return respuesta obtenida
     */
    public GestionArchivoUcmDTO enviarArchivoUcmFichaEbi(GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();
        try {

            File rutaWsdl = this.obtenerCheckInWsdlTemporal();
            byte[] imageBytes = gestionArchivoUcmDTO.getReporteBytes().getBytes();

            CheckInUniversalResult objCheckInUniversalResult;
            String dDocName = gestionArchivoUcmDTO.getNombreDocumento();
            String dDocTitle = gestionArchivoUcmDTO.getNombreDocumento();
            String dDocType = gestionArchivoUcmDTO.getTipoDocumento();
            String dDocAuthor = gestionArchivoUcmDTO.getUserNameUcm();
            String dSecurityGroup = gestionArchivoUcmDTO.getSecurityGroupUcm();
            String dDocAccount = "";
            IdcPropertyList customDocMetaData = obtenerMetadata(gestionArchivoUcmDTO);
            IdcFile primaryFile = new IdcFile();
            primaryFile.setFileName(gestionArchivoUcmDTO.getNombreDocumento());
            primaryFile.setFileContent(imageBytes);

            URL local = new URL(CONST_FILE + rutaWsdl.getAbsolutePath());
            CheckIn servicio = new CheckIn(local);
            CheckInSoap puerto = servicio.getCheckInSoap();

            Map<String, Object> requestCtx = ((BindingProvider) puerto).getRequestContext();
            obtenerAutorizacion(requestCtx, gestionArchivoUcmDTO);

            objCheckInUniversalResult = puerto.checkInUniversal(dDocName, dDocTitle, dDocType, dDocAuthor,
                    dSecurityGroup, dDocAccount, customDocMetaData, primaryFile, null, null);
            respuesta.setMsgRespuesta(objCheckInUniversalResult.getStatusInfo().getStatusMessage());
            respuesta.setCodigoRespuesta(objCheckInUniversalResult.getStatusInfo().getStatusCode());
            respuesta.setIdUcm(objCheckInUniversalResult.getDID());

            CheckOutResult resultCheckOut = puerto.checkOut(objCheckInUniversalResult.getDID(), null);
            loggerGestion.info("ESTADO MSG DEL checkOut {} ", resultCheckOut.getStatusInfo().getStatusMessage());
            loggerGestion.info("ESTADO COD DEL checkOut {} ", resultCheckOut.getStatusInfo().getStatusMessage());

            //Se elimina el archivo WSDL temporal
            Files.delete(rutaWsdl.toPath());

        } catch (Exception e) {
            respuesta.setMsgRespuesta(e.getMessage());
            loggerGestion.error(e);
        }
        return respuesta;
    }

    /**
     * Metodo para obtener un documento por id desde un soap
     *
     * @param gestionArchivoUcmDTO DTO con datos a enviar
     * @param idDocumento          ID del documento a obtener
     * @return resultado obtenido
     */
    public GestionArchivoUcmDTO getArchivoPorId(int idDocumento, GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();
        try {

            File rutaWsdl = this.obtenerGetFileWsdlTemporal();

            URL local = new URL(CONST_FILE + rutaWsdl.getAbsolutePath());
            GetFile servicio = new GetFile(local);
            GetFileSoap puerto = servicio.getGetFileSoap();

            Map<String, Object> requestCtx = ((BindingProvider) puerto).getRequestContext();
            obtenerAutorizacion(requestCtx, gestionArchivoUcmDTO);

            GetFileByIDResult objGetFileByIdResult = puerto.getFileByID(idDocumento, null, null);
            com.stellent.getfile.IdcFile archivo = objGetFileByIdResult.getDownloadFile();

            respuesta.setContenFile(archivo.getFileContent());
            respuesta.setNombreDocumento(archivo.getFileName());
            respuesta.setMsgRespuesta(objGetFileByIdResult.getStatusInfo().getStatusMessage());
            respuesta.setCodigoRespuesta(objGetFileByIdResult.getStatusInfo().getStatusCode());

            //Se elimina el archivo WSDL temporal
            Files.delete(rutaWsdl.toPath());

        } catch (Exception e) {
            respuesta.setMsgRespuesta(e.getMessage());
            loggerGestion.error(e);
        }

        return respuesta;
    }

    /**
     * Metodo para obtener un archivo por nombre desde el soap
     *
     * @param gestionArchivoUcmDTO DTO con datos a enviar
     * @param nombreDocumento      nombre del documento a obtener
     * @return resultado obtenido
     */
    public GestionArchivoUcmDTO getArchivoPorNombre(String nombreDocumento, GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        GestionArchivoUcmDTO respuesta = new GestionArchivoUcmDTO();
        try {

            File rutaWsdl = this.obtenerGetFileWsdlTemporal();

            URL local = new URL(CONST_FILE + rutaWsdl.getAbsolutePath());
            GetFile servicio = new GetFile(local);
            GetFileSoap puerto = servicio.getGetFileSoap();

            Map<String, Object> requestCtx = ((BindingProvider) puerto).getRequestContext();
            obtenerAutorizacion(requestCtx, gestionArchivoUcmDTO);

            GetFileByNameResult objGetFileByNameResult = puerto.getFileByName(nombreDocumento, null, null, null);
            com.stellent.getfile.IdcFile archivo = objGetFileByNameResult.getDownloadFile();

            respuesta.setContenFile(archivo.getFileContent());
            respuesta.setNombreDocumento(archivo.getFileName());
            respuesta.setMsgRespuesta(objGetFileByNameResult.getStatusInfo().getStatusMessage());
            respuesta.setCodigoRespuesta(objGetFileByNameResult.getStatusInfo().getStatusCode());

            //Se elimina el archivo WSDL temporal
            Files.delete(rutaWsdl.toPath());

        } catch (Exception e) {
            respuesta.setMsgRespuesta(e.getMessage());
            loggerGestion.error(e);
        }

        return respuesta;
    }

    /**
     * Metodo para obtener los Bytes de un archivo
     *
     * @param file Archivo a leer
     * @return Bytes del archivo
     * @throws IOException excepcion de lectura o escritura archivo
     */
    private static byte[] getBytesFromFile(File file) throws IOException {
        byte[] bytes;
        try (InputStream is = Files.newInputStream(file.toPath())) {

            long length = file.length();
            bytes = new byte[(int) length];

            int offset = 0;
            int numRead = 0;
            while (offset < bytes.length && (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
                offset += numRead;
            }
            if (offset < bytes.length) {
                return new byte[0];
            }
        }
        return bytes;
    }

    /**
     * Metodo para obtener las propiedades del metadata
     *
     * @param gestionArchivoUcmDTO DTO con datos a enviar
     * @return resultado obtenido
     */
    private IdcPropertyList obtenerMetadata(GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        IdcPropertyList listaPropiedades = new IdcPropertyList();

        IdcProperty propiedad = new IdcProperty();
        propiedad.setName(gestionArchivoUcmDTO.getCodigoEntidad() != null ? "xCodEntidadAL" : "");
        propiedad.setValue(
                gestionArchivoUcmDTO.getCodigoEntidad() != null ? gestionArchivoUcmDTO.getCodigoEntidad() : "");
        listaPropiedades.getProperty().add(propiedad);

        propiedad = new IdcProperty();
        propiedad.setName(gestionArchivoUcmDTO.getNombreEntidadAL() != null ? "xNomEntAL" : "");
        propiedad.setValue(
                gestionArchivoUcmDTO.getNombreEntidadAL() != null ? gestionArchivoUcmDTO.getNombreEntidadAL() : "");
        listaPropiedades.getProperty().add(propiedad);

        propiedad = new IdcProperty();
        propiedad.setName(gestionArchivoUcmDTO.getNombreProyecto() != null ? "xNombreproyecto" : "");
        propiedad.setValue(
                gestionArchivoUcmDTO.getNombreProyecto() != null ? gestionArchivoUcmDTO.getNombreProyecto() : "");
        listaPropiedades.getProperty().add(propiedad);

        propiedad = new IdcProperty();
        propiedad.setName(
                gestionArchivoUcmDTO.getCategoria() != null ? "xCategoria" : gestionArchivoUcmDTO.getCategoria());
        propiedad.setValue(gestionArchivoUcmDTO.getCategoria() != null ? gestionArchivoUcmDTO.getCategoria() : "");
        listaPropiedades.getProperty().add(propiedad);

        propiedad = new IdcProperty();
        propiedad.setName(gestionArchivoUcmDTO.getCodigoProyecto() != null ? "xCodProyecto" : "");
        propiedad.setValue(
                gestionArchivoUcmDTO.getCodigoProyecto() != null ? gestionArchivoUcmDTO.getCodigoProyecto() : "");
        listaPropiedades.getProperty().add(propiedad);

        propiedad = new IdcProperty();
        propiedad.setName(gestionArchivoUcmDTO.getConsecutivoArchivo() != null ? "xConsecutivoArchivo" : "");
        propiedad.setValue(
                gestionArchivoUcmDTO.getConsecutivoArchivo() != null ? gestionArchivoUcmDTO.getConsecutivoArchivo() : "");
        listaPropiedades.getProperty().add(propiedad);

        propiedad = new IdcProperty();
        propiedad.setName(gestionArchivoUcmDTO.getVerFichaEvi() != null ? "xVerFichaEBI" : "");
        propiedad.setValue(gestionArchivoUcmDTO.getVerFichaEvi() != null ? gestionArchivoUcmDTO.getVerFichaEvi() : "");
        listaPropiedades.getProperty().add(propiedad);

        return listaPropiedades;
    }

    /**
     * Metodo para obtener las autorizaciones
     *
     * @param requestCtx           Map con el request Ctx
     * @param gestionArchivoUcmDTO DTO con datos a enviar
     * @return una resquest Ctx
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Map obtenerAutorizacion(Map requestCtx, GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        requestCtx.put("javax.xml.ws.security.auth.username", gestionArchivoUcmDTO.getUserNameUcm());
        requestCtx.put("javax.xml.ws.security.auth.password", gestionArchivoUcmDTO.getPasswordUcm());
        requestCtx.put("Domain", Collections.singletonList(gestionArchivoUcmDTO.getUrlAuth()));
        requestCtx.put("javax.xml.ws.soap.http.soapaction.use", Boolean.TRUE);
        requestCtx.put("javax.xml.ws.session.maintain", Boolean.TRUE);
        requestCtx.put("javax.xml.ws.soap.http.soapaction.uri", "http://schemas.xmlsoap.org/wsdl/soap/");
        requestCtx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, gestionArchivoUcmDTO.getUrlService());
        return requestCtx;
    }

    /**
     * Metodo que permite obtener Chek In Wsdl Temporal
     *
     * @return un archivo con la informacion solicitada
     * @throws IOException excepcion lectura o escritura archivo
     */
    private File obtenerCheckInWsdlTemporal() throws IOException {
        File file = null;
        OutputStream salida = null;
        InputStream inputStream = null;
        try {

            ClassLoader classLoader = getClass().getClassLoader();
            inputStream = classLoader.getResourceAsStream("wsdl/CheckIn.wsdl");
            file = File.createTempFile("CheckIn", ".wsdl");

            salida = Files.newOutputStream(file.toPath());
            byte[] buf = new byte[1024];
            int len;
            while ((len = inputStream.read(buf)) > 0) {
                salida.write(buf, 0, len);
            }

            return file;
        } finally {
            if (salida != null) {
                salida.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    /**
     * Metodo que permite obtener Wsdl Temporal
     *
     * @return un archivo con la informacion solicitada
     * @throws IOException excepcion lectura o escritura archivo
     */
    private File obtenerGetFileWsdlTemporal() throws IOException {
        File file = null;
        OutputStream salida = null;
        InputStream inputStream = null;
        try {

            ClassLoader classLoader = getClass().getClassLoader();
            inputStream = classLoader.getResourceAsStream("wsdl/GetFile.wsdl");

            file = File.createTempFile("GetFile", ".wsdl");

            salida = Files.newOutputStream(file.toPath());
            byte[] buf = new byte[1024];
            int len;
            while ((len = inputStream.read(buf)) > 0) {
                salida.write(buf, 0, len);
            }

            return file;
        } finally {
            if (salida != null) {
                salida.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

}
