package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

 /**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  Pdd Indicador
 *
 * @author Bryan Muños
 * @version 1.0 24/03/2020
 */
@Service
public class PddIndicadorRepo extends OperacionesBasicasFacade<PddIndicador, Long>
		implements IPddIndicadorServiceRepo, Serializable {

	@Autowired
	IPddIndicadorRepo indicadorRepositorio;

	@Override
	public CrudRepository<PddIndicador, Long> getRepo() {
		return indicadorRepositorio;
	}

	@Override
	public List<PddIndicador> obtenerPddIndicadorMetaResultado(String denominacion, BigDecimal magnitud, String periodicidad,
			Long fuenteExterna, String fuente, Long lineaBase, BigDecimal magnitudLb, String lineaBaseDesc)
			throws SpddExceptions {
		return indicadorRepositorio.obtenerPddIndicadorMetaResultado(denominacion, magnitud, periodicidad,
				fuenteExterna, fuente, lineaBase, magnitudLb, lineaBaseDesc);
	}

	@Override
	public List<PddIndicador> obtenerTodosCargadoDeArchivo() {
		return indicadorRepositorio.obtenerTodosCargadoDeArchivo();
	}

}
