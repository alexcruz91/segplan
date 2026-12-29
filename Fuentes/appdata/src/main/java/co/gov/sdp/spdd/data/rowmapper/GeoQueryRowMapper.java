package co.gov.sdp.spdd.data.rowmapper;

import co.gov.sdp.nhspdd.common.dto.pa.GeoQueryDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clase mapper de Geo Query Row
 * @author Jose Alvaro
 * @version 1.0 09/04/21
 */
public class GeoQueryRowMapper implements RowMapper<GeoQueryDTO> {

    @Override
    public GeoQueryDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        GeoQueryDTO geoQueryDTO = new GeoQueryDTO();
        geoQueryDTO.setDenominacion(rs.getString("denominacion"));
        geoQueryDTO.setMetaPlan(rs.getString("metaPlan"));
        geoQueryDTO.setCapaReferencia(rs.getString("capaReferencia"));
        geoQueryDTO.setNombre(rs.getString("nombre"));
        geoQueryDTO.setDireccion(rs.getString("direccion"));
        geoQueryDTO.setCoordenadas(rs.getString("coordenadas"));
        geoQueryDTO.setLocalidad(rs.getString("localidad"));
        geoQueryDTO.setUpr(rs.getString("upr"));
        geoQueryDTO.setUpz(rs.getString("upz"));
        geoQueryDTO.setBarrio(rs.getString("barrio"));
        geoQueryDTO.setVereda(rs.getString("vereda"));
        geoQueryDTO.setDepMunicipio(rs.getString("depMunicipio"));
        return geoQueryDTO;
    }
}
