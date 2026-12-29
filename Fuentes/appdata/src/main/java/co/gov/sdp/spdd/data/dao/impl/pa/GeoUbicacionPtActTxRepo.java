package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.view.VLocalidadesEVW;
import co.gov.sdp.spdd.data.model.view.VistaDatosUbicacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoQueryDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IGeoUbicacionPtActTxServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IGeoUbicacionPtActTxRepo;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPtActTx;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.rowmapper.GeoQueryRowMapper;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad GeoUbicacionPtActTx
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class GeoUbicacionPtActTxRepo extends OperacionesBasicasFacade<GeoUbicacionPtActTx, Long>
implements IGeoUbicacionPtActTxServiceRepo, Serializable{

	@Autowired
	IGeoUbicacionPtActTxRepo iGeoUbicacionPtActTxRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<GeoUbicacionPtActTx> obtenerPorIdubicacion(Long idPaUbicacion) {
		return iGeoUbicacionPtActTxRepo.obtenerPorIdUbicacion(idPaUbicacion);
	}

	@Override
	public CrudRepository<GeoUbicacionPtActTx, Long> getRepo() {
		return iGeoUbicacionPtActTxRepo;
	}

	@Override
	public GenericoDTO ejecutarSqlGEO(String strQuery) {
		GenericoDTO result = new GenericoDTO();
		try {
			List<GeoQueryDTO> geoQueriesDTO = new ArrayList<GeoQueryDTO>();
			geoQueriesDTO = jdbcTemplate.query(strQuery, new GeoQueryRowMapper());
			if (geoQueriesDTO!=null && geoQueriesDTO.size()>0) {
				result.setLstObjectsDTO(new ArrayList<Object>(geoQueriesDTO));
			} 
			return result;	
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			return result;
		}
		
		//return jdbcTemplate.queryForList(strQuery);
	}

	@Override
	public GenericoDTO consultarVistaUbicacion(Long ub) {
		List<VistaDatosUbicacion> lista = iGeoUbicacionPtActTxRepo.consultarVistaUbicacion(ub);
		GenericoDTO respuesta = new GenericoDTO();
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}
	
	@Override
	public String consultarNivelGeograficoUbicacion(Long ub) {
		return iGeoUbicacionPtActTxRepo.consultarNivelGeograficoUbicacion(ub);
	}

	@Override
	public List<VLocalidadesEVW> consultarLocalidadesEVW() {
		return iGeoUbicacionPtActTxRepo.consultarLocalidadesEVW();
	}

	@Override
	public GenericoDTO cargarMetaPlan(String strQuery) {
		GenericoDTO result = new GenericoDTO();
		try {
			List<GeoQueryDTO> geoQueriesDTO = new ArrayList<GeoQueryDTO>();
			geoQueriesDTO = jdbcTemplate.query(strQuery, new GeoQueryRowMapper());
			if (geoQueriesDTO!=null && geoQueriesDTO.size()>0) {
				result.setLstObjectsDTO(new ArrayList<Object>(geoQueriesDTO));
			} 
			return result;	
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			return result;
		}
		
		//return jdbcTemplate.queryForList(strQuery);
	}

	@Override
	public Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) {
		return iGeoUbicacionPtActTxRepo.obtenerTodosPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
	}

	/**
	 * Metodo que permite obtener Todas Upz Vista Ubicacion
	 * @param nombreLoc String que contiene el nombre de la localidad
	 * @return un objeto de tipo GenericoDTO que contiene la informacion
	 */
	@Override
	public List<String> obtenerTodasUpzVistaUbicacion(String nombreLoc) {
		return iGeoUbicacionPtActTxRepo.obtenerUpzVistaUbicacion(nombreLoc);
	}

	@Override
	public List<String> obtenerTodasUprVistaUbicacion(String nombreLoc) {
		return iGeoUbicacionPtActTxRepo.obtenerUprVistaUbicacion(nombreLoc);
	}
}
