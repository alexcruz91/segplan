package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpAporteCiudadanoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
import co.gov.sdp.spdd.data.model.bp.BpAporteCiudadano;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAporte;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvAporte y BpBpProyInvAporteDTO
 * @author Bryan Munoz
 * @version 1.0 20/04/20
 */
@Mapper
public interface BpProyInvAporteMapper extends Serializable {
	
	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvAporte Objeto de tipo BpProyInvAporte con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
    @Mapping(source = "idProyAporte", target = "idProyAporte")
    @Mapping(source = "idAporte.idAporte", target = "idAporte")
    @Mapping(source = "idAporte.idArchivo.idArchivo", target = "idArchivoAporte")
    @Mapping(source = "idAporte.accion", target = "stringAporte")
    @Mapping(source = "idAporte.consecutivo", target = "consecutivoAporte")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
    BpProyInvAporteDTO bpProyInvAporteEntityToDTO(BpProyInvAporte bpProyInvAporte);

    /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvAporteDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
    @Mapping(source = "idProyAporte", target = "idProyAporte")
    @Mapping(source = "idAporte", target = "idAporte.idAporte")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    BpProyInvAporte bpProyInvAporteDTOToEntity(BpProyInvAporteDTO bpProyInvAporteDTO);

    /**
     *  Metodo que mapea una lista de entidades a una lista de DTO
     * @param bpProyInvAportes lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpProyInvAporteDTO> bpProyInvAportesEntitiesToDTO(List<BpProyInvAporte> bpProyInvAportes);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param bpProyInvAportesDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyInvAporte> bpProyInvAporteDTOToEntities(List<BpProyInvAporteDTO> bpProyInvAportesDTO);


}
