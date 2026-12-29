package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaTareaSeg y PaCronogramaTareaSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaCronogramaTareaSegMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	public default void afterMapping(@MappingTarget PaCronogramaTareaSeg target, PaCronogramaTareaSegDTO source) {
		if(source.getIdTareaPadre() == null) {
			target.setIdTareaPadre(null);
		}
		if(source.getIdLsTipoTarea() == null) {
			target.setIdLsTipoTarea(null);
		}
	}
	
	/**
	 * Metodo que permite mapear la entidad PaCronogramaTareaSeg a un dto
	 * @param paCronogramaTareaSeg Objeto de tipo PaCronogramaTareaSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaTareaSegDTO mapeado
	 */
	@Mapping(source = "idTarea.idTarea", target = "idTarea")
	@Mapping(source = "codigo", target = "codigoTarea")
	@Mapping(source = "idPaCronograma.idPaCronograma.idPaCronograma", target = "idPaCronograma")
	@Mapping(source = "idTareaPadre.idTarea.idTarea", target = "idTareaPadre")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsTipoTarea.idArgumento", target = "idLsTipoTarea")
	@Mapping(source = "hito", target = "hito")
	@Mapping(source = "actividad", target = "actividad")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoTarea.idArgumento", target = "idLsEstadoTarea")
	@Mapping(source = "logro", target = "logro")
	@Mapping(source = "idPaCronograma.sumPond", target="totalPonderacion")
	@Mapping(source = "idPaCronograma.idProyInversion.version", target="versionFichaEBI")
	@Mapping(source = "idLsTipoTarea.resultado", target = "nombreTipoTarea")
	@Mapping(source = "idLsEstadoTarea.resultado", target = "nombreEstadoTarea")
	@Mapping(source = "idPaCronograma.idProyInversion.idProyInversion", target = "idProyectoInversion")
	PaCronogramaTareaSegDTO paCronogramaTareaSegEntityToDTO(PaCronogramaTareaSeg paCronogramaTareaSeg);

	/**
	 * Metodo que permite Mapear un PaCronogramaTareaSegDTO a una entidad
	 * @param paCronogramaTareaSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTarea", target = "idTarea.idTarea")
	@Mapping(source = "codigoTarea", target = "codigo")
	@Mapping(source = "idPaCronograma", target = "idPaCronograma.idPaCronograma.idPaCronograma")
	@Mapping(source = "idTareaPadre", target = "idTareaPadre.idTarea.idTarea")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsTipoTarea", target = "idLsTipoTarea.idArgumento")
	@Mapping(source = "hito", target = "hito")
	@Mapping(source = "actividad", target = "actividad")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoTarea", target = "idLsEstadoTarea.idArgumento")
	@Mapping(source = "logro", target = "logro")
	PaCronogramaTareaSeg paCronogramaTareaSegDTOToEntity(PaCronogramaTareaSegDTO paCronogramaTareaSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaCronogramaTareaSeg a una lista de DTO
	 * @param paCronogramaTareaSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaTareaSegDTO mapeados
	 */
	List<PaCronogramaTareaSegDTO> paCronogramaTareaSegEntitiesToDTO(List<PaCronogramaTareaSeg> paCronogramaTareaSeg);

	/**
	 * Metodo que mapea una lista de PaCronogramaTareaSegDTO a entidades de tipo PaCronogramaTareaSeg
	 * @param paCronogramaTareaSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaTareaSeg> paCronogramaTareaSegDTOToEntities(List<PaCronogramaTareaSegDTO> paCronogramaTareaSegDTO);

}
