package co.gov.sdp.spdd.data.serviciofacade.ip;

import java.io.Serializable;

import co.gov.sdp.spdd.data.dao.impl.ip.HisPddIndicadorEntidadServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IReglaNegocioLsServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.ip.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpAnualizarRepo;
import co.gov.sdp.spdd.data.mapper.CompromisoEstrategicoMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddCompromisoEspecificoMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddCompromisoMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddEntidadPotAnualizaMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMetaMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMetaProductoMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMetaResultadoMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMpAnualizarMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMpEntidadAnualizarMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMpEntidadMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMpEntidadPotMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddMpIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddNivelAtributoMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddNivelMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddObraConcretaMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddPrbIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddPrbPoblacionMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddPrbValoracionMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddProblematicaMapper;
import co.gov.sdp.spdd.data.mapper.HisVPddTechoHaciendaMapper;
import co.gov.sdp.spdd.data.mapper.HisVPotObraMapper;
import co.gov.sdp.spdd.data.mapper.PddAjusteConcejoMapper;
import co.gov.sdp.spdd.data.mapper.PddArmonizacionProyMapper;
import co.gov.sdp.spdd.data.mapper.PddCompetenciaAsociadaMapper;
import co.gov.sdp.spdd.data.mapper.PddCompromisoEspecificoMapper;
import co.gov.sdp.spdd.data.mapper.PddCompromisoMapper;
import co.gov.sdp.spdd.data.mapper.PddEntArmonizacionMapper;
import co.gov.sdp.spdd.data.mapper.PddIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.PddMRIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.PddMapper;
import co.gov.sdp.spdd.data.mapper.PddMetaMapper;
import co.gov.sdp.spdd.data.mapper.PddMetaProductoMapper;
import co.gov.sdp.spdd.data.mapper.PddMetaProductoSegMapper;
import co.gov.sdp.spdd.data.mapper.PddMetaResultadoMapper;
import co.gov.sdp.spdd.data.mapper.PddMetaResultadoSegMapper;
import co.gov.sdp.spdd.data.mapper.PddMpAnualizarMapper;
import co.gov.sdp.spdd.data.mapper.PddMpEntidadAnualizarMapper;
import co.gov.sdp.spdd.data.mapper.PddMpEntidadMapper;
import co.gov.sdp.spdd.data.mapper.PddMpEntidadPotAnualizaMapper;
import co.gov.sdp.spdd.data.mapper.PddMpEntidadPotMapper;
import co.gov.sdp.spdd.data.mapper.PddMpIndicadorAnualizarMapper;
import co.gov.sdp.spdd.data.mapper.PddMpIndicadorEntidadMapper;
import co.gov.sdp.spdd.data.mapper.PddMpIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.PddMrIndicadorSegMapper;
import co.gov.sdp.spdd.data.mapper.PddMrPdlMapper;
import co.gov.sdp.spdd.data.mapper.PddNivelAtribEntPpiMapper;
import co.gov.sdp.spdd.data.mapper.PddNivelAtribPpiMapper;
import co.gov.sdp.spdd.data.mapper.PddNivelAtributoMapper;
import co.gov.sdp.spdd.data.mapper.PddNivelMapper;
import co.gov.sdp.spdd.data.mapper.PddObraConcretaMapper;
import co.gov.sdp.spdd.data.mapper.PddPoliticaPublicaMapper;
import co.gov.sdp.spdd.data.mapper.PddPrbIndicadorMapper;
import co.gov.sdp.spdd.data.mapper.PddPrbPoblacionMapper;
import co.gov.sdp.spdd.data.mapper.PddPrbValoracionMapper;
import co.gov.sdp.spdd.data.mapper.PddProblematiLzUpzUprMapper;
import co.gov.sdp.spdd.data.mapper.PddProblematicaMapper;
import co.gov.sdp.spdd.data.mapper.PddProblematicaSubLocalMapper;
import co.gov.sdp.spdd.data.mapper.PddProyectoSgrAvanceMapper;
import co.gov.sdp.spdd.data.mapper.PddProyectoSgrMapper;
import co.gov.sdp.spdd.data.mapper.PddRangoPonderacionMapper;
import co.gov.sdp.spdd.data.mapper.PddSubtemaEntidadMapper;
import co.gov.sdp.spdd.data.mapper.PddSubtemaTransversalMapper;
import co.gov.sdp.spdd.data.mapper.PddTechoHaciendaMapper;
import co.gov.sdp.spdd.data.mapper.PddTemaTransversalMapper;
import co.gov.sdp.spdd.data.mapper.PdlMapper;
import co.gov.sdp.spdd.data.mapper.PdlNivelAtributoMapper;
import co.gov.sdp.spdd.data.mapper.PdlNivelMapper;
import co.gov.sdp.spdd.data.mapper.PotInstrumentoMapper;
import co.gov.sdp.spdd.data.mapper.PotMapper;
import co.gov.sdp.spdd.data.mapper.PotNivelMapper;
import co.gov.sdp.spdd.data.mapper.PotObraEntidadMapper;
import co.gov.sdp.spdd.data.mapper.PotObraMapper;
import co.gov.sdp.spdd.data.mapper.PotProyectoInstrumentoMapper;
import co.gov.sdp.spdd.data.mapper.PotRamaMapper;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Clase principal de patron Facade del modulo IP, contiene las inyecciones de los diferentes Repository y Mapper que
 * se utilizan en este modulo
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Component
public class SessionIP implements Serializable {

	@Autowired
	AppDataUtil appDataUtil;

	/**
	 * 
	 */
	@Autowired
	SPDDLogger spddLogger;

	/*-------------------------------------------REPOS-------------------------------*/
	/**
	 * Inyeccion del Repo de la entidad CompromisoEstrategico
	 */
	@Autowired
	ICompromisoEstrategicoServiceRepo compromisoEstrategicoServiceRepo;

	/**
	 * Inyeccion del Repo de la entidad HisVPddCompromiso
	 */
	@Autowired
	IHisVPddCompromisoServiceRepo hisVPddCompromisoServiceRepo;

	/**
	 * Inyeccion del repo de la entidad PddCompetenciaAsociada
	 */
	@Autowired
	IPddCompetenciaAsociadaServiceRepo pddCompetenciaAsociadaServiceRepo;

	/**
	 * Inyeccion del repo de la entidad PddCompromisoEspecifico
	 */
	@Autowired
	IPddCompromisoEspecificoServiceRepo pddCompromisoEspecificoServiceRepo;

	/**
	 * Inyeccion de la repo de la entidad PddCompromiso
	 */
	@Autowired
	IPddCompromisoServiceRepo pddCompromisoServiceRepo;

	/**
	 * Inyeccion del repo de la entidad HisVPddCompromiso
	 */
	@Autowired
	IPddMetaServiceRepo pddMetaServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddMetaResultado
	 */
	@Autowired
	IPddMetaResultadoServiceRepo pddMetaResultadoServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pdd
	 */
	@Autowired
	IPddServiceRepo pddServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddNivel
	 */
	@Autowired
	IPddNivelServiceRepo pddNivelServiceRepo;

	/**
	 * Inyeccion del repo de la entidad PddPrbValoracion
	 */
	@Autowired
	IPddPrbValoracionServiceRepo pddPrbValoracionServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddObrasConcretas
	 */
	@Autowired
	IObraConcretaServiceRepo pddObraConcretaServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddProblematica
	 */
	@Autowired
	IPddProblematicaServiceRepo pddProblematicaServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pdl
	 */
	@Autowired
	IPdlServiceRepo pdlServiceRepo;

	@Autowired
	IPddNivelAtributoServiceRepo pddNivelAtributoServiceRepo;

	@Autowired
	IPotServiceRepo potServiceRepo;
	/**
	 * Inyección del repo de nivel PddNivelAtribEntPpiServiceRepo
	 */
	@Autowired
	IPddNivelAtribEntPpiServiceRepo pddNivelAtribEntPpiServiceRepo;

	@Autowired
	IPotNivelServiceRepo potNivelServiceRepo;

	@Autowired
	IPotObraServiceRepo potObraServiceRepo;

	@Autowired
	IPotObraEntidadServiceRepo potObraEntidadServiceRepo;

	@Autowired
	IPotInstrumentoServiceRepo potInstrumentoServiceRepo;

	@Autowired
	IPdlNivelAtributoServiceRepo pdlNivelAtributoServiceRepo;

	@Autowired
	IPddMrPdlServiceRepo pddMrPdlServiceRepo;

	@Autowired
	IHisPddMetaProductoServiceRepo iHisPddMetaProductoServiceRepo;

	/*-------------------------------------------MAPPERS-------------------------------*/

	/**
	 * Inyeccion del repo de la entidad pddPrbPoblacion
	 */
	@Autowired
	IPddPrbPoblacionServiceRepo poblacionServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddIndicador
	 */
	@Autowired
	IPddIndicadorServiceRepo pddIndicadorServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddHisIndicador
	 */
	@Autowired
	IHisPddIndicadorServiceRepo hisPddIndicadorServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddHisMetaProducto
	 */
	@Autowired
	IHisPddMetaProductoServiceRepo hisPddMetaProductoServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddPrbIndicador
	 */
	@Autowired
	IPddPrbIndicadorServiceRepo pddPrbIndicadorServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddMpAnualizar
	 */
	@Autowired
	IPddMpAnualizarRepo pddMpAnualizarServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pddMpIndicador
	 */
	@Autowired
	IPddMpIndicadorServiceRepo pddMpIndicadorServiceRepo;


	/**
	 * Inyeccion del repo de la entidad pddMetaProducto
	 */
	@Autowired
	IPddMetaProductoServiceRepo pddMetaProductoServiceRepo;

	/**
	 * Inyeccion del repo de la entidad pdlNivel
	 */
	@Autowired
	IPdlNivelServiceRepo pdlNivelServiceRepo;

	/**
	 * Inyeccion del mapper de la entidad CompromisoEstrategico
	 */
	@Autowired
	CompromisoEstrategicoMapper compromisoEstrategicoMapper;

	/**
	 * Inyeccion del mapper de la entidad hisVPddCompromiso
	 */
	@Autowired
	HisVPddCompromisoMapper hisVPddCompromisoMapper;

	/**
	 * Inyeccion del mapper de la entidad PddCompetenciaAsociada
	 */
	@Autowired
	PddCompetenciaAsociadaMapper pddCompetenciaAsociadaMapper;

	/**
	 * Inyeccion del mapper de la entidad PddCompromiso
	 */
	@Autowired
	PddCompromisoMapper pddCompromisoMapper;

	/**
	 * Inyeccion del mapper de la entidad pddCompromisoEspecifico
	 */
	@Autowired
	PddCompromisoEspecificoMapper pddCompromisoEspecifocMapper;

	/**
	 * Inyeccion del mapper de la entidad pdd
	 */
	@Autowired
	PddMapper pddMapper;

	/**
	 * Inyeccion del mapper de la entidad pddNivel
	 */
	@Autowired
	PddNivelMapper pddNivelMapper;

	/**
	 * Inyeccion del mapper de la entidad pddMeta
	 */
	@Autowired
	PddMetaMapper pddMetaMapper;

	/**
	 * Inyeccion del mapper de la entidad PddMetaRasultado
	 */
	@Autowired
	PddMetaResultadoMapper pddMetaResultadoMapper;

	/**
	 * Inyeccion del mapper de la entidad pddObraConcreta
	 */
	@Autowired
	PddObraConcretaMapper pddObraConcretamapper;

	/**
	 * Inyeccion del mapper de la entidad pddPrbValoracion
	 */
	@Autowired
	PddPrbValoracionMapper pddPrbValoracionMapper;

	/**
	 * Inyeccion del mapper de la entidad pddProblematica
	 */
	@Autowired
	PddProblematicaMapper pddProblematicaMapper;

	/**
	 * Inyeccion del mapper de la entidad pdl
	 */
	@Autowired
	PdlMapper pdlMapper;

	/**
	 * Inyeccion del mapper de la entidad pdlNivel
	 */
	@Autowired
	PdlNivelMapper pdlNivelMapper;

	/**
	 * Inyeccion del mapper de la entidad poblacion
	 */
	@Autowired
	PddPrbPoblacionMapper poblacionMapper;

	/**
	 * Inyeccion del mapper de la entidad pddPrbIndicador
	 */
	@Autowired
	PddPrbIndicadorMapper pddPrbIndicadorMapper;

	/**
	 * Inyeccion del mapper de la entidad pddIndicador
	 */
	@Autowired
	PddIndicadorMapper pddIndicadorMapper;

	@Autowired
	PddNivelAtribEntPpiMapper pddNivelAtribEntPpiMapper;

	@Autowired
	PotMapper potMapper;

	@Autowired
	PddMpIndicadorMapper pddMpIndicadorMapper;

	@Autowired
	PotRamaMapper potRamaMapper;

	@Autowired
	IPotRamaServiceRepo potRamaServiceRepo;

	@Autowired
	PddNivelAtributoMapper pddNivelAtributoMapper;

	@Autowired
	PotObraMapper potObraMapper;

	@Autowired
	PddMRIndicadorMapper pddMRIndicadorMapper;

	@Autowired
	IPddMRIndicadorServiceRepo pddMRIndicadorServiceRepo;

	@Autowired
	PddMetaProductoMapper pddMetaProductoMapper;

	@Autowired
	PotNivelMapper potNivelMapper;

	@Autowired
	PotObraEntidadMapper potObraEntidadMapper;

	@Autowired
	PotInstrumentoMapper potInstrumentoMapper;

	@Autowired
	PdlNivelAtributoMapper pdlNivelAtributoMapper;

	@Autowired
	PddMpEntidadMapper pddMpEntidadMapper;

	@Autowired
	IPddMpEntidadServiceRepo pddMpEntidadServiceRepo;

	@Autowired
	PddRangoPonderacionMapper pddRangoPonderacionMapper;

	@Autowired
	IPddRangoPonderacionServiceRepo pddRangoPonderacionServiceRepo;

	@Autowired
	IPddMpIndicadorEntidadServiceRepo pddMpIndicadorEntidadServiceRepo;

	@Autowired
	IHisPddIndicadorEntidadServiceRepo pddIndicadorEntidadServiceRepo;

	@Autowired
	HisPddIndicadorEntidadServiceRepo hisPddIndicadorEntidadServiceRepo;

	@Autowired
	PddMpIndicadorEntidadMapper pddMpIndicadorEntidadMapper;

	@Autowired
	IPddPoliticaPublicaServiceRepo pddPoliticaPublicaServiceRepo;

	@Autowired
	PddPoliticaPublicaMapper pddPoliticaPublicaMapper;

	@Autowired
	PddMpAnualizarMapper pddMpAnualizarMapper;

	@Autowired
	IPddMpAnualizarServiceRepo pddMpAnualizarServiceRepoR;

	@Autowired
	PddTechoHaciendaMapper pddTechoHaciendaMapper;

	@Autowired
	IPddTechoHaciendaServiceRepo pddTechoHaciendaRepo;

	// Inyecciones del historial

	@Autowired
	HisVPddMapper hisVPddMapper;

	@Autowired
	IHisVPddServiceRepo iHisVPddServiceRepo;

	@Autowired
	IHisVPddCompromisoServiceRepo iHisVPddCompromisoServiceRepo;

	@Autowired
	HisVPddCompromisoEspecificoMapper hisVPddCompromisoEspecificoMapper;

	@Autowired
	IHisVPddCompromisoEspecificoServiceRepo iHisVPddCompromisoEspecificoServiceRepo;

	@Autowired
	HisVPddEntidadPotAnualizaMapper hisVPddEntidadPotAnualizaMapper;

	@Autowired
	IHisVPddEntidadPotAnualizaServiceRepo iHisVPddEntidadPotAnualizaServiceRepo;

	@Autowired
	IHisVPddIndicadorServiceRepo iHisVPddIndicadorServiceRepo;

	@Autowired
	HisVPddIndicadorMapper hisVPddIndicadorMapper;

	@Autowired
	IHisVPddMetaServiceRepo iHisVPddMetaServiceRepo;

	@Autowired
	HisVPddMetaMapper hisVPddMetaMapper;

	@Autowired
	IHisVPddMetaProductoServiceRepo iHisVPddMetaProductoServiceRepo;

	@Autowired
	HisVPddMetaProductoMapper hisVPddMetaProductoMapper;

	@Autowired
	IHisVPddMetaResultadoServiceRepo iHisVPddMetaResultadoServiceRepo;

	@Autowired
	HisVPddMetaResultadoMapper hisVPddMetaResultadoMapper;

	@Autowired
	IHisVPddMpAnualizarServiceRepo iHisVPddMpAnualizarServiceRepo;

	@Autowired
	HisVPddMpAnualizarMapper hisVPddMpAnualizarMapper;

	@Autowired
	IHisVPddMpEntidadServiceRepo iHisVPddMpEntidadServiceRepo;

	@Autowired
	HisVPddMpEntidadMapper hisVPddMpEntidadMapper;

	@Autowired
	IHisVPddMpEntidadAnualizarServiceRepo iHisVPddMpEntidadAnualizarServiceRepo;

	@Autowired
	HisVPddMpEntidadAnualizarMapper hisVPddMpEntidadAnualizarMapper;

	@Autowired
	IHisVPddMpEntidadPotServiceRepo iHisVPddMpEntidadPotServiceRepo;

	@Autowired
	HisVPddMpEntidadPotMapper hisVPddMpEntidadPotMapper;

	@Autowired
	IHisVPddMpIndicadorServiceRepo iHisVPddMpIndicadorServiceRepo;

	@Autowired
	HisVPddMpIndicadorMapper hisVPddMpIndicadorMapper;

	@Autowired
	IHisVPddNivelServiceRepo iHisVPddNivelServiceRepo;

	@Autowired
	HisVPddNivelMapper hisVPddNivelMapper;

	@Autowired
	IHisVPddNivelAtributoServiceRepo iHisVPddNivelAtributoServiceRepo;

	@Autowired
	HisVPddNivelAtributoMapper hisVPddNivelAtributoMapper;

	@Autowired
	IHisVPddObraConcretaServiceRepo iHisVPddObraConcretaServiceRepo;

	@Autowired
	HisVPddObraConcretaMapper hisVPddObraConcretaMapper;

	@Autowired
	IHisVPddPrbIndicadorServiceRepo iHisVPddPrbIndicadorServiceRepo;

	@Autowired
	HisVPddPrbIndicadorMapper hisVPddPrbIndicadorMapper;

	@Autowired
	IHisVPddPrbPoblacionServiceRepo iHisVPddPrbPoblacionServiceRepo;

	@Autowired
	HisVPddPrbPoblacionMapper hisVPddPrbPoblacionMapper;

	@Autowired
	IHisVPddPrbValoracionServiceRepo iHisVPddPrbValoracionServiceRepo;

	@Autowired
	HisVPddPrbValoracionMapper hisVPddPrbValoracionMapper;

	@Autowired
	IHisVPddProblematicaServiceRepo iHisVPddProblematicaServiceRepo;

	@Autowired
	HisVPddProblematicaMapper hisVPddProblematicaMapper;

	@Autowired
	IHisVPddTechoHaciendaServiceRepo iHisVPddTechoHaciendaServiceRepo;

	@Autowired
	HisVPddTechoHaciendaMapper hisVPddTechoHaciendaMapper;

	@Autowired
	IHisVPotObraServiceRepo iHisVPotObraServiceRepo;

	@Autowired
	HisVPotObraMapper hisVPotObraMapper;

	@Autowired
	IPddMpEntidadAnualizarServiceRepo pddMpEntidadAnualizarServiceRepo;

	@Autowired
	PddMpEntidadAnualizarMapper pddMpEntidadAnualizarMapper;

	@Autowired
	PddMpEntidadPotAnualizaMapper pddMpEntidadPotAnualizaMapper;

	@Autowired
	IPddMpEntidadPotAnualizaServiceRepo pddMpEntidadPotAnualizaServiceRepo;

	@Autowired
	PddMpEntidadPotMapper pddMpEntidadPotMapper;

	@Autowired
	IPddMpEntidadPotServiceRepo pddMpEntidadPotServiceRepo;

	@Autowired
	PddNivelAtribPpiMapper pddNivelAtribPpiMapper;

	@Autowired
	IPddNivelAtribPpiServiceRepo pddNivelAtribPpiServiceRepo;
	@Autowired
	PddAjusteConcejoMapper pddAjusteConcejoMapper;

	@Autowired
	IPddAjusteConcejoServiceRepo pddAjusteConcejoServiceRepo;

	@Autowired
	PddTemaTransversalMapper pddTemaTransversalMapper;

	@Autowired
	IPddTemaTransversalServiceRepo pddTemaTransversalServiceRepo;

	@Autowired
	PddSubtemaTransversalMapper pddSubtemaTransversalMapper;

	@Autowired
	IPddSubtemaTransversalServiceRepo pddSubtemaTransversalServiceRepo;

	@Autowired
	PddSubtemaEntidadMapper pddSubtemaEntidadMapper;

	@Autowired
	IPddSubtemaEntidadServiceRepo pddSubtemaEntidadServiceRepo;

	@Autowired
	PddMpIndicadorAnualizarMapper pddMpIndicadorAnualizarMapper;

	@Autowired
	IPddMpIndicadorAnualizarServiceRepo pddMpIndicadorAnualizarServiceRepo;

	@Autowired
	IPddEntArmonizacionServiceRepo pddEntArmonizacionServiceRepo;

	@Autowired
	PddEntArmonizacionMapper pddEntArmonizacionMapper;

	@Autowired
	IPddArmonizacionProyServiceRepo pddArmonizacionProyServiceRepo;

	@Autowired
	PddArmonizacionProyMapper pddArmonizacionProyMapper;

	@Autowired
	PddMetaResultadoSegMapper pddMetaResultadoSegMapper;

	@Autowired
	IPddMetaResultadoSegServiceRepo iPddMetaResultadoSegServiceRepo;

	@Autowired
	PddMrIndicadorSegMapper pddMrIndicadorSegMapper;

	@Autowired
	IPddMrIndicadorSegServiceRepo iPddMrIndicadorSegServiceRepo;

	@Autowired
	PddProyectoSgrMapper pddProyectoSgrMapper;

	@Autowired
	IPddProyectoSgrServiceRepo iPddProyectoSgrServiceRepo;

	@Autowired
	PddProyectoSgrAvanceMapper pddProyectoSgrAvanceMapper;

	@Autowired
	IPddProyectoSgrAvanceServiceRepo iPddProyectoSgrAvanceServiceRepo;

	@Autowired
	PddMetaProductoSegMapper pddMetaProductoSegMapper;

	@Autowired
	IPddMetaProductoSegServiceRepo iPddMetaProductoSegServiceRepo;
	
	@Autowired
	IPddProblematicaSubLocalServiceRepo pddProblematicaSubLocalServiceRepo;
	
	@Autowired
	PddProblematicaSubLocalMapper pddProblematicaSubLocalMapper;
	
	@Autowired
	IPddProblematiLzUpzUprServiceRepo pddProblematiLzUpzUprServiceRepo;
	
	@Autowired
	PddProblematiLzUpzUprMapper pddProblematiLzUpzUprMapper;

	/*-------------------------------------------REPORTES-------------------------------*/

	@Autowired
	IReportsComponentServiceRepo iReportsComponentServiceRepo;

	@Autowired
	PddMrPdlMapper pddMrPdlMapper;

	@Autowired
	IPddServiceRepo pddRepo;
	
	@Autowired
	PotProyectoInstrumentoMapper potProyectoInstrumentoMapper;
	
	@Autowired
	IPotProyectoInstrumentoServiceRepo potProyectoInstrumentoRepo;

	@Autowired
	IReglaNegocioLsServiceRepo reglaNegocioLsServiceRepo;

}
