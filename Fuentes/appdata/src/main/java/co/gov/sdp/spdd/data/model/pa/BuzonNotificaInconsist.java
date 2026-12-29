package co.gov.sdp.spdd.data.model.pa;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Buzon Notifica Inconsist
 * @author Freddy Sabogal
 * @version 1.0 02/05/22
 */
@Data
@Entity
@Table(name = "SPDD_BUZON_NOTIFICA_INCONSIST")
public class BuzonNotificaInconsist implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_BUZON_INC")
    private Long idBuzonInc;

    @Column(name = "ID_BUZON_NOTIFICA")
    @Basic(optional = true)
    private Long idBuzonNotifica;

    @Column(name = "ID_INCONSISTENCIA")
    @Basic(optional = true)
    private Long idInconsistencia;

    @Column(name = "ID_INCONSIST_SEG")
    @Basic(optional = true)
    private Long idInconsistSeg;

}
