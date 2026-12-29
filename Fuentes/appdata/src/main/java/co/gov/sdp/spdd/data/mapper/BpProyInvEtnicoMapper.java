package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvEtnico y BpProyInvEtnicoDTO
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Mapper
public interface BpProyInvEtnicoMapper extends Serializable {
	/**
	 * Metodo que mapea una entidad a un dto
	 * @param bpProyInvEtnico Objeto de tipo BpProyInvEtnico con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idEtnico", target = "idEtnico")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEtnico.idArgumento", target = "idLsEtnico")
	@Mapping(source = "idLsEtnico.resultado", target = "stringLsEtnico")
//	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
//	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	@Mapping(source = "idPoblacion.idPoblacion", target = "idPoblacion")
	@Mapping(source = "idPoblacion.idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idPoblacion.numero", target = "numeroPersonasIdPoblacion")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	@Mapping(source = "idEtnicoPadre", target = "idEtnicoPadre")
	BpProyInvEtnicoDTO bpProyInvEtnicoEntityToDTO(BpProyInvEtnico bpProyInvEtnico);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param bpProyInvEtnicoDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idEtnico", target = "idEtnico")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEtnico", target = "idLsEtnico.idArgumento")
//	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "idPoblacion", target = "idPoblacion.idPoblacion")
	@Mapping(source = "numeroPersonasIdPoblacion", target = "idPoblacion.numero")
	@Mapping(source = "idEtnicoPadre", target = "idEtnicoPadre")
	BpProyInvEtnico bpProyInvEtnicoDTOToEntity(BpProyInvEtnicoDTO bpProyInvEtnicoDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param listaBpProyInvEtnico lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpProyInvEtnicoDTO> bpProyInvEtnicoEntitiesToDTO(List<BpProyInvEtnico> listaBpProyInvEtnico);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param listaBpProyInvEtnicoDTO lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpProyInvEtnico> bpProyInvEtnicoDTOToEntities(List<BpProyInvEtnicoDTO> listaBpProyInvEtnicoDTO);
}
