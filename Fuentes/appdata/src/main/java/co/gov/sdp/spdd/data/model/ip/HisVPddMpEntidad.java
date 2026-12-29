package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
import java.math.BigInteger;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte His V Pdd Mp Entidad
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_HIS_V_PDD_MP_ENTIDAD")
public class HisVPddMpEntidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_MP_ENTIDAD")
    private Long idMpEntidad;
    @Column(name = "MAGNITUD")
    private BigInteger magnitud;
    @Column(name = "CODIGO_ENTIDAD")
    private String codigoEntidad;
    @Column(name = "ESTADO")
    private Short estado;
    @JoinColumn(name = "ID_META_PRODUCTO", referencedColumnName = "ID_META_PRODUCTO")
    @ManyToOne
    private HisVPddMetaProducto idMetaProducto;

}
