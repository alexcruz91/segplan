package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndSeguimientoHis y PaIndSeguimientoHisDTO
 * @author Freddy Sabogal
 * @version 1.0 06/01/22
 */
@Mapper
public interface PaIndSeguimientoHisMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaIndSeguimientoHisDTO target, PaIndSeguimientoHis source) {
		if (source.getMagnitud() == null) {
			target.setMagnitudString(null);
		}else{
			target.setMagnitudString(String.valueOf(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaIndSeguimientoHis a un dto
	 * @param paIndSeguimientoHis Objeto de tipo PaIndSeguimientoHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndSeguimientoHisDTO mapeado
	 */
	@Mapping(source = "idSegInd.idSegInd", target = "idSegInd")
	@Mapping(source = "idSegInd.version", target = "version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "retraso", target = "retraso")
	@Mapping(source = "idPaIndicador.idPaIndicador.idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsEstadoSeg.idArgumento", target = "idLsEstadoSeg")
	@Mapping(source = "beneficios", target = "beneficios")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idPaIndicador.idLsEstadoPa.idArgumento", target = "idLsEstadoIndicador")
	@Mapping(source = "avanceEjec", target = "avanceEjec")
	@Mapping(source = "idPaIndicador.idMpIndEntidad.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	PaIndSeguimientoHisDTO paIndSeguimientoHisEntityToDTO(PaIndSeguimientoHis paIndSeguimientoHis);

	/**
	 * Metodo que permite Mapear un PaIndSeguimientoHisDTO a una entidad
	 * @param paIndSeguimientoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegInd", target = "idSegInd.idSegInd")
	@Mapping(source = "version", target = "idSegInd.version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "retraso", target = "retraso")
	@Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador.idPaIndicador")
	@Mapping(source = "versionIndicador", target = "idPaIndicador.idPaIndicador.version")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idLsEstadoSeg", target = "idLsEstadoSeg.idArgumento")
	@Mapping(source = "beneficios", target = "beneficios")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "avanceEjec", target = "avanceEjec")
	PaIndSeguimientoHis paIndSeguimientoHisDTOToEntity(PaIndSeguimientoHisDTO paIndSeguimientoDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndSeguimientoHis a una lista de DTO
	 * @param listaPaIndSeguimiento lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndSeguimientoHisDTO mapeados
	 */
	List<PaIndSeguimientoHisDTO> paIndSeguimientoEntitiesToDTO(List<PaIndSeguimientoHis> listaPaIndSeguimiento);

	/**
	 * Metodo que mapea una lista de PaIndSeguimientoHisDTO a entidades de tipo PaIndSeguimientoHis
	 * @param listaPaIndSeguimientoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndSeguimientoHis> paIndSeguimientoDTOToEntities(List<PaIndSeguimientoHisDTO> listaPaIndSeguimientoDTO);

}
