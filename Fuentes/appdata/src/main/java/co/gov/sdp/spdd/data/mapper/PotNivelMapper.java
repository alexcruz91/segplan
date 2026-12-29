package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;

import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.spdd.data.model.ip.PotNivel;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PotNivel y PotNivelDTO
 * @author Bryan Munoz
 * @version 1.0 05/05/20
 */
@Mapper
public interface PotNivelMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
    default void afterMapping(@MappingTarget PotNivel target, PotNivelDTO source)
    {
        if (source.getIdNivelPadre() == null)
            target.setIdNivelPadre(null);
        if (source.getIdRamaPot() == null)
            target.setIdRamaPot(null);
       
    }

	/**
	 * Metodo que permite mapear la entidad PotNivel a un dto
	 * @param potNivel Objeto de tipo PotNivel con la entidad que se desea mapear
	 * @return un objeto de tipo PotNivelDTO mapeado
	 */
	@Mapping(source = "idNivelPot",target = "idNivelPot")
	@Mapping(source = "numeroNivel",target = "numeroNivel")
	@Mapping(source = "descripcion",target ="descripcion")
	@Mapping(source = "esObra",target ="esObra")
	@Mapping(source = "cerrado",target ="cerrado")
	@Mapping(source = "idNivelPadre.idNivelPot",target = "idNivelPadre")
	@Mapping(source = "idRamaPot.idRamaPot", target = "idRamaPot")
	PotNivelDTO PotNivelEntityToDTO(PotNivel potNivel);

	/**
	 * Metodo que permite Mapear un PotNivelDTO a una entidad
	 * @param potNivelDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idNivelPot",target = "idNivelPot")
	@Mapping(source = "numeroNivel",target = "numeroNivel")
	@Mapping(source = "esObra",target = "esObra")
	@Mapping(source = "cerrado",target = "cerrado")
	@Mapping(source = "descripcion",target = "descripcion")
	@Mapping(source ="idNivelPadre",target = "idNivelPadre.idNivelPot")
	@Mapping(source = "idRamaPot",target = "idRamaPot.idRamaPot")
	PotNivel PotNivelDTOToEntity(PotNivelDTO potNivelDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PotNivel a una lista de DTO
	 * @param listaPotNivel lista que se desea mapear a un DTO
	 * @return una lista de objetos PotNivelDTO mapeados
	 */
	List<PotNivelDTO> potNivelEntitiesToDTO(List<PotNivel> listaPotNivel);
	
	/**
	 * Metodo que mapea una lista de PotNivelDTO a entidades de tipo PotNivel
	 * @param listaPotNivelDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PotNivel> potNivelDTOToEntities(List<PotNivelDTO> listaPotNivelDTO);
}
