package co.gov.sdp.spdd.data.dao.impl.ip;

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
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpAnualizarServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpAnualizarRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpAnualizar;
import co.gov.sdp.spdd.data.model.ip.PddPrbIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Anualizar
 *
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
@Service
public class PddMpAnualizarRepo extends OperacionesBasicasFacade<PddMpAnualizar, Long>
        implements IPddMpAnualizarServiceRepo, Serializable {

    @Autowired
    IPddMpAnualizarRepo anualizarRepositorio;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PddMpAnualizar, Long> getRepo() {
        return anualizarRepositorio;
    }

    @Override
    public List<PddMpAnualizar> obtenerMpAnualizarPorMetaProducto(Long idMetaProducto) {
        return anualizarRepositorio.obtenerMpAnualizarPorMetaProducto(idMetaProducto);
    }

    @Override
    public PddMpAnualizar consultarPorIdMetaYVigencia(Long idMetaProducto, String vigencia) {
        return anualizarRepositorio.consultarPorIdMetaYVigencia(idMetaProducto, vigencia);
    }

    @Override
    public FiltroDTO obtenerTodosAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO mpAnualizar, Long inicio,
                                                                Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PddMpAnualizar> cq = cb.createQuery(PddMpAnualizar.class);
        Root<PddMpAnualizar> pddPrbIndicador = cq.from(PddMpAnualizar.class);
        List<Predicate> predicates = new ArrayList<>();

        if (mpAnualizar.getIdAnualizar() != null) {
            predicates.add(cb.like(pddPrbIndicador.get("idAnualizar").as(String.class),
                    "%" + mpAnualizar.getIdAnualizar() + "%"));

        }
        if (mpAnualizar.getIdMetaProducto() != null) {
            predicates.add(cb.equal(pddPrbIndicador.get("idMetaProducto").get("idMetaProducto").as(String.class),
                    "" + mpAnualizar.getIdMetaProducto() + ""));
        }
        if (mpAnualizar.getVigencia() != null && !"".equals(mpAnualizar.getVigencia())) {
            predicates.add(cb.like(cb.lower(pddPrbIndicador.get("vigencia").as(String.class)),
                    "%" + mpAnualizar.getVigencia().toLowerCase() + "%"));
        }
        if (mpAnualizar.getMagnitudString() != null && !"".equals(mpAnualizar.getMagnitudString())) {
            predicates.add(cb.like(pddPrbIndicador.get("magnitud").as(String.class),
                    "%" + mpAnualizar.getMagnitudString().toLowerCase() + "%"));
        }
        if (mpAnualizar.getRecursosString() != null && !"".equals(mpAnualizar.getRecursosString())) {
            predicates.add(cb.like(pddPrbIndicador.get("recursos").as(String.class),
                    "%" + mpAnualizar.getRecursosString().toLowerCase() + "%"));

        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (mpAnualizar.getColumnaOrdenar() != null) {
            if (mpAnualizar.getTipoOrden().equals("asc")) {
                if (mpAnualizar.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.asc(pddPrbIndicador.get("vigencia")));
                } else if (mpAnualizar.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
                    cq.orderBy(cb.asc(pddPrbIndicador.get("magnitud")));
                } else if (mpAnualizar.getColumnaOrdenar().equalsIgnoreCase("recursos")) {
                    cq.orderBy(cb.asc(pddPrbIndicador.get("recursos")));
                } else {
                    cq.orderBy(cb.asc(pddPrbIndicador.get("idAnualizar").get(mpAnualizar.getColumnaOrdenar())));
                }
            } else {
                if (mpAnualizar.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.desc(pddPrbIndicador.get("vigencia")));
                } else if (mpAnualizar.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
                    cq.orderBy(cb.desc(pddPrbIndicador.get("magnitud")));
                } else if (mpAnualizar.getColumnaOrdenar().equalsIgnoreCase("recursos")) {
                    cq.orderBy(cb.desc(pddPrbIndicador.get("recursos")));
                } else {
                    cq.orderBy(cb.desc(pddPrbIndicador.get("idAnualizar").get(mpAnualizar.getColumnaOrdenar())));
                }
            }
        } else {
            cq.orderBy(cb.asc(pddPrbIndicador.get("idAnualizar")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PddMpAnualizar.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<PddMpAnualizar> validarAsociacionesMpAnualizar(Long idPlanDesarrollo) {
        return anualizarRepositorio.validarAsociacionesMpAnualizar(idPlanDesarrollo);
    }

    @Override
    public List<PddMpAnualizar> validarAsociacionesMpAnualizarDos(Long idPlanDesarrollo) {
        return anualizarRepositorio.validarAsociacionesMpAnualizarDos(idPlanDesarrollo);
    }

    @Override
    public List<PddMpAnualizar> validarAsociacionesMpAnualizarTres(Long idPlanDesarrollo) {
        return anualizarRepositorio.validarAsociacionesMpAnualizarTres(idPlanDesarrollo);
    }

    @Override
    public List<PddMpAnualizar> validarAsociacionesMpAnualizarCuatro(Long idPlanDesarrollo) {
        return anualizarRepositorio.validarAsociacionesMpAnualizarCuatro(idPlanDesarrollo);
    }

}
