package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiTransvHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiTransvHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiTransvHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiTransvHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiTransvHisRepo extends OperacionesBasicasFacade<PaActUbiTransvHis, Long>
        implements IPaActUbiTransvHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiTransvHisRepo IPaActUbiTransvRepository;

    @Autowired
    transient EntityManager em;

    @Override
    public List<PaActUbiTransvHis> obtenerTodosPorIdSubtemaHis(Long idSubtema) {
        return IPaActUbiTransvRepository.obtenerTodosPorIdSubtemaHis(idSubtema);
    }

    @Override
    public CrudRepository<PaActUbiTransvHis, Long> getRepo() {
        return IPaActUbiTransvRepository;
    }

    @Override
    public List<PaActUbiTransvHis> obtenerTodosPorIdUbicacionHis(Long idUbicacion) {
        List<PaActUbiTransvHis> lista = IPaActUbiTransvRepository.obtenerTodosPorIdUbicacionHis(idUbicacion);
        return lista;
    }

    @Override
    public PaActUbiTransvHis obtenerPorIdSubtemaYIdUbiTransHis(Long idSubtema, Long idUbicacion) {
        return IPaActUbiTransvRepository.obtenerPorIdSubtemaYIdUbiTransHis(idSubtema, idUbicacion);
    }

    @Override
    public PaActUbiTransvHis obtenerPorIdHis(Long idUbiTransv) {
        return IPaActUbiTransvRepository.obtenerPorIdUbiTransvHis(idUbiTransv);
    }

    @Override
    public FiltroDTO filtrarPorCampoHis(PaActUbiTransvDTO peticion, Long inicio, Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaActUbiTransvHis> cq = cb.createQuery(PaActUbiTransvHis.class);
        Root<PaActUbiTransvHis> componenteRoot = cq.from(PaActUbiTransvHis.class);
        List<Predicate> predicates = new ArrayList<>();
        if(peticion.getIdPlanAperturaAnterior() != null && !peticion.getIdPlanAperturaAnterior().equals(0L)){
            predicates.add(cb.equal(componenteRoot.get("idUbiTransv").get("version").as(String.class),
                    peticion.getIdPlanAperturaAnterior()));
        }
        if (peticion.getIdUbiTransv() != null) {
            predicates.add(cb.equal(componenteRoot.get("idUbiTransv").get("idUbiTransv").as(String.class),
                    peticion.getIdUbiTransv()));
        }
        if (peticion.getDescripcion() != null && !"".equals(peticion.getDescripcion())) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idSubtema").get("descripcion").as(String.class)),
                    "%" + peticion.getDescripcion().toLowerCase() + "%"));
        }
        if (peticion.getDescripcionTema() != null && !"".equals(peticion.getDescripcionTema())) {
            predicates.add(
                    cb.like(cb.lower(componenteRoot.get("idSubtema").get("idTema").get("descripcion").as(String.class)),
                            "%" + peticion.getDescripcionTema().toLowerCase() + "%"));
        }
        if (peticion.getIdPaUbicacion() != null) {
            predicates.add(cb.equal(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").get("idPaUbicacion").as(String.class),
                    peticion.getIdPaUbicacion().toString()));
        }
        if (peticion.getIdSubtema() != null) {
            predicates.add(cb.equal(componenteRoot.get("idSubtema").get("idSubtema").as(String.class), peticion.getIdSubtema().toString()));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        if (peticion.getColumnaOrdenar() != null) {
            if (peticion.getTipoOrden().equals("asc")) {
                if (peticion.getColumnaOrdenar().equals("descripcion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idSubtema").get("descripcion")));
                }
                if (peticion.getColumnaOrdenar().equals("descripcionTema")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idSubtema").get("idTema").get("descripcion")));
                }
            } else {
                if (peticion.getColumnaOrdenar().equals("descripcion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idSubtema").get("descripcion")));
                }
                if (peticion.getColumnaOrdenar().equals("descripcionTema")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idSubtema").get("idTema").get("descripcion")));
                }
            }
        } else {
            cq.orderBy(cb.desc(componenteRoot.get("idUbiTransv")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaActUbiTransvHis.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;

    }

    @Override
    public List<PaActUbiTransvHis> obtenerTemasTransversalesActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) {
        return IPaActUbiTransvRepository.obtenerTemasTransversalesActividadHis(idPaActividad, idPlanAperturaAnterior);
    }
}
