package co.gov.sdp.spdd.data.model.pa;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI V Proyecto
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_V_PROYECTO")
public class PaPOAIVProyecto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PA_POAI_V_PROY")
    private Long idPaPOAIVProy;

    @Basic(optional = false)
    @Column(name = "CODIGO_PROYECTO")
    private Long codigoProyecto;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = true)
    private Pdd idPlanDesarrollo;

    @JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
    @ManyToOne(optional = true)
    private Pdl idPlanLocal;

    @JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
    @ManyToOne(optional = false)
    private Entidad codigoEntidad;

    @JoinColumn(name = "VERSION", referencedColumnName = "ID_APERTURA")
    @ManyToOne(optional = false)
    private PaAfsPlanApertura version;

    @Basic(optional = true)
    @Column(name = "MAGNITUD")
    private BigDecimal magnitud;

    @Basic(optional = true)
    @Column(name = "RECURSOS")
    private BigDecimal recursos;

    @Basic(optional = true)
    @Column(name = "VERSION_POAI")
    private Long versionPOAI;

    @JoinColumn(name = "ID_PA_POAI_COPIA", referencedColumnName = "ID_PA_POAI_COPIA")
    @ManyToOne(optional = true)
    private PaPOAIProyectoCopia idPaPOAICopia;

    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
    private BpProyectoInversion idProyInversion;

    @JoinColumn(name = "PLANIFICACION_ACTUALIZACION", referencedColumnName = "ID_PLANIFICACION")
    @ManyToOne(optional = true)
    private PaAfsPlanificacion versionActualizacion;

}
