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
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLinea;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPmr;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Inconsistencia
 * @author Da
 * niel Trujillo
 * @version 1.0 18/08/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_INCONSISTENCIA")
public class PaInconsistencia implements Serializable{

	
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
	
    @JoinColumn(name = "ID_LS_ESTADO_INC", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
	private ArgumentoListaSimple idLsEstadoInc;
	
    @Basic(optional = true)
    @Column(name = "JUSTIFICACION")
	private String justificacion;
	
    @Basic(optional = true)
    @Column(name = "VIGENCIA")
	private Long vigencia;
	
    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;
	
    @Basic(optional = false)
    @Column(name = "MOMENTO")
	private Long momento;

    @JoinColumn(name = "ID_PDD", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = true)
    private Pdd idPdd;

    @JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
    @ManyToOne(optional = true)
    private Entidad codigoEntidad;
	
	
}
