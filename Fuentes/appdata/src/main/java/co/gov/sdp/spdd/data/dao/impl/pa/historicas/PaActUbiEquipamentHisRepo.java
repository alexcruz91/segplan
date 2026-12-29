package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiEquipamentHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiEquipamentHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEquipamentHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implementacion del servicio que permite la inyeccion del reporsitorio Act Ubi Equipament His
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Transactional
@Service
public class PaActUbiEquipamentHisRepo extends OperacionesBasicasFacade<PaActUbiEquipamentHis, Long>
        implements IPaActUbiEquipamentHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiEquipamentHisRepo iPaActUbiEquipamentoRepo;

    @Override
    public List<PaActUbiEquipamentHis> obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior)
            throws SpddExceptions {
        //List<PaActUbicacion> consultaBandera = iPaActUbiEquipamentoRepo.consultaBanderaHis(1L);
        return iPaActUbiEquipamentoRepo.obtenerTodosPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public CrudRepository<PaActUbiEquipamentHis, Long> getRepo() {
        return iPaActUbiEquipamentoRepo;
    }

    @Override
    public PaActUbiEquipamentHis consultarPorIdEquipamentoEIdUbicacionHis(Long idUbicacion, Long idEquipamento)
            throws SpddExceptions {

        return iPaActUbiEquipamentoRepo.consultarPorIdEquipamentoEIdUbicacionHis(idUbicacion, idEquipamento);
    }

}
