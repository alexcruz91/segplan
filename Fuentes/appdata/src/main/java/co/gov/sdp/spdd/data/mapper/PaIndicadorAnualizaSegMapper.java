package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndicadorAnualizaSeg y PaIndicadorAnualizaSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaIndicadorAnualizaSegMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaIndicadorAnualizaSeg a un dto
	 * @param paIndicadorAnualizaSeg Objeto de tipo PaIndicadorAnualizaSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndicadorAnualizaSegDTO mapeado
	 */
	@Mapping(source = "idAnualizaInd.idAnualizaInd", target = "idAnualizaInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaIndicador.idPaIndicador.idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "idAnualizaInd.version", target = "version")
	@Mapping(source = "idPaIndicador.idLsEstadoPa.idArgumento", target = "idLsEstadoIndicador")
	PaIndicadorAnualizaSegDTO paIndicadorAnualizaSegEntityToDTO(PaIndicadorAnualizaSeg paIndicadorAnualizaSeg);

	/**
	 * Metodo que permite Mapear un PaIndicadorAnualizaSegDTO a una entidad
	 * @param paIndicadorAnualizaSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizaInd", target = "idAnualizaInd.idAnualizaInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador.idPaIndicador")
	PaIndicadorAnualizaSeg paIndicadorAnualizaSegDTOToEntity(PaIndicadorAnualizaSegDTO paIndicadorAnualizaSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndicadorAnualizaSeg a una lista de DTO
	 * @param listaPaIndicadorAnualiza lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndicadorAnualizaSegDTO mapeados
	 */
	List<PaIndicadorAnualizaSegDTO> paIndicadorAnualizaSegEntitiesToDTO(List<PaIndicadorAnualizaSeg> listaPaIndicadorAnualiza);

	/**
	 * Metodo que mapea una lista de PaIndicadorAnualizaSegDTO a entidades de tipo PaIndicadorAnualizaSeg
	 * @param listaPaIndicadorAnualizaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndicadorAnualizaSeg> paIndicadorAnualizaSegDTOToEntities(
			List<PaIndicadorAnualizaSegDTO> listaPaIndicadorAnualizaDTO);

}
