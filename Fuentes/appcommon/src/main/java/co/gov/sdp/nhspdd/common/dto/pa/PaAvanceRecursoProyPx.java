package co.gov.sdp.nhspdd.common.dto.pa;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de las entidades SPDD_PA_AVANCE_RECURSO_PROY_PX
 *
 * @author Freddy Sabogal
 * @version 1.0 10/08/2022
 */
@Data
public class PaAvanceRecursoProyPx {
    private Long idGeoUbiPx;
    private String nomProyecto;
    private String nomEntidad;
    private String nomActividad;
    private BigDecimal recursosPresupuesto;
    private Long objectId;
    private Long codProyecto;
    private String error;

    /**
     * Constructor necesario para retornar consulta de JPA
     *
     * @param idGeoUbiPx          valor de la variable idGeoUbiPx
     * @param nomProyecto         valor de la variable nomProyecto
     * @param nomEntidad          valor de la variable nomEntidad
     * @param nomActividad        valor de la variable nomActividad valor
     * @param recursosPresupuesto valor de la variable recursosPresupuesto
     * @param objectId            valor de la variable objectId valor
     * @param codProyecto         valor de la variable codProyecto
     */
    @SuppressWarnings("squid:S00107")
    public PaAvanceRecursoProyPx(Long idGeoUbiPx, String nomProyecto, String nomEntidad, String nomActividad, BigDecimal recursosPresupuesto, Long objectId, Long codProyecto) {
        this.idGeoUbiPx = idGeoUbiPx;
        this.nomProyecto = nomProyecto;
        this.nomEntidad = nomEntidad;
        this.nomActividad = nomActividad;
        this.recursosPresupuesto = recursosPresupuesto;
        this.objectId = objectId;
        this.codProyecto = codProyecto;
    }

    /**
     * Constructor base de la clase
     */
    public PaAvanceRecursoProyPx() {
    }
}
