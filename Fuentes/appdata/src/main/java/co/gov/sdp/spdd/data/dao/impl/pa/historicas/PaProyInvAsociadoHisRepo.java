package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaProyInvAsociadoHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaProyInvAsociadoHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaProyInvAsociadoHis;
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
 * Implementacion del servicio que permite la inyeccion del reporsitorio ProyInvAsociadoHis
 *
 * @author Freddy Sabogal
 * @version 1.0 01/09/2022
 */

@Service
public class PaProyInvAsociadoHisRepo extends OperacionesBasicasFacade<PaProyInvAsociadoHis, Long>
        implements IPaProyInvAsociadoHisServiceRepo, Serializable {

    @Autowired
    IPaProyInvAsociadoHisRepo iPaProyInvAsociadoHisRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaProyInvAsociadoHis, Long> getRepo() {

        return iPaProyInvAsociadoHisRepo;
    }

    @Override
    public List<PaProyInvAsociadoHis> obtenerPorProyectoInversion(Long idProyInversion) {
        return iPaProyInvAsociadoHisRepo.obtenerPorProyectoInversion(idProyInversion);
    }

    @Override
    public FiltroDTO filtrarPorCampo(PaProyInvAsociadoDTO paProyInvAsociadoDTO, Long inicio, Integer limite) throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaProyInvAsociadoHis> cq = cb.createQuery(PaProyInvAsociadoHis.class);
        Root<PaProyInvAsociadoHis> proyAsociado = cq.from(PaProyInvAsociadoHis.class);
        List<Predicate> predicates = new ArrayList<>();

        if (paProyInvAsociadoDTO.getIdPaProyInv() != null) {
            predicates.add(
                    cb.equal(proyAsociado.get("idPaProyInv").get("idPaProyInv").as(String.class), paProyInvAsociadoDTO.getIdPaProyInv()));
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
        if (paProyInvAsociadoDTO.getIdPlanLocal() != null) {
            predicates.add(cb.equal(proyAsociado.get("idPaProyInv").get("apertura").as(String.class),
                    paProyInvAsociadoDTO.getIdPlanApertura()));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (paProyInvAsociadoDTO.getColumnaOrdenar() != null) {
            if (paProyInvAsociadoDTO.getTipoOrden().equals("asc")) {
                if (paProyInvAsociadoDTO.getColumnaOrdenar().equalsIgnoreCase("idPaProyInv")) {
                    cq.orderBy(cb.asc(proyAsociado.get("idPaProyInv").get("idPaProyInv")));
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
                    cq.orderBy(cb.desc(proyAsociado.get("idPaProyInv").get("idPaProyInv")));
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
            cq.orderBy(cb.desc(proyAsociado.get("idPaProyInv").get("idPaProyInv")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaProyInvAsociadoHis.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public PaProyInvAsociadoHis obtenerProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura) {
        return iPaProyInvAsociadoHisRepo.obtenerProyectoInversionAsociado(codigoProyecto, codigoEntidad,
                idPlanDesarrollo, idPlanApertura);
    }
    @Override
    public PaProyInvAsociadoHis obtenerProyectoInversionAsociadoSeguimiento(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura) {
        List<PaProyInvAsociadoHis>registros=iPaProyInvAsociadoHisRepo.obtenerProyectoInversionAsociadoSeguimiento(codigoProyecto, codigoEntidad,
                idPlanDesarrollo, idPlanApertura);
        if(registros!=null){
            return registros.get(0);
        }
        return null;
    }

    @Override
    public PaProyInvAsociadoHis obtenerProyectoInversionAsociadoPorIdProyInvHis(Long idProyInversion, Long idPlanApertura) {
        return iPaProyInvAsociadoHisRepo.obtenerProyectoInversionAsociadoPorIdProyInvHis(idProyInversion, idPlanApertura);
    }

    @Override
    public List<PaProyInvAsociadoHis> obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(Long idPlanDesarrollo, String codigoEntidad, Long idPlanAperturaAnterior) {
        return iPaProyInvAsociadoHisRepo.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(idPlanDesarrollo, codigoEntidad, idPlanAperturaAnterior);
    }
}
