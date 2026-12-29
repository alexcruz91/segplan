package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpEntidadAnualizarServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpEntidadAnualizarRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadAnualizar;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Entidad Anualizar
 *
 * @author eleal@sumset.com
 * @version 1.0 24/06/2020
 */
@Service
public class PddMpEntidadAnualizarRepo extends OperacionesBasicasFacade<PddMpEntidadAnualizar, Long>
		implements IPddMpEntidadAnualizarServiceRepo, Serializable {

	@Autowired
	IPddMpEntidadAnualizarRepo pddMpEntidadAnualizarRepository;

	@Override
	public CrudRepository<PddMpEntidadAnualizar, Long> getRepo() {
		return pddMpEntidadAnualizarRepository;
	}

	@Override
	public List<PddMpEntidadAnualizar> obtenerTodosPorIdMpEntidad(Long idMpEntidad) {
		return pddMpEntidadAnualizarRepository.obtenerTodosPorIdMpEntidad(idMpEntidad);
	}

	@Override
	public PddMpEntidadAnualizar obtenerEntidadPorIdYVigencia(Long idMpEntidad, String vigencia) {
		return pddMpEntidadAnualizarRepository.obtenerEntidadPorIdYVigencia(idMpEntidad, vigencia);
	}

	@Override
	public BigDecimal obtenerTotalAnualizacion(Long idMpEntidad) {
		return pddMpEntidadAnualizarRepository.obtenerTotalAnualizacion(idMpEntidad);
	}

	@Override
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizar(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizarRepository.validarAsociacionesMpEntidadAnualizar(idPlanDesarrollo);
	}

	@Override
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarDos(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizarRepository.validarAsociacionesMpEntidadAnualizarDos(idPlanDesarrollo);
	}

	@Override
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarTres(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizarRepository.validarAsociacionesMpEntidadAnualizarTres(idPlanDesarrollo);
	}

	@Override
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarCuatro(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizarRepository.validarAsociacionesMpEntidadAnualizarCuatro(idPlanDesarrollo);
	}

	@Override
	public BigDecimal totalizarMagnitudPorIdMpyVigencia(Long idMetaProducto, String vigencia) {
		return pddMpEntidadAnualizarRepository.totalizarMagnitudPorIdMpyVigencia(idMetaProducto, vigencia);
	}

	@Override
	public BigDecimal totalizarValorPorIdMpyVigencia(Long idMetaProducto, String vigencia) {
		return pddMpEntidadAnualizarRepository.totalizarValorPorIdMpyVigencia(idMetaProducto, vigencia);
	}

	@Override
	public List<PddMpEntidadAnualizar> obtenerTodosPorIdMetaProducto(Long idMetaProducto) {
		return pddMpEntidadAnualizarRepository.obtenerTodosPorIdMetaProducto(idMetaProducto);
	}

}
