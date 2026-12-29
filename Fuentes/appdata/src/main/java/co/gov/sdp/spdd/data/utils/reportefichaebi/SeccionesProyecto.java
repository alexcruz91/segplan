package co.gov.sdp.spdd.data.utils.reportefichaebi;
/**
 * Enumeracion para los distintas secciones del proyecto
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
public enum SeccionesProyecto {
	IdentificacionProyecto("Identificación del Proyecto"),
	ClasificacionProyecto("Clasificación del Proyecto"),
	/*ParticipacionCiudadana*/
		Iniciativas("Participación Ciudadana"),
		Aportes("Participación Ciudadana"),
		OtrosAportes("Participación Ciudadana"),
		NoAplica("Participación Ciudadana"),	
	/*ParticipacionCiudadana*/
	IdentificiacionDelProblema("Identificación del Problema"),
	/*CadenaValor*/
		ObjetivoGeneral("Cadena de Valor"),
		ObjetivoEspecifico("Cadena de Valor"),
		MetaPlanDesarrollo("Cadena de Valor"),
		ProductoMGA("Cadena de Valor"),
		Actividad("Cadena de Valor"),
	FuenteFinanciacion("Fuentes de Financiación"),
	/**
	 * Componente de innvserion 
	 */
		ComponenteDeInversionYFlujoFinanciero("Componentes de Inversión"),
		EjecutadoAnosAnteriores("Componentes de Inversión"),
		ProyeccionAniosPosteriores("Componentes de Inversión"),
		// observaciones ?????
	/**
	 * Poblacion Objetivo
	 */
		PoblacionObjetivo("Población Objetivo"),
		GruposCondicionesSectores("Población Objetivo"),
		EnfoqueGenero("Población Objetivo"),
	UbicacionDeLaInversion("Ubicación de la Inversión"),
	
	/**
	 * Gerencia del proyecto
	 */
	 GerenciaDeProyecto("Gerencia de Proyecto"),	
	FormulacionyEstudio("Formulacion y Estudio"),
	
	ViabilidadEntidad("Viabilidad"),
	ArchivosRespaldanViabilidadProy("Viabilidad"),
	ViabilidadEntidadSustentacionObsevacion("Viabilidad"),
	ResponsableConceptoViabilidadEntidad("Responsable del concepto de viabilidad entidad"),
	
	ViabilidadCabezaSector("Viabilidad Cabeza de sector "),
	ViabilidadCabezaSectorSustentacionObservacion("Viabilidad Cabeza de sector "),
	ResponsableConceptoViabilidadSector("Responsable del concepto de viabilidad Cabeza de sector");
	
	public String seccion;

	/**
	 * Metodo para idetificar seccion
	 * @param seccion	Que cotiene seccion del proyecto
	 */
	SeccionesProyecto(String seccion){
		this.seccion = seccion;
	}
}
