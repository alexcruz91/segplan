package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

/**
 * Clase que representa el DTO de la ficha EBI  la cual permitira manejar el
 * flujo de información referente a las fichas EBI
 *
 * @author Jefferson Arenas
 * @version 1.0 18/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpFichaEBIDTO extends RespuestaDTO implements Serializable {


    private Long idProyInversion;

    private Long codigoProyecto;

    private String nombreProyecto;

    private String codigoBpin;

    private String nombreBpin;

    private String nombrePoai;

    private String antecedente;

    private String situacion;

    private String descripcionUniverso;

    private BigInteger cuantificacion;

    private String descripcion;

    private String objetivo;

    private String observacion;

    private String nombreGerente;

    private String correo;

    private String telefono;

    private String cargo;

    private String area;

    private String fechaResponsable;

    private String obseracionReg;

    private Long version;

    private Long aporteCiudadano;

    private Long bloqueo;

    private String fechaEstado;

    private String fechaVersion;

    private String idArchUcm;

    private Long peso;

    private Long idLsEstado;

    private String stringLsEstado;

    private Long idLsEtapa;

    private String stringLsEtapa;

    private Long idLsUnidad;

    private String stringLsUnidad;

    private String codigoEntidad;

    private String nombreEntidad;

    private Long idLsClasificacionEntidad;

    private String stringEntidad;

    private String argumentoLsClasificacionEntidad;

    private String stringSectorEntidad;

    private Long idBancoProyecto;

    private String stringBancoProyecto;

    private Long idAtributoPdd;

    private String stringAtributoPdd;

    private Long idPlanDesarrolloDistrital;

    private String stringPlanDesarrolloDistrital;

    private Long idAtributoPdl;

    private String stringAtributoPdl;

    private Long idPlanLocal;

    private String stringPlanLocal;

    private Long idLsSectorAl;

    private String stringLsSectorAl;


    //este atributo se utiliza para el mapeo con la entidad y guardar la concatenacion  de los ids de los tipos de proyectos seleccionados en la vista para guardar en BD
    private String idsTipoProy;
    //este atributo se utiliza para el mapeo con la entidad y guardar la concatenacion  de los string de los tipos de proyectos seleccionados en la vista para guardar en BD
    private String stringstipoProy;
    //este atributo se utiliza para el mapeo con la entidad y guardar la concatenacion  de los argumentos de los tipos de proyectos seleccionados en la vista para guardar en BD
    private String argumentosTipoProy;


    //Este atributo se utiliza para el mapeo con la vista y guardar el identificador del tipo de la vista para pasar los datos de BD a vista
    private Long idLsTipo;
    //Este atributo se utiliza para el mapeo con la vista y guardar el string del identificador del tipo de la vista
    private String stringLsTipo;

    private String stringSector;

    private String enfoqueGenero;

    //Territorializacion
    private Long idTerritorializacion;

    private Integer estado;

    private Long idLsLocalidad;

    private String territoriosConcatenados;

    private String idsNivelAtributoDeNivel1Concatenados;
    private String idsNivelAtributoDeNivel2Concatenados;

    private Integer vigenciasFuturas;

    private String argEstadoProy;

    private String argTipoProy;

    private Long actualizado;

    private String tipoAccion;

    private String pestana;

    private String usuarioInscripcion;

    // listas que contendran la infomación para las fichas EBI
    //4
    private List<BpProyInvLocalizaDTO> listaBpProyInvLocaliza;
    private BpProyInvFileArbolDTO bpProyInvFileArbol;
    private String localizacionUniverso;
    //7
    private List<BpProyInvFinanciaDTO> listBpProyInvFinancia;
    //8
    private List<BpProyInvComponenteDTO> listBpProyInvComponente;
    private List<InformacionPresupuestalDTO> listInformacionPresupuestal;
    private List<BpProyInvPosteriorDTO> listaBpProyInvPosterior;
    private List<BpProyInvFuturaDTO> listaBpProyInvFutura;
    //9
    private List<BpProyInvPoblacionDTO> listaBpProyInvPoblacio;
    //10
    private List<GeoLimitDTO> listaGeoLimit;
    //12
    private List<BpProyInvFileEstudioDTO> listaBpProyInvFileEstudio;
    private BpProyInvFileFormulaDTO bpProyInvFileFormula;
    //seccion 2
    private List<BpProyInvAtribPdlDTO> listaBpProyInvAtribPDL;
    private List<BpProyInvAtribPddDTO> listaBpProyInvAtribPDD;
    private List<BpProyInvPoliticaDTO> listaBpProyInvPolitica;
    private List<BpProyInvObraPotDTO> listaBpProyInvObraPot;
    //seccion 6
    private List<BpProyInvEspecifDTO> listabpProyInvEspecif;
    //lista para Metas plan de desarrollo vigente
    private List<PddMetaProductoDTO> listaPddMetaProductoDTOMetasPDDvigente;
    //lista cadena de valor organizado
    private List<BpProyInvEspecifDTO> listaBpProyInvEspecifCadenaValor;
    //seccion 3
    //aportes ciudadanos
    private List<BpProyInvAporteDTO> listaBpProyInvAporte;
    // iniciativas ciudadanas
    private List<BpIniciativaCiudadanaDTO> listaBpIniciativaCiudadana;
    //seccion 14
    private List<BpProyInvPreguntaViaDTO> listaBpProyInvPreguntaVia;
    private BpProyInvViabilidadDTO bpProyInvViabilidad;
    private List<BpProyInvPreguntaViaDTO> listaBpProyInvPreguntaViaCabeza;
    private BpProyInvViabilidadDTO bpProyInvViabilidadCabeza;
    //Seccion 4 - UPL
    private String idsUpl;
    private String stringsUpl;
    private String argumentosUpl;
}
