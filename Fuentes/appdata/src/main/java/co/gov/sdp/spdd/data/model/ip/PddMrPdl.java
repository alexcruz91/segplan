package co.gov.sdp.spdd.data.model.ip;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd Mr Pdl
 *
 * @author eleal@sumset.com
 * @version 1.0 13/09/20
 */
@Data
@Entity
@Table(name = "SPDD_PDD_MR_PDL")
public class PddMrPdl {

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PDD_MR_PDL")
    private Long idPddMrPdl;

    @JoinColumn(name = "ID_META_RESULTADO", referencedColumnName = "ID_META_RESULTADO")
    @ManyToOne(optional = false)
    private PddMetaResultado idMetaResultado;

    @JoinColumn(name = "ID_PROY_ESTRATEGICO_LOCAL", referencedColumnName = "ID_ATRIBUTO")
    @ManyToOne(optional = false)
    private PdlNivelAtributo idProyEstrategicoLocal;

    @Column(name = "SUM_POND")
    private BigDecimal sumPondPddMrPdl;

    @JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne
    private ArgumentoListaSimple idLsEstado;

    @Column(name = "PONDERACION")
    private Float ponderacion;

}
