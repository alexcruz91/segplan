package co.gov.sdp.spdd.data.model.ip;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdl Nivel
 *
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_PDL_NIVEL")
public class PdlNivel implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PDL_NIVEL")
    private Long idPdlNivel;

    @Basic(optional = false)
    @Column(name = "COD_NIVEL")
    private Long codNivel;

    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;

    @JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
    @ManyToOne(optional = false)
    private Pdl idPlanLocal;

    @Column(name = "SUM_POND")
    private BigDecimal sumPond;

}
