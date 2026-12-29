package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.GenericSelectDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Tuple;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Plan de desarrollo
 *
 * @author Alexander Leal
 * @version 1.0 18/02/2020
 */
@Service
public class PddRepo extends OperacionesBasicasFacade<Pdd, Long> implements IPddServiceRepo, Serializable {

    /**
     * Inyeccion del repo de pdd
     */
    @Autowired
    IPddRepo pddRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<Pdd, Long> getRepo() {
        return pddRepo;
    }

    /**
     * Metodo que permite obtener Todos los Pdd
     *
     * @return un listado de tipo Pdd que contiene todos los planes de desarrollo
     */
    public List<Pdd> obtenerTodosPdd() {
        return pddRepo.obtenerTodosPdd();
    }

    /**
     * Metodo que permite obtener Por Estado Vigente y Finalizado
     *
     * @param vigente    Long que contiene la vigente para filtrar la consulta
     * @param finalizado Long que contiene el finalizado para filtrar la consulta
     * @return un listado de tipo Pdd que contiene todos los planes de desarrollo filtrados
     */
    public List<Pdd> obtenerPorEstadoVigenteyFinalizado(Long vigente, Long finalizado) {
        return pddRepo.obtenerPorEstadoVigenteyFinalizado(vigente, finalizado);
    }

    @Override
    public FiltroDTO filtrarPorCampo(PddDTO pddDTO, Long inicio, Integer limite) throws SpddExceptions {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Pdd> cq = cb.createQuery(Pdd.class);
        Root<Pdd> pdd = cq.from(Pdd.class);
        List<Predicate> predicates = new ArrayList<>();
        if (pddDTO.getIdPlanDesarrollo() != null) {
            predicates.add(
                    cb.like(pdd.get("idPlanDesarrollo").as(String.class), "%" + pddDTO.getIdPlanDesarrollo() + "%"));
        }
        if (pddDTO.getNombrePlan() != null && !"".equals(pddDTO.getNombrePlan())) {
            predicates.add(cb.like(cb.lower(pdd.get("nombrePlan").as(String.class)),
                    "%" + pddDTO.getNombrePlan().toLowerCase() + "%"));
        }
        if (pddDTO.getProgramaGobierno() != null && !"".equals(pddDTO.getProgramaGobierno())) {
            predicates.add(cb.like(cb.lower(pdd.get("programaGobierno").as(String.class)),
                    "%" + pddDTO.getProgramaGobierno().toLowerCase() + "%"));
        }
        if (pddDTO.getNombreAlcalde() != null && !"".equals(pddDTO.getNombreAlcalde())) {
            predicates.add(cb.like(cb.lower(pdd.get("nombreAlcalde").as(String.class)),
                    "%" + pddDTO.getNombreAlcalde().toLowerCase() + "%"));
        }
        if (pddDTO.getVigencia() != null && !"".equals(pddDTO.getVigencia())) {
            String[] anios = pddDTO.getVigencia().split("-");

            if (anios.length == 2) {
                predicates.add(cb.like(cb.lower(pdd.get("yearInicio").as(String.class)), "%" + anios[0].trim() + "%"));

                predicates.add(cb.like(cb.lower(pdd.get("yearFinal").as(String.class)), "%" + anios[1].trim() + "%"));
            } else if (anios.length == 1) {
                predicates.add(
                        cb.or(cb.like(cb.lower(pdd.get("yearInicio").as(String.class)), "%" + anios[0].trim() + "%"),
                                cb.like(cb.lower(pdd.get("yearFinal").as(String.class)), "%" + anios[0].trim() + "%")));
            }
        }
        if (pddDTO.getYearInicio() != null && !"".equals(pddDTO.getYearInicio())) {
            predicates.add(cb.like(cb.lower(pdd.get("yearInicio").as(String.class)),
                    "%" + pddDTO.getYearInicio().toLowerCase() + "%"));
        }
        if (pddDTO.getYearFinal() != null && !"".equals(pddDTO.getYearFinal())) {
            predicates.add(cb.like(cb.lower(pdd.get("yearFinal").as(String.class)),
                    "%" + pddDTO.getYearFinal().toLowerCase() + "%"));
        }
        if (pddDTO.getEstadoPlan() != null && !"".equals(pddDTO.getEstadoPlan())) {
            String[] arrayEstadosPlan = pddDTO.getEstadoPlan().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (arrayEstadosPlan.length == 2) {
                predicates.add(cb.or(
                        cb.like(cb.lower(pdd.get("idLsEstadoPlan").get("resultado").as(String.class)),
                                "%" + arrayEstadosPlan[0].toLowerCase() + "%"),
                        cb.like(cb.lower(pdd.get("idLsEstadoPlan").get("resultado").as(String.class)),
                                "%" + arrayEstadosPlan[1].toLowerCase() + "%")));

            } else if (arrayEstadosPlan.length == 1) {

                predicates.add(cb.like(cb.lower(pdd.get("idLsEstadoPlan").get("resultado").as(String.class)),
                        "%" + arrayEstadosPlan[0].toLowerCase() + "%"));
            }
        }
        if (StringUtils.isNotEmpty(pddDTO.getIdLsEstadosConcat())) {
            String[] arrayEstadosPlan = pddDTO.getIdLsEstadosConcat().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (arrayEstadosPlan.length == 2) {
                predicates.add(cb.or(
                        cb.equal(pdd.get("idLsEstadoPlan").get("idArgumento").as(Long.class), Long.valueOf(arrayEstadosPlan[0])),
                        cb.equal(pdd.get("idLsEstadoPlan").get("idArgumento").as(Long.class), Long.valueOf(arrayEstadosPlan[1]))));
            } else if (arrayEstadosPlan.length == 1) {
                predicates.add(cb.equal(pdd.get("idLsEstadoPlan").get("idArgumento").as(Long.class), Long.valueOf(arrayEstadosPlan[0])));
            }
        }
        if (pddDTO.getEstadoPg() != null) {
            predicates.add(
                    cb.like(pdd.get("estadoPg").as(String.class), "%" + pddDTO.getEstadoPg() + "%"));
        }
        if (pddDTO.getStringEstadoPg() != null && !"".equals(pddDTO.getStringEstadoPg())) {
            Long estadoPg = 0L;
            if (pddDTO.getStringEstadoPg().equalsIgnoreCase("Activo")) {
                estadoPg = 1L;
            } else if (pddDTO.getStringEstadoPg().equalsIgnoreCase("Inactivo")) {
                estadoPg = 2L;
            }

            predicates.add(
                    cb.like(pdd.get("estadoPg").as(String.class), "%" + estadoPg + "%"));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        if (pddDTO.getColumnaOrdenar() != null && !"".equals(pddDTO.getColumnaOrdenar())) {
            if (pddDTO.getTipoOrden() != null && pddDTO.getTipoOrden().equals("asc")) {

                if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                    cq.orderBy(cb.asc(pdd.get("idPlanDesarrollo")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("nombrePlan")) {
                    cq.orderBy(cb.asc(pdd.get("nombrePlan")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("programaGobierno")) {
                    cq.orderBy(cb.asc(pdd.get("programaGobierno")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("nombreAlcalde")) {
                    cq.orderBy(cb.asc(pdd.get("nombreAlcalde")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    // cq.orderBy(cb.asc(pdd.get("")));
                    cq.orderBy(cb.asc(pdd.get("yearInicio")), cb.asc(pdd.get("yearFinal")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("yearInicio")) {
                    cq.orderBy(cb.asc(pdd.get("yearInicio")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("yearFinal")) {
                    cq.orderBy(cb.asc(pdd.get("yearFinal")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("estadoPlan")) {
                    cq.orderBy(cb.asc(pdd.get("idLsEstadoPlan").get("resultado")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("estadoPg") || pddDTO.getColumnaOrdenar().equalsIgnoreCase("StringEstadoPg")) {
                    cq.orderBy(cb.asc(pdd.get("estadoPg")));
                }
            } else if (pddDTO.getTipoOrden() != null) {
                if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
                    cq.orderBy(cb.desc(pdd.get("idPlanDesarrollo")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("nombrePlan")) {
                    cq.orderBy(cb.desc(pdd.get("nombrePlan")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("programaGobierno")) {
                    cq.orderBy(cb.desc(pdd.get("programaGobierno")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("nombreAlcalde")) {
                    cq.orderBy(cb.desc(pdd.get("nombreAlcalde")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
                    // cq.orderBy(cb.desc(pdd.get("")));
                    cq.orderBy(cb.desc(pdd.get("yearInicio")), cb.desc(pdd.get("yearFinal")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("yearInicio")) {
                    cq.orderBy(cb.desc(pdd.get("yearInicio")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("yearFinal")) {
                    cq.orderBy(cb.desc(pdd.get("yearFinal")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("estadoPlan")) {
                    cq.orderBy(cb.desc(pdd.get("idLsEstadoPlan").get("resultado")));
                } else if (pddDTO.getColumnaOrdenar().equalsIgnoreCase("estadoPg") || pddDTO.getColumnaOrdenar().equalsIgnoreCase("StringEstadoPg")) {
                    cq.orderBy(cb.desc(pdd.get("estadoPg")));
                }
            }
        } else {
            cq.orderBy(cb.desc(pdd.get("yearInicio")), cb.desc(pdd.get("yearFinal")));
        }

        FiltroDTO res = new FiltroDTO();
        res.setResultadoConsulta(
                em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
        CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
        cq2.select(cb.count(cq2.from(Pdd.class)));
        cq2.where(predicates.toArray(new Predicate[0]));
        res.setContador(em.createQuery(cq2).getSingleResult());
        return res;
    }

    @Override
    public List<Pdd> obtenerPddsPorEstado(Long idEstado) throws SpddExceptions {
        return pddRepo.obtenerPorEstado(idEstado);
    }

    @Override
    public Pdd obtenerPorId(Long idPlan) {
        return pddRepo.obtenerPorId(idPlan);
    }

    @Override
    public List<Pdd> obtenerTodosOrdenadosASC() {
        return pddRepo.obtenerTodosOrdenadosASC();
    }

    @Override
    public Long obtenerBloqueoCarga(Long id) throws SpddExceptions {
        return pddRepo.obtenerBloqueoCarga(id);
    }

    /**
     * Metodo que permite obtener los pdd por version e identificador
     *
     * @param version          String que contiene la version para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id Plan Desarrollo para filtrar la consulta
     * @return una lista con los Pdd filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Pdd obtenertPorVersionYId(String version, Long idPlanDesarrollo) throws SpddExceptions {
        return pddRepo.obtenertPorVersionYId(version, idPlanDesarrollo);
    }

    @Override
    public List<Pdd> modificarListaPdd(List<Pdd> lista) throws SpddExceptions {
        return (List<Pdd>) pddRepo.saveAll(lista);
    }

    @Override
    public List<GenericSelectDTO> obtenerTodosOrdenadosPorActivoASC() {
        String consulta = "SELECT 1 AS ORDEN, ID_PLAN_DESARROLLO, ID_PLAN_DESARROLLO||' - '||NOMBRE_PLAN AS NOMBRE_PLAN FROM SPDD.SPDD_PDD WHERE ID_LS_ESTADO_PLAN = (SELECT ID_ARGUMENTO FROM SPDD.SPDD_ARGUMENTO_LISTA_SIMPLE WHERE RESULTADO = 'Vigente' AND ID_LISTA_SIMPLE = (SELECT ID_LISTA_SIMPLE FROM SPDD.SPDD_LISTA_SIMPLE WHERE NOMBRE = 'Estados PDD')) UNION ALL SELECT 2 AS ORDEN, ID_PLAN_DESARROLLO, ID_PLAN_DESARROLLO||' - '||NOMBRE_PLAN AS NOMBRE_PLAN  FROM SPDD.SPDD_PDD WHERE ID_LS_ESTADO_PLAN != (SELECT ID_ARGUMENTO FROM SPDD.SPDD_ARGUMENTO_LISTA_SIMPLE WHERE RESULTADO = 'Vigente' AND ID_LISTA_SIMPLE = (SELECT ID_LISTA_SIMPLE FROM SPDD.SPDD_LISTA_SIMPLE WHERE NOMBRE = 'Estados PDD')) ORDER BY ORDEN ASC, ID_PLAN_DESARROLLO DESC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("ID_PLAN_DESARROLLO").toString());
            String nombre = res.get("NOMBRE_PLAN").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerMetasResultadoPdd(Long idPlanDesarrollo) {
        String consulta = "";
        if (idPlanDesarrollo == 0) {
            consulta = "SELECT DISTINCT fmetar1.ID_META_RESULTADO AS valor, fmetar1.ID_META_RESULTADO||' - '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_VERBO)||' '|| fmetar1.MAGNITUD||' '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_UNIDAD_MEDIDA)||' '|| fmetar1.COMPLEMENTO AS nombre FROM SPDD.SPDD_PDD_META_RESULTADO fmetar1 INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri1.ID_ATRIBUTO = fmetar1.ID_PROY_ESTRATEGICO INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fatri1.ID_PDD_NIVEL = fnivel.ID_PDD_NIVEL ORDER BY VALOR";
        } else {
            consulta = "SELECT DISTINCT fmetar1.ID_META_RESULTADO AS valor, fmetar1.ID_META_RESULTADO||' - '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_VERBO)||' '|| fmetar1.MAGNITUD||' '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_UNIDAD_MEDIDA)||' '|| fmetar1.COMPLEMENTO AS nombre FROM SPDD.SPDD_PDD_META_RESULTADO fmetar1 INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri1.ID_ATRIBUTO = fmetar1.ID_PROY_ESTRATEGICO INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fatri1.ID_PDD_NIVEL = fnivel.ID_PDD_NIVEL WHERE fnivel.ID_PLAN_DESARROLLO = " + idPlanDesarrollo;
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }

        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerMetasResultadoProducto(Long idMetar) {
        String consulta = "SELECT DISTINCT fmetap1.ID_META_PRODUCTO AS valor,fmetap1.ID_META_PRODUCTO||' - '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetap1.ID_LS_VERBO)||' '|| fmetap1.MAGNITUD||' '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetap1.ID_LS_UNIDAD_MEDIDA)||' '|| fmetap1.COMPLEMENTO AS nombre FROM SPDD.SPDD_PDD_META_PRODUCTO fmetap1 WHERE fmetap1.ID_META_RESULTADO = " + idMetar + " AND fmetap1.ES_PDL = 0";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }

        return genericos;
    }


    @Override
    public List<GenericSelectDTO> obtenerEntidadesProducto(Long idMetap) {
        String consulta = "SELECT DISTINCT fent1.CODIGO_DISTRITAL  AS valor, fent1.CODIGO_DISTRITAL||' - '||fent1.NOMBRE AS nombre FROM SPDD_PDD_MP_INDICADOR fidindi1 INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD findie1 ON fidindi1.ID_META_PROD_IND = findie1.ID_META_PROD_IND INNER JOIN SPDD_REPORTE_ENTIDAD fent1 ON findie1.CODIGO_ENTIDAD = fent1.CODIGO_DISTRITAL WHERE fidindi1.ID_META_PRODUCTO = " + idMetap + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }

        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerSectoresProducto(Long idMetap) {
        String consulta = "SELECT DISTINCT findi2.SECTOR AS valor, findi2.SECTOR AS nombre FROM SPDD.SPDD_PDD_MP_INDICADOR fidindi1 INNER JOIN SPDD.SPDD_PDD_INDICADOR findi2  ON fidindi1.ID_INDICADOR = findi2.ID_INDICADOR WHERE fidindi1.ID_META_PRODUCTO = " + idMetap;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }

        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerProgramasGobiernoF01() {
        String consulta = "SELECT 1 AS ORDEN, ID_PLAN_DESARROLLO AS valor, ID_PLAN_DESARROLLO||' - '||PROGRAMA_GOBIERNO AS nombre FROM SPDD.SPDD_PDD WHERE ID_LS_ESTADO_PLAN = (SELECT ID_ARGUMENTO FROM SPDD.SPDD_ARGUMENTO_LISTA_SIMPLE WHERE RESULTADO = 'Vigente' AND ID_LISTA_SIMPLE = (SELECT ID_LISTA_SIMPLE FROM SPDD.SPDD_LISTA_SIMPLE WHERE NOMBRE = 'Estados PDD')) UNION ALL SELECT 2 AS ORDEN, ID_PLAN_DESARROLLO AS valor, ID_PLAN_DESARROLLO||' - '||PROGRAMA_GOBIERNO AS nombre  FROM SPDD.SPDD_PDD WHERE ID_LS_ESTADO_PLAN != (SELECT ID_ARGUMENTO FROM SPDD.SPDD_ARGUMENTO_LISTA_SIMPLE WHERE RESULTADO = 'Vigente' AND ID_LISTA_SIMPLE = (SELECT ID_LISTA_SIMPLE FROM SPDD.SPDD_LISTA_SIMPLE WHERE NOMBRE = 'Estados PDD')) ORDER BY ORDEN ASC, VALOR DESC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerVersionesF01(Long idPdg) {
        String consulta = "SELECT DISTINCT VERSION AS valor, (CASE"
                + " WHEN VERSION = 1 THEN 'Versión PDD 1 – CTPD'"
                + " WHEN VERSION = 2 THEN 'Versión PDD 2 – Radicada Concejo Bogotá'"
                + " WHEN VERSION = 3 THEN 'Versión PDD 3 – Ajuste y trabajo en CB' ELSE 'Versión PDD 4 – Versión aprobada' END) AS nombre"
                + " FROM SPDD.SPDD_HIS_V_PDD WHERE ID_PLAN_DESARROLLO = " + idPdg + " AND VERSION < 4 ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivelesF01(Long idPdg) {
        String consulta = "SELECT COD_NIVEL AS valor, DESCRIPCION AS nombre FROM SPDD_PDD_NIVEL spn WHERE spn.ID_PLAN_DESARROLLO = " + idPdg + " ORDER BY valor ASC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivelesF0101(Long idPdg) {
        String consulta = " SELECT DISTINCT"
                + " (CASE WHEN fatri1.ID_ATRIBUTO IS NULL THEN NULL ELSE 1 END) AS valor"
                + " ,(CASE WHEN fatri1.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x1.DESCRIPCION FROM SPDD_PDD_NIVEL x1 WHERE x1.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg
                + " UNION SELECT DISTINCT"
                + " (CASE WHEN fatri2.ID_ATRIBUTO IS NULL THEN NULL ELSE 2 END) AS valor"
                + " ,(CASE WHEN fatri2.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x2.DESCRIPCION FROM SPDD_PDD_NIVEL x2 WHERE x2.ID_PDD_NIVEL = fatri2.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg
                + " UNION SELECT DISTINCT"
                + " (CASE WHEN fatri3.ID_ATRIBUTO IS NULL THEN NULL ELSE 3 END) AS valor"
                + " ,(CASE WHEN fatri3.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x3.DESCRIPCION FROM SPDD_PDD_NIVEL x3 WHERE x3.ID_PDD_NIVEL = fatri3.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg
                + " UNION SELECT DISTINCT"
                + " (CASE WHEN fatri4.ID_ATRIBUTO IS NULL THEN NULL ELSE 4 END) AS valor"
                + " ,(CASE WHEN fatri4.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x4.DESCRIPCION FROM SPDD_PDD_NIVEL x4 WHERE x4.ID_PDD_NIVEL = fatri4.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg
                + " UNION SELECT DISTINCT"
                + " (CASE WHEN fatri5.ID_ATRIBUTO IS NULL THEN NULL ELSE 5 END) AS valor"
                + " ,(CASE WHEN fatri5.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x5.DESCRIPCION FROM SPDD_PDD_NIVEL x5 WHERE x5.ID_PDD_NIVEL = fatri5.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO_PADRE = fatri5.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg
                + " UNION SELECT DISTINCT"
                + " (CASE WHEN fatri6.ID_ATRIBUTO IS NULL THEN NULL ELSE 6 END) AS valor"
                + " ,(CASE WHEN fatri6.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x6.DESCRIPCION FROM SPDD_PDD_NIVEL x6 WHERE x6.ID_PDD_NIVEL = fatri6.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO_PADRE = fatri5.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO_PADRE = fatri6.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg
                + " UNION SELECT DISTINCT"
                + " (CASE WHEN fatri7.ID_ATRIBUTO IS NULL THEN NULL ELSE 7 END) AS valor"
                + " ,(CASE WHEN fatri7.ID_ATRIBUTO IS NULL THEN NULL ELSE (SELECT x7.DESCRIPCION FROM SPDD_PDD_NIVEL x7 WHERE x7.ID_PDD_NIVEL = fatri7.ID_PDD_NIVEL) END) AS nombre"
                + " FROM SPDD_PDD fpdd"
                + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO_PADRE = fatri5.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO_PADRE = fatri6.ID_ATRIBUTO"
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO_PADRE = fatri7.ID_ATRIBUTO"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            if (res.get("valor") != null && res.get("nombre") != null) {
                Long valor = Long.valueOf(res.get("valor").toString());
                String nombre = res.get("nombre").toString();
                GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
                genericos.add(sel);
            }
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerComponentesF01(String para) {
        String[] sp = para.split("-");
        String idPdg = sp[0];
        Integer idNivel = Integer.parseInt(sp[1]);
        String consulta = "";
        if (idNivel == 1) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri1.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri1.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri1.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri1.NUMERO ||' - '||fatri1.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }

        if (idNivel == 2) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri2.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri2.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri2.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri2.NUMERO ||' - '||fatri2.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }

        if (idNivel == 3) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri3.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri3.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri3.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri3.NUMERO ||' - '||fatri3.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }

        if (idNivel == 4) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri4.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri4.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri4.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri4.NUMERO ||' - '||fatri4.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }

        if (idNivel == 5) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri5.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri5.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri5.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri5.NUMERO ||' - '||fatri5.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO_PADRE = fatri5.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }

        if (idNivel == 6) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri6.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri6.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri6.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri6.NUMERO ||' - '||fatri6.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO_PADRE = fatri5.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO_PADRE = fatri6.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }

        if (idNivel == 7) {
            consulta = "SELECT DISTINCT"
                    + " (CASE WHEN fatri7.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri7.ID_ATRIBUTO END) AS valor"
                    + " ,(CASE WHEN fatri7.ID_ATRIBUTO IS NULL THEN NULL ELSE fatri7.NUMERO ||' - '||fatri7.DENOMINACION END) AS nombre"
                    + " FROM SPDD_PDD fpdd"
                    + " LEFT JOIN SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                    + " LEFT JOIN SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                    + " LEFT JOIN SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                    + " INNER JOIN SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                    + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fmetar.ID_PROY_ESTRATEGICO = fatri1.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO_PADRE = fatri2.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO_PADRE = fatri3.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO_PADRE = fatri4.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO_PADRE = fatri5.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO_PADRE = fatri6.ID_ATRIBUTO"
                    + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO_PADRE = fatri7.ID_ATRIBUTO"
                    + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg;
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerSectoresF01(Long idPdg) {
        String consulta = " SELECT DISTINCT fsector.CODIGO_SECTOR AS valor, fsector.CODIGO_SECTOR||' - '||fsector.DESCRIPCION AS nombre"
                + " FROM SPDD.SPDD_PDD fpdd"
                + " INNER JOIN SPDD.SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " INNER JOIN SPDD.SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " INNER JOIN SPDD.SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap ON fmetar.ID_META_RESULTADO = fmetap.ID_META_RESULTADO"
                + " INNER JOIN SPDD.SPDD_PDD_MP_ENTIDAD fmpenti ON fmetap.ID_META_PRODUCTO = fmpenti.ID_META_PRODUCTO"
                + " INNER JOIN SPDD.SPDD_REPORTE_ENTIDAD fenti ON fmpenti.CODIGO_ENTIDAD = fenti.CODIGO_DISTRITAL"
                + " INNER JOIN SPDD.SPDD_REPORTE_SECTOR fsector ON fenti.CODIGO_SECTOR = fsector.CODIGO_SECTOR"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerSectores(Long idPdg) {
        String consulta = " SELECT DISTINCT fsector.CODIGO_SECTOR AS valor, fsector.CODIGO_SECTOR||' - '||fsector.DESCRIPCION AS nombre"
                + " FROM SPDD.SPDD_PDD fpdd"
                + " INNER JOIN SPDD.SPDD_PDD_COMPROMISO fcomp ON fpdd.ID_PLAN_DESARROLLO = fcomp.ID_PLAN_DESARROLLO"
                + " INNER JOIN SPDD.SPDD_PDD_PROBLEMATICA fprob ON fcomp.ID_COMPROMISO = fprob.ID_COMPROMISO"
                + " INNER JOIN SPDD.SPDD_PDD_PRB_INDICADOR fpindi ON fprob.ID_PROBLEMATICA = fpindi.ID_PROBLEMATICA"
                + " INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar ON fpindi.ID_PROB_IND = fmetar.ID_PROB_IND"
                + " INNER JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap ON fmetar.ID_META_RESULTADO = fmetap.ID_META_RESULTADO"
                + " INNER JOIN SPDD.SPDD_PDD_MP_ENTIDAD fmpenti ON fmetap.ID_META_PRODUCTO = fmpenti.ID_META_PRODUCTO"
                + " INNER JOIN SPDD.SPDD_REPORTE_ENTIDAD fenti ON fmpenti.CODIGO_ENTIDAD = fenti.CODIGO_DISTRITAL"
                + " INNER JOIN SPDD.SPDD_REPORTE_SECTOR fsector ON fenti.CODIGO_SECTOR = fsector.CODIGO_SECTOR"
                + " WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdg + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList<>();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerPots07() {
        String consulta = "SELECT CODIGO_POT AS valor, 'POT #'||CODIGO_POT AS nombre FROM SPDD_POT ORDER BY valor DESC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerPdd04(Long idPot) {
        String consulta = "SELECT DISTINCT PDD.ID_PLAN_DESARROLLO AS valor, PDD.ID_PLAN_DESARROLLO||' - '||PDD.NOMBRE_PLAN AS nombre FROM SPDD_POT POT INNER JOIN SPDD_POT_RAMA RAMA ON RAMA.ID_POT = POT.ID_POT LEFT JOIN SPDD_POT_NIVEL NIVEL ON NIVEL.ID_RAMA_POT = RAMA.ID_RAMA_POT LEFT JOIN SPDD_POT_OBRA OBRA ON OBRA.ID_NIVEL_POT = NIVEL.ID_NIVEL_POT LEFT JOIN SPDD_PDD_MP_ENTIDAD_POT EPOT ON EPOT.ID_OBRA_PROY_POT = OBRA.ID_OBRA_PROY_POT LEFT JOIN SPDD_PDD_MP_ENTIDAD MPENT ON MPENT.ID_MP_ENTIDAD = EPOT.ID_MP_ENTIDAD LEFT JOIN SPDD_ENTIDAD ENTIDAD ON ENTIDAD.CODIGO_ENTIDAD = MPENT.CODIGO_ENTIDAD LEFT JOIN SPDD_PDD_META_PRODUCTO METAPROD ON METAPROD.ID_META_PRODUCTO = MPENT.ID_META_PRODUCTO LEFT JOIN SPDD_PDD_META_RESULTADO METARES ON METARES.ID_META_RESULTADO = METAPROD.ID_META_RESULTADO LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO NATRIBUTO ON NATRIBUTO.ID_ATRIBUTO = METARES.ID_PROY_ESTRATEGICO LEFT JOIN SPDD_PDD_NIVEL NIVELPDD ON NIVELPDD.ID_PDD_NIVEL = NATRIBUTO.ID_PDD_NIVEL INNER JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = NIVELPDD.ID_PLAN_DESARROLLO WHERE POT.CODIGO_POT = " + idPot + " ORDER BY valor DESC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerEntidad04(Long idPot) {
        String consulta = "SELECT DISTINCT ENTIDAD.CODIGO_DISTRITAL AS valor, ENTIDAD.CODIGO_DISTRITAL||' - '||ENTIDAD.NOMBRE AS nombre FROM SPDD_POT POT INNER JOIN SPDD_POT_RAMA RAMA ON RAMA.ID_POT = POT.ID_POT LEFT JOIN SPDD_POT_NIVEL NIVEL ON NIVEL.ID_RAMA_POT = RAMA.ID_RAMA_POT LEFT JOIN SPDD_POT_OBRA OBRA ON OBRA.ID_NIVEL_POT = NIVEL.ID_NIVEL_POT LEFT JOIN SPDD_PDD_MP_ENTIDAD_POT EPOT ON EPOT.ID_OBRA_PROY_POT = OBRA.ID_OBRA_PROY_POT LEFT JOIN SPDD_PDD_MP_ENTIDAD MPENT ON MPENT.ID_MP_ENTIDAD = EPOT.ID_MP_ENTIDAD INNER JOIN SPDD_REPORTE_ENTIDAD ENTIDAD ON ENTIDAD.CODIGO_DISTRITAL = MPENT.CODIGO_ENTIDAD WHERE POT.CODIGO_POT = " + idPot + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerFechaCorte09(String para) {
        String consulta = "";
        String[] sp = para.split("-");
        String idPdd = sp[0];
        Integer tipo = Integer.parseInt(sp[1]);
        if (tipo == 1) {
            consulta = "SELECT x1.FECHA_INICIO_EAL, x1.ID_PLANIFICACION AS valor, TO_CHAR(x1.FECHA_INICIO_EAL, 'DD/MM/YYYY')||' - '||TO_CHAR(x1.FECHA_FINAL_EAL, 'DD/MM/YYYY') AS nombre"
                    + " FROM SPDD_PA_AFS_PLANIFICACION x1 WHERE x1.ID_PLAN_DESARROLLO = " + idPdd + " AND x1.ID_LS_TIPO_PLAN = (SELECT x3.VALOR FROM SPDD_REGLA_NEGOCIO_LS x3 WHERE x3.LLAVE = 'PA_AFS_PLANIFICACION_DISTRITAL') ORDER BY x1.FECHA_INICIO_EAL";
        } else {
            consulta = "SELECT x1.FECHA_INICIO_EAL, x1.ID_PLANIFICACION AS valor, TO_CHAR(x1.FECHA_INICIO_EAL, 'DD/MM/YYYY')||' - '||TO_CHAR(x1.FECHA_FINAL_EAL, 'DD/MM/YYYY') AS nombre"
                    + " FROM SPDD_PA_AFS_PLANIFICACION x1 INNER JOIN SPDD_PDL x2 ON x1.ID_PLAN_DESARROLLO = x2.ID_PLAN_DESARROLLO"
                    + " WHERE x2.ID_PLAN_LOCAL = " + idPdd + " AND x1.ID_LS_TIPO_PLAN = (SELECT x3.VALOR FROM SPDD_REGLA_NEGOCIO_LS x3 WHERE x3.LLAVE = 'PA_AFS_PLANIFICACION_LOCAL') ORDER BY x1.FECHA_INICIO_EAL";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerPddE20(Long idPddS) {
        String consulta = "SELECT fpdd.ID_PLAN_DESARROLLO AS valor, fpdd.ID_PLAN_DESARROLLO||' - '||fpdd.NOMBRE_PLAN AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_LS_ESTADO_PLAN = (SELECT ID_ARGUMENTO FROM SPDD.SPDD_ARGUMENTO_LISTA_SIMPLE WHERE RESULTADO = 'Formulación' AND ID_LISTA_SIMPLE = (SELECT ID_LISTA_SIMPLE FROM SPDD.SPDD_LISTA_SIMPLE WHERE DESCRIPCION = 'Estado de un PDD'))";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerComponentes16(String para) {
        String consulta = "";
        String[] sp = para.split("-");
        String idPdd = sp[0];
        Integer idNivel = Integer.parseInt(sp[1]);
        if (idNivel == 1) {
            consulta = "SELECT DISTINCT "
                    + "fatri1.ID_ATRIBUTO AS valor, "
                    + "fatri1.NUMERO||' - '||fatri1.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 2) {
            consulta = "SELECT DISTINCT "
                    + "fatri2.ID_ATRIBUTO AS valor, "
                    + "fatri2.NUMERO||' - '||fatri2.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 3) {
            consulta = "SELECT DISTINCT "
                    + "fatri3.ID_ATRIBUTO AS valor, "
                    + "fatri3.NUMERO||' - '||fatri3.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 4) {
            consulta = "SELECT DISTINCT "
                    + "fatri4.ID_ATRIBUTO AS valor, "
                    + "fatri4.NUMERO||' - '||fatri4.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 5) {
            consulta = "SELECT DISTINCT "
                    + "fatri5.ID_ATRIBUTO AS valor, "
                    + "fatri5.NUMERO||' - '||fatri5.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 6) {
            consulta = "SELECT DISTINCT "
                    + "fatri6.ID_ATRIBUTO AS valor, "
                    + "fatri6.NUMERO||' - '||fatri6.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 7) {
            consulta = "SELECT DISTINCT "
                    + "fatri7.ID_ATRIBUTO AS valor, "
                    + "fatri7.NUMERO||' - '||fatri7.DENOMINACION AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd
                    + "ORDER BY valor ";
        }
        if (idNivel == 8) {
            consulta = "SELECT DISTINCT "
                    + "fmetar1.ID_META_RESULTADO AS valor, "
                    + "(CASE WHEN fmetar1.COMPLEMENTO IS NULL THEN '' ELSE  "
                    + "fmetar1.ID_META_RESULTADO||' - '|| "
                    + "(SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_VERBO)||' '|| "
                    + "fmetar1.MAGNITUD||' '|| "
                    + "(SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_UNIDAD_MEDIDA)||' '|| "
                    + "fmetar1.COMPLEMENTO "
                    + "END) AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar1 ON fmetar1.ID_PROY_ESTRATEGICO = (CASE "
                    + "WHEN fatri7.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri7.ID_ATRIBUTO "
                    + "WHEN fatri6.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri6.ID_ATRIBUTO "
                    + "WHEN fatri5.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri5.ID_ATRIBUTO "
                    + "WHEN fatri4.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri4.ID_ATRIBUTO "
                    + "WHEN fatri3.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri3.ID_ATRIBUTO "
                    + "ELSE fatri2.ID_ATRIBUTO "
                    + "END) "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd + "ORDER BY valor ";
        }
        if (idNivel == 9) {
            consulta = "SELECT DISTINCT "
                    + "fmetap1.ID_META_PRODUCTO AS valor, "
                    + "(CASE WHEN fmetap1.COMPLEMENTO IS NULL THEN '' ELSE  "
                    + "fmetap1.ID_META_PRODUCTO||' - '|| "
                    + "(SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetap1.ID_LS_VERBO)||' '|| "
                    + "fmetap1.MAGNITUD||' '|| "
                    + "(SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetap1.ID_LS_UNIDAD_MEDIDA)||' '|| "
                    + "fmetap1.COMPLEMENTO "
                    + "END) AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar1 ON fmetar1.ID_PROY_ESTRATEGICO = (CASE "
                    + "WHEN fatri7.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri7.ID_ATRIBUTO "
                    + "WHEN fatri6.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri6.ID_ATRIBUTO "
                    + "WHEN fatri5.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri5.ID_ATRIBUTO "
                    + "WHEN fatri4.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri4.ID_ATRIBUTO "
                    + "WHEN fatri3.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri3.ID_ATRIBUTO "
                    + "ELSE fatri2.ID_ATRIBUTO "
                    + "END) "
                    + "INNER JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap1 ON fmetar1.ID_META_RESULTADO = fmetap1.ID_META_RESULTADO  "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd + " AND nvl(fmetap1.ES_PDL, 0) != 1 "
                    + "ORDER BY valor ";
        }
        if (idNivel == 10) {
            consulta = "SELECT DISTINCT "
                    + "fidindi1.ID_META_PROD_IND AS valor, "
                    + "(CASE WHEN findi2.NOMBRE IS NULL THEN '' ELSE fidindi1.ID_META_PROD_IND||' - '||findi2.NOMBRE END) AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar1 ON fmetar1.ID_PROY_ESTRATEGICO = (CASE "
                    + "WHEN fatri7.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri7.ID_ATRIBUTO "
                    + "WHEN fatri6.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri6.ID_ATRIBUTO "
                    + "WHEN fatri5.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri5.ID_ATRIBUTO "
                    + "WHEN fatri4.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri4.ID_ATRIBUTO "
                    + "WHEN fatri3.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri3.ID_ATRIBUTO "
                    + "ELSE fatri2.ID_ATRIBUTO "
                    + "END) "
                    + "INNER JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap1 ON fmetar1.ID_META_RESULTADO = fmetap1.ID_META_RESULTADO "
                    + "INNER JOIN SPDD.SPDD_PDD_MP_INDICADOR fidindi1 ON fmetap1.ID_META_PRODUCTO = fidindi1.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD.SPDD_PDD_INDICADOR findi2 ON fidindi1.ID_INDICADOR = findi2.ID_INDICADOR "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd + " AND nvl(fmetap1.ES_PDL, 0) != 1 "
                    + "ORDER BY valor ";
        }
        if (idNivel == 11) {
            consulta = "SELECT DISTINCT "
                    + "fent1.CODIGO_DISTRITAL AS valor, "
                    + "(CASE WHEN fent1.CODIGO_DISTRITAL IS NULL THEN '' ELSE fent1.CODIGO_DISTRITAL||' - '||fent1.NOMBRE END) AS nombre "
                    + "FROM SPDD.SPDD_PDD fpdd "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                    + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "
                    + "INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar1 ON fmetar1.ID_PROY_ESTRATEGICO = (CASE "
                    + "WHEN fatri7.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri7.ID_ATRIBUTO "
                    + "WHEN fatri6.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri6.ID_ATRIBUTO "
                    + "WHEN fatri5.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri5.ID_ATRIBUTO "
                    + "WHEN fatri4.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri4.ID_ATRIBUTO "
                    + "WHEN fatri3.PROYECTO_ESTRATEGICO=1 "
                    + "THEN fatri3.ID_ATRIBUTO "
                    + "ELSE fatri2.ID_ATRIBUTO "
                    + "END) "
                    + "INNER JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap1 ON fmetar1.ID_META_RESULTADO = fmetap1.ID_META_RESULTADO "
                    + "INNER JOIN SPDD.SPDD_PDD_MP_INDICADOR fidindi1 ON fmetap1.ID_META_PRODUCTO = fidindi1.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD.SPDD_PDD_INDICADOR findi2 ON fidindi1.ID_INDICADOR = findi2.ID_INDICADOR "
                    + "INNER JOIN SPDD.SPDD_PDD_MP_INDICADOR_ENTIDAD findie1 ON fidindi1.ID_META_PROD_IND = findie1.ID_META_PROD_IND "
                    + "INNER JOIN SPDD_REPORTE_ENTIDAD fent1 ON findie1.CODIGO_ENTIDAD = fent1.CODIGO_DISTRITAL "
                    + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd + " AND nvl(fmetap1.ES_PDL, 0) != 1 "
                    + "ORDER BY valor ";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivel1_19(Long idPdd) {
        String consulta = "SELECT DISTINCT fatri1.ID_ATRIBUTO AS valor, fatri1.NUMERO||' - '||fatri1.DENOMINACION AS nombre FROM SPDD.SPDD_PDD fpdd INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivel2_19(Long idNivel1) {
        String consulta = "SELECT fatri2.ID_ATRIBUTO AS valor, fatri2.NUMERO||' - '||fatri2.DENOMINACION AS nombre FROM SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 WHERE fatri2.ID_ATRIBUTO_PADRE = " + idNivel1;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivel8_19(Long idNivel2) {
        String consulta = "SELECT DISTINCT"
                + " fent.CODIGO_DISTRITAL AS valor,"
                + " fent.CODIGO_DISTRITAL||' - '||fent.NOMBRE AS nombre"
                + " FROM SPDD.SPDD_PDD fpdd"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL"
                + " LEFT JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar1 ON fmetar1.ID_PROY_ESTRATEGICO = (CASE"
                + " WHEN fatri7.PROYECTO_ESTRATEGICO=1	THEN fatri7.ID_ATRIBUTO"
                + " WHEN fatri6.PROYECTO_ESTRATEGICO=1	THEN fatri6.ID_ATRIBUTO"
                + " WHEN fatri5.PROYECTO_ESTRATEGICO=1	THEN fatri5.ID_ATRIBUTO"
                + " WHEN fatri4.PROYECTO_ESTRATEGICO=1	THEN fatri4.ID_ATRIBUTO"
                + " WHEN fatri3.PROYECTO_ESTRATEGICO=1	THEN fatri3.ID_ATRIBUTO"
                + " ELSE fatri2.ID_ATRIBUTO END)"
                + " LEFT JOIN SPDD.SPDD_PDD_INDICADOR findi1 ON fmetar1.ID_INDICADOR = findi1.ID_INDICADOR"
                + " LEFT JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap1 ON fmetar1.ID_META_RESULTADO = fmetap1.ID_META_RESULTADO"
                + " INNER JOIN SPDD.SPDD_PDD_MP_ENTIDAD fenti ON fenti.ID_META_PRODUCTO = fmetap1.ID_META_PRODUCTO"
                + " LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIB_ENT_PPI fppi ON fppi.ID_ATRIBUTO = fmetar1.ID_PROY_ESTRATEGICO AND fppi.CODIGO_ENTIDAD = fenti.CODIGO_ENTIDAD"
                + " INNER JOIN SPDD_REPORTE_ENTIDAD fent ON fent.CODIGO_DISTRITAL = fenti.CODIGO_ENTIDAD"
                + " WHERE fnivel.COD_NIVEL = 1 AND nvl(fmetap1.ES_PDL, 0) != 1"
                + " AND fatri2.ID_ATRIBUTO = " + idNivel2
                + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerEntidades21(Long idPdd) {
        String consulta = "SELECT DISTINCT "
                + "fent.CODIGO_DISTRITAL AS valor, "
                + "fent.CODIGO_DISTRITAL||' - '||fent.NOMBRE AS nombre "
                + "FROM SPDD_BP_PROYECTO_INVERSION fproy "
                + "INNER JOIN SPDD_REPORTE_ENTIDAD fent ON fent.CODIGO_DISTRITAL = fproy.CODIGO_ENTIDAD  "
                + "WHERE fproy.ID_PLAN_DESARROLLO = " + idPdd
                + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerEntidades23(Long idPdd) {
        String consulta = "SELECT DISTINCT "
                + "fent.CODIGO_DISTRITAL AS valor, "
                + "fent.CODIGO_DISTRITAL||' - '||fent.NOMBRE AS nombre "
                + "FROM SPDD_BP_PROYECTO_INVERSION fproy "
                + "INNER JOIN SPDD_ENTIDAD fenti ON fenti.CODIGO_ENTIDAD = fproy.CODIGO_ENTIDAD  "
                + "INNER JOIN SPDD_REPORTE_ENTIDAD fent ON fent.CODIGO_DISTRITAL = fenti.CODIGO_ENTIDAD  "
                + "WHERE fproy.ID_PLAN_DESARROLLO = " + idPdd
                + " AND fenti.ID_LS_CLASIFICACION <> (SELECT M.VALOR FROM SPDD_REGLA_NEGOCIO_LS M WHERE M.LLAVE = 'CLASIFICACION_AL')"
                + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
//			Long valor= Long.valueOf(res.get("valor").toString());
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerTemas21(Long idPdd) {
        String consulta = "SELECT DISTINCT ftema.ID_TEMA AS valor, ftema.DESCRIPCION AS nombre FROM SPDD_PDD_TEMA_TRANSVERSAL ftema WHERE ftema.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerSubtemas21(String para) {
        String[] sp = para.split("-");
        Integer idTema = Integer.parseInt(sp[0]);
        Integer idPdd = Integer.parseInt(sp[1]);
        String consulta = "SELECT DISTINCT fstema.ID_SUBTEMA AS valor, fstema.DESCRIPCION AS nombre FROM SPDD_PDD_SUBTEMA_TRANSVERSAL fstema WHERE fstema.ID_TEMA IN (SELECT DISTINCT ftema.ID_TEMA AS nombre FROM SPDD_PDD_TEMA_TRANSVERSAL ftema WHERE ftema.ID_PLAN_DESARROLLO = " + idPdd + ") ORDER BY valor";
        if (idTema != 0) {
            consulta = "SELECT DISTINCT fstema.ID_SUBTEMA AS valor, fstema.DESCRIPCION AS nombre FROM SPDD_PDD_SUBTEMA_TRANSVERSAL fstema WHERE fstema.ID_TEMA = " + idTema + " ORDER BY valor";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerUbicaciones21(Long idPdd) {
        String consulta = "SELECT DISTINCT fubica.ID_PA_UBICACION AS valor, fubica.DENOMINACION||' - '||fubica.DIRECCION AS nombre "
                + "FROM SPDD_PDD fpdd "
                + "INNER JOIN SPDD_PDD_TEMA_TRANSVERSAL ftema ON fpdd.ID_PLAN_DESARROLLO = ftema.ID_PLAN_DESARROLLO "
                + "INNER JOIN SPDD.SPDD_PDD_SUBTEMA_TRANSVERSAL fsubtema ON ftema.ID_TEMA = fsubtema.ID_TEMA "
                + "INNER JOIN SPDD.SPDD_PDD_SUBTEMA_ENTIDAD fsubtent ON fsubtema.ID_SUBTEMA = fsubtent.ID_SUBTEMA "
                + "INNER JOIN SPDD_PA_ACT_UBI_TRANSV factubitras ON fsubtema.ID_SUBTEMA = factubitras.ID_SUBTEMA "
                + "INNER JOIN SPDD_PA_ACT_UBICACION fubica ON factubitras.ID_PA_UBICACION = fubica.ID_PA_UBICACION "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerVigencias22(Long idPdd) {
//		String consulta = "SELECT DISTINCT "
//		+"fpdd.YEAR_INICIO+0 AS valor, "
//		+"fpdd.YEAR_INICIO+0 AS nombre "
//		+"FROM SPDD_PDD fpdd "
//		+"WHERE fpdd.ID_PLAN_DESARROLLO = "+idPdd
//		+" UNION SELECT DISTINCT "
//		+"fpdd.YEAR_INICIO+1 AS valor, "
//		+"fpdd.YEAR_INICIO+1 AS nombre "
//		+"FROM SPDD_PDD fpdd "
//		+"WHERE fpdd.ID_PLAN_DESARROLLO = "+idPdd
//		+" UNION SELECT DISTINCT "
//		+"fpdd.YEAR_INICIO+2 AS valor, "
//		+"fpdd.YEAR_INICIO+2 AS nombre "
//		+"FROM SPDD_PDD fpdd "
//		+"WHERE fpdd.ID_PLAN_DESARROLLO = "+idPdd
//		+" UNION SELECT DISTINCT "
//		+"fpdd.YEAR_INICIO+3 AS valor, "
//		+"fpdd.YEAR_INICIO+3 AS nombre "
//		+"FROM SPDD_PDD fpdd "
//		+"WHERE fpdd.ID_PLAN_DESARROLLO = "+idPdd;
//		Query query = em.createNativeQuery(consulta,Tuple.class);
//		List<Tuple> results=query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
//		for(Tuple res : results) {
//			Long valor= Long.valueOf(res.get("valor").toString());
//			String nombre = res.get("nombre").toString();
//			GenericSelectDTO sel= new GenericSelectDTO(valor, nombre);
//			genericos.add(sel);
//		}
        Pdd pdd = pddRepo.obtenerPorId(idPdd);
        for (Long year = Long.valueOf(pdd.getYearInicio()); year <= Long.valueOf(pdd.getYearFinal()); year++) {
            GenericSelectDTO sel = new GenericSelectDTO(year, String.valueOf(year));
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivel2_23(Long idPdd) {
        String consulta = "SELECT DISTINCT fatrib.ID_ATRIBUTO AS valor, fatrib.NUMERO || '-' ||fatrib.DENOMINACION AS nombre FROM SPDD_PDD_PROYECTO_SGR fsgr INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatrib ON fatrib.ID_ATRIBUTO = fsgr.ID_ATRIBUTO  WHERE fsgr.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerRegion23(Long idPdd) {
        String consulta = "SELECT DISTINCT 0 AS valor, fsgr.REGION AS nombre FROM SPDD_PDD_PROYECTO_SGR fsgr WHERE fsgr.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerOcad23(Long idPdd) {
        String consulta = "SELECT DISTINCT 0 AS valor, fsgr.NOMBRE_OCAD AS nombre FROM SPDD_PDD_PROYECTO_SGR fsgr WHERE fsgr.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerBpin23(Long idPdd) {
        String consulta = "SELECT DISTINCT 0 AS valor, fsgr.CODIGO_SGR AS nombre FROM SPDD_PDD_PROYECTO_SGR fsgr WHERE fsgr.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerProyect23(Long idPdd) {
        String consulta = "SELECT DISTINCT 0 AS valor, fsgr.NOMBRE_BPIN AS nombre FROM SPDD_PDD_PROYECTO_SGR fsgr WHERE fsgr.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerSector23(Long idPdd) {
        String consulta = "SELECT DISTINCT 0 AS valor, fsgr.SECTOR AS nombre FROM SPDD_PDD_PROYECTO_SGR fsgr WHERE fsgr.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerIndicadores24(Long idPdd) {
        String consulta = "SELECT DISTINCT "
                + "findi2.ID_INDICADOR AS valor, "
                + "findi2.NOMBRE AS nombre "
                + "FROM SPDD.SPDD_PDD_NIVEL fnivel "
                + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE "
                + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE "
                + "LEFT JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE "
                + "INNER JOIN SPDD.SPDD_PDD_META_RESULTADO fmetar1 ON fmetar1.ID_PROY_ESTRATEGICO = (CASE "
                + "WHEN fatri7.PROYECTO_ESTRATEGICO=1 "
                + "THEN fatri7.ID_ATRIBUTO "
                + "WHEN fatri6.PROYECTO_ESTRATEGICO=1 "
                + "THEN fatri6.ID_ATRIBUTO "
                + "WHEN fatri5.PROYECTO_ESTRATEGICO=1 "
                + "THEN fatri5.ID_ATRIBUTO "
                + "WHEN fatri4.PROYECTO_ESTRATEGICO=1 "
                + "THEN fatri4.ID_ATRIBUTO "
                + "WHEN fatri3.PROYECTO_ESTRATEGICO=1 "
                + "THEN fatri3.ID_ATRIBUTO "
                + "ELSE fatri2.ID_ATRIBUTO "
                + "END) "
                + "INNER JOIN SPDD.SPDD_PDD_INDICADOR findi1 ON fmetar1.ID_INDICADOR = findi1.ID_INDICADOR "
                + "INNER JOIN SPDD.SPDD_PDD_META_PRODUCTO fmetap1 ON fmetar1.ID_META_RESULTADO = fmetap1.ID_META_RESULTADO "
                + "INNER JOIN SPDD.SPDD_PDD_MP_INDICADOR fidindi1 ON fmetap1.ID_META_PRODUCTO = fidindi1.ID_META_PRODUCTO "
                + "INNER JOIN SPDD.SPDD_PDD_INDICADOR findi2 ON fidindi1.ID_INDICADOR = findi2.ID_INDICADOR "
                + "WHERE fnivel.COD_NIVEL = 1 AND nvl(fmetap1.ES_PDL, 0) != 1  AND nvl(fmetar1.ES_FORMULACION, 0) = 0 "
                + "AND fnivel.ID_PLAN_DESARROLLO = " + idPdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerVigencias25(Long idPdl) {
        String consulta = " SELECT fpdl.YEAR_INICIO AS yearInicio, fpdl.YEAR_FINAL AS yearFinal FROM SPDD_PDL fpdl WHERE fpdl.ID_PLAN_LOCAL = " + idPdl;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        if (!results.isEmpty()) {
            Tuple res = results.get(0);
            Long yearInicio = Long.valueOf(res.get("yearInicio").toString());
            Long yearFinal = Long.valueOf(res.get("yearFinal").toString());
            for (int i = yearInicio.intValue(); i <= yearFinal.intValue(); i++) {
                Long valor = Long.valueOf(i);
                GenericSelectDTO sel = new GenericSelectDTO(valor, String.valueOf(i));
                genericos.add(sel);
            }
        }

        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerNivel3_26(Long idNivel2) {
        String consulta = "SELECT fatrib.ID_ATRIBUTO AS valor, fatrib.DENOMINACION AS nombre FROM SPDD_PDD_NIVEL_ATRIBUTO fatrib WHERE fatrib.ID_ATRIBUTO_PADRE = " + idNivel2;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerPddSaliente20() {
        String consulta = "SELECT DISTINCT fpdd.ID_PLAN_DESARROLLO AS valor, fpdd.ID_PLAN_DESARROLLO||' - '||fpdd.NOMBRE_PLAN AS nombre FROM SPDD.SPDD_PDD_ENT_ARMONIZACION famorte INNER JOIN SPDD.SPDD_PDD fpdd ON fpdd.ID_PLAN_DESARROLLO = famorte.ID_PLAN_DESARROLLO ORDER BY valor DESC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerPddEntrante20(Long idPddS) {
        String consulta = "SELECT DISTINCT fpdd.ID_PLAN_DESARROLLO AS valor, fpdd.ID_PLAN_DESARROLLO||' - '||fpdd.NOMBRE_PLAN AS nombre FROM SPDD.SPDD_PDD_ENT_ARMONIZACION famorte INNER JOIN SPDD.SPDD_PDD fpdd ON fpdd.ID_PLAN_DESARROLLO = famorte.ID_PDD_ENTRANTE WHERE famorte.ID_PLAN_DESARROLLO = " + idPddS + " ORDER BY valor DESC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> obtenerEntidades20(String para) {
        String[] sp = para.split("-");
        String consulta = "SELECT DISTINCT "
                + "fent.CODIGO_DISTRITAL AS valor, "
                + "fent.CODIGO_DISTRITAL||' - '||fent.NOMBRE AS nombre "
                + "FROM SPDD_PDD_ENT_ARMONIZACION famorte "
                + "INNER JOIN SPDD_REPORTE_ENTIDAD fent ON fent.CODIGO_DISTRITAL = famorte.CODIGO_ENTIDAD "
                + "WHERE famorte.ID_PLAN_DESARROLLO = " + sp[0] + " AND famorte.ID_PDD_ENTRANTE = " + sp[1] + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    @Transactional
    public List<GenericSelectDTO> insertarEntidadesTemp(List<EntidadSeguridadDTO> entidades) {
        Date date = new Date();
        long tabla = date.getTime();
        String createQ = "CREATE TABLE TEMP" + String.valueOf(tabla) + " (CODIGO_ENTIDAD VARCHAR2(5), NOMBRE_ENTIDAD VARCHAR2(200), CODIGO_SECTOR VARCHAR2(36), NOMBRE_SECTOR VARCHAR2(100))";
        em.createNativeQuery(createQ).executeUpdate();
        List<String> strList = new ArrayList<String>();
        for (EntidadSeguridadDTO entidad : entidades) {
            SectorSeguridadDTO sector = entidad.getSector();
            String value = "INTO TEMP" + String.valueOf(tabla) + " (CODIGO_ENTIDAD, NOMBRE_ENTIDAD, CODIGO_SECTOR, NOMBRE_SECTOR) VALUES ('" + entidad.getCodigoDistrital() + "', '" + entidad.getNombre() + "', '" + sector.getCodigoSector() + "', '" + sector.getDescripcion() + "')";
            strList.add(value);
        }
        String values = String.join(" ", strList);
        String insertQ = "INSERT ALL " + values + " SELECT 1 FROM DUAL";
        em.createNativeQuery(insertQ).executeUpdate();
        String selectQ = "SELECT * FROM TEMP" + String.valueOf(tabla) + " WHERE ROWNUM = 1";
        Query query = em.createNativeQuery(selectQ);
        List results = query.getResultList();
        Long valor;
        String xTabla;
        if (results.isEmpty()) {
            valor = Long.valueOf("0");
            xTabla = String.valueOf(tabla);
        } else {
            valor = Long.valueOf("1");
            xTabla = String.valueOf(tabla);
        }
        List<GenericSelectDTO> genericos = new ArrayList();
        GenericSelectDTO sel = new GenericSelectDTO(valor, "TEMP" + xTabla);
        genericos.add(sel);
        return genericos;
    }

    @Override
    @Transactional
    public List<GenericSelectDTO> eliminarEntidadesTemp(String tabla) {
        String dropQ = "DROP TABLE " + tabla;
        Long valor;
        String nombre;
        try {
            em.createNativeQuery(dropQ).executeUpdate();
            valor = Long.valueOf("1");
            nombre = "DROP";
        } catch (Exception e) {
            valor = Long.valueOf("0");
            nombre = e.getMessage();
        }
        List<GenericSelectDTO> genericos = new ArrayList();
        GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
        genericos.add(sel);
        return genericos;
    }

    @Override
    public void actualizarVPlanDesarrolloNivel() {
        pddRepo.actualizarVPlanDesarrolloNivel();
    }

    @Override
    public boolean pddContieneLocalidad(Long idPlanDesarrollo, String codigoEntidad) {
        return pddRepo.pddContieneLocalidad(idPlanDesarrollo, codigoEntidad);
    }

    @Override
    public List<GenericSelectDTO> obtenerMetasResultadoProyEstrategico(Long idAtributo, Long idPdd) {
        String consulta;
        if(idAtributo < 1){
            consulta = "SELECT DISTINCT fmetar1.ID_META_RESULTADO AS valor, " +
                    "fmetar1.ID_META_RESULTADO||' - '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_VERBO)||' '|| fmetar1.MAGNITUD||' '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_UNIDAD_MEDIDA)||' '|| fmetar1.COMPLEMENTO AS nombre " +
                    "FROM SPDD.SPDD_PDD_META_RESULTADO fmetar1 " +
                    "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri1.ID_ATRIBUTO = fmetar1.ID_PROY_ESTRATEGICO " +
                    "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fatri1.ID_PDD_NIVEL = fnivel.ID_PDD_NIVEL " +
                    "WHERE fnivel.ID_PLAN_DESARROLLO = "+idPdd;
        }else{
            consulta = "SELECT DISTINCT fmetar1.ID_META_RESULTADO AS valor, " +
                    "fmetar1.ID_META_RESULTADO||' - '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_VERBO)||' '|| fmetar1.MAGNITUD||' '|| (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = fmetar1.ID_LS_UNIDAD_MEDIDA)||' '|| fmetar1.COMPLEMENTO AS nombre " +
                    "FROM SPDD.SPDD_PDD_META_RESULTADO fmetar1 " +
                    "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri1.ID_ATRIBUTO = fmetar1.ID_PROY_ESTRATEGICO " +
                    "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fatri1.ID_PDD_NIVEL = fnivel.ID_PDD_NIVEL " +
                    "WHERE (fatri1.ID_ATRIBUTO = " + idAtributo +" OR  fatri1.ID_ATRIBUTO_PADRE = "+idAtributo+" )";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList<>();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }

        return genericos;
    }
}
