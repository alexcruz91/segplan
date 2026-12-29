package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiSegPobServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiSegPobRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegPob;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiSegPobRepo
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */
@Service
public class PaActUbiSegPobRepoRepo extends OperacionesBasicasFacade<PaActUbiSegPob, Long> implements IPaActUbiSegPobServiceRepo, Serializable {

    @Autowired
    IPaActUbiSegPobRepo paActUbiSegPobRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaActUbiSegPob, Long> getRepo() {
        return paActUbiSegPobRepository;
    }

    @Override
    public FiltroDTO obtenerPorFiltro(PaActUbiSegPobDTO paActUbiSegPobDTO, Long inicio, Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaActUbiSegPob> cq = cb.createQuery(PaActUbiSegPob.class);
        Root<PaActUbiSegPob> componenteRoot = cq.from(PaActUbiSegPob.class);
        List<Predicate> predicates = new ArrayList<>();

        Subquery<Long> sqUbiEtario = cq.subquery(Long.class);
        Root<PaActUbiEtarioSeg> rootUbiEtario = sqUbiEtario.from(PaActUbiEtarioSeg.class);

        if (paActUbiSegPobDTO.getIdSegPob() != null) {
            predicates.add(cb.equal(componenteRoot.get("idSegPob").as(String.class),
                    paActUbiSegPobDTO.getIdSegPob()));
        }

        if (paActUbiSegPobDTO.getIdPaUbicacion() != null) {
            predicates.add(cb.equal(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").as(String.class),
                    paActUbiSegPobDTO.getIdPaUbicacion()));
        }

        if (paActUbiSegPobDTO.getIdPlanificacion() != null) {
            predicates.add(cb.equal(componenteRoot.get("idPlanificacion").get("idPlanificacion").as(String.class),
                    paActUbiSegPobDTO.getIdPlanificacion()));
        }

        if (paActUbiSegPobDTO.getVigencia() != null) {
            predicates.add(cb.equal(componenteRoot.get("idPlanificacion").get("vigencia").as(Long.class),
                    paActUbiSegPobDTO.getVigencia()));
        }

        if (paActUbiSegPobDTO.getIdUbiEtario() != null) {
            predicates.add(cb.equal(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("idUbiEtario").as(String.class),
                    paActUbiSegPobDTO.getIdUbiEtario()));

            sqUbiEtario.select(cb.max(rootUbiEtario.get("idUbiEtario").get("version")).as(Long.class));
            sqUbiEtario.where(cb.equal(rootUbiEtario.get("idUbiEtario").get("idUbiEtario").as(String.class),
                    paActUbiSegPobDTO.getIdUbiEtario()));
            predicates.add(cb.equal(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("version").as(Long.class),
                    sqUbiEtario));
        }

        if (paActUbiSegPobDTO.getCantidad() != null) {
            predicates.add(cb.like(componenteRoot.get("cantidad").as(String.class),
                    "%" + paActUbiSegPobDTO.getCantidad() + "%"));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (paActUbiSegPobDTO.getColumnaOrdenar() != null && !"".equals(paActUbiSegPobDTO.getColumnaOrdenar())
                && paActUbiSegPobDTO.getTipoOrden() != null && !"".equals(paActUbiSegPobDTO.getTipoOrden())) {
            if (paActUbiSegPobDTO.getTipoOrden().equalsIgnoreCase("asc")) {
                if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idSegPob")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idSegPob")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idPaUbicacion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPaUbicacion").get("idPaUbicacion")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("fechaReporte")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaReporte")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idUbiEtario")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("idUbiEtario")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("cantidad")) {
                    cq.orderBy(cb.asc(componenteRoot.get("cantidad")));
                }
            } else {
                if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idSegPob")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idSegPob")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idPaUbicacion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idPaUbicacion").get("idPaUbicacion")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("fechaReporte")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaReporte")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idUbiEtario")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("idUbiEtario")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("cantidad")) {
                    cq.orderBy(cb.desc(componenteRoot.get("cantidad")));
                }
            }
        } else {
            cq.orderBy(cb.desc(componenteRoot.get("idSegPob")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaActUbiSegPob.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<PaActUbiSegPob> consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {

        return paActUbiSegPobRepository.consultarPaActUbiSegPobPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiSegPob> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion) {
        return paActUbiSegPobRepository.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(idPaUbicacion, idUbiEtario, idPlanificacion);
    }

    @Override
    public void eliminarPorIdUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) {
        paActUbiSegPobRepository.eliminarPorIdUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
    }

    @Override
    public Long obtenerMaxVersionUbiEtarioSeg(Long idUbiEtario) {
        return paActUbiSegPobRepository.obtenerMaxVersionUbiEtarioSeg(idUbiEtario);
    }

    @Override
    public Long obtenerMaxVersionUbiEtaGrupoSeg(Long idEtGrupo) {
        return paActUbiSegPobRepository.obtenerMaxVersionUbiEtaGrupoSeg(idEtGrupo);
    }

    @Override
    public List<PaActUbiSegPob> consultarPaActUbiSegPobPorIdUbiEtario(Long idUbiEtario) {
        return paActUbiSegPobRepository.consultarPaActUbiSegPobPorIdUbiEtario(idUbiEtario);
    }

    @Override
    public List<PaActUbiSegPob> consultarSeguimientoPoblacionBP(Long idPoblacion, Long idProyInversion) {
        return paActUbiSegPobRepository.consultarSeguimientoPoblacionBP(idPoblacion, idProyInversion);
    }
}
