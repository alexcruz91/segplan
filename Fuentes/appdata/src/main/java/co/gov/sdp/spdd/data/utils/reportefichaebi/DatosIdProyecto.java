package co.gov.sdp.spdd.data.utils.reportefichaebi;

/**
 * Enumeracion para los distintas secciones Y datos del proyecto
 * @author Alexander Chiran
 * @version 1.0  08/05/21
 */
public enum DatosIdProyecto {
	
	/**
	 * Seccion IdentificacionProyecto
	 */
	entidad("Entidad"),
	proyecto("Proyecto"),
	version("Version"),
	banco_proyecto("Banco de Proyecto"),
	estado("Estado"),
	tipo_proyecto("Tipo de Proyecto"),
	etapa("Etapa"),
	
	/**
	 * Clasificación del proyecto
	 */
	plan_de_desarrollo("Plan de Desarrollo"),
	eje_estrategico("Eje Estratégico"),
	programa("Progama"),
	politica_publica("Política Pública"),
	pot("POT"),
	
	/**
	 * Iniciativas
	 */
	iniciativa("Iniciativa"),
	
	/**
	 * Aportes
	 */
	aportes("Aportes"),
	/**
	 * Otros Aportes
	 */
	otros_aportes("Otros Aportes"),
	/**
	 * No Aplica 
	 */
	no_aplica("No Aplica"),
	/**
	 * Identificación del problema
	 */
	antecedentes("Antecedentes"),
	situacion_actual("Situación Actual"),
	descripcion_del_universo("Descripción del Universo"),
	cuantificacion_del_universo("Cuantificación del universo"),
	localizacion_del_universo("Localización del universo"),
	arbol_del_problema("Arbol de problema"),
	fecha_de_incorporacion("Fecha de incorporación"),
	descripcion_del_proyecto("Descripción del proyecto"),
	
	/**
	 * Cadena de valor
	 */
		objetivo_general("Objetivo general"),
		/**subseccion*/
		objetivo_especifico("Objetivos especificos"),	
		meta_plan_desarrollo("Meta Plan de desarrollo"),
		producto_mga("Producto MGA"),
		actividad("Actividades"),
	/**
	 * Fuentes financiación
	 */
	fuente_financiacion("Fuente Financiación"),
	
	/**
	 * Componentes de Inversion
	 */
		comp_inversion_flujo_financier("Componentes de inversión y flujo financiero"),
		ejecutado_anios_anteriores("Ejecutado Años Anteriores"),
		proyeccion_anios_posteriores("Proyección Años Posteriores"),
		// observaciones ???
	
	/**
	 * Población Objetivo
	 */
		poblacion_objetivo("Tabla Población Objetivo"),
	    grupos_condicion_sectores("Tabla grupos situaciones condiciones sectores"),
	    enfoque_genero("Enfoque de Género"),
	    ubicacion_inversion("Ubicación de la Inversión"),
	
	/**
	 * Gerencia de proyecto
	 */
	nombre_gerente("Nombre_Gerente"),
	correo("Correo"),
	telefono("Teléfono"),
	cargo("Cargo"),
	area("Área"),
	fecha("Fecha"),
	
	/**
	 * Formulación y estudio
	 */
		formulacion("Formulacion"),
		estudio("Estudio"),
		observacion_estudio("Observación"),
	/**
	 * Viabilidad
	 */
		concepto_viabilida_entidad("Concepto Viabilidad Entidad"),
		archivos_respaldo("Archivos que respaldan la viabilidad del proyecto"),
		sustentacion("Sustentación"),
		observacion_viabilidad("Observación Viabilidad"),
		responsable_concepto("Responsable del concepto de viabilidad entidad"),

		concepto_viabilida_sector("Conceptos de Viabilidad Cabeza de sector ");
	
	public String descripcion;

	/**
	 * Metodo que carga el campo descripcion
	 * @param descripcion String que representa la descripcion
	 */
	DatosIdProyecto(String descripcion){
		this.descripcion = descripcion;
	}
}
