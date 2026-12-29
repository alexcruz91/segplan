package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaCrpDTO;
import co.gov.sdp.spdd.data.model.pa.PaCrp;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCrp y PaCrpDTO
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/21
 */
@Mapper
public interface PaCrpMapper {

	/**
	 * Metodo que permite mapear la entidad PaCrp a un dto
	 * @param paCrp Objeto de tipo PaCrp con la entidad que se desea mapear
	 * @return un objeto de tipo PaCrpDTO mapeado
	 */
	@Mapping(source = "idCrp", target = "idCrp")
	@Mapping(source = "numeroCRP", target = "numeroCRP")
	@Mapping(source = "fechaRegistro", target = "fechaRegistro", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "beneficiario", target = "beneficiario")
	@Mapping(source = "compromiso", target = "compromiso")
	@Mapping(source = "objeto", target = "objeto")
	@Mapping(source = "anulaciones", target = "anulaciones")
	@Mapping(source = "ajustes", target = "ajustes")
	@Mapping(source = "valorNeto", target = "valorNeto")
	@Mapping(source = "valorGiros", target = "valorGiros")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	PaCrpDTO paCrpEntityToDTO(PaCrp paCrp);

	/**
	 * Metodo que permite Mapear un PaCrpDTO a una entidad
	 * @param paCrpDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idCrp", target = "idCrp")
	@Mapping(source = "numeroCRP", target = "numeroCRP")
	@Mapping(source = "beneficiario", target = "beneficiario")
	@Mapping(source = "compromiso", target = "compromiso")
	@Mapping(source = "objeto", target = "objeto")
	@Mapping(source = "anulaciones", target = "anulaciones")
	@Mapping(source = "ajustes", target = "ajustes")
	@Mapping(source = "valorNeto", target = "valorNeto")
	@Mapping(source = "valorGiros", target = "valorGiros")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad")
	PaCrp paCrpDTOToEntity(PaCrpDTO paCrpDTO);

	/**
	 * Metodo que mapea una lista de entidades PaCrp a una lista de DTO
	 * @param listaPaCrp lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCrpDTO mapeados
	 */
	List<PaCrpDTO> paCrpEntitiesToDTO(List<PaCrp> listaPaCrp);

	/**
	 * Metodo que mapea una lista de PaCrpDTO a entidades de tipo PaCrp
	 * @param listaPaCrpDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCrp> paCrpDTOToEntities(List<PaCrpDTO> listaPaCrpDTO);

}
