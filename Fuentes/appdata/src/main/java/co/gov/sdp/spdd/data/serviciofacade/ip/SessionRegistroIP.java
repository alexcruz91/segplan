package co.gov.sdp.spdd.data.serviciofacade.ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddEntArmonizacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrIndicadorSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribEntPpiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribPpiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematiLzUpzUprDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaSubLocalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProyectoSgrAvanceDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddRangoPonderacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotObraEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddCompromiso;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;
import co.gov.sdp.spdd.data.model.ip.PddProblematica;

/**
 * Clase que representa el Facade para el servicio Registrar del modulo IP
 * 
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Component
public class SessionRegistroIP extends SessionIP implements Serializable {

	/**
	 * Metodo que permite guardar un compromisoEstrategico en BD
	 * @param compromisoEstrategicoDTO objeto de tipo CompromisoEstrategicoDTO que contiene la informacion para guardar
	 * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion que se guardo
	 */
	public CompromisoEstrategicoDTO guardarCompromisoEstrategico(CompromisoEstrategicoDTO compromisoEstrategicoDTO) {

		return compromisoEstrategicoMapper.compromisoEstrategicoEntityToDTO(compromisoEstrategicoServiceRepo
				.guardar(compromisoEstrategicoMapper.compromisoEstrategicoDTOToEntity(compromisoEstrategicoDTO)));
	}

	/**
	 * Metodo que permite guardar un pdd en BD
	 * @param pddDTO objeto de tipo PddDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddDTO guardarPdd(PddDTO pddDTO) throws SpddExceptions {

		return pddMapper.pddEntityToDTO(pddServiceRepo.guardar(pddMapper.pddDTOToEntity(pddDTO)));
	}

	/**
	 * Metodo que permite guarda un pdd nivel en BD
	 * @param pddNivelDTO objeto de tipo PddNivelDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddNivelDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddNivelDTO guardarPddNivel(PddNivelDTO pddNivelDTO) throws SpddExceptions {
		return pddNivelMapper
				.pddNivelEntityToDTO(pddNivelServiceRepo.guardar(pddNivelMapper.pddNivelDTOToEntity(pddNivelDTO)));
	}

	/**
	 * Metodo que permite guardar un PddCompetenciaAsociada en BD
	 * @param pddCompetenciaDTO objeto de tipo PddCompetenciaAsociadaDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddCompetenciaAsociadaDTO guardarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO pddCompetenciaDTO)
			throws SpddExceptions {
		return pddCompetenciaAsociadaMapper.pddCompetenciaAsociadaEntityToDTO(pddCompetenciaAsociadaServiceRepo
				.guardar(pddCompetenciaAsociadaMapper.pddCompetenciaAsociadaDTOToEntity(pddCompetenciaDTO)));
	}

	/**
	 * Metodo que permite guardar un pddCompromisoEspecifico en BD
	 * @param pddCompromisoEspecificoDTO objeto de tipo PddCompromisoEspecificoDTO que contiene la informacion para
	 *                                   guardar
	 * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddCompromisoEspecificoDTO guardarPddCompromisoEspecifico(
			PddCompromisoEspecificoDTO pddCompromisoEspecificoDTO) throws SpddExceptions {
		return pddCompromisoEspecifocMapper.pddCompromisoEspecificoEntityToDTO(pddCompromisoEspecificoServiceRepo
				.guardar(pddCompromisoEspecifocMapper.pddCompromisoEspecificoDTOToEntity(pddCompromisoEspecificoDTO)));
	}

	/**
	 * Metodo que permite guardar Pdd Meta
	 * @param peticion Objeto de tipo PddMetaDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMetaDTO guardarPddMeta(PddMetaDTO peticion) throws SpddExceptions {
		return pddMetaMapper.pddMetaEntityToDTO(pddMetaServiceRepo.guardar(pddMetaMapper.pddMetaDTOToEntity(peticion)));

	}

	/**
	 * Metodo que permite guarda una PddMetaResultado en BD
	 * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la inforamcion para guardar
	 * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMetaResultadoDTO guardarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions {
		return pddMetaResultadoMapper.pddMetaResultadoEntityToDTO(
				pddMetaResultadoServiceRepo.guardar(pddMetaResultadoMapper.pddMetaResultadoDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar Prb Poblacion
	 * @param peticion objeto de tipo PddPrbPoblacionDTO que contiene la inforamcion para guardar
	 * @return un objeto de tipo PddPrbPoblacionDTO con la informacion guardada
	 */
	public PddPrbPoblacionDTO guardarPrbPoblacion(PddPrbPoblacionDTO peticion) {
		return poblacionMapper
				.poblacionEntityToDTO(poblacionServiceRepo.guardar(poblacionMapper.poblacionDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar Obra Concreta
	 * @param peticion objeto de tipo PddObraConcretaDTO que contiene la inforamcion para guardar
	 * @return un objeto de tipo PddObraConcretaDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddObraConcretaDTO guardarObraConcreta(PddObraConcretaDTO peticion) throws SpddExceptions {
		return pddObraConcretamapper.pddObraConcretaEntityToDTO(
				pddObraConcretaServiceRepo.guardar(pddObraConcretamapper.pddObraConcretaDTOToEntity(peticion)));

	}

	/**
	 * Metodo que permite guardar un PddCompromiso en BD
	 * @param pddCompromisoDTO objeto de tipo PddCompromisoDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddCompromisoDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddCompromisoDTO guardadPddCompromiso(PddCompromisoDTO pddCompromisoDTO) throws SpddExceptions {
		PddCompromiso pddCompromiso = pddCompromisoMapper.pddCompromisoDTOToEntity(pddCompromisoDTO);
		return pddCompromisoMapper.pddCompromisoEntityToDTO(pddCompromisoServiceRepo.guardar(pddCompromiso));
	}

	/**
	 * Método que permite guardar un PDDProblematica en DB.
	 * @param pddProblematicaDTO Objeto de tipo PddProblematica con la información a guardar.
	 * @return un objeto de tipo PddProblematicaDTO con la información que se guardo.
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddProblematicaDTO guardarPddProblematica(PddProblematicaDTO pddProblematicaDTO) throws SpddExceptions {
		PddProblematica pddProblematica = pddProblematicaMapper.pddProblematicaDTOToEntity(pddProblematicaDTO);
		return pddProblematicaMapper.pddProblematicaEntityToDTO(pddProblematicaServiceRepo.guardar(pddProblematica));
	}

	/**
	 * Metodo que permite guardar un PddPrbValoracion en BD
	 * @param pddPrbValoracionDTO objeto de tipo PddPrbValoracionDTO que contiene la informacion para guardar.
	 * @return un objeto de tipo PddPrbValoracionDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddPrbValoracionDTO guardarPddPrbValoracion(PddPrbValoracionDTO pddPrbValoracionDTO) throws SpddExceptions {
		PddPrbValoracion pddPrbValoracion = pddPrbValoracionMapper.pddPrbValoracionDTOToEntity(pddPrbValoracionDTO);
		PddPrbValoracion pddPrbValoracionGuardadaa = pddPrbValoracionServiceRepo.guardar(pddPrbValoracion);
		return pddPrbValoracionMapper.pddPrbValoracionEntityToDTO(pddPrbValoracionGuardadaa);
	}

	/**
	 * Metodo que permite guardar Pdd Prb Indicador
	 * @param peticion Objeto de tipo PddPrbIndicadorDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddPrbIndicadorDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddPrbIndicadorDTO guardarPddPrbIndicador(PddPrbIndicadorDTO peticion) throws SpddExceptions {
		return pddPrbIndicadorMapper.prbIndicadorEntityToDTO(
				pddPrbIndicadorServiceRepo.guardar(pddPrbIndicadorMapper.prbIndicadorDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un PddIndicador en BD
	 * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddIndicadorDTO guardarPddIndicador(PddIndicadorDTO peticion) throws SpddExceptions {
		return pddIndicadorMapper.pddIndicadorEntityToDTO(
				pddIndicadorServiceRepo.guardar(pddIndicadorMapper.pddIndicadorDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un pot en la bd
	 * @param peticion objeto de tipo PotDTO que contiene la información paraguardar
	 * @return un objeto de tipo PotDTO con la información que se guardo
	 */
	public PotDTO guardarPot(PotDTO peticion) {
		return potMapper.potEntityToDTO(potServiceRepo.guardar(potMapper.potDTOToEntity(peticion)));
	}

	/**
	 * metodo que permite guarda una rama del pot en la bd
	 * @param peticion objeto de tipo PotRamaDTO que contiene la información para guardar
	 * @return un objeto de tipo PotRamaDTO con la información que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PotRamaDTO guardarRamaPot(PotRamaDTO peticion) throws SpddExceptions {
		return potRamaMapper.potRamaEntityToDTO(potRamaServiceRepo.guardar(potRamaMapper.potRamaDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un pdl en BD
	 * @param pdlDTO objeto de tipo PdlDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PdlDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PdlDTO guardarPdl(PdlDTO pdlDTO) throws SpddExceptions {
		return pdlMapper.pdlEntityToDTO(pdlServiceRepo.guardar(pdlMapper.pdlDTOToEntity(pdlDTO)));
	}

	/**
	 * Metodo que permite guarda un pdl nivel en BD
	 * @param pdlNivelDTO objeto de tipo PdlNivelDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PdlNivelDTO con la informacion que se guardo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PdlNivelDTO guardarPdlNivel(PdlNivelDTO pdlNivelDTO) throws SpddExceptions {
		return pdlNivelMapper
				.pdlNivelEntityToDTO(pdlNivelServiceRepo.guardar(pdlNivelMapper.pdlNivelDTOToEntity(pdlNivelDTO)));
	}

	/**
	 * Metodo que permite guardar un PddNivelAtributo en BD
	 * @param pddNivelAtributoDTO objeto de tipo PddNivelAtributoDTO que contiene la informacion a guardar
	 * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se guardo
	 */
	public PddNivelAtributoDTO guardarPddNivelAtributo(PddNivelAtributoDTO pddNivelAtributoDTO) {
		return pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(pddNivelAtributoServiceRepo
				.guardar(pddNivelAtributoMapper.pddNivelAtributoDTOToEntity(pddNivelAtributoDTO)));

	}

	/**
	 * Metodo que guardar un meta indicador
	 * @param peticion objeto de tipo PddMRIndicadorDTO que contiene la información para guardar
	 * @return un objeto de tipo PddMRIndicadorDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMRIndicadorDTO guardarIndicadorMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions {
		return pddMRIndicadorMapper.mRIndicadorEntityToDTO(
				pddMRIndicadorServiceRepo.guardar(pddMRIndicadorMapper.mRIndicadorDTOToEntity(peticion)));
	}

	/**
	 * Metodo que guardar guardar Meta Producto
	 * @param peticion objeto de tipo PddMetaProductoDTO que contiene la información para guardar
	 * @return un objeto de tipo PddMetaProductoDTO con la ifnromacin correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMetaProductoDTO guardarMetaProducto(PddMetaProductoDTO peticion) throws SpddExceptions {
		return pddMetaProductoMapper.metaProductoEntityToDTO(
				pddMetaProductoServiceRepo.guardar(pddMetaProductoMapper.metaProductoDTOToEntity(peticion)));
	}


	/**
	 * Metodo que permite guardar un nivel de un pot
	 * @param peticion objeto de tipo NivelPotDTO con la información necesaria para guardar un nivel
	 * @return objeto de tipo NivelPotDTo con la información que se registro
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PotNivelDTO guardarNivelDTO(PotNivelDTO peticion) throws SpddExceptions {
		return potNivelMapper
				.PotNivelEntityToDTO(potNivelServiceRepo.guardar(potNivelMapper.PotNivelDTOToEntity(peticion)));

	}

	/**
	 * Metodo que permite guardar Indicador Meta Producto
	 * @param peticion objeto de tipo PddMpIndicadorDTO con la información necesaria para guardar un nivel
	 * @return objeto de tipo PddMpIndicadorDTO con la información que se registro
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpIndicadorDTO guardarIndicadorMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions {

		return pddMpIndicadorMapper.mpIndicadorEntityToDTO(
				pddMpIndicadorServiceRepo.guardar(pddMpIndicadorMapper.mpIndicadorDTOToEntity(peticion)));
	}

	public void agregarRegistrosHistoricosIndicadorMetaProducto(Long idMetaProdInd,Float ponderacion){
		hisPddIndicadorServiceRepo.agregarRegistrosHistoricosIndicadorMetaProducto(idMetaProdInd,ponderacion);
	}

	public void agregarRegistrosHistoricosMetaProducto(Long idMetaProducto, Float ponderacion, Float magnitud){
		hisPddMetaProductoServiceRepo.agregarRegistrosHistoricosMetaProducto(idMetaProducto,ponderacion,magnitud);
	}


	public void actualizarPonderacionHisPddIndicador(Long idIndicador, Float ponderacion, String anioVigente) throws  SpddExceptions{
		hisPddIndicadorServiceRepo.actualizarPonderacionHisPddIndicador(idIndicador, ponderacion, anioVigente);
	}

	/**
	 * Metodo que permite guardar una PotObra en BD
	 * @param potObraDTO objeto de tipo PotObraDTO con la informacion a guardar
	 * @return un objeto de tipo PotObraDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PotObraDTO guardarPotObra(PotObraDTO potObraDTO) throws SpddExceptions {
		return potObraMapper
				.potObraEntityToDTO(potObraServiceRepo.guardar(potObraMapper.potObraDTOToEntity(potObraDTO)));
	}

	/**
	 * Metodo que permite guardar una PotObraEntidad en BD
	 * @param potObraEntidadDTO objetio de tipo PotObraEntidadDTO con la informacion a guardar.
	 * @return un objeto de tipo PotOBraEntidadDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PotObraEntidadDTO guardarPotObraEntidad(PotObraEntidadDTO potObraEntidadDTO) throws SpddExceptions {
		return potObraEntidadMapper.potObraEntidadEntityToDTO(
				potObraEntidadServiceRepo.guardar(potObraEntidadMapper.potObraEntidadDTOToEntity(potObraEntidadDTO)));
	}

	/**
	 * Metodo que permite guardar una potInstrumento en BD
	 * @param potInstrumentoDTO objeto de tipo PotInstrumentoDTO con la informacion a guardar.
	 * @return un objeto de tipo PotInstrumentoDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PotInstrumentoDTO guardarPotInstrumento(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions {
		return potInstrumentoMapper.potInstrumentoEntityToDTO(
				potInstrumentoServiceRepo.guardar(potInstrumentoMapper.potInstrumentoDTOToEntity(potInstrumentoDTO)));
	}

	/**
	 * Metodo que permite guardar una PdlNivelAtributo en BD
	 * @param pdlNivelAtributoDTO objeto de tipo PdlNivelAtributoDTO con la informacion a guardar
	 * @return un objeto de tipo PdlNivelAtributoDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PdlNivelAtributoDTO guardarPdlNivelAtributo(PdlNivelAtributoDTO pdlNivelAtributoDTO) throws SpddExceptions {
		return pdlNivelAtributoMapper.pdlNivelAtributoEntityToDTO(pdlNivelAtributoServiceRepo
				.guardar(pdlNivelAtributoMapper.pdlNivelAtributoDTOToEntity(pdlNivelAtributoDTO)));

	}

	/**
	 * Metodo que permite guardar Mp Entidad
	 * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddMpEntidadDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpEntidadDTO guardarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions {
		return pddMpEntidadMapper.mPEntidadEntityToDTO(
				pddMpEntidadServiceRepo.guardar(pddMpEntidadMapper.mPEntidadDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite registrar Indicador Entidad Meta Producto
	 * @param peticion peticion objeto de tipo PddMpIndicadorEntidadDTO que contiene la informacion para registrar
	 * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpIndicadorEntidadDTO registrarIndicadorEntidadMetaProducto(PddMpIndicadorEntidadDTO peticion)
			throws SpddExceptions {
		return pddMpIndicadorEntidadMapper.indicadorEntidadEntityToDTO(pddMpIndicadorEntidadServiceRepo
				.guardar(pddMpIndicadorEntidadMapper.indicadorEntidadDTOToEntity(peticion)));
	}

	public void actualizarHistoricoIndicadorEntidad(Long idIndicadorEntidad, Float magnitud, String anioVigente) throws SpddExceptions{
		hisPddIndicadorEntidadServiceRepo.actualizarPonderacionHisPddIndicadorEntidad(idIndicadorEntidad, magnitud, anioVigente);
	}

	public void agregarRegistrosHistoricosIndicadorEntidad(Long idMpIndEntidad, Float magnitud) throws SpddExceptions {
		hisPddIndicadorEntidadServiceRepo.agregarRegistrosHistoricosIndicadorEntidad(idMpIndEntidad,magnitud);
	}

	/**
	 * Metodo que permite guardar una PddRangoPonderacion en BD
	 * @param peticion objeto de tipo PddRangoPonderacionDTO con la informacion a guardar
	 * @return un objeto de tipo PddRangoPonderacionDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddRangoPonderacionDTO guardarPddRangoPonderacion(PddRangoPonderacionDTO peticion) throws SpddExceptions {
		return pddRangoPonderacionMapper.ppdRangoPonderacionEntityToDTO(pddRangoPonderacionServiceRepo
				.guardar(pddRangoPonderacionMapper.ppdRangoPonderacionDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite modificar Pdd Problematica
	 * @param pddProblematicaDTO Objeto de tipo PddProblematicaDTO con la información a modificar.
	 * @return un objeto de tipo PddProblematicaDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddProblematicaDTO modificarPddProblematica(PddProblematicaDTO pddProblematicaDTO) throws SpddExceptions {
		return pddProblematicaMapper.pddProblematicaEntityToDTO(pddProblematicaServiceRepo
				.guardar(pddProblematicaMapper.pddProblematicaDTOToEntity(pddProblematicaDTO)));
	}

	/**
	 * Metodo que permite guardar un PddMpAnualiza
	 * @param pddMpAnualizarDTO objeto de tipo PddMpAnualizarDTO con la informacion a guardar
	 * @return un objeto de tipo pddMpAnualizarDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpAnualizarDTO guardarPddMpAnualiza(PddMpAnualizarDTO pddMpAnualizarDTO) throws SpddExceptions {
		return pddMpAnualizarMapper.pddAnualizarEntityToDTO(
				pddMpAnualizarServiceRepoR.guardar(pddMpAnualizarMapper.pddAnualizarDTOToEntity(pddMpAnualizarDTO)));
	}

	/**
	 * Metodo que permite guardar un techoHacienda
	 * @param peticion objeto de tipo PddTechoHaciendaDTO con la informacion a registrar
	 * @return un objeto de tipo PddTechoHaciendaDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddTechoHaciendaDTO registrarTechoHacienda(PddTechoHaciendaDTO peticion) throws SpddExceptions {
		return pddTechoHaciendaMapper.pddTechoHaciendaEntityToDTO(
				pddTechoHaciendaRepo.guardar(pddTechoHaciendaMapper.pddTechoHaciendaDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite registrar el historico del plan de desarrollo
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
	 * @param version 		   String que representa la version
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void registrarHistorico(Long idPlanDesarrollo, String version) throws SpddExceptions {
		iHisVPddServiceRepo.guardarHistorico(idPlanDesarrollo, version);
	}

	/**
	 * Metodo que permite restaurar una versión en las tablas originales
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
	 * @param version		   String que representa la version
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void copiaAPlanDeAccion(Long idPlanDesarrollo, String version) throws SpddExceptions {
		iHisVPddServiceRepo.copiaAPlanDeAccion(idPlanDesarrollo, version);
	}

	/**
	 * Metodo que permite guardar Pdd Mp Entidad Anualizar
	 * @param pddMpEntidadAnualizarDTO objeto de tipo PddMpEntidadAnualizarDTO con la informacion a guardar
	 * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpEntidadAnualizarDTO guardarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO)
			throws SpddExceptions {
		return pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarEntityToDTO(pddMpEntidadAnualizarServiceRepo
				.guardar(pddMpEntidadAnualizarMapper.pddMpEntidadAnualizarDTOToEntity(pddMpEntidadAnualizarDTO)));
	}

	/**
	 * Metodo que permite guardar Pdd Mp Entidad Pot
	 * @param peticion Objeto de tipo PddMpEntidadPotDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpEntidadPotDTO guardarPddMpEntidadPot(PddMpEntidadPotDTO peticion) throws SpddExceptions {
		return pddMpEntidadPotMapper.pddMpEntidadPotEntityToDTO(
				pddMpEntidadPotServiceRepo.guardar(pddMpEntidadPotMapper.pddMpEntidadPotDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar Pdd Ajuste Concejo
	 * @param pddAjusteConsejoDTO Objeto de tipo PddAjusteConcejoDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddAjusteConcejoDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddAjusteConcejoDTO guardarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO) throws SpddExceptions {
		return pddAjusteConcejoMapper.pddAjusteConsejoEntityToDTO(pddAjusteConcejoServiceRepo
				.guardar(pddAjusteConcejoMapper.pddAjusteConsejoDTOToEntity(pddAjusteConsejoDTO)));
	}

	/**
	 * Metodo que permite guardar Pdd Mp Ent Pot Anualiza
	 * @param pddMpEntidadPotAnualizaDTO Objeto de tipo PddMpEntidadPotAnualizaDTO que contiene la informacion para
	 *                                   guardar
	 * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion correspondiente
	 */
	public PddMpEntidadPotAnualizaDTO guardarPddMpEntPotAnualiza(
			PddMpEntidadPotAnualizaDTO pddMpEntidadPotAnualizaDTO) {

		return pddMpEntidadPotAnualizaMapper
				.pddMpEntidadPotAnualizarEntityToDTO(pddMpEntidadPotAnualizaServiceRepo.guardar(
						pddMpEntidadPotAnualizaMapper.pddMpEntidadPotAnualizarDTOToEntity(pddMpEntidadPotAnualizaDTO)));
	}

	/**
	 * Metodo que permite guardar Pdd Tema Transversal
	 * @param pddTemaTransversalDTO Objeto de tipo PddTemaTransversalDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddTemaTransversalDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddTemaTransversalDTO guardarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
			throws SpddExceptions {
		return pddTemaTransversalMapper.pddTemaTransversalEntityToDTO(pddTemaTransversalServiceRepo
				.guardar(pddTemaTransversalMapper.pddTemaTransversalDTOToEntity(pddTemaTransversalDTO)));
	}

	/**
	 * Metodo que permite guardar Pdd Subtema Tranversal
	 * @param pddSubtemaTransversalDTO Objeto de tipo PddSubtemaTransversalDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddSubtemaTransversalDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddSubtemaTransversalDTO guardarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
			throws SpddExceptions {
		return pddSubtemaTransversalMapper.pddSubtemaTransversalEntityToDTO(pddSubtemaTransversalServiceRepo
				.guardar(pddSubtemaTransversalMapper.pddSubtemaTransversalDTOToEntity(pddSubtemaTransversalDTO)));

	}

	/**
	 * Metodo que permite guardar Pdd Subtema Entidad
	 * @param pddSubtemaEntidadDTO Objeto de tipo PddSubtemaEntidadDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddSubtemaEntidadDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddSubtemaEntidadDTO guardarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
			throws SpddExceptions {
		return pddSubtemaEntidadMapper.pddSubtemaEntidadEntityToDTO(pddSubtemaEntidadServiceRepo
				.guardar(pddSubtemaEntidadMapper.pddSubtemaEntidadDTOToEntity(pddSubtemaEntidadDTO)));

	}

	/**
	 * Metodo que permite guardar Nivel Atrib Ppi
	 * @param peticion Objeto de tipo PddNivelAtribPpiDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddNivelAtribPpiDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddNivelAtribPpiDTO guardarNivelAtribPpi(PddNivelAtribPpiDTO peticion) throws SpddExceptions {
		return pddNivelAtribPpiMapper.pddNivelAtrPpiEntityToDTO(
				pddNivelAtribPpiServiceRepo.guardar(pddNivelAtribPpiMapper.pddNivelAtrPpiDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar Nivel Atrib Ent Ppi
	 * @param peticion Objeto de tipo PddNivelAtribEntPpiDTO que contiene la informacion para guardar
	 * @return un objeto de tipo PddNivelAtribEntPpiDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddNivelAtribEntPpiDTO guardarNivelAtribEntPpi(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions {
		return pddNivelAtribEntPpiMapper.pddNivelAtribEntPpiEntityToDTO(pddNivelAtribEntPpiServiceRepo
				.guardar(pddNivelAtribEntPpiMapper.pddNivelAtribEntPpiDTOToEntity(peticion)));
	}

	/**
	 * Metodo que pemrite guardar una meta resultada asociada a un pdlNivelAtributo en la BD
	 * @param pddMrPdlDTO objeto de tipo PddMrPdlDTO que contien la informacion a guardar
	 * @return un objeto de tipo PddMrPdlDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMrPdlDTO guardarPddMetaResultadoAPdl(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions {
		return pddMrPdlMapper
				.pddMrPdlEntityToDTO(pddMrPdlServiceRepo.guardar(pddMrPdlMapper.pddMrPdlDTOToEntity(pddMrPdlDTO)));
	}

	/**
	 * Metodo generico que permite guardar todos los metaProductos enviados como parametro
	 * @param lista Objeto de tipo PddMetaProductoDTO que contiene la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void guardarMetaProductos(List<PddMetaProductoDTO> lista) throws SpddExceptions {
		pddMetaProductoServiceRepo.guardarMetaProductos(pddMetaProductoMapper.metaDTOToEntities(lista));
	}

	/**
	 * Metodo generico que permite guardar todos los metaResultados enviados como parametro
	 * @param lista Objeto de tipo PddMetaResultadoDTO que contiene la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void guardarMetaResultados(List<PddMetaResultadoDTO> lista) throws SpddExceptions {
		pddMetaResultadoServiceRepo.guardarMetaResultados(pddMetaResultadoMapper.pddMetaResultadoDTOToEntities(lista));
	}

	/**
	 * Metodo generico que permite guardar todos los mpIndicadores enviados como parametro
	 * @param lista Objeto de tipo PddMpIndicadorDTO que contiene la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void guardarMpIndicadores(List<PddMpIndicadorDTO> lista) throws SpddExceptions {
		pddMpIndicadorServiceRepo.guardarMpIndicadores(pddMpIndicadorMapper.mpIndicadorDTOToEntities(lista));
	}

	/**
	 * Metodo que pemrite guardar Lista Pdd Armonizacion Proy
	 * @param peticion Objeto de tipo PddArmonizacionProyDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo GenericoDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO guardarListaPddArmonizacionProy(List<PddArmonizacionProyDTO> peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO(); 
				List<PddArmonizacionProyDTO> lista = pddArmonizacionProyMapper.pddArmonizacionProyEntitiesToDTO(
				pddArmonizacionProyServiceRepo
				.guardarListaPddArmonizacionProy(pddArmonizacionProyMapper.pddArmonizacionProyDTOToEntities(peticion)));
				respuesta.setLstObjectsDTO(new ArrayList<>(lista));
				return respuesta;
	}

	/**
	 * Metodo que permite guardar un PddEntArmonizacion
	 * @param peticion Objeto de tipo PddEntArmonizacionDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo PddEntArmonizacionDTO con la informacion guardada
	 */
	public PddEntArmonizacionDTO guardarPddEntArmonizacion(PddEntArmonizacionDTO peticion) {
		return pddEntArmonizacionMapper.pddEntArmonizacionEntityToDTO(pddEntArmonizacionServiceRepo
				.guardar(pddEntArmonizacionMapper.pddEntArmonizacionDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un pddMetaResultadoSeg
	 * @param peticion Objeto de tipo PddMetaResultadoSegDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo PddMetaResultadoSegDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMetaResultadoSegDTO guardarPddMetaResultadoSeg(PddMetaResultadoSegDTO peticion) throws SpddExceptions {
		return pddMetaResultadoSegMapper.pddMetaResultadoSegEntityToDTO(iPddMetaResultadoSegServiceRepo
				.guardar(pddMetaResultadoSegMapper.pddMetaResultadoSegDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un pddMrIndicadorSeg
	 * @param peticion Objeto de tipo PddMrIndicadorSegDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo PddMrIndicadorSegDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMrIndicadorSegDTO guardarPddMrIndicadorSeg(PddMrIndicadorSegDTO peticion) throws SpddExceptions {
		return pddMrIndicadorSegMapper.pddMrIndicadorSegEntityToDTO(iPddMrIndicadorSegServiceRepo
				.guardar(pddMrIndicadorSegMapper.pddMetaResultadoSegDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un pddProyectoSgrAvance
	 * @param peticion Objeto de tipo PddProyectoSgrAvanceDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo PddProyectoSgrAvanceDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO peticion) throws SpddExceptions {
		return pddProyectoSgrAvanceMapper.pddProyectoSgrAvanceEntityToDTO(iPddProyectoSgrAvanceServiceRepo
				.guardar(pddProyectoSgrAvanceMapper.pddProyectoSgrAvanceDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite registrar un PddArmonizacionProy
	 * @param peticion Objeto de tipo PddArmonizacionProyDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo PddArmonizacionProyDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddArmonizacionProyDTO guardarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions {
		return pddArmonizacionProyMapper.pddArmonizacionProyEntityToDTO(pddArmonizacionProyServiceRepo
				.guardar(pddArmonizacionProyMapper.pddArmonizacionProyDTOToEntity(peticion)));
	}

	/**
	 * Metodo que permite guardar un PddMetaProductoSegDTO
	 * @param peticion Objeto de tipo PddMetaProductoSegDTO que contiene la informacion correspondiente
	 * @return un objeto de tipo PddMetaProductoSegDTO con la informacion guardada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(PddMetaProductoSegDTO peticion) throws SpddExceptions {
		return pddMetaProductoSegMapper.pddMetaProductoSegEntityToDTO(iPddMetaProductoSegServiceRepo
				.guardar(pddMetaProductoSegMapper.pddMetaProductoSegDTOToEntity(peticion)));
	}
	
	/**
	 * Metodo que permite guardar un PddProblematicaSubLocalDTO
	 * @param pddProblematicaSubLocalDTO objeto de tipo PddProblematicaSubLocalDTO con la informacion a guardar
	 * @return un objeto de tipo PddProblematicaSubLocalDTO con la informacion guradada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddProblematicaSubLocalDTO guardarPddProblematicaSubLocal(PddProblematicaSubLocalDTO pddProblematicaSubLocalDTO) throws SpddExceptions{
		return pddProblematicaSubLocalMapper.pddProblematicaSubLocalEntityToDTO(pddProblematicaSubLocalServiceRepo.guardar(pddProblematicaSubLocalMapper.pddProblematicaSubLocalDTOToEntity(pddProblematicaSubLocalDTO)));
	}
	
	/**
	 * Metodo que permite guardar un PddProblematiLzUpzUprDTO
	 * @param pddProblematiLzUpzUprDTO objeto de tipo pddProblematiLzUpzUprDTO con la informacion a guardar
	 * @return un objeto de tipo pddProblematiLzUpzUprDTO con la informacion guradada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddProblematiLzUpzUprDTO guardarPddProblematiLzUpzUpr(PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTO) throws SpddExceptions{
		return pddProblematiLzUpzUprMapper.pddProblematiLzUpzUprEntityToDTO(pddProblematiLzUpzUprServiceRepo.guardar(pddProblematiLzUpzUprMapper.pddProblematiLzUpzUprDTOToEntity(pddProblematiLzUpzUprDTO)));
	}


}
