package co.gov.sdp.spdd.data.model.ip;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Mp Indicador
 *
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_PDD_MP_INDICADOR")
public class PddMpIndicador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_META_PROD_IND")
    private Long idMetaProdInd;

    @Column(name = "ES_PDD")
    private Long esPdd;

    @Column(name = "SUM_POND")
    private BigDecimal sumPond;

    @JoinColumn(name = "ID_INDICADOR", referencedColumnName = "ID_INDICADOR")
    @ManyToOne(optional = false)
    private PddIndicador idIndicador;

    @JoinColumn(name = "ID_META_PRODUCTO", referencedColumnName = "ID_META_PRODUCTO")
    @ManyToOne(optional = false)
    private PddMetaProducto idMetaProducto;

    @Column(name = "ES_FORMULACION")
    private Long esFormulacion;

    @Column(name = "FECHA_CREACION")
    private Date fechaCreacionPddMpIndicador;

    @Column(name = "PONDERACION")
    private Float ponderacionMpIndicador;

    @JoinColumn(name = "ID_LS_AGREGACION", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne
    private ArgumentoListaSimple idLsAgregacionMpIndicador;

    @JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO", nullable = true)
    @ManyToOne(optional = true)
    private ArgumentoListaSimple idLsEstado;


}
