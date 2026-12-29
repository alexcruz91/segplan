package co.gov.sdp.spdd.data.dao.impl.afs;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IConfigCargueArchivoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IConfigCargueArchivoRepo;
import co.gov.sdp.spdd.data.model.afs.ConfigCargueArchivo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.utils.CampoSP;
import co.gov.sdp.spdd.data.utils.CampoSP.ClaseParametro;
import co.gov.sdp.spdd.data.utils.CampoSP.TipoDato;

/**
 * Clase que contiene los metodos y servicios de repositorio para la Configuracion del Cargue Archivo
 *
 * @author Alexander Leal
 * @version 1.0 18/02/2020
 */
@Transactional
@Service
public class ConfigCargueArchivoRepo extends OperacionesBasicasFacade<ConfigCargueArchivo, Long>
        implements IConfigCargueArchivoServiceRepo {

    @Autowired
    IConfigCargueArchivoRepo configuracionCargueArchivoRepo;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @PersistenceContext
    transient EntityManager entityManager;

    @Override
    public CrudRepository<ConfigCargueArchivo, Long> getRepo() {
        return configuracionCargueArchivoRepo;
    }

    @Override
    public ConfigCargueArchivo obtenerConfigCarguePorArchivoProcesado(Long id) {
        return configuracionCargueArchivoRepo.obtenerConfigCargueArchivo(id);
    }

    @Override
    public ConfigCargueArchivo buscarPorIdLsModuloYIdLsTema(Long idLsModulo, Long idLsTema) {
        return configuracionCargueArchivoRepo.buscarPorIdLsModuloAndIdLsTema(idLsModulo, idLsTema);
    }

    @Override
    public int guardarSql(String strQuery) throws SpddExceptions {
        return jdbcTemplate.update(strQuery);
    }

    @Override
    public int buscarSql(String strQuery) throws SpddExceptions {
        List<Map<String, Object>> result = jdbcTemplate.queryForList(strQuery);
        return result != null ? result.size() : 0;
    }

    @Override
    public List<Map<String, Object>> ejecutarBuscarSql(String strQuery) {
        return jdbcTemplate.queryForList(strQuery);
    }

    @Override
    public List<CampoSP> ejecutarProcedimientoAlmacenado(String strNombreProcedimiento, List<CampoSP> lstCampos) {
        List<CampoSP> parametrosSalida = lstCampos.stream().filter(item -> item.getClaseParametro() == ClaseParametro.SALIDA)
                .collect(Collectors.toList());

        try {

            StoredProcedureQuery storedProcedureQuery = entityManager.createStoredProcedureQuery(strNombreProcedimiento);

            for (CampoSP campo : lstCampos) {
                // Registrar los parámetros de entrada y salida
                if (campo.getClaseParametro() == ClaseParametro.ENTRADA) {
                    if (campo.getTipoDato() == TipoDato.STRING) {
                        storedProcedureQuery.registerStoredProcedureParameter(campo.getNombreCampo(), String.class, ParameterMode.IN);
                    } else if (campo.getTipoDato() == TipoDato.LONG) {
                        storedProcedureQuery.registerStoredProcedureParameter(campo.getNombreCampo(), String.class, ParameterMode.IN);
                    } else {
                        storedProcedureQuery.registerStoredProcedureParameter(campo.getNombreCampo(), Date.class, ParameterMode.IN);
                    }

                    // Configuramos el valor de entrada
                    storedProcedureQuery.setParameter(campo.getNombreCampo(), campo.getValor());
                } else if (campo.getClaseParametro() == ClaseParametro.SALIDA) {
                    storedProcedureQuery.registerStoredProcedureParameter(campo.getNombreCampo(), String.class, ParameterMode.OUT);
                }
            }

            // Realizamos la llamada al procedimiento
            storedProcedureQuery.execute();

            // Obtenemos los valores de salida
            for (CampoSP campo : parametrosSalida) {
                campo.setValor(storedProcedureQuery.getOutputParameterValue(campo.getNombreCampo()));
            }
        } catch (Exception ex) {
            System.out.println("ex.toString() -> " + ex.toString());
            System.out.println("ex.getMessage() -> " + ex.getMessage());
            throw ex;
        }
        return parametrosSalida;
    }
}
