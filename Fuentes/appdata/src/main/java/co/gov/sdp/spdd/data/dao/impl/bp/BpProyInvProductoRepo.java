package co.gov.sdp.spdd.data.dao.impl.bp;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvProductoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvProductoRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvProducto
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
@Service
public class BpProyInvProductoRepo extends OperacionesBasicasFacade<BpProyInvProducto, Long> implements IBpProyInvProductoServiceRepo, Serializable {

    @Autowired
    IBpProyInvProductoRepo bpProyInvProductoRepository;

    @Override
    public CrudRepository<BpProyInvProducto, Long> getRepo() {
        return bpProyInvProductoRepository;
    }

    @Override
    public List<BpProyInvProducto> obtenerTodosPorIdProyMetaPlan(Long idProyMetaPlan) {
        return bpProyInvProductoRepository.obtenerTodosPorIdProyMetaPlan(idProyMetaPlan);
    }

    @Override
    public BpProyInvProducto obtenerPorIdLsDenominacionYMagnitudYIdProyMetaPlan(Long idLsDenominacion, Long magnitud, Long idProyMetaPlan) {
        return bpProyInvProductoRepository.obtenerPorIdLsDenominacionYMagnitudYIdProyMetaPlan(idLsDenominacion, magnitud, idProyMetaPlan);
    }

    @Override
    public BpProyInvProducto obtenerPorIdLsDenominacionYIdProyMetaPlan(Long idLsDenominacion, Long idProyMetaPlan) {
        return bpProyInvProductoRepository.obtenerPorIdLsDenominacionYIdProyMetaPlan(idLsDenominacion, idProyMetaPlan);
    }

    @Override
    public List<BpProyInvProducto> obtenerTodosProductoPorIdProyInversion(Long idProyInversion) {
        return bpProyInvProductoRepository.obtenerTodosProductoPorIdProyInversion(idProyInversion);
    }

    @Override
    public List<BpProyInvProducto> obtenerTodosPorIdLsDenominacionYProyecto(Long idLsDenominacion, Long idProyInversion) {
        return bpProyInvProductoRepository.obtenerTodosPorIdLsDenominacionYProyecto(idLsDenominacion, idProyInversion);
    }

    @Override
    public List<BpProyInvProducto> obtenerPorIdLsDenominacionYProyectoDiferenteIdProducto(Long idLsDenominacion, Long idProyInversion, Long idProducto) {
        return bpProyInvProductoRepository.obtenerPorIdLsDenominacionYProyectoDiferenteIdProducto(idLsDenominacion, idProyInversion, idProducto);
    }

    @Override
    public List<BpProyInvProducto> obtenerPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(Long idLsDenominacion, Long idProyMetaPlan, Long idProducto) {
        return bpProyInvProductoRepository.obtenerPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(idLsDenominacion, idProyMetaPlan, idProducto);
    }

    @Override
    public boolean pestaniaClasificacionDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaClasificacionDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaIdentificacionProblemaDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaIdentificacionProblemaDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaFuentesFinanciaDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaFuentesFinanciaDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaCompInversionFlujoDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaCompInversionFlujoDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaPoblacionObjetivoDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaPoblacionObjetivoDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaUbicacionInversionoDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaUbicacionInversionoDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaFormulacionEstudioDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaFormulacionEstudioDiligenciada(idProyecto);
    }

    @Override
    public boolean pestaniaViabilidadDiligenciada(Long idProyecto) {
        return bpProyInvProductoRepository.pestaniaViabilidadDiligenciada(idProyecto);
    }

    @Override
    public boolean tieneCertificadoPot(Long idProyInversion) {
        return bpProyInvProductoRepository.tieneCertificadoPot(idProyInversion);
    }
}
