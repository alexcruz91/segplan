package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Pojo para la generacion del reporte pdd recursos por nivel y sector
 *
 * @author eleal@sumset.com
 * @version 1.0 05/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddReporteRecursosNivelDTO extends RespuestaDTO {

    private Long idPdd;

    private Long codigoNivel;

    private String descripcionNivel;

    private String codigoSector;

    private String descripcionSector;

    private Double monto;

    private Long vigencia;

    private Double montoTotal1;

    private Double montoTotal2;

    private Double montoTotal3;

    private Double montoTotal4;

    private Double montoTotal5;

    private Long vigencia1;

    private Long vigencia2;

    private Long vigencia3;

    private Long vigencia4;

    private Long vigencia5;

    //-----------------Aux para validacion----------------------------------
    private String codigoEntidad;

    private String version;

    private Long formatoArchivo;

    //---------- Campos extra para recursos globales ------------------------
    private String programaGobierno;

    private Long idAtributoPadre;

    private Long idAtributo;

    private String denominacion;

    private Long idProyectoEstrategico;

    private Long banderMRMP;

    private String descripcionMeta;

    private String origenIndicador;

    private String descripcionPrb;

    private String causasPrb;

    private Long banderaProblematica;

    private Double montoGlobal;

    private int cantidadNiveles;
//-----------------Paramertros para los totales.........................

    private Double sumaMontoFila;

    private Double sumaMonto1Columna;

    private Double sumaMonto2Columna;

    private Double sumaMonto3Columna;

    private Double sumaMonto4Columna;

    private Double sumaMonto5Columna;

    private String nombrePlan;

    private String nombreVersion;

}
