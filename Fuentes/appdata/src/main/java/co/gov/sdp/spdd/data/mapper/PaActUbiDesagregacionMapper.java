package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregacion;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiDesagregacion y PaActUbiDesagregacionDTO
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/20
 */
@Mapper
public interface PaActUbiDesagregacionMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiDesagregacionDTO target, PaActUbiDesagregacion source) {		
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
	 * Metodo que permite mapear la entidad PaActUbiDesagregacion a un dto
	 * @param paActUbiDesagregacion Objeto de tipo PaActUbiDesagregacion con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiDesagregacionDTO mapeado
	 */
	@Mapping(source = "idDesagregaAnua", target = "idDesagregaAnua")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idDesagrega.idDesagrega", target = "idDesagrega")
	PaActUbiDesagregacionDTO paActUbiDesagregacionEntityToDTO(PaActUbiDesagregacion paActUbiDesagregacion);

	/**
	 * Metodo que permite Mapear un PaActUbiDesagregacionDTO a una entidad
	 * @param paActUbiDesagregacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idDesagregaAnua", target = "idDesagregaAnua")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idDesagrega", target = "idDesagrega.idDesagrega")
	PaActUbiDesagregacion paActUbiDesagregacionDTOToEntity(PaActUbiDesagregacionDTO paActUbiDesagregacionDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiDesagregacion a una lista de DTO
	 * @param listaPaActUbiDesagregacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiDesagregacionDTO mapeados
	 */
	List<PaActUbiDesagregacionDTO> paActUbiDesagregacionEntitiesToDTO(
			List<PaActUbiDesagregacion> listaPaActUbiDesagregacion);

	/**
	 * Metodo que mapea una lista de PaActUbiDesagregacionDTO a entidades de tipo PaActUbiDesagregacion
	 * @param listaPaActUbiDesagregacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiDesagregacion> paActUbiDesagregacionDTOToEntities(
			List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacionDTO);

}
