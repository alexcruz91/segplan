package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;

import java.util.List;

/**
 * Clase que representa el DTO de la entidad Respuesta
 *
 * @author Jose Alvaro Rodriguez Botero
 * @version 23/12/2019
 */
@Data
public class RespuestaDTO {

    private Integer codigoRespuesta;

    private String msgRespuesta;

    private String lenguaje;

    private Integer pagina;

    private Integer tamanioPagina;

    private List<CampoValidacionDTO> lstCampoValidacion;

    private String token;

    private Boolean exito;

    private int codigo;

    private List<?> objetos;

    private String tipoOrden;

    private String columnaOrdenar;

    private String tipoPlanAccion;

    private String rolusuario;

    //Local o Distrital
    private Long tipoPlanificacion;
    //ID para filtrar las tablas de POAI
    private Long idPlanAperturaPOAI;


    /**
     * Metodo constructor
     */
    public RespuestaDTO() {
        super();
    }

    /**
     * Constructor de la clase
     *
     * @param codigoRespuesta codigo respuesta a setear
     * @param msgRespuesta    mensaje respuesta a setear
     */
    public RespuestaDTO(Integer codigoRespuesta, String msgRespuesta) {
        super();
        this.codigoRespuesta = codigoRespuesta;
        this.msgRespuesta = msgRespuesta;
    }


}
