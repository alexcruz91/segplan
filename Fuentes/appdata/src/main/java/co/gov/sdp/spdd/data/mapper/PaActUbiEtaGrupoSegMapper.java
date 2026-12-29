package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtaGrupoSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtaGrupoSeg y PaActUbiEtaGrupoSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiEtaGrupoSegMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtaGrupoSeg a un dto
	 * @param paActUbiEtaGrupoSeg Objeto de tipo PaActUbiEtaGrupoSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtaGrupoSegDTO mapeado
	 */
	@Mapping(source = "idEtGrupo.idEtGrupo", target = "idEtGrupo")
	@Mapping(source = "idEtnico.idEtnico", target = "idEtnico")
	@Mapping(source = "idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "idEtnico.idLsEtnico.resultado", target = "lsResultado")
	@Mapping(source = "idEtnico.idLsEtnico.idArgumento", target = "idLsEtnico")
	@Mapping(source = "idUbiEtario.idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	PaActUbiEtaGrupoSegDTO paActUbiEtarioGrupoSegEntityToDTO(PaActUbiEtaGrupoSeg paActUbiEtaGrupoSeg);

	/**
	 * Metodo que permite Mapear un PaActUbiEtaGrupoSegDTO a una entidad
	 * @param paActUbiEtaGrupoSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo")
	@Mapping(source = "idEtnico", target = "idEtnico.idEtnico")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario.idUbiEtario")
	PaActUbiEtaGrupoSeg paActUbiEtarioGrupoSegDTOToEntity(PaActUbiEtaGrupoSegDTO paActUbiEtaGrupoSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtaGrupoSeg a una lista de DTO
	 * @param listaPaActUbiEtarioGrupo lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtaGrupoSegDTO mapeados
	 */
	List<PaActUbiEtaGrupoSegDTO> paActUbiEtarioGrupoSegEntitiesToDTO(List<PaActUbiEtaGrupoSeg> listaPaActUbiEtarioGrupo);

	/**
	 * Metodo que mapea una lista de PaActUbiEtaGrupoSegDTO a entidades de tipo PaActUbiEtaGrupoSeg
	 * @param listaPaActUbiEtarioGrupoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtaGrupoSeg> paActUbiEtarioGrupoSegDTOToEntities(
			List<PaActUbiEtaGrupoSegDTO> listaPaActUbiEtarioGrupoDTO);
}
