package co.gov.sdp.spdd.data.model.view;

import lombok.Data;
import org.springframework.data.annotation.Immutable;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte V Planificaciones Entidad
 * @author P Pabon
 * @version 1.0 12/05/22
 */
@Entity
@Immutable
@Data
@Table(name = "V_PLANIFICACIONES_ENTIDAD")

public class VPlanificacionesEntidad implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "TIPO")
    private String tipo;

    @Id
    @Column(name = "ID_VALIDACION")
    private Long idValidacion;

    @Id
    @Column(name = "CODIGO_ENTIDAD")
    private String codigoEntidad;

    @Id
    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA")
    private Date fecha;

    @Id
    @Column(name = "ID_PLANIFICACION")
    private Long idPlanificacion;

    @Id
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @Id
    @Column(name = "ID_PLAN_DESARROLLO")
    private Long idPlanDesarrollo;

    @Id
    @Column(name = "ID_LS_PROCESO")
    private Long idLsProceso;
}
