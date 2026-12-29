package co.gov.sdp.spdd.data.model.pa;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Entidad
 * @author Freddy Sabogal
 * @version 1.0 06/05/22
 */
@Data
@Entity
@Table(name = "SPDD_REPORTE_ENTIDAD")
public class ReporteEntidad implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO_DISTRITAL")
    private String codigoDistrital;

    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;

    @Basic(optional = false)
    @Column(name = "CODIGO_SECTOR")
    private String codigoSector;

    @Basic(optional = false)
    @Column(name = "SIGLA")
    private String sigla;
}
