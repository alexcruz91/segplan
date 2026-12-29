package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import org.mapstruct.MappingTarget;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndSeguimiento y PaIndSeguimientoDTO
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/20
 */
@Mapper
public interface PaIndSeguimientoMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaIndSeguimientoDTO target, PaIndSeguimiento source) {
		if (source.getMagnitud() == null) {
			target.setMagnitudString(null);
		}else{
			target.setMagnitudString(String.valueOf(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaIndSeguimiento a un dto
	 * @param paIndSeguimiento Objeto de tipo PaIndSeguimiento con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndSeguimientoDTO mapeado
	 */
	@Mapping(source = "idSegInd", target = "idSegInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "retraso", target = "retraso")
	@Mapping(source = "idPaIndicador.idPaIndicador.idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "idPaIndicador.idPaIndicador.version", target = "versionIndicadorSeg")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsEstadoSeg.idArgumento", target = "idLsEstadoSeg")
	@Mapping(source = "beneficios", target = "beneficios")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "avanceEjec", target = "avanceEjec")
	@Mapping(source = "idPaIndicador.idMpIndEntidad.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idPaIndicador.idLsEstadoPa.idArgumento", target = "idLsEstadoIndicador")
	@Mapping(source = "version.idValidacion", target = "version")
	@Mapping(source = "version.idPlanificacion.idPlanificacion", target = "idPlanificacion")
	PaIndSeguimientoDTO paIndSeguimientoEntityToDTO(PaIndSeguimiento paIndSeguimiento);

	/**
	 * Metodo que permite Mapear un PaIndSeguimientoDTO a una entidad
	 * @param paIndSeguimientoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegInd", target = "idSegInd")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "retraso", target = "retraso")
	@Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador.idPaIndicador")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsEstadoSeg", target = "idLsEstadoSeg.idArgumento")
	@Mapping(source = "beneficios", target = "beneficios")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "avanceEjec", target = "avanceEjec")
	@Mapping(source = "version", target = "version.idValidacion")
	PaIndSeguimiento paIndSeguimientoDTOToEntity(PaIndSeguimientoDTO paIndSeguimientoDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndSeguimiento a una lista de DTO
	 * @param listaPaIndSeguimiento lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndSeguimientoDTO mapeados
	 */
	List<PaIndSeguimientoDTO> paIndSeguimientoEntitiesToDTO(List<PaIndSeguimiento> listaPaIndSeguimiento);

	/**
	 * Metodo que mapea una lista de PaIndSeguimientoDTO a entidades de tipo PaIndSeguimiento
	 * @param listaPaIndSeguimientoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndSeguimiento> paIndSeguimientoDTOToEntities(List<PaIndSeguimientoDTO> listaPaIndSeguimientoDTO);

}
