package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Pot Obra
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_POT_OBRA")
public class PaActUbiPotObra implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBI_OBRA")
    private Long idUbiObra;
    
    @JoinColumn(name = "ID_PI_OBRA_POT", referencedColumnName = "ID_PI_OBRA_POT")
    @ManyToOne
    private BpProyInvObraPot idPiObraPot;
    
    @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
    @ManyToOne(optional = false)
    private PaActUbicacion idPaUbicacion;

    @Column(name = "VERSION_ORIGEN")
    private Long versionOrigen;
}
