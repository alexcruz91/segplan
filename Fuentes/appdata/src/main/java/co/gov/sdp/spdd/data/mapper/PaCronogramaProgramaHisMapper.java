package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaProgramaHis;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaProgramaHis y PaCronogramaProgramaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 02/12/20
 */
@Mapper
public interface PaCronogramaProgramaHisMapper {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaCronogramaProgramaHisDTO target, PaCronogramaProgramaHis source) {
		
		if(source.getValor() != null) {
			target.setStringValor(appDataUtil.formateadorDecimales(new BigDecimal(source.getValor())));
		}
		else
		{
			target.setStringValor("");
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaCronogramaProgramaHis a un dto
	 * @param paCronogramaProgramaHis Objeto de tipo PaCronogramaProgramaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaProgramaHisDTO mapeado
	 */
	@Mapping(source = "idProgramacion.idProgramacion", target = "idProgramacion")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idTarea.idTarea.idTarea", target = "idTarea")
	@Mapping(source = "idTarea.descripcion", target = "stringTarea")
	@Mapping(source = "idProgramacion.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaCronogramaProgramaHisDTO paCronogramaProgramaHisEntityToDto(PaCronogramaProgramaHis paCronogramaProgramaHis);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaProgramaHisDTO a una entidad
	 * @param paCronogramaProgramaHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProgramacion", target = "idProgramacion.idProgramacion")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idTarea", target = "idTarea.idTarea.idTarea")
	@Mapping(source = "version", target = "idProgramacion.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaCronogramaProgramaHis paCronogramaProgramaHisDtoToEntity(PaCronogramaProgramaHisDTO paCronogramaProgramaHisDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronogramaProgramaHis a una lista de DTO
	 * @param listaPaCronogramaPrograma lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaProgramaHisDTO mapeados
	 */
	List<PaCronogramaProgramaHisDTO> paCronogramaProgramaHisEntitiesToDto(List<PaCronogramaProgramaHis> listaPaCronogramaPrograma);
	
	/**
	 * Metodo que mapea una lista de PaCronogramaProgramaHisDTO a entidades de tipo PaCronogramaProgramaHis
	 * @param listaPaCronogramaProgramaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaProgramaHis> paCronogramaProgramaHisDtoToEntities(List<PaCronogramaProgramaHisDTO> listaPaCronogramaProgramaDTO);
	
}
