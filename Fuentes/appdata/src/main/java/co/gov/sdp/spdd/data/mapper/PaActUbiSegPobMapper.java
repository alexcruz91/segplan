package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegPob;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegPob y PaActUbiSegPobDTO
 * @author eleal@sumset.com
 * @version 1.0 13/01/21
 */
@Mapper
public interface PaActUbiSegPobMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad PaActUbiSegPob a un dto
	 * @param paActUbiSegPob Objeto de tipo PaActUbiSegPob con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegPobDTO mapeado
     */
	@Mapping(source = "idSegPob", target = "idSegPob")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idPlanificacion.idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "idPlanificacion.fechaReporte", target = "fechaReporte", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "cantidad", target = "cantidad")
	public PaActUbiSegPobDTO paActUbiSegPobEntityToDTO(PaActUbiSegPob paActUbiSegPob);
	
    /**
	 * Metodo que permite Mapear un PaActUbiSegPobDTO a una entidad
	 * @param paActUbiSegPobDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idSegPob", target = "idSegPob")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "idPlanificacion", target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario.idUbiEtario")
	@Mapping(source = "cantidad", target = "cantidad")
	public PaActUbiSegPob paActUbiSegPobDTOToEntity(PaActUbiSegPobDTO paActUbiSegPobDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaActUbiSegPob a una lista de DTO
	 * @param listaPaActUbiSegPob lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegPobDTO mapeados
     */
    public List<PaActUbiSegPobDTO> paActUbiSegPobEntitiesToDTO(List<PaActUbiSegPob> listaPaActUbiSegPob);

    /**
	 * Metodo que mapea una lista de PaActUbiSegPobDTO a entidades de tipo PaActUbiSegPob
	 * @param listaPaActUbiSegPobDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    public List<PaActUbiSegPob> paActUbiSegPobDTOToEntities(List<PaActUbiSegPobDTO> listaPaActUbiSegPobDTO);
}
