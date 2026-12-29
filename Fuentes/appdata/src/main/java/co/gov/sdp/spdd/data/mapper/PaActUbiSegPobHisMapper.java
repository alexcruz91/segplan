package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobHisDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegPobHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegPobHis y PaActUbiSegPobHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiSegPobHisMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad PaActUbiSegPobHis a un dto
	 * @param paActUbiSegPobHis Objeto de tipo PaActUbiSegPobHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegPobHisDTO mapeado
     */
	@Mapping(source = "idSegPob.idSegPob", target = "idSegPob")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idPlanificacion.idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "idPlanificacion.fechaReporte", target = "fechaReporte", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "cantidad", target = "cantidad")
	@Mapping(source = "idSegPob.version", target = "version")
	public PaActUbiSegPobHisDTO paActUbiSegPobHisEntityToDTO(PaActUbiSegPobHis paActUbiSegPobHis);
	
    /**
	 * Metodo que permite Mapear un PaActUbiSegPobHisDTO a una entidad
	 * @param paActUbiSegPobHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idSegPob", target = "idSegPob.idSegPob")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "idPlanificacion", target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario.idUbiEtario")
	@Mapping(source = "cantidad", target = "cantidad")
	@Mapping(source = "version", target = "idSegPob.version")
	public PaActUbiSegPobHis paActUbiSegPobHisDTOToEntity(PaActUbiSegPobHisDTO paActUbiSegPobHisDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaActUbiSegPobHis a una lista de DTO
	 * @param listaPaActUbiSegPob lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegPobHisDTO mapeados
     */
    public List<PaActUbiSegPobHisDTO> paActUbiSegPobHisEntitiesToDTO(List<PaActUbiSegPobHis> listaPaActUbiSegPob);

    /**
	 * Metodo que mapea una lista de PaActUbiSegPobHisDTO a entidades de tipo PaActUbiSegPobHis
	 * @param listaPaActUbiSegPobDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    public List<PaActUbiSegPobHis> paActUbiSegPobHisDTOToEntities(List<PaActUbiSegPobHisDTO> listaPaActUbiSegPobDTO);
}
