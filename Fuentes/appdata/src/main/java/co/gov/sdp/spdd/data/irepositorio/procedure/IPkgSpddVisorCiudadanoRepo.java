package co.gov.sdp.spdd.data.irepositorio.procedure;

import java.io.Serializable;

/**
 * Interface repo que esta relacionado al Pkg Spdd Visor Ciudadano que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Rcosta
 * @version 1.0 06/07/21
 */
public interface IPkgSpddVisorCiudadanoRepo extends Serializable {

    /**
     * Metodo que permite a ejecutar el avance recurso para las tablas del mapa de PA
     * @param idUbicacion Long que representa el identificador de la ubicación
     */
    public void adicionarAvanceRecursoProyVC(Long idUbicacion);

    /**
     * Metodo que permite ejecutar el calculo de indicadores para las tablas del mapa de PA
     */
    public void calcularIndicadores();

    /**
     * Metodo que permite a ejecutar el avance recurso para las tablas de Visor Ciudadano
     * @param idUbicacion Long que representa el identificador de la ubicación
     */
    public void adicionarAvanceRecursoProyVisorVC(Long idUbicacion);

    /**
     * Metodo que permite a ejecutar el calculo de indicadores para las tablas de Visor Ciudadano
     */
    public void calcularIndicadoresVisor();
}
