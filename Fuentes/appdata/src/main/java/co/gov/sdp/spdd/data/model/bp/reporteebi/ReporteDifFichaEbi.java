package co.gov.sdp.spdd.data.model.bp.reporteebi;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Dif Ficha Ebi
 * @author Alexander Chiran
 * @version 1.0 08/05/21
 */
@Entity
@Table(name = "SPDD_REPORTE_DIF_FICHA_EBI")
@Data
@AllArgsConstructor
@ToString
public class ReporteDifFichaEbi implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqReporteDifFichaEbi")
	@SequenceGenerator(name = "seqReporteDifFichaEbi", sequenceName="SEQ_ID_REPORTE_DIF_FICHA_EBI", initialValue=1, allocationSize = 1)
	@Basic(optional = false)
	@Column(name = "ID_REPORTE_FICHA_EBI")
	private Long idReporteFichaEbi;
	
	@Basic(optional = false)
	@Column(name = "CODIGO_ENTIDAD")
	private String codigoEntidad;
	
	@Basic(optional = false)
	@Column(name = "CODIGO")
	private Long codigo;
	
	@Basic(optional = false)
	@Column(name = "SECCION")
	private String seccion;

	@Basic(optional = false)
	@Column(name = "CAMPO")
	private String campo;

	@Basic(optional = false)
	@Column(name = "DATO_1")
	private String dato1;

	@Basic(optional = false)
	@Column(name = "VERSION_1")
	private Long version1;

	@Basic(optional = false)
	@Column(name = "DATO_2")
	private String dato2;

	@Basic(optional = false)
	@Column(name = "VERSION_2")
	private Long version2;

	@Column(name = "FECHA_CREACION")
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaCreacion;

}
