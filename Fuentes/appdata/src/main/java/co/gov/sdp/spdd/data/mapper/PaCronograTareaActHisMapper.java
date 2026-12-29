package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronograTareaActHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronograTareaActHis y PaCronograTareaActHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaCronograTareaActHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaCronograTareaActHis a un dto
	 * @param paCronograTareaActHis Objeto de tipo PaCronograTareaActHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronograTareaActHisDTO mapeado
	 */
	@Mapping(source = "idTareaAct.idTareaAct", target = "idPaTareaActividad")
	@Mapping(source = "idPaCronogramaTarea.idTarea.idTarea", target = "idTarea")
	@Mapping(source = "idActividad.idActividad", target = "idActividad")
	@Mapping(source = "idActividad.descripcion", target = "descripcionActividad")
	@Mapping(source = "idActividad.proceso", target = "procesoActividad")
	@Mapping(source = "idActividad.magnitud", target = "magnitudActividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.idArgumento", target = "idLsUnidadMedidaAtividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.resultado", target = "stringLsUnidadMedidaActividad")
	@Mapping(source = "idActividad.consecutivo", target = "codigo")
	@Mapping(source = "idTareaAct.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaCronograTareaActHisDTO paCronogramaTareaActividadHisEntityToDto(PaCronograTareaActHis paCronograTareaActHis);
	
	/**
	 * Metodo que permite Mapear un PaCronograTareaActHisDTO a una entidad
	 * @param paCronograTareaActHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaTareaActividad", target = "idTareaAct.idTareaAct")
	@Mapping(source = "idTarea", target = "idPaCronogramaTarea.idTarea.idTarea")
	@Mapping(source = "idActividad", target = "idActividad.idActividad")
	@Mapping(source = "version", target = "idTareaAct.version")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaCronograTareaActHis paCronogramaTareaActividadHisDtoToEntity(PaCronograTareaActHisDTO paCronograTareaActHisDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronograTareaActHis a una lista de DTO
	 * @param listaPaCronogramaTareaAct lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronograTareaActHisDTO mapeados
	 */
	List<PaCronograTareaActHisDTO> paCronogramaTareaActividadHisEntitiesToDto(List<PaCronograTareaActHis> listaPaCronogramaTareaAct);
	
	/**
	 * Metodo que mapea una lista de PaCronograTareaActHisDTO a entidades de tipo PaCronograTareaActHis
	 * @param listaPaCronogramaTareaActDto lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronograTareaActHis> paCronogramaTareaActividadHisDtoToEntities(List<PaCronograTareaActHisDTO> listaPaCronogramaTareaActDto);
}
