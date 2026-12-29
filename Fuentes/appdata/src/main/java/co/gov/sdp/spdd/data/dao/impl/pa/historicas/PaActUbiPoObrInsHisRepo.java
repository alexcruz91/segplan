package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiPoObrInsHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiPoObrInsHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoObrInsHis;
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
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiPoObrInsHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiPoObrInsHisRepo extends OperacionesBasicasFacade<PaActUbiPoObrInsHis, Long>
        implements IPaActUbiPoObrInsHisServiceRepo {

    @Autowired
    IPaActUbiPoObrInsHisRepo paActUbiPotObraInstrRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaActUbiPoObrInsHis, Long> getRepo() {
        return paActUbiPotObraInstrRepository;
    }

    @Override
    public PaActUbiPoObrInsHis obtenerPorIdProyectoInstrumentoHis(Long idProyectoInstrumento) {

        return paActUbiPotObraInstrRepository.obtenerPorIdProyectoInstrumentoHis(idProyectoInstrumento);
    }

    @Override
    public PaActUbiPoObrInsHis obtenerPorIdUbiObraHis(Long idUbiObra) {

        return paActUbiPotObraInstrRepository.obtenerPorIdUbiObraHis(idUbiObra);
    }

    @Override
    public List<PaActUbiPoObrInsHis> obtenerTodosPorIdProyectoInstrumentoHis(Long idProyectoInstrumento) {
        return paActUbiPotObraInstrRepository.obtenerTodosPorIdProyectoInstrumentoHis(idProyectoInstrumento);
    }

    @Override
    public FiltroDTO filtrarPorCampoHis(PaActUbiPotObraInstrDTO paActUbiPotObraInstr, Long inicio, Integer limite)
            throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaActUbiPoObrInsHis> cq = cb.createQuery(PaActUbiPoObrInsHis.class);
        Root<PaActUbiPoObrInsHis> paActUbiPotInstr = cq.from(PaActUbiPoObrInsHis.class);
        List<Predicate> predicates = new ArrayList<>();
        if(paActUbiPotObraInstr.getIdPlanAperturaAnterior() != null && !paActUbiPotObraInstr.getIdPlanAperturaAnterior().equals(0L)){
            predicates.add(cb.equal(paActUbiPotInstr.get("idPotInstr").get("version").as(String.class),
                    paActUbiPotObraInstr.getIdPlanAperturaAnterior()));
        }
        if (paActUbiPotObraInstr.getIdPotInstr() != null) {
            predicates.add(cb.equal(paActUbiPotInstr.get("idPotInstr").get("idPotInstr").as(String.class),
                    paActUbiPotObraInstr.getIdPotInstr()));
        }
        if (paActUbiPotObraInstr.getStringLsDenominacionPotInstrumento() != null
                && !"".equals(paActUbiPotObraInstr.getStringLsDenominacionPotInstrumento())) {
            predicates.add(cb.like(cb.lower(
                            paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("denominacion")
                                    .get("resultado").as(String.class)),
                    "%" + paActUbiPotObraInstr.getStringLsDenominacionPotInstrumento().toLowerCase() + "%"));
        }
        if (paActUbiPotObraInstr.getIdUbiObra() != null) {
            predicates.add(cb.equal(paActUbiPotInstr.get("idUbiObra").get("idUbiObra").get("idUbiObra").as(String.class),
                    paActUbiPotObraInstr.getIdUbiObra()));
        }
        if (paActUbiPotObraInstr.getIdProyectoInstrumento() != null) {
            predicates.add(cb.equal(
                    paActUbiPotInstr.get("idProyectoInstrumento").get("idProyectoInstrumento").as(String.class),
                    paActUbiPotObraInstr.getIdProyectoInstrumento()));
        }
        if (paActUbiPotObraInstr.getStringCodigoPotInstrumento() != null
                && !"".equals(paActUbiPotObraInstr.getStringCodigoPotInstrumento())) {
            predicates.add(cb.like(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")
                    .as(String.class), "%" + paActUbiPotObraInstr.getStringCodigoPotInstrumento() + "%"));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        if (paActUbiPotObraInstr.getColumnaOrdenar() != null) {
            if (paActUbiPotObraInstr.getTipoOrden().equals("asc")) {
                if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idPotInstr")) {
                    cq.orderBy(cb.asc(paActUbiPotInstr.get("idPotInstr")));
                } else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idUbiObra")) {
                    cq.orderBy(cb.asc(paActUbiPotInstr.get("idUbiObra").get("idUbiObra")));
                } else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idProyectoInstrumento"))
                {
                    cq.orderBy(cb.asc(paActUbiPotInstr.get("idProyectoInstrumento").get("idProyectoInstrumento")));
                } else if (paActUbiPotObraInstr.getColumnaOrdenar()
                        .equalsIgnoreCase("stringLsDenominacionPotInstrumento")) {
                    cq.orderBy(cb.asc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento")
                            .get("denominacion").get("resultado")));
                } else if
                (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("stringCodigoPotInstrumento")) {
                    cq.orderBy(cb
                            .asc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")));
                }
            } else{
                if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idPotInstr")) {
                    cq.orderBy(cb.desc(paActUbiPotInstr.get("idPotInstr")));
                } else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idUbiObra")) {
                    cq.orderBy(cb.desc(paActUbiPotInstr.get("idUbiObra").get("idUbiObra")));
                } else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idProyectoInstrumento"))
                {
                    cq.orderBy(cb.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idProyectoInstrumento")));
                } else if (paActUbiPotObraInstr.getColumnaOrdenar()
                        .equalsIgnoreCase("stringLsDenominacionPotInstrumento")) {
                    cq.orderBy(cb.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento")
                            .get("denominacion").get("resultado")));
                } else if
                (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("stringCodigoPotInstrumento")) {
                    cq.orderBy(cb
                            .desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")));
                }
            }
        } else{
            cq.orderBy(cb.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaActUbiPoObrInsHis.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());

        return res;
    }

    @Override
    public PaActUbiPoObrInsHis obtenerPorIdUbiObraYidProyInstrumentoHis(Long idUbiObra, Long idProyectoInstrumento) {
        return paActUbiPotObraInstrRepository.obtenerPorIdUbiObraYidProyInstrumentoHis(idUbiObra, idProyectoInstrumento);
    }

}
