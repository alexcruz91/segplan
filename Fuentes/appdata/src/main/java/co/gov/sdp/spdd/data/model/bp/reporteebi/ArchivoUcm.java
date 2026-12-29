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
import lombok.NoArgsConstructor;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Archivo Ucm
 * @author Alexander Chiran
 * @version 1.0 16/05/21
 */
@Entity
@Table(name = "SPDD_ARCHIVO_UCM")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ArchivoUcm implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqArchivoUcm")
	@SequenceGenerator(name = "seqArchivoUcm", sequenceName="SEQ_SPDD_ARCHIVO_UCM", initialValue=1, allocationSize = 1)
	@Basic(optional = false)
	@Column(name = "ID_ARCHIVO_UCM")
	private Long idArchivoUcm;
	
	@Basic(optional = false)
	@Column(name = "RUTA_DOCUMENTO")
	private String rutaDocumento;

	@Column(name = "TIPO_DOCUMENTO")
	private String tipoDocumento;
	
	@Column(name = "ID_DOCUMENTO")
	private int idDocumento;
	
	@Column(name = "NOMBRE_DOCUMENTO")
	private String nombreDocumento;
	
	@Column(name = "CODIGO_ENTIDAD")
	private String codigoEntidad;

	@Column(name = "NOMBRE_ENTIDAD_AL")
	private String nombreEntidadAl;
	
	@Column(name = "CODIGO_PROYECTO")
	private String codigoProyecto;

	@Column(name = "NOMBRE_PROYECTO")
	private String nombreProyecto;
	
	@Column(name = "CATEGORIA")
	private String categoria;
	
	@Column(name = "CONSECUTIVO_ARCHIVO")
	private String consecutivoArchivo;

	@Column(name = "NOMBRE_ENTIDAD_A")
	private String nombreEntidadA;
	
	@Column(name = "VESION_FICHA_EBI")
	private String versionFichaEbi;
		
	@Column(name = "ID_UCM")
	private Long idUcm;
	
	@Column(name = "ESTADO_ENVIO")
	private String estadoEnvio;
	
	@Column(name = "FECHA_CREACION")
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaCreacion;	
	
	@Column(name = "ID_PROY_INVERSION")
	private Long idProyInversion;
	
	@Column(name = "ID_ESTUDIO")
	private Long idEstudio;
	
	@Column(name = "ID_ARCHIVO_ARBOL")
	private Long idArchivoArbol;
	
	@Column(name = "ID_ARCHIVO_FORMULA")
	private Long idArchivoFormula;
	
	@Column(name = "ID_VIABILIDAD_RESPONSABLE")
	private Long idViabilidaResponsable;
	
	@Column(name = "CHECKIN_MSG_UCM")
	private String checkInMensaje;
	
	@Column(name = "CHECKIN_COD_MSG_UCM")
	private Integer checkInCodigoMensaje;
	
}
