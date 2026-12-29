package co.gov.sdp.spdd.data.model.pa;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Sector
 * @author Freddy Sabogal
 * @version 1.0 06/05/22
 */
@Data
@Entity
@Table(name = "SPDD_REPORTE_SECTOR")
public class ReporteSector implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO_SECTOR")
    private String codigoSector;

    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;

}
