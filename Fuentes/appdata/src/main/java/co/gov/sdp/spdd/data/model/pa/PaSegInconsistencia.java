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

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Seg Inconsistencia
 * @author Freddy Sabogal
 * @version 1.0 02/05/22
 */
@Data
@Entity
@Table(name = "SPDD_PA_SEG_INCONSISTENCIA")
public class PaSegInconsistencia implements Serializable{

	
	private static final long serialVersionUID = 1L;
	
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_INCONSISTENCIA")
	private Long idInconsistencia;
	
    @Basic(optional = false)
    @Column(name = "MODULO")
	private String modulo;
    
    @Basic(optional = true)
    @Column(name = "SUBMODULO")
	private String subModulo;
	
    @Basic(optional = false)
    @Column(name = "TIPO")
	private Long tipo;
	
    @Basic(optional = false)
    @Column(name = "BLOQUEANTE")
	private Long bloqueante;
	
    @Basic(optional = false)
    @Column(name = "CONSECUTIVO")
	private Long consecutivo;
	
    @Basic(optional = true)
    @Column(name = "DESCRIPCION")
	private String descripcion;
	
    @JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
	private ArgumentoListaSimple idLsEstado;
	
    @Basic(optional = true)
    @Column(name = "JUSTIFICACION")
	private String justificacion;
	
    @Basic(optional = true)
    @Column(name = "VIGENCIA")
	private Long vigencia;
	
    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = true)
	private BpProyectoInversion idProyInversion;
	
    @JoinColumn(name = "ID_PDD", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = false)
	private Pdd idPdd;

    @Basic(optional = true)
    @Column(name = "CODIGO_ENTIDAD")
    private String codigoEntidad;
	
}
