package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioGrupoDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioGrupo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtarioGrupo y PaActUbiEtarioGrupoDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/08/20
 */
@Mapper
public interface PaActUbiEtarioGrupoMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtarioGrupo a un dto
	 * @param paActUbiEtarioGrupo Objeto de tipo PaActUbiEtarioGrupo con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarioGrupoDTO mapeado
	 */
	@Mapping(source = "idEtGrupo", target = "idEtGrupo")
	@Mapping(source = "idEtnico.idEtnico", target = "idEtnico")
	@Mapping(source = "idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "idEtnico.idLsEtnico.resultado", target = "lsResultado")
	@Mapping(source = "idEtnico.idLsEtnico.idArgumento", target = "idLsEtnico")
	@Mapping(source = "idUbiEtario.idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoEntityToDTO(PaActUbiEtarioGrupo paActUbiEtarioGrupo);

	/**
	 * Metodo que permite Mapear un PaActUbiEtarioGrupoDTO a una entidad
	 * @param paActUbiEtarioGrupoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEtGrupo", target = "idEtGrupo")
	@Mapping(source = "idEtnico", target = "idEtnico.idEtnico")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario")
	PaActUbiEtarioGrupo paActUbiEtarioGrupoDTOToEntity(PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtarioGrupo a una lista de DTO
	 * @param listaPaActUbiEtarioGrupo lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarioGrupoDTO mapeados
	 */
	List<PaActUbiEtarioGrupoDTO> paActUbiEtarioGrupoEntitiesToDTO(List<PaActUbiEtarioGrupo> listaPaActUbiEtarioGrupo);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarioGrupoDTO a entidades de tipo PaActUbiEtarioGrupo
	 * @param listaPaActUbiEtarioGrupoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtarioGrupo> paActUbiEtarioGrupoDTOToEntities(
			List<PaActUbiEtarioGrupoDTO> listaPaActUbiEtarioGrupoDTO);
}
