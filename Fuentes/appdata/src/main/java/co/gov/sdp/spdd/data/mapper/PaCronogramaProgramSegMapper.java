package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaProgramSeg y PaCronogramaProgramSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaCronogramaProgramSegMapper {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaCronogramaProgramSegDTO target, PaCronogramaProgramSeg source) {
		
		if(source.getValor() != null) {
			target.setStringValor(appDataUtil.formateadorDecimales(new BigDecimal(source.getValor())));
		}
		else
		{
			target.setStringValor("");
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaCronogramaProgramSeg a un dto
	 * @param paCronogramaProgramSeg Objeto de tipo PaCronogramaProgramSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaProgramSegDTO mapeado
	 */
	@Mapping(source = "idProgramacion", target = "idProgramacion")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idTarea.idTarea.idTarea", target = "idTarea")
	@Mapping(source = "idTarea.descripcion", target = "stringTarea")
	PaCronogramaProgramSegDTO paCronogramaProgramSegEntityToDto(PaCronogramaProgramSeg paCronogramaProgramSeg);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaProgramSegDTO a una entidad
	 * @param paCronogramaProgramSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProgramacion", target = "idProgramacion")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idTarea", target = "idTarea.idTarea.idTarea")
	PaCronogramaProgramSeg paCronogramaProgramSegDtoToEntity(PaCronogramaProgramSegDTO paCronogramaProgramSegDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronogramaProgramSeg a una lista de DTO
	 * @param listaPaCronogramaPrograma lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaProgramSegDTO mapeados
	 */
	List<PaCronogramaProgramSegDTO> paCronogramaProgramSegEntitiesToDto(List<PaCronogramaProgramSeg> listaPaCronogramaPrograma);
	
	/**
	 * Metodo que mapea una lista de PaCronogramaProgramSegDTO a entidades de tipo PaCronogramaProgramSeg
	 * @param listaPaCronogramaProgramaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaProgramSeg> paCronogramaProgramSegDtoToEntities(List<PaCronogramaProgramSegDTO> listaPaCronogramaProgramaDTO);
	
}
