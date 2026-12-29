package co.gov.sdp.spdd.data.model.ip;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_ para el generación del histórico de PDD
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */

@Data
@Entity
@NamedStoredProcedureQuery(name = "SP_PDD_HIS_INDICADOR_ENTIDAD", procedureName = "SP_PDD_HIS_INDICADOR_ENTIDAD", parameters = {
        @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_ID_MP_IND_ENTIDAD", type = Long.class),
        @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_MAGNITUD_ENTIDAD", type = Float.class)
})
@Table(name = "SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_")
public class HisPddIndicadorEntidad implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MP_INDICADOR_ENTIDAD_HIS")
    private Long idIndicadorEntidadHis;

    @Column(name = "PONDERACION")
    private Float ponderacion;

    @Column(name = "VIGENCIA")
    private String vigencia;

    @Column(name ="MAGNITUD")
    private Float magnitud;

    @JoinColumn(name = "ID_MP_IND_ENTIDAD", referencedColumnName = "ID_MP_IND_ENTIDAD")
    @ManyToOne(optional = false)
    private PddMpIndicadorEntidad pddMpIndicadorEntidad;


}