package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbicacionHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbicacionHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbicacionHis;
import co.gov.sdp.spdd.data.model.pa.historicas.id.PaActUbicacionHisID;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion del servicio que permite la inyeccion del reporsitorio Act Ubicacion His
 *
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */
@Service
public class PaActUbicacionHisRepo extends OperacionesBasicasFacade<PaActUbicacionHis, Long>
		implements IPaActUbicacionHisServiceRepo, Serializable {

	@Autowired
	IPaActUbicacionHisRepo iPaActUbicacionHisRepo;

	@Override
	public CrudRepository<PaActUbicacionHis, Long> getRepo() {

		return iPaActUbicacionHisRepo;
	}

	@Override
	public List<PaActUbicacionHis> obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad)
			throws SpddExceptions {

		return iPaActUbicacionHisRepo.obtenerTodosPaActUbicacionHisPorIdPaActividad(idPaActividad);
	}

	@Override
	public List<PaActUbicacionHis> obtenerTodosPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
		return iPaActUbicacionHisRepo.obtenerTodosPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
	}

	@Override
	public List<PaActUbicacionHis> obtenerTodosPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbicacionHisRepo.obtenerTodosPorIdPaActividadHisValidacion(idPaActividad, idPlanValidacionAnterior);
	}

	@Override
	public PaActUbicacionHis obtenerPorIdPaUbicacionYVersion(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
		return iPaActUbicacionHisRepo.obtenerPorIdPaUbicacionYVersion(idPaUbicacion, idPlanAperturaAnterior);
	}

	@Override
	public PaActUbicacionHis obtenerPorIdPaUbicacionYValidacion(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbicacionHisRepo.obtenerPorIdPaUbicacionYValidacion(idPaUbicacion, idPlanValidacionAnterior);
	}

	@Override
	public List<PaActUbicacionHis> obtenerTodosProgramadasPorIdPaActividadYAnioVigenteHis(Long idPaActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbicacionHisRepo.obtenerTodosProgramadasPorIdPaActividadYAnioVigenteHis(idPaActividad, anioVigente, idPlanValidacionAnterior);
	}

	@Override
	public List<PaActUbicacionHis> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(Long idPaActividad, List<Long> idsUbicacionesDescartadas, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbicacionHisRepo.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(idPaActividad, idsUbicacionesDescartadas, idPlanValidacionAnterior);
	}

	@Override
	public GenericoDTO consultarPaUiIdUbicacion(String param) throws SpddExceptions {
		String[] sp = param.split("-");
		String reporte=sp[0];
		String historico = sp[1];
		List<Integer> lista_ubicaciones= new ArrayList<Integer>();
		String pdd="0";
		String entidad="0";
		String idMeta= "0";
		String idProyecto= "0";
		String nivel1= "0";
		String nivel2= "0";
		String nivel3= "0";
		String nivel4= "0";
		String nivel5= "0";
		String nivel6= "0";
		String nivel7= "0";
		String equipamiento= "0";
		List<Long> version= new ArrayList<Long>();
		List<Long> validacion= new ArrayList<Long>();
		String depMuni = "0/0";
		String upr = "0";
		String upz = "0";
		String localidad = "0";

		if(reporte.equals("15")){
			if(historico.equals("si")){
				pdd = sp[2];
				idProyecto = sp[3];
				equipamiento = sp[4];
				if(sp[5].equals("_1")){
					version.add(Long.valueOf(0));
				}else{
					for(String vr : sp[5].split(",")) version.add(Long.valueOf(vr));
				}
				if(sp[6].equals("_1")){
					validacion.add(Long.valueOf(0));
				}else{
					for(String va : sp[6].split(",")) validacion.add(Long.valueOf(va));
				}
				depMuni = sp[7];
				upr = sp[8];
				upz = sp[9];
				localidad = sp[10];
				lista_ubicaciones = iPaActUbicacionHisRepo.consultarPaUiIdUbicacionEquipamientoHistorico(pdd, idProyecto, equipamiento,version,validacion,depMuni,upr,upz,localidad);
			}else{
				pdd = sp[2];
				entidad = sp[3];
				idProyecto = sp[4];
				equipamiento = sp[5];
				depMuni = sp[6];
				upr = sp[7];
				upz = sp[8];
				localidad = sp[9];
				lista_ubicaciones = iPaActUbicacionHisRepo.consultarPaUiIdUbicacionEquipamientoActual(pdd, entidad, idProyecto,equipamiento,depMuni,upr,upz,localidad);
			}
		}
		if(reporte.equals("16")){
			if(historico.equals("si")){
				pdd = sp[2];
				idMeta = sp[3];
				nivel1 = sp[4];
				nivel2 = sp[5];
				nivel3 = sp[6];
				nivel4 = sp[7];
				nivel5 = sp[8];
				nivel6 = sp[9];
				nivel7 = sp[10];
				if(sp[11].equals("_1")){
					version.add(Long.valueOf(0));
				}else{
					for(String vr : sp[11].split(",")) version.add(Long.valueOf(vr));
				}
				if(sp[12].equals("_1")){
					validacion.add(Long.valueOf(0));
				}else{
					for(String va : sp[12].split(",")) validacion.add(Long.valueOf(va));
				}
				lista_ubicaciones = iPaActUbicacionHisRepo.consultarPaUiIdUbicacionPDHistorico(pdd, idMeta, nivel1,nivel2,nivel3,nivel4,nivel5,nivel6,nivel7,version,validacion);

			}else{
				pdd = sp[2];
				idMeta = sp[3];
				nivel1 = sp[4];
				nivel2 = sp[5];
				nivel3 = sp[6];
				nivel4 = sp[7];
				nivel5 = sp[8];
				nivel6 = sp[9];
				nivel7 = sp[10];
				lista_ubicaciones = iPaActUbicacionHisRepo.consultarPaUiIdUbicacionPDActual(pdd, idMeta, nivel1,nivel2,nivel3,nivel4,nivel5,nivel6,nivel7);

			}
		}
		GenericoDTO respuesta = new GenericoDTO();
		respuesta.setLstObjectsDTO(new ArrayList<>(lista_ubicaciones));
		respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
		respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
				NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
	}

	@Override
	public GenericoDTO consultarPaUiCodUbicacion(List<Long> idUbicaciones) throws SpddExceptions {
		String concatenados = idUbicaciones.stream()
				.map(String::valueOf)
				.collect(Collectors.joining(","));
        List<Object> lista_ubicaciones = iPaActUbicacionHisRepo.consultarPaUiCodUbicacion(concatenados);
		GenericoDTO respuesta = new GenericoDTO();
		respuesta.setLstObjectsDTO(new ArrayList<>(lista_ubicaciones));
		respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
		respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
				NHSPDDConstantes.MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
	}
}
