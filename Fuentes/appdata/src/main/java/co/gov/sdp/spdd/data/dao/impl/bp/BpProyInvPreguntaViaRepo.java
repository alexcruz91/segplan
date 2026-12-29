package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvPreguntaViaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvPreguntaViaRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPreguntaVia;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv Pregunta Via
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/08/2020
 */
@Service
public class BpProyInvPreguntaViaRepo extends OperacionesBasicasFacade<BpProyInvPreguntaVia, Long> implements IBpProyInvPreguntaViaServiceRepo, Serializable {

    @Autowired
    IBpProyInvPreguntaViaRepo bpProyInvPreguntaViaReposotory;

    @Override
    public CrudRepository<BpProyInvPreguntaVia, Long> getRepo() {
        return bpProyInvPreguntaViaReposotory;
    }

    @Override
    public List<BpProyInvPreguntaVia> obtenerTodosPorIdProyInversion(Long idProyInversion) {
        return bpProyInvPreguntaViaReposotory.obtenerTodosPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvPreguntaVia obtenerPorIdPregDirigYIdProyInversion(Long idPregDirig, Long idProyInversion) {
        return bpProyInvPreguntaViaReposotory.obtenerPorIdPregDirigYIdProyInversion(idPregDirig, idProyInversion);
    }

    @Override
    public void elminarTodos(List<BpProyInvPreguntaVia> lista) {
        bpProyInvPreguntaViaReposotory.deleteAll(lista);
    }

    @Override
    public List<BpProyInvPreguntaVia> obtenerTodosPorIdProyInversionYIdLsDirigido(Long idProyInversion,
                                                                                  Long idLsDirigido) {
        return bpProyInvPreguntaViaReposotory.obtenerTodosPorIdProyInversionYIdLSDirigido(idLsDirigido, idProyInversion);
    }

    @Override
    public List<BpProyInvPreguntaVia> obtenerPreguntasViabilidadPorIdPregDirig(Long idPregDirig) {
        return bpProyInvPreguntaViaReposotory.obtenerPreguntasViabilidadPorIdPregDirig(idPregDirig);
    }
}
