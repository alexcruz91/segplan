package co.gov.sdp.spdd.data.model.ip;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdl Nivel Atributo
 *
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@Table(name = "SPDD_PDL_NIVEL_ATRIBUTO")
public class PdlNivelAtributo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ATRIBUTO")
    private Long idAtributo;

    @Basic(optional = false)
    @Column(name = "NUMERO")
    private Long numero;

    @Basic(optional = false)
    @Column(name = "DENOMINACION")
    private String denominacion;

    @Basic(optional = false)
    @Column(name = "PONDERACION")
    private Float ponderacion;

    @Column(name = "NOMBRE_GERENTE")
    private String nombreGerente;

    @Column(name = "CORREO_GERENTE")
    private String correoGerente;

    @Column(name = "PROYECTO_ESTRATEGICO")
    private Short proyectoEstrategico;

    @Column(name = "SUM_POND")
    private BigDecimal sumPond;

    @JoinColumn(name = "ID_LS_GENERO_GERENTE", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne
    private ArgumentoListaSimple idLsGeneroGerente;

    @JoinColumn(name = "ID_PDL_NIVEL", referencedColumnName = "ID_PDL_NIVEL")
    @ManyToOne
    private PdlNivel idPdlNivel;

    @JoinColumn(name = "ID_ATRIBUTO_PADRE", referencedColumnName = "ID_ATRIBUTO")
    @ManyToOne
    private PdlNivelAtributo idAtributoPadre;

}
