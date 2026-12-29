package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaUbicacionDTO;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaUbicacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpIniciativaUbicacion y BpIniciativaUbicacionDTO
 * @author Bryan Munoz
 * @version 1.0 17/04/20
 */
@Mapper
public interface BpIniciativaUbicacionMapper {

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param iniciativaUbicacion Objeto de tipo BpIniciativaUbicacion con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idUbicacion", target = "idUbicacion")
	@Mapping(source = "idTerritorializacion.idTerritorializacion", target = "idTerritorializacion")
	@Mapping(source = "idIniciativa.idIniciativa", target = "idIniciativa")
	@Mapping(source = "idTerritorializacion.idLsUpz.resultado", target = "nombreUpz")
	@Mapping(source = "idTerritorializacion.idLsUpr.resultado", target = "nombreUpr")
	@Mapping(source = "idTerritorializacion.idLsUpz.idArgumento", target = "idLsUpz")
	@Mapping(source = "idTerritorializacion.idLsUpr.idArgumento", target = "idLsUpr")
	@Mapping(source = "idTerritorializacion.idLsVereda.resultado", target = "nombreVereda")
	@Mapping(source = "idTerritorializacion.idLsBarrio.resultado", target = "nombreBarrio")
	@Mapping(source = "idTerritorializacion.idLsVereda.idArgumento", target = "idLsVereda")
	@Mapping(source = "idTerritorializacion.idLsBarrio.idArgumento", target = "idLsBarrio")
	BpIniciativaUbicacionDTO iniciativaUbicacionEntityToDTO(BpIniciativaUbicacion iniciativaUbicacion);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param iniciativaUbicacionDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idUbicacion", target = "idUbicacion")
	@Mapping(source = "idTerritorializacion", target = "idTerritorializacion.idTerritorializacion")
	@Mapping(source = "idIniciativa", target = "idIniciativa.idIniciativa")
	BpIniciativaUbicacion iniciativaUbicacionDTOToEntity(BpIniciativaUbicacionDTO iniciativaUbicacionDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param listaUbicacion lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpIniciativaUbicacionDTO> inciativaUbicacionEntitiesToDTO(List<BpIniciativaUbicacion> listaUbicacion);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param listaUbicacionDTO lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpIniciativaUbicacion> iniciativaUbicacionDTOToEntities(List<BpIniciativaUbicacionDTO> listaUbicacionDTO);
}
