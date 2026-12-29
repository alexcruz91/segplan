package co.gov.sdp.spdd.web.afs.icontroller.administracion;

/**
 * Interfaz de lista compuesta que implementa los metodos del controlador
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IListaCompuestaController {

    /**
     * Metodo que trae la pantalla donde se muestran todas las listas compuestas
     * @param id		Long con el identificador para consultar tabla lista compuesta
     * @return página donde se ve la consulta realizada
     */
    public String consultarTablaListaCompuesta(Long id);
}
