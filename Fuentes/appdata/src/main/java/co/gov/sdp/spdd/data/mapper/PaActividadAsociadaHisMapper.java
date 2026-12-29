package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActividadAsociadaHis;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActividadAsociadaHis y PaActividadAsociadaHisDTO
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Mapper
public interface PaActividadAsociadaHisMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActividadAsociadaHis target, PaActividadAsociadaHisDTO source) {
		if (source.getIdProyInvInd() == null)
			target.setIdProyInvInd(null);
		if (source.getIdProyLinea() == null)
			target.setIdProyLinea(null);
		if (source.getIdProyPmr() == null)
			target.setIdProyPmr(null);
	}

	/**
	 * Metodo que permite mapear la entidad PaActividadAsociadaHis a un dto
	 * @param paActividadAsociadaHis Objeto de tipo PaActividadAsociadaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActividadAsociadaHisDTO mapeado
	 */
	@Mapping(source = "idPaActividad.idPaActividad", target = "idPaActividad")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idProyLinea.idProyLinea", target = "idProyLinea")
	@Mapping(source = "idProyLinea.idLineaInversion.concepto", target = "conceptoLineaInversion")
	@Mapping(source = "idProyLinea.idLineaInversion.descripcion", target = "stringlinea")
	@Mapping(source = "idProyLinea.idLineaInversion.idLsSector.resultado", target = "sectorLineaInversion")
	@Mapping(source = "idProyLinea.idLineaInversion.idLineaInversion", target = "idLineaInversion")
	@Mapping(source = "idProyPmr.idProyPmr", target = "idProyPmr")
	@Mapping(source = "idProyPmr.idIndMr.idIndicador.nombre", target = "nombreIndicadorPMR")
	@Mapping(source = "idActividad.idActividad", target = "idActividad")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idLsEstado.resultado", target = "resultadoLsEstado")
	@Mapping(source = "idProyInvInd.idProyInvInd", target = "idProyInvInd")
	@Mapping(source = "idProyInvInd.idMetaProdInd.idIndicador.nombre", target = "stringIndicadorAL")
	@Mapping(source = "idProyInvInd.idMetaProdInd.idIndicador.idIndicador", target = "indicadorAL")
	@Mapping(source = "idProyInvInd.idMetaProdInd.idMetaProdInd", target = "idIndicadorMp")
	@Mapping(source = "idPaActividad.version", target = "version")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "idActividad.consecutivo", target = "consecutivo")
	@Mapping(source = "idActividad.proceso", target = "proceso")
	@Mapping(source = "idActividad.magnitud", target = "magnitud")
	@Mapping(source = "idActividad.idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
	@Mapping(source = "idActividad.idLsUnidadMedida.resultado", target = "stringLsUnidadMedida")
	@Mapping(source = "idLsTipoProgr.idArgumento", target = "idLsTipoProgr")
	@Mapping(source = "idLsTipoProgr.resultado", target = "stringLsTipoProgr")
	@Mapping(source = "idLsTipoAnua.idArgumento", target = "idLsTipoAnua")
	@Mapping(source = "idLsTipoAnua.resultado", target = "stringLsTipoAnua")
	@Mapping(source = "idLsPoblacion.idArgumento", target = "idLsPoblacion")
	@Mapping(source = "idLsPoblacion.resultado", target = "stringLsPoblacion")
	@Mapping(source = "idLsEstado.resultado", target = "stringLsEstado")
	PaActividadAsociadaHisDTO paActividadAsociadaHisEntityToDTO(PaActividadAsociadaHis paActividadAsociadaHis);

	/**
	 * Metodo que permite Mapear un PaActividadAsociadaHisDTO a una entidad
	 * @param paActividadAsociadaHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "idLsTipoProgr", target = "idLsTipoProgr.idArgumento")
	@Mapping(source = "idLsTipoAnua", target = "idLsTipoAnua.idArgumento")
	@Mapping(source = "idLsPoblacion", target = "idLsPoblacion.idArgumento")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "idProyLinea", target = "idProyLinea.idProyLinea")
	@Mapping(source = "idProyPmr", target = "idProyPmr.idProyPmr")
	@Mapping(source = "idActividad", target = "idActividad.idActividad")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
	@Mapping(source = "idProyInvInd", target = "idProyInvInd.idProyInvInd")
	@Mapping(source = "version", target = "idPaActividad.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaActividadAsociadaHis paActividadAsociadaHisDTOToEntity(PaActividadAsociadaHisDTO paActividadAsociadaHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActividadAsociadaHis a una lista de DTO
	 * @param listaPaActividadAsociadaHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActividadAsociadaHisDTO mapeados
	 */
	List<PaActividadAsociadaHisDTO> paActividadAsociadaHisEntitiesToDTO(
			List<PaActividadAsociadaHis> listaPaActividadAsociadaHis);

	/**
	 * Metodo que mapea una lista de PaActividadAsociadaHisDTO a entidades de tipo PaActividadAsociadaHis
	 * @param listaPaActividadAsociadaHisDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActividadAsociadaHis> paActividadAsociadaHisDTOToEntities(
			List<PaActividadAsociadaHisDTO> listaPaActividadAsociadaHisDTO);

}
