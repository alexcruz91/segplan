package co.gov.sdp.spdd.data.dao.impl.pa;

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
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaProyInvAsociadoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaProyInvAsociadoRepo;
import co.gov.sdp.spdd.data.model.pa.PaProyInvAsociado;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad PaProyInvAsociado
 *
 * @author Nicolas Palacios Rios
 * @version 1.0 21/08/2020
 */
@Service
public class PaProyInvAsociadoRepo extends OperacionesBasicasFacade<PaProyInvAsociado, Long>
        implements IPaProyInvAsociadoServiceRepo, Serializable {

    @Autowired
    IPaProyInvAsociadoRepo paProyInvAsociadoRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaProyInvAsociado, Long> getRepo() {
        return paProyInvAsociadoRepository;
    }

    @Override
    public PaProyInvAsociado obtenerPorVersionVigenciaYCodigo(Long codigo, Long version) {
        return paProyInvAsociadoRepository.obtenerPorVersionVigenciaYCodigo(codigo, version);
    }

    @Override
    public PaProyInvAsociado obtenerProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad,
                                                              Long idPlanDesarrollo) {
        return paProyInvAsociadoRepository.obtenerProyectoInversionAsociado(codigoProyecto, codigoEntidad,
                idPlanDesarrollo);
    }

    @Override
    public FiltroDTO filtrarPorCampo(PaProyInvAsociadoDTO paProyInvAsociadoDTO, Long inicio, Integer limite) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaProyInvAsociado> cq = cb.createQuery(PaProyInvAsociado.class);
        Root<PaProyInvAsociado> proyAsociado = cq.from(PaProyInvAsociado.class);
        List<Predicate> predicates = new ArrayList<>();

        if (paProyInvAsociadoDTO.getIdPaProyInv() != null) {
            predicates.add(
                    cb.equal(proyAsociado.get("idPaProyInv").as(String.class), paProyInvAsociadoDTO.getIdPaProyInv()));
        }

        if (paProyInvAsociadoDTO.getVersion() != null) {
            predicates.add(cb.equal(proyAsociado.get("version").as(String.class), paProyInvAsociadoDTO.getVersion()));
        }

        if (paProyInvAsociadoDTO.getPonderacion() != null) {
            predicates.add(
                    cb.equal(proyAsociado.get("ponderacion").as(String.class), paProyInvAsociadoDTO.getPonderacion()));
        }

        if (paProyInvAsociadoDTO.getCodigoProyInv() != null) {
            predicates.add(
                    cb.equal(proyAsociado.get("codigo").as(String.class), paProyInvAsociadoDTO.getCodigoProyInv()));
        }

        if (paProyInvAsociadoDTO.getIdProyInversion() != null) {
            predicates.add(cb.equal(proyAsociado.get("idProyInversion").get("idProyInversion").as(String.class),
                    paProyInvAsociadoDTO.getIdProyInversion()));
        }

        if (paProyInvAsociadoDTO.getCodigoEntidad() != null && !"".equals(paProyInvAsociadoDTO.getCodigoEntidad())) {
            predicates.add(cb.equal(proyAsociado.get("codigoEntidad").get("codigoEntidad").as(String.class),
                    paProyInvAsociadoDTO.getCodigoEntidad()));
        }

        if (paProyInvAsociadoDTO.getIdPlanDesarrollo() != null) {
            predicates.add(cb.equal(proyAsociado.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
                    paProyInvAsociadoDTO.getIdPlanDesarrollo()));
        }

        if (paProyInvAsociadoDTO.getIdPlanLocal() != null) {
            predicates.add(cb.equal(proyAsociado.get("idPlanLocal").get("idPlanLocal").as(String.class),
                    paProyInvAsociadoDTO.getIdPlanLocal()));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (paProyInvAsociadoDTO.getColumnaOrdenar() != null) {
            if (paProyInvAsociadoDTO.getTipoOrden().equals("asc")) {
                if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPaProyInv")) {
                    cq.orderBy(cb.asc(proyAsociado.get("idPaProyInv")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("version")) {
                    cq.orderBy(cb.asc(proyAsociado.get("version")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
                    cq.orderBy(cb.asc(proyAsociado.get("ponderacion")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.asc(proyAsociado.get("vigencia")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("codigoProyInv")) {
                    cq.orderBy(cb.asc(proyAsociado.get("codigo")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
                    cq.orderBy(cb.asc(proyAsociado.get("idProyInversion")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
                    cq.orderBy(cb.asc(proyAsociado.get("idPlanLocal").get("idPlanLocal")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                    cq.orderBy(cb.asc(proyAsociado.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                }
            } else {
                if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPaProyInv")) {
                    cq.orderBy(cb.desc(proyAsociado.get("idPaProyInv")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("version")) {
                    cq.orderBy(cb.desc(proyAsociado.get("version")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
                    cq.orderBy(cb.desc(proyAsociado.get("ponderacion")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.desc(proyAsociado.get("vigencia")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("codigoProyInv")) {
                    cq.orderBy(cb.desc(proyAsociado.get("codigo")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
                    cq.orderBy(cb.desc(proyAsociado.get("idProyInversion")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
                    cq.orderBy(cb.desc(proyAsociado.get("idPlanLocal").get("idPlanLocal")));
                } else if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                    cq.orderBy(cb.desc(proyAsociado.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                }
            }
        } else {
            cq.orderBy(cb.desc(proyAsociado.get("idPaProyInv")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaProyInvAsociado.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public PaProyInvAsociado obtenerProyectoInversionAsociadoPorIdProyInv(Long idProyInversion) {

        return paProyInvAsociadoRepository.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion);
    }

    @Override
    public List<PaProyInvAsociado> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(Long idPlanDesarrollo,
                                                                                       String codigoEntidad) {
        return paProyInvAsociadoRepository.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(idPlanDesarrollo,
                codigoEntidad);
    }

    @Override
    public List<PaProyInvAsociado> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
    		Long idPlanDesarrollo, String codigoEntidad, Long idProyectoInversion) {
        return paProyInvAsociadoRepository.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadYProyectoInversion(idPlanDesarrollo,
                codigoEntidad, idProyectoInversion);
    }
}
