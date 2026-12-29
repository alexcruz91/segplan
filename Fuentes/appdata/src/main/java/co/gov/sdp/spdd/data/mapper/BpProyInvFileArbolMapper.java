package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileArbolDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileArbol;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFileArbol y BpProyInvFileArbolDTO
 * @author eleal@sumset.com
 * @version 1.0 16/06/20
 */
@Mapper
public interface BpProyInvFileArbolMapper extends Serializable{

	
	/**
	 * Metodo que permite mapear la entidad BpProyInvFileArbol a un dto
	 * @param bpProyInvFileArbol Objeto de tipo BpProyInvFileArbol con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFileArbolDTO mapeado
	 */
	@Mapping(source = "idArchivoArbol",target = "idArchivoArbol")
	@Mapping(source = "consecutivo",target = "consecutivo")
	@Mapping(source = "nombre",target = "nombre")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "yyyy-MM-dd")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "idProyInversion.version",target = "version")
	@Mapping(source = "idProyInversion.idProyInversion",target = "idProyInversion")
	BpProyInvFileArbolDTO bpProyInvFileArbolEntityToDTO(BpProyInvFileArbol bpProyInvFileArbol);
	
	/**
	 * Metodo que permite Mapear un bpProyInvFileArbolDTO a una entidad
	 * @param bpProyInvFileArbolDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idArchivoArbol",target = "idArchivoArbol")
	@Mapping(source = "consecutivo",target = "consecutivo")
	@Mapping(source = "nombre",target = "nombre")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "yyyy-MM-dd")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "version",target = "idProyInversion.version")
	@Mapping(source = "idProyInversion",target = "idProyInversion.idProyInversion")
	BpProyInvFileArbol bpProyInvFileArbolDTOToEntity(BpProyInvFileArbolDTO bpProyInvFileArbolDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvFileArbol a una lista de DTO
	 * @param listaBpProyInvFileArbol lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvFileArbolDTO mapeados
	 */
	List<BpProyInvFileArbolDTO> bpProyInvFileArbolEntitiesToDTO(List<BpProyInvFileArbol> listaBpProyInvFileArbol);
	
	/**
	 * Metodo que mapea una lista de BpProyInvFileArbolDTO a entidades de tipo BpProyInvFileArbol
	 * @param listaBpProyInvFileArbolDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<BpProyInvFileArbol> bpProyInvFileArbolDTOToEntities(List<BpProyInvFileArbolDTO> listaBpProyInvFileArbolDTO);
}
