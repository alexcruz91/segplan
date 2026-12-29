package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEquipamentHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEquipamentHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEquipamentHis y PaActUbiEquipamentHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiEquipamentHisMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEquipamentHis a un dto
	 * @param paActUbiEquipamentHis Objeto de tipo PaActUbiEquipamentHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEquipamentHisDTO mapeado
	 */
	@Mapping(source = "idUbiEquip.idUbiEquip", target = "idUbiEquip")
	@Mapping(source = "idEquipamento.idEquipamento", target = "idEquipamento")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idUbiEquip.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaActUbiEquipamentHisDTO paActUbiEquipamentHisEntityToDTO(PaActUbiEquipamentHis paActUbiEquipamentHis);

	/**
	 * Metodo que permite Mapear un PaActUbiEquipamentHisDTO a una entidad
	 * @param paActUbiEquipamentHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiEquip", target = "idUbiEquip.idUbiEquip")
	@Mapping(source = "idEquipamento", target = "idEquipamento.idEquipamento")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "version", target = "idUbiEquip.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaActUbiEquipamentHis paActUbiEquipamentHisDTOToEntity(PaActUbiEquipamentHisDTO paActUbiEquipamentHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEquipamentHis a una lista de DTO
	 * @param listaPaActUbiEquipamento lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEquipamentHisDTO mapeados
	 */
	List<PaActUbiEquipamentHisDTO> paActUbiEquipamentHisEntitiesToDTO(List<PaActUbiEquipamentHis> listaPaActUbiEquipamento);

	/**
	 * Metodo que mapea una lista de PaActUbiEquipamentHisDTO a entidades de tipo PaActUbiEquipamentHis
	 * @param listaPaActUbiEquipamentoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEquipamentHis> paActUbiEquipamentHisDTOToEntities(
			List<PaActUbiEquipamentHisDTO> listaPaActUbiEquipamentoDTO);

}
