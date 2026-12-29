package co.gov.sdp.spdd.data.mapper;

import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpIndicador y PddMpIndicadorDTO
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Mapper
public interface PddMpIndicadorMapper {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PddMpIndicador target, PddMpIndicadorDTO source) {
		AppDataUtil appDataUtil = new AppDataUtil();
		if(source.getFechaCreacionPddMpIndicador() != null && !"".equals(source.getFechaCreacionPddMpIndicador()))
		{
			source.setFechaCreacionPddMpIndicador(appDataUtil.normalizarFechas(source.getFechaCreacionPddMpIndicador()));
			
		}
		if(source.getFechaCreacion() != null && !"".equals(source.getFechaCreacion()))
		{
			source.setFechaCreacion(appDataUtil.normalizarFechas(source.getFechaCreacion()));
			
		}
		
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMpIndicador target, PddMpIndicadorDTO source) {
		if(source.getIdLsAgregacionMpIndicador() == null)
		{
			target.setIdLsAgregacionMpIndicador(null);
		}
		if(source.getIdLsEstadoMPInd() == null && source.getIdLsEstado() != null && target.getIdLsEstado() != null){
			target.getIdLsEstado().setIdArgumento(source.getIdLsEstado());
		}
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PddMpIndicadorDTO target, PddMpIndicador source) {

		if (source.getEsPdd() == null || source.getEsPdd() == 0) {
			target.setStringEsPdd(NHSPDDConstantes.MAPPER_RESPUESTA_NO);
		} else {
			target.setStringEsPdd(NHSPDDConstantes.MAPPER_RESPUESTA_SI);

		}

		if (source.getEsFormulacion() == null || source.getEsFormulacion() == 0) {
			target.setStringEsFormulacion(NHSPDDConstantes.MAPPER_RESPUESTA_NO);
		} else {
			target.setStringEsFormulacion(NHSPDDConstantes.MAPPER_RESPUESTA_SI);

		}

		if (source.getIdIndicador().getFuenteExterna() == null || source.getIdIndicador().getFuenteExterna() == 0) {
			target.setFuenteExterna(NHSPDDConstantes.MAPPER_RESPUESTA_NO);

		} else {
			target.setFuenteExterna(NHSPDDConstantes.MAPPER_RESPUESTA_SI);

		}

		if (source.getIdIndicador().getLineaBase() == null || source.getIdIndicador().getLineaBase() == 0) {
			target.setLineaBase(NHSPDDConstantes.MAPPER_RESPUESTA_NO);

		} else {
			target.setLineaBase(NHSPDDConstantes.MAPPER_RESPUESTA_SI);

		}

	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMpIndicadorDTO target, PddMpIndicador source) {
		if (source.getIdIndicador().getPonderacion() != null) {
			target.setPondracionStringFiltro(appDataUtil.formateadorDecimales(new BigDecimal(source.getIdIndicador().getPonderacion())));
		}
		if (source.getPonderacionMpIndicador() != null) {
			target.setPonderacionMpIndicadorStringFiltro(appDataUtil.formateadorDecimales(new BigDecimal(source.getPonderacionMpIndicador())));
		}
		
		if(source.getIdIndicador().getMagnitud() != null)
		{
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getIdIndicador().getMagnitud()));
		}

	}

	/**
	 * Metodo que permite mapear la entidad PddMpIndicador a un dto
	 * @param pddMpIndicador Objeto de tipo PddMpIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo PddMpIndicadorDTO mapeado
	 */
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "esPdd", target = "esPdd")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "fechaCreacionPddMpIndicador", target = "fechaCreacionPddMpIndicador", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacionMpIndicador", target = "ponderacionMpIndicador")
	@Mapping(source = "idLsAgregacionMpIndicador.idArgumento", target = "idLsAgregacionMpIndicador")
	@Mapping(source = "idLsAgregacionMpIndicador.resultado", target = "stringLsAgregacionMpIndicaro")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idIndicador.ponderacion", target = "ponderacion")
	@Mapping(source = "idIndicador.nombre", target = "nombreIndicador")
	@Mapping(source = "idIndicador.magnitud", target = "magnitud")
	@Mapping(source = "idIndicador.magnitud", target = "magnitudString")
	@Mapping(source = "idIndicador.fuente", target = "fuente")
	@Mapping(source = "idIndicador.lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "idIndicador.magnitudLb", target = "magnitudLb")
	@Mapping(source = "idIndicador.magnitudLb", target = "magnitudLbString")
	@Mapping(source = "idIndicador.fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idIndicador.idLsAgregacion.resultado", target = "nombreAgregacion")
	@Mapping(source = "idIndicador.idLsEstado.resultado", target = "nombreEstado")
	@Mapping(source = "idIndicador.idLsAgregacion.idArgumento", target = "idLsAgregacion")
	@Mapping(source = "idIndicador.idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idIndicador.idArchivo.idArchivo", target = "idArchivo")
	@Mapping(source = "idIndicador.fuenteExterna", target = "longFuenteExterna")
	@Mapping(source = "idIndicador.lineaBase", target = "longLineaBase")
	@Mapping(source = "idIndicador.periodicidad", target = "periodicidad")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMetaProducto.idLsTipoAnualizacion.resultado", target = "stringTipoAnualizacionMetaProducto")
	@Mapping(source = "idMetaProducto.idLsTipoAnualizacion.idArgumento", target = "idArgumentoTipoAnualizacionMetaProducto")
	@Mapping(source = "idIndicador.origen", target = "origen")
	@Mapping(source = "idIndicador.urlHv", target = "urlHv")
	@Mapping(source = "idIndicador.nombreArchivo", target = "nombreArchivo")
	@Mapping(source = "idIndicador.codIndicador", target = "codIndicador")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstadoMPInd")
	@Mapping(source = "idLsEstado.resultado", target = "nombreEstadoMPInd")
	PddMpIndicadorDTO mpIndicadorEntityToDTO(PddMpIndicador pddMpIndicador);

	/**
	 * Metodo que permite Mapear un PddMpIndicadorDTO a una entidad
	 * @param pddMpIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "esPdd", target = "esPdd")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "fechaCreacionPddMpIndicador", target = "fechaCreacionPddMpIndicador", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacionMpIndicador", target = "ponderacionMpIndicador")
	@Mapping(source = "idLsAgregacionMpIndicador", target = "idLsAgregacionMpIndicador.idArgumento")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	@Mapping(source = "longFuenteExterna", target = "idIndicador.fuenteExterna")
	@Mapping(source = "longLineaBase", target = "idIndicador.lineaBase")
	@Mapping(source = "idLsEstado", target = "idIndicador.idLsEstado.idArgumento")
	@Mapping(source = "idLsEstadoMPInd", target = "idLsEstado.idArgumento")
	@Mapping(source = "origen", target = "idIndicador.origen")
	PddMpIndicador mpIndicadorDTOToEntity(PddMpIndicadorDTO pddMpIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMpIndicador a una lista de DTO
	 * @param listaMpIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMpIndicadorDTO mapeados
	 */
	List<PddMpIndicadorDTO> mpIndicadorEntitiesToDTO(List<PddMpIndicador> listaMpIndicador);

	/**
	 * Metodo que mapea una lista de PddMpIndicadorDTO a entidades de tipo PddMpIndicador
	 * @param listaMpIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMpIndicador> mpIndicadorDTOToEntities(List<PddMpIndicadorDTO> listaMpIndicadorDTO);

}
