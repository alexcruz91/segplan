package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaCronograTareaActHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaCronograTareaActHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaCronogramaTareaActHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaCronogramaTareaActHisRepo extends OperacionesBasicasFacade<PaCronograTareaActHis, Long>
        implements IPaCronograTareaActHisServiceRepo, Serializable {
    @Autowired
    IPaCronograTareaActHisRepo iPaCronogramaTareaActRepository;

    @Override
    public List<PaCronograTareaActHis> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior) {
        return iPaCronogramaTareaActRepository.consultarCronogramaTareaActividadPorTareaHis(idPaCronogramaTarea, idPlanAperturaAnterior);
    }

    @Override
    public CrudRepository<PaCronograTareaActHis, Long> getRepo() {
        return iPaCronogramaTareaActRepository;
    }


}
