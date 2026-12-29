package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ReportesParams
 *
 * @author Pedro Pabon
 * @version 1.0 27/05/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReportesParamsDTO extends RespuestaDTO {
    private Long idPdd;
    private Long year;
    private Long version;
    private Long fechaReporte;
    private String codigoEntidad;
    private String idProyecto;
    private String localizacion;
    private String localidad;
    private String departamento;
    private String municipio;
    private String selectReporte;
    private String tipoDoc;
    private String idTemaTransversal;
    private String equipamiento;
    private String idPoliticaPublica;
    private String idSector;
    private Long idPlanificacion;
    private String idPoblacion;
    private String upr;
    private String upz;
    private String condicionPoblacional;

    // Parametros procedimiento
    private String planApertura;
    private String planValidacion;
    private String proyectoConcat;
    private String localidadPro;
    private Integer localizacionPro;
    private String departamentoPro;
    private String municipioPro;
    private String politicaPro;
    private String equipoPro;
    private String poblacionPro;
    private String condicionPro;
    private String uprPro;
    private String upzPro;

    //IP
    private String fechaCorte;
    private Long idNivel1;
    private Long idNivel2;
    private Long idNivel3;
    private Long idMetaResultado;
    private Long idMetaProducto;
    private Long idPdl;
    private String idComponente;
    private Long idNivel;
    private Long idVigencia;
    private Long fecha;

    //IP-TRANSVERSAL
    private Long idEntidad;
    private Long idTema;
    private Long idSubtema;
    private Long idUbicacion;

}
