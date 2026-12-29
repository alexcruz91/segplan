package co.gov.sdp.spdd.data.dao.impl.ip;

import java.sql.ResultSet;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceUnit;
import javax.persistence.Query;
import javax.persistence.StoredProcedureQuery;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IReportsComponentServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IReportsComponentRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;

/**
 * Clase que contiene la implementacion del servicio que permite la inyeccion del reporsitorio
 * IReportsComponentRepo
 *
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/2020
 */
@Service
public class ReportsComponentRepo implements IReportsComponentServiceRepo {
    /**
     * Inyecta el repositorio IReportsComponentRepo a traves del atributo
     * iReportsComponentRepo
     */
    @Autowired
    IReportsComponentRepo iReportsComponentRepo;

    /**
     * Uso de la clase de persistencia EntityManager mediante el atributo em
     */
    @PersistenceContext
    private EntityManager em;

    @PersistenceUnit
    private EntityManagerFactory entityManagerFactory;

    @Override
    public List<Object[]> estructuraNivelPOT(Long id) {
        return iReportsComponentRepo.estructuraNivelPOT(id);
    }

    @Override
    public List<Object[]> obtenerPddRecursosNivel(Long idPdd, String version) throws SpddExceptions {
        return iReportsComponentRepo.obtenerPddRecursosNivel(idPdd, version);
    }

    @Override
    public List<Object[]> obtenerPddRecursosNivelHis(Long idPdd, String version) {
        return iReportsComponentRepo.obtenerPddRecursosNivelHis(idPdd, version);
    }

    @Override
    public List<Object[]> obtenerPddRecursosSector(Long idPdd, String versionFnal) {
        return iReportsComponentRepo.obtenerPddRecursosSector(idPdd, versionFnal);
    }

    @Override
    public List<Object[]> obtenerPddRecursosSectorHis(Long idPdd, String versionFnal) {
        return iReportsComponentRepo.obtenerPddRecursosSectorHis(idPdd, versionFnal);
    }

    @Override
    @Transactional
    public List<Object[]> obtenerPddNiveles(String programaGobierno, Long idAtributo, Long codigoNivel,
                                            String versionFinal) {
        String consulta = "SELECT pdd.id_plan_desarrollo, pdd.version, nvl.cod_nivel, nvl.descripcion, "
                + "nvlatr.id_atributo_padre, nvlatr.id_atributo,nvlatr.denominacion, nvlatr.proyecto_estrategico "
                + "FROM SPDD_PDD pdd "
                + "INNER JOIN SPDD_PDD_NIVEL nvl ON pdd.id_plan_desarrollo = nvl.id_plan_desarrollo "
                + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nvlatr ON nvl.id_pdd_nivel = nvlatr.id_pdd_nivel ";

        String where = "WHERE pdd.programa_gobierno LIKE :programaGobierno AND pdd.version LIKE :versionFinal ";

        String finalQuery = "START WITH nvlatr.id_atributo_padre IS NULL "
                + "CONNECT BY PRIOR nvlatr.id_atributo = nvlatr.id_atributo_padre";

        if (codigoNivel != null) {
            where += "AND nvl.cod_nivel = :codigoNivel ";
        }
        if (idAtributo != null) {
            where += "AND nvlatr.id_atributo = :idAtributo ";
        }

        consulta += where;
        consulta += finalQuery;

        Query query = em.createNativeQuery(consulta);
        query.setParameter("programaGobierno", programaGobierno);
        query.setParameter("versionFinal", versionFinal);

        if (codigoNivel != null) {
            query.setParameter("codigoNivel", codigoNivel);
        }
        if (idAtributo != null) {
            query.setParameter("idAtributo", idAtributo);
        }

        return query.getResultList();
    }

    @Override
    public List<Object[]> obtenerMetaResultadoPorProyectoEstrategico(Long idProyectoEstrategico) {
        return iReportsComponentRepo.obtenerMetaResultadoPorProyectoEstrategico(idProyectoEstrategico);
    }

    @Override
    public List<Object[]> obtenerInfoEstructuraPddEstructuraPot(Long idPot) {
        return iReportsComponentRepo.obtenerInfoEstructuraPddEstructuraPot(idPot);
    }

    @Override
    public List<Object[]> obtenerPddNivelesHis(String programaGobierno, Long idAtributo, Long codigoNivel,
                                               String versionFinal) {
        String consulta = "SELECT pddhis.id_plan_desarrollo, pddhis.version, nvl.cod_nivel, nvl.descripcion, nvlatr.id_atributo_padre, nvlatr.id_atributo, nvlatr.denominacion, nvlatr.proyecto_estrategico " +
                "FROM spdd_his_v_pdd pddhis " +
                "INNER JOIN spdd_his_v_pdd_nivel nvl ON pddhis.id_his_plan_desarrollo = nvl.id_his_plan_desarrollo " +
                "INNER JOIN spdd_his_v_pdd_nivel_atributo nvlatr ON nvl.id_pdd_nivel = nvlatr.id_pdd_nivel ";

        String where = "WHERE pddhis.programa_gobierno LIKE :programaGobierno AND pddhis.version LIKE :version ";

        String finalQuery = "START WITH nvlatr.id_atributo_padre IS NULL " +
                "CONNECT BY PRIOR nvlatr.id_atributo = nvlatr.id_atributo_padre";

        if (codigoNivel != null) {
            where += "AND nvl.cod_nivel = :codNivel ";
        }
        if (idAtributo != null) {
            where += "AND nvlatr.id_atributo = :idAtributo ";
        }

        consulta += where;
        consulta += finalQuery;

        Query query = em.createNativeQuery(consulta);
        query.setParameter("programaGobierno", programaGobierno);
        query.setParameter("versionFinal", versionFinal);

        if (codigoNivel != null) {
            query.setParameter("codigoNivel", codigoNivel);
        }
        if (idAtributo != null) {
            query.setParameter("idAtributo", idAtributo);
        }

        return query.getResultList();
    }

    @Override
    public List<Object[]> obtenerMetaResultadoPorProyectoEstrategicoHis(Long idProyectoEstrategico) {
        return iReportsComponentRepo.obtenerMetaResultadoPorProyectoEstrategicoHis(idProyectoEstrategico);
    }

    @Override
    public List<Object[]> obtenerEstructuraNivelesPDLPorIdPDL(Long idPlanLocal) {
        return iReportsComponentRepo.obtenerEstructuraNivelesPDLPorIdPDL(idPlanLocal);
    }

    @Override
    public List<Object[]> obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(Long idProyectoEstrategicoLocal) {
        return iReportsComponentRepo
                .obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(idProyectoEstrategicoLocal);
    }

    @Override
    public List<Object[]> obtenerEstructuraPDDSectorEntidad(Long idPdd, Long codNivel, Long idAtributo) {
        em = entityManagerFactory.createEntityManager();
        StoredProcedureQuery query = em.createStoredProcedureQuery("SP_PDD_REPORTE");
        query.registerStoredProcedureParameter("IDPLAN", Long.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("CODNIVEL", Long.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("IDATRIBUTO", Long.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("CURSOR_REF", Class.class, ParameterMode.REF_CURSOR);
        query.setParameter("IDPLAN", idPdd);
        query.setParameter("CODNIVEL", codNivel);
        query.setParameter("IDATRIBUTO", idAtributo);
        query.execute();
        List<Object[]> results = query.getResultList();
        return results;
    }

    @Override
    public List<Object[]> obtenerPddEstructuraNiveles(String programaGobierno, Long idAtributo, Long codigoNivel,
                                                      String versionFinal) {
        String consulta = "SELECT DISTINCT nvlatr.id_atributo " +
                "FROM SPDD_PDD pdd " +
                "INNER JOIN SPDD_PDD_NIVEL nvl ON pdd.id_plan_desarrollo = nvl.id_plan_desarrollo " +
                "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nvlatr ON nvl.id_pdd_nivel = nvlatr.id_pdd_nivel " +
                "WHERE pdd.programa_gobierno LIKE :programaGobierno AND pdd.version LIKE :versionFinal AND nvl.cod_nivel =1 " +
                "CONNECT BY nvlatr.id_atributo = PRIOR nvlatr.id_atributo_padre ";

        String inicioStartWith = "START WITH nvlatr.id_atributo IN (SELECT nvlatr.id_atributo " +
                "FROM SPDD_PDD_NIVEL nvl " +
                "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nvlatr ON nvl.id_pdd_nivel = nvlatr.id_pdd_nivel ";

        String finalStartWith = ") " +
                "ORDER SIBLINGS BY nvlatr.id_atributo";

        if (codigoNivel != null) {
            inicioStartWith += "WHERE nvl.cod_nivel = :codigoNivel ";
        }
        if (idAtributo != null) {
            inicioStartWith += "AND nvlatr.id_atributo = :idAtributo ";
        }

        consulta += inicioStartWith;
        consulta += finalStartWith;

        Query query = em.createNativeQuery(consulta);
        query.setParameter("programaGobierno", programaGobierno);
        query.setParameter("versionFinal", versionFinal);

        if (codigoNivel != null) {
            query.setParameter("codigoNivel", codigoNivel);
        }
        if (idAtributo != null) {
            query.setParameter("idAtributo", idAtributo);
        }

        return query.getResultList();
    }
}
