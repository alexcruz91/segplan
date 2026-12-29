package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueMappingStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;

import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddPrbValoracion y PddPrbValoracionDTO
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class,PddCompetenciaAsociadaMapper.class,PddProblematicaMapper.class})
public interface PddPrbValoracionMapper {
	
	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PddPrbValoracionDTO target,PddPrbValoracion source) {
		if (source.getMomento() == 1) 
			target.setStringMomento(NHSPDDConstantes.MOMENTO_STRING_ANTES);
		else if (source.getMomento() == 2)  
			target.setStringMomento(NHSPDDConstantes.MOMENTO_STRING_DURANTE);
		else
			target.setStringMomento(NHSPDDConstantes.MOMENTO_STRING_DESPUES);
	}

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget PddPrbValoracion target,PddPrbValoracionDTO source)
	{
		if (source.getIdCompetenciaAsociada1() == null)
			target.setIdLsCompetencia1(null);
		if (source.getIdCompetenciaAsociada2() == null)
			target.setIdLsCompetencia2(null);
		if (source.getIdProblematica() == null)
			target.setIdProblematica(null);
		
	}
	
	/**
     * Metodo que permite mapear la entidad PddPrbValoracion a un dto
     * @param pddPrbValoracion Objeto de tipo PddPrbValoracion con la entidad que se desea mapear
     * @return un objeto de tipo PddPrbValoracionDTO mapeado
     */
    @Mapping(source = "idValoracion", target = "idValoracion")
    @Mapping(source = "gravedad", target = "gravedad")
    @Mapping(source = "duracion", target = "duracion")
    @Mapping(source = "impacto", target = "impacto")
    @Mapping(source = "debilidad", target = "debilidad")
    @Mapping(source = "balanceInicial", target = "balanceInicial")
    @Mapping(source = "observaciones", target = "observaciones")
    @Mapping(source = "momento", target = "momento")
    @Mapping(source = "idLsSector.idArgumento", target = "idLsSector")
    @Mapping(source = "idLsSector.resultado", target = "nombreSector")
    @Mapping(source = "idLsDimension.idArgumento", target = "idLsDimension")
    @Mapping(source = "idLsDimension.resultado", target = "nombreDimension")
    @Mapping(source = "idLsCompetencia1.idCompetencia", target = "idCompetenciaAsociada1")
    @Mapping(source = "idLsCompetencia1.idLsCompetencia.idArgumento", target = "idLsCompetencia1")
    @Mapping(source = "idLsCompetencia1.idLsCompetencia.resultado", target = "nombreCompetencia1")
    @Mapping(source = "idLsCompetencia2.idCompetencia", target = "idCompetenciaAsociada2")
    @Mapping(source = "idLsCompetencia2.idLsCompetencia.idArgumento", target = "idLsCompetencia2")
    @Mapping(source = "idLsCompetencia2.idLsCompetencia.resultado", target = "nombreCompetencia2")
    @Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
    @Mapping(source = "idProblematica.problematica", target = "nombreProblematica")
    @Mapping(source = "agrava", target = "agrava")

    @Mapping(source = "contrarresta", target = "contrarresta")
  
    @Mapping(target = "stringMomento", ignore = true)
    PddPrbValoracionDTO pddPrbValoracionEntityToDTO(PddPrbValoracion pddPrbValoracion);

    /**
     * Metodo que permite Mapear un PddPrbValoracionDTO a una entidad
     * @param pddPrbValoracionDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idValoracion", target = "idValoracion")
    @Mapping(source = "gravedad", target = "gravedad")
    @Mapping(source = "duracion", target = "duracion")
    @Mapping(source = "impacto", target = "impacto")
    @Mapping(source = "debilidad", target = "debilidad")
    @Mapping(source = "balanceInicial", target = "balanceInicial")
    @Mapping(source = "observaciones", target = "observaciones")
    @Mapping(source = "momento", target = "momento")
    @Mapping(source = "idLsSector", target = "idLsSector.idArgumento")
    @Mapping(source = "idLsDimension", target = "idLsDimension.idArgumento")
    @Mapping(source = "idCompetenciaAsociada1", target = "idLsCompetencia1.idCompetencia")
    @Mapping(source = "idCompetenciaAsociada2", target = "idLsCompetencia2.idCompetencia")
    @Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
    @Mapping(source = "agrava", target = "agrava")
    @Mapping(source = "contrarresta", target = "contrarresta.")
    PddPrbValoracion pddPrbValoracionDTOToEntity(PddPrbValoracionDTO pddPrbValoracionDTO);

    /**
     * Metodo que mapea una lista de entidades PddPrbValoracion a una lista de DTO
     * @param pddPrbValoraciones lista que se desea mapear a un DTO
     * @return una lista de objetos PddPrbValoracionDTO mapeados
     */
    List<PddPrbValoracionDTO> pddPrbValoracionesEntitiesToDTO(List<PddPrbValoracion> pddPrbValoraciones);

    /**
     * Metodo que mapea una lista de PddPrbValoracionDTO a entidades de tipo PddPrbValoracion
     * @param pddPrbValoraciones lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddPrbValoracion> pddPrbValoracionesDTOToEntities(List<PddPrbValoracionDTO> pddPrbValoraciones);

}
