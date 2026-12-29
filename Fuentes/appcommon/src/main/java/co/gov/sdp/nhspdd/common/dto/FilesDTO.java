/**
 *
 */
package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad Files
 *
 * @author Freddy Sabogal
 * @version 1.0 18/06/2021
 */
@Data
public class FilesDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<String> linea;
    private int numLinea;
    private boolean tieneError;
    private String descripcionErrorFila;
    private List<ErroresPorCampoDTO> erroresPorCampoDTO;
    private LinkedHashMap<String, String> mapCampos;

}
