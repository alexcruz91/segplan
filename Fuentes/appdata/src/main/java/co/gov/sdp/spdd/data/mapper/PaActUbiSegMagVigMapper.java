package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegMagVigDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMagVig;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegMagVig y PaActUbiSegMagVigDTO
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/21
 */
@Mapper
public interface PaActUbiSegMagVigMapper extends Serializable {

	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiSegMagVig target, PaActUbiSegMagVigDTO source) {
		if (source.getIdLsCondicion() == null) {
			target.setIdLsCondicion(null);
		}
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiSegMagVigDTO target, PaActUbiSegMagVig source) {
		if (source.getMagnitudCont() != null) {
			target.setMagnitudContString(appDataUtil.formateadorDecimales(source.getMagnitudCont()));

			target.setMagnitudCont(appDataUtil.formateadorDecimalesToBigDecimal(source.getMagnitudCont()));
		}

		if (source.getMagnitudEnt() != null) {
			target.setMagnitudEntString(appDataUtil.formateadorDecimales(source.getMagnitudEnt()));

			target.setMagnitudEnt(appDataUtil.formateadorDecimalesToBigDecimal(source.getMagnitudEnt()));
		}

		if (source.getRecursos() != null) {
			target.setRecursosString(appDataUtil.formateadorDecimales(source.getRecursos()));

			target.setRecursos(appDataUtil.formateadorDecimalesToBigDecimal(source.getRecursos()));
		}

		if (source.getGiros() != null) {
			target.setGirosString(appDataUtil.formateadorDecimales(source.getGiros()));

			target.setGiros(appDataUtil.formateadorDecimalesToBigDecimal(source.getGiros()));
		}

		if (target.getMagnitudContUbiSeg() != null) {
			target.setMagnitudContUbiSegString(appDataUtil.formateadorDecimales(target.getMagnitudContUbiSeg()));

			target.setMagnitudContUbiSeg(appDataUtil.formateadorDecimalesToBigDecimal(target.getMagnitudContUbiSeg()));
		}

		if (target.getCompromisoUbiSeg() != null) {
			target.setCompromisoUbiSegString(appDataUtil.formateadorDecimales(target.getCompromisoUbiSeg()));

			target.setCompromisoUbiSeg(appDataUtil.formateadorDecimalesToBigDecimal(target.getCompromisoUbiSeg()));
		}

		if (target.getGirosUbiSeg() != null) {
			target.setGirosUbiSegString(appDataUtil.formateadorDecimales(target.getGirosUbiSeg()));

			target.setGirosUbiSeg(appDataUtil.formateadorDecimalesToBigDecimal(target.getGirosUbiSeg()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaActUbiSegMagVig a un dto
	 * @param paActUbiSegMagVig Objeto de tipo PaActUbiSegMagVig con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegMagVigDTO mapeado
	 */
	@Mapping(source = "idSegMagVig", target = "idSegMagVig")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitudCont", target = "magnitudCont")
	@Mapping(source = "magnitudEnt", target = "magnitudEnt")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idLsCondicion.idArgumento", target = "idLsCondicion")
	@Mapping(source = "idLsCondicion.resultado", target = "stringLsCondicion")
	@Mapping(source = "idUbiSeg.idUbiSeg", target = "idUbiSeg")
	@Mapping(source = "idUbiSeg.idPlanificacion.fechaReporte", target = "fechaUbiSeg", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idUbiSeg.idPlanificacion.idPlanificacion", target = "idPlanificacionOrigen")
	@Mapping(source = "idUbiSeg.magnitudCont", target = "magnitudContUbiSeg")
	@Mapping(source = "idUbiSeg.compromiso", target = "compromisoUbiSeg")
	@Mapping(source = "idUbiSeg.giros", target = "girosUbiSeg")
	public PaActUbiSegMagVigDTO paActUbiSegMagVigEntityToDTO(PaActUbiSegMagVig paActUbiSegMagVig);

	/**
	 * Metodo que permite Mapear un PaActUbiSegMagVigDTO a una entidad
	 * @param paActUbiSegMagVigDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegMagVig", target = "idSegMagVig")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitudCont", target = "magnitudCont")
	@Mapping(source = "magnitudEnt", target = "magnitudEnt")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idLsCondicion", target = "idLsCondicion.idArgumento")
	@Mapping(source = "idUbiSeg", target = "idUbiSeg.idUbiSeg")
	public PaActUbiSegMagVig paActUbiSegMagVigDTOToEntity(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiSegMagVig a una lista de DTO
	 * @param listaPaActUbiSegMagVig lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegMagVigDTO mapeados
	 */
	public List<PaActUbiSegMagVigDTO> paActUbiSegMagVigEntitiesToDTO(List<PaActUbiSegMagVig> listaPaActUbiSegMagVig);

	/**
	 * Metodo que mapea una lista de PaActUbiSegMagVigDTO a entidades de tipo PaActUbiSegMagVig
	 * @param listaPaActUbiSegMagVigDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	public List<PaActUbiSegMagVig> paActUbiSegMagVigDTOToEntities(List<PaActUbiSegMagVigDTO> listaPaActUbiSegMagVigDTO);

}
