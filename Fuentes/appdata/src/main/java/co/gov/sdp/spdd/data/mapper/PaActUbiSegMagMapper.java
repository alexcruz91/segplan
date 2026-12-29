package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegMagDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMag;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegMag y PaActUbiSegMagDTO
 * @author Nicolas Zuluaga
 * @version 1.0 19/01/21
 */
@Mapper
public interface PaActUbiSegMagMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiSegMagDTO target, PaActUbiSegMag source) {
		if (source.getCompromiso() != null) {
			target.setComprimisoString(appDataUtil.formateadorDecimales(source.getCompromiso()));
		}
		
		if (source.getMagnitudCont() != null)
		{
			target.setMagnitudContString(appDataUtil.formateadorDecimales(source.getMagnitudCont()));
		}
		
		if (source.getGiros() != null)
		{
			target.setGiroString(appDataUtil.formateadorDecimales(source.getGiros()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaActUbiSegMag a un dto
	 * @param paActUbiSegMag Objeto de tipo PaActUbiSegMag con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegMagDTO mapeado
     */
	@Mapping(source = "idUbiSeg",target = "idUbiSeg")
	@Mapping(source = "idPaUbicacion.idPaUbicacion",target = "idPaUbicacion")
	@Mapping(source = "observacion",target = "observacion")
	@Mapping(source = "idPlanificacion.idPlanificacion",target = "idPlanificacion")
	@Mapping(source = "idPlanificacion.fechaReporte",target = "fecha", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "compromiso",target = "compromiso")
	@Mapping(source = "magnitudCont",target = "magnitudCont")
	@Mapping(source = "giros",target = "giros")
	@Mapping(source = "yearFinanciacion",target = "yearFinanciacion")
	public PaActUbiSegMagDTO paActUbiSegMagEntityToDTO(PaActUbiSegMag paActUbiSegMag);
	
	 /**
	  * Metodo que permite Mapear un PaActUbiSegMagDTO a una entidad
	  * @param paActUbiSegMagDTO objeto DTO que se desea Mapear
	  * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idUbiSeg",target = "idUbiSeg")
	@Mapping(source = "idPaUbicacion",target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "observacion",target = "observacion")
	@Mapping(source = "idPlanificacion",target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "compromiso",target = "compromiso")
	@Mapping(source = "magnitudCont",target = "magnitudCont")
	@Mapping(source = "giros",target = "giros")
	@Mapping(source = "yearFinanciacion",target = "yearFinanciacion")
	public PaActUbiSegMag paActUbiSegMagDTOToEntity(PaActUbiSegMagDTO paActUbiSegMagDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaActUbiSegMag a una lista de DTO
	 * @param listaPaActUbiSegMag lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegMagDTO mapeados
     */
	public List<PaActUbiSegMagDTO> paActUbiSegMagEntitiesToDTO(List<PaActUbiSegMag> listaPaActUbiSegMag);
	
	/**
	 * Metodo que mapea una lista de PaActUbiSegMagDTO a entidades de tipo PaActUbiSegMag
	 * @param listaPaActUbiSegMagDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
	public List<PaActUbiSegMag> paActUbiSegMagDTOToEntities(List<PaActUbiSegMagDTO> listaPaActUbiSegMagDTO);
}
