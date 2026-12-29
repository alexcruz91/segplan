package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorEntidad;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpIndicadorEntidad y PddMpIndicadorEntidadDTO
 * @author Bryan Munoz
 * @version 1.0 12/05/20
 */
@Mapper
public interface PddMpIndicadorEntidadMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMpIndicadorEntidadDTO target, PddMpIndicadorEntidad source) {
		if (source.getPonderacion() != null) {
			target.setPondracionStringFiltro(source.getPonderacion().toString().replace('.', ','));
		}
		
		if (source.getMagnitud() != null)
		{
			target.setMagnitudString(source.getMagnitud().toString().replace('.', ','));
		}

	}

	/**
	 * Metodo que permite mapear la entidad PddMpIndicadorEntidad a un dto
	 * @param pddMpIndicadorEntidad Objeto de tipo PddMpIndicadorEntidad con la entidad que se desea mapear
	 * @return un objeto de tipo PddMpIndicadorEntidadDTO mapeado
	 */
	@Mapping(source = "idMpIndEntidad", target = "idMpIndEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "magnitud", target = "magnitudString")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idLsTipoAnualizacion.idArgumento", target = "idLsTipoAnualizacion")
	@Mapping(source = "idLsTipoAnualizacion.resultado", target = "nombreTipoAnualizacion")
	@Mapping(source = "idMetaProdInd.idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idMetaProdInd.idLsAgregacionMpIndicador.idArgumento", target = "idLsAgregacion")
	@Mapping(source = "idMetaProdInd.idIndicador.nombre", target = "nombreIndicador")
	@Mapping(source = "idMetaProdInd.idIndicador.idLsAgregacion.resultado", target = "tipoAgregacion")
	@Mapping(source = "idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idAtributo", target = "idProyectoEstrategico")
	@Mapping(source = "idMetaProdInd.idMetaProducto.idPddMrPdl.idProyEstrategicoLocal.idAtributo", target = "idProyectoEstrategicoLocal")
	@Mapping(source = "idMetaProdInd.idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	public PddMpIndicadorEntidadDTO indicadorEntidadEntityToDTO(PddMpIndicadorEntidad pddMpIndicadorEntidad);

	/**
	 * Metodo que permite Mapear un PddMpIndicadorEntidadDTO a una entidad
	 * @param pddMpIndicadorEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpIndEntidad", target = "idMpIndEntidad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion.idArgumento")
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd.idMetaProdInd")
	@Mapping(source = "idPlanDesarrollo", target = "idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo")
	public PddMpIndicadorEntidad indicadorEntidadDTOToEntity(PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMpIndicadorEntidad a una lista de DTO
	 * @param listaIndicadoresEntidades lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMpIndicadorEntidadDTO mapeados
	 */
	public List<PddMpIndicadorEntidadDTO> indicadorEntidadEntitiesToDTO(List<PddMpIndicadorEntidad> listaIndicadoresEntidades);

	/**
	 * Metodo que mapea una lista de PddMpIndicadorEntidadDTO a entidades de tipo PddMpIndicadorEntidad
	 * @param listaIndicadoresDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	public List<PddMpIndicadorEntidad> indicadorEntidadDTOToEntities(List<PddMpIndicadorEntidadDTO> listaIndicadoresDTO);
}
