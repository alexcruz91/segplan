package co.gov.sdp.spdd.data.model.bp;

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
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Preg Viabilidad Dirig
 * @author Nicolas Zuluaga
 * @version 1.0 28/10/20
 */
@Entity
@Table(name = "SPDD_BP_PREG_VIABILIDAD_DIRIG")
@Data
public class BpPregViabilidadDirig implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "ID_PREG_DIRIG")
	private Long idPregDirig;
	
	@JoinColumn(name = "ID_LS_DIRIGIDO", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsDirigido;
	
	@JoinColumn(name = "ID_PREGUNTA_VIAB", referencedColumnName = "ID_PREGUNTA_VIAB")
	@ManyToOne(optional = false)
	private BpPreguntasViabilidad idPreguntaViab;

}
