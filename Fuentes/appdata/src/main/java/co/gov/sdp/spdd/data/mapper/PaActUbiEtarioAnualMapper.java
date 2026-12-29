package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnualDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioAnual;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtarioAnual y PaActUbiEtarioAnualDTO
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Mapper
public interface PaActUbiEtarioAnualMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtarioAnual a un dto
	 * @param paActUbiEtarioAnual Objeto de tipo PaActUbiEtarioAnual con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarioAnualDTO mapeado
	 */
	@Mapping(source = "idEtAnual", target = "idEtAnual")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsTipologia.idArgumento", target = "idLsTipologia")
	@Mapping(source = "idLsTipologia.argumento", target = "argumentoLsTipologia")
	@Mapping(source = "idLsTipologia.resultado", target = "resultadoLsTipologia")
	@Mapping(source = "idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "idUbiEtario.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	
	PaActUbiEtarioAnualDTO paActUbiEtarioAnualEntityToDTO(PaActUbiEtarioAnual paActUbiEtarioAnual);

	/**
	 * Metodo que permite Mapear un PaActUbiEtarioAnualDTO a una entidad
	 * @param paActUbiEtarioAnualDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEtAnual", target = "idEtAnual")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsTipologia", target = "idLsTipologia.idArgumento")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario")
	PaActUbiEtarioAnual paActUbicacionDTOToEntity(PaActUbiEtarioAnualDTO paActUbiEtarioAnualDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtarioAnual a una lista de DTO
	 * @param listaPaActUbiEtarioAnual lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarioAnualDTO mapeados
	 */
	List<PaActUbiEtarioAnualDTO> paActUbiEtarioAnualEntitiesToDTO(List<PaActUbiEtarioAnual> listaPaActUbiEtarioAnual);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarioAnualDTO a entidades de tipo PaActUbiEtarioAnual
	 * @param listaPaActUbiEtarioAnualDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtarioAnual> paActUbiEtarioAnualDTOToEntities(List<PaActUbiEtarioAnualDTO> listaPaActUbiEtarioAnualDTO);
	
}
