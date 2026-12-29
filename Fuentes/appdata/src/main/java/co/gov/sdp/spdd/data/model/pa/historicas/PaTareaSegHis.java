package co.gov.sdp.spdd.data.model.pa.historicas;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.*;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaTareaSegHisID;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Tarea Seg His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_TAREA_SEG_HIS")
public class PaTareaSegHis implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PaTareaSegHisID idSegTarea;

	@JoinColumns({
			@JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA"),
			@JoinColumn(name = "VERSION_TAREA", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaCronogramaTareaHis idTarea;

	@Basic(optional = false)
	@Column(name = "MES")
	private Long mes;

	@Basic(optional = true)
	@Column(name = "EJECUTADO")
	private Float ejecutado;

	@Basic(optional = false)
	@Column(name = "FECHA_CORTE")
	private Date fechaCorte;

	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;

}
