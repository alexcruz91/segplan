package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvProductoDTO
 *
 * @author SEBASTIAN
 * @version 1.0 28/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvProductoDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idProducto;

    private Long magnitud;

    private Long idLsDenominacion;

    private String stringLsDenominacion;

    private Long idProyMetaPlan;

    private Long idProyObjEspecif;

    private Long idProyInversion;

    // lista para almacenar las actividades asociadas, uso para FichaEBI
    List<BpProyInvActividadDTO> listaBpProyInvActividad = new ArrayList<>();

    private boolean esPlanVigente;
    private boolean nivelesSonPlanVigente;
}
