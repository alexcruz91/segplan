package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Afs POAI
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/20
 */
@Data
@Entity
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(name = "sp_spdd_copy_poai", procedureName = "sp_spdd_copy_poai",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversion", type = Long.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversionNuevo", type = Long.class)
                }),
        @NamedStoredProcedureQuery(name = "SP_SPDD_HIS_POAI", procedureName = "SP_SPDD_HIS_POAI",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_IDAPERTURA", type = Long.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_IDPROY_INVERSION", type = Long.class)
                }),
        @NamedStoredProcedureQuery(name = "SP_SPDD_DEL_HIS_POAI", procedureName = "SP_SPDD_DEL_HIS_POAI",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_IDAPERTURA", type = Long.class),
                })
})
@Table(name = "SPDD_PA_AFS_POAI")
public class PaAfsPOAI implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PA_POAI")
    private Long idPaPOAI;

    @Basic(optional = false)
    @Column(name = "VIGENCIA")
    private Long vigencia;

    @JoinColumn(name = "ID_LS_ESTADO_POAI", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEstadoPOAI;

    @JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = true)
    private Pdd idPlanDesarrollo;

    @JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
    @ManyToOne(optional = true)
    private Pdl idPlanLocal;
}
