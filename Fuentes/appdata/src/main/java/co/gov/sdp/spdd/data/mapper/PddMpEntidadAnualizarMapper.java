package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAporte;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadAnualizar;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpAnualizar y PddMpAnualizarDTO
 * @author eleal@sumset.com
 * @version 1.0 24/06/20
 */
@Mapper
public interface PddMpEntidadAnualizarMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMpEntidadAnualizarDTO target, PddMpEntidadAnualizar source) {
		
		if (source.getMagnitud() != null)
		{
			target.setStringMagnitud(source.getMagnitud().toString().replace('.', ','));
		}
		
		if (source.getValor() != null)
		{
			target.setStringValor(source.getValor().toString().replace('.', ','));
		}
	}
	
	/**
     * Metodo que permite mapear la entidad PddMpEntidadAnualizar a un dto
     * @param pddMpEntidadAnualizar Objeto de tipo PddMpEntidadAnualizar con la entidad que se desea mapear
     * @return un objeto de tipo PddMpEntidadAnualizarDTO mapeado
     */
    @Mapping(source = "idMpEntAnualiza", target = "idMpEntAnualiza")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "valor", target = "valor")
    @Mapping(source = "idMpEntidad.idMpEntidad", target = "idMpEntidad")
    PddMpEntidadAnualizarDTO pddMpEntidadAnualizarEntityToDTO(PddMpEntidadAnualizar pddMpEntidadAnualizar);

    /**
     * Metodo que permite Mapear un PddMpEntidadAnualizarDTO a una entidad
     * @param pddMpEntidadAnualizarDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idMpEntAnualiza", target = "idMpEntAnualiza")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "valor", target = "valor")
    @Mapping(source = "idMpEntidad", target = "idMpEntidad.idMpEntidad")
    PddMpEntidadAnualizar pddMpEntidadAnualizarDTOToEntity(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO);

    /**
     * Metodo que mapea una lista de entidades PddMpEntidadAnualizar a una lista de DTO
     * @param listaPddMpEntidadAnualizar lista que se desea mapear a un DTO
     * @return una lista de objetos PddMpEntidadAnualizarDTO mapeados
     */
    List<PddMpEntidadAnualizarDTO> pddMpEntidadAnualizarEntitiesToDTO(List<PddMpEntidadAnualizar> listaPddMpEntidadAnualizar);

    /**
     * Metodo que mapea una lista de PddMpEntidadAnualizarDTO a entidades de tipo PddMpEntidadAnualizar
     * @param listaPddMpEntidadAnualizarDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddMpEntidadAnualizar> pddMpEntidadAnualizarDTOToEntities(List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO);
	
}
