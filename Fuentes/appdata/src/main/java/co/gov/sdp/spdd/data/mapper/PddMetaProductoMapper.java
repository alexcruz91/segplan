package co.gov.sdp.spdd.data.mapper;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMetaProducto y PddMetaProductoDTO
 * @author Bryan Munoz
 * @version 1.0 28/04/20
 */
@Mapper
public interface PddMetaProductoMapper {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMetaProducto target, PddMetaProductoDTO source) {
		if (source.getIdLsEstado() == null) {
			target.setIdLsEstado(null);
		}

		if (source.getIdPddMrPdl() == null) {
			target.setIdPddMrPdl(null);
		}

	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PddMetaProductoDTO target, PddMetaProducto source) {
		if (source.getEsFormulacion() != null && source.getEsFormulacion() == 0) {
			target.setStringFormulacion("No");
		} else {
			target.setStringFormulacion("Si");
		}

		if (source.getEsPdd() != null && source.getEsPdd() == 0) {
			target.setStringEsPdd("No");
		} else {
			target.setStringEsPdd("Si");
		}
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMetaProductoDTO target, PddMetaProducto source) {
		if(source.getPonderacion() != null) {
			target.setPondracionStringFiltro(appDataUtil.formateadorDecimales(new BigDecimal(source.getPonderacion())));
		}
		
		if(source.getMagnitud() != null) {
			target.setMagnitusString(appDataUtil.formateadorDecimales(source.getMagnitud()));
			
			target.setMagnitud(appDataUtil.formateadorDecimalesToBigDecimal(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddMetaProducto a un dto
	 * @param pddMetaProducto Objeto de tipo PddMetaProducto con la entidad que se desea mapear
	 * @return un objeto de tipo PddMetaProductoDTO mapeado
	 */
	@Mapping(source = "idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "magnitud", target = "magnitusString")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "metaPdd", target = "metaPdd")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "bloqueaPpi", target = "bloqueaPpi")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsVerbo.idArgumento", target = "idLsVerbo")
	@Mapping(source = "idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
	@Mapping(source = "idLsTipoAnualizacion.idArgumento", target = "idLsTipoAnualizacion")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idMetaResultado.idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idLsVerbo.resultado", target = "nombreVerbo")
	@Mapping(source = "idLsUnidadMedida.resultado", target = "nombreUnidadMedida")
	@Mapping(source = "idLsEstado.resultado", target = "nombreEstado")
	@Mapping(source = "idLsTipoAnualizacion.resultado", target = "nombreIdTipoAnualizacion")
	@Mapping(source = "idMetaResultado.idIndicador.nombre", target = "nombreMetaResultado")
	@Mapping(source = "idLsTipoAnualizacion.argumento", target = "argumentoTipoAnualizacion")
	@Mapping(source = "activa", target = "activa")
	@Mapping(source = "esPdl", target = "esPdl")
	@Mapping(source = "idPddMrPdl.idPddMrPdl", target = "idPddMrPdl")
	@Mapping(source = "idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "esPdd", target = "esPdd")
	PddMetaProductoDTO metaProductoEntityToDTO(PddMetaProducto pddMetaProducto);

	/**
	 * Metodo que permite Mapear un PddMetaProductoDTO a una entidad
	 * @param pddMetaProductoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "metaPdd", target = "metaPdd")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "bloqueaPpi", target = "bloqueaPpi")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo.idArgumento")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida.idArgumento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion.idArgumento")
	@Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
	@Mapping(source = "idMetaResultado", target = "idMetaResultado.idMetaResultado")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "argumentoTipoAnualizacion", target = "idLsTipoAnualizacion.argumento")
	@Mapping(source = "activa", target = "activa")
	@Mapping(source = "esPdl", target = "esPdl")
	@Mapping(source = "idPddMrPdl", target = "idPddMrPdl.idPddMrPdl")
	@Mapping(source = "esPdd", target = "esPdd")
	PddMetaProducto metaProductoDTOToEntity(PddMetaProductoDTO pddMetaProductoDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMetaProducto a una lista de DTO
	 * @param listaMetaProducto lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMetaProductoDTO mapeados
	 */
	List<PddMetaProductoDTO> metaEntitiesToDTO(List<PddMetaProducto> listaMetaProducto);

	/**
	 * Metodo que mapea una lista de PddMetaProductoDTO a entidades de tipo PddMetaProducto
	 * @param listaMetaProductoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMetaProducto> metaDTOToEntities(List<PddMetaProductoDTO> listaMetaProductoDTO);

}
