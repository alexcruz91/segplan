package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaIndSeguimientoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaIndSeguimientoRepo;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndSeguimiento
 *
 * @author eleal@sumset.com
 * @version 1.0 21/10/2020
 */
@Service
public class PaIndSeguimientoRepo extends OperacionesBasicasFacade<PaIndSeguimiento, Long>
        implements IPaIndSeguimientoServiceRepo, Serializable {

    @Autowired
    IPaIndSeguimientoRepo iPaIndSeguimientoRepo;

    @Override
    public CrudRepository<PaIndSeguimiento, Long> getRepo() {
        return iPaIndSeguimientoRepo;
    }

    @Override
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdPaIndicador(Long idPaIndicador)
            throws SpddExceptions {
        return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdPaIndicador(idPaIndicador);
    }

    @Override
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMpIndicador(Long idMpIndicador)
            throws SpddExceptions {
        return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdMpIndicador(idMpIndicador);
    }

    @Override
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(Long idMpIndicador, Long idPlanificacion) throws SpddExceptions {
        return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(idMpIndicador, idPlanificacion);
    }

    @Override
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMetaProducto(Long idMetaProducto)
            throws SpddExceptions {
        return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador,
                                                                                        Long vigencia) {

        return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(idPaIndicador, vigencia);
    }

    @Override
    public List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicador(Long idIndicador) {
        return iPaIndSeguimientoRepo.obtenerPaIndSeguimientoPorIdIndicador(idIndicador);
    }

    @Override
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(Long idPaIndicador, Long vigencia) {
        return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(idPaIndicador, vigencia);
    }

    @Override
    public List<PaIndSeguimiento> obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(Long idPaIndicador, Long idSegInd, Long vigencia, boolean unicoResultado) {
        Pageable pageRequest = PageRequest.of(0, unicoResultado ? 1 : Integer.MAX_VALUE);
        Page<PaIndSeguimiento> paginado = iPaIndSeguimientoRepo.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(idPaIndicador, idSegInd, vigencia, pageRequest);
        return paginado.getContent();
    }

    @Override
    public List<PaIndSeguimiento> obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(Long idPaIndicador, Long idSegInd, Long vigencia) {
        Pageable pageRequest = PageRequest.of(0, 1);
        Page<PaIndSeguimiento> paginado =
                iPaIndSeguimientoRepo.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(
                        idPaIndicador, idSegInd, vigencia, pageRequest);
        return paginado.getContent();
    }

    @Override
    public BigDecimal obtenerTranscurridoPorMPIndicador(Long vigencia, Long idPlanDesarrollo, Long idMetaProdInd, Long version, String codigoEntidad, int tienePeso) {
        Object valor = iPaIndSeguimientoRepo.obtenerTranscurridoPorMPIndicador(vigencia, idPlanDesarrollo, idMetaProdInd, version, codigoEntidad, tienePeso);
        if(valor != null){
            return new BigDecimal(String.valueOf(valor));
        }else{
            return null;
        }
    }
}
