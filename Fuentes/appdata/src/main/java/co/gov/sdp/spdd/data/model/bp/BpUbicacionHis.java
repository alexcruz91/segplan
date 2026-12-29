package co.gov.sdp.spdd.data.model.bp;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ubicacion His
 * @author Freddy Sabogal
 * @version 1.0 06/12/21
 */
@Data
@Entity
@Table(name = "SPDD_BP_UBICACION_HIS")
public class BpUbicacionHis implements Serializable {
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBI_HIS")
    private Long idUbiHis;

    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
    private BpProyectoInversion idProyInversion;

    @Basic(optional = false)
    @Column(name = "NIVEL_GEOGRAFICO")
    private Long nivelGeografico;

    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
}
