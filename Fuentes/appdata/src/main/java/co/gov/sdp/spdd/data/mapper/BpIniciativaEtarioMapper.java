package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaEtarioDTO;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaEtario;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpIniciativaEtario y BpIniciativaEtarioDTO
 * @author Bryan Munoz
 * @version 1.0 17/04/20
 */
@Mapper
public interface BpIniciativaEtarioMapper {

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param etario Objeto de tipo BpIniciativaEtario con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idEtario", target = "idEtario")
	@Mapping(source = "idLsEtario.idArgumento", target = "idLsEtario")
	@Mapping(source = "idIniciativa.idIniciativa", target = "idIniciativa")
	@Mapping(source = "idLsEtario.resultado", target = "nombreEtario")
	BpIniciativaEtarioDTO etarioEntityToDTO(BpIniciativaEtario etario);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param etarioDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idEtario", target = "idEtario")
	@Mapping(source = "idLsEtario", target = "idLsEtario.idArgumento")
	@Mapping(source = "idIniciativa", target = "idIniciativa.idIniciativa")
	BpIniciativaEtario etarioDTOToEntity(BpIniciativaEtarioDTO etarioDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param listaEtario lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpIniciativaEtarioDTO> etarioEntitiesToDTO(List<BpIniciativaEtario> listaEtario);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param listaEtario lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpIniciativaEtario> etarioDTOToEntities(List<BpIniciativaEtarioDTO> listaEtario);
}
