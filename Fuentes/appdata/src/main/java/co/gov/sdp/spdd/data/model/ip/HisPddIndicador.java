package co.gov.sdp.spdd.data.model.ip;


import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que contiene la estructura de la tabla SPDD_PDD_MP_INDICADOR_HIS para el generación del histórico de PDD
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Data
@Entity
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(name = "SP_PDD_HIS_MP_INDICADOR", procedureName = "SP_PDD_HIS_MP_INDICADOR", parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_ID_META_PROD_IND", type = Long.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_PONDERACION_INDICADOR", type = Float.class)
        }) })
@Table(name = "SPDD_PDD_MP_INDICADOR_HIS")
public class HisPddIndicador implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MP_INDICADOR_HIS")
    private Long idIndicadorHis;

    @Column(name = "PONDERACION")
    private Float ponderacion;

    @Column(name = "VIGENCIA")
    private String vigencia;

    @JoinColumn(name = "ID_META_PROD_IND", referencedColumnName = "ID_META_PROD_IND")
    @ManyToOne(optional = false)
    private PddMpIndicador pddMpIndicador;





}