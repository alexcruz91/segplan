package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.bp.BpUbicacionHisDTO;
import co.gov.sdp.spdd.data.model.bp.BpUbicacionHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpUbicacionHis y BpUbicacionHisDTO
 * @author Freddy Sabogal
 * @version 1.0 06/12/21
 */
@Mapper
public interface BpUbicacionHisMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad BpUbicacionHis a un dto
     * @param bpUbicacionHis Objeto de tipo BpUbicacionHis con la entidad que se desea mapear
     * @return un objeto de tipo BpUbicacionHisDTO mapeado
     */
    @Mapping(source = "idUbiHis", target = "idUbiHis")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "nivelGeografico", target = "nivelGeografico")
    @Mapping(source = "nombre", target = "nombre")
    BpUbicacionHisDTO bpUbicacionHisEntityToDTO(BpUbicacionHis bpUbicacionHis);

    /**
     * Metodo que permite Mapear un BpUbicacionHisDTO a una entidad
     * @param bpUbicacionHisDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idUbiHis", target = "idUbiHis")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "nivelGeografico", target = "nivelGeografico")
    @Mapping(source = "nombre", target = "nombre")
    BpUbicacionHis bpUbicacionHisDTOToEntity(BpUbicacionHisDTO bpUbicacionHisDTO);

    /**
     * Metodo que mapea una lista de entidades BpUbicacionHis a una lista de DTO
     * @param listaBpUbicacionHis lista que se desea mapear a un DTO
     * @return una lista de objetos BpUbicacionHisDTO mapeados
     */
    List<BpUbicacionHisDTO> bpUbicacionHisEntitiesToDTO(List<BpUbicacionHis> listaBpUbicacionHis);

    /**
     * Metodo que mapea una lista de BpUbicacionHisDTO a entidades de tipo BpUbicacionHis
     * @param listaBpUbicacionHisDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpUbicacionHis> bpUbicacionHisDTOToEntities(List<BpUbicacionHisDTO> listaBpUbicacionHisDTO);

}
