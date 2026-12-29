package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtariGrpoHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtariGrpoHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtariGrpoHis y PaActUbiEtariGrpoHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiEtariGrpoHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtariGrpoHis a un dto
	 * @param paActUbiEtariGrpoHis Objeto de tipo PaActUbiEtarAnualSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtariGrpoHisDTO mapeado
	 */
	@Mapping(source = "idEtGrupo.idEtGrupo", target = "idEtGrupo")
	@Mapping(source = "idEtnico.idEtnico", target = "idEtnico")
	@Mapping(source = "idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "idEtnico.idLsEtnico.resultado", target = "lsResultado")
	@Mapping(source = "idEtnico.idLsEtnico.idArgumento", target = "idLsEtnico")
	@Mapping(source = "idUbiEtario.idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	@Mapping(source = "idEtGrupo.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiEtariGrpoHisDTO paActUbiEtarioGrupoEntityToDTO(PaActUbiEtariGrpoHis paActUbiEtariGrpoHis);

	/**
	 * Metodo que permite Mapear un PaActUbiEtariGrpoHisDTO a una entidad
	 * @param paActUbiEtarioGrupoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo")
	@Mapping(source = "idEtnico", target = "idEtnico.idEtnico")
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario.idUbiEtario")
	@Mapping(source = "version", target = "idUbiEtario.idUbiEtario.version")
	@Mapping(source = "version", target = "idEtGrupo.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiEtariGrpoHis paActUbiEtariGrpoHisDTOToEntity(PaActUbiEtariGrpoHisDTO paActUbiEtarioGrupoDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtariGrpoHis a una lista de DTO
	 * @param listaPaActUbiEtarioGrupo lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtariGrpoHisDTO mapeados
	 */
	List<PaActUbiEtariGrpoHisDTO> paActUbiEtariGrpoHisEntitiesToDTO(List<PaActUbiEtariGrpoHis> listaPaActUbiEtarioGrupo);

	/**
	 * Metodo que mapea una lista de PaActUbiEtariGrpoHisDTO a entidades de tipo PaActUbiEtariGrpoHis
	 * @param listaPaActUbiEtarioGrupoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtariGrpoHis> paActUbiEtariGrpoHisDTOToEntities(
			List<PaActUbiEtariGrpoHisDTO> listaPaActUbiEtarioGrupoDTO);
}
