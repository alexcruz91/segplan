package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para Meta producto
 * @author Nicolas Zuluaga
 * @version 1.0 10/09/2020
 */
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "pddDTO",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
@Controller
public class MetaProductoController {

	@Autowired
	ObjectMapper mapper;

	@Autowired
	SPDDLogger spddLogger;

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	/**
	 * Implementación del metodo para consultar Meta productos
	 * @param idMeta		Long que contiene el identificador de la meta
	 * @return objeto res con la información correspondiente
	 */
	@GetMapping("/consultarMetaProductosPdl/{idPddMrPdl}")
	@ResponseBody
	public GenericoDTO consultarMetaProductos(@PathVariable("idPddMrPdl") Long idMeta) {
		PddMetaProductoDTO producto = new PddMetaProductoDTO();
		GenericoDTO res;
		producto.setIdPddMrPdl(idMeta);
		producto.setEsPdl(1L);
		producto.setPagina(0);
		producto.setTamanioPagina(Integer.MAX_VALUE);
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(producto);

		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
		}
		res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR,
				NHSPDDConstantes.TIPO_CORE);

		return res;
	}

	/**
	 * Implementación del metodo para listar meta producto
	 * @param draw              int que sirve para ejecutar la consulta
	 * @param start             int que indica el numero de registro donde va a retornar la consulta
	 * @param length            int cantidad de registos a retornar
	 * @param req               peticion http del cliente
	 * @param idAtributo		Long que contiene el identificador del Pdd Mr Pdl
	 * @return una respuesta HTTP con la informacion de la lista meta producto
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaMetaProductoByPagePdl/{idPddMrPdl}")
	public ResponseEntity listarMetaProducto(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req, @PathVariable("idPddMrPdl") Long idAtributo) {

		PddMetaProductoDTO producto = new PddMetaProductoDTO();
		producto.setEsPdl(1L);
		producto.setIdPddMrPdl(idAtributo);
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
		String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
		String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
		String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
		String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
		String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
		String search7 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_7);
		String search8 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_8);
		String search9 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_9);
		String search10 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_10);
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

		if (!"".equals(search0) && search0.matches("\\d*")) {
			producto.setIdMetaProducto(Long.parseLong(search0));
		}
		producto.setNombreVerbo(search1);
		
		if (!"".equals(search2)) {
			producto.setMagnitusString(search2.replace(',','.'));
		}
		producto.setNombreUnidadMedida(search3);
		producto.setComplemento(search4);
		producto.setNombreIdTipoAnualizacion(search5);

		if (!"".equals(search6)) {
			if (!search6.contains(".")) {
				search6 = search6.replace(",", ".");
				try {
					producto.setPonderacion(Float.parseFloat(search6));
				} catch (NumberFormatException e) {
					producto.setPonderacion(Float.MAX_VALUE);
				}
			} else {
				producto.setPonderacion(Float.MAX_VALUE);
			}

		} else {
			producto.setPonderacion(null);
		}

		producto.setNombreEstado(search7);

		if (!"".equals(search8) && search8.matches("\\d*")) {
			producto.setEsPdd(Long.parseLong(search8));
		}

		producto.setObservaciones(search9);

		if (!"".equals(search10)) {
			producto.setFechaCreacion(search10);
		} else {
			producto.setFechaCreacion(null);

		}

		int pageNo = (start) / length + 1;

		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			producto.setTamanioPagina(Integer.MAX_VALUE);
			producto.setPagina(pageNo - 1);
		} else {
			producto.setTamanioPagina(length);
			producto.setPagina(pageNo - 1);
		}
		producto.setColumnaOrdenar(name);
		producto.setTipoOrden(sortDir);

		String parametro = "";

		try {
			parametro = mapper.writeValueAsString(producto);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, producto.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
		}

		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR,
				NHSPDDConstantes.TIPO_CORE);

				if (length == -1) {
			length = res.getTotal().intValue();
		}
		Pageable pageRequest = PageRequest.of(pageNo, length);

		Page<PddMetaProductoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<PddMetaProductoDTO> dataTable = new DataTable<>();

		dataTable.setTotalPonderacion(res.getTotalPonderacion());
		dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para limpiar balanceo pdl
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/metaproductocontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
