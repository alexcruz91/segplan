package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.spdd.data.model.ip.PddArmonizacionProy;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddArmonizacionProy y PddArmonizacionProyDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Mapper
public interface PddArmonizacionProyMapper {

	/**
	 * Metodo que permite mapear la entidad PddArmonizacionProy a un dto
	 * @param pddArmonizacionProy Objeto de tipo PddArmonizacionProy con la entidad que se desea mapear
	 * @return un objeto de tipo PddArmonizacionProyDTO mapeado
	 */
	@Mapping(source = "idArmonizaProy", target = "idArmonizaProy")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "presupuesto", target = "presupuesto")
	@Mapping(source = "ejecucion", target = "ejecucion")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "saldo", target = "saldo")
	@Mapping(source = "continua", target = "continua")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "proyNuevo", target = "proyNuevo")
	@Mapping(source = "idEntArmoniza.idEntArmoniza", target = "idEntArmoniza")
	@Mapping(source = "idEntArmoniza.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idEntArmoniza.validacionResponsable", target = "validacionResponsable")
	@Mapping(source = "idEntArmoniza.estado", target = "estadoPddEntArmonizacion")
	@Mapping(source = "presupuestoAsignado", target = "presupuestoAsignado")
	PddArmonizacionProyDTO pddArmonizacionProyEntityToDTO(PddArmonizacionProy pddArmonizacionProy);

	/**
	 * Metodo que permite Mapear un PddArmonizacionProyDTO a una entidad
	 * @param pddArmonizacionProyDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idArmonizaProy", target = "idArmonizaProy")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "presupuesto", target = "presupuesto")
	@Mapping(source = "ejecucion", target = "ejecucion")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "saldo", target = "saldo")
	@Mapping(source = "continua", target = "continua")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "proyNuevo", target = "proyNuevo")
	@Mapping(source = "idEntArmoniza", target = "idEntArmoniza.idEntArmoniza")
	@Mapping(source = "presupuestoAsignado", target = "presupuestoAsignado")
	PddArmonizacionProy pddArmonizacionProyDTOToEntity(PddArmonizacionProyDTO pddArmonizacionProyDTO);

	/**
	 * Metodo que mapea una lista de entidades PddArmonizacionProy a una lista de DTO
	 * @param pdd lista que se desea mapear a un DTO
	 * @return una lista de objetos PddArmonizacionProyDTO mapeados
	 */
	List<PddArmonizacionProyDTO> pddArmonizacionProyEntitiesToDTO(List<PddArmonizacionProy> pdd);

	/**
	 * Metodo que mapea una lista de PddArmonizacionProyDTO a entidades de tipo PddArmonizacionProy
	 * @param pddDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddArmonizacionProy> pddArmonizacionProyDTOToEntities(List<PddArmonizacionProyDTO> pddDTO);
}
