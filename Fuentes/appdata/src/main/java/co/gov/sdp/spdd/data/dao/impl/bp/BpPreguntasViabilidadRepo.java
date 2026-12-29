package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpPreguntasViabilidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpPreguntasViabilidadRepo;
import co.gov.sdp.spdd.data.model.bp.BpPreguntasViabilidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Preguntas Viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/08/2020
 */
@Service
public class BpPreguntasViabilidadRepo extends OperacionesBasicasFacade<BpPreguntasViabilidad, Long>
        implements IBpPreguntasViabilidadServiceRepo, Serializable {

    @Autowired
    IBpPreguntasViabilidadRepo bpPreguntasViabilidadRepo;

    @PersistenceContext
    transient EntityManager em;


    @Override
    public FiltroDTO filtrarPorCampo(BpPreguntasViabilidadDTO peticion, Long inicio, Integer limite)
            throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BpPreguntasViabilidad> cq = cb.createQuery(BpPreguntasViabilidad.class);
        Root<BpPreguntasViabilidad> pregunta = cq.from(BpPreguntasViabilidad.class);
        List<Predicate> predicates = new ArrayList<Predicate>();

        if (peticion.getIdPreguntaViab() != null) {
            predicates.add(cb.like(cb.lower(pregunta.get("idPreguntaViab").as(String.class)),
                    "%" + peticion.getIdPreguntaViab() + "%"));
        }
        if (peticion.getPregunta() != null && !"".equals(peticion.getPregunta())) {
            predicates.add(cb.like(cb.lower(pregunta.get("pregunta").as(String.class)), "%" + peticion.getPregunta().toLowerCase() + "%"));
        }
//		if(peticion.getIdLsDirigido()!=null) {
//			predicates.add(cb.equal(pregunta.get("idLsDirigido").get("idArgumento").as(String.class), peticion.getIdLsDirigido()));
//		}
//		if(peticion.getStringLsDirigido() != null && !"".equals(peticion.getStringLsDirigido())) {
//			predicates.add(cb.like(cb.lower(pregunta.get("idLsDirigido").get("resultado")), "%" + peticion.getStringLsDirigido().toLowerCase() + "%"));
//		}
//		if(peticion.getArgumentoLsDirigido()!=null && !"".equals(peticion.getArgumentoLsDirigido())) {
//			predicates.add(cb.like(cb.lower(pregunta.get("idLsDirigido").get("argumento")), "%" + peticion.getArgumentoLsDirigido().toLowerCase() + "%"));
//		}
        if (peticion.getEstado() != null) {
            predicates.add(cb.like(pregunta.get("estado").as(String.class), "%" + peticion.getEstado() + "%"));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (peticion.getColumnaOrdenar() != null) {
            if (peticion.getTipoOrden().equals("asc")) {
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("idPreguntaViab")) {
                    cq.orderBy(cb.asc(pregunta.get("idPreguntaViab")));
                } else if (peticion.getColumnaOrdenar().equalsIgnoreCase("pregunta")) {
                    cq.orderBy(cb.asc(pregunta.get("pregunta")));
                } else if (peticion.getColumnaOrdenar().equalsIgnoreCase("stringLsDirigido")) {
                    cq.orderBy(cb.asc(pregunta.get("idLsDirigido").get("resultado")));
                }
            } else {
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("idPreguntaViab")) {
                    cq.orderBy(cb.desc(pregunta.get("idPreguntaViab")));
                } else if (peticion.getColumnaOrdenar().equalsIgnoreCase("pregunta")) {
                    cq.orderBy(cb.desc(pregunta.get("pregunta")));
                } else if (peticion.getColumnaOrdenar().equalsIgnoreCase("stringLsDirigido")) {
                    cq.orderBy(cb.desc(pregunta.get("idLsDirigido").get("resultado")));
                }
            }
        } else {
            cq.orderBy(cb.desc(pregunta.get("idPreguntaViab")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(BpPreguntasViabilidad.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public CrudRepository<BpPreguntasViabilidad, Long> getRepo() {

        return bpPreguntasViabilidadRepo;
    }

    @Override
    public List<BpPreguntasViabilidad> obtenerTodosDisponiblesOrdenadosASC() {
        return bpPreguntasViabilidadRepo.obtenerTodosDisponiblesOrdenadosASC();
    }

    @Override
    public BpPreguntasViabilidad obtenerPorPregunta(String pregunta) {
        return bpPreguntasViabilidadRepo.obtenerPorPregunta(pregunta);
    }

    @Override
    public List<BpPreguntasViabilidad> obtenerTodosPorIdLsDirigido(Long idLsDirigido) {
        return bpPreguntasViabilidadRepo.obtenerTodosPorIdLsDirigido(idLsDirigido);
    }

}
