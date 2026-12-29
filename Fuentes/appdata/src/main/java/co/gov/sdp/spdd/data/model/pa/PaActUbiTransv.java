package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Act Ubi Transv
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_ACT_UBI_TRANSV")
public class PaActUbiTransv implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_UBI_TRANSV")
    private Long idUbiTransv;
    
    @NotFound(action = NotFoundAction.IGNORE)
    @JoinColumn(name = "ID_PA_UBICACION", referencedColumnName = "ID_PA_UBICACION")
    @ManyToOne(optional = false)
    private PaActUbicacion idPaUbicacion;
    
    @JoinColumn(name = "ID_SUBTEMA", referencedColumnName = "ID_SUBTEMA")
    @ManyToOne(optional = false)
    private PddSubtemaTransversal idSubtema;

    @Column(name = "VERSION_ORIGEN")
    private Long versionOrigen;
}

