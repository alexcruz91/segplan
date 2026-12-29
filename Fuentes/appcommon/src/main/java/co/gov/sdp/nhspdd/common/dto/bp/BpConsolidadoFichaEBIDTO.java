package co.gov.sdp.nhspdd.common.dto.bp;

import lombok.Data;
import java.io.Serializable;

@Data

public class BpConsolidadoFichaEBIDTO implements Serializable {

    private String idProyInv;
    private String version;
    private String nombreEntidad;
    private String arbolProblemas;
    private String formulacion;
    private Integer aplicaMeta;
    private String adjuntos;
    private Integer peso;

}
