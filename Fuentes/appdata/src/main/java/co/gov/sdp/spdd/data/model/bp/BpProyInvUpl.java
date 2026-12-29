package co.gov.sdp.spdd.data.model.bp;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Aporte Ciudadano
 * @author Jaider Pinto
 * @version 1.0 18/07/23
 */
@Getter
@Setter
@Entity
@Table(name = "SPDD_BP_PROY_INV_UPL")
public class BpProyInvUpl implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID_UPL")
    private Long idUpl;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ID_LS_UPL", nullable = false)
    private ArgumentoListaSimple idLsUpl;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ID_PROY_INVERSION", nullable = false)
    private BpProyectoInversion idProyInversion;

}