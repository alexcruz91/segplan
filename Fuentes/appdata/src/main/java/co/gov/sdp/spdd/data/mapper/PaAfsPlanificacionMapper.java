package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaAfsPlanificacion y PaAfsPlanificacionDTO
 * @author eleal@sumset.com
 * @version 1.0 08/10/20
 */
@Mapper
public interface PaAfsPlanificacionMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaAfsPlanificacion target, PaAfsPlanificacionDTO source) {
		if (source.getIdLsTipoSeguimiento() == null) {
			target.setIdLsTipoSeguimiento(null);
		}
		if(source.getIdPlanLocal() == null) {
			target.setIdPlanLocal(null);
		}
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaAfsPlanificacionDTO target, PaAfsPlanificacion source) {
		target.setNombrePlanDesarrollo(source.getIdPlanDesarrollo().getIdPlanDesarrollo() + " - " + source.getIdPlanDesarrollo().getNombrePlan());
	}
	
	
	/**
	 * Metodo que permite mapear la entidad PaAfsPlanificacion a un dto
	 * @param paAfsPlanificacion Objeto de tipo PaAfsPlanificacion con la entidad que se desea mapear
	 * @return un objeto de tipo PaAfsPlanificacionDTO mapeado
	 */
	@Mapping(source = "idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePlanDesarrollo")
	@Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "idPlanLocal.nombrePlan", target = "nombrePlanLocal")
	@Mapping(source = "idLsTipoPlan.idArgumento", target = "idLsTipoPlan")
	@Mapping(source = "idLsTipoPlan.resultado", target = "resultadoLsTipoPlan")
	@Mapping(source = "idLsProceso.idArgumento", target = "idLsProceso")
	@Mapping(source = "idLsProceso.resultado", target = "resultadoLsProceso")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaReporte", target = "fechaReporteDate")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "fechaInicioEal", target = "fechaInicioEal", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "horaInicioEal", target = "horaInicioEal")
	@Mapping(source = "fechaFinalEal", target = "fechaFinalEal", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "horaFinalEal", target = "horaFinalEal")
	@Mapping(source = "alMediaEal", target = "alMediaEal")
	@Mapping(source = "alAltaEal", target = "alAltaEal")
	@Mapping(source = "limiteDevolucion", target = "limiteDevolucion")
	@Mapping(source = "idLsTipoSeguimiento.idArgumento", target = "idLsTipoSeguimiento")
	@Mapping(source = "idLsTipoSeguimiento.resultado", target = "resultadoLsTipoSeguimiento")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "fechaInicioSdp", target = "fechaInicioSdp", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "horaInicioSdp", target = "horaInicioSdp")
	@Mapping(source = "fechaFinalSdp", target = "fechaFinalSdp", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "horaFinalSdp", target = "horaFinalSdp")
	@Mapping(source = "fechaInicioN2", target = "fechaInicioN2", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "horaInicioN2", target = "horaInicioN2")
	@Mapping(source = "fechaFinN2", target = "fechaFinN2", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "horaFinN2", target = "horaFinN2")
	@Mapping(source = "alMediaN2", target = "alMediaN2")
	@Mapping(source = "alAltaN2", target = "alAltaN2")
	@Mapping(source = "fechaReporte", target = "fechaFormatInconsistencias", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "traspasoSumaRepro", target = "traspasoSumaRepro")
	@Mapping(source = "traspasoVC", target = "traspasoVC")
	PaAfsPlanificacionDTO paAfsPlanificacionEntityToDTO(PaAfsPlanificacion paAfsPlanificacion);

	/**
	 * Metodo que permite Mapear un PaAfsPlanificacionDTO a una entidad
	 * @param paAfsPlanificacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
	@Mapping(source = "idLsTipoPlan", target = "idLsTipoPlan.idArgumento")
	@Mapping(source = "idLsProceso", target = "idLsProceso.idArgumento")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "fechaInicioEal", target = "fechaInicioEal", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "horaInicioEal", target = "horaInicioEal")
	@Mapping(source = "fechaFinalEal", target = "fechaFinalEal", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "horaFinalEal", target = "horaFinalEal")
	@Mapping(source = "alMediaEal", target = "alMediaEal")
	@Mapping(source = "alAltaEal", target = "alAltaEal")
	@Mapping(source = "limiteDevolucion", target = "limiteDevolucion")
	@Mapping(source = "idLsTipoSeguimiento", target = "idLsTipoSeguimiento.idArgumento")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "fechaInicioSdp", target = "fechaInicioSdp", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "horaInicioSdp", target = "horaInicioSdp")
	@Mapping(source = "fechaFinalSdp", target = "fechaFinalSdp", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "horaFinalSdp", target = "horaFinalSdp")
	@Mapping(source = "fechaInicioN2", target = "fechaInicioN2", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "horaInicioN2", target = "horaInicioN2")
	@Mapping(source = "fechaFinN2", target = "fechaFinN2", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "horaFinN2", target = "horaFinN2")
	@Mapping(source = "alMediaN2", target = "alMediaN2")
	@Mapping(source = "alAltaN2", target = "alAltaN2")
	@Mapping(source = "traspasoSumaRepro", target = "traspasoSumaRepro")
	@Mapping(source = "traspasoVC", target = "traspasoVC")
	PaAfsPlanificacion paAfsPlanificacionDTOToEntity(PaAfsPlanificacionDTO paAfsPlanificacionDTO);

	/**
	 * Metodo que mapea una lista de entidades PaAfsPlanificacion a una lista de DTO
	 * @param listaPaAfsPlanificacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaAfsPlanificacionDTO mapeados
	 */
	List<PaAfsPlanificacionDTO> paAfsPlanificacionEntitiesToDTO(List<PaAfsPlanificacion> listaPaAfsPlanificacion);

	/**
	 * Metodo que mapea una lista de PaAfsPlanificacionDTO a entidades de tipo PaAfsPlanificacion
	 * @param listaPaAfsPlanificacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaAfsPlanificacion> paAfsPlanificacionDTOToEntities(List<PaAfsPlanificacionDTO> listaPaAfsPlanificacionDTO);

}
