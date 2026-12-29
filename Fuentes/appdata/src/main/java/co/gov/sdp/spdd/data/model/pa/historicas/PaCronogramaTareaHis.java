package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaCronogramaTareaHisID;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Tarea His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_TAREA_HIS")
public class PaCronogramaTareaHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaCronogramaTareaHisID idTarea;

	@Basic(optional = false)
	@Column(name = "CODIGO")
	private Long codigo;

	@JoinColumns({
			@JoinColumn(name = "ID_PA_CRONOGRAMA", referencedColumnName = "ID_PA_CRONOGRAMA"),
			@JoinColumn(name = "VERSION_CRONO", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaCronogramaHis idPaCronograma;

	@JoinColumns({
			@JoinColumn(name = "ID_TAREA_PADRE", referencedColumnName = "ID_TAREA"),
			@JoinColumn(name = "VERSION_TAREA", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = true)
	private PaCronogramaTareaHis idTareaPadre;

	@Basic(optional = true)
	@Column(name = "PONDERACION")
	private BigDecimal ponderacion;

	@JoinColumn(name = "ID_LS_TIPO_TAREA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsTipoTarea;

	@Basic(optional = true)
	@Column(name = "HITO")
	private Long hito;

	@Basic(optional = true)
	@Column(name = "DESCRIPCION")
	private String descripcion;

	@JoinColumn(name = "ID_LS_ESTADO_TAREA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = true)
	private ArgumentoListaSimple idLsEstadoTarea;

	@Basic(optional = true)
	@Column(name = "LOGRO")
	private Long logro;

	@Basic(optional = true)
	@Column(name = "ACTIVIDAD")
	private Long actividad;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;

}
