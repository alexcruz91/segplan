package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddProyectoSgrDTO;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgr;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddProyectoSgr y PddProyectoSgrDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Mapper
public interface PddProyectoSgrMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PddProyectoSgr a un dto
	 * @param pddProyectoSgr Objeto de tipo PddProyectoSgr con la entidad que se desea mapear
	 * @return un objeto de tipo PddProyectoSgrDTO mapeado
	 */
	@Mapping(source = "idProySgr", target = "idProySgr")
	@Mapping(source = "codigoSgr", target = "codigoSgr")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "tipoOcad", target = "tipoOcad")
	@Mapping(source = "region", target = "region")
	@Mapping(source = "departamento", target = "departamento")
	@Mapping(source = "entidadA", target = "entidadA")
	@Mapping(source = "entidadB", target = "entidadB")
	@Mapping(source = "sector", target = "sector")
	@Mapping(source = "subsector", target = "subsector")
	@Mapping(source = "nombreBPIn", target = "nombreBPIn")
	@Mapping(source = "codigoBPIn", target = "codigoBPIn")
	@Mapping(source = "plazo", target = "plazo")
	@Mapping(source = "acuerdo", target = "acuerdo")
	@Mapping(source = "fechaAprobacion", target = "fechaAprobacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "contratado", target = "contratado")
	@Mapping(source = "valorSGR", target = "valorSGR")
	@Mapping(source = "valorB", target = "valorB")
	@Mapping(source = "valorOtros", target = "valorOtros")
	@Mapping(source = "valorOtras", target = "valorOtras")
	@Mapping(source = "valorTotal", target = "valorTotal")
	@Mapping(source = "avanceFisico", target = "avanceFisico")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "valorPagos", target = "valorPagos")
	@Mapping(source = "idAtributo.idAtributo", target = "idAtributo")
	@Mapping(source = "idArchivo.idArchivo", target = "idArchivo")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PddProyectoSgrDTO pddProyectoSgrEntityToDTO(PddProyectoSgr pddProyectoSgr);

	/**
	 * Metodo que permite Mapear un PddProyectoSgrDTO a una entidad
	 * @param PddProyectoSgrDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProySgr", target = "idProySgr")
	@Mapping(source = "codigoSgr", target = "codigoSgr")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "tipoOcad", target = "tipoOcad")
	@Mapping(source = "region", target = "region")
	@Mapping(source = "departamento", target = "departamento")
	@Mapping(source = "entidadA", target = "entidadA")
	@Mapping(source = "entidadB", target = "entidadB")
	@Mapping(source = "sector", target = "sector")
	@Mapping(source = "subsector", target = "subsector")
	@Mapping(source = "nombreBPIn", target = "nombreBPIn")
	@Mapping(source = "codigoBPIn", target = "codigoBPIn")
	@Mapping(source = "plazo", target = "plazo")
	@Mapping(source = "acuerdo", target = "acuerdo")
	@Mapping(source = "fechaAprobacion", target = "fechaAprobacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "contratado", target = "contratado")
	@Mapping(source = "valorSGR", target = "valorSGR")
	@Mapping(source = "valorB", target = "valorB")
	@Mapping(source = "valorOtros", target = "valorOtros")
	@Mapping(source = "valorOtras", target = "valorOtras")
	@Mapping(source = "valorTotal", target = "valorTotal")
	@Mapping(source = "avanceFisico", target = "avanceFisico")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "valorPagos", target = "valorPagos")
	@Mapping(source = "idAtributo", target = "idAtributo.idAtributo")
	@Mapping(source = "idArchivo", target = "idArchivo.idArchivo")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddProyectoSgr pddProyectoSgrDTOToEntity(PddProyectoSgrDTO PddProyectoSgrDTO);

	/**
	 * Metodo que mapea una lista de entidades PddProyectoSgr a una lista de DTO
	 * @param listPddProyectoSgr lista que se desea mapear a un DTO
	 * @return una lista de objetos PddProyectoSgrDTO mapeados
	 */
	List<PddProyectoSgrDTO> pddProyectoSgrEntitiesToDTO(List<PddProyectoSgr> listPddProyectoSgr);

	/**
	 * Metodo que mapea una lista de PddProyectoSgrDTO a entidades de tipo PddProyectoSgr
	 * @param listPddProyectoSgrDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddProyectoSgr> pddProyectoSgrDTOToEntities(List<PddProyectoSgrDTO> listPddProyectoSgrDTO);

}
