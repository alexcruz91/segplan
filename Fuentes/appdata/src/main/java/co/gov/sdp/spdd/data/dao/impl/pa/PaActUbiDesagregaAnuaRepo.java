package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiDesagregaAnuaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiDesagregaAnuaRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregaAnua;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiDesagregaAnua
 *
 * @author eleal@sumset.com
 * @version 1.0 09/02/2021
 */
@Service
public class PaActUbiDesagregaAnuaRepo extends OperacionesBasicasFacade<PaActUbiDesagregaAnua, Long>
        implements IPaActUbiDesagregaAnuaServiceRepo, Serializable {

    @Autowired
    IPaActUbiDesagregaAnuaRepo iPaActUbiDesagregaAnuaRepo;

    @Override
    public CrudRepository<PaActUbiDesagregaAnua, Long> getRepo() {

        return iPaActUbiDesagregaAnuaRepo;
    }

    @Override
    public List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(Long idPaUbicacion,
                                                                                                   Long vigOrigen) throws SpddExceptions {

        return iPaActUbiDesagregaAnuaRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(idPaUbicacion,
                vigOrigen);
    }

    @Override
    public List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {

        return iPaActUbiDesagregaAnuaRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(idProyInversion);
    }

    @Override
    public List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion)
            throws SpddExceptions {
        return iPaActUbiDesagregaAnuaRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public void copiarSumaReprogramacionEntidad(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        iPaActUbiDesagregaAnuaRepo.copiarSumaReprogramacionEntidad(idProyectoInversion, vigencia, idValidacion);
    }

    @Override
    public void copiarSumaReprogramacionAlcaldia(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        iPaActUbiDesagregaAnuaRepo.copiarSumaReprogramacionAlcaldia(idProyectoInversion, vigencia, idValidacion);
    }

    @Override
    public List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia) throws SpddExceptions {
        return iPaActUbiDesagregaAnuaRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(idProyInversion, vigencia);
    }
}
