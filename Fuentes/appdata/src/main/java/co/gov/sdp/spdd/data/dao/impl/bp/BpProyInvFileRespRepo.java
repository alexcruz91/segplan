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
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileRespDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFileRespServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvFileRespRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileResp;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.utils.QueryUtils;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad IBp Proy Inv File
 *
 * @author eleal@sumset.com
 * @version 1.0 22/07/2020
 */
@Service
public class BpProyInvFileRespRepo extends OperacionesBasicasFacade<BpProyInvFileResp, Long>
        implements IBpProyInvFileRespServiceRepo, Serializable {

    @Autowired
    IBpProyInvFileRespRepo BpProyInvFileRespRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<BpProyInvFileResp, Long> getRepo() {
        return BpProyInvFileRespRepository;
    }

    @Override
    public FiltroDTO obtenerTodosFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO, Long inicio, Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BpProyInvFileResp> cq = cb.createQuery(BpProyInvFileResp.class);
        Root<BpProyInvFileResp> bpProyInvFileResp = cq.from(BpProyInvFileResp.class);
        List<Predicate> predicates = new ArrayList<>();
        if (bpProyInvFileRespDTO.getIdViabResp() != null) {
            predicates.add(
                    cb.equal(bpProyInvFileResp.get("idViabResp").as(String.class), bpProyInvFileRespDTO.getIdViabResp()));
        }
        if (bpProyInvFileRespDTO.getConsecutivo() != null) {
            predicates.add(
                    cb.like(bpProyInvFileResp.get("consecutivo").as(String.class), "%" + bpProyInvFileRespDTO.getConsecutivo() + "%"));
        }
        if (bpProyInvFileRespDTO.getNombre() != null && !"".equals(bpProyInvFileRespDTO.getNombre())) {
            predicates.add(
                    cb.like(cb.lower(bpProyInvFileResp.get("nombre").as(String.class)), "%" + bpProyInvFileRespDTO.getNombre().toLowerCase() + "%"));
        }
        if (bpProyInvFileRespDTO.getRealizado() != null && !"".equals(bpProyInvFileRespDTO.getRealizado())) {
            predicates.add(
                    cb.like(cb.lower(bpProyInvFileResp.get("realizado").as(String.class)), "%" + bpProyInvFileRespDTO.getRealizado().toLowerCase() + "%"));
        }
        if (bpProyInvFileRespDTO.getFecha() != null && !"".equals(bpProyInvFileRespDTO.getFecha())) {
            Predicate p = QueryUtils.filtroFechas("fecha", bpProyInvFileRespDTO.getFecha(),
                    NHSPDDConstantes.FORMATO_FECHA_FILTRO, cb, bpProyInvFileResp);
            predicates.add(p);
        }
        if (bpProyInvFileRespDTO.getIdArchUcm() != null && !"".equals(bpProyInvFileRespDTO.getIdArchUcm())) {
            predicates.add(
                    cb.like(cb.lower(bpProyInvFileResp.get("idArchUcm").as(String.class)), "%" + bpProyInvFileRespDTO.getIdArchUcm().toLowerCase() + "%"));
        }
        if (bpProyInvFileRespDTO.getIdProyInversion() != null) {
            predicates.add(
                    cb.equal(bpProyInvFileResp.get("idProyInversion").get("idProyInversion").as(String.class), bpProyInvFileRespDTO.getIdProyInversion()));
        }
        if (bpProyInvFileRespDTO.getPeso() != null) {
            predicates.add(
                    cb.like(bpProyInvFileResp.get("peso").as(String.class), "%" + bpProyInvFileRespDTO.getPeso() + "%"));
        }
        if (bpProyInvFileRespDTO.getRutaTemporal() != null && !"".equals(bpProyInvFileRespDTO.getRutaTemporal())) {
            predicates.add(
                    cb.like(cb.lower(bpProyInvFileResp.get("rutaTemporal").as(String.class)), "%" + bpProyInvFileRespDTO.getRutaTemporal().toLowerCase() + "%"));
        }
        if (bpProyInvFileRespDTO.getVersion() != null) {
            predicates.add(
                    cb.like(bpProyInvFileResp.get("version").as(String.class), "%" + bpProyInvFileRespDTO.getVersion() + "%"));
        }

        if (bpProyInvFileRespDTO.getEstadoCertificador() != null) {
            predicates.add(
                    cb.equal(bpProyInvFileResp.get("estadoCertificador").as(Boolean.class), bpProyInvFileRespDTO.getEstadoCertificador()));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (bpProyInvFileRespDTO.getColumnaOrdenar() != null) {
            if (bpProyInvFileRespDTO.getTipoOrden().equals("asc")) {
                if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("idViabResp")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("idViabResp")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("consecutivo")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("nombre")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("nombre")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("realizado")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("realizado")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("fecha")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("fecha")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("idArchUcm")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("idArchUcm")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("idProyInversion").get("idProyInversion")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("peso")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("peso")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("rutaTemporal")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("rutaTemporal")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("version")) {
                    cq.orderBy(cb.asc(bpProyInvFileResp.get("version")));
                }
            } else {
                if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("idViabResp")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("idViabResp")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("consecutivo")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("nombre")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("nombre")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("realizado")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("realizado")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("fecha")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("fecha")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("idArchUcm")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("idArchUcm")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("idProyInversion").get("idProyInversion")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("peso")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("peso")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("rutaTemporal")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("rutaTemporal")));
                } else if (bpProyInvFileRespDTO.getColumnaOrdenar().equalsIgnoreCase("version")) {
                    cq.orderBy(cb.desc(bpProyInvFileResp.get("version")));
                }
            }

        } else {
            cq.orderBy(cb.desc(bpProyInvFileResp.get("idViabResp")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(BpProyInvFileResp.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<BpProyInvFileResp> obtenerTodosPorIdProyInversion(Long idProyInversion) {
        return BpProyInvFileRespRepository.obtenerTodosPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvFileResp obtenerProyInvFileRespPorIdroyInv(Long idProyInversion) {

        return BpProyInvFileRespRepository.obtenerProyInvFileRespPorIdroyInv(idProyInversion);
    }

}
