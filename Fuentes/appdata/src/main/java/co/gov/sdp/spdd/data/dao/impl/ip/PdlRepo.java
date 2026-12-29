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
import javax.transaction.Transactional;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPdlServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPdlRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdl
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
@Transactional
@Service
public class PdlRepo extends OperacionesBasicasFacade<Pdl, Long> implements IPdlServiceRepo, Serializable {

    /**
     * Inyeccion del repo de pdd
     */
    @Autowired
    IPdlRepo pdlRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<Pdl, Long> getRepo() {
        return pdlRepo;
    }

    @Override
    public FiltroDTO filtrarPorCampo(PdlDTO pdlDTO, Long inicio, Integer limite) throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Pdl> cq = cb.createQuery(Pdl.class);
        Root<Pdl> pdl = cq.from(Pdl.class);
        List<Predicate> predicates = new ArrayList<>();

        if (pdlDTO.getIdPlanLocal() != null) {
            predicates.add(
                    cb.like(pdl.get("idPlanLocal").as(String.class), "%" + pdlDTO.getIdPlanLocal() + "%"));
        }

        if (pdlDTO.getNombrePlan() != null && !pdlDTO.getNombrePlan().equals("")) {
            predicates.add(cb.like(
                    cb.lower(cb.concat(cb.concat(pdl.get("consecutivo"), " - "), pdl.get("nombrePlan")).as(String.class)),
                    "%" + pdlDTO.getNombrePlan().toLowerCase() + "%"
            ));
        }

        if (pdlDTO.getNombreAlcaldeLocal() != null && !pdlDTO.getNombreAlcaldeLocal().equals("")) {
            predicates.add(cb.like(cb.lower(pdl.get("nombreAlcaldeLocal").as(String.class)),
                    "%" + pdlDTO.getNombreAlcaldeLocal().toLowerCase() + "%"));
        }

        if (pdlDTO.getVigencia() != null && !pdlDTO.getVigencia().equals("")) {
            String[] anios = pdlDTO.getVigencia().split("-");

            if (anios.length == 2) {
                predicates.add(cb.like(cb.lower(pdl.get("yearInicio").as(String.class)), "%" + anios[0].trim() + "%"));

                predicates.add(cb.like(cb.lower(pdl.get("yearFinal").as(String.class)), "%" + anios[1].trim() + "%"));
            } else if (anios.length == 1) {
                predicates.add(cb.or(
                        cb.like(cb.lower(pdl.get("yearInicio").as(String.class)),
                                "%" + anios[0].trim() + "%"),
                        cb.like(cb.lower(pdl.get("yearFinal").as(String.class)),
                                "%" + anios[0].trim() + "%")));
            }
        }

        if (pdlDTO.getYearInicio() != null && !"".equals(pdlDTO.getYearInicio())) {
            predicates.add(cb.like(cb.lower(pdl.get("yearInicio").as(String.class)),
                    "%" + pdlDTO.getYearInicio().toLowerCase() + "%"));
        }

        if (pdlDTO.getYearFinal() != null && !"".equals(pdlDTO.getYearFinal())) {
            predicates.add(cb.like(cb.lower(pdl.get("yearFinal").as(String.class)),
                    "%" + pdlDTO.getYearFinal().toLowerCase() + "%"));
        }

        if (pdlDTO.getIdLsEstadoPlan() != null) {
            predicates.add(cb.equal(pdl.get("idLsEstadoPlan").get("idArgumento").as(String.class),
                    pdlDTO.getIdLsEstadoPlan()));
        }

        if (pdlDTO.getEstadoPlan() != null && !pdlDTO.getEstadoPlan().equals("")) {
            predicates.add(cb.like(cb.lower(pdl.get("idLsEstadoPlan").get("resultado").as(String.class)),
                    "%" + pdlDTO.getEstadoPlan().toLowerCase() + "%"));
        }

        if (pdlDTO.getIdPlanDesarrollo() != null) {
            predicates.add(cb.equal(pdl.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
                    pdlDTO.getIdPlanDesarrollo()));
        }

        if (pdlDTO.getStringPlanDesarrollo() != null) {
            predicates.add(cb.like(cb.lower(pdl.get("idPlanDesarrollo").get("nombrePlan").as(String.class)),
                    "%" + pdlDTO.getStringPlanDesarrollo().toLowerCase() + "%"));
        }

        if (pdlDTO.getCopiaEstructura() != null) {
            predicates.add(cb.equal(pdl.get("copiaEstructura").as(String.class),
                    pdlDTO.getCopiaEstructura()));
        }

        if (pdlDTO.getCodigoEntidad() != null && !"".equals(pdlDTO.getCodigoEntidad())) {
            predicates.add(cb.equal(pdl.get("codigoEntidad").get("codigoEntidad").as(String.class),
                    pdlDTO.getCodigoEntidad()));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (pdlDTO.getColumnaOrdenar() != null && !"".endsWith(pdlDTO.getColumnaOrdenar())) {
            if (pdlDTO.getTipoOrden().equals("asc")) {
                if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
                    cq.orderBy(cb.asc(pdl.get("idPlanLocal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombrePlan")) {
                    cq.orderBy(cb.asc(pdl.get("nombrePlan")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreAlcaldeLocal")) {
                    cq.orderBy(cb.asc(pdl.get("nombreAlcaldeLocal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.asc(pdl.get("yearInicio")), cb.asc(pdl.get("yearFinal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("yearInicio")) {
                    cq.orderBy(cb.asc(pdl.get("yearInicio")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("yearFinal")) {
                    cq.orderBy(cb.asc(pdl.get("yearFinal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoPlan")) {
                    cq.orderBy(cb.asc(pdl.get("idLsEstadoPlan").get("idArgumento")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("estadoPlan")) {
                    cq.orderBy(cb.asc(pdl.get("idLsEstadoPlan").get("resultado")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
                    cq.orderBy(cb.asc(pdl.get("codigoEntidad").get("codigoEntidad")));
                }else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreConcatenado")) {
                    cq.orderBy(cb.asc(cb.concat(pdl.get("consecutivo"), pdl.get("nombrePlan"))));
                }
            } else {
                if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
                    cq.orderBy(cb.desc(pdl.get("idPlanLocal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombrePlan")) {
                    cq.orderBy(cb.desc(pdl.get("nombrePlan")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreAlcaldeLocal")) {
                    cq.orderBy(cb.desc(pdl.get("nombreAlcaldeLocal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    cq.orderBy(cb.desc(pdl.get("yearInicio")), cb.desc(pdl.get("yearFinal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("yearInicio")) {
                    cq.orderBy(cb.desc(pdl.get("yearInicio")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("yearFinal")) {
                    cq.orderBy(cb.desc(pdl.get("yearFinal")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoPlan")) {
                    cq.orderBy(cb.desc(pdl.get("idLsEstadoPlan").get("idArgumento")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("estadoPlan")) {
                    cq.orderBy(cb.desc(pdl.get("idLsEstadoPlan").get("resultado")));
                } else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
                    cq.orderBy(cb.desc(pdl.get("codigoEntidad").get("codigoEntidad")));
                }else if (pdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreConcatenado")) {
                    cq.orderBy(cb.desc(cb.concat(pdl.get("consecutivo"), pdl.get("nombrePlan"))));
                }
            }
        } else {
            cq.orderBy(cb.desc(pdl.get("yearInicio")), cb.desc(pdl.get("yearFinal")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(Pdl.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<Pdl> obtenerPdlsPorEstado(Long idEstado) throws SpddExceptions {
        return pdlRepo.obtenerPorEstado(idEstado);
    }

    @Override
    public List<Pdl> obtenerPorIdLsEstadoPlanYCodigoEntidad(Long idLsEstadoPlan, String codigoEntidad) {
        return pdlRepo.obtenerPorIdLsEstadoPlanYCodigoEntidad(idLsEstadoPlan, codigoEntidad);
    }

    @Override
    public List<Pdl> obtenerPorArgumentoLsEstadoPlanYCodigoEntidad(String argumento, String codigoEntidad) {
        return pdlRepo.obtenerPorArgumentoLsEstadoPlanYCodigoEntidad(argumento, codigoEntidad);
    }

    @Override
    public List<Pdl> obtenerTodosOrdenadosPorPdlASC() {
        String consulta = "SELECT * FROM SPDD_PDL ORDER BY  CONSECUTIVO DESC";
        Query query = em.createNativeQuery(consulta, Pdl.class);
        return query.getResultList();
    }

    @Override
    public List<Pdl> consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(Long idEstadoVigente, String codigoEntidad, Long idPlanLocal) {
        return pdlRepo.consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(idEstadoVigente, codigoEntidad, idPlanLocal);
    }

    @Override
    public Pdl consultarPdlPorIdNivelAtributo(Long idNivelAtributoPDL) {
        return pdlRepo.consultarPdlPorIdNivelAtributo(idNivelAtributoPDL);
    }

    @Override
    public void pasarEstructuraCompletaPddAPdl(Long idPdd, Long idPdl, Long numNiveles) {
        pdlRepo.pasarEstructuraCompletaPddAPdl(idPdd, idPdl, numNiveles);
    }
}
