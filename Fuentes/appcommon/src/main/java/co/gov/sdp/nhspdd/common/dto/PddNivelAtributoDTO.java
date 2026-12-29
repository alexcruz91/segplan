package co.gov.sdp.nhspdd.common.dto;

import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribPpiDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad PddNivelAtributo
 *
 * @author Freddy Sabogal
 * @version 1.0 09/12/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddNivelAtributoDTO extends RespuestaDTO implements Serializable {


    private static final long serialVersionUID = 1L;

    private Long idAtributo;

    private Long numero;

    private String denominacion;

    private Float ponderacion;

    private String pondracionStringFiltro;

    private String nombreGerente;

    private String correoGerente;

    private Long proyectoEstrategico;

    private BigDecimal sumPond;

    private Long idLsGeneroGerente;

    private String stringIdLsGeneroGerente;

    private Long idPddNivel;

    private Long codigoPddNivel;

    private String stringIdPddNivel;

    private List<PddNivelAtribPpiDTO> listPddNivelAtribPpi;

    private Long idAtributoPadre;

    private String stringIdAtributoPadre;

    private Long numeroAtributoPadre;

    private String sinNiveles;

    private Long idPlanDesarrollo;

    // Bandera que me permite saber si el nivel atributo contiene todos sus componentes hijos sin ponderacion o no tienen componente hijos, esto para no poner un cero en balanceo si no una "-"
    private boolean todosComponentesHijosSinPonderacion;

    private String codigoEntidad;

    //Lista de IDs asignados en AFS componentes de gestión (para seguimiento de programas)
    private boolean filtrarRelacionNivelDos;
    private List<Long> idsPddNivelDos;
    private String usuarioSesion;
}
