package co.gov.sdp.spdd.data.model.pa;


import lombok.Data;

import javax.persistence.*;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla que guarda la ultima fecha de cierre para actualizar geoproceso
 * @author Freddy Sabogal
 * @version 1.0 30/05/2023
 */
@Data
@Entity
@Table(name = "VC_FECHA_CIERRE")
public class VcFechaCierre {
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_VC_FECHA_CIERRE")
    private Long idVcFechaCierre;

    @Column(name = "FECHA_CIERRE")
    private Date fechaCierre;

    @Column(name = "ESTADO")
    private Integer estado;
}
