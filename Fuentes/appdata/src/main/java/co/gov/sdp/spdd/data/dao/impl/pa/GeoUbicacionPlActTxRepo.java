package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IGeoUbicacionPlActTxServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IGeoUbicacionPlActTxRepo;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPlActTx;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad GeoUbicacionPlActTx
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class GeoUbicacionPlActTxRepo extends OperacionesBasicasFacade<GeoUbicacionPlActTx, Long>
        implements IGeoUbicacionPlActTxServiceRepo, Serializable {

    @Autowired
    IGeoUbicacionPlActTxRepo iGeoUbicacionPlActTxRepo;

    @Override
    public List<GeoUbicacionPlActTx> obtenerPorIdubicacion(Long idPaUbicacion) {
        return iGeoUbicacionPlActTxRepo.obtenerPorIdUbicacion(idPaUbicacion);
    }

    @Override
    public Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) {
        return iGeoUbicacionPlActTxRepo.obtenerTodosPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    @Override
    public CrudRepository<GeoUbicacionPlActTx, Long> getRepo() {
        return iGeoUbicacionPlActTxRepo;
    }

}
