package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddIndicador;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddIndicador y HisVPddIndicadorDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddIndicadorMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddIndicador a un dto
	 * @param hisVPddIndicador Objeto de tipo HisVPddIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddIndicadorDTO mapeado
	 */
	@Mapping(source = "idIndicador", target = "idIndicador")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "fuente", target = "fuente")
	@Mapping(source = "yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "informacionSoporte", target = "informacionSoporte")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "magnitudLb", target = "magnitudLb")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "periodicidad", target = "periodicidad")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "fuenteExterna", target = "fuenteExterna")
	@Mapping(source = "idArchivo", target = "idArchivo")
	HisVPddIndicadorDTO hisVPddIndicadorEntityToDTO(HisVPddIndicador hisVPddIndicador);

	/**
	 * Metodo que permite Mapear un HisVPddIndicadorDTO a una entidad
	 * @param hisVPddIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idIndicador", target = "idIndicador")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "fuente", target = "fuente")
	@Mapping(source = "yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "informacionSoporte", target = "informacionSoporte")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "magnitudLb", target = "magnitudLb")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "periodicidad", target = "periodicidad")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "fuenteExterna", target = "fuenteExterna")
	@Mapping(source = "idArchivo", target = "idArchivo")
	HisVPddIndicador hisVPddIndicadorDTOToEntity(HisVPddIndicadorDTO hisVPddIndicadorDTO);

	/**
	 * Metodo que permite Mapear un PddIndicadorDTO a una entidad
	 * @param pddIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idIndicador", target = "idIndicador")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "fuente", target = "fuente")
	@Mapping(source = "yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "informacionSoporte", target = "informacionSoporte")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "magnitudLb", target = "magnitudLb")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "periodicidad", target = "periodicidad")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "fuenteExterna", target = "fuenteExterna")
	@Mapping(source = "idArchivo", target = "idArchivo")
	HisVPddIndicador pddIndicadorDTOToEntityHistory(PddIndicadorDTO pddIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddIndicador a una lista de DTO
	 * @param listaHisVPddIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddIndicadorDTO mapeados
	 */
	List<HisVPddIndicadorDTO> hisVPddIndicadorEntitiesToDTO(List<HisVPddIndicador> listaHisVPddIndicador);

	/**
	 * Metodo que mapea una lista de HisVPddIndicadorDTO a entidades de tipo HisVPddIndicador
	 * @param listaHisVPddIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddIndicador> hisVPddIndicadorDTOToEntities(List<HisVPddIndicadorDTO> listaHisVPddIndicadorDTO);

	/**
	 * Metodo que mapea una lista de PddIndicadorDTO a entidades de tipo HisVPddIndicador
	 * @param listaPddIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddIndicador> pddIndicadorDTOToEntitiesHistory(List<PddIndicadorDTO> listaPddIndicadorDTO);

}
