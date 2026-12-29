package co.gov.sdp.nhspdd.common.dto;


import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.HashMap;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad RespuestaReporte
 *
 * @author Nicolas Zuluaga
 * @version 1.0 06/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RespuestaReporteDTO extends RespuestaDTO {

    /**
     * Codigo de respuesta generado en el proceso
     */
    private Integer codigoRespuesta;
    /**
     * Mensaje de respuesta generado en el proceso
     */
    private String mensajeRespuesta;
    /**
     * Nombre del documento a generar
     */
    private String nombrePlantilla;
    /**
     * Bytes de los reportes a exportar al front
     */
    private String reporteEnBytes;
    /**
     * Parametros enviados al reporte
     */
    private HashMap<String,Object> parametros;
    /**
     * Ruta del reporte
     */
    private String rutaReporte;
    /**
     * Nombre del reporte
     */
    private String nombreReporte;
    /**
     * Conexión base de datos
     */
    private boolean conexionBD;

    private List<String> subreportes;

    private String usuarioSolicitud;
    private boolean esAdminAFS;
    private String filtrosUtilizados;
}
