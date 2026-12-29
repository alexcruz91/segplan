package co.gov.sdp.spdd.data.model.pa.historicas;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaCronogramaProgramaHisID;
import lombok.Data;

import javax.persistence.*;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pa Cronograma Programa His
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Data
@Entity
@Table(name = "SPDD_PA_CRONOGRAMA_PROGAMA_HIS")
public class PaCronogramaProgramaHis {

	@EmbeddedId
	private PaCronogramaProgramaHisID idProgramacion;
	
	@Basic(optional = false)
	@Column(name = "mes")
	private Long mes;
	
	@Basic(optional = false)
	@Column(name = "VIGENCIA")
	private Long vigencia;
	
	@Basic(optional = false)
	@Column(name = "VALOR")
	private Float valor;

	@JoinColumns({
			@JoinColumn(name = "ID_TAREA", referencedColumnName = "ID_TAREA"),
			@JoinColumn(name = "VERSION_TAREA", referencedColumnName = "VERSION")
	})
	@ManyToOne(optional = false)
	private PaCronogramaTareaHis idTarea;

	@JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
	@ManyToOne(optional = false)
	private ArgumentoListaSimple idLsEtapa;

	@Column(name = "ID_VALIDACION")
	private Long idValidacion;

}
