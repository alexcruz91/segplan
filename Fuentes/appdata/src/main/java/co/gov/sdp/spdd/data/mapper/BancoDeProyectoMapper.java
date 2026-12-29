package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.BancoDeProyectoDTO;
import co.gov.sdp.spdd.data.model.afs.BancoDeProyectos;

/**
 * Interface mapper de la clase Banco De Proyecto
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface BancoDeProyectoMapper extends Serializable {

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param bancoDeProyecto Objeto de tipo BancoDeProyectos con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idBancoProyecto", target = "idBancoProyecto")
	@Mapping(source = "nombre", target = "nombre")
	BancoDeProyectoDTO bancoDeProyectoEntityToDTO(BancoDeProyectos bancoDeProyecto);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param bancoDeProyectoDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idBancoProyecto", target = "idBancoProyecto")
	@Mapping(source = "nombre", target = "nombre")
	BancoDeProyectos bancoDeProyectoDTOToEntity(BancoDeProyectoDTO bancoDeProyectoDTO);

	/**
	 * Metodo que mapea una lista bancoDeProyectoDTO a una lista BancoDeProyectos
	 * @param bancoDeProyectoDTO lista dto que se desea mapear a entidad BancoDeProyecto
	 * @return una lista tipo argumentolistasimple a partir del dto
	 */
	List<BancoDeProyectos> bancoDeProyectoDTOToEntities(List<BancoDeProyectoDTO> bancoDeProyectoDTO);

	/**
	 * Metodo que mapea una lista tipo bancodeproyecto a una lista tipo dto
	 * @param BancoDeProyecto lista de bancodeproyecto que se desea mapear a dto
	 * @return una lista dto mapeada a partir de la lista
	 */
	List<BancoDeProyectoDTO> bancoDeProyectoEntitiesToDTO(List<BancoDeProyectos> BancoDeProyecto);

}
