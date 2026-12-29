package co.gov.sdp.spdd.data.model.ip;

import lombok.Data;

import javax.persistence.*;

/**
 * Clase que contiene la estructura de la tabla SPDD_PDD_META_PRODUCTO_HIS para el generación del histórico de PDD
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Data
@Entity
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(name = "SP_PDD_HIS_META_PRODUCTO", procedureName = "SP_PDD_HIS_META_PRODUCTO", parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_ID_META_PRODUCTO", type = Long.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_PONDERACION_META_PRODUCTO", type = Float.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "P_MAGNITUD_META_PRODUCTO", type = Float.class)
        }) })
@Table(name = "SPDD_PDD_META_PRODUCTO_HIS")
public class HisPddMetaProducto {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PDD_META_PRODUCTO_HIS")
    private Long idMetaProductoHis;

    @Column(name = "PONDERACION")
    private Float ponderacion;

    @Column(name = "VIGENCIA")
    private String vigencia;

    @Column(name ="MAGNITUD")
    private Float magnitud;

    @JoinColumn(name = "ID_META_PRODUCTO", referencedColumnName = "ID_META_PRODUCTO")
    @ManyToOne(optional = false)
    private PddMetaProducto pddMetaProducto;



}