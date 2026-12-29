package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaSegInconsistenciaDTO;
import co.gov.sdp.spdd.data.model.pa.PaSegInconsistencia;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaSegInconsistencia y PaSegInconsistenciaDTO
 * @author Freddy Sabogal
 * @version 1.0 02/05/22
 */
@Mapper
public interface PaSegInconsistenciaMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
     * la variable estado.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
    @BeforeMapping
    default void beforeMapping(@MappingTarget PaSegInconsistenciaDTO target, PaSegInconsistencia source) {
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
     * Metodo que permite mapear la entidad PaSegInconsistencia a un dto
     * @param paSegInconsistencia Objeto de tipo PaSegInconsistencia con la entidad que se desea mapear
     * @return un objeto de tipo PaSegInconsistenciaDTO mapeado
     */
    @Mapping(source = "idInconsistencia", target = "idInconsistencia")
    @Mapping(source = "modulo", target = "modulo")
    @Mapping(source = "subModulo", target = "subModulo")
    @Mapping(source = "tipo", target = "tipo")
    @Mapping(source = "bloqueante", target = "bloqueante")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
    @Mapping(source = "idLsEstado.resultado", target = "stringLsEstado")
    @Mapping(source = "justificacion", target = "justificacion")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idPdd.idPlanDesarrollo", target = "idPdd")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad")
    PaSegInconsistenciaDTO paInconsistenciaEntityToDTO(PaSegInconsistencia paSegInconsistencia);

    /**
     * Metodo que permite Mapear un PaSegInconsistenciaDTO a una entidad
     * @param paSegInconsistenciaDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idInconsistencia", target = "idInconsistencia")
    @Mapping(source = "modulo", target = "modulo")
    @Mapping(source = "subModulo", target = "subModulo")
    @Mapping(source = "tipo", target = "tipo")
    @Mapping(source = "bloqueante", target = "bloqueante")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
    @Mapping(source = "justificacion", target = "justificacion")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "idPdd", target = "idPdd.idPlanDesarrollo")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad")
    PaSegInconsistencia paSegInconsistenciaDTOToEntity(PaSegInconsistenciaDTO paSegInconsistenciaDTO);

    /**
     * Metodo que mapea una lista de entidades PaSegInconsistencia a una lista de DTO
     * @param listaPaInconsistencia lista que se desea mapear a un DTO
     * @return una lista de objetos PaSegInconsistenciaDTO mapeados
     */
    List<PaSegInconsistenciaDTO> paSegInconsistenciaEntitiesToDTO(List<PaSegInconsistencia> listaPaInconsistencia);

    /**
     * Metodo que mapea una lista de PaSegInconsistenciaDTO a entidades de tipo PaSegInconsistencia
     * @param listaPaInconsistenciaDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaSegInconsistencia> paSegInconsistenciaDTOToEntities(List<PaSegInconsistenciaDTO> listaPaInconsistenciaDTO);
}
