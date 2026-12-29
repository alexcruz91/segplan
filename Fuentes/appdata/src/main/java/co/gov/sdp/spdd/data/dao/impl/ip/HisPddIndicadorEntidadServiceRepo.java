package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisPddIndicadorEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisPddIndicadorEntidadRepo;
import co.gov.sdp.spdd.data.model.ip.HisPddIndicadorEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;

@Service
public class HisPddIndicadorEntidadServiceRepo extends OperacionesBasicasFacade<HisPddIndicadorEntidad, Long> implements IHisPddIndicadorEntidadServiceRepo, Serializable {


    @Autowired
    private transient IHisPddIndicadorEntidadRepo iHisPddIndicadorEntidadRepo;

    @Override
    public void actualizarPonderacionHisPddIndicadorEntidad(Long idMetaProdInd, Float magnitud, String anioVigente) {
        iHisPddIndicadorEntidadRepo.actualizarPonderacionHisPddIndicadorEntidad(idMetaProdInd, magnitud, anioVigente);
    }

    @Override
    public void eliminarHistoricoIndicadorEntidad(Long idMpIndEntidad) {
        iHisPddIndicadorEntidadRepo.eliminarRegistrosHistoricos(idMpIndEntidad);

    }

    @Override
    public void agregarRegistrosHistoricosIndicadorEntidad(Long idMpIndEntidad, Float magnitud) {
        iHisPddIndicadorEntidadRepo.agregarRegistrosHistoricosIndicadorEntidad(idMpIndEntidad, magnitud);
    }

    @Override
    public CrudRepository<HisPddIndicadorEntidad, Long> getRepo() {
        return iHisPddIndicadorEntidadRepo;
    }
}
