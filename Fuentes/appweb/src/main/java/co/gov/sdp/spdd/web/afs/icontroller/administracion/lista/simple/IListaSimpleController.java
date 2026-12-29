package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.simple;

import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;

/**
 * Interface que maneja los metodos de peticiones get,post,put y delete de listas simples y argumentos
 * @author Alexander Leal
 * @version 1.0 28/02/2020
 */
public interface IListaSimpleController {

	/**
	 * Metodo que edita una lista simple realizando una peticion
	 * @param model		modelo necesario para la consulta
	 * @param list		objeto ListaSimpleDTO
	 * @return página donde se ve la consulta realizada
	 */
	public String editarListaSimple(Model model, ListaSimpleDTO list);

	/**
	 * Metodo que pagina argumentos realizando una peticion
	 * @param model				modelo necesario para la consulta
	 * @param idListaSimple		objeto ListaSimpleDTO con la información de la lista simple
	 * @return página donde se ve la consulta realizada
	 */
	public String paginaArgumentos(Model model, ListaSimpleDTO idListaSimple);

	/**
	 * Metodo que crea argumentos realizando una peticion
	 * @param arg                       objeto ArgumentoListaSimpleDTO
	 * @param model						modelo necesario para la consulta
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param u                  		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String crearArgumento(ArgumentoListaSimpleDTO arg, Model model, RedirectAttributes redirectAttributes, String u);

	/**
	 * Metodo que editar argumentos realizando una peticion
	 * @param argumento          		objeto ArgumentoListaSimpleDTO
	 * @param model						modelo necesario para la consulta
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String postEditarListaSimple(ArgumentoListaSimpleDTO argumento, Model model, RedirectAttributes redirectAttributes,
										String usuarioSesion);


}