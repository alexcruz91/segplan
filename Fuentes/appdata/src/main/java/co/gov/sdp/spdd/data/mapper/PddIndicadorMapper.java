package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;

import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddIndicador y PddIndicadorDTO
 * @author Juan David
 * @version 1.0 20/03/20
 */
@Mapper
public interface PddIndicadorMapper {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddIndicador target, PddIndicadorDTO source) {
		if (source.getIdLsEstado() == null) {
			target.setIdLsEstado(null);
		}
		if (source.getIdArchivo() == null) {
			target.setIdArchivo(null);
		}
		if (source.getIdLsAgregacion() == null) {
			target.setIdLsAgregacion(null);
		}
		if (source.getIdPlanDesarrollo() == null) {
			target.setIdPlanDesarrollo(null);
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
	default void beforeMapping(@MappingTarget PddIndicador target, PddIndicadorDTO source) {

		AppDataUtil appDataUtil = new AppDataUtil();
		if (source.getFechaCreacion() != null && source.getFechaCreacion() != "") {
			source.setFechaCreacion(appDataUtil.normalizarFechas(source.getFechaCreacion()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddIndicador a un dto
	 * @param pddIndicador Objeto de tipo PddIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo PddIndicadorDTO mapeado
	 */
	@Mapping(source = "idIndicador", target = "idIndicador")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "fuente", target = "fuente")
	@Mapping(source = "yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "informacionSoporte", target = "informacionSoporte")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "magnitudLb", target = "magnitudLb")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "periodicidad", target = "periodicidad")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idLsEstado.resultado", target = "stringEstado")
	@Mapping(source = "fuenteExterna", target = "fuenteExterna")
	@Mapping(source = "idArchivo.idArchivo", target = "idArchivo")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idLsAgregacion.idArgumento", target = "idLsAgregacion")
	@Mapping(source = "idLsAgregacion.resultado", target = "nombreAgregacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "codPolitica", target = "codPolitica")
	@Mapping(source = "politica", target = "politica")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "stringPlanDesarrollo")
	@Mapping(source = "origen", target = "origen")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "unidadMedida", target = "unidadMedida")
	@Mapping(source = "urlHv", target = "urlHv")
	@Mapping(source = "codObjetivo", target = "codObjetivo")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "codObEsp", target = "codObEsp")
	@Mapping(source = "especifico", target = "especifico")
	@Mapping(source = "codEstrategia", target = "codEstrategia")
	@Mapping(source = "estrategia", target = "estrategia")
	@Mapping(source = "codMeta", target = "codMeta")
	@Mapping(source = "nombreMeta", target = "nombreMeta")
	@Mapping(source = "codIndicador", target = "codIndicador")
	@Mapping(source = "codDescripInd", target = "codDescripInd")
	@Mapping(source = "metaIntermedia", target = "metaIntermedia")
	@Mapping(source = "anioMetaInt", target = "anioMetaInt")
	@Mapping(source = "metaProyectada", target = "metaProyectada")
	@Mapping(source = "anioMetaProyectada", target = "anioMetaProyectada")
	@Mapping(source = "indicadorTrazador", target = "indicadorTrazador")
	@Mapping(source = "sector", target = "sector")
	@Mapping(source = "entResponsable", target = "entResponsable")
	@Mapping(source = "entAcompaniante", target = "entAcompaniante")
	@Mapping(source = "areaTematica", target = "areaTematica")
	@Mapping(source = "nombreArchivo", target = "nombreArchivo")
	PddIndicadorDTO pddIndicadorEntityToDTO(PddIndicador pddIndicador);

	/**
	 * Metodo que permite Mapear un PddIndicadorDTO a una entidad
	 * @param pddIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idIndicador", target = "idIndicador")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "fuente", target = "fuente")
	@Mapping(source = "yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "informacionSoporte", target = "informacionSoporte")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "magnitudLb", target = "magnitudLb")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "periodicidad", target = "periodicidad")
	@Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
	@Mapping(source = "fuenteExterna", target = "fuenteExterna")
	@Mapping(source = "idArchivo", target = "idArchivo.idArchivo")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "idLsAgregacion", target = "idLsAgregacion.idArgumento")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "codPolitica", target = "codPolitica")
	@Mapping(source = "politica", target = "politica")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "origen", target = "origen")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "unidadMedida", target = "unidadMedida")
	@Mapping(source = "urlHv", target = "urlHv")
	@Mapping(source = "codObjetivo", target = "codObjetivo")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "codObEsp", target = "codObEsp")
	@Mapping(source = "especifico", target = "especifico")
	@Mapping(source = "codEstrategia", target = "codEstrategia")
	@Mapping(source = "estrategia", target = "estrategia")
	@Mapping(source = "codMeta", target = "codMeta")
	@Mapping(source = "nombreMeta", target = "nombreMeta")
	@Mapping(source = "codIndicador", target = "codIndicador")
	@Mapping(source = "codDescripInd", target = "codDescripInd")
	@Mapping(source = "metaIntermedia", target = "metaIntermedia")
	@Mapping(source = "anioMetaInt", target = "anioMetaInt")
	@Mapping(source = "metaProyectada", target = "metaProyectada")
	@Mapping(source = "anioMetaProyectada", target = "anioMetaProyectada")
	@Mapping(source = "indicadorTrazador", target = "indicadorTrazador")
	@Mapping(source = "sector", target = "sector")
	@Mapping(source = "entResponsable", target = "entResponsable")
	@Mapping(source = "entAcompaniante", target = "entAcompaniante")
	@Mapping(source = "areaTematica", target = "areaTematica")
	@Mapping(source = "nombreArchivo", target = "nombreArchivo")
	PddIndicador pddIndicadorDTOToEntity(PddIndicadorDTO pddIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades PddIndicador a una lista de DTO
	 * @param listaIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos PddIndicadorDTO mapeados
	 */
	List<PddIndicadorDTO> pddIndicadorEntitiesToDTO(List<PddIndicador> listaIndicador);

	/**
	 * Metodo que mapea una lista de PddIndicadorDTO a entidades de tipo PddIndicador
	 * @param listaIndicador lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddIndicador> pddIndicadorDTOToEntities(List<PddIndicadorDTO> listaIndicador);

}
