package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaTarea y PaCronogramaTareaDTO
 * @author eleal@sumset.com
 * @version 1.0 21/10/20
 */
@Mapper
public interface PaCronogramaTareaMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	public default void afterMapping(@MappingTarget PaCronogramaTarea target, PaCronogramaTareaDTO source) {
		if(source.getIdTareaPadre() == null) {
			target.setIdTareaPadre(null);
		}
		if(source.getIdLsTipoTarea() == null) {
			target.setIdLsTipoTarea(null);
		}
	}
	
	/**
	 * Metodo que permite mapear la entidad PaCronogramaTarea a un dto
	 * @param paCronogramaTarea Objeto de tipo PaCronogramaTarea con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaTareaDTO mapeado
	 */
	@Mapping(source = "idTarea", target = "idTarea")
	@Mapping(source = "codigo", target = "codigoTarea")
	@Mapping(source = "idPaCronograma.idPaCronograma", target = "idPaCronograma")
	@Mapping(source = "idTareaPadre.idTarea", target = "idTareaPadre")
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
	PaCronogramaTareaDTO paCronogramaTareaEntityToDTO(PaCronogramaTarea paCronogramaTarea);

	/**
	 * Metodo que permite Mapear un PaCronogramaTareaDTO a una entidad
	 * @param paCronogramaTareaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTarea", target = "idTarea")
	@Mapping(source = "codigoTarea", target = "codigo")
	@Mapping(source = "idPaCronograma", target = "idPaCronograma.idPaCronograma")
	@Mapping(source = "idTareaPadre", target = "idTareaPadre.idTarea")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsTipoTarea", target = "idLsTipoTarea.idArgumento")
	@Mapping(source = "hito", target = "hito")
	@Mapping(source = "actividad", target = "actividad")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoTarea", target = "idLsEstadoTarea.idArgumento")
	@Mapping(source = "logro", target = "logro")
	PaCronogramaTarea paCronogramaTareaDTOToEntity(PaCronogramaTareaDTO paCronogramaTareaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaCronogramaTarea a una lista de DTO
	 * @param paCronogramaTarea lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaTareaDTO mapeados
	 */
	List<PaCronogramaTareaDTO> paCronogramaTareaEntitiesToDTO(List<PaCronogramaTarea> paCronogramaTarea);

	/**
	 * Metodo que mapea una lista de PaCronogramaTareaDTO a entidades de tipo PaCronogramaTarea
	 * @param paCronogramaTareaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaTarea> paCronogramaTareaDTOToEntities(List<PaCronogramaTareaDTO> paCronogramaTareaDTO);

}
