package co.gov.sdp.spdd.data.model.ip;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureParameter;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Pdd
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Data
@Entity
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(name = "SP_PDD_REPORTE", procedureName = "SP_PDD_REPORTE",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "IDPLAN", type = Long.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "CODNIVEL", type = Long.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "IDATRIBUTO", type = Long.class),
                        @StoredProcedureParameter(mode = ParameterMode.OUT, name = "CURSOR_REF", type = ResultSet.class)
                }),
        @NamedStoredProcedureQuery(name = "SP_ACTUALIZA_V_PDD_NIVEL", procedureName = "SP_ACTUALIZA_V_PDD_NIVEL")
})
@Table(name = "SPDD_PDD")
public class Pdd implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PLAN_DESARROLLO")
    private Long idPlanDesarrollo;

    @Basic(optional = false)
    @Column(name = "NOMBRE_PLAN")
    private String nombrePlan;

    @Basic(optional = false)
    @Column(name = "SIGLA_PLAN")
    private String siglaPlan;

    @Basic(optional = true)
    @Column(name = "ACTO_ADMINISTRATIVO")
    private String actoAdministrativo;

    @Basic(optional = true)
    @Column(name = "FECHA_ACTO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActo;

    @Basic(optional = false)
    @Column(name = "YEAR_INICIO")
    private String yearInicio;

    @Basic(optional = true)
    @Column(name = "NOMBRE_ALCALDE")
    private String nombreAlcalde;

    @Basic(optional = true)
    @Column(name = "CORREO_ALCALDE")
    private String correoAlcalde;

    @Basic(optional = false)
    @Column(name = "PROGRAMA_GOBIERNO")
    private String programaGobierno;

    @Basic(optional = false)
    @Column(name = "YEAR_FINAL")
    private String yearFinal;

    @Basic(optional = false)
    @Column(name = "VERSION")
    private String version;

    @Basic(optional = true)
    @Column(name = "BLOQUEO_CARGA")
    private Long bloqueoCarga;

    @JoinColumn(name = "ID_LS_ADOPTADO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
    private ArgumentoListaSimple idLsAdoptado;

    @JoinColumn(name = "ID_LS_AVANCE_SGR", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
    private ArgumentoListaSimple idLsAvanceSgr;

    @JoinColumn(name = "ID_LS_ESTADO_PLAN", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
    private ArgumentoListaSimple idLsEstadoPlan;

    @JoinColumn(name = "ID_LS_NIVELES", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = true)
    private ArgumentoListaSimple idLsNiveles;

    @Column(name = "ESTADO_PG")
    private Long estadoPg;

    @Column(name = "COPIA_PDL")
    private Long copiaPdl;

    @Basic(optional = true)
    @Column(name = "FECHA_ARMONIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaArmoniza;

    @Basic(optional = true)
    @Column(name = "ESTADO_ARMONIZA")
    private Short estadoArmoniza;

    @Transient
    private String vigencia;

    /**
     * Metodo que obtiene la vigencia
     * @return un String con la vigencia
     */
    public String getVigencia() {
        return String.format("%s - %s", yearInicio, yearFinal);
    }


}
