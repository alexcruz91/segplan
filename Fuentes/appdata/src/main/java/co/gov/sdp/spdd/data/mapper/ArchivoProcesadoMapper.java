package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;

/**
 * Interface mapper de la clase Archivos Procesados
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface ArchivoProcesadoMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget ArchivoProcesado target, ArchivoProcesadoDTO source) {
		SimpleDateFormat sdf = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
		try {
			if (source.getFechaCargue()==null) {
				target.setFechaCargue(new Date());
			} else {
				target.setFechaCargue(sdf.parse(source.getFechaCargue()));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget ArchivoProcesadoDTO target, ArchivoProcesado source) {
		//20210625 - 22329
		//SimpleDateFormat sdf = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
		SimpleDateFormat sdf = new SimpleDateFormat(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
		if (source.getFechaCargue() != null) {
			target.setFechaCargue(sdf.format(source.getFechaCargue()));
		} else {
			target.setFechaCargue(sdf.format(new Date()));
		}		
	}

	/**
	 * Metodo que mapea una entidad a un dto
	 * @param archivoProcesado Objeto tipo ArchivoProcesado con la entidad que se desea mapear a dto
	 * @return dto mapeado a partir de la entidad
	 */
	@Mapping(source = "idArchivo", target = "idArchivo")
	@Mapping(source = "nombreArchivo", target = "nombreArchivo")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "detalle", target = "detalle")
	//@Mapping(source = "fechaCargue", target = "fechaCargue", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(target = "fechaCargue", ignore = true)
	@Mapping(source = "codigoUsuario", target = "codigoUsuario")
	@Mapping(source = "idConfigCargue.idConfigCargue", target = "idConfigCargue")
	@Mapping(source = "idConfigCargue.idLsTema.resultado", target = "nombreTema")
	@Mapping(source = "idConfigCargue.idLsModulo.resultado", target = "nombreModulo")
	@Mapping(source = "idConfigCargue.idLsTema.idArgumento", target = "idLsTema")
	@Mapping(source = "idConfigCargue.idLsModulo.idArgumento", target = "idLsModulo")
	ArchivoProcesadoDTO ArchivoProcesadoEntityToDTO(ArchivoProcesado archivoProcesado);

	/**
	 * Metodo que mapea un dto a una entidad
	 * @param archivoProcesadoDTO Objeto dto que se desea mapear a entidad
	 * @return la entidad mapeada a partir del dto
	 */
	@Mapping(source = "idArchivo", target = "idArchivo")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "nombreArchivo", target = "nombreArchivo")
	@Mapping(source = "detalle", target = "detalle")
	// @Mapping(source = "fechaCargue", target = "fechaCargue")
	@Mapping(target = "fechaCargue", ignore = true)
	@Mapping(source = "codigoUsuario", target = "codigoUsuario")
	@Mapping(source = "idConfigCargue", target = "idConfigCargue.idConfigCargue")
	ArchivoProcesado ArchivoProcesadoDTOToEntity(ArchivoProcesadoDTO archivoProcesadoDTO);

	/**
	 * Metodo que mapea una lista tipo archivosProcesados a una lista tipo dto
	 * @param archivosProcesados lista de archivosProcesados que se desea mapear a dto
	 * @return la lista dto mapeada a partir de la lista
	 */
	List<ArchivoProcesadoDTO> ArchivoProcesadoEntitiesToDTO(List<ArchivoProcesado> archivosProcesados);

	/**
	 * Metodo que mapea una lista archivosProcesadosDTO a una lista ArchivoProcesado
	 * @param archivosProcesadosDTO lista dto que se desea mapear a entidad ArchivoProcesado
	 * @return lista tipo ArchivoProcesado a partir del dto
	 */
	List<ArchivoProcesado> ArchivoProcesadoDTOToEntities(List<ArchivoProcesadoDTO> archivosProcesadosDTO);
}
