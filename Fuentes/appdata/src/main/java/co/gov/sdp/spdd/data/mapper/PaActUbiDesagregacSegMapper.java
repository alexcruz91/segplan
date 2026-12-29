package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagregacSeg;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiDesagregacSeg y PaActUbiDesagregacSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiDesagregacSegMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiDesagregacSegDTO target, PaActUbiDesagregacSeg source) {		
		if(source.getMagnitud() != null) {
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getMagnitud()));
			
			target.setMagnitud(appDataUtil.formateadorDecimalesToBigDecimal(source.getMagnitud()));
		}
		
		if (source.getRecursos() != null)
		{
			target.setRecursosString(appDataUtil.formateadorDecimales(source.getRecursos()));
			
			target.setRecursos(appDataUtil.formateadorDecimalesToBigDecimal(source.getRecursos()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaActUbiDesagregacSeg a un dto
	 * @param paActUbiDesagregacSeg Objeto de tipo PaActUbiDesagregacSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiDesagregacSegDTO mapeado
	 */
	@Mapping(source = "idDesagregaAnua", target = "idDesagregaAnua")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idDesagrega.idDesagrega.idDesagrega", target = "idDesagrega")
	PaActUbiDesagregacSegDTO paActUbiDesagregacionSegEntityToDTO(PaActUbiDesagregacSeg paActUbiDesagregacSeg);

	/**
	 * Metodo que permite Mapear un PaActUbiDesagregacSegDTO a una entidad
	 * @param paActUbiDesagregacSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idDesagregaAnua", target = "idDesagregaAnua")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idDesagrega", target = "idDesagrega.idDesagrega.idDesagrega")
	PaActUbiDesagregacSeg paActUbiDesagregacionSegDTOToEntity(PaActUbiDesagregacSegDTO paActUbiDesagregacSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiDesagregacSeg a una lista de DTO
	 * @param listaPaActUbiDesagregacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiDesagregacSegDTO mapeados
	 */
	List<PaActUbiDesagregacSegDTO> paActUbiDesagregacionSegEntitiesToDTO(
			List<PaActUbiDesagregacSeg> listaPaActUbiDesagregacion);

	/**
	 * Metodo que mapea una lista de PaActUbiDesagregacSegDTO a entidades de tipo PaActUbiDesagregacSeg
	 * @param listaPaActUbiDesagregacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiDesagregacSeg> paActUbiDesagregacionSegDTOToEntities(
			List<PaActUbiDesagregacSegDTO> listaPaActUbiDesagregacionDTO);

}
