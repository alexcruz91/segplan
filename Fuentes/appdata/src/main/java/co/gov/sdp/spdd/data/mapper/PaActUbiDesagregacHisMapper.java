package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregacion;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagregacHis;
import org.mapstruct.MappingTarget;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiDesagregacHis y PaActUbiDesagregacHisDTO
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Mapper
public interface PaActUbiDesagregacHisMapper extends Serializable {

	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiDesagregacHisDTO target, PaActUbiDesagregacHis source) {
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
	 * Metodo que permite mapear la entidad PaActUbiDesagregacHis a un dto
	 * @param paActUbiDesagregacHis Objeto de tipo PaActUbiDesagregacHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiDesagregacHisDTO mapeado
	 */
	@Mapping(source = "idDesagregaAnua.idDesagregaAnua", target = "idDesagregaAnua")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idDesagrega.idDesagrega.idDesagrega", target = "idDesagrega")
	@Mapping(source = "idDesagregaAnua.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiDesagregacHisDTO paActUbiDesagregacHisEntityToDTO(PaActUbiDesagregacHis paActUbiDesagregacHis);

	/**
	 * Metodo que permite Mapear un PaActUbiDesagregacHisDTO a una entidad
	 * @param paActUbiDesagregacHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idDesagregaAnua", target = "idDesagregaAnua.idDesagregaAnua")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "idDesagrega", target = "idDesagrega.idDesagrega.idDesagrega")
	@Mapping(source = "version", target = "idDesagregaAnua.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiDesagregacHis paActUbiDesagregacHisDTOToEntity(PaActUbiDesagregacHisDTO paActUbiDesagregacHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiDesagregacHis a una lista de DTO
	 * @param listaPaActUbiDesagregacHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiDesagregacHisDTO mapeados
	 */
	List<PaActUbiDesagregacHisDTO> paActUbiDesagregacHisEntitiesToDTO(
			List<PaActUbiDesagregacHis> listaPaActUbiDesagregacHis);

	/**
	 * Metodo que mapea una lista de PaActUbiDesagregacHisDTO a entidades de tipo PaActUbiDesagregacHis
	 * @param listaPaActUbiDesagregacHisDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiDesagregacHis> paActUbiDesagregacHisDTOToEntities(
			List<PaActUbiDesagregacHisDTO> listaPaActUbiDesagregacHisDTO);
}
