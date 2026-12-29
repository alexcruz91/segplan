package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMrPdl;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMrPdl y PddMrPdlDTO
 *
 * @author eleal@sumset.com
 * @version 1.0 13/09/20
 */
@Mapper
public interface PddMrPdlMapper {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     *
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
    @AfterMapping
    default void afterMapping(@MappingTarget PddMrPdlDTO target, PddMrPdl source) {

        if (target != null) {
            if (target.getEsFormulacion() != null) {
                if (target.getEsFormulacion().equals(0L)) {
                    target.setStringFormulacion("No");
                } else {
                    target.setStringFormulacion("Si");
                }
            }

            if (target.getEsPdd() != null) {
                if (target.getEsPdd().equals(0L)) {
                    target.setStringEsPdd("No");
                } else {
                    target.setStringEsPdd("Si");
                }
            }
            if (source.getIdMetaResultado().getPonderacion() != null) {
                target.setPonderacionStringFiltro(source.getIdMetaResultado().getPonderacion().toString().replace('.', ','));
            }
            if (source.getPonderacion() != null) {
                target.setPonderacionStringFiltroPDL(source.getPonderacion().toString().replace('.', ','));
            }
            if (source.getIdMetaResultado().getIdProyEstrategicoLocal() == null) {
                target.setNumeroProyEstrategico(source.getIdProyEstrategicoLocal().getNumero());
                target.setNombreProyEstrategico(source.getIdProyEstrategicoLocal().getDenominacion());
            }
        }
    }

    /**
     * Metodo que permite mapear la entidad PddMrPdl a un dto
     *
     * @param pddMetaResultado Objeto de tipo PddMrPdl con la entidad que se desea mapear
     * @return un objeto de tipo PddMrPdlDTO mapeado
     */
    @Mapping(source = "idPddMrPdl", target = "idPddMrPdl")
    @Mapping(source = "idProyEstrategicoLocal.idAtributo", target = "idProyEstrategicoLocal")
    @Mapping(source = "idProyEstrategicoLocal.denominacion", target = "nombreProyEstrategicoLocal")
    @Mapping(source = "idMetaResultado.idMetaResultado", target = "idMetaResultado")
    @Mapping(source = "idMetaResultado.idProbInd.idProbInd", target = "idProbInd")
    @Mapping(source = "idMetaResultado.idProbInd.idIndicador.idIndicador", target = "idIndicadorProb")
    @Mapping(source = "idMetaResultado.idProbInd.idIndicador.nombre", target = "nombreIndicadorProb")
    @Mapping(source = "idMetaResultado.idProbInd.idProblematica.idProblematica", target = "idProblematica")
    @Mapping(source = "idMetaResultado.idProbInd.idProblematica.problematica", target = "nombreProblematica")
    @Mapping(source = "idMetaResultado.idLsVerbo.idArgumento", target = "idLsVerbo")
    @Mapping(source = "idMetaResultado.idLsVerbo.resultado", target = "nombreVerbo")
    @Mapping(source = "idMetaResultado.magnitud", target = "magnitud")
    @Mapping(source = "idMetaResultado.magnitud", target = "magnitudString")
    @Mapping(source = "idMetaResultado.idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
    @Mapping(source = "idMetaResultado.idLsUnidadMedida.resultado", target = "nombreUnidadMedida")
    @Mapping(source = "idMetaResultado.complemento", target = "complemento")
    @Mapping(source = "idMetaResultado.idLsTipoAnualizacion.idArgumento", target = "idLsTipoAnualizacion")
    @Mapping(source = "idMetaResultado.idLsTipoAnualizacion.resultado", target = "nombreTipoAnulacion")
    @Mapping(source = "idMetaResultado.esFormulacion", target = "esFormulacion")
    @Mapping(source = "idMetaResultado.idIndicador.idIndicador", target = "idIndicador")
    @Mapping(source = "idMetaResultado.idIndicador.nombre", target = "nombreIndicador")
    @Mapping(source = "idMetaResultado.idIndicador.tipo", target = "tipoIndicador")
    @Mapping(source = "idMetaResultado.idIndicador.magnitudLb", target = "magnitudLbIndicador")
    @Mapping(source = "idMetaResultado.idProyEstrategico.idAtributo", target = "idProyEstrategico")
    @Mapping(source = "idMetaResultado.idProyEstrategico.denominacion", target = "nombreProyEstrategico")
    @Mapping(source = "idMetaResultado.idProyEstrategico.numero", target = "numeroProyEstrategico")
    @Mapping(source = "idMetaResultado.ponderacion", target = "ponderacion")
    @Mapping(source = "ponderacion", target = "ponderacionPDL")
    @Mapping(source = "idMetaResultado.idLsEstado.idArgumento", target = "idLsEstado")
    @Mapping(source = "idLsEstado.idArgumento", target = "idLsEstadoPDL")
    @Mapping(source = "idMetaResultado.idLsEstado.resultado", target = "nombreEstedo")
    @Mapping(source = "idLsEstado.resultado", target = "nombreEstedoPDL")
    @Mapping(source = "idMetaResultado.fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "idMetaResultado.sumPond", target = "sumPondMetaResultado")
    @Mapping(source = "sumPondPddMrPdl", target = "sumPondPddMrPdl")
    @Mapping(source = "idMetaResultado.idIndicador.urlHv", target = "urlHVindicador")
    @Mapping(source = "idMetaResultado.esPdd", target = "esPdd")
    @Mapping(source = "idMetaResultado.consecutivoPDL", target = "consecutivoPDL")
    PddMrPdlDTO pddMrPdlEntityToDTO(PddMrPdl pddMetaResultado);

    /**
     * Metodo que permite Mapear un PddMrPdlDTO a una entidad
     *
     * @param pddMetaResultadoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idPddMrPdl", target = "idPddMrPdl")
    @Mapping(source = "idProyEstrategicoLocal", target = "idProyEstrategicoLocal.idAtributo")
    @Mapping(source = "idMetaResultado", target = "idMetaResultado.idMetaResultado")
    @Mapping(source = "sumPondPddMrPdl", target = "sumPondPddMrPdl")
    @Mapping(source = "ponderacionPDL", target = "ponderacion")
    @Mapping(source = "idLsEstadoPDL", target = "idLsEstado.idArgumento")
    PddMrPdl pddMrPdlDTOToEntity(PddMrPdlDTO pddMetaResultadoDTO);

    /**
     * Metodo que mapea una lista de entidades PddMrPdl a una lista de DTO
     *
     * @param listaPddMrPdl lista que se desea mapear a un DTO
     * @return una lista de objetos PddMrPdlDTO mapeados
     */
    List<PddMrPdlDTO> pddMrPdlEntitiesToDTO(List<PddMrPdl> listaPddMrPdl);

    /**
     * Metodo que mapea una lista de PddMrPdlDTO a entidades de tipo PddMrPdl
     *
     * @param listaPddMrPdlDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddMrPdl> pddMrPdlDTOToEntities(List<PddMrPdlDTO> listaPddMrPdlDTO);

}
