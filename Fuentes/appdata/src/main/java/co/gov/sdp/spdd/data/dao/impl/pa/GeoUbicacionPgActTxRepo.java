package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IGeoUbicacionPgActTxServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IGeoUbicacionPgActTxRepo;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPgActTx;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad GeoUbicacionPgActTx
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class GeoUbicacionPgActTxRepo extends OperacionesBasicasFacade<GeoUbicacionPgActTx, Long>
        implements IGeoUbicacionPgActTxServiceRepo, Serializable {

    @Autowired
    IGeoUbicacionPgActTxRepo iGeoUbicacionPgActTxRepo;

    @Override
    public List<GeoUbicacionPgActTx> obtenerPorIdubicacion(Long idPaUbicacion) {
        return iGeoUbicacionPgActTxRepo.obtenerPorIdUbicacion(idPaUbicacion);
    }

    @Override
    public Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) {
        return iGeoUbicacionPgActTxRepo.obtenerTodosPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    @Override
    public CrudRepository<GeoUbicacionPgActTx, Long> getRepo() {
        return iGeoUbicacionPgActTxRepo;
    }

}
