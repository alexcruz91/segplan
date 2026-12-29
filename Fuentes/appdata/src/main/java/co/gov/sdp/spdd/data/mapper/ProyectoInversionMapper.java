package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ProyectoInversionDTO;
import co.gov.sdp.spdd.data.model.afs.ProyectoInversion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ProyectoInversion y ProyectoInversionDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface ProyectoInversionMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ProyectoInversion a un dto
     * @param proyectoInversion Objeto de tipo ProyectoInversion con la entidad que se desea mapear
     * @return un objeto de tipo ProyectoInversionDTO mapeado
     */
    @Mapping(source = "idProyectoInversion", target = "idProyectoInversion")
    @Mapping(source = "nombre", target = "nombre")
    ProyectoInversionDTO proyectoInversionEntityToDTO(ProyectoInversion proyectoInversion);

    /**
     * Metodo que permite Mapear un ProyectoInversionDTO a una entidad
     * @param proyectoInversionDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idProyectoInversion", target = "idProyectoInversion")
    @Mapping(source = "nombre", target = "nombre")
    ProyectoInversion proyectoInversionDTOToEntity(ProyectoInversionDTO proyectoInversionDTO);

    /**
     * Metodo que mapea una lista de entidades ProyectoInversion a una lista de DTO
     * @param ProyectosInversion lista que se desea mapear a un DTO
     * @return una lista de objetos ProyectoInversionDTO mapeados
     */
    List<ProyectoInversionDTO> proyectoInversionEntitiesToDTO(List<ProyectoInversion> ProyectosInversion);

    /**
     * Metodo que mapea una lista de ProyectoInversionDTO a entidades de tipo ProyectoInversion
     * @param proyectoInversionDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ProyectoInversion> proyectosInversionUsuarioDTOToEntities(List<ProyectoInversionDTO> proyectoInversionDTO);
}
