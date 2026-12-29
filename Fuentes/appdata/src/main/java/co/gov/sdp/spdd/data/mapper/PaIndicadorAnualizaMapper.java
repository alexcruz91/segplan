package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.spdd.data.model.pa.PaIndicadorAnualiza;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndicadorAnualiza y PaIndicadorAnualizaDTO
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/20
 */
@Mapper
public interface PaIndicadorAnualizaMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaIndicadorAnualizaDTO target, PaIndicadorAnualiza source)
	{
		if(source.getMagnitud() != null){
			target.setMagnitudString(String.valueOf(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaIndicadorAnualiza a un dto
	 * @param paIndicadorAnualiza Objeto de tipo PaIndicadorAnualiza con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndicadorAnualizaDTO mapeado
	 */
	@Mapping(source = "idAnualizaInd", target = "idAnualizaInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaIndicador.idPaIndicador", target = "idPaIndicador")
	PaIndicadorAnualizaDTO paIndicadorAnualizaEntityToDTO(PaIndicadorAnualiza paIndicadorAnualiza);

	/**
	 * Metodo que permite Mapear un PaIndicadorAnualizaDTO a una entidad
	 * @param paIndicadorAnualizaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizaInd", target = "idAnualizaInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador")
	PaIndicadorAnualiza paIndicadorAnualizaDTOToEntity(PaIndicadorAnualizaDTO paIndicadorAnualizaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndicadorAnualiza a una lista de DTO
	 * @param listaPaIndicadorAnualiza lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndicadorAnualizaDTO mapeados
	 */
	List<PaIndicadorAnualizaDTO> paIndicadorAnualizaEntitiesToDTO(List<PaIndicadorAnualiza> listaPaIndicadorAnualiza);

	/**
	 * Metodo que mapea una lista de PaIndicadorAnualizaDTO a entidades de tipo PaIndicadorAnualiza
	 * @param listaPaIndicadorAnualizaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndicadorAnualiza> paIndicadorAnualizaDTOToEntities(
			List<PaIndicadorAnualizaDTO> listaPaIndicadorAnualizaDTO);

}
