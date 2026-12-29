package co.gov.sdp.spdd.data.model.bp;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proy Inv Especif
 * @author Bryan Munoz
 * @version 1.0 31/03/20
 */
@Entity
@Table(name = "SPDD_BP_PROY_INV_ESPECIF")
@Data
public class BpProyInvEspecif implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID_PROY_OBJ_ESPECIF")
    private Long idProyObjEspecif;
    
    @Basic(optional = false)
    @Column(name = "ESPECIFICO")
    private String especifico;
    
    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
    private BpProyectoInversion idProyInversion;
    
    @Basic(optional = false)
    @Column(name = "ESTADO_BALANCEO")
    private Long estadoBalanceo;
}
