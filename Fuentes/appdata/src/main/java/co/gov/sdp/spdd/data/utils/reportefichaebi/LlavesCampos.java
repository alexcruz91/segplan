package co.gov.sdp.spdd.data.utils.reportefichaebi;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase de proceso de ficha EBI
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/21
 */
public class LlavesCampos {

    /**
     * Devuelve campos de las secciones de la ficha EBI
     *
     * @param seccion String que contiene la seccion necesaria para crear el objeto
     * @return una Lista de tipo DatosIdProyecto con la informacion requerida
     */
    public static List<DatosIdProyecto> listaDeCampos(String seccion) {
        List<DatosIdProyecto> lista = new ArrayList<>();

        if (seccion.equals(SeccionesProyecto.IdentificacionProyecto.toString())) {
            lista.add(DatosIdProyecto.entidad);
            lista.add(DatosIdProyecto.proyecto);
            lista.add(DatosIdProyecto.version);
            lista.add(DatosIdProyecto.banco_proyecto);
            lista.add(DatosIdProyecto.estado);
            lista.add(DatosIdProyecto.tipo_proyecto);
            lista.add(DatosIdProyecto.etapa);
        } else if (seccion.equals(SeccionesProyecto.ClasificacionProyecto.toString())) {
            lista.add(DatosIdProyecto.plan_de_desarrollo);
            lista.add(DatosIdProyecto.eje_estrategico);
            lista.add(DatosIdProyecto.programa);
            lista.add(DatosIdProyecto.politica_publica);
            lista.add(DatosIdProyecto.pot);
        } else if (seccion.equals(SeccionesProyecto.Iniciativas.toString())) {
            /*ParticipacionCiudadana*/
            lista.add(DatosIdProyecto.iniciativa);
        } else if (seccion.equals(SeccionesProyecto.Aportes.toString())) {
            /*ParticipacionCiudadana*/
            lista.add(DatosIdProyecto.aportes);
        } else if (seccion.equals(SeccionesProyecto.OtrosAportes.toString())) {
            /*ParticipacionCiudadana*/
            lista.add(DatosIdProyecto.otros_aportes);
        } else if (seccion.equals(SeccionesProyecto.NoAplica.toString())) {
            /*ParticipacionCiudadana*/
            lista.add(DatosIdProyecto.no_aplica);
        } else if (seccion.equals(SeccionesProyecto.IdentificiacionDelProblema.toString())) {
            lista.add(DatosIdProyecto.antecedentes);
            lista.add(DatosIdProyecto.situacion_actual);
            lista.add(DatosIdProyecto.descripcion_del_universo);
            lista.add(DatosIdProyecto.cuantificacion_del_universo);
            lista.add(DatosIdProyecto.localizacion_del_universo);
            lista.add(DatosIdProyecto.arbol_del_problema);
            lista.add(DatosIdProyecto.fecha_de_incorporacion);
            lista.add(DatosIdProyecto.descripcion_del_proyecto);
        } else if (seccion.equals(SeccionesProyecto.ObjetivoGeneral.toString())) {
            lista.add(DatosIdProyecto.objetivo_general);
        } else if (seccion.equals(SeccionesProyecto.ObjetivoEspecifico.toString())) {
            lista.add(DatosIdProyecto.objetivo_especifico);
        } else if (seccion.equals(SeccionesProyecto.MetaPlanDesarrollo.toString())) {
            lista.add(DatosIdProyecto.meta_plan_desarrollo);
        } else if (seccion.equals(SeccionesProyecto.ProductoMGA.toString())) {
            lista.add(DatosIdProyecto.producto_mga);
        } else if (seccion.equals(SeccionesProyecto.Actividad.toString())) {
            lista.add(DatosIdProyecto.actividad);
        } else if (seccion.equals(SeccionesProyecto.FuenteFinanciacion.toString())) {
            lista.add(DatosIdProyecto.fuente_financiacion);
        } else if (seccion.equals(SeccionesProyecto.ComponenteDeInversionYFlujoFinanciero.toString())) {
            lista.add(DatosIdProyecto.comp_inversion_flujo_financier);
        } else if (seccion.equals(SeccionesProyecto.EjecutadoAnosAnteriores.toString())) {
            lista.add(DatosIdProyecto.ejecutado_anios_anteriores);
        } else if (seccion.equals(SeccionesProyecto.ProyeccionAniosPosteriores.toString())) {
            lista.add(DatosIdProyecto.proyeccion_anios_posteriores);
        }
        // observaciones ?????
        else if (seccion.equals(SeccionesProyecto.PoblacionObjetivo.toString())) {
            lista.add(DatosIdProyecto.poblacion_objetivo);
        } else if (seccion.equals(SeccionesProyecto.GruposCondicionesSectores.toString())) {
            lista.add(DatosIdProyecto.grupos_condicion_sectores);
        } else if (seccion.equals(SeccionesProyecto.EnfoqueGenero.toString())) {
            lista.add(DatosIdProyecto.enfoque_genero);
        } else if (seccion.equals(SeccionesProyecto.UbicacionDeLaInversion.toString())) {
            lista.add(DatosIdProyecto.ubicacion_inversion);
        } else if (seccion.equals(SeccionesProyecto.GerenciaDeProyecto.toString())) {
            lista.add(DatosIdProyecto.nombre_gerente);
            lista.add(DatosIdProyecto.correo);
            lista.add(DatosIdProyecto.telefono);
            lista.add(DatosIdProyecto.cargo);
            lista.add(DatosIdProyecto.area);
            lista.add(DatosIdProyecto.fecha);
        } else if (seccion.equals(SeccionesProyecto.FormulacionyEstudio.toString())) {
            lista.add(DatosIdProyecto.formulacion);
            lista.add(DatosIdProyecto.estudio);
            lista.add(DatosIdProyecto.observacion_estudio);
        } else if (seccion.equals(SeccionesProyecto.ViabilidadEntidad.toString())) {
            lista.add(DatosIdProyecto.concepto_viabilida_entidad);
        } else if (seccion.equals(SeccionesProyecto.ArchivosRespaldanViabilidadProy.toString())) {
            lista.add(DatosIdProyecto.archivos_respaldo);
        } else if (seccion.equals(SeccionesProyecto.ViabilidadEntidadSustentacionObsevacion.toString())) {
            lista.add(DatosIdProyecto.sustentacion);
            lista.add(DatosIdProyecto.observacion_viabilidad);
        } else if (seccion.equals(SeccionesProyecto.ResponsableConceptoViabilidadEntidad.toString())) {
            lista.add(DatosIdProyecto.responsable_concepto);
        } else if (seccion.equals(SeccionesProyecto.ViabilidadCabezaSector.toString())) {
            lista.add(DatosIdProyecto.concepto_viabilida_sector);
        } else if (seccion.equals(SeccionesProyecto.ViabilidadCabezaSectorSustentacionObservacion.toString())) {
            lista.add(DatosIdProyecto.sustentacion);
            lista.add(DatosIdProyecto.observacion_viabilidad);
        } else if (seccion.equals(SeccionesProyecto.ResponsableConceptoViabilidadSector.toString())) {
            lista.add(DatosIdProyecto.responsable_concepto);
        }
        return lista;
    }

    /**
     * Metodo que devuelve campos de las secciones de la ficha EBI
     *
     * @param seccion String que contiene la seccion necesaria para crear el objeto
     * @return una Lista de tipop String con la informacion requerida
     */
    public static List<String> listaDeCamposCad(String seccion) {
        List<String> lista = new ArrayList<>();
        LlavesCampos.listaDeCampos(seccion).forEach(v -> lista.add(v.toString()));
        return lista;
    }
}
