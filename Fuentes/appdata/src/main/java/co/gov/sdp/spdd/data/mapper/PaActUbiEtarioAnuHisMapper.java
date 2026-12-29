package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnuHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioAnuHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtarioAnuHis y PaActUbiEtarioAnuHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiEtarioAnuHisMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtarioAnuHis a un dto
	 * @param paActUbiEtarioAnuHis Objeto de tipo PaActUbiEtarioAnuHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarioAnuHisDTO mapeado
	 */
	@Mapping(source = "idEtAnual.idEtAnual", target = "idEtAnual")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsTipologia.idArgumento", target = "idLsTipologia")
	@Mapping(source = "idLsTipologia.argumento", target = "argumentoLsTipologia")
	@Mapping(source = "idLsTipologia.resultado", target = "resultadoLsTipologia")
	@Mapping(source = "idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "idUbiEtario.idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idEtAnual.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiEtarioAnuHisDTO paActUbiEtarioAnuHisEntityToDTO(PaActUbiEtarioAnuHis paActUbiEtarioAnuHis);

	/**
	 * Metodo que permite Mapear un PaActUbiEtarioAnuHisDTO a una entidad
	 * @param paActUbiEtarioAnuHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEtAnual", target = "idEtAnual.idEtAnual")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsTipologia", target = "idLsTipologia.idArgumento")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario.idUbiEtario")
	@Mapping(source = "version", target = "idEtAnual.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiEtarioAnuHis paActUbiEtarioAnuHisDTOToEntity(PaActUbiEtarioAnuHisDTO paActUbiEtarioAnuHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtarioAnuHis a una lista de DTO
	 * @param listaPaActUbiEtarioAnual lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarioAnuHisDTO mapeados
	 */
	List<PaActUbiEtarioAnuHisDTO> paActUbiEtarioAnuHisEntitiesToDTO(List<PaActUbiEtarioAnuHis> listaPaActUbiEtarioAnual);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarioAnuHisDTO a entidades de tipo PaActUbiEtarioAnuHis
	 * @param listaPaActUbiEtarioAnualDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtarioAnuHis> paActUbiEtarioAnuHisDTOToEntities(List<PaActUbiEtarioAnuHisDTO> listaPaActUbiEtarioAnualDTO);
	
}
