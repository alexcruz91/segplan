package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PotProyectoInstrumento y PotProyectoInstrumentoDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface PotProyectoInstrumentoMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PotProyectoInstrumentoDTO target, PotProyectoInstrumento source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}

	/**
	 * Metodo que permite mapear la entidad PotProyectoInstrumento a un dto
	 * @param potProyectoInstrumento Objeto de tipo PotProyectoInstrumento con la entidad que se desea mapear
	 * @return un objeto de tipo PotProyectoInstrumentoDTO mapeado
	 */
	@Mapping(source = "idProyectoInstrumento", target = "idProyectoInstrumento")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPotInstrumento.idInstrumentoPot", target = "idPotInstrumento")
	@Mapping(source = "idPotProyecto.idObraProyPot", target = "idPotProyecto")
	@Mapping(source = "idPotInstrumento.denominacion.resultado", target = "nombreInstrumento")
	@Mapping(source = "idPotProyecto.obra", target = "nombrePotProyecto")
	@Mapping(source = "idPotInstrumento.codigo", target = "codigoPotInstrumento")
	@Mapping(source = "idPotProyecto.codigo", target = "codigoPotProyecto")
	PotProyectoInstrumentoDTO potProyectoInstrumentoEntityToDTO(PotProyectoInstrumento potProyectoInstrumento);

	/**
	 * Metodo que permite Mapear un PotProyectoInstrumentoDTO a una entidad
	 * @param potProyectoInstrumentoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProyectoInstrumento", target = "idProyectoInstrumento")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPotInstrumento", target = "idPotInstrumento.idInstrumentoPot")
	@Mapping(source = "idPotProyecto", target = "idPotProyecto.idObraProyPot")
	PotProyectoInstrumento potProyectoInstrumentoDTOToEntity(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO);

	/**
	 * Metodo que mapea una lista de entidades PotProyectoInstrumento a una lista de DTO
	 * @param potProyectoInstrumentos lista que se desea mapear a un DTO
	 * @return una lista de objetos potProyectoInstrumentoEntitiesToDTO mapeados
	 */
	List<PotProyectoInstrumentoDTO> potProyectoInstrumentoEntitiesToDTO(
			List<PotProyectoInstrumento> potProyectoInstrumentos);

	/**
	 * Metodo que mapea una lista de PotProyectoInstrumentoDTO a entidades de tipo potProyectoInstrumentoDTOToEntities
	 * @param potProyectoInstrumentosDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PotProyectoInstrumento> potProyectoInstrumentoDTOToEntities(
			List<PotProyectoInstrumentoDTO> potProyectoInstrumentosDTO);
}
