package co.gov.sdp.spdd.data.model.pa.seguimiento;


import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorEntidad;
import co.gov.sdp.spdd.data.model.pa.seguimiento.id.PaIndicadorSegID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Indicador Seg
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_INDICADOR_SEG")
public class PaIndicadorSeg implements Serializable {

    @EmbeddedId
    private PaIndicadorSegID idPaIndicador;

    @JoinColumn(name = "ID_MP_IND_ENTIDAD", referencedColumnName = "ID_MP_IND_ENTIDAD")
    @ManyToOne(optional = false)
    private PddMpIndicadorEntidad idMpIndEntidad;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @Column(name = "MAGNITUD")
    private BigDecimal magnitud;

    @JoinColumn(name = "ID_LS_ESTADO_PA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEstadoPa;

    @JoinColumn(name = "ID_LS_TIPO_ANUALIZA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne
    private ArgumentoListaSimple idLsTipoAnualiza;

    @Column(name = "FECHA_LB")
    private Date fechaLB;

    @Column(name = "YEAR_LB")
    private Long yearLB;

    @Column(name = "FECHA_MODIFICADA")
    private boolean fechaModificada;

    @Column(name = "OBSERVACIONES")
    private String observaciones;

}
