package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaCiudadana;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpIniciativaCiudadana y BpIniciativaCiudadanaDTO
 * @author Bryan Munoz
 * @version 1.0 16/04/20
 */
@Mapper
public interface BpIniciativaCiudadanaMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget BpIniciativaCiudadana target,BpIniciativaCiudadanaDTO source)
	{
		if (source.getIdPlanDesarrollo() == null)
			target.setIdPlanDesarrollo(null);

        if (source.getIdLcLineaInv() == null)
            target.setIdLcLineaInv(null);
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget BpIniciativaCiudadanaDTO target,BpIniciativaCiudadana source)
	{
		if (source.getIdPlanDesarrollo() != null)
			target.setNombrePlanDesarrollo(source.getIdPlanDesarrollo().getIdPlanDesarrollo() + " - " + source.getIdPlanDesarrollo().getNombrePlan());

        if (source.getIdLcLineaInv() != null) {
            target.setNombreLineaInversion(source.getIdLcLineaInv().getDescripcion());
            target.setConceptoLineaInversion(source.getIdLcLineaInv().getConcepto());
        }
	}

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param bpIniciativaCiudadana Objeto de tipo BpIniciativaCiudadana con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idIniciativa", target = "idIniciativa")
	@Mapping(source = "codigo", target = "codigoIn")
	@Mapping(source = "fechaCodigo", target = "fechaCodigo", dateFormat = "dd-MM-yyyy")
	@Mapping(source = "radicado", target = "radicado")
	@Mapping(source = "numeroRad", target = "numeroRad")
	@Mapping(source = "fechaRad", target = "fechaRad", dateFormat = "dd-MM-yyyy")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "aplicaLinea", target = "aplicaLinea")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePlanDesarrollo")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "totalPoblacion", target = "totalPoblacion")
	@Mapping(source = "alternativaSolucion", target = "alternativaSolucion")
	@Mapping(source = "nombreProp", target = "nombreProp")
	@Mapping(source = "telefonoProp", target = "telefonoProp")
	@Mapping(source = "identificacionProp", target = "identificacionProp")
	@Mapping(source = "emailProp", target = "emailProp")
	@Mapping(source = "observacion", target = "observacion")
	@Mapping(source = "idLsOrigen.idArgumento", target = "idLsOrigen")
	@Mapping(source = "idLsOrigen.resultado", target = "nombreOrigen")
	@Mapping(source = "idLsEstadoInicia.idArgumento", target = "idLsEstadoInicia")
	@Mapping(source = "idLsEstadoInicia.resultado", target = "nombreEstado")
	@Mapping(source = "idLcLineaInv.idLineaInversion", target = "idLcLineaInv")
	@Mapping(source = "idLcLineaInv.descripcion", target = "nombreLineaInversion")
	@Mapping(source = "idLcLineaInv.concepto", target = "conceptoLineaInversion")
	@Mapping(source = "idLcLineaInv.idLsSector.resultado", target = "nombreSector")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	BpIniciativaCiudadanaDTO bpIniciativaCiudadanaEntityToDTO(BpIniciativaCiudadana bpIniciativaCiudadana);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param bpIniciativaCiudadanaDTO dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idIniciativa", target = "idIniciativa")
	@Mapping(source = "codigoIn", target = "codigo")
	@Mapping(source = "fechaCodigo", target = "fechaCodigo", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "radicado", target = "radicado")
	@Mapping(source = "numeroRad", target = "numeroRad")
	@Mapping(source = "fechaRad", target = "fechaRad", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "aplicaLinea", target = "aplicaLinea")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "totalPoblacion", target = "totalPoblacion")
	@Mapping(source = "alternativaSolucion", target = "alternativaSolucion")
	@Mapping(source = "nombreProp", target = "nombreProp")
	@Mapping(source = "telefonoProp", target = "telefonoProp")
	@Mapping(source = "identificacionProp", target = "identificacionProp")
	@Mapping(source = "emailProp", target = "emailProp")
	@Mapping(source = "observacion", target = "observacion")
	@Mapping(source = "idLsOrigen", target = "idLsOrigen.idArgumento")
	@Mapping(source = "idLsEstadoInicia", target = "idLsEstadoInicia.idArgumento")
	@Mapping(source = "idLcLineaInv", target = "idLcLineaInv.idLineaInversion")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	BpIniciativaCiudadana bpIniciativaCiudadanaDTOToEntity(BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO);

	/**
	 * Metodo que mapea una lista de entidades a una lista de DTO
	 * @param listaBpIniciativaCiudadana lista entidades que se desea mapear a DTO
	 * @return una lista de DTO correspondiente.
	 */
	List<BpIniciativaCiudadanaDTO> bpIniciativaCiudadanaEntitiesToDTO(
			List<BpIniciativaCiudadana> listaBpIniciativaCiudadana);

	/**
	 * Metodo que mapea una lista de DTO a una lista de entidades
	 * @param listaBpIniciativaCiudadana lista dto que se desea mapear a entidad
	 * @return una lista de entidades correspondiente.
	 */
	List<BpIniciativaCiudadana> bpIniciativaCiudadanaDTOToEntities(
			List<BpIniciativaCiudadanaDTO> listaBpIniciativaCiudadana);
}
