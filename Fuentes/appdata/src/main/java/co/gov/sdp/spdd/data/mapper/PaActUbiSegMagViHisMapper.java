package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegMagViHisDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagViHis;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegMagViHis y PaActUbiSegMagViHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiSegMagViHisMapper extends Serializable {

	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiSegMagViHis target, PaActUbiSegMagViHisDTO source) {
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
	default void afterMapping(@MappingTarget PaActUbiSegMagViHisDTO target, PaActUbiSegMagViHis source) {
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
	 * Metodo que permite mapear la entidad PaActUbiSegMagViHis a un dto
	 * @param paActUbiSegMagViHis Objeto de tipo PaActUbiSegMagViHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegMagViHisDTO mapeado
	 */
	@Mapping(source = "idSegMagVig.idSegMagVig", target = "idSegMagVig")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitudCont", target = "magnitudCont")
	@Mapping(source = "magnitudEnt", target = "magnitudEnt")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idLsCondicion.idArgumento", target = "idLsCondicion")
	@Mapping(source = "idLsCondicion.resultado", target = "stringLsCondicion")
	@Mapping(source = "idUbiSeg.idUbiSeg.idUbiSeg", target = "idUbiSeg")
	@Mapping(source = "idUbiSeg.idPlanificacion.fechaReporte", target = "fechaUbiSeg", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idUbiSeg.magnitudCont", target = "magnitudContUbiSeg")
	@Mapping(source = "idUbiSeg.compromiso", target = "compromisoUbiSeg")
	@Mapping(source = "idUbiSeg.giros", target = "girosUbiSeg")
	@Mapping(source = "idSegMagVig.version", target = "version")
	@Mapping(source = "idUbiSeg.idPlanificacion.idPlanificacion", target = "idPlanificacionOrigen")
	public PaActUbiSegMagViHisDTO paActUbiSegMagViHisEntityToDTO(PaActUbiSegMagViHis paActUbiSegMagViHis);

	/**
	 * Metodo que permite Mapear un PaActUbiSegMagViHisDTO a una entidad
	 * @param paActUbiSegMagViHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegMagVig", target = "idSegMagVig.idSegMagVig")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitudCont", target = "magnitudCont")
	@Mapping(source = "magnitudEnt", target = "magnitudEnt")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idLsCondicion", target = "idLsCondicion.idArgumento")
	@Mapping(source = "idUbiSeg", target = "idUbiSeg.idUbiSeg.idUbiSeg")
	@Mapping(source = "version", target = "idSegMagVig.version")
	public PaActUbiSegMagViHis paActUbiSegMagViHisDTOToEntity(PaActUbiSegMagViHisDTO paActUbiSegMagViHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiSegMagViHis a una lista de DTO
	 * @param listaPaActUbiSegMagVig lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegMagViHisDTO mapeados
	 */
	public List<PaActUbiSegMagViHisDTO> paActUbiSegMagViHisEntitiesToDTO(List<PaActUbiSegMagViHis> listaPaActUbiSegMagVig);

	/**
	 * Metodo que mapea una lista de PaActUbiSegMagViHisDTO a entidades de tipo PaActUbiSegMagViHis
	 * @param listaPaActUbiSegMagVigDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	public List<PaActUbiSegMagViHis> paActUbiSegMagViHisDTOToEntities(List<PaActUbiSegMagViHisDTO> listaPaActUbiSegMagVigDTO);

}
