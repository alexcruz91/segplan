/**
 *
 */
package co.gov.sdp.nhspdd.common.util;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.validador.NHSPDDValidadores;
import org.springframework.stereotype.Component;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que contiene los metodos para gestionar los archivos
 *
 * @author Freddy Sabogal
 * @version 1.0 15/07/2022
 */
@Component
public class GestionarArchivos {

    /**
     * Lee un archivo
     *
     * @param archivo   archivo a leer
     * @param delimiter delimitador de salto de linea
     * @return resultado obtenido
     * @throws IOException excepcion lectura archivo
     */
    public List<FilesDTO> leerArchivo(InputStream archivo, String delimiter) throws IOException {
        List<FilesDTO> result = new ArrayList<>();
        InputStreamReader isReader = new InputStreamReader(archivo, StandardCharsets.ISO_8859_1);
        BufferedReader reader = new BufferedReader(isReader);
        String readLine = "";
        int numline = 1;

        while ((readLine = reader.readLine()) != null) {
            FilesDTO filesDTO = new FilesDTO();

            List<String> lstOutput = new ArrayList<>(Arrays.asList(readLine.split(delimiter)));
            lstOutput = lstOutput.stream().map(
                            p -> new String(p.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8))
                    .collect(Collectors.toList());
            filesDTO.setLinea(lstOutput);
            filesDTO.setNumLinea(numline);
            filesDTO.setTieneError(false);
            filesDTO.setDescripcionErrorFila(NHSPDDConstantes.DESCRIPCION_NA);
            filesDTO.setErroresPorCampoDTO(new ArrayList<>());
            result.add(filesDTO);
            numline += 1;
        }
        reader.close();
        return result;
    }

    /**
     * Convierte un XML a un DTO
     *
     * @param xmlString XML a convertur
     * @return DTO obtenido
     */
    public TablasDTO xmlStringToDTO(String xmlString) {
        TablasDTO result = new TablasDTO();
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(TablasDTO.class);
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            result = (TablasDTO) jaxbUnmarshaller.unmarshal(new StringReader(xmlString));
        } catch (JAXBException e) {
            return null;
        }
        return result;
    }

    /**
     * Compara los archivos XML con sus columnas
     *
     * @param lstFile     lista de archivos a comparar
     * @param lstColumnas lista de columnas a comparar
     * @return resultados obtenidos
     */
    public List<FilesDTO> comparaArchivosXML(List<FilesDTO> lstFile, List<ColumnasDTO> lstColumnas) {
        List<FilesDTO> result = new ArrayList<>();
        for (FilesDTO p : lstFile) {
            result.add(validarLineaXML(p, lstColumnas));
        }
        return result;
    }

    /**
     * Compara los archivos XMLSP con sus columnas
     *
     * @param lstFile       lista de archivos a comparar
     * @param lstParametros lista de parametros a comparar
     * @return resultados obtenidos
     */
    public List<FilesDTO> comparaArchivosXMLSP(List<FilesDTO> lstFile, List<ParametroDTO> lstParametros) {
        List<FilesDTO> result = new ArrayList<>();
        for (FilesDTO p : lstFile) {
            result.add(validarLineaXMLSP(p, lstParametros));
        }
        return result;
    }

    /**
     * Valida si las lineas del XML tienen error
     *
     * @param filesDTO    DTO del archivo
     * @param lstColumnas lista de columnas a validar
     * @return validacion realizada
     */
    public FilesDTO validarLineaXML(FilesDTO filesDTO, List<ColumnasDTO> lstColumnas) {
        String str = "";
        StringBuilder erroresPorCampo;
        String erroresPorFila = "";
        LinkedHashMap<String, String> campos = new LinkedHashMap<>();

        ErroresPorCampoDTO erroresPorCampoDTO = new ErroresPorCampoDTO();
        List<ErroresPorCampoDTO> lstErroresPorCampoDTO = new ArrayList<>();
        boolean errors = false;
        String stringError = "";

        if (filesDTO.getLinea().size() != lstColumnas.size()) {
            errors = true;

            erroresPorCampoDTO.setNombreCampo(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_TODOS_LOS_CAMPOS,
                    PaqueteMensajeEnum.MENSAJES));
            erroresPorCampoDTO.setDescripcionError(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_REGISTRO_ESTRUCTURA_INCORRECTA_ARCHIVO_PLANO,
                    PaqueteMensajeEnum.ERRORES));
            erroresPorCampoDTO.setTieneError(errors);
            lstErroresPorCampoDTO.add(erroresPorCampoDTO);
            erroresPorFila = armarErrorFila(lstErroresPorCampoDTO);
            for (int i = 0; i < lstColumnas.size(); i++) {
                campos.put(lstColumnas.get(i).getNombreCampo(), "");
            }
            filesDTO.setMapCampos(campos);
            filesDTO.setErroresPorCampoDTO(lstErroresPorCampoDTO);
            filesDTO.setTieneError(errors);
        } else {
            for (int num = 0; num < filesDTO.getLinea().size(); num++) {
                errors = false;
                stringError = "";
                erroresPorCampo = new StringBuilder(NHSPDDConstantes.DESCRIPCION_NA);
                erroresPorCampoDTO = new ErroresPorCampoDTO();
                str = filesDTO.getLinea().get(num);

                final int numero = num + 1;

                List<ColumnasDTO> columnasDTO = lstColumnas.stream()
                        .filter(item -> item.getPosicion().intValue() == numero).collect(Collectors.toList());

                if (!columnasDTO.isEmpty()) {
                    ColumnasDTO cnf = columnasDTO.get(0);
                    erroresPorCampoDTO.setNombreCampo(cnf.getNombreCampo());
                    erroresPorCampoDTO.setValorCampo(filesDTO.getLinea().get(num));
                    erroresPorCampoDTO.setTieneError(errors);
                    erroresPorCampoDTO.setTipoDato(cnf.getTipoDato());
                    erroresPorCampoDTO.setEsLlaveForanea(cnf.getEsLlaveForanea());
                    erroresPorCampoDTO.setEsValidacion(cnf.getEsValidacion());

                    campos.put(cnf.getNombreCampo(), filesDTO.getLinea().get(num));

                    boolean condicion1 = str.isEmpty();
                    boolean condicion2 = str.trim().equals("");
                    condicion1 = condicion1 || condicion2;

                    if (!condicion1) {
                        if (str.length() > cnf.getLongitud()) {
                            errors = true;
                            filesDTO.setTieneError(errors);
                            erroresPorCampoDTO.setTieneError(errors);
                            erroresPorCampo = new StringBuilder(String.format(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_LONGITUD_CAMPO,
                                    PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo()));
                        }
                        errors = false;
                        if (cnf.getTipoDato().toUpperCase().trim().equals(NHSPDDConstantes.TIPO_DATO_CHAR)) {
                            if (!NHSPDDValidadores.esAlphaNumericoConCaracteresEspeciales(str, true)) {
                                errors = true;
                                stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                        PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo(), "Alfanumerico");
                            }
                        } else if (cnf.getTipoDato().toUpperCase().trim().equals(NHSPDDConstantes.TIPO_DATO_URL)) {
                            if (!NHSPDDValidadores.esURL(str)) {
                                errors = true;
                                stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                        PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo(), "URL");
                            }
                        } else if (cnf.getTipoDato().toUpperCase().trim().equals(NHSPDDConstantes.TIPO_DATO_INTEGER)) {
                            if (!NHSPDDValidadores.esNumeroEntero(str)) {
                                errors = true;
                                stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                        PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo(), "Númerico");
                            }
                        } else if (cnf.getTipoDato().toUpperCase().trim().equals(NHSPDDConstantes.TIPO_DATO_DATE)) {
                            if (!NHSPDDValidadores.esValidoDateFormatDateShortWithSlashDMY(str)) {
                                errors = true;
                                stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                        PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo(), "Date con formato DD/MM/YYYY");
                            }
                        } else {
                            if (!NHSPDDValidadores.esValidoDoublePuntoDecimal(str)) {
                                errors = true;
                                stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                        PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo(), "Númerico con separador decimal con punto");
                            } else {
                                if (!NHSPDDValidadores.esValidoDouble(str)) {
                                    errors = true;
                                    stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                            PaqueteMensajeEnum.MENSAJES), cnf.getNombreCampo(), "Númerico con dos decimales");
                                }
                            }

                        }
                        if (errors) {
                            filesDTO.setTieneError(errors);
                            erroresPorCampoDTO.setTieneError(errors);

                            if (erroresPorCampo.toString().equals(NHSPDDConstantes.DESCRIPCION_NA)) {
                                erroresPorCampo = new StringBuilder("");
                            }
                            erroresPorCampo.append(erroresPorCampo.toString().equals("")
                                    ? stringError
                                    : NHSPDDConstantes.CARACTER_CONCATENAR + stringError);
                        }

                    } else {
                        errors = true;
                        filesDTO.setTieneError(errors);
                        erroresPorCampoDTO.setTieneError(errors);
                        erroresPorCampo = new StringBuilder(String.format(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_VALIDACION_ARCHIVO_CAMPO_VACIO, PaqueteMensajeEnum.ERRORES), cnf.getNombreCampo()));
                    }
                    erroresPorCampoDTO.setDescripcionError(erroresPorCampo.toString());
                    lstErroresPorCampoDTO.add(erroresPorCampoDTO);
                    filesDTO.setMapCampos(campos);
                    filesDTO.setErroresPorCampoDTO(lstErroresPorCampoDTO);
                }
            }
            erroresPorFila = armarErrorFila(lstErroresPorCampoDTO);
        }
        filesDTO.setDescripcionErrorFila(erroresPorFila);
        return filesDTO;
    }

    /**
     * Valida si las lineas del XMLSP tienen error
     *
     * @param filesDTO      DTO del archivo
     * @param lstParametros lista de parametros a validar
     * @return validacion realizada
     */
    public FilesDTO validarLineaXMLSP(FilesDTO filesDTO, List<ParametroDTO> lstParametros) {
        String str = "";
        StringBuilder erroresPorCampo;
        String erroresPorFila = "";
        LinkedHashMap<String, String> campos = new LinkedHashMap<>();

        ErroresPorCampoDTO erroresPorCampoDTO = new ErroresPorCampoDTO();
        List<ErroresPorCampoDTO> lstErroresPorCampoDTO = new ArrayList<>();
        boolean errors = false;
        String stringError = "";

        if (filesDTO.getLinea().size() != lstParametros.stream().filter(e -> e.getTipoParametro().equalsIgnoreCase("IN")).count()) {
            errors = true;

            erroresPorCampoDTO.setNombreCampo(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_TODOS_LOS_CAMPOS,
                    PaqueteMensajeEnum.MENSAJES));
            erroresPorCampoDTO.setDescripcionError(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_REGISTRO_ESTRUCTURA_INCORRECTA_ARCHIVO_PLANO,
                    PaqueteMensajeEnum.ERRORES));
            erroresPorCampoDTO.setTieneError(errors);
            lstErroresPorCampoDTO.add(erroresPorCampoDTO);
            erroresPorFila = armarErrorFila(lstErroresPorCampoDTO);
            for (int i = 0; i < lstParametros.size(); i++) {
                campos.put(lstParametros.get(i).getNombreParametro(), "");
            }

            filesDTO.setMapCampos(campos);
            filesDTO.setErroresPorCampoDTO(lstErroresPorCampoDTO);
            filesDTO.setTieneError(errors);
        } else {
            for (int num = 0; num < filesDTO.getLinea().size(); num++) {
                errors = false;
                stringError = "";
                erroresPorCampo = new StringBuilder(NHSPDDConstantes.DESCRIPCION_NA);
                erroresPorCampoDTO = new ErroresPorCampoDTO();
                str = filesDTO.getLinea().get(num);

                final int numero = num + 1;

                List<ParametroDTO> lstParametroDTO = lstParametros.stream()
                        .filter(item -> item.getPosicion() == numero).collect(Collectors.toList());

                if (!lstParametroDTO.isEmpty()) {
                    ParametroDTO cnf = lstParametroDTO.get(0);
                    erroresPorCampoDTO.setNombreCampo(cnf.getNombreParametro());
                    erroresPorCampoDTO.setValorCampo(filesDTO.getLinea().get(num));
                    erroresPorCampoDTO.setTieneError(errors);
                    erroresPorCampoDTO.setTipoDato(cnf.getTipoDato());
                    erroresPorCampoDTO.setTipoParametro(cnf.getTipoParametro());

                    campos.put(cnf.getNombreParametro(), filesDTO.getLinea().get(num));

                    boolean condicion1 = str.isEmpty();
                    boolean condicion2 = str.trim().equals("");
                    condicion1 = condicion1 || condicion2;

                    if (!condicion1) {
                        switch (cnf.getTipoDato().toUpperCase().trim()) {
                            case NHSPDDConstantes.TIPO_DATO_CHAR:
                                if (!NHSPDDValidadores.esAlphaNumericoConCaracteresEspeciales(str, true)) {
                                    errors = true;
                                    stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                            PaqueteMensajeEnum.MENSAJES), cnf.getNombreParametro(), "Alfanumerico");
                                }
                                break;
                            case NHSPDDConstantes.TIPO_DATO_URL:
                                if (!NHSPDDValidadores.esURL(str)) {
                                    errors = true;
                                    stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                            PaqueteMensajeEnum.MENSAJES), cnf.getNombreParametro(), "URL");
                                }
                                break;
                            case NHSPDDConstantes.TIPO_DATO_INTEGER:
                                if (!NHSPDDValidadores.esNumeroEntero(str)) {
                                    errors = true;
                                    stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                            PaqueteMensajeEnum.MENSAJES), cnf.getNombreParametro(), "Númerico");
                                }
                                break;
                            case NHSPDDConstantes.TIPO_DATO_DATE:
                                if (!NHSPDDValidadores.esValidoDateFormatDateShortWithSlashDMY(str)) {
                                    errors = true;
                                    stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                            PaqueteMensajeEnum.MENSAJES), cnf.getNombreParametro(), "Date con formato DD/MM/YYYY");
                                }
                                break;
                            default:
                                if (!NHSPDDValidadores.esValidoDoublePuntoDecimal(str)) {
                                    errors = true;
                                    stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                            PaqueteMensajeEnum.MENSAJES), cnf.getNombreParametro(), "Númerico con separador decimal con punto");
                                } else {
                                    if (!NHSPDDValidadores.esValidoDouble(str)) {
                                        errors = true;
                                        stringError = String.format(NHSPDDMensajes.obtenerMensaje(
                                                NHSPDDConstantes.MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO,
                                                PaqueteMensajeEnum.MENSAJES), cnf.getNombreParametro(), "Númerico con dos decimales");
                                    }
                                }

                                break;
                        }
                        if (errors) {
                            filesDTO.setTieneError(errors);
                            erroresPorCampoDTO.setTieneError(errors);

                            if (erroresPorCampo.toString().equals(NHSPDDConstantes.DESCRIPCION_NA)) {
                                erroresPorCampo = new StringBuilder("");
                            }
                            erroresPorCampo.append(erroresPorCampo.toString().equals("")
                                    ? stringError
                                    : NHSPDDConstantes.CARACTER_CONCATENAR + stringError);
                        }

                    } else {
                        errors = true;
                        filesDTO.setTieneError(errors);
                        erroresPorCampoDTO.setTieneError(errors);
                        erroresPorCampo = new StringBuilder(String.format(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_VALIDACION_ARCHIVO_CAMPO_VACIO, PaqueteMensajeEnum.ERRORES), cnf.getNombreParametro()));
                    }
                    erroresPorCampoDTO.setDescripcionError(erroresPorCampo.toString());
                    lstErroresPorCampoDTO.add(erroresPorCampoDTO);
                    filesDTO.setMapCampos(campos);
                    filesDTO.setErroresPorCampoDTO(lstErroresPorCampoDTO);
                }
            }
            erroresPorFila = armarErrorFila(lstErroresPorCampoDTO);
        }
        filesDTO.setDescripcionErrorFila(erroresPorFila);
        return filesDTO;
    }

    /**
     * Arma el error en las filas que encuentre
     *
     * @param lstErroresPorCampoDTO errores encontrados
     * @return linea de error
     */
    public String armarErrorFila(List<ErroresPorCampoDTO> lstErroresPorCampoDTO) {
        StringBuilder respuesta = new StringBuilder();
        if (lstErroresPorCampoDTO != null && !lstErroresPorCampoDTO.isEmpty()) {
            for (int i = 0; i < lstErroresPorCampoDTO.size(); i++) {
                if (!lstErroresPorCampoDTO.get(i).getDescripcionError().equals("NA")) {
                    if (i == lstErroresPorCampoDTO.size() - 1) {
                        respuesta.append(lstErroresPorCampoDTO.get(i).getDescripcionError());
                    } else {
                        respuesta.append(lstErroresPorCampoDTO.get(i).getDescripcionError())
                                .append(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                    }
                }
            }
        }
        return respuesta.toString();
    }


}
