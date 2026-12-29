package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddPrbValoracion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddPrbValoracion y HisVPddPrbValoracionDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddPrbValoracionMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddPrbValoracion a un dto
	 * @param hisVPddPrbValoracion Objeto de tipo HisVPddPrbValoracion con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddPrbValoracionDTO mapeado
	 */
	@Mapping(source = "idValoracion", target = "idValoracion")
	@Mapping(source = "gravedad", target = "gravedad")
	@Mapping(source = "duracion", target = "duracion")
	@Mapping(source = "impacto", target = "impacto")
	@Mapping(source = "debilidad", target = "debilidad")
	@Mapping(source = "balanceInicial", target = "balanceInicial")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idLsSector", target = "idLsSector")
	@Mapping(source = "idLsCompetencia1", target = "idLsCompetencia1")
	@Mapping(source = "idLsCompetencia2", target = "idLsCompetencia2")
	@Mapping(source = "idLsDimension", target = "idLsDimension")
	@Mapping(source = "momento", target = "momento")
	@Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
	HisVPddPrbValoracionDTO hisVPddPrbValoracionEntityToDTO(HisVPddPrbValoracion hisVPddPrbValoracion);

	/**
	 * Metodo que permite Mapear un HisVPddPrbValoracionDTO a una entidad
	 * @param hisVPddPrbValoracionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idValoracion", target = "idValoracion")
	@Mapping(source = "gravedad", target = "gravedad")
	@Mapping(source = "duracion", target = "duracion")
	@Mapping(source = "impacto", target = "impacto")
	@Mapping(source = "debilidad", target = "debilidad")
	@Mapping(source = "balanceInicial", target = "balanceInicial")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idLsSector", target = "idLsSector")
	@Mapping(source = "idLsCompetencia1", target = "idLsCompetencia1")
	@Mapping(source = "idLsCompetencia2", target = "idLsCompetencia2")
	@Mapping(source = "idLsDimension", target = "idLsDimension")
	@Mapping(source = "momento", target = "momento")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	HisVPddPrbValoracion hisVPddPrbValoracionDTOToEntity(HisVPddPrbValoracionDTO hisVPddPrbValoracionDTO);

	/**
	 * Metodo que permite Mapear un PddPrbValoracionDTO a una entidad
	 * @param pddPrbValoracionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idValoracion", target = "idValoracion")
	@Mapping(source = "gravedad", target = "gravedad")
	@Mapping(source = "duracion", target = "duracion")
	@Mapping(source = "impacto", target = "impacto")
	@Mapping(source = "debilidad", target = "debilidad")
	@Mapping(source = "balanceInicial", target = "balanceInicial")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idLsSector", target = "idLsSector")
	@Mapping(source = "idLsCompetencia1", target = "idLsCompetencia1")
	@Mapping(source = "idLsCompetencia2", target = "idLsCompetencia2")
	@Mapping(source = "idLsDimension", target = "idLsDimension")
	@Mapping(source = "momento", target = "momento")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	HisVPddPrbValoracion pddPrbValoracionDTOToEntityHistory(PddPrbValoracionDTO pddPrbValoracionDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddPrbValoracion a una lista de DTO
	 * @param listaHisVPddPrbValoracion lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddPrbValoracionDTO mapeados
	 */
	List<HisVPddPrbValoracionDTO> hisVPddPrbValoracionEntitiesToDTO(
			List<HisVPddPrbValoracion> listaHisVPddPrbValoracion);

	/**
	 * Metodo que mapea una lista de HisVPddPrbValoracionDTO a entidades de tipo HisVPddPrbPoblacion
	 * @param listaHisVPddPrbValoracionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddPrbValoracion> hisVPddPrbValoracionDTOToEntities(
			List<HisVPddPrbValoracionDTO> listaHisVPddPrbValoracionDTO);

	/**
	 * Metodo que mapea una lista de PddPrbValoracionDTO a entidades de tipo HisVPddPrbPoblacion
	 * @param listaPddPrbValoracionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddPrbValoracion> pddPrbValoracionDTOToEntitiesHistory(List<PddPrbValoracionDTO> listaPddPrbValoracionDTO);

}
