package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IObraConcretaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IObraConcretaRepo;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pot Obra
 *
 * @author Juan David
 * @version 1.0 11/03/2020
 */
@Service
public class ObraConcretaRepo extends OperacionesBasicasFacade<PddObraConcreta, Long>
        implements IObraConcretaServiceRepo, Serializable {

    @Autowired
    IObraConcretaRepo obraConcretaRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PddObraConcreta, Long> getRepo() {
        return obraConcretaRepository;
    }

    @Override
    public List<PddObraConcreta> buscarPorMeta(Long id) {

        return obraConcretaRepository.findIdMeta(id);
    }

    @Override
    public PddObraConcreta validarCampos(Long idMeta, String obraConcreta) throws SpddExceptions {
        return obraConcretaRepository.validarIdMetaYObraConcreta(idMeta, obraConcreta);
    }

    @Override
    public List<PddObraConcreta> obtenerObraPorIdPdd(Long idPdd) throws SpddExceptions {
        return obraConcretaRepository.obtenerObraPorIdPdd(idPdd);
    }

    @Override
    public FiltroDTO filtrarPorCampo(PddObraConcretaDTO pddObraConcretaDTO, Long inicio, Integer limite) throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PddObraConcreta> cq = cb.createQuery(PddObraConcreta.class);
        Root<PddObraConcreta> pddObraConcreta = cq.from(PddObraConcreta.class);
        List<Predicate> predicates = new ArrayList<>();

        if (pddObraConcretaDTO.getIdCompromiso() != null) {
            predicates.add(
                    cb.equal(pddObraConcreta.get("idMeta").get("idEspecifico").get("idCompromiso").get("idCompromiso").as(String.class), pddObraConcretaDTO.getIdCompromiso()));
        }

        if (pddObraConcretaDTO.getIdsMetaConcatenados() != null && !"".equals(pddObraConcretaDTO.getIdsMetaConcatenados())) {
            List<String> listaIdsMeta = Arrays.asList(pddObraConcretaDTO.getIdsMetaConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA));
            Expression<String> parentExpression = pddObraConcreta.get("idMeta").get("idMeta");
            predicates.add(parentExpression.in(listaIdsMeta));
        }

        if (pddObraConcretaDTO.getIdMeta() != null) {
            predicates.add(
                    cb.equal(pddObraConcreta.get("idMeta").get("idMeta").as(String.class), pddObraConcretaDTO.getIdMeta()));
        }

        if (pddObraConcretaDTO.getTipoMeta() != null && !"".equals(pddObraConcretaDTO.getTipoMeta())) {
            predicates.add(
                    cb.like(cb.lower(pddObraConcreta.get("idMeta").get("idTipoMetaLs").get("resultado").as(String.class)), "%" + pddObraConcretaDTO.getTipoMeta().toLowerCase() + "%"));
        }

        if (pddObraConcretaDTO.getMeta() != null && !"".equals(pddObraConcretaDTO.getMeta())) {
            predicates.add(
                    cb.like(cb.lower(pddObraConcreta.get("idMeta").get("meta").as(String.class)), "%" + pddObraConcretaDTO.getMeta().toLowerCase() + "%"));
        }

        if (pddObraConcretaDTO.getObraConcreta() != null && !"".equals(pddObraConcretaDTO.getObraConcreta())) {
            predicates.add(
                    cb.like(cb.lower(pddObraConcreta.get("obraConcreta").as(String.class)), "%" + pddObraConcretaDTO.getObraConcreta().toLowerCase() + "%"));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (pddObraConcretaDTO.getColumnaOrdenar() != null) {
            if (pddObraConcretaDTO.getTipoOrden().equals("asc")) {
                if (pddObraConcretaDTO.getColumnaOrdenar().equalsIgnoreCase("tipoMeta")) {
                    cq.orderBy(cb.asc(pddObraConcreta.get("idMeta").get("idTipoMetaLs").get("resultado")));
                } else if (pddObraConcretaDTO.getColumnaOrdenar().equalsIgnoreCase("meta")) {
                    cq.orderBy(cb.asc(pddObraConcreta.get("idMeta").get("meta")));
                } else if (pddObraConcretaDTO.getColumnaOrdenar().equalsIgnoreCase("obraConcreta")) {
                    cq.orderBy(cb.asc(pddObraConcreta.get("obraConcreta")));
                }
            } else {
                if (pddObraConcretaDTO.getColumnaOrdenar().equalsIgnoreCase("tipoMeta")) {
                    cq.orderBy(cb.desc(pddObraConcreta.get("idMeta").get("idTipoMetaLs").get("resultado")));
                } else if (pddObraConcretaDTO.getColumnaOrdenar().equalsIgnoreCase("meta")) {
                    cq.orderBy(cb.desc(pddObraConcreta.get("idMeta").get("meta")));
                } else if (pddObraConcretaDTO.getColumnaOrdenar().equalsIgnoreCase("obraConcreta")) {
                    cq.orderBy(cb.desc(pddObraConcreta.get("obraConcreta")));
                }
            }
        } else {
            cq.orderBy(cb.asc(pddObraConcreta.get("idConcreta")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PddObraConcreta.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }


}
