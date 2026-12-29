package co.gov.sdp.spdd.data.model.bp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import lombok.Data;

/**
 * Clase que contiene la estructura de la tabla en el repositorio para el modulo de Reporte Bp Ebi Proy Inv
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
//@Entity
//@Table(name = "SPDD_BP_EBI_PROY_INV")
@Data
public class BpEbiProyInv implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_EBI")
    private Long idEbi;
    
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
    
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "CUANTIFICACION")
    private BigInteger cuantificacion;
    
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
    
    @Column(name = "VIG_FUTURAS")
    private Long vigFuturas;
    
    @Column(name = "ACTUALIZADO")
    private Long actualizado;
    
    @Column(name = "PESTANA")
    private String pestana;
    
    @Column(name = "USUARIO_INSCRIPCION")
    private String usuarioInscripcion;
    
    @JoinColumn(name = "ID_LS_UNIDAD", referencedColumnName = "ID_ARGUMENTO")
    private ArgumentoListaSimple idLsUnidad;
    
    @JoinColumn(name = "ID_LS_SECTOR_AL", referencedColumnName = "ID_ARGUMENTO")
    private ArgumentoListaSimple idLsSectorAl;
    
    @JoinColumn(name = "ID_LS_ESTADO", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEstado;
    
    @JoinColumn(name = "ID_LS_ETAPA", referencedColumnName = "ID_ARGUMENTO")
    @ManyToOne(optional = false)
    private ArgumentoListaSimple idLsEtapa;
    
    @JoinColumn(name = "ID_PROY_INVERSION", referencedColumnName = "ID_PROY_INVERSION")
    @ManyToOne(optional = false)
    private BpProyectoInversion idProyInversion;
    
    @JoinColumn(name = "CODIGO_ENTIDAD", referencedColumnName = "CODIGO_ENTIDAD")
    @ManyToOne(optional = false)
    private Entidad codigoEntidad;
    
    @JoinColumn(name = "ID_PLAN_DESARROLLO", referencedColumnName = "ID_PLAN_DESARROLLO")
    @ManyToOne(optional = false)
    private Pdd idPlanDesarrollo;
    
    @JoinColumn(name = "ID_PLAN_LOCAL", referencedColumnName = "ID_PLAN_LOCAL")
    private Pdl idPlanLocal;

    /**
     * Metodo de creacion de objetos en BPBpEbiProyInv
     */
    public BpEbiProyInv() {}

    /**
     * Metodo de creacion de objetos en BPBpEbiProyInv
     * @param idEbi                 Long que representa el identificador Ebi
     * @param codigo                Long que representa el codigo
     * @param nombre                String que representa el nombre
     * @param codigoBpin            String que representa el Codigo Bpin
     * @param nombreBpin            String que representa el nombre Bpin
     * @param nombrePoai            String que representa el nombre Poai
     * @param antecedente           String que representa el antecedente
     * @param situacion             String que representa la situacion
     * @param descripcionUniverso   String que representa la descripcion universo
     * @param cuantificacion        BigIntegeter que representa la cuantificacion
     * @param descripcion           String que representa la descripcion
     * @param objetivo              String que representa el objetivo
     * @param observacion           String que representa la observacion
     * @param nombreGerente         String que representa el nombre Gerente
     * @param correo                String que representa el correo
     * @param telefono              String que representa el telefono
     * @param cargo                 String que representa el cargo
     * @param area                  String que representa el area
     * @param fechaResponsable      Date que representa la fecha responsable
     * @param obseracionReg         String que representa la observacion Reg
     * @param version               Long que representa la version
     * @param aporteCiudadano       Long que representa el aporte ciudadano
     * @param bloqueo               Long que representa el bloqueo
     * @param fechaEstado           Date que representa la fecha Estado
     * @param fechaVersion          Date que representa la fecha version
     * @param idArchUcm             String que representa el identificador del ArchUcm
     * @param peso                  Long que representa el peso
     * @param enfoqueGenero         String que representa el enfoque Genero
     * @param vigFuturas            Long que representa las vigencias futuras
     * @param actualizado           Long que representa la actualizacion
     * @param pestana               String que representa la pestana
     * @param usuarioInscripcion    String que representa el usuario Inscripcion
     * @param idLsUnidad            ArgumentoListaSimple que representa el identificador Ls Unidad
     * @param idLsSectorAl          ArgumentoListaSimple que representa el identificador Ls Sector Al
     * @param idLsEstado            ArgumentoListaSimple que representa el identificador Ls Estado
     * @param idLsEtapa             ArgumentoListaSimple que representa el identificador Ls Etapa
     * @param idProyInversion       BpProyectoInversion que representa el identificador del proyecto de inversion
     * @param codigoEntidad         Entidad que representa el Codigo Entidad
     * @param idPlanDesarrollo      Pdd que representa el identificador del plan de desarrollo
     * @param idPlanLocal           Pdl que representa el identificador del plan local
     */
	public BpEbiProyInv(Long idEbi, Long codigo, String nombre, String codigoBpin, String nombreBpin, String nombrePoai,
			String antecedente, String situacion, String descripcionUniverso, BigInteger cuantificacion,
			String descripcion, String objetivo, String observacion, String nombreGerente, String correo,
			String telefono, String cargo, String area, Date fechaResponsable, String obseracionReg, Long version,
			Long aporteCiudadano, Long bloqueo, Date fechaEstado, Date fechaVersion, String idArchUcm, Long peso,
			String enfoqueGenero, Long vigFuturas, Long actualizado, String pestana, String usuarioInscripcion,
			ArgumentoListaSimple idLsUnidad, ArgumentoListaSimple idLsSectorAl, ArgumentoListaSimple idLsEstado,
			ArgumentoListaSimple idLsEtapa, BpProyectoInversion idProyInversion, Entidad codigoEntidad,
			Pdd idPlanDesarrollo, Pdl idPlanLocal) {
		super();
		this.idEbi = idEbi;
		this.codigo = codigo;
		this.nombre = nombre;
		this.codigoBpin = codigoBpin;
		this.nombreBpin = nombreBpin;
		this.nombrePoai = nombrePoai;
		this.antecedente = antecedente;
		this.situacion = situacion;
		this.descripcionUniverso = descripcionUniverso;
		this.cuantificacion = cuantificacion;
		this.descripcion = descripcion;
		this.objetivo = objetivo;
		this.observacion = observacion;
		this.nombreGerente = nombreGerente;
		this.correo = correo;
		this.telefono = telefono;
		this.cargo = cargo;
		this.area = area;
		this.fechaResponsable = fechaResponsable;
		this.obseracionReg = obseracionReg;
		this.version = version;
		this.aporteCiudadano = aporteCiudadano;
		this.bloqueo = bloqueo;
		this.fechaEstado = fechaEstado;
		this.fechaVersion = fechaVersion;
		this.idArchUcm = idArchUcm;
		this.peso = peso;
		this.enfoqueGenero = enfoqueGenero;
		this.vigFuturas = vigFuturas;
		this.actualizado = actualizado;
		this.pestana = pestana;
		this.usuarioInscripcion = usuarioInscripcion;
		this.idLsUnidad = idLsUnidad;
		this.idLsSectorAl = idLsSectorAl;
		this.idLsEstado = idLsEstado;
		this.idLsEtapa = idLsEtapa;
		this.idProyInversion = idProyInversion;
		this.codigoEntidad = codigoEntidad;
		this.idPlanDesarrollo = idPlanDesarrollo;
		this.idPlanLocal = idPlanLocal;
	}

//	public BpEbiProyInv(Object object, Long codigo2, String nombre2, String codigoBpin2, String nombreBpin2,
//			String nombrePoai2, String antecedente2, String situacion2, String descripcionUniverso2,
//			BigInteger cuantificacion2, String descripcion2, String objetivo2, String observacion2,
//			String nombreGerente2, String correo2, String telefono2, String cargo2, String area2,
//			Date fechaResponsable2, String obseracionReg2, Long version2, Long aporteCiudadano2, Long bloqueo2,
//			Date fechaEstado2, Date fechaVersion2, String idArchUcm2, Long peso2, String enfoqueGenero2,
//			Integer vigenciasFuturas, Long actualizado2, String pestana2, String usuarioInscripcion2,
//			ArgumentoListaSimple idLsUnidad2, ArgumentoListaSimple idLsSectorAl2, ArgumentoListaSimple idLsEstado2,
//			ArgumentoListaSimple idLsEtapa2, Long idProyInversion2, Entidad codigoEntidad2, Pdd idPlanDesarrollo2,
//			Pdl idPlanLocal2) {
//		// TODO Auto-generated constructor stub
//	}
    
	
    
    
}
