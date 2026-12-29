package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileRespDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileResp;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFileResp y BpProyInvFileRespDTO
 * @author eleal@sumset.com
 * @version 1.0 21/07/20
 */
@Mapper
public interface BpProyInvFileRespMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad BpProyInvFileResp a un dto
	 * @param bpProyInvFileResp Objeto de tipo BpProyInvFileResp con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFileRespDTO mapeado
	 */
	@Mapping(source = "idViabResp",target = "idViabResp")
	@Mapping(source = "consecutivo",target = "consecutivo")
	@Mapping(source = "nombre",target = "nombre")
	@Mapping(source = "realizado",target = "realizado")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idArchUcm",target = "idArchUcm")
	@Mapping(source = "idProyInversion.idProyInversion",target = "idProyInversion")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "version",target = "version")
	@Mapping(source = "nombreArchivo",target = "nombreArchivo")
	@Mapping(source = "estadoCertificador",target = "estadoCertificador")
	BpProyInvFileRespDTO bpProyInvFileRespEntityToDTO(BpProyInvFileResp bpProyInvFileResp);
	
	/**
	 * Metodo que permite Mapear un BpProyInvFileRespDTO a una entidad
	 * @param bpProyInvFileRespDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idViabResp",target = "idViabResp")
	@Mapping(source = "consecutivo",target = "consecutivo")
	@Mapping(source = "nombre",target = "nombre")
	@Mapping(source = "realizado",target = "realizado")
	@Mapping(source = "fecha",target = "fecha" ,dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idArchUcm",target = "idArchUcm")
	@Mapping(source = "idProyInversion",target = "idProyInversion.idProyInversion")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "version",target = "version")
	@Mapping(source = "nombreArchivo",target = "nombreArchivo")
	@Mapping(source = "estadoCertificador",target = "estadoCertificador")
	BpProyInvFileResp bpProyInvFileRespDTOToEntity(BpProyInvFileRespDTO bpProyInvFileRespDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvFileResp a una lista de DTO
	 * @param listaBpProyInvFileResp lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvFileRespDTO mapeados
	 */
	List<BpProyInvFileRespDTO> bpProyInvFileRespEntitiesToDTO(List<BpProyInvFileResp> listaBpProyInvFileResp);
	
	/**
	 * Metodo que mapea una lista de BpProyInvFileRespDTO a entidades de tipo BpProyInvFileResp
	 * @param listaBpProyInvFileRespDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<BpProyInvFileResp> bpProyInvFileRespDTOToEntities(List<BpProyInvFileRespDTO> listaBpProyInvFileRespDTO);

}
