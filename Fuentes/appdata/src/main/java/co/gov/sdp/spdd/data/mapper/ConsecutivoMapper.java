package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.spdd.data.model.afs.Consecutivo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Consecutivo y ConsecutivoDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface ConsecutivoMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget Consecutivo target,ConsecutivoDTO source)
	{
		if (source.getCodigoEntidad() == null)
			target.setCodigoEntidad(null);	
		if(source.getIdPlanDesarrollo()==null) {
			target.setIdPlanDesarrollo(null);
		}
	}

    /**
     * Metodo que permite mapear la entidad Consecutivo a un dto
     * @param consecutivo Objeto de tipo Consecutivo con la entidad que se desea mapear
     * @return un objeto de tipo ConsecutivoDTO mapeado
     */
    @Mapping(source = "idConsecutivo", target = "idConsecutivo")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "secuencia", target = "secuencia")
    @Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
    @Mapping(source = "idPlanDesarrollo.nombrePlan", target = "stringPlanDesarrollo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    ConsecutivoDTO consecutivoEntityToDTO(Consecutivo consecutivo);

    /**
     * Metodo que permite Mapear un ConsecutivoDTO a una entidad
     * @param consecutivoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idConsecutivo", target = "idConsecutivo")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "secuencia", target = "secuencia")
    @Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
    Consecutivo consecutivoDTOTOEntity(ConsecutivoDTO consecutivoDTO);

    /**
     * Metodo que mapea una lista de entidades Consecutivo a una lista de DTO
     * @param consecutivos lista que se desea mapear a un DTO
     * @return una lista de objetos ConsecutivoDTO mapeados
     */
    List<ConsecutivoDTO> consecutivoEntitiesToDTO(List<Consecutivo> consecutivos);

    /**
     * Metodo que mapea una lista de ConsecutivoDTO a entidades de tipo Consecutivo
     * @param consecutivosDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<Consecutivo> consecutivoDTOToEntities(List<ConsecutivoDTO> consecutivosDTO);
}
