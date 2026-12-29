package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMetaResultado y PddMetaResultadoDTO
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Mapper(uses = { ArgumentoListaSimpleMapper.class, PddIndicadorMapper.class })
public interface PddMetaResultadoMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMetaResultado target, PddMetaResultadoDTO source) {
		if (source.getIdLsEstado() == null)
			target.setIdLsEstado(null);
		if (source.getIdIndicador() == null)
			target.setIdIndicador(null);
		if (source.getIdProyEstrategico() == null)
			target.setIdProyEstrategico(null);
		if (source.getIdProbInd() == null)
			target.setIdProbInd(null);
		if (source.getIdProyEstrategicoLocal() == null)
			target.setIdProyEstrategicoLocal(null);
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PddMetaResultadoDTO target, PddMetaResultado source) {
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
	default void afterMapping(@MappingTarget PddMetaResultadoDTO target, PddMetaResultado source) {
		if (source.getPonderacion() != null) {
			target.setPondracionStringFiltro(appDataUtil.formateadorDecimales(new BigDecimal(source.getPonderacion())));
		}
		
		if (source.getMagnitud() != null)
		{
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddMetaResultado a un dto
	 * @param pddMetaResultado Objeto de tipo PddMetaResultado con la entidad que se desea mapear
	 * @return un objeto de tipo PddMetaResultadoDTO mapeado
	 */
	@Mapping(source = "idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "magnitud", target = "magnitudString")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsVerbo.idArgumento", target = "idLsVerbo")
	@Mapping(source = "idLsVerbo.resultado", target = "nombreVerbo")
	@Mapping(source = "idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
	@Mapping(source = "idLsUnidadMedida.resultado", target = "nombreUnidadMedida")
	@Mapping(source = "idLsTipoAnualizacion.idArgumento", target = "idLsTipoAnualizacion")
	@Mapping(source = "idLsTipoAnualizacion.resultado", target = "nombreTipoAnulacion")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idLsEstado.resultado", target = "nombreEstedo")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idIndicador.nombre", target = "nombreIndicador")
	@Mapping(source = "idIndicador.tipo", target = "tipoIndicador")
	@Mapping(source = "idProyEstrategico.idAtributo", target = "idProyEstrategico")
	@Mapping(source = "idProyEstrategico.denominacion", target = "nombreProyEstrategico")
	@Mapping(source = "idProyEstrategico.numero", target = "numeroProyEstrategico")
	@Mapping(source = "idProbInd.idProbInd", target = "idProbInd")
	@Mapping(source = "idProbInd.idIndicador.idIndicador", target = "idIndicadorProb")
	@Mapping(source = "idProbInd.idIndicador.nombre", target = "nombreIndicadorProb")
	@Mapping(source = "idProbInd.idIndicador.lineaBaseDesc", target = "lineaBasedescIndPrb")
	@Mapping(source = "idProbInd.idProblematica.idProblematica", target = "idProblematica")
	@Mapping(source = "idProbInd.idProblematica.problematica", target = "nombreProblematica")
	@Mapping(source = "idProyEstrategicoLocal.idAtributo", target = "idProyEstrategicoLocal")
	@Mapping(source = "idProyEstrategicoLocal.denominacion", target = "nombreProyEstrategicoLocal")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idIndicador.lineaBaseDesc", target = "desIndicadorLineaBaseMetaResultado")
	@Mapping(source = "idProbInd.idIndicador.magnitudLb", target = "lineaBaseProbInd")
	@Mapping(source = "idIndicador.magnitud", target = "magnitudProbIndicador")
	@Mapping(source = "idIndicador.urlHv", target = "urlHVindicador")
	@Mapping(source = "idIndicador.magnitudLb", target = "magnitudLbIndicador")
	@Mapping(source = "esPdd", target = "esPdd")
	@Mapping(source = "consecutivoPDL", target = "consecutivoPDL")
	@Mapping(source = "idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PddMetaResultadoDTO pddMetaResultadoEntityToDTO(PddMetaResultado pddMetaResultado);

	/**
	 * Metodo que permite Mapear un PddMetaResultadoDTO a una entidad
	 * @param pddMetaResultadoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo.idArgumento")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida.idArgumento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion.idArgumento")
	@Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idProyEstrategico", target = "idProyEstrategico.idAtributo")
	@Mapping(source = "idProbInd", target = "idProbInd.idProbInd")
	@Mapping(source = "idProyEstrategicoLocal", target = "idProyEstrategicoLocal.idAtributo")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "lineaBaseProbInd", target = "idProbInd.idIndicador.magnitudLb")
	@Mapping(source = "esPdd", target = "esPdd")
	@Mapping(source = "consecutivoPDL", target = "consecutivoPDL")
	PddMetaResultado pddMetaResultadoDTOToEntity(PddMetaResultadoDTO pddMetaResultadoDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMetaResultado a una lista de DTO
	 * @param pddMetaResultado lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMetaResultadoDTO mapeados
	 */
	List<PddMetaResultadoDTO> pddMetaResultadoEntitiesToDTO(List<PddMetaResultado> pddMetaResultado);

	/**
	 * Metodo que mapea una lista de PddMetaResultadoDTO a entidades de tipo PddMetaResultado
	 * @param pddMetaResultadoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMetaResultado> pddMetaResultadoDTOToEntities(List<PddMetaResultadoDTO> pddMetaResultadoDTO);

}
