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
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddCompetenciaAsociadaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddCompetenciaAsociadaRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PddCompetenciaAsociada;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad Pdd Competencia Asociada
 *
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
@Service
public class PddCompetenciaAsociadaRepo extends OperacionesBasicasFacade<PddCompetenciaAsociada, Long> implements IPddCompetenciaAsociadaServiceRepo, Serializable {

    /**
     * Inyeccion de ICompromisoEstrategicoRepo
     */
    @Autowired
    IPddCompetenciaAsociadaRepo pddCompetenciaAsociadaRepository;

    @PersistenceContext
    transient EntityManager em;


    @Override
    public CrudRepository<PddCompetenciaAsociada, Long> getRepo() {
        return pddCompetenciaAsociadaRepository;
    }

    @Override
    public List<PddCompetenciaAsociada> obtenerPorIdSector(Long idSector) throws SpddExceptions {
        return pddCompetenciaAsociadaRepository.obtenerPorIdSector(idSector);
    }

    @Override
    public PddCompetenciaAsociada obtenerPorIdSectorYIdCompetencia(Long idSector, Long idLsCompetencia) throws SpddExceptions {
        return pddCompetenciaAsociadaRepository.obtenerPorIdSectorYIdCompetencia(idSector, idLsCompetencia);
    }

    @Override
    public FiltroDTO filtrarPorCampo(PddCompetenciaAsociadaDTO peticion, Long inicio, Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PddCompetenciaAsociada> cq = cb.createQuery(PddCompetenciaAsociada.class);
        Root<PddCompetenciaAsociada> componenteRoot = cq.from(PddCompetenciaAsociada.class);
        ArrayList<Predicate> predicates = new ArrayList<>();
        if (peticion.getIdCompetencia() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idCompetencia").as(String.class)),
                    "%" + peticion.getIdCompetencia() + "%"));
        }
        if (peticion.getNombreSector() != null && !peticion.getNombreSector().equals("")) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idLsSector").get("resultado").as(String.class)),
                    "%" + peticion.getNombreSector() + "%"));
        }
        if (peticion.getNombreCompetencia() != null && !peticion.getNombreCompetencia().equals("")) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idLsCompetencia").get("resultado").as(String.class)),
                    "%" + peticion.getNombreCompetencia() + "%"));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        if (peticion.getColumnaOrdenar() != null && !"".equals(peticion.getColumnaOrdenar())) {
            if (peticion.getTipoOrden() != null && peticion.getTipoOrden().equals("asc")) {
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("idCompetencia")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idCompetencia")));
                }
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreSector")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsSector").get("resultado")));
                }
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreCompetencia")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsCompetencia").get("resultado")));
                }
            } else if (peticion.getTipoOrden() != null && peticion.getTipoOrden().equals("desc")) {
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("idCompetencia")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idCompetencia")));
                }
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreSector")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsSector").get("resultado")));
                }
                if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreCompetencia")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsCompetencia").get("resultado")));
                }
            }
        } else {
            cq.orderBy(cb.desc(componenteRoot.get("idCompetencia")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PddCompetenciaAsociada.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;

    }


}
