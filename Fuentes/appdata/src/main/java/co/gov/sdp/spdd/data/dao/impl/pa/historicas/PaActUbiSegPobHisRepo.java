package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiSegPobHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiSegPobHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegPobHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiSegPobHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiSegPobHisRepo extends OperacionesBasicasFacade<PaActUbiSegPobHis, Long>
        implements IPaActUbiSegPobHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiSegPobHisRepo paActUbiSegPobRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaActUbiSegPobHis, Long> getRepo() {
        return paActUbiSegPobRepository;
    }

    @Override
    public FiltroDTO obtenerPorFiltroHis(PaActUbiSegPobDTO paActUbiSegPobDTO, Long inicio, Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaActUbiSegPobHis> cq = cb.createQuery(PaActUbiSegPobHis.class);
        Root<PaActUbiSegPobHis> componenteRoot = cq.from(PaActUbiSegPobHis.class);
        List<Predicate> predicates = new ArrayList<>();

        if (paActUbiSegPobDTO.getIdSegPob() != null) {
            predicates.add(cb.equal(componenteRoot.get("idSegPob").get("idSegPob").as(String.class),
                    paActUbiSegPobDTO.getIdSegPob()));
        }

        if(paActUbiSegPobDTO.getIdPlanValidacionAnterior() != null){
            predicates.add(cb.equal(componenteRoot.get("idSegPob").get("version").as(String.class),
                    paActUbiSegPobDTO.getIdPlanValidacionAnterior()));
        }

        if (paActUbiSegPobDTO.getIdPaUbicacion() != null) {
            predicates.add(cb.equal(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").get("idPaUbicacion").as(String.class),
                    paActUbiSegPobDTO.getIdPaUbicacion()));
        }

        if (paActUbiSegPobDTO.getIdPlanificacion() != null) {
            predicates.add(cb.equal(componenteRoot.get("idPlanificacion").get("idPlanificacion").as(String.class),
                    paActUbiSegPobDTO.getIdPlanificacion()));
        }

        if (paActUbiSegPobDTO.getIdUbiEtario() != null) {
            predicates.add(cb.equal(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("idUbiEtario").as(String.class),
                    paActUbiSegPobDTO.getIdUbiEtario()));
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
                    cq.orderBy(cb.asc(componenteRoot.get("idSegPob").get("idSegPob")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idPaUbicacion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").get("idPaUbicacion")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("fechaReporte")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaReporte")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idUbiEtario")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("idUbiEtario")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("cantidad")) {
                    cq.orderBy(cb.asc(componenteRoot.get("cantidad")));
                }
            } else {
                if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idSegPob")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idSegPob").get("idSegPob")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idPaUbicacion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").get("idPaUbicacion")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("fechaReporte")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaReporte")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("idUbiEtario")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idUbiEtario").get("idUbiEtario").get("idUbiEtario")));
                } else if (paActUbiSegPobDTO.getColumnaOrdenar().equalsIgnoreCase("cantidad")) {
                    cq.orderBy(cb.desc(componenteRoot.get("cantidad")));
                }
            }
        } else {
            cq.orderBy(cb.desc(componenteRoot.get("idSegPob").get("idSegPob")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaActUbiSegPobHis.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorIdPaUbicacionHis(Long idPaUbicacion) throws SpddExceptions {

        return paActUbiSegPobRepository.consultarPaActUbiSegPobPorIdPaUbicacionHis(idPaUbicacion);
    }

    @Override
    public List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion) {
        return paActUbiSegPobRepository.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(idPaUbicacion, idUbiEtario, idPlanificacion);
    }
}
