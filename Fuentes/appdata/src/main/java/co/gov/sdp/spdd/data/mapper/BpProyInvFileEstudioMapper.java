package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileEstudioDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileEstudio;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFileEstudio y BpProyInvFileEstudioDTO
 * @author eleal@sumset.com
 * @version 1.0 09/07/20
 */
@Mapper
public interface BpProyInvFileEstudioMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad BpProyInvFileEstudio a un dto
	 * @param bpProyInvFileEstudio Objeto de tipo BpProyInvFileEstudio con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFileEstudioDTO mapeado
	 */
	@Mapping(source = "idEstudio",target = "idEstudio")
	@Mapping(source = "consecutivo",target = "consecutivo")
	@Mapping(source = "nombreArchivo",target = "nombreArchivo")
	@Mapping(source = "realizado",target = "realizado")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "dd-MM-yyyy")
	@Mapping(source = "idArchUcm",target = "idArchUcm")
	@Mapping(source = "idProyInversion.idProyInversion",target = "idProyInversion")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "version",target = "version")
	@Mapping(source = "nombre",target = "nombre")
	BpProyInvFileEstudioDTO bpProyInvFileEstudioEntityToDTO(BpProyInvFileEstudio bpProyInvFileEstudio);
	
	/**
	 * Metodo que permite Mapear un bpProyInvFileEstudioDTO a una entidad
	 * @param bpProyInvFileEstudioDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEstudio",target = "idEstudio")
	@Mapping(source = "consecutivo",target = "consecutivo")
	@Mapping(source = "nombreArchivo",target = "nombreArchivo")
	@Mapping(source = "realizado",target = "realizado")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idArchUcm",target = "idArchUcm")
	@Mapping(source = "idProyInversion",target = "idProyInversion.idProyInversion")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "version",target = "version")
	@Mapping(source = "nombre",target = "nombre")
	BpProyInvFileEstudio bpProyInvFileEstudioDTOToEntity(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvFileEstudio a una lista de DTO
	 * @param listaBpProyInvFileEstudio lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvFileEstudioDTO mapeados
	 */
	List<BpProyInvFileEstudioDTO> bpProyInvFileEstudioEntitiesToDTO(List<BpProyInvFileEstudio> listaBpProyInvFileEstudio);
	
	/**
	 * Metodo que mapea una lista de BpProyInvFileEstudioDTO a entidades de tipo BpProyInvFileEstudio
	 * @param listaBpProyInvFileEstudiolDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<BpProyInvFileEstudio> bpProyInvFileEstudioDTOToEntities(List<BpProyInvFileEstudioDTO> listaBpProyInvFileEstudiolDTO);

}
