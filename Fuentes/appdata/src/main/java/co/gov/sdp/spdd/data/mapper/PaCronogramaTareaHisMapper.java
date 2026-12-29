package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaTareaHis;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaTareaHis y PaCronogramaTareaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaCronogramaTareaHisMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	public default void afterMapping(@MappingTarget PaCronogramaTareaHis target, PaCronogramaTareaHisDTO source) {
		if(source.getIdTareaPadre() == null) {
			target.setIdTareaPadre(null);
		}
		if(source.getIdLsTipoTarea() == null) {
			target.setIdLsTipoTarea(null);
		}
	}
	
	/**
	 * Metodo que permite mapear la entidad PaCronogramaTareaHis a un dto
	 * @param paCronogramaTareaHis Objeto de tipo PaCronogramaTareaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaTareaHisDTO mapeado
	 */
	@Mapping(source = "idTarea.idTarea", target = "idTarea")
	@Mapping(source = "codigo", target = "codigoTarea")
	@Mapping(source = "idPaCronograma.idPaCronograma.idPaCronograma", target = "idPaCronograma")
	@Mapping(source = "idTareaPadre.idTarea.idTarea", target = "idTareaPadre")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsTipoTarea.idArgumento", target = "idLsTipoTarea")
	@Mapping(source = "hito", target = "hito")
	@Mapping(source = "actividad", target = "actividad")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoTarea.idArgumento", target = "idLsEstadoTarea")
	@Mapping(source = "logro", target = "logro")
	@Mapping(source = "idPaCronograma.sumPond", target="totalPonderacion")
	@Mapping(source = "idPaCronograma.idProyInversion.version", target="versionFichaEBI")
	@Mapping(source = "idLsTipoTarea.resultado", target = "nombreTipoTarea")
	@Mapping(source = "idLsEstadoTarea.resultado", target = "nombreEstadoTarea")
	@Mapping(source = "idPaCronograma.idProyInversion.idProyInversion", target = "idProyectoInversion")
	@Mapping(source = "idTarea.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaCronogramaTareaHisDTO paCronogramaTareaHisEntityToDTO(PaCronogramaTareaHis paCronogramaTareaHis);

	/**
	 * Metodo que permite Mapear un PaCronogramaTareaHisDTO a una entidad
	 * @param paCronogramaTareaHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTarea", target = "idTarea.idTarea")
	@Mapping(source = "codigoTarea", target = "codigo")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "idPaCronograma", target = "idPaCronograma.idPaCronograma.idPaCronograma")
	@Mapping(source = "idTareaPadre", target = "idTareaPadre.idTarea.idTarea")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsTipoTarea", target = "idLsTipoTarea.idArgumento")
	@Mapping(source = "hito", target = "hito")
	@Mapping(source = "actividad", target = "actividad")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoTarea", target = "idLsEstadoTarea.idArgumento")
	@Mapping(source = "logro", target = "logro")
	@Mapping(source = "version", target = "idTarea.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaCronogramaTareaHis paCronogramaTareaHisDTOToEntity(PaCronogramaTareaHisDTO paCronogramaTareaHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaCronogramaTareaHis a una lista de DTO
	 * @param paCronogramaTareaHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaTareaHisDTO mapeados
	 */
	List<PaCronogramaTareaHisDTO> paCronogramaTareaHisEntitiesToDTO(List<PaCronogramaTareaHis> paCronogramaTareaHis);

	/**
	 * Metodo que mapea una lista de PaCronogramaTareaHisDTO a entidades de tipo PaCronogramaTareaHis
	 * @param paCronogramaTareaHisDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaTareaHis> paCronogramaTareaHisDTOToEntities(List<PaCronogramaTareaHisDTO> paCronogramaTareaHisDTO);

}
