package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbicacion
 *
 * @author Freddy Sabogal
 * @version 1.0 11/11/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbicacionDTO extends RespuestaDTO implements Serializable {

	private Long idPaUbicacion;

	private Long idProyInv;

	private Long codTematica;

	private Long codLimit;

	private Long idMetaPlan;

	private String denominacion;

	private Long idPaActividad;

	private String metaPlan;

	private String nombre;

	private String direccion;

	private String metaPlanComp;

	private String metaPlanVerbo;

	private BigDecimal metaPlanMagnitud;

	private String metaPlanUnidadMedida;

	private List<GeoUbicacionPlActTxDTO> geoPlActTx;

	private List<GeoUbicacionPgActTxDTO> geoPgActTx;

	private List<GeoUbicacionPtActTxDTO> geoPtActTx;

	private String ubicacionesConcatenadas;

	private Long idUbicacionCopia;

	private Long copiarTransversales;

	private Long copiarPoliticas;

	private Long copiarEquipamientos;

	private Long idPaUbicacionOrigen;
	
	private Long idLsPoblacion;
	
	private Long idLsTipoProgr;
	
	private Long aplicaTema;

	// Campos extras para POAI

	private BigDecimal recursos;

	private BigDecimal magnitud;

	private Long estado;
	
	private String usuario;
	
	private String codigoEntidad;
	
	private String urlUbicacion;
	
	private String justificacion;

	private String strNivelGeografico;

	private Long idLsTipoAnua;

	private String upzUpr;
	
	private String tipoUbicacion;

	//Solo sirve para diferenciar las actividades que tienen programación de magnitudes/recursos.
	//de aquellas que solo tienen programación de población, para seguimiento-ubicacion
	private boolean tieneProgramacionMagnitudRecursos;

	private boolean tieneTemasTransversales;
	private boolean tienePoliticaPublica;
	private boolean tieneEquipamento;

	//Variables para servicio consumido por VC para el método obtenerAvanceRecursoProyPx
	private List<Long> pg;
	private List<Long> pt;
	private List<Long> pl;

	private String codigoEntidadUsuarioSolicitud;

	private Long idLsEstadoActividad;
}
