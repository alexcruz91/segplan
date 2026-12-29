package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpAporteCiudadanoDTO;
import co.gov.sdp.spdd.data.model.bp.BpAporteCiudadano;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpAporteCiudadano y BpAporteCiudadanoDTO
 * @author Bryan Munoz
 * @version 1.0 20/04/20
 */
@Mapper
public interface BpAporteCiudadanoMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget BpAporteCiudadano target,BpAporteCiudadanoDTO source)
	{
		if(source.getIdNivelAtributoPdd() == null)
		{
			target.setIdNivelAtributoPdd(null);
		}
	}
	
	/**
     * Metodo que mapea una entidad a un dto
     * @param bpAporteCiudadano Objeto de tipo BpAporteCiudadano con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
    @Mapping(source = "idAporte", target = "idAporte")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "accion", target = "accion")
    @Mapping(source = "fuente", target = "fuente")
    @Mapping(source = "idArchivo.idArchivo", target = "idArchivo")
    @Mapping(source = "idArchivo.nombreArchivo", target = "stringArchivo")
    @Mapping(source = "idNivelAtributoPdd.idAtributo", target = "idNivelAtributoPdd")
    @Mapping(source = "idNivelAtributoPdd.denominacion", target = "stringNivelAtributoPdd")
    @Mapping(source = "idNivelAtributoPdd.idPddNivel.idPddNivel", target = "idPddNivel")
    @Mapping(source = "idNivelAtributoPdd.idPddNivel.descripcion", target = "stringPddNivel")
    @Mapping(source = "idNivelAtributoPdd.idPddNivel.codNivel", target = "numeroPddNivel")
    BpAporteCiudadanoDTO bpAporteCiudadanoEntityToDTO(BpAporteCiudadano bpAporteCiudadano);

    /**
     * Metodo que mapea un dto a una entidad
     * @param bpAporteCiudadanoDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
    @Mapping(source = "idAporte", target = "idAporte")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "accion", target = "accion")
    @Mapping(source = "fuente", target = "fuente")
    @Mapping(source = "idArchivo", target = "idArchivo.idArchivo")
    @Mapping(source = "idNivelAtributoPdd", target = "idNivelAtributoPdd.idAtributo")
    BpAporteCiudadano bpAporteCiudadanoDTOToEntity(BpAporteCiudadanoDTO bpAporteCiudadanoDTO);

    /**
     * Metodo que mapea una lista de entidades a una lista de DTO
     * @param bpAportesCiudadano lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpAporteCiudadanoDTO> bpAportesCiudadanoEntitiesToDTO(List<BpAporteCiudadano> bpAportesCiudadano);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param bpAportesCiudadanoDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpAporteCiudadano> bpAportesCiudadanoDTOToEntities(List<BpAporteCiudadanoDTO> bpAportesCiudadanoDTO);
}
