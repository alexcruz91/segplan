package co.gov.sdp.nhspdd.common.dto;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Clase que muestra un ejemplo de DTO
 *
 * @author Pedro Pabon
 * @version 1.0 04/08/2022
 */
@Data
public class EjemploDTO {

    @Autowired
    SPDDLogger spddLogger;

    private String codigoEntidad;

    /**
     * Metodo constructor que permite la inicializacion de un Ejemplo con los datos indicados en la parametrizacion
     * @param lista Lista de DTO con datos a registrar
     */
    public EjemploDTO(Object[] lista) {
        if (lista != null && lista.length >= 1) {
            spddLogger.mensajeLogger("Fecha validación: " + lista[0], NHSPDDConstantes.SEVERIDAD_INFO, EjemploDTO.class);
        }
    }
}
