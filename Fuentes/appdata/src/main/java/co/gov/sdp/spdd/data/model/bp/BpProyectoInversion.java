package co.gov.sdp.spdd.data.model.bp;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Proyecto Inversion
 * @author Bryan Munoz
 * @version 1.0 31/03/20
 */
@Data
@Entity
@NamedStoredProcedureQueries({
	@NamedStoredProcedureQuery(name = "sp_spdd_crear_ficha_ebi", procedureName = "sp_spdd_crear_ficha_ebi", 
			parameters = {
					@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversion", type = Long.class),
					@StoredProcedureParameter(mode=ParameterMode.OUT, name="p_out_idProyInversionNuevo", type=Long.class)
	}),
    @NamedStoredProcedureQuery(name = "sp_spdd_copy_cronograma_tareas", procedureName = "sp_spdd_copy_cronograma_tareas",
            parameters = {
                    @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversion", type = Long.class),
                    @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_idProyInversionNuevo", type = Long.class)
    })
})
@Table(name = "SPDD_BP_PROYECTO_INVERSION")
public class BpProyectoInversion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID_PROY_INVERSION")
    private Long idProyInversion;
    
    @Basic(optional = false)
    @Column(name = "CODIGO")
    private Long codigo;
    
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
    
    @Column(name = "CODIGO_BPIN")
    private String codigoBpin;
    
    @Column(name = "NOMBRE_BPIN")
    private String nombreBpin;
    
    @Column(name = "NOMBRE_POAI")
    private String nombrePoai;
    
    @Column(name = "ANTECEDENTE")
    private String antecedente;
    
    @Column(name = "SITUACION")
    private String situacion;
    
    @Column(name = "DESCRIPCION_UNIVERSO")
    private String descripcionUniverso;
    
    @Column(name = "CUANTIFICACION")
    private BigInteger cuantificacion;
    
    @Lob
    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "OBJETIVO")
    private String objetivo;
    
    @Column(name = "OBSERVACION")
    private String observacion;
    
    @Column(name = "NOMBRE_GERENTE")
    private String nombreGerente;
    
    @Column(name = "CORREO")
    private String correo;
    
    @Column(name = "TELEFONO")
    private String telefono;
    
    @Column(name = "CARGO")
    private String cargo;
    
    @Column(name = "AREA")
    private String area;
    
    @Column(name = "FECHA_RESPONSABLE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaResponsable;
    
    @Column(name = "OBSERACION_REG")
    private String obseracionReg;
    
    @Column(name = "VERSION")
    private Long version;
    
    @Column(name = "APORTE_CIUDADANO")
    private Long aporteCiudadano;
    
    @Basic(optional = false)
    @Column(name = "BLOQUEO")
    private Long bloqueo;    
    
    @Column(name = "FECHA_ESTADO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEstado;
    
    @Column(name = "FECHA_VERSION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaVersion;
    
    @Column(name = "ID_ARCH_UCM")
    private String idArchUcm;
    
    @Column(name = "PESO")
    private Long peso;
    
    @Column(name = "ENFOQUE_GENERO")
    private String enfoqueGenero;
    
    @JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEstado;
    
    @JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtapa;
    
    @JoinColumn(name = "ID_LS_UNIDAD", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne
    private ArgumentoListaSimple idLsUnidad;
    
    @JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
    @ManyToOne(optional = false)
    private Entidad codigoEntidad;
    
    @JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne
    private Pdd idPlanDesarrollo;
    
    @JoinColumn(name = "ID_LS_SECTOR_AL", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne
    private ArgumentoListaSimple idLsSectorAl;
    
    @JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
    @ManyToOne
    private Pdl idPlanLocal;    
    
    @Column(name = "VIG_FUTURAS")
    private Long vigenciasFuturas;
    
    @Column(name = "ACTUALIZADO")
    private Long actualizado;
    
    @Column(name = "PESTANA")
    private String pestana;
    
    @Column(name = "USUARIO_INSCRIPCION")
    private String usuarioInscripcion;
    
    @Column(name = "APLICA_POT")
    private Long aplicaPot;
    
    @Column(name = "APLICA_PMR")
    private Long aplicaPmr;
    
    
}