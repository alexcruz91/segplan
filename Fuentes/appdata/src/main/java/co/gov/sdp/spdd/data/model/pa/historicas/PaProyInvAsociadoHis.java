package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaProyInvAsociadoHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Proy Inv Asociado His
 * @author Freddy Sabogal
 * @version 1.0 01/09/22
 */
@Data
@Entity
@Table(name = "SPDD_PA_PROY_INV_ASOCIADO_HIS")
public class PaProyInvAsociadoHis implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PaProyInvAsociadoHisID idPaProyInv;

    @Basic(optional = false)
    @Column(name = "VERSION")
    private Long version;

    @Basic(optional = true)
    @Column(name = "PONDERACION")
    private Double ponderacion;

    @Basic(optional = false)
    @Column(name = "CODIGO")
    private Long codigo;

    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
    private BpProyectoInversion idProyInversion;

    @Basic(optional = true)
    @Column(name = "SUM_POND")
    private Double sumPond;

    @JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
    @ManyToOne(optional = false)
    private Entidad codigoEntidad;

    @JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
    @ManyToOne(optional = true)
    private Pdl idPlanLocal;

    @JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = true)
    private Pdd idPlanDesarrollo;

    @Basic(optional = false)
    @Column(name = "VERSION_SEGUIMIENTO")
    private Long versionSeguimiento;
}
