package co.gov.sdp.spdd.data.model.pa;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla en el repositorio llamada SPDD_REPORTES_BACKGROUND
 *
 * @author Freddy Sabogal
 * @version 1.0 25/11/2024
 */
@Data
@Entity
@Table(name = "SPDD_REPORTE_BACKGROUND")
public class ReportesBackground implements Serializable {

    private static final long serialVersionUID = 1222L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_BACKGROUND")
    private Long idBackground;

    @Column(name = "USER_REQUEST")
    private String userRequest;

    @Column(name = "DATETIME_REQUEST")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datetimeRequest;

    @Basic(optional = false)
    @Column(name = "FILTERS")
    private String filters;

    @Column(name = "DATETIME_RESPONSE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datetimeResponse;

    @Column(name = "STATE")
    private short state;

}
