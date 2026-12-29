package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddSubtemaTransversalServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddSubtemaTransversalRepo;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaEntidad;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Subtema Transversal
 *
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
@Service
public class PddSubtemaTransversalRepo extends OperacionesBasicasFacade<PddSubtemaTransversal, Long>
        implements IPddSubtemaTransversalServiceRepo {

    @Autowired
    IPddSubtemaTransversalRepo subtemaTransversalRepositorio;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PddSubtemaTransversal, Long> getRepo() {
        return subtemaTransversalRepositorio;
    }

    @Override
    public FiltroDTO filtrarPorCampo(PddSubtemaTransversalDTO pddSubtemaTransversalDTO, Long inicio, Integer limite)
            throws SpddExceptions {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PddSubtemaTransversal> cq = cb.createQuery(PddSubtemaTransversal.class);
        Root<PddSubtemaTransversal> pddSubtemaTransversal = cq.from(PddSubtemaTransversal.class);
        List<Predicate> predicates = new ArrayList<>();

        if (pddSubtemaTransversalDTO.getIdSubtema() != null) {
            predicates.add(cb.like(pddSubtemaTransversal.get("idSubtema").as(String.class),
                    "%" + pddSubtemaTransversalDTO.getIdSubtema() + "%"));
        }
        if (pddSubtemaTransversalDTO.getDescripcion() != null
                && !"".equals(pddSubtemaTransversalDTO.getDescripcion())) {
            predicates.add(cb.like(cb.lower(pddSubtemaTransversal.get("descripcion").as(String.class)),
                    "%" + pddSubtemaTransversalDTO.getDescripcion().toLowerCase() + "%"));
        }
        if (pddSubtemaTransversalDTO.getIdTema() != null) {
            predicates.add(cb.like(pddSubtemaTransversal.get("idTema").get("idTema").as(String.class),
                    "%" + pddSubtemaTransversalDTO.getIdTema() + "%"));
        }
        if (StringUtils.isNotEmpty(pddSubtemaTransversalDTO.getCodigoEntidad())) {
            Subquery<Long> subquery = cq.subquery(Long.class);
            Root<PddSubtemaEntidad> subtemaEntidadRoot = subquery.from(PddSubtemaEntidad.class);

            subquery.select(subtemaEntidadRoot.get("idSubtema").get("idSubtema"))
                    .where(cb.equal(
                            subtemaEntidadRoot.join("codigoEntidad").get("codigoEntidad"),
                            pddSubtemaTransversalDTO.getCodigoEntidad()
                    ));

            predicates.add(cb.in(pddSubtemaTransversal.get("idSubtema")).value(subquery));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (pddSubtemaTransversalDTO.getColumnaOrdenar() != null) {
            if (pddSubtemaTransversalDTO.getTipoOrden().equals("asc")) {

                if (pddSubtemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idSubtema")) {
                    cq.orderBy(cb.asc(pddSubtemaTransversal.get("idSubtema")));
                } else if (pddSubtemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
                    cq.orderBy(cb.asc(pddSubtemaTransversal.get("descripcion")));
                } else if (pddSubtemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idTema")) {
                    cq.orderBy(cb.asc(pddSubtemaTransversal.get("idTema").get("idTema")));
                }

            } else {
                if (pddSubtemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idSubtema")) {
                    cq.orderBy(cb.desc(pddSubtemaTransversal.get("idSubtema")));
                } else if (pddSubtemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
                    cq.orderBy(cb.desc(pddSubtemaTransversal.get("descripcion")));
                } else if (pddSubtemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idTema")) {
                    cq.orderBy(cb.desc(pddSubtemaTransversal.get("idTema").get("idTema")));
                }

            }
        } else {
            cq.orderBy(cb.asc(pddSubtemaTransversal.get("idSubtema")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PddSubtemaTransversal.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public PddSubtemaTransversal obtenerPorDescripcionYIdTema(String descripcion, Long idTema) {
        return subtemaTransversalRepositorio.obtenerPorDescripcionYIdTema(descripcion, idTema);
    }

}
