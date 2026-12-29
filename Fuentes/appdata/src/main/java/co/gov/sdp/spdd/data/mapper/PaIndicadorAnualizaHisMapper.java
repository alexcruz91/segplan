package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorAnualizaHis;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndicadorAnualizaHis y PaIndicadorAnualizaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaIndicadorAnualizaHisMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaIndicadorAnualizaHisDTO target, PaIndicadorAnualizaHis source)
	{
		if(source.getMagnitud() != null){
			target.setMagnitudString(String.valueOf(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaIndicadorAnualizaHis a un dto
	 * @param paIndicadorAnualizaHis Objeto de tipo PaIndicadorAnualizaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndicadorAnualizaHisDTO mapeado
	 */
	@Mapping(source = "idAnualizaInd.idAnualizaInd", target = "idAnualizaInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaIndicador.idPaIndicador.idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "idAnualizaInd.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaIndicadorAnualizaHisDTO paIndicadorAnualizaHisEntityToDTO(PaIndicadorAnualizaHis paIndicadorAnualizaHis);

	/**
	 * Metodo que permite Mapear un PaIndicadorAnualizaHisDTO a una entidad
	 * @param paIndicadorAnualizaHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAnualizaInd", target = "idAnualizaInd.idAnualizaInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador.idPaIndicador")
	@Mapping(source = "version", target = "idAnualizaInd.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaIndicadorAnualizaHis paIndicadorAnualizaHisDTOToEntity(PaIndicadorAnualizaHisDTO paIndicadorAnualizaHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndicadorAnualizaHis a una lista de DTO
	 * @param listaPaIndicadorAnualiza lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndicadorAnualizaHisDTO mapeados
	 */
	List<PaIndicadorAnualizaHisDTO> paIndicadorAnualizaHisEntitiesToDTO(List<PaIndicadorAnualizaHis> listaPaIndicadorAnualiza);

	/**
	 * Metodo que mapea una lista de PaIndicadorAnualizaHisDTO a entidades de tipo PaIndicadorAnualizaHis
	 * @param listaPaIndicadorAnualizaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndicadorAnualizaHis> paIndicadorAnualizaHisDTOToEntities(
			List<PaIndicadorAnualizaHisDTO> listaPaIndicadorAnualizaDTO);

}
