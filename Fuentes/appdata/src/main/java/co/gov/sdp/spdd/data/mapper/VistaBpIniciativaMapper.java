package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.spdd.data.model.view.VistaBpIniciativaCiudadana;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre VistaBpIniciativa y VistaBpIniciativaDTO
 * @author Bryan Munoz
 * @version 1.0 14/04/20
 */
@Mapper(uses = { PddMapper.class })
public interface VistaBpIniciativaMapper {

	/**
	 * Metodo que permite mapear la entidad VistaBpIniciativaCiudadana a un dto
	 * @param vistaBpIniciativaCiudadana Objeto de tipo VistaBpIniciativaCiudadana con la entidad que se desea mapear
	 * @return un objeto de tipo BpIniciativaCiudadanaDTO mapeado
	 */
	@Mapping(source = "idIniciativa", target = "idIniciativa")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "codigo", target = "codigoIn")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePlanDesarrollo")
	@Mapping(source = "fechaCodigo", target = "fechaCodigo", dateFormat = "dd-mm-yyyy")
	@Mapping(source = "numeroRad", target = "numeroRad")
	@Mapping(source = "fechaRad", target = "fechaRad", dateFormat = "dd-mm-yyyy")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "codigoPi", target = "codigoPi")
	@Mapping(source = "alternativaSolucion", target = "alternativaSolucion")
	@Mapping(source = "idLcLineaInv.idLineaInversion", target = "idLcLineaInv")
	@Mapping(source = "idLcLineaInv.idLsSector.resultado", target = "nombreSector")
	@Mapping(source = "idLcLineaInv.descripcion", target = "nombreLineaInversion")
	@Mapping(source = "idLsEstadoInicia.idArgumento", target = "idLsEstadoInicia")
	@Mapping(source = "idLsOrigen.idArgumento", target = "idLsOrigen")
	@Mapping(source = "idLsOrigen.resultado", target = "nombreOrigen")
	@Mapping(source = "idLsEstadoInicia.resultado", target = "nombreEstado")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	@Mapping(source = "idProyInversion.codigo", target = "codigoProyectoInversion")
	BpIniciativaCiudadanaDTO vistaIniciativaEntityToDTO(VistaBpIniciativaCiudadana vistaBpIniciativaCiudadana);

	/**
	 * Metodo que mapea una lista de entidades VistaBpIniciativaCiudadana a una lista de DTO
	 * @param lista lista que se desea mapear a un DTO
	 * @return una lista de objetos BpIniciativaCiudadanaDTO mapeados
	 */
	List<BpIniciativaCiudadanaDTO> vistaIniciativaEntitiesToDTO(List<VistaBpIniciativaCiudadana> lista);
}
