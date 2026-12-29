package co.gov.sdp.nhspdd.common.dto.ip;

import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la PddEntArmonizacion
 *
 * @author Freddy Sabogal
 * @version 1.0 02/02/2022
 */

@EqualsAndHashCode(callSuper = true)
@Data
public class PddEntArmonizacionDTO extends RespuestaDTO {
    // ID
    private Long idEntArmoniza;
    // Entidad
    private String codigoEntidad;
    // Pdd
    private Long idPlanDesarrollo;
    private String stringPlanDesarrollo;
    private Long idPddEntrante;
    private String stringPddEntrante;
    private Short estadoArmonizaPdd;
    private Long yearInicioPdd;

    // campos propios
    private String validacionResponsable;
    private Short estado;
    private String fechaCierre;
    private Boolean esAdminAFS;

    // campos auxiliares
    private Long ultimaVigenciaPddSaliente;
    private Long yearInicioPddSaliente;
    //
    private ArrayList<EntidadDTO> entidadesSinArmonizacion;
    private ArrayList<PddArmonizacionProyDTO> proyectosSinSaldo;
    private List<Object> entidadesValidacion;

    /**
     * Metodo constructor que permite la inicializacion de un PddEntArmonizacion sin ningun parametro
     * Tener en cuenta que este metodo inicializa las variables entidadesSinArmonizacion, proyectosSinSaldo como una lista
     */
    public PddEntArmonizacionDTO() {
        super();
        this.entidadesSinArmonizacion = new ArrayList<>();
        this.proyectosSinSaldo = new ArrayList<>();
    }
}
