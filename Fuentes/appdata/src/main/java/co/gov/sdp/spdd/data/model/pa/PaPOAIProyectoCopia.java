package co.gov.sdp.spdd.data.model.pa;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa POAI Proyecto Copia
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */
@Data
@Entity
@Table(name = "SPDD_PA_POAI_PROYECTO_COPIA")
public class PaPOAIProyectoCopia implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PA_POAI_COPIA")
	private Long idPaPOAICopia;

	@Basic(optional = false)
	@Column(name = "FECHA_COPIA")
	private Date fechaCopia;

	@Basic(optional = false)
	@Column(name = "ESTADO")
	private Long estado;

	@JoinColumn(name = "ID_POAI_PROYECTO", referencedColumnName = "ID_POAI_PROYECTO")
	@ManyToOne(optional = false)
	private PaPOAIProyecto idPOAIProyecto;
}
