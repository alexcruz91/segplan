package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddMpEntidadAnualizar
 *
 * @author eleal@sumset.com
 * @version 1.0 03/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpEntidadAnualizarDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idMpEntAnualiza;

    private String vigencia;

    private BigDecimal magnitud;

    private BigDecimal valor;

    private Long idMpEntidad;

    private String stringMagnitud;

    private String stringValor;

    // Vigencias individuales
    private Long idMpEntAnualiza1;
    private Long idMpEntAnualiza2;
    private Long idMpEntAnualiza3;
    private Long idMpEntAnualiza4;
    private Long idMpEntAnualiza5;

    private String vigencia1;
    private String vigencia2;
    private String vigencia3;
    private String vigencia4;
    private String vigencia5;

    private BigDecimal magnitud1;
    private BigDecimal magnitud2;
    private BigDecimal magnitud3;
    private BigDecimal magnitud4;
    private BigDecimal magnitud5;

    private String magnitudString1;
    private String magnitudString2;
    private String magnitudString3;
    private String magnitudString4;
    private String magnitudString5;

    private BigDecimal valor1;
    private BigDecimal valor2;
    private BigDecimal valor3;
    private BigDecimal valor4;
    private BigDecimal valor5;

    private String valorA1;
    private String valorA2;
    private String valorA3;
    private String valorA4;
    private String valorA5;


    //variable para saber si de edita o se agrega uso en front
    private Long isEditar;

    /**
     * Metodo constructor que permite la inicializacion de un PddMpEntidadAnualizar sin ningun parametro.
     */
    public PddMpEntidadAnualizarDTO() {
        super();
    }

    /**
     * Metodo constructor que permite la inicializacion de un CompromisoEstrategico con los datos indicados en la parametrizacion
     *
     * @param idMpEntAnualiza valor para la variable idMpEntAnualiza
     * @param vigencia        valor para la variable vigencia
     * @param magnitud        valor para la variable magnitud
     * @param valor           valor para la variable valor
     * @param idMpEntidad     valor para la variable idMpEntidad
     */

    public PddMpEntidadAnualizarDTO(Long idMpEntAnualiza, String vigencia, BigDecimal magnitud, BigDecimal valor, Long idMpEntidad) {
        super();
        this.idMpEntAnualiza = idMpEntAnualiza;
        this.vigencia = vigencia;
        this.magnitud = magnitud;
        this.valor = valor;
        this.idMpEntidad = idMpEntidad;
    }
}
