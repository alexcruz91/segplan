package co.gov.sdp.spdd.data.dao.impl.afs;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import javax.persistence.criteria.*;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IInformacionPresupuestalServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IInformacionPresupuestalRepo;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * la informacion presupuestal
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Transactional
@Service
public class InformacionPresupuestalRepo extends OperacionesBasicasFacade<InformacionPresupuestal, Long>
        implements IInformacionPresupuestalServiceRepo {

    private static final long serialVersionUID = 1L;

    @Autowired
    IInformacionPresupuestalRepo informacionPresupuestalRepository;


    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<InformacionPresupuestal, Long> getRepo() {
        return informacionPresupuestalRepository;
    }

    @Override
    public FiltroDTO filtrarPorCampo(InformacionPresupuestalDTO informacionPresupuestalDTO, Long inicio, Integer limite)
            throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<InformacionPresupuestal> cq = cb.createQuery(InformacionPresupuestal.class);
        Root<InformacionPresupuestal> informacionPresupuestal = cq.from(InformacionPresupuestal.class);
        List<Predicate> predicates = new ArrayList<>();

        if (informacionPresupuestalDTO.getIdInfoPresupuestal() != null) {
            predicates.add(cb.equal(informacionPresupuestal.get("idInfoPresupuestal").as(String.class),
                    informacionPresupuestalDTO.getIdInfoPresupuestal()));
        }
        if (informacionPresupuestalDTO.getYear() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("year").as(String.class),
                    "%" + informacionPresupuestalDTO.getYear() + "%"));
        }
        if (informacionPresupuestalDTO.getApropiacionDefinitiva() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("apropiacionDefinitiva").as(String.class),
                    "%" + informacionPresupuestalDTO.getApropiacionDefinitiva() + "%"));
        }
        if (informacionPresupuestalDTO.getApropiacionReserva() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("apropiacionReserva").as(String.class),
                    "%" + informacionPresupuestalDTO.getApropiacionReserva() + "%"));
        }
        if (informacionPresupuestalDTO.getCodigoClasificacionPresupuestal() != null) {
            predicates.add(cb.like(cb.lower(informacionPresupuestal.get("codigoClasifPresupuestal")).as(String.class),
                    "%" + informacionPresupuestalDTO.getCodigoClasificacionPresupuestal().toLowerCase() + "%"));
        }
        if (informacionPresupuestalDTO.getCodigoDistrital() != null) {
            predicates
                    .add(cb.equal(informacionPresupuestal.get("codigoDistrital").get("codigoEntidad").as(String.class),
                            informacionPresupuestalDTO.getCodigoDistrital()));
        }
        if (informacionPresupuestalDTO.getCodigoInterno() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("codigoInterno").as(String.class),
                    "%" + informacionPresupuestalDTO.getCodigoInterno() + "%"));
        }
        if (informacionPresupuestalDTO.getCodigoProyecto() != null) {
            predicates.add(cb.equal(cb.lower(informacionPresupuestal.get("codigoProyecto").as(String.class)),
                    informacionPresupuestalDTO.getCodigoProyecto()));
        }
        if (informacionPresupuestalDTO.getConstitucionReserva() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("constitucionReserva").as(String.class),
                    "%" + informacionPresupuestalDTO.getConstitucionReserva() + "%"));
        }
        if (informacionPresupuestalDTO.getEjecucionGiroReservas() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("ejecucionGiroReservas").as(String.class),
                    "%" + informacionPresupuestalDTO.getEjecucionGiroReservas() + "%"));
        }
        if (informacionPresupuestalDTO.getEjecucionVigencia() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("ejecucionVigencia").as(String.class),
                    "%" + informacionPresupuestalDTO.getEjecucionVigencia() + "%"));
        }
        if (informacionPresupuestalDTO.getGirosVigencia() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("girosVigencia").as(String.class),
                    "%" + informacionPresupuestalDTO.getGirosVigencia() + "%"));
        }
        if (informacionPresupuestalDTO.getMes() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("mes").as(String.class),
                    "%" + informacionPresupuestalDTO.getMes() + "%"));
        }
        if (informacionPresupuestalDTO.getNombreProyecto() != null) {
            predicates.add(cb.like(cb.lower(informacionPresupuestal.get("nombreProyecto")),
                    "%" + informacionPresupuestalDTO.getNombreProyecto().toLowerCase() + "%"));
        }
        if (informacionPresupuestalDTO.getRecursosSuspendidos() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("recursosSuspendidos").as(String.class),
                    "%" + informacionPresupuestalDTO.getRecursosSuspendidos() + "%"));
        }
        if (informacionPresupuestalDTO.getOrigen() != null) {
            predicates.add(cb.like(cb.lower(informacionPresupuestal.get("origen")),
                    "%" + informacionPresupuestalDTO.getOrigen().toLowerCase() + "%"));
        }
        if (informacionPresupuestalDTO.getIdArchivo() != null) {
            predicates.add(cb.like(informacionPresupuestal.get("idArchivo").get("idArchivo").as(String.class),
                    "%" + informacionPresupuestalDTO.getIdArchivo() + "%"));
        }
        if (informacionPresupuestalDTO.getIdPlanDesarrollo() != null) {
            predicates.add(
                    cb.equal(informacionPresupuestal.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
                            informacionPresupuestalDTO.getIdPlanDesarrollo()));
        }

        if(informacionPresupuestalDTO.getUltimoMes() != null && informacionPresupuestalDTO.getUltimoMes()){
            Subquery<Long> subquery = cq.subquery(Long.class);
            Root<InformacionPresupuestal> subRoot = subquery.from(InformacionPresupuestal.class);
            subquery.select(cb.max(subRoot.get("mes")));
            subquery.where(
                    cb.equal(subRoot.get("idPlanDesarrollo").get("idPlanDesarrollo"), informacionPresupuestal.get("idPlanDesarrollo").get("idPlanDesarrollo")),
                    cb.equal(subRoot.get("year"), informacionPresupuestal.get("year")),
                    cb.equal(subRoot.get("codigoDistrital").get("codigoEntidad"), informacionPresupuestal.get("codigoDistrital").get("codigoEntidad")),
                    cb.equal(subRoot.get("codigoProyecto"), informacionPresupuestal.get("codigoProyecto"))
            );
            predicates.add(cb.equal(informacionPresupuestal.get("mes"), subquery));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (informacionPresupuestalDTO.getColumnaOrdenar() != null) {
            if (informacionPresupuestalDTO.getTipoOrden().equals("asc")) {
                if (informacionPresupuestalDTO.getColumnaOrdenar().equals("year")) {
                    cq.orderBy(cb.asc(informacionPresupuestal.get("year")), cb.asc(informacionPresupuestal.get("mes")));
                } else {
                    cq.orderBy(cb.asc(informacionPresupuestal.get(informacionPresupuestalDTO.getColumnaOrdenar())));
                }
            } else {
                if (informacionPresupuestalDTO.getColumnaOrdenar().equals("year")) {
                    cq.orderBy(cb.desc(informacionPresupuestal.get("year")), cb.desc(informacionPresupuestal.get("mes")));
                } else {
                    cq.orderBy(cb.desc(informacionPresupuestal.get(informacionPresupuestalDTO.getColumnaOrdenar())));
                }
            }
        } else {
            cq.orderBy(cb.desc(informacionPresupuestal.get("year")), cb.desc(informacionPresupuestal.get("mes")));
        }


        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(InformacionPresupuestal.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<InformacionPresupuestal> obtenerInformacionPresupuestalPorPlanDesarrollo(Long id)
            throws SpddExceptions {
        return informacionPresupuestalRepository.obtenerInformacionPresupuestalPorPlanDesarrollo(id);

    }

    @Override
    public List<InformacionPresupuestal> obtenerInformacionPresupuestalPorEntidad(Long id) throws SpddExceptions {
        return informacionPresupuestalRepository.obtenerInformacionPresupuestalPorEntidad(id);

    }

    @Override
    public List<InformacionPresupuestal> obtenerPorArchivo(Long idArchivo) {
        return informacionPresupuestalRepository.obtenerArchivoInfo(idArchivo);
    }

    @Override
    public InformacionPresupuestal obtenerPorCodigoEntidadYMesYYear(String codigoEntidad, Long mes, Long year) {
        return informacionPresupuestalRepository.obtenerPorCodigoEntidadYMesYYear(codigoEntidad, mes, year);
    }

    @Override
    public InformacionPresupuestal obtenerPorCodigoProyectoEntidadYMesYYear(Long codigoProyecto, Long mes, Long year) {
        return informacionPresupuestalRepository.obtenerPorCodigoProyectoEntidadYMesYYear(codigoProyecto, mes, year);
    }

    @Override
    public InformacionPresupuestal validarUnicidad(Long idPlanDesarrollo, String codigoEntidad, Long codigoProyecto,
                                                   Long codigoInterno, String unidadEjecutora, Long mes, Long year) {
        return informacionPresupuestalRepository.validarUnicidad(idPlanDesarrollo, codigoEntidad, codigoProyecto,
                codigoInterno, unidadEjecutora, mes, year);
    }

    @Override
    public InformacionPresupuestal validarUnicidadParaRegistrosPorPantalla(Long idPlanDesarrollo, String codigoEntidad,
                                                                           Long codigoProyecto, Long codigoInterno, Long mes, Long year) {
        return informacionPresupuestalRepository.validarUnicidadParaRegistrosPorPantalla(idPlanDesarrollo,
                codigoEntidad, codigoProyecto, codigoInterno, mes, year);
    }

    @Override
    public List<InformacionPresupuestal> obtenerTodosInformacionPresupuestasPorCodigoBpProyectoInversion(
            Long codigoProyecto) throws SpddExceptions {
        return informacionPresupuestalRepository.obtenerTodosPorCodigoBpProyectoInversion(codigoProyecto);
    }

    @Override
    public List<InformacionPresupuestal> obtenerTodosPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        return informacionPresupuestalRepository.obtenerTodosPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public void guardarInfoPresupuestal(InformacionPresupuestal informacionPresupuestal) {
        informacionPresupuestalRepository.save(informacionPresupuestal);

    }

    @Override
    public void adicionarInformacionPresupuestalSdh(InformacionPresupuestal informacionPresupuestal, StringBuilder entidadesErrores) {
        try {

            StoredProcedureQuery storedProcedureQuery = em.createStoredProcedureQuery("SP_CARGUE_INFO_PRESUPUESTO_SDH");

            storedProcedureQuery.registerStoredProcedureParameter("P_YEAR", Long.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_YEAR", informacionPresupuestal.getYear());

            storedProcedureQuery.registerStoredProcedureParameter("P_CODDISTRITAL", String.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_CODDISTRITAL", informacionPresupuestal.getCodigoDistrital().getCodigoEntidad());

            storedProcedureQuery.registerStoredProcedureParameter("P_CODPROYECTO", Long.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_CODPROYECTO", informacionPresupuestal.getCodigoProyecto());

            storedProcedureQuery.registerStoredProcedureParameter("P_MES", Long.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_MES", informacionPresupuestal.getMes());

            storedProcedureQuery.registerStoredProcedureParameter("P_APROPIADEFINITIVA", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_APROPIADEFINITIVA", informacionPresupuestal.getApropiacionDefinitiva());

            storedProcedureQuery.registerStoredProcedureParameter("P_RECUSRSOSUSPENDIDO", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_RECUSRSOSUSPENDIDO", informacionPresupuestal.getRecursosSuspendidos());

            storedProcedureQuery.registerStoredProcedureParameter("P_EJECUCIONVIGENCIA", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_EJECUCIONVIGENCIA", informacionPresupuestal.getEjecucionVigencia());

            storedProcedureQuery.registerStoredProcedureParameter("P_GIROSVIGENCIA", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_GIROSVIGENCIA", informacionPresupuestal.getGirosVigencia());

            storedProcedureQuery.registerStoredProcedureParameter("P_CONSTITUCIONRESERVA", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_CONSTITUCIONRESERVA", informacionPresupuestal.getConstitucionReserva());

            storedProcedureQuery.registerStoredProcedureParameter("P_APROPIACIONRESERVA", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_APROPIACIONRESERVA", informacionPresupuestal.getApropiacionReserva());

            storedProcedureQuery.registerStoredProcedureParameter("P_EJECGIROSRESERVA", BigDecimal.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_EJECGIROSRESERVA", informacionPresupuestal.getEjecucionGiroReservas());

            storedProcedureQuery.registerStoredProcedureParameter("P_CODCLASIFPRESUPUESTAL", String.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_CODCLASIFPRESUPUESTAL", informacionPresupuestal.getCodigoClasifPresupuestal());

            storedProcedureQuery.registerStoredProcedureParameter("P_IDPLANDESARROLLO", Long.class, ParameterMode.IN);
            storedProcedureQuery.setParameter("P_IDPLANDESARROLLO", informacionPresupuestal.getIdPlanDesarrollo().getIdPlanDesarrollo());

            // Realizamos la llamada al procedimiento
            storedProcedureQuery.execute();

        } catch (Exception ex) {
            ex.printStackTrace();
            entidadesErrores.append("No se procesó la Entidad: ").append(informacionPresupuestal.getCodigoDistrital()).append(" proyecto: ").append(informacionPresupuestal.getCodigoProyecto()).append("<br>");
        }
    }
}
