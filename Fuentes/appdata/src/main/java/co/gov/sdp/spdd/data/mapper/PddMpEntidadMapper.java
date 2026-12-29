package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpEntidad y PddMpEntidadDTO
 * @author Bryan Munoz
 * @version 1.0 06/05/20
 */
@Mapper
public interface PddMpEntidadMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PddMpEntidadDTO target, PddMpEntidad source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddMpEntidad a un dto
	 * @param pddMpEntidad Objeto de tipo PddMpEntidad con la entidad que se desea mapear
	 * @return un objeto de tipo PddMpEntidadDTO mapeado
	 */
	@Mapping(source = "idMpEntidad", target = "idMpEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMetaProducto.idLsTipoAnualizacion.idArgumento", target = "idLsTipoAnualizacionMP")
	PddMpEntidadDTO mPEntidadEntityToDTO(PddMpEntidad pddMpEntidad);

	/**
	 * Metodo que permite Mapear un PddMpEntidadDTO a una entidad
	 * @param pddMpEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpEntidad", target = "idMpEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	PddMpEntidad mPEntidadDTOToEntity(PddMpEntidadDTO pddMpEntidadDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMpEntidad a una lista de DTO
	 * @param listaEntidades lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMpEntidadDTO mapeados
	 */
	List<PddMpEntidadDTO> mPEntitiesToDTO(List<PddMpEntidad> listaEntidades);

	/**
	 * Metodo que mapea una lista de PddMpEntidadDTO a entidades de tipo PddMpEntidad
	 * @param listaEntidadesDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMpEntidad> mPDTOToEntities(List<PddMpEntidadDTO> listaEntidadesDTO);

}
