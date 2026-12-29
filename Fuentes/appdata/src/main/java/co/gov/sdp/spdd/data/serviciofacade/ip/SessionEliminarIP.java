package co.gov.sdp.spdd.data.serviciofacade.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Component;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPotAnualiza;
import co.gov.sdp.spdd.data.model.ip.PddProblematiLzUpzUpr;
import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;
import co.gov.sdp.spdd.data.model.ip.PotObraEntidad;

/**
 * Clase que representa el Facade para el servicio Eliminar del modulo IP
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Component
public class SessionEliminarIP extends SessionIP implements Serializable {

	/**
	 * Metodo que permite eliminar Pdd Meta
	 * @param id Long que representa el identificador
	 */
	public void eliminarPddMeta(Long id) {
		pddMetaServiceRepo.eliminar(id);
	}

	/**
	 * Metodo que permite eliminar Pdd Obra Concreta
	 * @param id Long que representa el identificador
	 */
	public void eliminarPddObraConcreta(Long id) {
		pddObraConcretaServiceRepo.eliminar(id);

	}

	/**
	 * Metodo que permite eliminar un pddCompromisoEspecifico por medio de su identificador
	 * @param idPddCompromisoEspecifico Long que representa el identificador del pddCompromisoEspecifico que se desea
	 *                                  eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddCompromisoEspecifico(Long idPddCompromisoEspecifico) throws SpddExceptions {
		pddCompromisoEspecificoServiceRepo.eliminar(idPddCompromisoEspecifico);
	}

	/**
	 * Metodo que permite eliminar Prb Poblacion
	 * @param idPoblacion Long que representa el identificador de la Poblacion
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPrbPoblacion(Long idPoblacion) throws SpddExceptions {

		poblacionServiceRepo.eliminar(idPoblacion);
	}

	/**
	 * Metodo que permite eliminar Prb Indicador
	 * @param idProbInd Long que representa el identificador de la PddPrbIndicador
	 */
	public void eliminarPrbIndicador(Long idProbInd) {
		pddPrbIndicadorServiceRepo.eliminar(idProbInd);
	}

	/**
	 * Metodo que permite eliminar Pdd Meta Resultado
	 * @param idMetaResultado Long que representa el identificador de la meta de resultado
	 */
	public void eliminarPddMetaResultado(Long idMetaResultado) {
		pddMetaResultadoServiceRepo.eliminar(idMetaResultado);
	}

	/**
	 * Metodo que permite eliminar Indicador Meta Resultado
	 * @param id Long que representa el identificador
	 */
	public void eliminarIndicadorMetaResultado(Long id) {
		pddMRIndicadorServiceRepo.eliminar(id);
	}

	/**
	 * Metodo que permite elminiar Meta Producto
	 * @param idMetaProducto Long que representa el id del meta producto
	 */
	public void eliminarMetaProducto(Long idMetaProducto) {
		pddMetaProductoServiceRepo.eliminar(idMetaProducto);
	}

	/**
	 * Método que permite eliminar el registro histórica del meta producto
	 *
	 * @param idMetaProducto identificador del indicador del meta producto
	 */
	public void eliminarRegistrosHistoricosMetaProducto(Long idMetaProducto){
		iHisPddMetaProductoServiceRepo.eliminarRegistrosHistoricos(idMetaProducto);
	}

	/**
	 * Metodo que permite elminiar Rama Pot
	 * @param idRamaPot Long que representa el identificador de la rama Pot
	 */
	public void eliminarRamaPot(Long idRamaPot) {
		potRamaServiceRepo.eliminar(idRamaPot);
	}

	/**
	 * Metodo que permite eliminar Nivel Pot
	 * @param idNivelPot Long que representa el identificador del nivel Pot
	 */
	public void eliminarNivelPot(Long idNivelPot) {
		potNivelServiceRepo.eliminar(idNivelPot);
	}

	/**
	 * Metodo que permite eliminar Indicador Meta Producto
	 * @param indicadorMetaProducto long de indicador Meta Producto
	 */
	public void eliminarIndicadorMetaProducto(Long indicadorMetaProducto) {
		pddMpIndicadorServiceRepo.eliminar(indicadorMetaProducto);
	}

	/**
	 * Metodo que permite eliminar el histórico del Indicador Meta Producto
	 * @param indicadorMetaProducto long de indicador Meta Producto
	 */
	public void eliminarRegistrosHistoricos(Long indicadorMetaProducto) {
		hisPddIndicadorServiceRepo.eliminarRegistrosHistoricos(indicadorMetaProducto);
	}

	/**
	 * Metodo que permite eliminar un PddNivelAtriguto
	 * @param idAtributo Long que representa el identificador PddNivelAtriguto que se quiere eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddNivelAtributo(Long idAtributo) throws SpddExceptions {
		pddNivelAtributoServiceRepo.eliminar(idAtributo);
	}
	
	/**
	 * Metodo que permite eliminar un PdlNivelAtriguto
	 * @param idAtributo Long que representa el identificador PdlNivelAtriguto que se quiere eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPdlNivelAtributo(Long idAtributo) throws SpddExceptions {
		pdlNivelAtributoServiceRepo.eliminar(idAtributo);
	}

	/**
	 * Metodo que permite eliminar una PotObra
	 * @param idPotObra Long que presenta el identificador de la PotObra que se desea eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPotObra(Long idPotObra) throws SpddExceptions {
		potObraServiceRepo.eliminar(idPotObra);
	}

	/**
	 * Metodo que permite eliminar todos los PotObraEntidad que esten relacionados a un PotObra
	 * @param idPotObra Long que representa el identificador del PotObra al que se le quiere eliminar todas las
	 *                  PotObraEntidad relacionadas
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarTodosPotObraEntidadPorIdPotObra(Long idPotObra) throws SpddExceptions {
		List<PotObraEntidad> listaPotObraEntidad = potObraEntidadServiceRepo.obtenerTodosPorIdPotObra(idPotObra);

		if (!listaPotObraEntidad.isEmpty()) {
			potObraEntidadServiceRepo.eliminarTodos(listaPotObraEntidad);
		}

	}

	/**
	 * Metodo que permite eliminar un potInstrumento
	 * @param idPotInstrumento Long que representa el identificador del potInstrumento a eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPotInstrumento(Long idPotInstrumento) throws SpddExceptions {
		potInstrumentoServiceRepo.eliminar(idPotInstrumento);
	}

	/**
	 * Metodo que permite elminiar Mp Entidad
	 * @param idMpEntidad Long que representa el identificador de la entidad meta producto
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarMpEntidad(Long idMpEntidad) throws SpddExceptions {
		pddMpEntidadServiceRepo.eliminar(idMpEntidad);
	}

	/**
	 * Metodo que permite eliminar un indicador entidad meta producto
	 * @param idIndProd Long que contiene el id para filtrar la consulta
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarMpIndicadorEntidadProducto(Long idIndProd) throws SpddExceptions {
		pddMpIndicadorEntidadServiceRepo.eliminar(idIndProd);
	}

	public void eliminarHistoricoIndicadorEntidadProducto(Long idMpProdInd) throws SpddExceptions {
		pddIndicadorEntidadServiceRepo.eliminarHistoricoIndicadorEntidad(idMpProdInd);
	}

	/**
	 * Metodo que permite eliminar Pdd Rango Ponderacion
	 * @param idRango Long que representa el identificador del rango
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddRangoPonderacion(Long idRango) throws SpddExceptions {
		pddRangoPonderacionServiceRepo.eliminar(idRango);

	}

	/**
	 * Metodo que permite eliminar un techo hacienda
	 * @param idTechoHacienda long de identificador Techo Hacienda
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarTechoHacienda(Long idTechoHacienda) throws SpddExceptions {
		pddTechoHaciendaRepo.eliminar(idTechoHacienda);
	}

	/**
	 * Metodo que permite eliminar Pdd Mp Entidad Pot
	 * @param idMpEntPot long que contiene el id para filtrar la eliminacion
	 */
	public void eliminarPddMpEntidadPot(Long idMpEntPot) {
		pddMpEntidadPotServiceRepo.eliminar(idMpEntPot);

	}

	/**
	 * Metodo que permite eliminar Todos Pdd Mp Entidad Pot Anualiza por Identificador Mp Entidad Pot
	 * @param idMpEntPot long long que contiene el id para filtrar la eliminacion
	 */
	public void eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(Long idMpEntPot) {
		List<PddMpEntidadPotAnualiza> lista = pddMpEntidadPotAnualizaServiceRepo.obtenerTodosPorIdMpEntPot(idMpEntPot);

		if (!lista.isEmpty()) {
			pddMpEntidadPotAnualizaServiceRepo.eliminarTodosPorIdMpEntPot(lista);
		}

	}

	/**
	 * Metodo que permite eliminar Pdd Mp Entidad Anualizar
	 * @param idMpEntidadAnualizar long de identificador Mp ENtidad Anualizar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddMpEntidadAnualizar(Long idMpEntidadAnualizar) throws SpddExceptions {
		pddMpEntidadAnualizarServiceRepo.eliminar(idMpEntidadAnualizar);
	}

	/**
	 * Metodo que permite eliminar Pdd Tema Trnasversal
	 * @param idTema long que contien el id del tema para filtrar la eliminacion
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddTemaTransversal(Long idTema) throws SpddExceptions {
		pddTemaTransversalServiceRepo.eliminar(idTema);
	}

	/**
	 * Metodo que permite eliminar Pdd Subtema Trnasversal
	 * @param idSubtema long que representa el identificador de el subtema
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddSubtemaTransversal(Long idSubtema) throws SpddExceptions {
		pddSubtemaTransversalServiceRepo.eliminar(idSubtema);
	}

	/**
	 * Metodo que permite eliminar Pdd Subtema Entidad
	 * @param idSubtemaEntidad long de identificador Subtema Entidad
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddSubtemaEntidad(Long idSubtemaEntidad) throws SpddExceptions {
		pddSubtemaEntidadServiceRepo.eliminar(idSubtemaEntidad);
	}
	
	/**
	 * Metodo que permite eliminar un pddNivel
	 * @param idPddNivel Long que representa el idenficador del PddNivel que se desea eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddNivel(Long idPddNivel) throws SpddExceptions {
		pddNivelServiceRepo.eliminar(idPddNivel);
	}
	
	/**
	 * Metodo que permite eliminar un PddMrPdl
	 * @param idPddMrPdl Long que representa el idenficador principal de PddMrPdl que se desea eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddMrPdl(Long idPddMrPdl) throws SpddExceptions {
		pddMrPdlServiceRepo.eliminar(idPddMrPdl);
	}
	
	/**
	 * Metodo que permit eliminar un PddIndicador
	 * @param idIndicador Long que representa el indicador que se desea eliminar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddIndicador(Long idIndicador) throws SpddExceptions {
		pddIndicadorServiceRepo.eliminar(idIndicador);
	}
	 
	/**
	 * Metodo que permite eliminar un pddNivelAtribEntPpi
	 * @param idNivelEntPpi Long que representa el identificador del pddNivelAtribEntPpi
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddNivelAtribEntPpi(Long idNivelEntPpi) throws SpddExceptions {
		pddNivelAtribEntPpiServiceRepo.eliminar(idNivelEntPpi);
	}
	
	/**
	 * Metodo que permite eliminar un pddNivelAtribPpi
	 * @param idNivelPpi Long que representa el identificador del pddNivelAtribPpi
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddNivelAtribPpi(Long idNivelPpi) throws SpddExceptions {
		pddNivelAtribPpiServiceRepo.eliminar(idNivelPpi);
	}

	/**
	 * Metodo que permite elminar Pdd Armonizacion Proy
	 * @param id Long que representa el identificador
	 */
	public void eliminarPddArmonizacionProy(Long id) {
		pddArmonizacionProyServiceRepo.eliminar(id);
	}
	
	/**
	 * Metodo que permite eliminar todos los registros de PddProblematicaSublocal por el identificador de la
	 * problematica
	 * @param idProblematica Long que representa el identificador de la Problematica
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarTodosPddProblematicaSublocalPorIdProblematica(Long idProblematica) throws SpddExceptions {
		List<PddProblematicaSubLocal> lista = pddProblematicaSubLocalServiceRepo.obtenerTodosPorIdProblematica(idProblematica);
		
		if(!lista.isEmpty())
		{
			pddProblematicaSubLocalServiceRepo.eliminarTodos(lista);
		}
	}
	
	/**
	 * Metodo que permite eliminar todos los registros de PddProblematiLzUpzUpr por el identificador de la problematica
	 * @param idProblematica long que representa el identificador de la Problematica
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions {
		List<PddProblematiLzUpzUpr> lista = pddProblematiLzUpzUprServiceRepo.obtenerTodosPorIdProblematica(idProblematica);
		
		if(!lista.isEmpty())
		{
			pddProblematiLzUpzUprServiceRepo.eliminarTodos(lista);
		}
	}

	/**
	 * Metodo que permite eliminar Pdd Mp Anualizar por Identificador
	 *
	 * @param idAnualizar Long que representa el identificador del anualizar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPddMpAnualizar(Long idAnualizar) throws SpddExceptions{
		pddMpAnualizarServiceRepoR.eliminar(idAnualizar);
	}
	
}
