package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.spdd.data.model.afs.FuncionarioClaveEntidad;
/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre FuncionarioClave y FuncionarioClaveDTO
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Mapper(uses = { ArgumentoListaSimpleMapper.class })
public interface FuncionarioClaveEntidadMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad FuncionarioClaveEntidad a un dto
	 * @param funcionarioClaveEntidad Objeto de tipo FuncionarioClaveEntidad con la entidad que se desea mapear
	 * @return un objeto de tipo FuncionarioClaveEntidadDTO mapeado
	 */
	@Mapping(source = "idFuncionarioEntidad", target = "idFuncionarioEntidad")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "idLsFuncion.idArgumento", target = "idLsFuncion")
	@Mapping(source = "idLsGenero.idArgumento", target = "idLsGenero")
	@Mapping(source = "idLsFuncion.resultado", target = "nombreIdLsFuncion")
	@Mapping(source = "idLsGenero.resultado", target = "nombreIdLsGenero")
	@Mapping(source = "idLsFuncion.argumento", target = "argumentoLsFuncion")
	@Mapping(source = "cargo", target = "cargo")
	@Mapping(source = "correo", target = "correo")
	FuncionarioClaveEntidadDTO funcionarioClaveEntidadToDTO(FuncionarioClaveEntidad funcionarioClaveEntidad);

	/**
	 * Metodo que permite Mapear un FuncionarioClaveEntidadDTO a una entidad
	 * @param funcionarioClaveEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idFuncionarioEntidad", target = "idFuncionarioEntidad")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "idLsFuncion", target = "idLsFuncion.idArgumento")
	@Mapping(source = "idLsGenero", target = "idLsGenero.idArgumento")
	@Mapping(source = "cargo", target = "cargo")
	@Mapping(source = "correo", target = "correo")
	FuncionarioClaveEntidad funcionarioClaveEntidadDTOToEntity(FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO);

	/**
	 * Metodo que mapea una lista de entidades FuncionarioClaveEntidad a una lista de DTO
	 * @param funcionarioClaveEntidad lista que se desea mapear a un DTO
	 * @return una lista de objetos FuncionarioClaveEntidadDTO mapeados
	 */
	List<FuncionarioClaveEntidadDTO> funcionarioClaveEntidadEntitiesToDTO(
			List<FuncionarioClaveEntidad> funcionarioClaveEntidad);

	/**
	 * Metodo que mapea una lista de FuncionarioClaveEntidadDTO a entidades de tipo FuncionarioClaveEntidad
	 * @param funcionarioClaveEntidadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<FuncionarioClaveEntidad> funcionarioClaveEntidadDTOToEntities(
			List<FuncionarioClaveEntidadDTO> funcionarioClaveEntidadDTO);

}
