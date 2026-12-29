package co.gov.sdp.spdd.data.mapper;

import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaPrograma;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCronogramaPrograma y PaCronogramaProgramaDTO
 * @author Freddy Sabogal
 * @version 1.0 02/12/20
 */
@Mapper
public interface PaCronogramaProgramaMapper {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaCronogramaProgramaDTO target, PaCronogramaPrograma source) {
		
		if(source.getValor() != null) {
			target.setStringValor(appDataUtil.formateadorDecimales(new BigDecimal(source.getValor())));
		}
		else
		{
			target.setStringValor("");
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaCronogramaPrograma a un dto
	 * @param paCronogramaPrograma Objeto de tipo PaCronogramaPrograma con la entidad que se desea mapear
	 * @return un objeto de tipo PaCronogramaProgramaDTO mapeado
	 */
	@Mapping(source = "idProgramacion", target = "idProgramacion")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idTarea.idTarea", target = "idTarea")
	@Mapping(source = "idTarea.descripcion", target = "stringTarea")
	PaCronogramaProgramaDTO paCronogramaProgramaEntityToDto(PaCronogramaPrograma paCronogramaPrograma);
	
	/**
	 * Metodo que permite Mapear un PaCronogramaProgramaDTO a una entidad
	 * @param paCronogramaProgramaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProgramacion", target = "idProgramacion")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "valor", target = "valor")
	@Mapping(source = "idTarea", target = "idTarea.idTarea")
	PaCronogramaPrograma paCronogramaProgramaDtoToEntity(PaCronogramaProgramaDTO paCronogramaProgramaDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaCronogramaPrograma a una lista de DTO
	 * @param listaPaCronogramaPrograma lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCronogramaProgramaDTO mapeados
	 */
	List<PaCronogramaProgramaDTO> paCronogramaProgramaEntitiesToDto(List<PaCronogramaPrograma> listaPaCronogramaPrograma);
	
	/**
	 * Metodo que mapea una lista de PaCronogramaProgramaDTO a entidades de tipo PaCronogramaPrograma
	 * @param listaPaCronogramaProgramaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCronogramaPrograma> paCronogramaProgramaDtoToEntities(List<PaCronogramaProgramaDTO> listaPaCronogramaProgramaDTO);
	
}
