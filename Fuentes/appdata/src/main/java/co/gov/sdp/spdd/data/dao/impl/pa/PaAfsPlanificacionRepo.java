package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAfsPlanificacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaAfsPlanificacionRepo;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.model.pa.PaVersionProyecto;
import co.gov.sdp.spdd.data.model.view.VPlanificacionesEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.*;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaAfsPlanificacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
@Service
public class PaAfsPlanificacionRepo extends OperacionesBasicasFacade<PaAfsPlanificacion, Long>
        implements IPaAfsPlanificacionServiceRepo, Serializable {

    @Autowired
    IPaAfsPlanificacionRepo iPaAfsPlanificacionRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaAfsPlanificacion, Long> getRepo() {

        return iPaAfsPlanificacionRepository;
    }

    @Override
    public List<PaAfsPlanificacion> consultarTodosPlanificacionPorIdPlanDesarrollo(Long idPlanDesarrollo) {

        return iPaAfsPlanificacionRepository.obtenerPlanificacionesPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(Long idPlanDesarrollo,
                                                                                  Long idLsProceso) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPlanDesarrollo,
                idLsProceso);
    }

    @Override
    public FiltroDTO obtenerPorFiltro(PaAfsPlanificacionDTO paAfsPlanificacionDTO, Long inicio, Integer limite)
            throws SpddExceptions, ParseException {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaAfsPlanificacion> cq = cb.createQuery(PaAfsPlanificacion.class);
        Root<PaAfsPlanificacion> componenteRoot = cq.from(PaAfsPlanificacion.class);
        List<Predicate> predicates = new ArrayList<>();

        Subquery<PaVersionProyecto> subqueryVersionProyecto = cq.subquery(PaVersionProyecto.class);
        Root<PaVersionProyecto> rootVersionProyecto = subqueryVersionProyecto.from(PaVersionProyecto.class);

        if (paAfsPlanificacionDTO.getIdPlanificacion() != null) {
            predicates.add(cb.like(componenteRoot.get("idPlanificacion").as(String.class),
                    "%" + paAfsPlanificacionDTO.getIdPlanificacion() + "%"));
        }

        if (paAfsPlanificacionDTO.getIdLsTipoPlan() != null) {
            predicates.add(cb.like(componenteRoot.get("idLsTipoPlan").get("idArgumento").as(String.class),
                    "%" + paAfsPlanificacionDTO.getIdLsTipoPlan() + "%"));
        }

        if (paAfsPlanificacionDTO.getResultadoLsTipoPlan() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idLsTipoPlan").get("resultado").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getResultadoLsTipoPlan().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getIdLsProceso() != null) {
            predicates.add(cb.like(componenteRoot.get("idLsProceso").get("idArgumento").as(String.class),
                    "%" + paAfsPlanificacionDTO.getIdLsProceso() + "%"));
        }

        if (paAfsPlanificacionDTO.getResultadoLsProceso() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idLsProceso").get("resultado").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getResultadoLsProceso().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getFechaReporte() != null) {
            predicates.add(cb.equal(componenteRoot.get("fechaReporte"), new SimpleDateFormat("dd/MM/yyyy").parse(paAfsPlanificacionDTO.getFechaReporte())));
        }
        if (paAfsPlanificacionDTO.getVigencia() != null) {
            predicates.add(cb.like(componenteRoot.get("vigencia").as(String.class),
                    "%" + paAfsPlanificacionDTO.getVigencia() + "%"));
        }
        if (paAfsPlanificacionDTO.getConsecutivo() != null) {
            predicates.add(cb.like(componenteRoot.get("consecutivo").as(String.class),
                    "%" + paAfsPlanificacionDTO.getConsecutivo() + "%"));
        }
        if (paAfsPlanificacionDTO.getFechaInicioEal() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("fechaInicioEal").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getFechaInicioEal().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getHoraInicioEal() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("horaInicioEal").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getHoraInicioEal().toLowerCase() + "%"));
        }
        if (paAfsPlanificacionDTO.getFechaFinalEal() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("fechaFinalEal").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getFechaFinalEal().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getHoraFinalEal() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("horaFinalEal").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getHoraFinalEal().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getAlMediaEal() != null) {
            predicates.add(cb.like(componenteRoot.get("alMediaEal").as(String.class),
                    "%" + paAfsPlanificacionDTO.getAlMediaEal() + "%"));
        }
        if (paAfsPlanificacionDTO.getAlAltaEal() != null) {
            predicates.add(cb.like(componenteRoot.get("alAltaEal").as(String.class),
                    "%" + paAfsPlanificacionDTO.getAlAltaEal() + "%"));
        }
        if (paAfsPlanificacionDTO.getLimiteDevolucion() != null) {
            predicates.add(cb.like(componenteRoot.get("limiteDevolucion").as(String.class),
                    "%" + paAfsPlanificacionDTO.getLimiteDevolucion() + "%"));
        }
        if (paAfsPlanificacionDTO.getIdLsTipoSeguimiento() != null) {
            predicates.add(cb.like(componenteRoot.get("idLsTipoSeguimiento").get("idArgumento").as(String.class),
                    "%" + paAfsPlanificacionDTO.getIdLsTipoSeguimiento() + "%"));
        }

        if (paAfsPlanificacionDTO.getObservaciones() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("observaciones").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getObservaciones().toLowerCase() + "%"));
        }
        if (paAfsPlanificacionDTO.getDescripcion() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("descripcion").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getDescripcion().toLowerCase() + "%"));
        }
        if (paAfsPlanificacionDTO.getIdPlanDesarrollo() != null) {
            predicates.add(cb.like(componenteRoot.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
                    "%" + paAfsPlanificacionDTO.getIdPlanDesarrollo() + "%"));
        }
        if (paAfsPlanificacionDTO.getNombrePlanDesarrollo() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idPlanDesarrollo").get("nombrePlan").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getNombrePlanDesarrollo().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getIdPlanLocal() != null) {
            predicates.add(cb.like(componenteRoot.get("idPlanLocal").get("idPlanLocal").as(String.class),
                    "%" + paAfsPlanificacionDTO.getIdPlanDesarrollo() + "%"));
        }
        if (paAfsPlanificacionDTO.getFechaInicioSdp() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("fechaInicioSdp").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getFechaInicioSdp().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getHoraInicioSdp() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("horaInicioSdp").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getHoraInicioSdp().toLowerCase() + "%"));
        }
        if (paAfsPlanificacionDTO.getFechaFinalSdp() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("fechaFinalSdp").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getFechaFinalSdp().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getHoraFinalSdp() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("horaFinalSdp").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getHoraFinalSdp().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getFechaInicioN2() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("fechaInicioN2").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getFechaInicioN2().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getHoraInicioN2() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("horaInicioN2").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getHoraInicioN2().toLowerCase() + "%"));
        }
        if (paAfsPlanificacionDTO.getFechaFinN2() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("fechaFinN2").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getFechaFinN2().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getHoraFinN2() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("horaFinN2").as(String.class)),
                    "%" + paAfsPlanificacionDTO.getHoraFinN2().toLowerCase() + "%"));
        }

        if (paAfsPlanificacionDTO.getAlMediaN2() != null) {
            predicates.add(cb.like(componenteRoot.get("alMediaN2").as(String.class),
                    "%" + paAfsPlanificacionDTO.getAlMediaN2() + "%"));
        }
        if (paAfsPlanificacionDTO.getAlAltaN2() != null) {
            predicates.add(cb.like(componenteRoot.get("alAltaN2").as(String.class),
                    "%" + paAfsPlanificacionDTO.getAlAltaN2() + "%"));
        }

        if (paAfsPlanificacionDTO.getTraspasoSumaRepro() != null) {
            predicates.add(cb.equal(componenteRoot.get("traspasoSumaRepro").as(Boolean.class),
                    paAfsPlanificacionDTO.getTraspasoSumaRepro()));
        }

        if (paAfsPlanificacionDTO.isFiltrarPAApertura()) {
            List<Predicate> predicados = new ArrayList<>();
            predicados.add(cb.equal(rootVersionProyecto.get("idPlanApertura").get("idPlanificacion").get("idPlanificacion"),
                    componenteRoot.get("idPlanificacion")));
            predicados.add(cb.equal(rootVersionProyecto.get("idPlanApertura").get("codigoEntidad").get("codigoEntidad"),
                    paAfsPlanificacionDTO.getCodigoEntidad()));
            subqueryVersionProyecto.select(rootVersionProyecto).where(predicados.toArray(new Predicate[0]));
            predicates.add(cb.exists(subqueryVersionProyecto));
        }
        if (paAfsPlanificacionDTO.isFiltrarPAValidacion()) {
            List<Predicate> predicados = new ArrayList<>();
            predicados.add(cb.equal(rootVersionProyecto.get("idPlanValidacion").get("idPlanificacion").get("idPlanificacion"),
                    componenteRoot.get("idPlanificacion")));
            predicados.add(cb.equal(rootVersionProyecto.get("idPlanValidacion").get("codigoEntidad").get("codigoEntidad"),
                    paAfsPlanificacionDTO.getCodigoEntidad()));
            subqueryVersionProyecto.select(rootVersionProyecto).where(predicados.toArray(new Predicate[0]));
            predicates.add(cb.exists(subqueryVersionProyecto));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (paAfsPlanificacionDTO.getColumnaOrdenar() != null
                && !"".equals(paAfsPlanificacionDTO.getColumnaOrdenar())) {
            if (paAfsPlanificacionDTO.getTipoOrden().equalsIgnoreCase("asc")) {
                if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanificacion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPlanificacion")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoPlan")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsTipoPlan").get("idArgumento")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsTipoPlan")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsTipoPlan").get("resultado")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsProceso")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsProceso").get("idArgumento")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsProceso")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsProceso").get("resultado")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaReporte")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaReporte")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.asc(componenteRoot.get("vigencia")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("consecutivo")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaInicioEal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaInicioEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaInicioEal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("horaInicioEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaFinalEal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaFinalEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaFinalEal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("horaFinalEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alMediaEal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("alMediaEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alAltaEal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("alAltaEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("limiteDevolucion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("limiteDevolucion")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoSeguimiento")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsTipoSeguimiento").get("idArgumento")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("observaciones")) {
                    cq.orderBy(cb.asc(componenteRoot.get("observaciones")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("descripcion")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("nombrePlanDesarrollo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPlanDesarrollo").get("nombrePlan")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPlanLocal").get("idPlanLocal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaInicioSdp")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaInicioSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaInicioSdp")) {
                    cq.orderBy(cb.asc(componenteRoot.get("horaInicioSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaFinalSdp")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaFinalSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaFinalSdp")) {
                    cq.orderBy(cb.asc(componenteRoot.get("horaFinalSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaInicioN2")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaInicioN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaInicioN2")) {
                    cq.orderBy(cb.asc(componenteRoot.get("horaInicioN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaFinN2")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaFinN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaFinN2")) {
                    cq.orderBy(cb.asc(componenteRoot.get("horaFinN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alMediaN2")) {
                    cq.orderBy(cb.asc(componenteRoot.get("alMediaN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alAltaN2")) {
                    cq.orderBy(cb.asc(componenteRoot.get("alAltaN2")));
                }
            } else {
                if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanificacion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idPlanificacion")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoPlan")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsTipoPlan").get("idArgumento")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsTipoPlan")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsTipoPlan").get("resultado")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsProceso")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsProceso").get("idArgumento")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsProceso")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsProceso").get("resultado")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaReporte")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaReporte")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.desc(componenteRoot.get("vigencia")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
                    cq.orderBy(cb.desc(componenteRoot.get("consecutivo")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaInicioEal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaInicioEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaInicioEal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("horaInicioEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaFinalEal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaFinalEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaFinalEal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("horaFinalEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alMediaEal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("alMediaEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alAltaEal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("alAltaEal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("limiteDevolucion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("limiteDevolucion")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoSeguimiento")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsTipoSeguimiento").get("idArgumento")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("observaciones")) {
                    cq.orderBy(cb.desc(componenteRoot.get("observaciones")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("descripcion")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idPlanDesarrollo").get("idPlanDesarrollo")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("nombrePlanDesarrollo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idPlanDesarrollo").get("nombrePlan")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idPlanLocal").get("idPlanLocal")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaInicioSdp")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaInicioSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaInicioSdp")) {
                    cq.orderBy(cb.desc(componenteRoot.get("horaInicioSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaFinalSdp")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaFinalSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaFinalSdp")) {
                    cq.orderBy(cb.desc(componenteRoot.get("horaFinalSdp")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaInicioN2")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaInicioN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaInicioN2")) {
                    cq.orderBy(cb.desc(componenteRoot.get("horaInicioN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("fechaFinN2")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaFinN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("horaFinN2")) {
                    cq.orderBy(cb.desc(componenteRoot.get("horaFinN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alMediaN2")) {
                    cq.orderBy(cb.desc(componenteRoot.get("alMediaN2")));
                } else if (paAfsPlanificacionDTO.getColumnaOrdenar().equalsIgnoreCase("alAltaN2")) {
                    cq.orderBy(cb.desc(componenteRoot.get("alAltaN2")));
                }
            }
        } else {
            cq.orderBy(cb.asc(componenteRoot.get("idPlanificacion")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaAfsPlanificacion.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<PaAfsPlanificacion> obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc();
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(Long idPlanDesarrollo,
                                                                                              Long idLsTipoPlan, Long idLsProceso, Long vigencia) throws SpddExceptions {

        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(idPlanDesarrollo,
                idLsTipoPlan, idLsProceso, vigencia);
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProcesoSinVigencia(Long idPlanDesarrollo, Long idLsTipoPlan, Long idLsProceso) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProcesoSinVigencia(idPlanDesarrollo,
                idLsTipoPlan, idLsProceso);
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(Long idPlanDesarrollo,
                                                                                   Long idLsTipoPlan) throws SpddExceptions {

        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(idPlanDesarrollo,
                idLsTipoPlan);
    }

    /**
     * Metodod que permite consultar las planificaciones por idPlanDesarrollo y vigencia
     *
     * @param idPlanDesarrollo Long que representa el identificador un Plan de desarrollo
     * @param vigencia         Long que representa la vigencia por la cual se quiere buscar
     * @param idLsProceso      Long que representa el identificador del proceso
     * @return Lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    public List<PaAfsPlanificacion> consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) {
        return iPaAfsPlanificacionRepository.obtenerPlanificacionesPorIdPddYVigencia(idPlanDesarrollo, vigencia, idLsProceso);
    }

    @Override
    public List<PaAfsPlanificacion> fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPlanDesarrollo, idLsProceso);
    }

    @Override
    public PaAfsPlanificacion obtenerPlanificacionRecientePorEntidadYDesagregacion(String codigoEntidad) {
        return iPaAfsPlanificacionRepository.obtenerPlanificacionRecientePorEntidadYDesagregacion(codigoEntidad);
    }

    @Override
    public void actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(Long idPlanificacion, boolean traspasoSumaRepro) {
        iPaAfsPlanificacionRepository.actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(idPlanificacion, traspasoSumaRepro);
    }

    @Override
    public List<VPlanificacionesEntidad> obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtnerVPlanificacionEntidadPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVTipoValidacionPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVPlanificacionAperturaPorEntidadPDDAnio(codigoEntidad, idPlanDesarrollo, tipo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        List<Object[]> lista_planificaciones = iPaAfsPlanificacionRepository.obtenerVPlanificacionAperturaPorEntidadPDD(codigoEntidad, idPlanDesarrollo);
        List<VPlanificacionesEntidad> lista_entidades = new ArrayList<VPlanificacionesEntidad>();
        for (Object[] planificacion : lista_planificaciones) {
            VPlanificacionesEntidad planificacionEntidad = new VPlanificacionesEntidad();
            planificacionEntidad.setTipo(planificacion[0].toString());
            planificacionEntidad.setIdValidacion(Long.parseLong(planificacion[1].toString()));
            planificacionEntidad.setCodigoEntidad(planificacion[2].toString());
            String sDate1 = planificacion[3].toString();
            Date date1;
            try {
                date1 = new SimpleDateFormat("yyyy-MM-dd").parse(sDate1);
                planificacionEntidad.setFecha(date1);
            } catch (ParseException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            planificacionEntidad.setIdPlanificacion(Long.parseLong(planificacion[4].toString()));
            planificacionEntidad.setVigencia(Long.parseLong(planificacion[5].toString()));
            planificacionEntidad.setIdPlanDesarrollo(Long.parseLong(planificacion[6].toString()));
            planificacionEntidad.setIdLsProceso(Long.parseLong(planificacion[7].toString()));

            lista_entidades.add(planificacionEntidad);
        }
        return lista_entidades;
    }

    @Override
    public List<VPlanificacionesEntidad> obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtnerVPlanificacionApertura(codigoEntidad, idPlanDesarrollo, fecha, tipo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVPlanificacionesEntidadPorCodigoPlan(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVPlanificacionVersionValidacion(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
    }


    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVPlanificacionVersionValidacionEntidadPdd(codigoEntidad, idPlanDesarrollo, idPlanificacion);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(codigoEntidad, idPlanDesarrollo, idPlanificacion);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerVPlanificacionesVersionValidacionSeguimiento(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
    }

    @Override
    public List<PaAfsPlanificacion> obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia, Long idLsProceso, Long idSegDistrital) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerFechaCorteSeguimientoDistrital(pdd, vigencia, idLsProceso, idSegDistrital);
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions {
        if (codigoEntidad.equals("0")) {
            return iPaAfsPlanificacionRepository.obtenerPlanificacionSeguimientoPorPDD(pdd);
        } else {
            return iPaAfsPlanificacionRepository.obtenerPlanificacionSeguimientoPorPDDYEntidad(pdd, codigoEntidad);
        }
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorTipoPlanPDDYEntidad(Long pdd, String codigoEntidad, Long reglaNegocioTipoPlan) throws SpddExceptions {
        if (codigoEntidad.equals("0")) {
            return iPaAfsPlanificacionRepository.obtenerPlanificacionSeguimientoPorPDDYTipoPlan(pdd, reglaNegocioTipoPlan);
        } else {
            return iPaAfsPlanificacionRepository.obtenerPlanificacionSeguimientoPorPDDYEntidad(pdd, codigoEntidad);
        }
    }

    @Override
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(Long idPlanDesarrollo, Long vigencia, Long idPlanificacion, Long idLsTipoPlan) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(idPlanDesarrollo, vigencia, idPlanificacion, idLsTipoPlan);
    }

    @Override
    public List<PaAfsPlanApertura> obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(Long idPdd, String codigoEntidad, Long vigencia, Long estado, Long planificacionActual) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(idPdd, codigoEntidad, vigencia, estado, planificacionActual);
    }

    @Override
    public List<PaAfsPlanificacion> obtenerFechaCorteSeguimientoLocal(Long pdd, Long vigencia, Long reglaSeguimiento, Long reglaProcesoLocal, String codigoEntidad) throws SpddExceptions {
        return iPaAfsPlanificacionRepository.obtenerFechaCorteSeguimientoLocal(pdd, vigencia, reglaSeguimiento, reglaProcesoLocal, codigoEntidad);
    }
}
