package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActividadAsociada y PaActividadAsociadaDTO
 * @author eleal@sumset.com
 * @version 1.0 17/06/20
 */
@Mapper
public interface PaActividadAsociadaMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActividadAsociada target, PaActividadAsociadaDTO source) {
		if (source.getIdProyInvInd() == null)
			target.setIdProyInvInd(null);
		if (source.getIdProyLinea() == null)
			target.setIdProyLinea(null);
		if (source.getIdProyPmr() == null)
			target.setIdProyPmr(null);
	}

	/**
	 * Metodo que permite mapear la entidad PaActividadAsociada a un dto
	 * @param paActividadAsociada Objeto de tipo PaActividadAsociada con la entidad que se desea mapear
	 * @return un objeto de tipo PaActividadAsociadaDTO mapeado
	 */
	@Mapping(source = "idPaActividad", target = "idPaActividad")
	@Mapping(source = "idLsTipoProgr.idArgumento", target = "idLsTipoProgr")
	@Mapping(source = "idLsTipoProgr.resultado", target = "stringLsTipoProgr")
	@Mapping(source = "idLsTipoAnua.idArgumento", target = "idLsTipoAnua")
	@Mapping(source = "idLsTipoAnua.resultado", target = "stringLsTipoAnua")
	@Mapping(source = "idLsPoblacion.idArgumento", target = "idLsPoblacion")
	@Mapping(source = "idLsPoblacion.resultado", target = "stringLsPoblacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idLsEstado.resultado", target = "stringLsEstado")
	@Mapping(source = "idActividad.idActividad", target = "idActividad")
	@Mapping(source = "idActividad.consecutivo", target = "consecutivo")
	@Mapping(source = "idActividad.descripcion", target = "descripcion")
	@Mapping(source = "idActividad.proceso", target = "proceso")
	
	@Mapping(source = "idActividad.idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
	@Mapping(source = "idActividad.idLsUnidadMedida.resultado", target = "stringLsUnidadMedida")

	@Mapping(source = "idProyLinea.idProyLinea", target = "idProyLinea")
	@Mapping(source = "idProyPmr.idProyPmr", target = "idProyPmr")
	@Mapping(source = "idProyPmr.idIndMr.idIndicador.nombre", target = "nombreIndicadorPMR")
	@Mapping(source = "idActividad.magnitud", target = "magnitud")
	@Mapping(source = "idProyInvInd.idProyInvInd", target = "idProyInvInd")
	@Mapping(source = "idProyInvInd.idMetaProdInd.idIndicador.nombre", target = "stringIndicadorAL")
	@Mapping(source = "idProyInvInd.idMetaProdInd.idIndicador.idIndicador", target = "indicadorAL")
	@Mapping(source = "idProyLinea.idLineaInversion.concepto", target = "conceptoLineaInversion")
	@Mapping(source = "idProyLinea.idLineaInversion.descripcion", target = "stringlinea")
	@Mapping(source = "justificacion", target = "justificacion")	
	@Mapping(source = "idProyLinea.idLineaInversion.idLsSector.resultado", target = "sectorLineaInversion")
	@Mapping(source = "idProyLinea.idLineaInversion.idLineaInversion", target = "idLineaInversion")
	@Mapping(source = "idProyInvInd.idMetaProdInd.idMetaProdInd", target = "idIndicadorMp")
	@Mapping(source = "idProyPmr.idIndMr.idIndProxy", target = "idIndicadorMr")
	@Mapping(source = "asociadaReprogramacion", target = "asociadaReprogramacion")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	PaActividadAsociadaDTO paActividadAsociadaEntityToDTO(PaActividadAsociada paActividadAsociada);

	/**
	 * Metodo que permite Mapear un PaActividadAsociadaDTO a una entidad
	 * @param paActividadAsociadaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaActividad", target = "idPaActividad")
	@Mapping(source = "idLsTipoProgr", target = "idLsTipoProgr.idArgumento")
	@Mapping(source = "idLsTipoAnua", target = "idLsTipoAnua.idArgumento")
	@Mapping(source = "idLsPoblacion", target = "idLsPoblacion.idArgumento")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
	@Mapping(source = "idActividad", target = "idActividad.idActividad")
	@Mapping(source = "idProyLinea", target = "idProyLinea.idProyLinea")
	@Mapping(source = "idProyPmr", target = "idProyPmr.idProyPmr")
	@Mapping(source = "idProyInvInd", target = "idProyInvInd.idProyInvInd")
	PaActividadAsociada paActividadAsociadaDTOToEntity(PaActividadAsociadaDTO paActividadAsociadaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActividadAsociada a una lista de DTO
	 * @param listaPaActividadAsociada lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActividadAsociadaDTO mapeados
	 */
	List<PaActividadAsociadaDTO> paActividadAsociadaEntitiesToDTO(List<PaActividadAsociada> listaPaActividadAsociada);

	/**
	 * Metodo que mapea una lista de PaActividadAsociadaDTO a entidades de tipo PaActividadAsociada
	 * @param listaPaActividadAsociadaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActividadAsociada> paActividadAsociadaDTOToEntities(
			List<PaActividadAsociadaDTO> listaPaActividadAsociadaDTO);
}
