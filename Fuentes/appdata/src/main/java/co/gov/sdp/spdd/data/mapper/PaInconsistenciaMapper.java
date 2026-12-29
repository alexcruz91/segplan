package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.historicas.PaInconsistenciaHis;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaInconsistencia y PaInconsistenciaDTO
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
@Mapper
public interface PaInconsistenciaMapper extends Serializable{

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget PaInconsistenciaDTO target, PaInconsistencia source) {
		if (source.getTipo() != null && source.getTipo() == 0) {
			target.setStringTipo("Inconsistencia");
		} else {
			target.setStringTipo("Alerta");
		}

		if (source.getBloqueante() != null && source.getBloqueante() == 0) {
			target.setStringBloqueante("No");
		} else {
			target.setStringBloqueante("Si");
		}
	}
	

	/**
	 * Metodo que permite mapear la entidad PaInconsistencia a un dto
	 * @param paInconsistencia Objeto de tipo PaInconsistencia con la entidad que se desea mapear
	 * @return un objeto de tipo PaInconsistenciaDTO mapeado
	 */
	@Mapping(source = "idInconsistencia", target = "idInconsistencia")
	@Mapping(source = "modulo", target = "modulo")
	@Mapping(source = "subModulo", target = "subModulo")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "bloqueante", target = "bloqueante")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoInc.idArgumento", target = "idLsEstadoInc")
	@Mapping(source = "idLsEstadoInc.resultado", target = "stringLsEstadoInc")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProyInversion.codigo", target = "codigoProyectoInversion")
	@Mapping(source = "idProyInversion.nombre", target = "nombreProyectoInversion")
	@Mapping(source = "momento", target = "momento")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idPdd.idPlanDesarrollo", target = "idPlanDesarrollo")
	PaInconsistenciaDTO paInconsistenciaEntityToDTO(PaInconsistencia paInconsistencia);
	
    /**
 	 * Metodo que permite Mapear un PaInconsistenciaDTO a una entidad
 	 * @param paInconsistenciaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idInconsistencia", target = "idInconsistencia")
	@Mapping(source = "modulo", target = "modulo")
	@Mapping(source = "subModulo", target = "subModulo")
	@Mapping(source = "tipo", target = "tipo")
	@Mapping(source = "bloqueante", target = "bloqueante")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEstadoInc", target = "idLsEstadoInc.idArgumento")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "momento", target = "momento")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "idPlanDesarrollo", target = "idPdd.idPlanDesarrollo")
	PaInconsistencia paInconsistenciaDTOToEntity(PaInconsistenciaDTO paInconsistenciaDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaInconsistencia a una lista de DTO
	 * @param listaPaInconsistencia lista que se desea mapear a un DTO
	 * @return una lista de objetos PaInconsistenciaDTO mapeados
     */
    List<PaInconsistenciaDTO> paInconsistenciaEntitiesToDTO(List<PaInconsistencia> listaPaInconsistencia);

    /**
	 * Metodo que mapea una lista de PaInconsistenciaDTO a entidades de tipo PaInconsistencia
	 * @param listaPaInconsistenciaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaInconsistencia> paInconsistenciaDTOToEntities(List<PaInconsistenciaDTO> listaPaInconsistenciaDTO);

    /**
     * Metodo que permite mapear la entidad PaInconsistenciaHis a un dto
     * @param paInconsistenciaHis Objeto de tipo PaInconsistencia con la entidad que se desea mapear
     * @return un objeto de tipo PaInconsistenciaDTO mapeado
     */
    @Mapping(source = "idInconsistencia", target = "idInconsistencia")
    @Mapping(source = "modulo", target = "modulo")
    @Mapping(source = "subModulo", target = "subModulo")
    @Mapping(source = "tipo", target = "tipo")
    @Mapping(source = "bloqueante", target = "bloqueante")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "idLsEstadoInc.idArgumento", target = "idLsEstadoInc")
    @Mapping(source = "idLsEstadoInc.resultado", target = "stringLsEstadoInc")
    @Mapping(source = "justificacion", target = "justificacion")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idProyInversion.codigo", target = "codigoProyectoInversion")
    @Mapping(source = "idProyInversion.nombre", target = "nombreProyectoInversion")
    @Mapping(source = "momento", target = "momento")
    @Mapping(source = "planApertura.idApertura", target = "version")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "idPdd.idPlanDesarrollo", target = "idPlanDesarrollo")
    PaInconsistenciaDTO paInconsistenciaHisEntityToDTO(PaInconsistenciaHis paInconsistenciaHis);

    /**
     * Metodo que mapea una lista de entidades PaInconsistencia a una lista de DTO
     * @param listaPaInconsistenciaHis lista que se desea mapear a un DTO
     * @param listaPaInconsistenciaHis lista que se desea mapear a un DTO
     * @return una lista de objetos PaInconsistenciaDTO mapeados
     */
   List<PaInconsistenciaDTO> paInconsistenciaHisEntitiesToDTO(List<PaInconsistenciaHis> listaPaInconsistenciaHis);

}
