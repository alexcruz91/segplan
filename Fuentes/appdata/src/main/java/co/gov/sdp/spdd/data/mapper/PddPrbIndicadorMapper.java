package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.spdd.data.model.ip.PddPrbIndicador;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddPrbIndicador y PddPrbIndicadorDTO
 * @author Juan David
 * @version 1.0 20/03/20
 */
@Mapper
public interface PddPrbIndicadorMapper {

	/**
	 * Metodo que permite mapear la entidad PddPrbIndicador a un dto
	 * @param pddPrbIndicador Objeto de tipo PddPrbIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo PddPrbIndicadorDTO mapeado
	 */
	@Mapping(source = "idProbInd", target = "idProbInd")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
	@Mapping(source = "idProblematica.problematica", target = "nombreProblematica")
	@Mapping(source = "idIndicador.nombre", target = "nombre")
	@Mapping(source = "idIndicador.tipo", target = "tipo")
	@Mapping(source = "idIndicador.lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "idIndicador.magnitudLb", target = "magnitudLb")
	@Mapping(source = "idIndicador.fuente", target = "fuente")
	@Mapping(source = "idIndicador.yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "idIndicador.informacionSoporte", target = "informacionSoporte")
	@Mapping(source = "idIndicador.origen", target = "origen")
	@Mapping(source = "idIndicador.urlHv", target = "urlHv")
	@Mapping(source = "idIndicador.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idIndicador.codIndicador", target = "codIndicador")
	PddPrbIndicadorDTO prbIndicadorEntityToDTO(PddPrbIndicador pddPrbIndicador);

	/**
	 * Metodo que permite Mapear un PddPrbIndicadorDTO a una entidad
	 * @param pddPrbIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProbInd", target = "idProbInd")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	PddPrbIndicador prbIndicadorDTOToEntity(PddPrbIndicadorDTO pddPrbIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades PddPrbIndicador a una lista de DTO
	 * @param listPrbIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos PddPrbIndicadorDTO mapeados
	 */
	List<PddPrbIndicadorDTO> prbIndicadorEntititesToDTO(List<PddPrbIndicador> listPrbIndicador);

	/**
	 * Metodo que mapea una lista de PddPrbIndicadorDTO a entidades de tipo PddPrbIndicador
	 * @param listPrbIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddPrbIndicador> prbIndicadorDTOToEntitites(List<PddPrbIndicadorDTO> listPrbIndicadorDTO);

	
}
