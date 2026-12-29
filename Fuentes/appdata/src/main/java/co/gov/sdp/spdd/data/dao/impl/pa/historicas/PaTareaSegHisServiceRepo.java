/**
 *
 */
package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaTareaSegHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaTareaSegHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaTareaSegHis;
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
 * de Repositorio de la entidad PaTareaSegHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaTareaSegHisServiceRepo extends OperacionesBasicasFacade<PaTareaSegHis, Long>
        implements IPaTareaSegHisServiceRepo, Serializable {

    @PersistenceContext
    transient EntityManager em;

    @Autowired
    IPaTareaSegHisRepo paTareaSegRepository;

    @Override
    public CrudRepository<PaTareaSegHis, Long> getRepo() {
        return paTareaSegRepository;
    }

    @Override
    public List<PaTareaSegHis> obtenerTodosTareaSegPorIdTareaHis(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        return paTareaSegRepository.obtenerTodosTareaSegPorIdTareaHis(idTarea, idPlanValidacionAnterior);
    }

    @Override
    public PaTareaSegHis obtenerTareaSegPorIdTareaVigenciaYMesHis(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions {
        return paTareaSegRepository.obtenerTareaSegPorIdTareaVigenciaYMesHis(idTarea, vigencia, mes);
    }

    @Override
    public List<PaTareaSegHis> obtenerTodosTareaSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return paTareaSegRepository.obtenerTodosTareaSegPorIdTareaYVigenciaHis(idTarea, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public FiltroDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(PaTareaSegDTO peticion, Long inicio,
                                                                                 Integer limite) throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaTareaSegHis> cq = cb.createQuery(PaTareaSegHis.class);
        Root<PaTareaSegHis> componenteRoot = cq.from(PaTareaSegHis.class);
        List<Predicate> predicates = new ArrayList<>();

        if (peticion.getIdTarea() != null) {
            predicates.add(cb.like(componenteRoot.get("idTarea").get("idTarea").get("idTarea").as(String.class),
                    "%" + peticion.getIdTarea() + "%"));
        }

        if (peticion.getIdPlanValidacionAnterior() != null) {
            predicates.add(cb.like(componenteRoot.get("idSegTarea").get("version").as(String.class),
                    "%" + peticion.getIdPlanValidacionAnterior() + "%"));
        }

        if (peticion.getMes() != null) {
            predicates.add(cb.like(componenteRoot.get("mes").as(String.class), "%" + peticion.getMes() + "%"));
        }

        if (peticion.getEjecutado() != null) {
            predicates.add(
                    cb.like(componenteRoot.get("ejecutado").as(String.class), "%" + peticion.getEjecutado() + "%"));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        if (peticion.getColumnaOrdenar() != null && !"".equals(peticion.getColumnaOrdenar())) {
            if (peticion.getTipoOrden().equalsIgnoreCase("asc")) {
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("mes")) {
                    cq.orderBy(cb.asc(componenteRoot.get("mes")));
                    cq.orderBy(cb.asc(componenteRoot.get("fechaCorte")));
                } else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ejecutado")) {
                    cq.orderBy(cb.asc(componenteRoot.get("ejecutado")));
                }
            } else {
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("mes")) {
                    cq.orderBy(cb.desc(componenteRoot.get("mes")));
                } else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ejecutado")) {
                    cq.orderBy(cb.desc(componenteRoot.get("ejecutado")));
                }
            }
        } else {
            cq.orderBy(cb.asc(componenteRoot.get("idTarea").get("idTarea").get("idTarea")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaTareaSegHis.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());

        return res;
    }

}
