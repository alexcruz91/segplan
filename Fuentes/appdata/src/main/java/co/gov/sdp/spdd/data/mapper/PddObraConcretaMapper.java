package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddObraConcreta y PddObraConcretaDTO
 * @author Juan David
 * @version 1.0 11/03/20
 */
@Mapper(uses = {PddMetaMapper.class})
public interface PddObraConcretaMapper {

	/**
	 * Metodo que permite mapear la entidad PddObraConcreta a un dto
	 * @param pddObraConcreta Objeto de tipo PddObraConcreta con la entidad que se desea mapear
	 * @return un objeto de tipo PddObraConcretaDTO mapeado
	 */
	@Mapping(source = "idConcreta", target = "idConcreta")
	@Mapping(source = "obraConcreta", target = "obraConcreta")
	@Mapping(source = "idMeta.idMeta", target = "idMeta")
	@Mapping(source = "idMeta.idTipoMetaLs.resultado", target = "tipoMeta")
	@Mapping(source = "idMeta.meta", target = "meta")
	@Mapping(source = "idMeta.idEspecifico.idEspecifico", target = "idEspecifico")
	PddObraConcretaDTO pddObraConcretaEntityToDTO(PddObraConcreta pddObraConcreta);

	/**
	 * Metodo que permite Mapear un PddObraConcretaDTO a una entidad
	 * @param pddObraConcretaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idConcreta", target = "idConcreta")
	@Mapping(source = "obraConcreta", target = "obraConcreta")
	@Mapping(source = "idMeta", target = "idMeta.idMeta")
	PddObraConcreta pddObraConcretaDTOToEntity(PddObraConcretaDTO pddObraConcretaDTO);

	/**
	 * Metodo que mapea una lista de entidades PddObraConcreta a una lista de DTO
	 * @param listPddObraConcreta lista que se desea mapear a un DTO
	 * @return una lista de objetos PddObraConcretaDTO mapeados
	 */
	List<PddObraConcretaDTO> pddObraConcretaEntitiesToDTO(List<PddObraConcreta> listPddObraConcreta);

	/**
	 * Metodo que mapea una lista de PddObraConcretaDTO a entidades de tipo PddObraConcreta
	 * @param listPddObraConcretaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddObraConcreta> pddObraConcretaDTOToEntities(List<PddObraConcretaDTO> listPddObraConcretaDTO);

}
