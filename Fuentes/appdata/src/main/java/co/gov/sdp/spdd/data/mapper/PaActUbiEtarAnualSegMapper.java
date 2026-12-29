package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarAnualSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarAnualSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtarAnualSeg y PaActUbiEtarAnualSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiEtarAnualSegMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtarAnualSeg a un dto
	 * @param paActUbiEtarAnualSeg Objeto de tipo PaActUbiEtarAnualSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarAnualSegDTO mapeado
	 */
	@Mapping(source = "idEtAnual.idEtAnual", target = "idEtAnual")
	@Mapping(source = "idEtAnual.version", target = "version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsTipologia.idArgumento", target = "idLsTipologia")
	@Mapping(source = "idLsTipologia.argumento", target = "argumentoLsTipologia")
	@Mapping(source = "idLsTipologia.resultado", target = "resultadoLsTipologia")
	@Mapping(source = "idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "idUbiEtario.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	
	PaActUbiEtarAnualSegDTO paActUbiEtarioAnualSegEntityToDTO(PaActUbiEtarAnualSeg paActUbiEtarAnualSeg);

	/**
	 * Metodo que permite Mapear un PaActUbiEtarAnualSegDTO a una entidad
	 * @param paActUbiEtarAnualSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEtAnual", target = "idEtAnual.idEtAnual")
	@Mapping(source = "idEtAnual", target = "idEtAnual.version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsTipologia", target = "idLsTipologia.idArgumento")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario.idUbiEtario")
	PaActUbiEtarAnualSeg paActUbiEtarioAnualSegDTOToEntity(PaActUbiEtarAnualSegDTO paActUbiEtarAnualSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtarAnualSeg a una lista de DTO
	 * @param listaPaActUbiEtarioAnual lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarAnualSegDTO mapeados
	 */
	List<PaActUbiEtarAnualSegDTO> paActUbiEtarioAnualSegEntitiesToDTO(List<PaActUbiEtarAnualSeg> listaPaActUbiEtarioAnual);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarAnualSegDTO a entidades de tipo PaActUbiEtarAnualSeg
	 * @param listaPaActUbiEtarioAnualDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtarAnualSeg> paActUbiEtarioAnualSegDTOToEntities(List<PaActUbiEtarAnualSegDTO> listaPaActUbiEtarioAnualDTO);
	
}
