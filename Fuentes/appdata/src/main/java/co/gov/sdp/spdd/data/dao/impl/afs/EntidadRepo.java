package co.gov.sdp.spdd.data.dao.impl.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IEntidadRepo;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * la Entidad
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Transactional
@Service
public class EntidadRepo extends OperacionesBasicasFacade<Entidad, String> implements IEntidadServiceRepo, Serializable {

    @Autowired
    IEntidadRepo entidadRepository;

    @Override
    public CrudRepository<Entidad, String> getRepo() {
        return entidadRepository;
    }

    @Override
    public List<Entidad> consultarAlcaldiasLocales(Long idArgumento) {
        // TODO Auto-generated method stub
        return entidadRepository.listarAlcaldiasLocales(idArgumento);
    }

    @Override
    public List<Entidad> consultarTodos() {
        return (List<Entidad>) entidadRepository.findAll();
    }

    @Override
    public List<Entidad> obtenerTodasDiferentesAIdLsClasificacion(Long idLsClasificacion) {
        return entidadRepository.obtenerTodasDiferentesAIdLsClasificacion(idLsClasificacion);
    }

    @Override
    public List<Entidad> obtenerEntidadesDistritalesTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd) {
        return entidadRepository.obtenerTodasDiferentesAIdLsClasificacionYPorTemaTransversal(idLsClasificacion, temaTransversal, idPdd);
    }

    @Override
    public List<Entidad> obtenerEntidadesAlcaldiasTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd) {
        return entidadRepository.obtenerTodasIgualesAIdLsClasificacionYPorTemaTransversal(idLsClasificacion, temaTransversal, idPdd);
    }

    @Override
    public List<Entidad> obtenerTodasEntidadesTemaTransversal(List<Long> temaTransversal, Long idPdd) {
        return entidadRepository.obtenerTodasPorTemaTransversalYPDD(temaTransversal, idPdd);
    }

    @Override
    public List<Entidad> obtenerEntidadesPorClasificacionSector(Long idLsClasificacion, String sector) {
        return entidadRepository.obtenerTodasEntidadIgualesAIdLsClasificacionYSector(idLsClasificacion, sector);
    }

    @Override
    public List<Entidad> obtenerEntidadesDistritalesPorClasificacionSector(Long idLsClasificacion, String sector) {
        return entidadRepository.obtenerTodasEntidadDiferentesAIdLsClasificacionYPorSector(idLsClasificacion, sector);
    }

    @Override
    public List<Entidad> obtenerTodasEntidadesPorPoliticaPulicaIdPdd(List<Long> politicaPublica, Long idPdd) {
        return entidadRepository.obtenerTodasEntidadesPorIdPddPoliticaPublica(politicaPublica, idPdd);
    }


    @Override
    public List<Entidad> obtenerTodasEntidadIgualesAIdLsClasificacion(Long idLsClasificacion) {
        return entidadRepository.obtenerTodasEntidadIgualesAIdLsClasificacion(idLsClasificacion);
    }

    @Override
    public List<Entidad> obtenerTodasRelacionadasAPotObraDeUltimoNivelDePotEnEstado(String estado) {
        return entidadRepository.obtenerTodasRelacionadasAPotObraDeUltimoNivelDePotEnEstado(estado);
    }

    @Override
    public List<Entidad> obtenerTodosNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion() {
        return entidadRepository.obtenerTodosNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion();
    }

    @Override
    public List<Entidad> listarTodasLasEntidadesDesc() {
        return entidadRepository.listarTodasLasEntidadesDesc();
    }

    @Override
    public List<Entidad> obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd) {
        return entidadRepository.obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(idClasificacion, equipamientos, idPdd);
    }

    @Override
    public List<Entidad> obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd) {
        return entidadRepository.obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(idClasificacion, equipamientos, idPdd);
    }


}