package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad BpProyInvMetaPlan
 *
 * @author SEBASTIAN
 * @version 1.0 28/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvMetaPlanDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProyMetaPlan;

    private Long idProyObjEspecif;

    private Long idMetaProducto;

    private String complementoMetaProducto;

    private String stringLsVerboMetaProducto;

    private BigDecimal magnitudMetaProducto;

    private String stringLsUnidadMedidaMetaProducto;

    private String idsMetaProductoIndicadorConcatenados;

    private String idsIndicadoresMetaProductoIndicadorConcatenados;

    private String stringsIndicadoresMetaProductoIndicadorConcatenados;

    private String idsProyInvIndConcatenados;

    private Long idProyInversion;

    private boolean esPlanVigente;
    private boolean nivelesSonPlanVigente;

    // lista de productos para la seccion de FICHA EBI
    private List<BpProyInvProductoDTO> listaBpProyInvProducto = new ArrayList<>();

    /**
     * Constructor de la clase
     */
    public BpProyInvMetaPlanDTO() {
        super();
    }

    /**
     * Constructor de la clase
     *
     * @param idProyMetaPlan   "valor para la variable idProyMetaPlan
     * @param idProyObjEspecif "valor para la variable idProyObjEspecif
     * @param idMetaProducto   "valor para la variable idMetaProducto
     */
    public BpProyInvMetaPlanDTO(Long idProyMetaPlan, Long idProyObjEspecif, Long idMetaProducto) {
        super();
        this.idProyMetaPlan = idProyMetaPlan;
        this.idProyObjEspecif = idProyObjEspecif;
        this.idMetaProducto = idMetaProducto;
    }
}
