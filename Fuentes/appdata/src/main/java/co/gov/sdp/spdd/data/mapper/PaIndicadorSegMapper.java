package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorSegDTO;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.*;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndicadorSeg y PaIndicadorSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaIndicadorSegMapper extends Serializable {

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
     * Metodo que permite mapear la entidad PaIndicadorSeg a un dto
     * @param paIndicadorSeg Objeto de tipo PaIndicadorSeg con la entidad que se desea mapear
     * @return un objeto de tipo PaIndicadorSegDTO mapeado
     */
    @Mapping(source = "idPaIndicador.idPaIndicador", target = "idPaIndicador")
    @Mapping(source = "idPaIndicador.version", target = "version")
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
    PaIndicadorSegDTO paIndicadorSegEntityToDTO(PaIndicadorSeg paIndicadorSeg);

    /**
     * Metodo que permite Mapear un PaIndicadorSegDTO a una entidad
     * @param paIndicadorSegDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador")
    @Mapping(source = "version", target = "idPaIndicador.version")
    @Mapping(source = "idMpIndEntidad", target = "idMpIndEntidad.idMpIndEntidad")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idLsEstadoPa", target = "idLsEstadoPa.idArgumento")
    @Mapping(source = "idLsTipoAnualiza", target = "idLsTipoAnualiza.idArgumento")
    @Mapping(source = "fechaLB", target = "fechaLB", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "yearLB", target = "yearLB")
    @Mapping(source = "fechaModificada", target = "fechaModificada")
    @Mapping(source = "observaciones", target = "observaciones")
    PaIndicadorSeg paIndicadorSegDTOToEntity(PaIndicadorSegDTO paIndicadorSegDTO);

    /**
     * Metodo que mapea una lista de entidades PaIndicadorSeg a una lista de DTO
     * @param listaPaIndicadorSeg lista que se desea mapear a un DTO
     * @return una lista de objetos PaIndicadorSegDTO mapeados
     */
    List<PaIndicadorSegDTO> paIndicadorSegEntitiesToDTO(List<PaIndicadorSeg> listaPaIndicadorSeg);

    /**
     * Metodo que mapea una lista de PaIndicadorSegDTO a entidades de tipo PaIndicadorSeg
     * @param listaPaIndicadorSegDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaIndicadorSeg> paIndicadorSegDTOToEntities(List<PaIndicadorSegDTO> listaPaIndicadorSegDTO);

}
