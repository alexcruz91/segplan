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
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMetaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMetaRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  Pdd Meta
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Service
public class PddMetaRepo extends OperacionesBasicasFacade<PddMeta, Long> implements IPddMetaServiceRepo, Serializable {

    @Autowired
    IPddMetaRepo pddMetaRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PddMeta, Long> getRepo() {
        return pddMetaRepository;
    }


    @Override
    public List<PddMeta> consultarMetasCompromistoEstrategico(Long idEspecifico) throws SpddExceptions {
        return pddMetaRepository.consultarMetasCompromistoEstrategico(idEspecifico);
    }

    @Override
    public PddMeta validarMetaTipoYEspecifico(String meta, Long especifico, Long tipo) throws SpddExceptions {
        return pddMetaRepository.consultarPddMetaPorMetaYIdTipoMetaYIdEspecifico(meta, especifico, tipo);
    }

    @Override
    public void eliminarTodasLasMetasDeCompromisos(Long idCompromiso) throws SpddExceptions {
        List<PddMeta> result = consultarMetasCompromistoEstrategico(idCompromiso);

        if (!result.isEmpty()) {
            pddMetaRepository.deleteAll(result);
        }
    }

    @Override
    public FiltroDTO filtrarPorCampo(PddMetaDTO pddMetaDTO, Long inicio, Integer limite) throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PddMeta> cq = cb.createQuery(PddMeta.class);
        Root<PddMeta> pddMeta = cq.from(PddMeta.class);
        List<Predicate> predicates = new ArrayList<>();


        if (pddMetaDTO.getIdCompromiso() != null) {
            predicates.add(
                    cb.equal(pddMeta.get("idEspecifico").get("idCompromiso").get("idCompromiso").as(String.class), pddMetaDTO.getIdCompromiso()));
        }

        if (pddMetaDTO.getIdMeta() != null) {
            predicates.add(
                    cb.equal(pddMeta.get("idMeta").as(String.class), pddMetaDTO.getIdMeta()));
        }

        if (pddMetaDTO.getIdEspecifico() != null) {
            predicates.add(
                    cb.equal(pddMeta.get("idEspecifico").get("idEspecifico").as(String.class), pddMetaDTO.getIdEspecifico()));
        }

        if (pddMetaDTO.getStringEspecifico() != null && !"".equals(pddMetaDTO.getStringEspecifico())) {
            predicates.add(
                    cb.like(cb.lower(pddMeta.get("idEspecifico").get("descripcion").as(String.class)), "%" + pddMetaDTO.getStringEspecifico().toLowerCase() + "%"));
        }

        if (pddMetaDTO.getIdTipoMetaLs() != null) {
            predicates.add(
                    cb.like(pddMeta.get("idTipoMetaLs").get("idArgumento").as(String.class), "%" + pddMetaDTO.getIdTipoMetaLs() + "%"));
        }

        if (pddMetaDTO.getNombreidTipoMetaLs() != null && !"".equals(pddMetaDTO.getNombreidTipoMetaLs())) {
            predicates.add(
                    cb.like(cb.lower(pddMeta.get("idTipoMetaLs").get("resultado").as(String.class)), "%" + pddMetaDTO.getNombreidTipoMetaLs().toLowerCase() + "%"));
        }

        if (pddMetaDTO.getMeta() != null && !"".equals(pddMetaDTO.getMeta())) {
            predicates.add(
                    cb.like(cb.lower(pddMeta.get("meta").as(String.class)), "%" + pddMetaDTO.getMeta().toLowerCase() + "%"));
        }

        if (pddMetaDTO.getMagnitud() != null) {
            predicates.add(
                    cb.like(pddMeta.get("magnitud").as(String.class), "%" + pddMetaDTO.getMagnitud() + "%"));
        }

        if (pddMetaDTO.getStringMagnitud() != null && !"".equals(pddMetaDTO.getStringMagnitud())) {
            String cadena = pddMetaDTO.getStringMagnitud();
            if (cadena.length() > 2 && cadena.charAt(0) != '.' && cadena.charAt(cadena.length() - 1) == '0'
                    && cadena.contains(".0")) {
                cadena = cadena.split("\\.")[0];
            }
            if (cadena.charAt(cadena.length() - 1) == '.' && cadena.length() > 1) {
                cadena = cadena.replace(".", "");
            }
            if (cadena.charAt(cadena.length() - 1) == '0' && cadena.contains(".")) {
                cadena = cadena.substring(0, cadena.length() - 1);
            }

            predicates.add(
                    cb.like(pddMeta.get("magnitud").as(String.class), "%" + cadena + "%"));

        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (pddMetaDTO.getColumnaOrdenar() != null) {
            if (pddMetaDTO.getTipoOrden().equals("asc")) {
                if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("idMeta")) {
                    cq.orderBy(cb.asc(pddMeta.get("idMeta")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("idEspecifico")) {
                    cq.orderBy(cb.asc(pddMeta.get("idEspecifico").get("idEspecifico")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("stringEspecifico")) {
                    cq.orderBy(cb.asc(pddMeta.get("idEspecifico").get("descripcion")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("idTipoMetaLs")) {
                    cq.orderBy(cb.asc(pddMeta.get("idTipoMetaLs").get("idArgumento")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("nombreidTipoMetaLs")) {
                    cq.orderBy(cb.asc(pddMeta.get("idTipoMetaLs").get("resultado")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("meta")) {
                    cq.orderBy(cb.asc(pddMeta.get("meta")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("stringMagnitud")) {
                    cq.orderBy(cb.asc(pddMeta.get("magnitud")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
                    cq.orderBy(cb.asc(pddMeta.get("magnitud")));
                }
            } else {
                if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("idMeta")) {
                    cq.orderBy(cb.desc(pddMeta.get("idMeta")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("idEspecifico")) {
                    cq.orderBy(cb.desc(pddMeta.get("idEspecifico").get("idEspecifico")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("stringEspecifico")) {
                    cq.orderBy(cb.desc(pddMeta.get("idEspecifico").get("descripcion")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("idTipoMetaLs")) {
                    cq.orderBy(cb.desc(pddMeta.get("idTipoMetaLs").get("idArgumento")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("nombreidTipoMetaLs")) {
                    cq.orderBy(cb.desc(pddMeta.get("idTipoMetaLs").get("resultado")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("meta")) {
                    cq.orderBy(cb.desc(pddMeta.get("meta")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("stringMagnitud")) {
                    cq.orderBy(cb.desc(pddMeta.get("magnitud")));
                } else if (pddMetaDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
                    cq.orderBy(cb.desc(pddMeta.get("magnitud")));
                }
            }
        } else {
            cq.orderBy(cb.asc(pddMeta.get("idMeta")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PddMeta.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }


}
