package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvActividadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvActividadRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvActividad
 *
 * @author eleal@sumset.com
 * @version 1.0 01/06/2020
 */
@Service
public class BpProyInvActividadRepo extends OperacionesBasicasFacade<BpProyInvActividad, Long> implements IBpProyInvActividadServiceRepo, Serializable {

    @Autowired
    IBpProyInvActividadRepo bpProyInvActividadRepository;

    @Override
    public CrudRepository<BpProyInvActividad, Long> getRepo() {
        return bpProyInvActividadRepository;
    }

    @Override
    public List<BpProyInvActividad> obtenerTodosPorIdProducto(Long idProducto) {
        return bpProyInvActividadRepository.obtenerTodosPorIdProducto(idProducto);
    }

    @Override
    public BpProyInvActividad obtenerPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(Long consecutivo, String proceso, BigDecimal magnitud, Long idLsUnidadMedida, Long idProducto) {
        return bpProyInvActividadRepository.obtenerPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(consecutivo, proceso, magnitud, idLsUnidadMedida, idProducto);
    }

    @Override
    public List<BpProyInvActividad> obtenerTodosPorIdProyInversion(Long idProyInversion) {
        return bpProyInvActividadRepository.obtenerTodosPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvActividad obtenerPorProcesoYDescripcionDeProyectoInversion(String proceso, String descripcion,
                                                                               Long idProyInversion) {
        return bpProyInvActividadRepository.obtenerPorProcesoYDescripcionDeProyectoInversion(proceso, descripcion, idProyInversion);
    }

    @Override
    public List<BpProyInvActividad> obtenerTodosPorIdProyInversionVigentes(Long idProyInversion, Long idLsEstadoVigente) {
        return bpProyInvActividadRepository.obtenerTodosPorIdProyInversionVigentes(idProyInversion, idLsEstadoVigente);
    }

    @Override
    public List<BpProyInvActividad> consutarTodosBpProyInvActividadPorIdProyInversionVigentesAsociadasPA(Long idProyInversion, Long idLsEstadoVigente) {
        return bpProyInvActividadRepository.obtenerTodosPorIdProyInversionVigentesAsociadasPA(idProyInversion, idLsEstadoVigente);
    }

    @Override
    public List<BpProyInvActividad> consutarTodosBpProyInvActividadPorIdProyMetaPlan(Long idProyMetaPlan) {
        return bpProyInvActividadRepository.consutarTodosBpProyInvActividadPorIdProyMetaPlan(idProyMetaPlan);
    }
}
