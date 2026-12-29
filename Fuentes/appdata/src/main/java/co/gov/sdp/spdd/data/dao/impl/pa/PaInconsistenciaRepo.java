package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaInconsistenciaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaInconsistenciaRepo;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistencia;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistenciaSeg;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;
import co.gov.sdp.spdd.data.model.pa.historicas.PaInconsistenciaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaInconsistencia
 *
 * @author Nicolas Palacios Rios
 * @version 1.0 18/08/2020
 */
@Service
public class PaInconsistenciaRepo extends OperacionesBasicasFacade<PaInconsistencia, Long>
        implements IPaInconsistenciaServiceRepo, Serializable {

    @Autowired
    IPaInconsistenciaRepo paInconsistenciaRepository;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<PaInconsistencia, Long> getRepo() {
        return paInconsistenciaRepository;
    }

    @Override
    public FiltroDTO obtenerPorFiltro(PaInconsistenciaDTO paInconsistenciaDTO, Long inicio, Integer limite)
            throws SpddExceptions {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PaInconsistencia> cq = cb.createQuery(PaInconsistencia.class);
        Root<PaInconsistencia> componenteRoot = cq.from(PaInconsistencia.class);
        List<Predicate> predicates = new ArrayList<>();

        if (paInconsistenciaDTO.getIdInconsistencia() != null) {
            predicates.add(cb.like(componenteRoot.get("idInconsistencia").as(String.class),
                    "%" + paInconsistenciaDTO.getIdInconsistencia() + "%"));
        }
        if (paInconsistenciaDTO.getModulo() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                    "%" + paInconsistenciaDTO.getModulo().toLowerCase() + "%"));
        }
        if (paInconsistenciaDTO.getModulosConcatenados() != null
                && !"".equals(paInconsistenciaDTO.getModulosConcatenados())) {
            String[] arrayModulosPlanificacion = paInconsistenciaDTO.getModulosConcatenados()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (arrayModulosPlanificacion.length == 3) {
                predicates.add(cb.or(
                        cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                                "%" + arrayModulosPlanificacion[0].toLowerCase() + "%"),
                        cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                                "%" + arrayModulosPlanificacion[1].toLowerCase() + "%"),
                        cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                                "%" + arrayModulosPlanificacion[2].toLowerCase() + "%")));
            } else if (arrayModulosPlanificacion.length == 2) {
                predicates.add(cb.or(
                        cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                                "%" + arrayModulosPlanificacion[0].toLowerCase() + "%"),
                        cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                                "%" + arrayModulosPlanificacion[1].toLowerCase() + "%")));
            } else if (arrayModulosPlanificacion.length == 1) {
                predicates.add(cb.like(cb.lower(componenteRoot.get("modulo").as(String.class)),
                        "%" + arrayModulosPlanificacion[0].toLowerCase() + "%"));
            }
        }

        if (paInconsistenciaDTO.getSubModulo() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("subModulo").as(String.class)),
                    "%" + paInconsistenciaDTO.getSubModulo().toLowerCase() + "%"));
        }
        if (paInconsistenciaDTO.getTipo() != null) {
            predicates.add(
                    cb.like(componenteRoot.get("tipo").as(String.class), "%" + paInconsistenciaDTO.getTipo() + "%"));
        }
        if (paInconsistenciaDTO.getTiposConcatenados() != null
                && !"".equals(paInconsistenciaDTO.getTiposConcatenados())) {
            String[] arrayTiposInconsistencias = paInconsistenciaDTO.getTiposConcatenados()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            if (arrayTiposInconsistencias.length == 2) {
                predicates.add(cb.or(
                        cb.like(componenteRoot.get("tipo").as(String.class),
                                "%" + Long.parseLong(arrayTiposInconsistencias[0]) + "%"),
                        cb.like(componenteRoot.get("tipo").as(String.class),
                                "%" + Long.parseLong(arrayTiposInconsistencias[1]) + "%")));
            } else if (arrayTiposInconsistencias.length == 1) {
                predicates.add(cb.like(componenteRoot.get("tipo").as(String.class),
                        "%" + Long.parseLong(arrayTiposInconsistencias[0]) + "%"));
            }
        }
        if (paInconsistenciaDTO.getBloqueante() != null) {
            predicates.add(cb.like(componenteRoot.get("bloqueante").as(String.class),
                    "%" + paInconsistenciaDTO.getBloqueante() + "%"));
        }
        if (paInconsistenciaDTO.getConsecutivo() != null) {
            predicates.add(cb.like(componenteRoot.get("consecutivo").as(String.class),
                    "%" + paInconsistenciaDTO.getConsecutivo() + "%"));
        }
        if (paInconsistenciaDTO.getDescripcion() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("descripcion").as(String.class)),
                    "%" + paInconsistenciaDTO.getDescripcion().toLowerCase() + "%"));
        }
        if (paInconsistenciaDTO.getIdLsEstadoInc() != null) {
            predicates.add(cb.like(componenteRoot.get("idLsEstadoInc").get("idArgumento").as(String.class),
                    "%" + paInconsistenciaDTO.getIdLsEstadoInc() + "%"));
        }
        if (paInconsistenciaDTO.getStringLsEstadoInc() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("idLsEstadoInc").get("resultado").as(String.class)),
                    "%" + paInconsistenciaDTO.getStringLsEstadoInc().toLowerCase() + "%"));
        }
        if (paInconsistenciaDTO.getJustificacion() != null) {
            predicates.add(cb.like(cb.lower(componenteRoot.get("justificacion").as(String.class)),
                    "%" + paInconsistenciaDTO.getJustificacion().toLowerCase() + "%"));
        }
        if (paInconsistenciaDTO.getVigencia() != null) {
            predicates.add(cb.like(componenteRoot.get("vigencia").as(String.class),
                    "%" + paInconsistenciaDTO.getVigencia() + "%"));
        }
        if (paInconsistenciaDTO.getIdProyInversion() != null) {
            predicates.add(cb.like(componenteRoot.get("idProyInversion").get("idProyInversion").as(String.class),
                    "%" + paInconsistenciaDTO.getIdProyInversion() + "%"));
        }
        if (paInconsistenciaDTO.getMomento() != null) {
            predicates.add(cb.like(componenteRoot.get("momento").as(String.class),
                    "%" + paInconsistenciaDTO.getMomento() + "%"));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (paInconsistenciaDTO.getColumnaOrdenar() != null && !"".equals(paInconsistenciaDTO.getColumnaOrdenar())) {
            if (paInconsistenciaDTO.getTipoOrden().equalsIgnoreCase("asc")) {
                if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idInconsistencia")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idInconsistencia")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("modulo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("modulo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("subModulo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("subModulo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("tipo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("tipo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("bloqueante")) {
                    cq.orderBy(cb.asc(componenteRoot.get("bloqueante")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
                    cq.orderBy(cb.asc(componenteRoot.get("consecutivo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("descripcion")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoInc")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idLsEstadoInc").get("idArgumento")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsEstadoInc")) {
                    cq.orderBy(cb.asc(componenteRoot.get("fechaInicioEal").get("resultado")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("justificacion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("justificacion")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.asc(componenteRoot.get("vigencia")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
                    cq.orderBy(cb.asc(componenteRoot.get("idProyInversion").get("idProyInversion")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("momento")) {
                    cq.orderBy(cb.asc(componenteRoot.get("momento")));
                }
            } else {
                if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idInconsistencia")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idInconsistencia")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("modulo")) {
                    cq.orderBy(cb.desc(componenteRoot.get("modulo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("subModulo")) {
                    cq.orderBy(cb.desc(componenteRoot.get("subModulo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("tipo")) {
                    cq.orderBy(cb.desc(componenteRoot.get("tipo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("bloqueante")) {
                    cq.orderBy(cb.desc(componenteRoot.get("bloqueante")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
                    cq.orderBy(cb.desc(componenteRoot.get("consecutivo")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("descripcion")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoInc")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idLsEstadoInc").get("idArgumento")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsEstadoInc")) {
                    cq.orderBy(cb.desc(componenteRoot.get("fechaInicioEal").get("resultado")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("justificacion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("justificacion")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.desc(componenteRoot.get("vigencia")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
                    cq.orderBy(cb.desc(componenteRoot.get("idProyInversion").get("idProyInversion")));
                } else if (paInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("momento")) {
                    cq.orderBy(cb.desc(componenteRoot.get("momento")));
                }
            }
        } else {
            cq.orderBy(cb.asc(componenteRoot.get("idInconsistencia")));
        }
        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(PaInconsistencia.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<PaInconsistencia> obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(Long idProyInversion,
                                                                                                        Long idLsEstadoInc, Long anio, List<Long> momentos) throws SpddExceptions {

        return paInconsistenciaRepository.obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(idProyInversion,
                idLsEstadoInc, anio, momentos);
    }

    @Override
    public List<Long> consultarInconsistenciasAActualizar(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modulo, String consecutivo, Long estadoActiva) throws SpddExceptions {
        return paInconsistenciaRepository.consultarInconsistenciasAActualizar(vigencia, codigoEntidad, idProyInversion, modulo, Long.parseLong(consecutivo), estadoActiva);
    }

    @Override
    public void restaurarInconsistenciasPorPDDYEntidad(Long idPlanDesarrollo, String codigoEntidad, Long vigenciaPlanificacion) throws SpddExceptions {
        paInconsistenciaRepository.restaurarInconsistenciasPorPDDYEntidad(idPlanDesarrollo, codigoEntidad, vigenciaPlanificacion);
    }

    @Override
    public List<IPaInconsistencia> consultarInconsistenciasPAGeneradas(
            Long momento, Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions {
        return paInconsistenciaRepository.consultarInconsistenciasPAGeneradas(momento, idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    @Override
    public List<IPaInconsistencia> consultarInconsistenciasHisPAGeneradas(
            Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions {
        return paInconsistenciaRepository.consultarInconsistenciasHisPAGeneradas(momento, idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    @Override
    public List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion,String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) {
            return paInconsistenciaRepository.consultarInconsistenciasSeguimientoPAGeneradas(idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    @Override
    public List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoHisPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) {
        return paInconsistenciaRepository.consultarInconsistenciasSeguimientoHisPAGeneradas(idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }
}
