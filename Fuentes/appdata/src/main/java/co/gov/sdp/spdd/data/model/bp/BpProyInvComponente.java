package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;
import java.math.BigDecimal;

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
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proy Inv Componente
 * @author Bryan Munoz
 * @version 1.0 31/03/20
 */
@Entity
@Table(name = "SPDD_BP_PROY_INV_COMPONENTE")
@Data
public class BpProyInvComponente implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "ID_COMPONENTE_INV")
	private Long idComponenteInv;
	@JoinColumn(name = "ID_LS_INSUMO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsInsumo;
	@JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
	@ManyToOne(optional = false)
	private BpProyectoInversion idProyInversion;
	@JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO")
	@ManyToOne(optional = false)
	private BpProyInvProducto idProducto;
	@JoinColumn(name = "ID_ACTIVIDAD", referencedColumnName = "ID_ACTIVIDAD")
	@ManyToOne(optional = false)
	private BpProyInvActividad idActividad;
	@Column(name = "GUARDADO") 
	private Long guardado;
	
}