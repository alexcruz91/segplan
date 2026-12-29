package co.gov.sdp.spdd.data.model.pa;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Avance Recurso Proy Pl
 * @author Freddy Sabogal
 * @version 1.0 10/08/22
 */
@Entity
@Table(name = "SPDD_PA_AVANCE_RECURSO_PROY_PL")
@Data
public class PaAvanceRecursoProyPl {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_GEO_UBI_PL")
    private Long idGeoUbiPl;

    @Column(name = "NOM_PROYECTO")
    private String nomProyecto;

    @Column(name = "NOM_ENTIDAD")
    private String nomEntidad;

    @Column(name = "NOM_ACTIVIDAD")
    private String nomActividad;

    @Column(name = "RECURSOS_PRESUPUESTO")
    private BigDecimal recursosPresupuesto;

    @Column(name = "OBJECTID")
    private Long objectId;

    @Column(name = "COD_PROYECTO")
    private Long codProyecto;
}
