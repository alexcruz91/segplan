package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegMagHisDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagHis;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegMagHis y PaActUbiSegMagHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiSegMagHisMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaActUbiSegMagHisDTO target, PaActUbiSegMagHis source) {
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
	 * Metodo que permite mapear la entidad PaActUbiSegMagHis a un dto
	 * @param paActUbiSegMagHis Objeto de tipo PaActUbiSegMagHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegMagHisDTO mapeado
     */
	@Mapping(source = "idUbiSeg.idUbiSeg",target = "idUbiSeg")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion",target = "idPaUbicacion")
	@Mapping(source = "observacion",target = "observacion")
	@Mapping(source = "idPlanificacion.idPlanificacion",target = "idPlanificacion")
	@Mapping(source = "idPlanificacion.fechaReporte",target = "fecha", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "compromiso",target = "compromiso")
	@Mapping(source = "magnitudCont",target = "magnitudCont")
	@Mapping(source = "giros",target = "giros")
	@Mapping(source = "yearFinanciacion",target = "yearFinanciacion")
	@Mapping(source = "idUbiSeg.version", target = "version")
	public PaActUbiSegMagHisDTO paActUbiSegMagHisEntityToDTO(PaActUbiSegMagHis paActUbiSegMagHis);

	/**
	 * Metodo que permite Mapear un PaActUbiSegMagHisDTO a una entidad
	 * @param paActUbiSegMagHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiSeg",target = "idUbiSeg.idUbiSeg")
	@Mapping(source = "idPaUbicacion",target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "observacion",target = "observacion")
	@Mapping(source = "idPlanificacion",target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "compromiso",target = "compromiso")
	@Mapping(source = "magnitudCont",target = "magnitudCont")
	@Mapping(source = "giros",target = "giros")
	@Mapping(source = "yearFinanciacion",target = "yearFinanciacion")
	@Mapping(source = "version", target = "idUbiSeg.version")
	public PaActUbiSegMagHis paActUbiSegMagHisDTOToEntity(PaActUbiSegMagHisDTO paActUbiSegMagHisDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaActUbiSegMagHis a una lista de DTO
	 * @param listaPaActUbiSegMag lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegMagHisDTO mapeados
     */
	public List<PaActUbiSegMagHisDTO> paActUbiSegMagHisEntitiesToDTO(List<PaActUbiSegMagHis> listaPaActUbiSegMag);
	
	/**
	 * Metodo que mapea una lista de PaActUbiSegMagHisDTO a entidades de tipo PaActUbiSegMagHis
	 * @param listaPaActUbiSegMagDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	public List<PaActUbiSegMagHis> paActUbiSegMagHisDTOToEntities(List<PaActUbiSegMagHisDTO> listaPaActUbiSegMagDTO);
}
