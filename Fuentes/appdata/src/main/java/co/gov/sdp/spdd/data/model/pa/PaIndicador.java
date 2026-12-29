package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorEntidad;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Indicador
 * @author eleal@sumset.com
 * @version 1.0 13/10/20
 */
@Data
@Entity
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(name = "SP_TRASPASO_INDICADORES_REPRO", procedureName = "SP_TRASPASO_INDICADORES_REPRO", parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vigencia", type = Long.class)
        })
})
@Table(name = "SPDD_PA_INDICADOR")
public class PaIndicador implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PA_INDICADOR")
    private Long idPaIndicador;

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
