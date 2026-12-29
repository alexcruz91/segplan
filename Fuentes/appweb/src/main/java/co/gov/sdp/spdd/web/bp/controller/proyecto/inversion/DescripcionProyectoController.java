package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para las descripciones del proyecto
 * @author eleal@sumset.com
 * @version 1.0 11/06/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "proyecto" ,
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class DescripcionProyectoController {

	@Autowired
	private MetodosRest<BpProyectoInversionDTO> listaProyecto;
	
	@Autowired
	BpUtil bpUtil;

	/**
	 * Implementación del metodo para agregar editar descripcion
	 * @param proyecto			objeto BpProyectoInversionDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaProyecto con la información correspondiente
	 */
	@PostMapping("/agregarEditarDescripcion")
	@ResponseBody
    public BpProyectoInversionDTO editarIdentificacionProyecto(BpProyectoInversionDTO proyecto,
															   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		
		BpProyectoInversionDTO proyectoDto =  listaProyecto.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION+proyecto.getIdProyInversion(),
				new ParameterizedTypeReference<BpProyectoInversionDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		
		proyectoDto.setDescripcion(proyecto.getDescripcion());
		if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("5")) {
			String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "5");
			proyectoDto.setPestana(auxiliar);
		}

		listaProyecto.agregarUsuario(usuarioSesion);
		return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
			"/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);	
		
	}

	/**
	 * Implementación del metodo para limpiar la descripcion del proyecto
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/descripcionproyectocontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}
}
