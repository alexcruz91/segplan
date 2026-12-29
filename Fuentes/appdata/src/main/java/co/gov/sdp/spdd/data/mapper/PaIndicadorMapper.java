package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndicador y PaIndicadorDTO
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/20
 */
@Mapper
public interface PaIndicadorMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaIndicador target, PaIndicadorDTO source) {
		if (source.getIdLsTipoAnualiza() == null)
			target.setIdLsTipoAnualiza(null);
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void BeforeMapping(@MappingTarget PaIndicadorDTO target, PaIndicador source) {
		
		if (source.getMagnitud() != null)
		{
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaIndicador a un dto
	 * @param paIndicador Objeto de tipo PaIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndicadorDTO mapeado
	 */
	@Mapping(source = "idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "idMpIndEntidad.idMpIndEntidad", target = "idMpIndEntidad")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsEstadoPa.idArgumento", target = "idLsEstadoPa")
	@Mapping(source = "idLsTipoAnualiza.idArgumento", target = "idLsTipoAnualiza")
	@Mapping(source = "idLsEstadoPa.resultado", target = "resultadoLsEstadoPa")
	@Mapping(source = "idLsTipoAnualiza.resultado", target = "resultadoLsTipoAnualiza")
	@Mapping(source = "fechaLB", target = "fechaLB", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "yearLB", target = "yearLB")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.idIndicador", target = "idIndicador")
	//@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.codIndicador", target = "codIndicador")
    @Mapping(source = "idMpIndEntidad.idMetaProdInd.idLsAgregacionMpIndicador.resultado", target = "stringLsTipoAgregacionMpIndicador")
    @Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.nombre", target = "nombreIndicador")
    @Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.descripcion", target = "descripcionIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.lineaBase", target = "lineaBaseIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.lineaBaseDesc", target = "descripcionLineaBaseIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.magnitudLb", target = "magnitudLbIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "fechaModificada", target = "fechaModificada")
	@Mapping(source = "observaciones", target = "observaciones")
	//@Mapping(source = "idMpIndEntidad.idMetaProdInd.fechaCreacionPddMpIndicador", target = "fechaCreacionMpIndicador")
	PaIndicadorDTO paIndicadorEntityToDTO(PaIndicador paIndicador);

	/**
	 * Metodo que permite Mapear un PaIndicadorDTO a una entidad
	 * @param paIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "idMpIndEntidad", target = "idMpIndEntidad.idMpIndEntidad")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsEstadoPa", target = "idLsEstadoPa.idArgumento")
	@Mapping(source = "idLsTipoAnualiza", target = "idLsTipoAnualiza.idArgumento")
	@Mapping(source = "fechaLB", target = "fechaLB", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "yearLB", target = "yearLB")
	@Mapping(source = "fechaModificada", target = "fechaModificada")
	@Mapping(source = "observaciones", target = "observaciones")
	PaIndicador paIndicadorDTOToEntity(PaIndicadorDTO paIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndicador a una lista de DTO
	 * @param listaPaIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndicadorDTO mapeados
	 */
	List<PaIndicadorDTO> paIndicadorEntitiesToDTO(List<PaIndicador> listaPaIndicador);

	/**
	 * Metodo que mapea una lista de PaIndicadorDTO a entidades de tipo PaIndicador
	 * @param listaPaIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndicador> paIndicadorDTOToEntities(List<PaIndicadorDTO> listaPaIndicadorDTO);

}
