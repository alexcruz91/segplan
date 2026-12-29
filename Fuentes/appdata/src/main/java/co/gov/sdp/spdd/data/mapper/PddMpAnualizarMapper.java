package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpAnualizar;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadAnualizar;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpAnualizar y PddMpAnualizarDTO
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Mapper
public interface PddMpAnualizarMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMpAnualizarDTO target, PddMpAnualizar source) {
		
//		if (source.getMagnitud() != null)
//		{
//			target.setMagnitudString(source.getMagnitud().toString().replace('.', ','));
//		}
//		
//		if (source.getRecursos() != null)
//		{
//			target.setRecursosString(source.getRecursos().toString().replace('.', ','));
//		}
	}

	/**
	 * Metodo que permite mapear la entidad PddMpAnualizar a un dto
	 * @param pddMpAnualizar Objeto de tipo PddMpAnualizar con la entidad que se desea mapear
	 * @return un objeto de tipo PddMpAnualizarDTO mapeado
	 */
	@Mapping(source = "idAnualizar", target = "idAnualizar")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	PddMpAnualizarDTO pddAnualizarEntityToDTO(PddMpAnualizar pddMpAnualizar);

	/**
	 * Metodo que permite Mapear un PddMpAnualizarDTO a una entidad
	 * @param pddMpAnualizarDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizar", target = "idAnualizar")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	PddMpAnualizar pddAnualizarDTOToEntity(PddMpAnualizarDTO pddMpAnualizarDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMpAnualizar a una lista de DTO
	 * @param listaAnualizar lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMpAnualizarDTO mapeados
	 */
	List<PddMpAnualizarDTO> pddAnualizarEntitiesToDTO(List<PddMpAnualizar> listaAnualizar);

	/**
	 * Metodo que mapea una lista de PddMpAnualizarDTO a entidades de tipo PddMpAnualizar
	 * @param listaAnulizarDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMpAnualizar> pddAnualizarDTOToEntities(List<PddMpAnualizarDTO> listaAnulizarDTO);

}
