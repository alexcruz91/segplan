package co.gov.sdp.nhspdd.common.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Clase para manejar las constantes
 *
 * @author Jose Alvaro Rodriguez Botero
 * @version 23/10/2019
 */
public class NHSPDDConstantes {
    private NHSPDDConstantes() {
        super();
    }

    /**
     * Seguridad Token
     */
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
    public static final String AUTHORITIES_KEY = "scopes";

    public static final String JWT_SECRETO = "#S4b4n4B0g.";
    public static final int JWT_EXPIRACION_MS_SESSION = 180000000;

    public static final String EVENTO_ACTUALIZAR = "ACTUALIZAR_USUARIO";
    public static final String TRANSACCION_ACTUALIZAR_USUARIO = "ACTUALIZAR_USUARIO";
    public static final char TIPO_CORE = 'C';
    public static final char TIPO_SEGURIDAD = 'S';
    /**
     * Servicio Web NHSPDD
     */

    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_APP_JSON = "application/json";
    public static final String HEADER_ACCEPT = "Accept";

    public static final String CONTEXTO_SEGURIDAD_API = "/BackSeguridad";
    public static final String CONTEXTO_SEGPLAN_WEB = "/Segplan";
    public static final String PATH_SEG_API = "/api";
    public static final String PATH_SEG_API_ENTIDADES = "/entidad";
    public static final String PATH_SEG_API_SINCRONIZACION = "/sincronizacion";
    public static final String PATH_SEG_API_REST_AUT = "/autenticacion";
    public static final String PATH_SEG_API_REST_AUT_AUTENTICAR = "/autenticar";
    public static final String PATH_SEG_API_REST_AUT_RECORDAR_CONTRASENIA = "/recordarContraseniaAfs";
    public static final String PATH_SEG_API_REST_AUT_VALIDAR_CONTRASENIA = "/validarToken";
    public static final String PATH_SEG_API_REST_AUT_CAMBIAR_CONTRASENIA = "/cambiarContrasenia";
    public static final String PATH_SEG_API_REST_USUARIOS = "/usuarios";
    public static final String PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL = "/consultarusuariosporrol";
    public static final String PATH_SEG_API_REST_CONSULTAR_ENTIDADES = "/consultaentidades";
    public static final String PATH_SEG_API_REST_TRAER_ROLES = "/roles";
    public static final String PATH_SEG_API_REST_AUDITORIA = "/auditoria";
    public static final String PATH_SEG_API_REST_CREAR_AUDITORIA = "/crear";
    public static final String PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL = "/publico/consultarusuariosporrol";

    public static final String MAPPER_RESPUESTA_SI = "Si";
    public static final String MAPPER_RESPUESTA_NO = "No";

    /**
     * Properties
     */
    public static final String CONFIG_FILE = "com.enviivo.common.messages.config";
    public static final String PROPERTIES_FILE = "com.enviivo.common.messages.messages";

    public static final int TAP_IDENTIFICACION_DEL_PROYECTO = 1;
    public static final int TAP_CLASIFICACION_DEL_PROYECTO = 2;
    public static final int TAP_PARTICIPACION_CIUDADANA = 3;
    public static final int TAP_IDENTIFICACION_DEL_PROBLEMA = 4;
    public static final int TAP_DESCRIPCION_DEL_PROYECTO = 5;
    public static final int TAP_CADENA_DE_VALOR = 6;
    public static final int TAP_FUENTES_DE_FINANCIACION = 7;
    public static final int TAP_COMPONENTES_DE_INVERSION_Y_FLUJO_FINANCIERO = 8;
    public static final int TAP_POBLACION_OBJETIVO = 9;
    public static final int TAP_UBICACION_DE_LA_INVERISION = 10;
    public static final int TAP_GERENCIA_O_RESPONSABLE_DEL_PROYECTO = 11;

    // Codigo Usuario sistema
    public static final String CODIGO_USUARIO_SISTEMA = "SISTEMA";
    public static final Long USUARIO_ESTADO_ACTIVO = 1L;

    /**
     * Constantes Columnas
     */
    public static final String FILTRO_COLUMNA_0 = "columns[0][search][value]";
    public static final String FILTRO_COLUMNA_1 = "columns[1][search][value]";
    public static final String FILTRO_COLUMNA_2 = "columns[2][search][value]";
    public static final String FILTRO_COLUMNA_3 = "columns[3][search][value]";
    public static final String FILTRO_COLUMNA_4 = "columns[4][search][value]";
    public static final String FILTRO_COLUMNA_5 = "columns[5][search][value]";
    public static final String FILTRO_COLUMNA_6 = "columns[6][search][value]";
    public static final String FILTRO_COLUMNA_7 = "columns[7][search][value]";
    public static final String FILTRO_COLUMNA_8 = "columns[8][search][value]";
    public static final String FILTRO_COLUMNA_9 = "columns[9][search][value]";
    public static final String FILTRO_COLUMNA_10 = "columns[10][search][value]";
    public static final String FILTRO_COLUMNA_11 = "columns[10][search][value]";
    public static final String FILTRO_COLUMNA_11F = "columns[11][search][value]";

    public static final String ORDER_COLUMN = "order[0][column]";
    public static final String ORDER_DIR = "order[0][dir]";

    public static final String SORT_COLUMN = "columns[";
    public static final String SORT_DATA = "][data]";

    /**
     * MSG RESPUESTA
     */
    public static final String MESSAGE_ESPECIFICO = "messageEspecifico";
    public static final String RADIO_SELECCIONADO = "radioSeleccionado";

    /**
     * REDIRECT
     */
    public static final String REDIRECT_VER_PDD = "redirect:/ver-pdd";

    /**
     * Zona Horaria
     */
    public static final String ZONA_HORARIA = "America/Bogota";

    /**
     * ROLES
     */
    public static final String ROL_SPDD_CERTIFICA_POT = "SPDD_CERTIFICA_POT";
    public static final String ROL_SPDD_JEFE_PLAN = "SPDD_JEFE_PLAN";
    public static final String ROL_SPDD_ADMIN_AFS = "SPDD_ADMIN_AFS";
    public static final String ROL_SPDD_OPERADOR = "SPDD_OPERADOR";

    public static final String ASUNTO_SOLICITUD_AJUSTE_PROYECTO_INVERSION = "SOLICITUD AJUSTE";

    /**
     * Operaciones de origen
     */
    public static final String OPERACION_ASOCIAR_PROYECTO_POT = "ASOCIAR_PROYECTO_POT";
    public static final String OPERACION_CREAR_POT = "CREAR_POT";
    public static final String OPERACION_FINALIZAR_ARMONIZACION = "FINALIZAR_ARMONIZACION";
    public static final String OPERACION_GUARDAR_Y_ENVIAR_VERSION_PROYINVER = "GUARDAR_Y_ENVIAR_VERSION_PROYINVER";
    public static final String OPERACION_SOLICITUD_AJUSTE_PI_CAP_9 = "SOLICITUD_AJUSTE_REGISTRO_PI";
    public static final String OPERACION_SOLICITUD_AJUSTE_PI_CAP_11 = "SOLICITUD_AJUSTE_ACTUALIZA_PI";
    public static final String OPERACION_VIABILIDAD_ADSCRITA = "VIABILIDAD_ADSCRITA";
    public static final String OPERACION_VIABILIDAD_APROBADA = "VIABILIDAD_APROBADA";
    public static final String OPERACION_VALIDAR_POAI = "VALIDAR_POAI";
    public static final String OPERACION_NOMBRE_PROYECTO_POAI = "NOMBRE_PROYECTO_POAI";
    public static final String OPERACION_SELECCIONAR_ESTADO_SEGUIMIENTO = "SELECCIONAR_ESTADO_SEGUIMIENTO";
    public static final String OPERACION_SOLICITAR_VALIDACION_SEGUIMIENTO = "SOLICITAR_VALIDACION_SEGUIMIENTO";
    public static final String OPERACION_NOTIFICAR_ESTADO_GEOPROCESO_EXITOSO = "NOTIFICAR_ESTADO_GEOPROCESO_EXITOSO";
    public static final String OPERACION_NOTIFICAR_ESTADO_GEOPROCESO_FALLIDO = "NOTIFICAR_ESTADO_GEOPROCESO_FALLIDO";
    public static final String OPERACION_NOTIFICAR_GENERACION_REPORTE_BACKGROUND = "NOTIFICAR_GENERACION_REPORTE_BACKGROUND";


    // Planificacion alertas
    public static final String OPERACION_ALERTA_TEMPRANA_PLANIFICACIONES = "ALERTA_TEMPRANA_PLANIFICACIONES";
    public static final String OPERACION_ALERTA_MEDIA_ALTA_PLANIFICACIONES = "ALERTA_MEDIA_ALTA_PLANIFICACIONES";
    public static final String OPERACION_ALERTA_ASIGNAR_ENTIDAD_PLANIFICACIONES = "ALERTA_ASIGNAR_ENTIDAD_PLANIFICACIONES";
    public static final String OPERACION_ALERTA_EDITAR_ESTADO_VALIDACION = "EDITAR_ESTADO_VALIDACION";
    public static final String OPERACION_JUSTIFICACION_INCONSISTENCIA = "JUSTIFICACION_INCONSISTENCIA";

    /**
     * Modulos
     */
    public static final String MODULO_AFS = "AFS";
    public static final String MODULO_IP = "IP";
    public static final String MODULO_BP = "BP";
    public static final String MODULO_PA = "PA";

    /**
     * Operaciones PaAfsPlanificacion
     */

    /**
     * Codigo entidad usuarios internos
     */
    public static final String CODIGO_ENTIDAD_INTERNO = "0143";

    /**
     * Severidad del log
     */
    public static final String SEVERIDAD_DEBUG = "debug";
    public static final String SEVERIDAD_ERROR = "error";
    public static final String SEVERIDAD_FATAL = "fatal";
    public static final String SEVERIDAD_INFO = "info";
    public static final String SEVERIDAD_TRACE = "trace";
    public static final String SEVERIDAD_WARN = "warn";

    /**
     * Consecutivos
     */
    public static final String CORE_CONSECUTIVO_TABLA_INICIATIVA_CIUDADANA = "Iniciativa Ciudadana";
    public static final String CORE_CONSECUTIVO_TABLA_BP_PROYECTO_INVERSION = "BpProyectoInversion";
    public static final String CORE_CONSECUTIVO_TABLA_SPDD_PDL = "SpddPdl";
    public static final String CORE_CONSECUTIVO_TABLA_MR_PDL = "MRPDL";

    /**
     * Nombres de tablas
     */
    public static final String ARCHIVO_PROCESADO = "archivo_procesado";
    public static final String ARGUMENTO_LISTA_SIMPLE = "argumento_lista_simple";
    public static final String BANCO_DE_PROYECTOS = "banco_de_proyectos";
    public static final String BUZON_NOTIFICACIONES = "buzon_notificaciones";
    public static final String COMPONENTE_GASTO = "componente_gasto";
    public static final String COMPONENTE_GESTION = "componente_gestion";
    public static final String COMPONENTE_GESTION_USUARIO = "componente_gestion_usuario";
    public static final String CONFIGURACION_CARGUE_ARCHIVO = "configuracion_cargue_archivo";
    public static final String CONFIGURACION_NOTIFICACION = "configuracion_notificacion";
    public static final String CONSECUTIVO = "consecutivo";
    public static final String ENTIDAD = "entidad";
    public static final String EQUIPAMENTO = "equipamento";
    public static final String ESTADO_SERVICIO = "estado_servicio";
    public static final String ESTRUCTURA_META = "estructura_meta";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD = "funcionario_clave_entidad";
    public static final String INFORMACION_PRESUPUESTAL = "informacion_presupuestal";
    public static final String LINEA_DE_INVERSION = "linea_de_inversion";
    public static final String LISTA_COMPUESTA = "lista_compuesta";
    public static final String LISTA_SIMPLE = "lista_simple";
    public static final String PARAMETRO_GENERAL = "parametro_general";
    public static final String PERMISO = "permiso";
    public static final String POT_PROYECTO_INSTRUMENTO = "pot_proyecto_instrumento";
    public static final String PROYECTO_INVERSION = "proyecto_inversion";
    public static final String PROYECTOS_INVERSION_USUARIO = "proyectos_inversion_usuario";
    public static final String ROLES = "roles";
    public static final String TERRITORIALIZACION = "territorializacion";
    public static final String TIPO_ARCHIVO = "tipo_archivo";
    public static final String USUARIOS = "usuarios";
    public static final String APORTE_CIUDADANO = "aporte_ciudadano";

    public static final String CORE_SEGURIDAD_ENTIDAD_PLANEACION = "Secretaria de planeación";

    /**
     * TIPOS DE PROYECTO
     */

    public static final String TIPO_PROYECTO_APP = "APP";

    /**
     * Constantes controllers
     */
    public static final String WEB_CONTROLLER_GET_CONSULTAR_LISTA_COMPUESTA = "/consultar_lista_compuesta";

    public static final String WEB_CONTROLLER_GET_RESTABLECER_CONTRASENA = "/restablecer";
    public static final String WEB_CONTROLLER_GET_RESTABLECER_CONTRASENA_MENSAJE = "/restablecer-mensaje";
    public static final String WEB_CONTROLLER_GET_CAMBIAR_CONTRASENA = "/cambiar-contrasena";
    public static final String WEB_CONTROLLER_GET_HOME = "/home";
    public static final String WEB_CONTROLLER_REQUEST_INDEX = "/";
    public static final String WEB_CONTROLLER_RETURN_RESTABLCER_CONTRASENA = "/autenticacion/restablecer-contrasena";
    public static final String WEB_CONTROLLER_RETURN_INDEX = "index";
    public static final String WEB_CONTROLLER_RETURN_HOME = "home";
    public static final String WEB_CONTROLLER_RETURN_RESTABLECER_CONTRASENA_MENSAJE = "/Autenticacion/restablecer-contrasena-mensaje";
    public static final String WEB_CONTROLLER_RETURN_CAMBIAR_CONTRASENA = "/autenticacion/cambiar-contrasena";

    public static final String WEB_RESOURCE_LISTA_CONSULTAR_CONTENIDO_LISTA_COMPUESTA = "afs/listas/consultar-contenido-lista-compuesta";

    /**
     * Permisos para Planificación de Alertas
     */
    public static final String PERMISO_CREAR_PLANIFICACION = "Crear planificación";
    public static final String PERMISO_MODIFICAR_PLANIFICACION = "Modificar planificación";

    /**
     * Permisos para cambio de contraseña
     */
    public static final String PERMISO_CAMBIAR_CONTRASENIA = "Cambiar Contraseña";
    public static final String PERMISO_REGISTRAR_TRANSVERSALES_PA = "Registrar Pa Transversales";

    public static final String CORE_CONTROLLER_GET_ENVIAR_CORREO = "/restablecer";
    public static final String CORE_CONTROLLER_POST_ASIGNAR_ENTIDAD = "";
    public static final String CORE_CONTROLLER_POST_ASIGNAR_PROYECTO_INVERSION = "";
    public static final String CORE_CONTROLLER_POST_ASIGNAR_COMPONENTE_GESTION_USUARIO = "/administracion/guardar_componente_usuario";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_ASIGNAR_COMPONENTE_GESTION = "/administracion/guardar_componente_gestion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_COMPONENTES_USUARIO = "/administracion/obtener_componente_gestion_usuario";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODOS_COMPONENTES_GESTION_USUARIO = "/administracion/lista_componente_gestion_usuario";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_COMPONENTE_LIBRE = "/administracion/obtener_componente_disponible";
    public static final String CORE_CONTROLLER_POST_REMOVER_COMPONENTE_GESTION_USUARIO = "/administracion/remover_componente_usuario";

    // Seguridad
    public static final String CORE_CONTROLLER_GET_HISTORIAL_ADMINISTRATIVO = "/seguridad/historial_administrativo_consultar";
    public static final String CORE_CONTROLLER_POST_HISTORIAL_ADMINISTRATIVO = "/seguridad/historial_administrativo_registrar";
    public static final String CORE_CONTROLLER_GET_HISTORIAL_SECTORIAL = "/seguridad/historial_sectorial_consultar";
    public static final String CORE_CONTROLLER_POST_HISTORIAL_SECTORIAL = "/seguridad/historial_sectorial_registrar";

    // Archivo plano
    public static final String CORE_CONTROLLER_CARGA_GET_OBTENER_ARCHIVOS_PLANOS_TODOS = "/carga/obtener_archivos_planos";
    public static final String CORE_CONTROLLER_CARGA_POST_CARGAR_ARCHIVO_PLANO = "/carga/cargar_archivo_plano";
    public static final String CORE_CONTROLLER_CARGA_GET_OBTENER_CONFIGURACION_CARGA = "/carga/obtener_config_carga/{id}";
    public static final String CORE_CONTROLLER_CARGA_POST_OBTENER_REGISTROS_CARGADOS_DE_ARCHIVOS_PLANOS = "/carga/obtener_registros_cargados_de_archivos_planos";

    public static final String ID_CONFIG_CARGUE = "idConfigCargue";
    // Entidad
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS = "/administracion/obtener_entidades_asignados";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_ENTIDADES_LOCALIDADES_ASIGNADOS = "/administracion/obtener_entidades_localidades_asignados";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_DISPONIBLES = "/administracion/obtener_entidades_disponibles";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_TODOS = "/administracion/obtener_entidades_todos";
    public static final String CORE_CONTROLLER_ADMINISTRACION_DELETE_REMOVER_ENTIDAD = "/administracion/remover_entidad";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_ASIGNAR_ENTIDAD = "/administracion/asignar_entidad";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CREAR_ENTIDAD = "/administracion/crear_entidad";

    // Listas Compuestas
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_LISTAS_COMPUESTAS = "/administracion/listacompuesta/obtener_listas_compuestas_todos";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_POR_ID_LISTA_COMPUESTA = "/administracion/listacompuesta/obtener_lista/{id}";

    // Proyectos de inversion
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_PROYECTO_INVERSION_POR_ID = "/administracion/obtener_proyecto_inversion_por_id/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_PROYECTOS_INVERSION_ASIGNADOS = "/administracion/obtener_proyectos_inversion_asignados";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_PROYECTOS_INVERSION_DISPONIBLES = "/administracion/obtener_proyectos_inversion_disponibles";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_PROYECTOS_INVERSION_TODOS = "/administracion/obtener_proyectos_inversion_todos";
    public static final String CORE_CONTROLLER_ADMINISTRACION_DELETE_REMOVER_PROYECTO_INVERSION = "/administracion/remover_proyecto_inversion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_ASIGNAR_PROYECTO_INVERSION = "/administracion/asignar_proyecto_inversion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CREAR_PROYECTO_INVERSION = "/administracion/crear_proyecto_inversion";

    // Componente Gestion
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_COMPONENTE_GESTION_TODOS = "/administracion/obtener_componente_gestion_todos";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CREAR_COMPONENTE_GESTION = "/administracion/crear_componente_gestion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_REMOVER_COMPONENTE_GESTION_USUARIO = "/administracion/remover_componente_gestion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_PUT_MODIFICAR_COMPONENTE_GESTION = "/administracion/modificar_componente_gestion";

    // Componente Gasto
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_COMPONENTE_GASTO_TODOS = "/administracion/lista_compuesta/obtener_componente_gasto_todos";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_POST_CREAR_COMPONENTE_GASTO = "/administracion/lista_compuesta/crear_componente_gasto";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_PUT_CAMBIAR_ESTADO_COMPONENTE_GASTO = "/administracion/lista_compuesta/cambiar_estado_componente_gasto/{id}";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_PUT_MODIFICAR_COMPONENTE_GASTO = "/administracion/lista_compuesta/modificar_componente_gasto";

    // PreguntasViabilidad
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_POST_OBTENER_PREGUNTAS_VIABILIDAD_TODOS = "/administracion/lista_compuesta/obtener_preguntas_viabilidad_todos";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_POST_REGISTRAR_PREGUNTAS_VIABILIDAD = "/administracion/lista_compuesta/registrar_preguntas_viabilidad";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_POST_MODIFICAR_PREGUNTAS_VIABILIDAD = "/administracion/lista_compuesta/modificar_preguntas_viabilidad";

    // Equipamientos
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_EQUIPAMIENTOS_TODOS = "/administracion/lista_compuesta/obtener_equipamiento_todos";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_EQUIPAMIENTOS_TODOS_V2 = "/administracion/lista_compuesta/obtener_equipamiento_todos_V2";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_POST_CREAR_EQUIPAMIENTO = "/administracion/lista_compuesta/crear_equipamiento";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_PUT_CAMBIAR_ESTADO_EQUIPAMIENTO = "/administracion/lista_compuesta/cambiar_estado_equipamiento/{id}";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_PUT_MODIFICAR_EQUIPAMIENTO = "/administracion/lista_compuesta/modificar_equipamiento";

    // Estructura Metas
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_ESTRUCTURA_METAS_TODOS = "/administracion/lista_compuesta/obtener_estructura_meta_todos";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_POST_CREAR_ESTRUCTURA_METAS = "/administracion/lista_compuesta/crear_estructura_meta";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_PUT_CAMBIAR_ESTADO_ESTRUCTURA_METAS = "/administracion/lista_compuesta/cambiar_estado_estructura_meta/{id}";
    public static final String CORE_CONTROLLER_LISTA_COMPUESTA_PUT_MODIFICAR_ESTRUCTURA_METAS = "/administracion/lista_compuesta/modificar_estructura_meta";

    // Informacion presupuestal
    public static final String CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_INFORMACION_PRESUPUESTAL_TODOS = "/presupuesto/obtener_informacion_presupuestal_todos";
    public static final String CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_TODOS_INFORMACION_PRESUPUESTAL_POR_CODIGO_BPPROYECTOINVERSION = "/presupuesto/obtener_todos_informacion_presupuestal_por_codigobpproyectoinversion/{codigo}";
    // public static final String
    // CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_INFORMACION_PRESUPUESTAL_TODOS =
    // "/presupuesto/obtener_informacion_presupuestal_todos";
    public static final String CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESAROLLO = "/presupuesto/obtener_informacion_presupuestal_plan_desarrollo/{codigo}";
    public static final String CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_INFORMACION_PRESUPUESTAL_ENTIDAD = "/presupuesto/obtener_informacion_presupuestal_entidad/{codigo}";
    public static final String CORE_CONTROLLER_PRESUPUESTO_POST_CREAR_INFORMACION_PRESUPUESTAL = "/presupuesto/crear_informacion_presupuestal";
    public static final String CORE_CONTROLLER_PRESUPUESTO_PUT_MODIFICAR_INFORMACION_PRESUPUESTAL = "/presupuesto/modificar_informacion_presupuestal";
    public static final String CORE_CONTROLLER_PRESUPUESTO_DELETE_ELIMINAR_INFORMACION_PRESUPUESTAL = "/presupuesto/eliminar_informacion_presupuestal/{id}";

    // Plan de desarrollo
    public static final String CORE_CONTROLLER_PRESUPUESTO_GET_OBTENER_PDD_TODOS = "/presupuesto/obtener_pdd_todos";

    // Autenticacion
    public static final String CORE_CONTROLLER_AUTENTICACION_POST_CAMBIAR_CLAVE = "/autenticacion/cambiar_clave";
    public static final String CORE_CONTROLLER_AUTENTICACION_POST_INICIAR_SESION = "/autenticacion/iniciar_sesion";
    public static final String CORE_CONTROLLER_RETURN_ENVIAR_CORREO = "redirect:/restablecer-mensaje";

    // Lista simple
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_TODOS = "/administracion_lista_simple/lista_simple";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_REGISTRAR_LISTA = "/administracion_lista_simple/registrar_lista_simple";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_LISTA = "/administracion_lista_simple/modificar_lista_simple";

    // Argumento lista simple
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_REGISTRAR_ARGUMENTO_LISTA_SIMPLE = "/administracion_lista_simple/registrar_argumento_lista_simple";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_ARGUMENTO_LISTA_SIMPLE = "/administracion_lista_simple/modificar_argumento_lista_simple";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_ARGUMENTO_LISTA_SIMPLE = "/administracion_lista_simple/obtener_argumento_lista_simple";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_ESTADO_ARGUMENTO_LISTA_SIMPLE = "/administracion_lista_simple/modificar_estado_argumento_lista_simple";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_POR_ID_LISTA_SIMPLE = "/administracion_lista_simple/obtener_por_id/{id}";

    public static final String CORE_CONTROLLER_PAREPORTES_GET_OBTENER_ARGUMENTO_LISTA_SIMPLE_POR_ID = "/pareporte/argumento_lista_simple/obtener_por_id/{idVersion}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_LISTA_SIMPLE_POR_NOMBRE = "/administracion_lista_simple/obtener_lista_simple_por_nombre/{nombre}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_ARGUMENTO_LISTA_SIMPLE_POR_NOMBRE = "/administracion_lista_simple/obtener_argumento/{nombre}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_PETICION_GET_ARGUMENTO_LISTA_SIMPLE_POR_NOMBRE = "/administracion_lista_simple/obtener_argumento/";
    public static final String CORE_CONTROLLER_ADMINISTRACION_PUT_ARGUMENTO_LISTA_SIMPLE_MODIFICAR_ESTADO = "/administracion_lista_simple/modificar_estado_argumento/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_LISTA_SIMPLE_POR_FILTRO = "/administracion_lista_simple/obtener_por_filtro";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_ARGUMENTO_LISTA_SIMPLE_POR_ID_PLAN = "/administracion_lista_simple/obtener_tematicas_por_id_plan/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE = "/administracion_lista_simple/obtener_regla_negocio_ls_llave/{llave}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_REGLA_NEGOCIO_LS_POR_VALOR = "/administracion_lista_simple/obtener_regla_negocio_ls_valor/{valor}";
    // Pot proyecto instrumento
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_REGISTRAR_POT_PROYECTO_INSTRUMENTO = "/administracion_lista_compuesta/registrar_pot_proyecto_instrumento";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_POT_PROYECTO_INSTRUMENTO = "/administracion_lista_compuesta/modificar_pot_proyecto_instrumento";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_POTPROYECTO = "/administracion_lista_compuesta/modificar_pot_proyecto_instrumento_agrupados_por_potporyecto";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO = "/administracion_lista_compuesta/obtener_todos_pot_proyecto_instrumento";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_POTPROYECTO = "/administracion_lista_compuesta/obtener_todos_pot_proyecto_instrumento_agrupados_por_potporyecto";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_ID_POTPROYECTO = "/administracion_lista_compuesta/obtener_pot_proyecto_instrumento_agrupados_por_idpotporyecto/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_REGISTRAR_POT_PROYECTO_INSTRUMENTO_AGRUPADOS_POR_POTPROYECTO = "/administracion_lista_compuesta/registrar_pot_proyecto_instrumento_agrupados_por_potproyecto";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_POT_INSTRUMENTO = "/administracion_lista_compuesta/obtener_todos_pot_instrumento";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_POT_OBRA = "/administracion_lista_compuesta/obtener_todos_pot_obra";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_POT_PROYECTO_INSTRUMENTO_ESTADO = "/administracion_lista_compuesta/modificar_estado_proyecto_instrumento/{id}";

    // Linea de inversion
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_REGISTRAR_LINEA_INVERSION = "/administracion_lista_compuesta/registrar_linea_inversion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_LINEA_INVERSION = "/administracion_lista_compuesta/modificar_linea_inversion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_LINEA_INVERSION = "/administracion_lista_compuesta/obtener_todos_linea_inversion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_LINEA_INVERSION_ESTADO = "/administracion_lista_compuesta/modificar_estado_linea_inversion/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_LINEA_POR_SECTOR = "/administracion_lista_compuesta/obtener_por_sector/{sector}";
    // Territorializacion
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_REGISTRAR_TERRITORIALIZACION = "/administracion_lista_compuesta/registrar_territorializacion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_TERRITORIALIZACION = "/administracion_lista_compuesta/modificar_territorializacion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_TERRITORIALIZACION = "/administracion_lista_compuesta/obtenert_todos_territorializacion";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_ESTADO_TERRITORIALIZACION = "/administracion_lista_compuesta/modificar_estado_territorializacion/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POR_ID_TERRITROIALIZACION = "/administracion_lista_compuesta/obtener_territorializacion/{id}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_TERRITORIALIZACION_V2 = "/administracion_lista_compuesta/obtenert_todos_territorializacion_v2";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POR_LOCALIDAD_TERR = "/administracion_lista_compuesta/obtener_localidad";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_POR_ID_LOCALIDAD_TERR = "/administracion_lista_compuesta/obtener_id_localidad/{id}";

    // Consecutivo
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_REGISTRAR_CONSECUTIVO = "/administracion_lista_simple/registrar_consecutivo";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_CONSECUTIVO = "/administracion_lista_simple/modificar_consecutivo";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_TODOS_CONSECUTIVO = "/administracion_lista_simple/obtener_todos_consecutivo";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_CONSECUTIVO_POR_PLAN = "/administracion_lista_simple/obtener_consecutivo_por_plan";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_CONSECUTIVO_PARA_PDL = "/administracion_lista_simple/obtener_consecutivo_para_pdl";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_ESTADO_CONSECUTIVO = "/administracion_lista_simple/modificar_estado/{idConsecutivo}";
    public static final String COD_ENTIDAD = "codigoEntidad";
    public static final String CODIGO_ENTIDAD = "0143";
    public static final String ID_PLAN_DESARROLLO = "idPlanDesarrollo";
    public static final String STRING_FORMAT_DSD = "%d%s%d";
    public static final String VALUE_SIN_DATOS = "Sin datos";

    // Parametro General
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_PARAMETRO_GENERAL = "/administracion_lista_simple/modificar_parametro_general";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_TODO_PARAMETRO_GENERAL = "/administracion_lista_simple/obtener_todo_parametro_general";
    public static final String CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE = "/administracion_lista_simple/obtener_parametro_general_por_nombre/{nombre}";

    // Buzon de mensajeria
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_CREAR_MENSAJE = "/buzon_noticificacion/crear_mensaje";
    public static final String CORE_CONTROLLER_BUZON_NOTIFIACION_OBTENER_TODOS_USUARIO = "/buzon_notificacion/obtener_todos/{usuario}";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_ADMIN = "/buzon_notificacion/obtener_todos";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_FILTRO = "/buzon_notificacion/filtro";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_DAR_RESPUESTA = "/buzon_notifiicacion/dar_respuesta";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_CREAR_BUZON = "/buzon_notifiicacion/crear_buzon";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_LEER_INFORMATIVO = "/leer_informativo/{idNotificacion}";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_NOTIFICACIONES = "/obtener_notificaciones";
    public static final String CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_AUTOMATICOS = "/buzon_notificacion/obtener_automaticos";
    public static final String CORE_CONTROLLER_CONFIGURACION_NOTIFICACION_MODIFICAR_CONFIGURACION = "/plantilla_notificacion/modificar_notificacion";
    public static final String CORE_CONTROLLER_BPPROYINV_GUARDAR_ENVIAR_NOTIFICACION_BPPROYINVERSION_CAPITULO10 = "/bpproyinv/guardar_enviar_notificacion_bpproyectoinversion_capitulo10/{id}";
    // Estado de servicio
    public static final String CORE_CONTROLLER_ESTADO_DE_SERVICIO_OBTENER_TODOS = "/estado_servicio/obtener_todos";

    // Funcionario Clave Entidad
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_POR_ID_FUNCIONARIO_CLAVE_ENTIDAD = "/administracion/funcionario_clave/obtener_lista";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_REGISTRAR_FUNCIONARIO_CLAVE_ENTIDAD = "/administracion/funcionario_clave/registrar";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_MODIFICAR_FUNCIONARIO_CLAVE_ENTIDAD = "/administracion/funcionario_clave/modificar";

    // Administracion
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_USUARIOS = "/administracion/consultarusuariosporrol";

    /**
     * Esta ruta es creada el 17/07/2020 para traer todos los usuarios del LDAP por
     * rol. Ya existia una ruta que se llama 'consultar usuarioporrol' pero esa ruta
     * corresponde a un metodo que trae todos los usuarios tanto internos como
     * externos.
     */
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOS_POR_ROL = "/administracion/consultar_todos_usuarios_por_rol";

    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO = "/administracion/consultar_todos_usuarioentidad_filtrado";
    public static final String CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO_SOLO_ASIGNADAS = "/administracion/consultar_todos_usuarioentidad_filtrado_solo_asignadas";

    // Reporte Entidad
    public static final String CORE_CONTROLLER_ADMINISTRACION_REGISTRAR_REPORTE_ENTIDAD = "/administracion/registrarReporteEntidad";
    public static final String CORE_CONTROLLER_ADMINISTRACION_ACTUALIZAR_REPORTE_ENTIDAD = "/administracion/actualizarReporteEntidad";
    public static final String CORE_CONTROLLER_ADMINISTRACION_ELIMINAR_REPORTE_ENTIDAD = "/administracion/eliminarReporteEntidad";

    // Reporte Sector
    public static final String CORE_CONTROLLER_ADMINISTRACION_REGISTRAR_REPORTE_SECTOR = "/administracion/registrarReporteSector";
    public static final String CORE_CONTROLLER_ADMINISTRACION_ACTUALIZAR_REPORTE_SECTOR = "/administracion/actualizarReporteSector";
    public static final String CORE_CONTROLLER_ADMINISTRACION_ELIMINAR_REPORTE_SECTOR = "/administracion/eliminarReporteSector";

    /**
     * Entidades
     */
    public static final String COMPONENTE_GESTION_USUARIOID = "componente_gestion_usuario.id_gestion_usuario";
    public static final String COMPONENTE_GESTIONID = "componente_gestion.id_componente_gestion";
    public static final String COMPONENTEN_GESTIONDTOID = "idComponenteGestion";
    public static final String COMPONENTE_GESTION_USUARIODTOID = "idGestionUsuario";
    public static final String ENTIDADCODIGO = "entidad.codigo_entidad";
    public static final String ENTIDADCODIGO_DTO = "codigoEntidad";

    /**
     * paramteros controllers
     */
    public static final String CORE_CONTROLLER_PARAMETRO_CORREO = "correo";

    /**
     * Nombres campos tablas
     */
    public static final String ARCHIVO_PROCESADO_ID_ARCHIVO = "ArchivoProcesado.idArchivo";
    public static final String ARCHIVO_PROCESADO_ID_CONFIG_CARGUE = "ArchivoProcesado.idConfigCargue";
    public static final String ARCHIVO_PROCESADO_DETALLE = "ArchivoProcesado.detalle";
    public static final String ARCHIVO_PROCESADO_ESTADO = "ArchivoProcesado.estado";
    public static final String ARCHIVO_PROCESADO_FECHA_CARGUE = "ArchivoProcesado.fechaCargue";
    public static final String ARCHIVO_PROCESADO_MODULO = "ArchivoProcesado.modulo";
    public static final String ARCHIVO_PROCESADO_TEMA = "ArchivoProcesado.tema";
    public static final String ARCHIVO_PROCESADO_USUARIO = "ArchivoProcesado.usuario";

    public static final String MENSAJE_CARGAR_ARCHIVO_PLANO_CORRECTO = "mensaje_cargar_archivo_plano_correcto";
    public static final String MENSAJE_OBTENER_ARCHIVOS_PLANOS_CARGADOS_CORRECTO = "mensaje_obtener_archivos_planos_correcto";

    /**
     * Mensaje notificacion estado devuelto seguimiento de programas
     */
    public static final String MENSAJE_ESTADO_DEVUELTO_SEGUIMIENTO_PROGRAMAS = "mensaje_estado_devuelto_seguimiento_programas";

    /**
     * Campos de las tablas en plano
     */
    public static final String ARGUMENTO = "argumento";
    public static final String RESULTADO = "resultado";

    /**
     * Nombres campos tablas
     */
    public static final String COMPONENTE_GASTO_ID_COMPONENTE_GASTO = "ComponenteGasto.idComponenteGasto";
    public static final String COMPONENTE_GASTO_CODIGO_COMPONENTE = "ComponenteGasto.codigoComponente";
    public static final String COMPONENTE_GASTO_ESTADO = "ComponenteGasto.estado";
    public static final String COMPONENTE_GASTO_NOMBRE_COMPONENTE = "ComponenteGasto.nombreComponente";
    public static final String COMPONENTE_GASTO_ARGUMENTO_LISTA_SIMPLE = "ComponenteGasto.idLsTipoProyecto";

    public static final String ENTIDAD_CODIGO_ENTIDAD = "Entidad.codigoEntidad";
    public static final String ENTIDAD_GESTION_PROYECTOS = "Entidad.gestionProyectos";
    public static final String ENTIDAD_GESTION_USUARIOS = "Entidad.gestionUsuarios";
    public static final String ENTIDAD_ID_LS_CLASIFICACION = "Entidad.argumentoListaSimple1";
    public static final String ENTIDAD_ID_LS_ASOCIACION = "Entidad.argumentoListaSimple2";
    public static final String ENTIDAD_ID_BANCO_PROYECTO = "Entidad.idBancoProyecto";

    public static final String EQUIPAMIENTO_ID_EQUIPAMIENTO = "Equipamento.idEquipamiento";
    public static final String EQUIPAMIENTO_NOMBRE = "Equipamento.nombre";
    public static final String EQUIPAMIENTO_DESCRIPCION = "Equipamento.descripcion";
    public static final String EQUIPAMIENTO_ESTADO = "Equipamento.estado";
    public static final String EQUIPAMIENTO_ID_LS_SECTOR = "Equipamento.idLsSector";
    public static final String EQUIPAMIENTO_ID_LS_CATEGORIA = "Equipamento.idLsCategoria";
    public static final String EQUIPAMENTO_VALIDACION_NOMBRE_EXISTENTE = "equipamento_validacion_nombre_existente";

    public static final String ESTRUCTURA_METAS_ID_ESTRUCTURA_METAS = "EstructuraMeta.idEstructuraMetas";
    public static final String ESTRUCTURA_METAS_ESTADO = "EstructuraMeta.estado";
    public static final String ESTRUCTURA_METAS_PD = "EstructuraMeta.pd";
    public static final String ESTRUCTURA_METAS_PI = "EstructuraMeta.pi";
    public static final String ESTRUCTURA_METAS_ID_LS_UNIDAD_MEDIDA = "EstructuraMeta.idLsUnidadMedida";
    public static final String ESTRUCTURA_METAS_ID_LS_VERBO = "EstructuraMeta.idLsVerbo";

    public static final String INFORMACION_PRESUPUESTAL_ID_INFO_PRESUPUESTAL = "InformacionPresupuestal.idInfoPresupuestal";
    public static final String INFORMACION_PRESUPUESTAL_YEAR = "InformacionPresupuestal.year";
    public static final String INFORMACION_PRESUPUESTAL_MES = "InformacionPresupuestal.mes";
    public static final String INFORMACION_PRESUPUESTAL_CODIGO_DISTRITAL = "InformacionPresupuestal.codigoDistrital";
    public static final String INFORMACION_PRESUPUESTAL_CODIGO_PROYECTO = "InformacionPresupuestal.codigoProyecto";
    public static final String INFORMACION_PRESUPUESTAL_NOMBRE_PROYECTO = "InformacionPresupuestal.nombreProyecto";
    public static final String INFORMACION_PRESUPUESTAL_EJECUCION_VIGENCIA = "InformacionPresupuestal.ejecucionVigencia";
    public static final String INFORMACION_PRESUPUESTAL_GIROS_VIGENCIA = "InformacionPresupuestal.girosVigencia";
    public static final String INFORMACION_PRESUPUESTAL_RECURSOS_SUSPENDIDOS = "InformacionPresupuestal.recursosSuspendidos";
    public static final String INFORMACION_PRESUPUESTAL_CONSTITUCION_RESERVA = "InformacionPresupuestal.constitucionReserva";
    public static final String INFORMACION_PRESUPUESTAL_APROPIACION_RESERVA = "InformacionPresupuestal.apropiacionReserva";
    public static final String INFORMACION_PRESUPUESTAL_APROBACION_DEFINITIVA = "InformacionPresupuestal.aprobacionDefinitiva";
    public static final String INFORMACION_PRESUPUESTAL_EJECUCUIN_GIRO_RESERVAS = "InformacionPresupuestal.ejecucionGiroReservas";
    public static final String INFORMACION_PRESUPUESTAL_CODIGO_CLASIFICACION_PRESUPUESTAL = "InformacionPresupuestal.codigoClasificacionPresupuestal";
    public static final String INFORMACION_PRESUPUESTAL_CODIGO_INTERNO = "InformacionPresupuestal.codigoInterno";
    public static final String INFORMACION_PRESUPUESTAL_ORIGEN = "InformacionPresupuestal.origen";
    public static final String INFORMACION_PRESUPUESTAL_ID_ARCHIVO = "InformacionPresupuestal.idArchivo";
    public static final String INFORMACION_PRESUPUESTAL_ID_PLAN_DESARROLLO = "InformacionPresupuestal.idPlanDesarrollo";

    public static final String LISTA_COMPUESTA_NOMBRE = "ListaCompuesta.nombre";

    public static final String USUARIO_ENTIDAD_ID_USUARIO_ENTIDAD = "UsuarioEntidad.idUsuarioEntidad";
    public static final String USUARIO_ENTIDAD_USUARIO = "UsuarioEntidad.usuario";
    public static final String USUARIO_ENTIDAD_CODIGO_ENTIDAD = "UsuarioEntidad.entidad";
    public static final String USUARIO_CORREO = "Usuarios.correo_electronico";
    public static final String USUARIO_CLAVE = "Usuarios.clave";
    public static final String USUARIO_CLAVE_NUEVA = "Usuarios.clave_nueva";
    public static final String USUARIO_CLAVE_ANTERIOR = "Usuarios.clave_anterior";
    public static final String USUARIO_ID = "Usuarios.id";
    public static final String USUARIO_TIPO = "Usuarios.tipoUsuario";
    public static final String USUARIO_IDENTIFICACION = "Usuarios.identificacion";
    public static final String USUARIO_USUARIO = "Usuarios.usuario";

    public static final String PROYECTO_INVERSION_ID_PROYECTO_INVERSION = "ProyectoInversion.idProyectoInversion";
    public static final String PROYECTO_INVERSION_NOMBRE = "ProyectoInversion.nombre";
    public static final String PROYECTOS_INVERSION_USUARIO_ID_PROYECTO_USUARIO = "ProyectosInversionUsuario.idProyectoUsuario";
    public static final String PROYECTOS_INVERSION_USUARIO_USUARIO = "ProyectosInversionUsuario.usuario";
    public static final String PROYECTOS_INVERSION_USUARIO_PROYECTO_INVERSION = "ProyectosInversionUsuario.proyectoInversion";

    public static final String COMPONENTE_GESTION_USUARIO_ID_GESTION_USUARIO = "ComponenteGestionUsuario.idGestionUsuario";
    public static final String COMPONENTE_GESTION_USUARIO_USUARIO = "ComponenteGestionUsuario.usuario";
    public static final String COMPONENTE_GESTION_USUARIO_COMPONENTE_GESTION = "ComponenteGestionUsuario.idComponenteGestion";

    public static final String LISTA_SIMPLE_ID_LISTA_SIMPLE = "ListaSimple.idListaSimple";
    public static final String LISTA_SIMPLE_NOMBRE = "ListaSimple.nombre";
    public static final String LISTA_SIMPLE_DESCRIPCION = "ListaSimple.descripcion";

    public static final String ARGUMENTO_LISTA_SIMPLE_ID_ARGUMENTO = "ArgumentoListaSimple.idArgumento";
    public static final String ARGUMENTO_LISTA_SIMPLE_ESTADO = "ArgumentoListaSimple.estado";
    public static final String ARGUMENTO_LISTA_SIMPLE_RESULTADO = "ArgumentoListaSimple.resultado";
    public static final String ARGUMENTO_LISTA_SIMPLE_ARGUMENTO = "ArgumentoListaSimple.argumento";
    public static final String ARGUMENTO_LISTA_SIMPLE_LISTA_SIMPLE = "ArgumentoListaSimple.idListaSimple";

    public static final String POT_PROYECTO_INSTRUMENTO_ID_PROYECTO_INSTRUMENTO = "PotProyectoInstrumento.idProyectoInstrumento";
    public static final String POT_PROYECTO_INSTRUMENTO_ESTADO = "PotProyectoInstrumento.estado";
    public static final String POT_PROYECTO_INSTRUMENTO_ID_INSTRUMENTO = "PotProyectoInstrumento.idPotInstrumento";
    public static final String POT_PROYECTO_INSTRUMENTO_ID_POT_PROYECTO = "PotProyectoInstrumento.idPotProyecto";

    public static final String LINEA_INVERSION_ID_LINEA_INVERSION = "LineaInversion.idLineaInversion";
    public static final String LINEA_INVERSION_CONCEPTO = "LineaInversion.concepto";
    public static final String LINEA_INVERSION_ID_LS_SECTOR = "LineaInversion.idLsSector";
    public static final String LINEA_INVERSION_ESTABLECIDO = "LineaInversion.establecido";
    public static final String LINEA_INVERSION_DESCRIPCION = "LineaInversion.descripcion";
    public static final String LINEA_INVERSION_FECHA = "LineaInversion.fecha";
    public static final String LINEA_INVERSION_ESTADO = "LineaInversion.estado";

    public static final String TERRITORIALIZACION_ID_TERRITORIALIZACION = "Territorializacion.idTerritorializacion";
    public static final String TERRITORIALIZACION_ESTADO = "Territorializacion.estado";
    public static final String TERRITORIALIZACION_ID_LS_LOCALIDAD = "Territorializacion.idLsLocalidad";
    public static final String TERRITORIALIZACION_ID_LS_UPZ = "Territorializacion.idLsUpz";
    public static final String TERRITORIALIZACION_ID_LS_VEREDA = "Territorializacion.idLsVereda";
    public static final String TERRITORIALIZACION_ID_LS_BARRIO = "Territorializacion.idLsBarrio";
    public static final String TERRITORIALIZACION_ID_LS_UPR = "Territorializacion.idLsUpr";

    public static final String CONSECUTIVO_ID_CONSECUTIVO = "Consecutivo.idConsecutivo";
    public static final String CONSECUTIVO_DESCRIPCION = "Consecutivo.descripcion";
    public static final String CONSECUTIVO_NOMBRE = "Consecutivo.nombre";
    public static final String CONSECUTIVO_SECUENCIA = "Consecutivo.secuencia";
    public static final String CONSECUTIVO_VIGENCIA = "Consecutivo.vigencia";
    public static final String CONSECUTIVO_ID_PLAN_DESARROLLO = "Consecutivo.idPlanDesarrollo";
    public static final String CONSECUTIVO_ENTIDAD = "Consecutivo.entidad";

    public static final String PARAMETRO_GENERAL_CODIGO_PARAMETRO = "ParametroGeneral.codigoParametro";
    public static final String PARAMETRO_GENERAL_ARGUMENTO = "ParametroGeneral.argumento";
    public static final String PARAMETRO_GENERAL_DESCRIPCION = "ParametroGeneral.descripcion";
    public static final String PARAMETRO_GENERAL_FECHA_CREACION = "ParametroGeneral.fechaCreacion";
    public static final String PARAMETRO_GENERAL_FECHA_MODIFICACION = "ParametroGeneral.fechaModificacion";
    public static final String PARAMETRO_GENERAL_NOMBRE = "ParametroGeneral.nombre";
    public static final String PARAMETRO_GENERAL_USUARIO_CREACION = "ParametroGeneral.usuarioCreacion";
    public static final String PARAMETRO_GENERAL_USUARIO_MODIFICACION = "ParametroGeneral.usuarioModificacion";

    public static final String BUZON_NOTIFICACIONES_ID_NOTIFICACION = "BuzonNotificaciones.idNotificacion";
    public static final String BUZON_NOTIFICACIONES_ESTADO = "BuzonNotificaciones.estado";
    public static final String BUZON_NOTIFICACIONES_FECHA_ESCRITURA = "BuzonNotificaciones.fechaEscritura";
    public static final String BUZON_NOTIFICACIONES_FECHA_LECTURA = "BuzonNotificaciones.fechaLectura";
    public static final String BUZON_NOTIFICACIONES_FECHA_RESPUESTA = "BuzonNotificaciones.fechaRespuesta";
    public static final String BUZON_NOTIFICACIONES_ID_CONFIG_NOTIFICACION = "BuzonNotificaciones.idConfigNotificacion";
    public static final String BUZON_NOTIFICACIONES_MENSAJE = "BuzonNotificaciones.mensaje";
    public static final String BUZON_NOTIFICACIONES_RESPUESTA = "BuzonNotificaciones.respuesta";
    public static final String BUZON_NOTIFICACIONES_ROLES = "BuzonNotificaciones.roles";
    public static final String BUZON_NOTIFICACIONES_TIPO_MENSAJE = "BuzonNotificaciones.tipoMensaje";
    public static final String BUZON_NOTIFICACIONES_USUARIO_DESTINO = "BuzonNotificaciones.usuarioDestino";
    public static final String BUZON_NOTIFICACIONES_USUARIO_ORIGINA = "BuzonNotificaciones.usuarioOrigina";

    public static final String CONFIGURACION_NOTIFICACION_ASUNTO = "ConfiguracionNotificacion.asunto";
    public static final String CONFIGURACION_NOTIFICACION_ID_CONFIG_NOTIFICACION = "ConfiguracionNotificacion.idConfigNotificacion";
    public static final String CONFIGURACION_NOTIFICACION_MENSAJE = "ConfiguracionNotificacion.mensaje";
    public static final String CONFIGURACION_NOTIFICACION_OPERACION_ORIGEN = "ConfiguracionNotificacion.operacionOrigen";
    public static final String CONFIGURACION_NOTIFICACION_REQUIERE_ACCION = "ConfiguracionNotificacion.requiereAccion";
    public static final String CONFIGURACION_NOTIFICACION_ROL = "ConfiguracionNotificacion.rol";
    public static final String CONFIGURACION_NOTIFICACION_USUARIOS = "ConfiguracionNotificaciones.usuarios";

    /**
     * Nombres campos tabla Historial Administrativo
     */
    public static final String HISTORIAL_ADMINISTRATIVO_CODIGO_HIS_ADMIN = "SegEntidadHisAdministrativo.codigoHisAdmin";
    public static final String HISTORIAL_ADMINISTRATIVO_NOMBRE = "SegEntidadHisAdministrativo.nombre";
    public static final String HISTORIAL_ADMINISTRATIVO_SIGLA = "SegEntidadHisAdministrativo.sigla";
    public static final String HISTORIAL_ADMINISTRATIVO_FECHA_INICIO = "SegEntidadHisAdministrativo.fechaInicio";
    public static final String HISTORIAL_ADMINISTRATIVO_FECHA_FINAL = "SegEntidadHisAdministrativo.fechaFinal";
    public static final String HISTORIAL_ADMINISTRATIVO_ACTO_ADMINISTRATIVO = "SegEntidadHisAdministrativo.actoAdministrativo";
    public static final String HISTORIAL_ADMINISTRATIVO_CODIGO_ENTIDAD = "SegEntidadHisAdministrativo.codigoEntidad";

    /**
     * Nombres campos tabla Historial Sectorial
     */
    public static final String HISTORIAL_SECTORIAL_CODIGO_HIS_SECTORIAL = "SegEntidadHisSectorial.codigoHisSectorial";
    public static final String HISTORIAL_SECTORIAL_NOMBRE = "SegEntidadHisSectorial.nombre";
    public static final String HISTORIAL_SECTORIAL_ACTO_ADMINISTRATIVO = "SegEntidadHisSectorial.actoAdministrativo";
    public static final String HISTORIAL_SECTORIAL_ACTIVO = "SegEntidadHisSectorial.activo";
    public static final String HISTORIAL_SECTORIAL_FECHA_INICIO = "SegEntidadHisSectorial.fechaInicio";
    public static final String HISTORIAL_SECTORIAL_FECHA_FINAL = "SegEntidadHisSectorial.fechaFinal";
    public static final String HISTORIAL_SECTORIAL_CODIGO_ENTIDAD = "SegEntidadHisSectorial.codigoEntidad";

    /**
     * Nombres campos tabla Funcionario Clave Entidad
     */
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_ID_FUNCIONARIO_CLAVE_ENTIDAD = "FuncionarioClaveEntidad.idFuncionarioEntidad";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_CODIDO_ENTIDAD = "FuncionarioClaveEntidad.codigoEntidad";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_NOMBRE = "FuncionarioClaveEntidad.nombre";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_ID_LS_FUNCION = "FuncionarioClaveEntidad.idLsFuncion";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_ID_LS_GENERO = "FuncionarioClaveEntidad.idLsGenero";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_CARGO = "FuncionarioClaveEntidad.cargo";
    public static final String FUNCIONARIO_CLAVE_ENTIDAD_CORREO = "FuncionarioClaveEntidad.correo";

    /**
     * Nombres campos tabla Usuario - Seguridad
     */
    public static final String SEG_USUARIO_USUARIO = "Usuario.nombreUsuario";
    public static final String SEG_USUARIO_ESTADO = "Usuario.estado";
    public static final String SEG_USUARIO_CODIGO_ENTIDAD = "Usuario.codigoEntidad";
    public static final String SEG_USUARIO_CODIGO_TIPO_USUARIO = "Usuario.tipoUsuario";
    public static final String SEG_USUARIO_FECHA_CADUCIDA = "Usuario.fechaCaducida";
    public static final String SEG_USUARIO_FECHA_ULTIMO_INGRESO = "Usuario.fechaUltimoIngreso";
    public static final String SEG_USUARIO_NOMBRE = "Usuario.nombre";
    public static final String SEG_USUARIO_CORREO_ELECTRONICO = "Usuario.correoElectronico";
    public static final String SEG_USUARIO_TELEFONO = "Usuario.telefono";
    public static final String SEG_USUARIO_CAMBIAR_CONTRASENIA = "Usuario.cambiarContrasenia";
    public static final String SEG_USUARIO_NUMERO_INTENTOS = "Usuario.numeroIntentos";

    /**
     * Nombres de campos tabla pddCompromiso
     */
    public static final String PDD_COMPROMISO_ID_COMPROMISO = "PddCompromiso.idCompromiso";
    public static final String PDD_COMPROMISO_ID_ESTRATEGICO = "PddCompromiso.idEstrategico";
    public static final String PDD_COMPROMISO_ID_PLAN_DESARROLLO = "PddCompromiso.idPlanDesarrollo";

    /**
     * Nombres campos tabla pddCompromisoEspecifico
     */
    public static final String PDD_COMPROMISO_ESPEDIFICO_ID_ESPECIFICO = "PddCompromisoEspecifico.idEspecifico";
    public static final String PDD_COMPROMISO_ESPEDIFICO_ID_COMPROMISO = "PddCompromisoEspecifico.idCompromiso";
    public static final String PDD_COMPROMISO_ESPEDIFICO_DESCRIPCION = "PddCompromisoEspecifico.descripcion";

    /**
     * Nombres campos tabla PddCompetenciaAsociada
     */
    public static final String PDD_COMPETENCIA_ASOCIADA_ID_COMPETENCIA = "PddCompetenciaAsociada.idCompetencia";
    public static final String PDD_COMPETENCIA_ASOCIADA_ID_LS_COMPETENCIA = "PddCompetenciaAsociada.idLsCompetencia";
    public static final String PDD_COMPETENCIA_ASOCIADA_ID_LS_SECTOR = "PddCompetenciaAsociada.idLsSector";

    /**
     * Nombres campos tabla PddPrbValoracion
     */
    public static final String PDD_PRB_VALORACION_ID_VALORACION = "PddPrbValoracion.idValoracion";
    public static final String PDD_PRB_VALORACION_GRAVEDAD = "PddPrbValoracion.gravedad";
    public static final String PDD_PRB_VALORACION_DURACION = "PddPrbValoracion.duracion";
    public static final String PDD_PRB_VALORACION_IMPACTO = "PddPrbValoracion.impacto";
    public static final String PDD_PRB_VALORACION_DEBILIDAD = "PddPrbValoracion.debilidad";
    public static final String PDD_PRB_VALORACION_BALANCE_INICIAL = "PddPrbValoracion.balanceInicial";
    public static final String PDD_PRB_VALORACION_OBSERVACIONES = "PddPrbValoracion.observaciones";
    public static final String PDD_PRB_VALORACION_MOMENTO = "PddPrbValoracion.momento";
    public static final String PDD_PRB_VALORACION_ID_LS_SECTOR = "PddPrbValoracion.idLsSector";
    public static final String PDD_PRB_VALORACION_ID_LS_DIMENSION = "PddPrbValoracion.idLsDimension";
    public static final String PDD_PRB_VALORACION_ID_LS_COMPETENCIA_1 = "PddPrbValoracion.idLsCompetencia1";
    public static final String PDD_PRB_VALORACION_ID_LS_COMPETENCIA_2 = "PddPrbValoracion.idLsCompetencia2";
    public static final String PDD_PRB_VALORACION_ID_PROBLEMATICA = "PddPrbValoracion.idProblematica";

    /**
     * Nombres campos tabla PddMEtaResultado
     */
    public static final String PDD_META_RESULTADO_ID_LS_VERBO = "PddMetaResultado.idLsVerbo";
    public static final String PDD_META_RESULTADO_MAGNITUD = "PddMetaResultado.magnitud";
    public static final String PDD_META_RESULTADO_ID_LS_UNIDAD_MEDIDA = "PddMetaResultado.idLsUnidadMedida";
    public static final String PDD_META_RESULTADO_COMPLEMENTO = "PddMetaResultado.complemento";
    public static final String PDD_META_RESULTADO_ID_LS_TIPO_ANUALIZACION = "PddMetaResultado.idLsTipoAnualizacion";
    public static final String PDD_META_RESULTADO_ES_FORMULACION = "PddMetaResultado.esFormulacion";
    public static final String PDD_META_RESULTADO_ID_META_RESULTADO = "PddMetaResultado.idMetaResultado";
    public static final String PDD_META_RESULTADO_ID_PROYECTO_ESTRATEGICO_LOCAL = "PddMetaResultado.idProyectoEstrategicoLocal";

    /**
     * Nombres campos tabla PddMrPdl
     */
    public static final String PDD_MR_PDL_ID_PROYECTO_ESTRATEGICO_LOCAL = "PddMrPdl.idProyEstrategicoLocal";
    public static final String PDD_MR_PDL_ID_META_RESULTADO = "PddMrPdl.idMetaResultado";
    public static final String PDD_MR_PDL_ID_PDD_MR_PDL = "PddMrPdl.idPddMrPdl";

    /**
     * Nombres campos tabla PddProyectoSgrAvance
     */
    public static final String PDD_PROYECTO_SGR_AVANCE_APORTE = "PddProyectoSgrAvance.aporte";
    public static final String PDD_PROYECTO_SGR_AVANCE_OBSERVACIONES = "PddProyectoSgrAvance.observaciones";
    public static final String PDD_PROYECTO_SGR_AVANCE_FECHA_REPORTE = "PddProyectoSgrAvance.fechaReporte";
    public static final String PDD_PROYECTO_SGR_AVANCE_ID_PROY_SGR = "PddProyectoSgrAvance.idProySgr";

    /**
     * Nombres campos tabla PddMetaResultadoSeg
     */
    public static final String PDD_META_RESULTADO_SEG_FECHA_REPORTE = "PddMetaResultadoSeg.fechaReporte";
    public static final String PDD_META_RESULTADO_SEG_MAGNITUD = "PddMetaResultadoSeg.magnitud";
    public static final String PDD_META_RESULTADO_SEG_AVANCE = "PddMetaResultadoSeg.avance";
    public static final String PDD_META_RESULTADO_SEG_ANALISIS = "PddMetaResultadoSeg.analisis";
    public static final String PDD_META_RESULTADO_SEG_ID_META_RESULTADO = "PddMetaResultadoSeg.idMetaResultado";

    /**
     * Nombres campos tabla PddMrIndicadorSeg
     */
    public static final String PDD_MR_INDICADOR_SEG_FECHA_REGISTRO = "PddMrIndicadorSeg.fechaRegistro";
    public static final String PDD_MR_INDICADOR_SEG_FECHA_SEGUIMIENTO = "PddMrIndicadorSeg.fechaSeguimiento";
    public static final String PDD_MR_INDICADOR_SEG_PROGRAMACION = "PddMrIndicadorSeg.programacion";
    public static final String PDD_MR_INDICADOR_SEG_EJECUCION_ACUMULADA = "PddMrIndicadorSeg.ejecucionAcumulada";
    public static final String PDD_MR_INDICADOR_SEG_OBSERVACIONES = "PddMrIndicadorSeg.observaciones";
    public static final String PDD_MR_INDICADOR_SEG_ID_IND_MR = "PddMrIndicadorSeg.idIndMR";

    /**
     * Nombre campos tabla BpProyectoInversion
     */
    public static final String BP_PROYECTO_INVERSION_ID_PROYECTO_INVERSION = "BpProyectoInversion.idProyInversion";
    public static final String BP_PROYECTO_INVERSION_PROYECTOS_CONCATENADOS = "BpProyectoInversion.proyectosConcatenados";
    public static final String BP_PROYECTO_INVERSION_CODIGO_PROYECTO = "BpProyectoInversion.codigo";
    public static final String BP_PROYECTO_INVERSION_NOMBRE_PROYECTO = "BpProyectoInversion.nombre";
    public static final String BP_PROYECTO_INVERSION_CODIGO_PROYECTO_BPIN = "BpProyectoInversion.codigoBpin";
    public static final String BP_PROYECTO_INVERSION_NOMBRE_PROYECTO_BPIN = "BpProyectoInversion.nombreBpin";
    public static final String BP_PROYECTO_INVERSION_ID_LS_ETAPA = "BpProyectoInversion.idLsEtapa";
    public static final String BP_PROYECTO_INVERSION_ID_LS_ESTADO = "BpProyectoInversion.idLsEstado";
    public static final String BP_PROYECTO_INVERSION_BLOQUEO = "BpProyectoInversion.bloqueo";
    public static final String BP_PROYECTO_INVERSION_NOMBRE_PROYECTO_POAI = "BpProyectoInversion.nombrePoai";
    public static final String BP_PROYECTO_INVERSION_CODIGO_ENTIDAD = "BpProyectoInversion.codigoEntidad";
    public static final String BP_PROYECTO_INVERSION_TIPOS = "BpProyectoInversion.tipos";
    public static final String BP_PROYECTO_INVERSION_ENFOQUE_GENERO = "BpProyectoInversion.enfoqueGenero";
    public static final String BP_PROYECTO_INVERSION_ID_PLAN_DESARROLLO_DISTRITAL = "BpProyectoInversion.idPlanDesarrolloDistrital";
    public static final String BP_PROYECTO_INVERSION_ID_PLAN_DESARROLLO = "BpProyectoInversion.idPlanDesarrollo";
    public static final String BP_PROYECTO_INVERSION_VIGENCIA = "BpProyectoInversion.vigencia";
    public static final String BP_PROYECTO_INVERSION_ID_POAI_PROYECTO = "BpProyectoInversion.idPOAIProyecto";

    /**
     * Nombre de campos de la tabla: SPDD_BP_PROYECTO_INVERSION
     */
    public static final String SPDD_BP_PROYECTO_INVERSION_NOMBRE_GERENTE = "BpProyectoInversion.nombreGerente";
    public static final String SPDD_BP_PROYECTO_INVERSION_CORREO = "BpProyectoInversion.correo";
    public static final String SPDD_BP_PROYECTO_INVERSION_TELEFONO = "BpProyectoInversion.telefono";
    public static final String SPDD_BP_PROYECTO_INVERSION_CARGO = "BpProyectoInversion.cargo";
    public static final String SPDD_BP_PROYECTO_INVERSION_AREA = "BpProyectoInversion.area";

    /**
     * Nombre campos tabla PaPOAIProyecto
     */

    public static final String PA_POAI_PROYECTO_ID_PROY_INVERSION = "PaPOAIProyecto.idProyInversion";
    public static final String PA_POAI_PROYECTO_VIGENCIA = "PaPOAIProyecto.vigencia";
    public static final String PA_POAI_PROYECTO_ESTADO = "PaPOAIProyecto.estado";
    public static final String PA_POAI_PROYECTO_ID_POAI_PROYECTO = "PaPOAIProyecto.idPOAIProyecto";

    /**
     * Nombres campos tabla BpProyInvAporte
     */
    public static final String BP_PROY_INV_APORTE_ID_PROY_INV_APORTE = "BpProyInvAporte.idProyAporte";
    public static final String BP_PROY_INV_APORTE_ID_PROY_INVERSION = "BpProyInvAporte.idProyInversion";
    public static final String BP_PROY_INV_APORTE_ID_APORTE = "BpProyInvAporte.idAporte";
    public static final String BP_PROY_INV_APORTE_IDS_APORTES = "BpProyInvAporte.idsAportes";

    /**
     * Nombres campso tabla BpProyInvInciativa
     */
    public static final String BP_PROY_INV_INICIATIVA_ID_PROY_INVERSION = "BpProyInvIniciativa.idProyInversion";

    /**
     * Nombres campos tabla BpAporteCiudadano
     */
    public static final String BP_APORTE_CIUDADANO_ID_APORTE = "BpAporteCiudadano.idAporte";
    public static final String BP_APORTE_CIUDADANO_CONSECUTIVO = "BpAporteCiudadano.consecutivo";
    public static final String BP_APORTE_CIUDADANO_ACCION = "BpAporteCiudadano.accion";
    public static final String BP_APORTE_CIUDADANO_FUENTE = "BpAporteCiudadano.fuente";
    public static final String BP_APORTE_CIUDADANO_ID_NIVEL_ATRIBUTO_PDD = "BpAporteCiudadano.idNivelAtributoPdd";
    public static final String BP_APORTE_CIUDADANO_ID_ARCHIVO = "BpAporteCiudadano.idArchivo";

    /**
     * Nombres campos de tabla BpProyInvPolitica
     */
    public static final String BP_PROY_INV_POLITICA_ID_PROY_POLITICA = "BpProyInvPolitica.idProyPolitica";
    public static final String BP_PROY_INV_POLITICA_ID_POL_PUB = "BpProyInvPolitica.idPolPub";
    public static final String BP_PROY_INV_POLITICA_ID_PROY_INVERSION = "BpProyInvPolitica.idProyInversion";

    /**
     * Nombres campos de la tabla BpProyInvLinea
     */
    public static final String BP_PROY_INV_LINEA_ID_PROY_LINEA = "BpProyInvLinea.idProyLinea";
    public static final String BP_PROY_INV_LINEA_ID_LINEA_INVERSION = "BpProyInvLinea.idLineaInversion";
    public static final String BP_PROY_INV_LINEA_ID_PROY_INVERSION = "BpProyInvLinea.idProyInversion";

    /**
     * Nombres campos de la tabla BpProyInvPmr
     */
    public static final String BP_PROY_INV_PMR_ID_PRY_PMR = "BpProyInvPmr.idProyPmr";
    public static final String BP_PROY_INV_PMR_ID_IND_MR = "BpProyInvPmr.idIndMr";
    public static final String BP_PROY_INV_PMR_ID_PROY_INVERSION = "BpProyInvPmr.idProyInversion";

    /**
     * Nombres campos de la tabla BpProyInvObraPot
     */
    public static final String BP_PROY_INV_OBRA_POT_ID_PI_OBRA_POT = "BpProyInvObraPot.idPiObraPot";
    public static final String BP_PROY_INV_OBRA_POT_ID_PROY_INVERSION = "BpProyInvObraPot.idProyInversion";
    public static final String BP_PROY_INV_OBRA_POT_ID_OBRA_POT = "BpProyInvObraPot.idObraProyPot";

    /**
     * Nombres campos de la tabla BpProyInvPreguntaVia
     */
    public static final String BP_PROY_INV_ID_PROY_INVERSION = "BpProyInvPreguntaVia.idProyInversion";

    /**
     * Nombres campos de la tabla BpProyInvEspecif
     */
    public static final String BP_PROY_INV_ESPECIF_ID_PROY_OBJ_ESPECIF = "BpProyInvEspecif.idProyObjEspecif";
    public static final String BP_PROY_INV_ESPECIF_ESPECIFICO = "BpProyInvEspecif.especifico";
    public static final String BP_PROY_INV_ESPECIF_ID_PROY_INVERSION = "BpProyInvEspecif.idProyInversion";

    /**
     * Nombres campos de la tabla BpProyInvMetaPlan
     */
    public static final String BP_PROY_INV_META_PLAN_ID_PROY_META_PLAN = "BpProyInvMetaPlan.idProyMetaPlan";
    public static final String BP_PROY_INV_META_PLAN_ID_PROY_OBJ_ESPECIF = "BpProyInvMetaPlan.idProyObjEspecif";
    public static final String BP_PROY_INV_META_PLAN_ID_META_PRODUCTO = "BpProyInvMetaPlan.idMetaProducto";

    /**
     * Nombres campos de la tabla BpProyInvProducto
     */
    public static final String BP_PROY_INV_PRODUCTO_ID_PRODUCTO = "BpProyInvProducto.idProducto";
    public static final String BP_PROY_INV_PRODUCTO_MAGNITUD = "BpProyInvProducto.magnitud";
    public static final String BP_PROY_INV_PRODUCTO_ID_LS_DENOMINCION = "BpProyInvProducto.idLsDenominacion";
    public static final String BP_PROY_INV_PRODUCTO_ID_PROY_META_PLAN = "BpProyInvProducto.idProyMetaPlan";

    /**
     * Nombres campos de la tabla BpProyInvActividad
     */
    public static final String BP_PROY_INV_ACTIVIDAD_ID_ACTIVIDAD = "BpProyInvActividad.idActividad";
    public static final String BP_PROY_INV_ACTIVIDAD_CONSECUTIVO = "BpProyInvActividad.consecutivo";
    public static final String BP_PROY_INV_ACTIVIDAD_PROCESO = "BpProyInvActividad.proceso";
    public static final String BP_PROY_INV_ACTIVIDAD_MAGNITUD = "BpProyInvActividad.magnitud";
    public static final String BP_PROY_INV_ACTIVIDAD_DESCRIPCION = "BpProyInvActividad.descripcion";
    public static final String BP_PROY_INV_ACTIVIDAD_LINEA_BASE = "BpProyInvActividad.lineaBase";
    public static final String BP_PROY_INV_ACTIVIDAD_JUSTIFICACION = "BpProyInvActividad.justificacion";
    public static final String BP_PROY_INV_ACTIVIDAD_ID_LS_ESTADO = "BpProyInvActividad.idLsEstado";
    public static final String BP_PROY_INV_ACTIVIDAD_ID_LS_UNIDAD_MEDIDA = "BpProyInvActividad.idLsUnidadMedida";
    public static final String BP_PROY_INV_ACTIVIDAD_ID_PRODUCTO = "BpProyInvActividad.idProducto";

    /**
     * Nombre campos tabla BpIniciativaCiudadana
     */
    public static final String BP_INICIATIVA_CIUDADANA_ID_INICIATIVA = "BpIniciativaCiudadana.idIniciativa";
    public static final String BP_INICIATIVA_CIUDADANA_CODIGO = "BpIniciativaCiudadana.codigo";
    public static final String BP_INICIATIVA_CIUDADANA_FECHA_CODIGO = "BpIniciativaCiudadana.fechaCodigo";
    public static final String BP_INICIATIVA_CIUDADANA_RADICADO = "BpIniciativaCiudadana.radicado";
    public static final String BP_INICIATIVA_CIUDADANA_NUMERO_RADICADO = "BpIniciativaCiudadana.numeroRad";
    public static final String BP_INICIATIVA_CIUDADANA_FECHA_RADICADO = "BpIniciativaCiudadana.fechaRad";
    public static final String BP_INICIATIVA_CIUDADANA_NOMBRE = "BpIniciativaCiudadana.nombre";
    public static final String BP_INICIATIVA_CIUDADANA_APLICA_LINEA = "BpIniciativaCiudadana.aplicaLinea";
    public static final String BP_INICIATIVA_CIUDADANA_ID_PLAN_DESAROLLO = "BpIniciativaCiudadana.idPlanDesarrollo";
    public static final String BP_INICIATIVA_CIUDADANA_PROBLEMATICA = "BpIniciativaCiudadana.problematica";
    public static final String BP_INICIATIVA_CIUDADANA_TOTAL_POBLACION = "BpIniciativaCiudadana.totalPoblacion";
    public static final String BP_INICIATIVA_CIUDADANA_ALTERNATIVA_SOLUCION = "BpIniciativaCiudadana.alternativaSolucion";
    public static final String BP_INICIATIVA_CIUDADANA_NOMBRE_PROP = "BpIniciativaCiudadana.nombreProp";
    public static final String BP_INICIATIVA_CIUDADANA_TELEFONO_PROP = "BpIniciativaCiudadana.telefonoProp";
    public static final String BP_INICIATIVA_CIUDADANA_IDENTIFICACION_PROP = "BpIniciativaCiudadana.identificacionProp";
    public static final String BP_INICIATIVA_CIUDADANA_EMAIL_PROP = "BpIniciativaCiudadana.emailProp";
    public static final String BP_INICIATIVA_CIUDADANA_OBSERVACION = "BpIniciativaCiudadana.observacion";
    public static final String BP_INICIATIVA_CIUDADANA_ID_LS_ORIGEN = "BpIniciativaCiudadana.idLsOrigen";
    public static final String BP_INICIATIVA_CIUDADANA_ID_LS_ESTADO_INICIA = "BpIniciativaCiudadana.idLsEstadoInicia";
    public static final String BP_INICIATIVA_CIUDADANA_ID_LC_LINEA_INV = "BpIniciativaCiudadana.idLcLineaInv";
    public static final String BP_INICIATIVA_CIUDADANA_ID_LC_TERRITORIALIZACION_UPR = "BpIniciativaCiudadana.idLcTerritorializacionUpr";
    public static final String BP_INICIATIVA_CIUDADANA_ID_LC_TERRITORIALIZACION_UPZ = "BpIniciativaCiudadana.idLcTerritorializacionUpz";
    public static final String BP_INICIATIVA_CIUDADANA_CODIGO_ENTIDAD = "BpIniciativaCiudadana.codigoEntidad";
    public static final String BP_INICIATIVA_CIUDADANA_GRUPOS_ETARIOS = "BpIniciativaCiudadana.grupoEtario";
    public static final String BP_INICIATIVA_CIUDADANA_CONDICION_POBLACIONAL = "BpIniciativaCiudadana.condicionPoblacional";

    /**
     * Nombres campos tabla BpProyInvViabilidad
     */
    public static final String BP_PROY_INV_VIABILIDAD_ID_VIABILIDAD = "BpProyInvViabilidad.idViabilidad";
    public static final String BP_PROY_INV_VIABILIDAD_SUSTENTACION = "BpProyInvViabilidad.sustentacion";
    public static final String BP_PROY_INV_VIABILIDAD_OBSERVACION = "BpProyInvViabilidad.observacion";
    public static final String BP_PROY_INV_VIABILIDAD_NOMBRE = "BpProyInvViabilidad.nombre";
    public static final String BP_PROY_INV_VIABILIDAD_CARGO = "BpProyInvViabilidad.cargo";
    public static final String BP_PROY_INV_VIABILIDAD_TELEFONO = "BpProyInvViabilidad.telefono";
    public static final String BP_PROY_INV_VIABILIDAD_CORREO = "BpProyInvViabilidad.correo";
    public static final String BP_PROY_INV_VIABILIDAD_AREA = "BpProyInvViabilidad.area";
    public static final String BP_PROY_INV_VIABILIDAD_FECHA = "BpProyInvViabilidad.fecha";
    public static final String BP_PROY_INV_VIABILIDAD_ID_PROY_INVERSION = "BpProyInvViabilidad.idProyInversion";

    /**
     * Nombre campos tabla BpPoryInvFileResp
     */
    public static final String BP_PROY_INV_FILE_RESP_ID_VIA_RESP = "BpPoryInvFileResp.idViabResp";
    public static final String BP_PROY_INV_FILE_RESP_CONSECUTIVO = "BpPoryInvFileResp.consecutivo";
    public static final String BP_PROY_INV_FILE_RESP_NOMBRE = "BpPoryInvFileResp.nombre";
    public static final String BP_PROY_INV_FILE_RESP_REALIZADO = "BpPoryInvFileResp.realizado";
    public static final String BP_PROY_INV_FILE_RESP_FECHA = "BpPoryInvFileResp.fecha";
    public static final String BP_PROY_INV_FILE_RESP_ID_ARCH_UCM = "BpPoryInvFileResp.idArchUcm";
    public static final String BP_PROY_INV_FILE_RESP_ID_PROY_INVERSION = "BpPoryInvFileResp.idProyInversion";
    public static final String BP_PROY_INV_FILE_RESP_PESO = "BpPoryInvFileResp.peso";
    public static final String BP_PROY_INV_FILE_RESP_RUTA_TEMPORAL = "BpPoryInvFileResp.rutaTemporal";
    public static final String BP_PROY_INV_FILE_RESP_VERSION = "BpPoryInvFileResp.version";

    /**
     * Nombre campos tabla PaActUbiEtarioGrupo
     */
    public static final String PA_ACT_UBI_ETARIO_GRUPO_ID_ET_GRUPO = "PaActUbiEtarioGrupo.idEtGrupo";
    public static final String PA_ACT_UBI_ETARIO_GRUPO_ID_UBI_ETARIO = "PaActUbiEtarioGrupo.idUbiEtario";
    public static final String PA_ACT_UBI_ETARIO_GRUPO_ID_ETNICO = "PaActUbiEtarioGrupo.idEtnico";

    /**
     * Nombre campos tabla PaAfsPlanApertura
     */
    public static final String PA_AFS_PLAN_APERTURA_ID_PLAN_DESARROLLO = "PaAfsPlanApertura.idPlanificacion.idPlanDesarrollo";
    public static final String PA_AFS_PLAN_APERTURA_VIGENCIA = "PaAfsPlanApertura.idPlanificacion.vigencia";
    public static final String PA_AFS_PLAN_APERTURA_CODIGO_ENTIDAD = "PaAfsPlanApertura.codigoEntidad";

    /**
     * Nombre campos tabla PaAfsPlanValidacion
     */
    public static final String PA_AFS_PLAN_VALIDACION_VALIDADO = "PaAfsPlanValidacion.validado";
    public static final String PA_AFS_PLAN_VALIDACION_OBSERVACIONES = "PaAfsPlanValidacion.observaciones";
    public static final String PA_AFS_PLAN_VALIDACION_CODIGO_ENTIDAD = "PaAfsPlanValidacion.codigoEntidad";
    public static final String PA_AFS_PLAN_VALIDACION_ID_VALIDACION = "PaAfsPlanValidacion.idValidacion";
    public static final String PA_AFS_PLAN_VALIDACION_ID_PLANIFICACION = "PaAfsPlanValidacion.idPlanificacion.idPlanificacion";

    /**
     * Nombre campos tabla PaAfsPOAIGlobal
     */
    public static final String PA_AFS_POAI_GLOBAL_ID_PA_POAI = "PaAfsPOAIGlobal.idPaPOAI";
    public static final String PA_AFS_POAI_GLOBAL_CODIGO_ENTIDAD = "PaAfsPOAIGlobal.codigoEntidad";
    public static final String PA_AFS_POAI_GLOBAL_ID_POAI_GLOBAL = "PaAfsPOAIGlobal.idPOAIGlobal";
    public static final String PA_AFS_POAI_GLOBAL_CUOTA_POAI = "PaAfsPOAIGlobal.cuotaPOAI";
//	public static final String PA_AFS_POAI_GLOBAL_VIGENCIA = "PaAfsPOAIGlobal.vigencia";
//	public static final String PA_AFS_POAI_GLOBAL_IDPLANDESARROLLO = "PaAfsPOAIGlobal.idPlanDesarrollo";

    /**
     * Nombres campos tabla PaProyInvAsociado
     */
    public static final String PA_PROY_INV_ASOCIADO_VERSION = "PaProyInvAsociado.version";
    public static final String PA_PROY_INV_ASOCIADO_VIGENCIA = "PaProyInvAsociado.vigencia";
    public static final String PA_PROY_INV_ASOCIADO_CODIGO = "PaProyInvAsociado.codigo";
    public static final String PA_PROY_INV_ASOCIADO_IDPROYINVERSION = "PaProyInvAsociado.idProyInversion";
    public static final String PA_PROY_INV_ASOCIADO_CODIGOENTIDAD = "PaProyInvAsociado.codigoEntidad";
    public static final String PA_PROY_INV_ASOCIADO_IDPLANDESARROLLO = "PaProyInvAsociado.idPlanDesarrollo";

    /**
     * Nombre campos tabla PddIndicador
     */
    public static final String PDD_INDICADOR_ID_INDICADOR = "PddIndicador.idIndicador";
    public static final String PDD_INDICADOR_NOMBRE = "PddIndicador.nombre";
    public static final String PDD_INDICADOR_TIPO = "PddIndicador.tipo";
    public static final String PDD_INDICADOR_LINEA_BASE_DESC = "PddIndicador.lineaBaseDesc";
    public static final String PDD_INDICADOR_FUENTE = "PddIndicador.fuente";
    public static final String PDD_INDICADOR_YEAR_LINEA_BASE = "PddIndicador.yearLineaBase";
    public static final String PDD_INDICADOR_INFORMACION_SOPORTE = "PddIndicador.informacionSoporte";

    /**
     * Nombres campos tabla Compromiso Estrategico
     */
    public static final String COMPROMISO_ESTRATEGICO_ID_COMPROMISO = "CompromisoEstrategico.idCompromiso";
    public static final String COMPROMISO_ESTRATEGICO_ESTADO = "CompromisoEstrategico.estado";
    public static final String COMPROMISO_ESTRATEGICO_IDLSESTRATEGICO = "CompromisoEstrategico.idLsEstrategico";
    public static final String COMPROMISO_ESTRATEGICO_IDLSTEMATICA = "CompromisoEstrategico.idLsTematica";

    /**
     * Nombres de campos tabla PDD
     */
    public static final String PDD_ID_PLAN_DESARROLLO = "Pdd.idPlanDesarrollo";
    public static final String PDD_NOMBRE_PLAN = "Pdd.nombrePlan";
    public static final String PDD_SIGLA_PLAN = "Pdd.siglaPlan";
    public static final String PDD_ACTO_ADMINISTRATIVO = "Pdd.actoAdministrativo";
    public static final String PDD_FECHA_ACTO = "Pdd.fechaActo";
    public static final String PDD_YEAR_INICIO = "Pdd.yearInicio";
    public static final String PDD_NOMBRE_ALCALDE = "Pdd.nombreAlcalde";
    public static final String PDD_CORREO_ALCALDE = "Pdd.correoAlcalde";
    public static final String PDD_PROGRAMA_GOBIERNO = "Pdd.programaGobierno";
    public static final String PDD_YEAR_FINAL = "Pdd.yearFinal";
    public static final String PDD_VERSION = "Pdd.version";
    public static final String PDD_IDLSADOPTADO = "Pdd.idLsAdoptado";
    public static final String PDD_IDLSAVANCESGR = "Pdd.idLsAvanceSgr";
    public static final String PDD_IDESTADOPLAN = "Pdd.idLsEstadoPlan";
    public static final String PDD_IDLSNIVELES = "Pdd.idLsNiveles";

    /**
     * Nombres de campos tabla PDD_NIVEL
     */
    public static final String PDD_NIVEL_ID_PDD_NIVEL = "PddNivel.idPddNivel";
    public static final String PDD_NIVEL_CODIGO_NIVEL = "PddNivel.codNivel";
    public static final String PDD_NIVEL_DESCRIPCION = "PddNivel.descripcion";
    public static final String PDD_NIVEL_OBLIGATORIO_PDL = "PddNivel.obligatorioPdl";
    public static final String PDD_NIVEL_ID_PLAN_DESARROLLO = "PddNivel.idPlanDesarrollo";

    /**
     * Nombres de campos tabla PDD_NIVEL_ATRIBUTO
     */
    public static final String PDD_NIVEL_ATRIBUTO_ID_ATRIBUTO = "PddNivelAtributo.idAtributo";
    public static final String PDD_NIVEL_ATRIBUTO_NUMERO = "PddNivelAtributo.numero";
    public static final String PDD_NIVEL_ATRIBUTO_DENOMINACION = "PddNivelAtributo.denominacion";
    public static final String PDD_NIVEL_ATRIBUTO_PONDERACION = "PddNivelAtributo.ponderacion";
    public static final String PDD_NIVEL_ATRIBUTO_NOMBRE_GERENTE = "PddNivelAtributo.nombreGerente";
    public static final String PDD_NIVEL_ATRIBUTO_CORREO_GERENTE = "PddNivelAtributo.correoGerente";
    public static final String PDD_NIVEL_ATRIBUTO_ID_LS_GENERO_GERENTE = "PddNivelAtributo.idLsGeneroGerente";
    public static final String PDD_NIVEL_ATRIBUTO_ID_PDD_NIVEL = "PddNivelAtributo.idPddNivel";
    public static final String PDD_NIVEL_ATRIBUTO_ID_ATRIBUTO_PADRE = "PddNivelAtributo.idAtributoPadre";
    public static final String PDD_NIVEL_ATRIBUTO_PROYECTO_ESTRATEGICO = "PddNivelAtributo.proyectoEstrategico";

    /**
     * Nombres de campos tabla PDL_NIVEL_ATRIBUTO
     */
    public static final String PDL_NIVEL_ATRIBUTO_ID_ATRIBUTO = "PdlNivelAtributo.idAtributo";
    public static final String PDL_NIVEL_ATRIBUTO_NUMERO = "PdlNivelAtributo.numero";
    public static final String PDL_NIVEL_ATRIBUTO_DENOMINACION = "PdlNivelAtributo.denominacion";
    public static final String PDL_NIVEL_ATRIBUTO_PONDERACION = "PdlNivelAtributo.ponderacion";
    public static final String PDL_NIVEL_ATRIBUTO_NOMBRE_GERENTE = "PdlNivelAtributo.nombreGerente";
    public static final String PDL_NIVEL_ATRIBUTO_CORREO_GERENTE = "PdlNivelAtributo.correoGerente";
    public static final String PDL_NIVEL_ATRIBUTO_ID_LS_GENERO_GERENTE = "PdlNivelAtributo.idLsGeneroGerente";
    public static final String PDL_NIVEL_ATRIBUTO_ID_PDD_NIVEL = "PdlNivelAtributo.idPddNivel";
    public static final String PDL_NIVEL_ATRIBUTO_ID_ATRIBUTO_PADRE = "PdlNivelAtributo.idAtributoPadre";
    public static final String PDL_NIVEL_ATRIBUTO_PROYECTO_ESTRATEGICO = "PdlNivelAtributo.proyectoEstrategico";

    /**
     * Nombre de campos tabla PDD_META
     */
    public static final String PDD_META_ID_META = "PddMeta.idMeta";
    public static final String PDD_META_ID_ESPECIFICO = "PddMeta.idEspecifico";
    public static final String PDD_META_ID_TIPO_META_LS = "PddMeta.idTipoMetaLs";
    public static final String PDD_META_MAGNITUD = "PddMeta.magnitud";
    public static final String PDD_META_META = "PddMeta.meta";

    /**
     * Nombre de campos tabla PDD_PROBLEMATICA
     */
    public static final String PDD_PROBLEMATICA_ID_PROBLEMATICA = "PddProblematica.idProblematica";
    public static final String PDD_PROBLEMATICA_ID_COMPROMISO = "PddProblematica.idCompromiso";
    public static final String PDD_PROBLEMATICA_PROBLEMATICA = "PddProblematica.problematica";
    public static final String PDD_PROBLEMATICA_DESCRIPCION = "PddProblematica.descripcion";
    public static final String PDD_PROBLEMATICA_ID_LS_LOCALIZACION = "PddProblematica.idLsLocalizacion";
    public static final String PDD_PROBLEMATICA_ID_LS_SUBLOCALIZACION = "PddProblematica.idLsSublocalizacion";
    public static final String PDD_PROBLEMATICA_ID_LZ_UPZ_UPR = "PddProblematica.idLzUpzUpr";
    public static final String PDD_PROBLEMATICA_CAUSAS = "PddProblematica.causas";
    public static final String PDD_PROBLEMATICA_CONSECUENCIAS = "PddProblematica.consecuencias";
    public static final String PDD_PROBLEMATICA_OBJETIVO = "PddProblematica.objetivo";

    /**
     * Nombres de campos tabla PDD_OBRA_CONCRETA
     */
    public static final String PDD_OBRA_CONCRETA_ID_CONCRETA = "PddObraConcreta.idConcreta";
    public static final String PDD_OBRA_CONCRETA_ID_META = "PddObraConcreta.idMeta";
    public static final String PDD_OBRA_CONCRETA_OBRA_CONCRETA = "PddObraConcreta.obraConcreta";

    /**
     * Nombres de campos tabla PDD_PBR_POBLACION
     */
    public static final String PDD_PBR_POBLACION_ID_POBLACION = "PddPbrPoblacion.idPoblacion";
    public static final String PDD_PBR_POBLACION_DESCRIPCION = "PddPbrPoblacion.descripcion";
    public static final String PDD_PBR_POBLACION_ID_PROBLEMATICA = "PddPbrPoblacion.idProblematica";

    /**
     * Nombres de campos de tabla PDD_PRB_INDICADOR
     */
    public static final String PDD_PRB_INDICADOR_ID_PROB_IND = "PddPrbIndicador.idProbInd";
    public static final String PDD_PRB_INDICADOR_ID_INDICADOR = "PddPrbIndicador.idIndicador";
    public static final String PDD_PRB_INDICADOR_ID_PROBLEMATICA = "PddPrbIndicador.idProblematica";
    public static final String PDD_PRB_INDICADOR_NOMBRE = "PddPrbIndicador.idIndicador.nombre";
    public static final String PDD_PRB_INDICADOR_LINEA_BASE = "PddPrbIndicador.idIndicador.lineaBaseDesc";
    public static final String PDD_PRB_INDICADOR_FUENTE = "PddPrbIndicador.idIndicador.fuente";
    public static final String PDD_PRB_INDICADOR_YEAR_LINEA_BASE = "PddPrbIndicador.idIndicador.yearLineaBase";
    public static final String PDD_PRB_INDICADOR_ORIGEN = "PddPrbIndicador.idIndicador.origen";

    /**
     * Nombre de campos de la tabla SPDD_POT
     */

    public static final String IP_POT_ID_POT = "Pot.idPot";
    public static final String IP_POT_CODIGO_POT = "Pot.codigoPot";
    public static final String IP_POT_ACTO_ADMINISTRATIVO = "Pot.actoAdministrativo";
    public static final String IP_POT_YEAR_INICIO = "Pot.yearInicio";
    public static final String IP_POT_YEAR_FIN = "Pot.yearFin";
    public static final String IP_POT_ID_LS_ADOPTADO = "Pot.idLsAdoptado";
    public static final String IP_POT_FECHA = "Pot.fecha";
    public static final String IP_POT_ESTADO = "Pot.estado";
    public static final String IP_POT_URL = "Pot.url";
    public static final String IP_POT_NOMBRE = "Pot.nombre";

    /**
     * Nombre de campos de la tabla PotObra
     */
    public static final String POT_OBRA_ID_OBRA_PROY_POT = "PotObra.idObraProyPot";
    public static final String POT_OBRA_CODIGO = "PotObra.codigo";
    public static final String POT_OBRA_OBRA = "PotObra.obra";
    public static final String POT_OBRA_ID_LS_PLAZO = "PotObra.idLsPlazo";
    public static final String POT_OBRA_ID_NIVEL_POT = "PotObra.idNivelPot";
    public static final String POT_OBRA_CODIGO_ENTIDAD_CONCATENADOS = "PotObra.codigoEntidadConcatenados";

    /**
     * Nombre de campos de la tabla BpProyInvPoblacion
     */
    public static final String BP_PROY_INV_POBLACION_NUMERO = "BpProyInvPoblacion.numero";
    public static final String BP_PROY_INV_POBLACION_ID_POBLACION = "BpProyInvPoblacion.idPoblacion";
    public static final String BP_PROY_INV_POBLACION_DESCRIPCION = "BpProyInvPoblacion.descripcion";
    public static final String BP_PROY_INV_POBLACION_ID_PROYECTO_INVERSION = "BpProyInvPoblacion.idProyInversion.idProyInversion";
    public static final String BP_PROY_INV_POBLACION_ID_LS_ETARIO = "BpProyInvPoblacion.idLsEtario.idArgumento";

    /**
     * Nombre de campos de la tabla BpProyInvEtnico
     */
    public static final String BP_PROY_INV_ETNICO_ID = "BpProyInvEtnico.idEtnico";
    public static final String BP_PROY_INV_ETNICO_NUMERO = "BpProyInvEtnico.numero";
    public static final String BP_PROY_INV_ETNICO_DESCRIPCION = "BpProyInvEtnico.descripcion";
    public static final String BP_PROY_INV_ETNICO_ID_PROYECTO_INVERSION = "BpProyInvEtnico.idProyInversion.idProyInversion";
    public static final String BP_PROY_INV_ETNICO_ID_LS_ETNICO = "BpProyInvEtnico.idLsEtnico.idArgumento";
    public static final String BP_PROY_INV_ETNICO_ID_POBLACION = "BpProyInvEtnico.idPoblacion.idPoblacion";

    /**
     * Nombre de campos de la tabla PotInstrumento
     */
    public static final String POT_INSTRUMENTO_ID_INSTRUMENTO_POT = "PotInstrumento.idInstrumentoPot";
    public static final String POT_INSTRUMENTO_CODIGO = "PotInstrumento.codigo";
    public static final String POT_INSTRUMENTO_DENOMINACION = "PotInstrumento.denominacion";
    public static final String POT_INSTRUMENTO_ID_POT = "PotInstrumento.idPot";
    public static final String POT_INSTRUMENTO_ID_LS_NIVEL_INST = "PotIntrumento.idLsNivelInst";

    /**
     * Nombre de campos de la tabla SPDD_POT_RAMA
     */

    public static final String IP_RAMA_ID_RAMA_POT = "PotRama.idRamaPot";
    public static final String IP_RAMA_NUMERO_RAMA_POT = "PotRama.numeroRama";
    public static final String IP_RAMA_ID_POT = "PotRama.idPot";

    /**
     * Nombre de campos de la tabla SPDD_POT_NIVEL
     */

    public static final String IP_POT_NIVEL_ID_NIVEL = "PotNivel.idNivelPot";
    public static final String IP_POT_NIVEL_NUMERO_NIVEL = "PotNivel.numeroNivel";
    public static final String IP_POT_NIVEL_DESCRIPCION = "PotNivel.descripcion";
    public static final String IP_POT_NIVEL_ID_NIVEL_PADRE = "PotNivel.idNivelPadre";
    public static final String IP_POT_NIVEL_ID_RAMA_POT = "PotNivel.idRamaPot";
    /**
     * Nombres de campos tabla PDL
     */
    public static final String PDL_ID_PLAN_LOCAL = "Pdl.idPlanLocal";
    public static final String PDL_NOMBRE_PLAN = "Pdl.nombrePlan";
    public static final String PDL_URL_PLAN = "Pdl.urlPlan";
    public static final String PDL_IDLSADOPTADO = "Pdl.idLsAdoptado";
    public static final String PDL_ACTO_ADMINISTRATIVO = "Pdl.actoAdministrativo";
    public static final String PDL_FECHA_ACTO = "Pdl.fechaActo";
    public static final String PDL_YEAR_INICIO = "Pdl.yearInicio";
    public static final String PDL_NOMBRE_ALCALDE = "Pdl.nombreAlcaldeLocal";
    public static final String PDL_CORREO_ALCALDE = "Pdl.correoAlcaldeLocal";
    public static final String PDL_YEAR_FINAL = "Pdl.yearFinal";
    public static final String PDL_ID_PLAN_DESARROLLO = "Pdl.idPlanDesarrollo";
    public static final String PDL_CODIGO_ENTIDAD = "Pdl.codigoEntidad";

    /**
     * Nombres de campos tabla PDL NIVEL
     */
    public static final String PDL_NIVEL_ID_PDL_NIVEL = "PdlNivel.idPdlNivel";
    public static final String PDL_NIVEL_CODIGO_NIVEL = "PdlNivel.codNivel";
    public static final String PDL_NIVEL_DESCRIPCION = "PdlNivel.descripcion";
    public static final String PDL_NIVEL_ID_PLAN_LOCAL = "PdlNivel.idPlanLocal";

    /**
     * Nombre de campos tabla PDD META PRODUCTO
     */
    public static final String PDD_META_PRODUCTO_ID_META_PRODUCTO = "PddMetaProducto.idMetaProducto";
    public static final String PDD_META_PRODUCTO_ID_META_RESULTADO = "PddMetaProducto.idMetaResultado";
    public static final String PDD_META_PRODUCTO_COMPLEMENTO = "PddMetaProducto.complemento";
    public static final String PDD_META_PRODUCTO_ES_FORMULACION = "PddMetaProducto.esFormulacion";
    public static final String PDD_META_PRODUCTO_BLOQUEAR_PPI = "PddMetaProducto.bloquearPpi";
    public static final String PDD_META_PRODUCTO_FECHA_CREACION = "PddMetaProducto.fechaCreacion";
    public static final String PDD_META_PRODUCTO_ID_LS_ESTADO = "PddMetaProducto.idLsEstado";
    public static final String PDD_META_PRODUCTO_ID_LS_TIPO_ANUALIZACION = "PddMetaProducto.idLsTipoAnualizacion";
    public static final String PDD_META_PRODUCTO_ID_LS_UNIDAD_MEDIDA = "PddMetaProducto.idLsUnidadMedida";
    public static final String PDD_META_PRODUCTO_ID_LS_VERBO = "PddMetaProducto.idLsVerbo";
    public static final String PDD_META_PRODUCTO_MAGNITUD = "PddMetaProducto.magnitud";
    public static final String PDD_META_PRODUCTO_MAGNITUD_STRING1 = "PddMetaProducto.magnitudString1";
    public static final String PDD_META_PRODUCTO_META_PDD = "PddMetaProducto.metaPdd";
    public static final String PDD_META_PRODUCTO_OBSERVACIONES = "PddMetaProducto.observaciones";
    public static final String PDD_META_PRODUCTO_PONDERACION = "PddMetaProducto.ponderacion";

    /**
     * Nombre de campos de la tabla: PddMpEntidad
     */
    public static final String PDD_MP_ENTIDAD_ID_MP_ENTIDAD = "PddMpEntidad.idMpEntidad";
    public static final String PDD_MP_ENTIDAD_CODIGO_ENTIDAD = "PddMpEntidad.codigoEntidad";
    public static final String PDD_MP_ENTIDAD_ID_META_PRODUCTO = "PddMpEntidad.idMetaProducto";
    public static final String PDD_MP_ENTIDAD_MAGNITUD = "PddMpEntidad.magnitud";
    public static final String PDD_MP_ENTIDAD_ESTADO = "PddMpEntidad.estado";

    /**
     * Nombre de campos de la tabla :
     */
    public static final String PA_ACT_UBI_ETARIO_GRUPO_PROY = "PaActUbiEtarioGrupo.idGrupoProy";
    public static final String PA_ACT_UBI_ETARIO_GRUPO_UBICETARIO = "PaActUbiEtarioGrupo.idUbiEtario";

    /**
     * Nombre de campos de la tabla : SPDD_PA_ACT_UBI_ETARIO
     */
    public static final String PA_ACT_UBI_ETARIO_ID_PA_UBICACION = "PaActUbiEtario.idPaUbicacion";
    public static final String PA_ACT_UBI_ETARIO_ID_POBLACION = "PaActUbiEtario.idPoblacion";
    public static final String PA_ACT_UBI_ETARIO_MAGNITUD = "PaActUbiEtario.magnitud";

    /**
     * Nombre de los campos de la tabla PaAfsPOAI
     */
    public static final String PA_AFS_POAI_ID_POAI_GLOBAL = "PaAfsPOAI.idPOAIGlobal";
    public static final String PA_AFS_POAI_ID_PLAN_DESARROLLO = "PaAfsPOAI.idPlanDesarrollo";
    public static final String PA_AFS_POAI_VIGENCIA = "PaAfsPOAI.vigencia";
    public static final String PA_AFS_POAI_ID_LS_ESTADO_POAI = "PaAfsPOAI.idLsEstadoPOAI";

    /**
     * Nombre de los campos de la tabla PaActUbiTransv
     */
    public static final String PA_ACT_UBI_TRANSV_ID_PA_UBICACION = "PaActUbiTransv.idPaUbicacion";
    public static final String PA_ACT_UBI_TRANSV_ID_SUBTEMA = "PaActUbiTransv.idSubtema";

    /**
     * Nombre de los campos de la tabla PaActUbiPotObraInsr
     */
    public static final String PA_ACT_UBI_POT_OBRA_INSTR_ID_UBI_OBRA = "PaActUbiPotObraInstr.idUbiObra";
    public static final String PA_ACT_UBI_POT_OBRA_INSTR_ID_PROYECTO_INSTRUMENTO = "PaActUbiPotObraInstr.idProyectoInstrumento";

    /**
     * Nombre de los campos de la tabla PaActUbiObraPot
     */
    public static final String PA_ACT_UBI_POT_OBRA_ID_PA_UBICACION = "PaActUbiPotObra.idPaUbicacion";
    public static final String PA_ACT_UBI_POT_OBRA_ID_PI_OBRA_POT = "PaActUbiPotObra.idPiObraPot";

    /**
     * Nombres de los campos de la tabla PaActUbiPolitica
     */
    public static final String PA_ACT_UBI_POLITICA_ID_PROY_POLITICA = "PaActUbiPolitica.idProyPolitica";
    public static final String PA_ACT_UBI_POLITICA_ID_PA_UBICACION = "PaActUbiPolitica.idPaUbicacion";

    /**
     * Nombres de los campos de la tabla PaActUbiEquipamento
     */
    public static final String PA_ACT_UBI_EQUIPAMENTO_ID_EQUIPAMENTO = "PaActUbiEquipamento.idEquipamento";
    public static final String PA_ACT_UBI_EQUIPAMENTO_ID_PA_UBICACION = "PaActUbiEquipamento.idPaUbicacion";

    /**
     * Nombres de los campos de la tabla EQUIPAMENTO
     */
    public static final String EQUIPAMENTO_ID_LS_SECTOR = "Equipamento.idLsSector";
    public static final String EQUIPAMENTO_ID_LS_CATEGORIA = "Equipamento.idLsCategoria";

    /**
     * Nombres de los campos obligatorios parar guardar un paIndicador
     */

    public static final String PA_INDICADOR_ID_PA_INDICADOR = "PaIndicador.idPaIndicador";
    public static final String PA_INDICADOR_ID_MP_IND_ENTIDAD = "PaIndicador.idMpIndEntidad";
    public static final String PA_INDICADOR_VIGENCIA = "PaIndicador.vigencia";
    public static final String PA_INDICADOR_ID_LS_ESTADO_PA = "PaIndicador.idLsEstadoPa";
    public static final String PA_INDICADOR_ID_LS_TIPO_ANUALIZA = "PaIndicador.idLsTipoAnualiza";
    public static final String PA_INDICADOR_ID_PLAN_DESARROLLO = "PaIndicador.idPlanDesarrollo";
    public static final String PA_INDICADOR_CODIGO_ENTIDAD = "PaIndicador.codigoEntidad";

    /**
     * Nombres de campos de la tabla : pa_activdad_asocida
     */
    public static final String PA_ACT_ASOCIADA_ID_ACTIVIDAD = "PaActividadAsociada.idActividad";
    public static final String PA_ACT_ASOCIADA_ID_LS_TIPO_PROGRAMACION = "PaActividadAsociada.idLsTipoProgr";
    public static final String PA_ACT_ASOCIADA_ID_LS_TIPO_ANUA = "PaActividadAsociada.idLsTipoAnua";
    public static final String PA_ACT_ASOCIADA_ID_LS_POBLACION = "PaActividadAsociada.idLsPoblacion";
    public static final String PA_ACT_ASOCIADA_PONDERACION = "PaActividadAsociada.ponderacion";
    public static final String PA_ACT_ASOCIADA_ID_PA_ACTIVIDAD = "PaActividadAsociada.idPaActividad";
    public static final String PA_ACT_ASOCIADA_ANIO = "PaActividadAsociada.anio";
    public static final String PA_ACT_ASOCIADA_ID_PROY_INVERSION = "PaActividadAsociada.idProyInversion";

    /**
     * Nombres de los campos de la tabla : PA_CRP_ACTIVIDAD_SEG
     */

    public static final String PA_CRP_ACTIVIDAD_SEG_ID_CRP_SEG = "paCrpActividadSeg.idCrpSeg";
    public static final String PA_CRP_ACTIVIDAD_SEG_COMPROMISOS = "paCrpActividadSeg.compromisos";
    public static final String PA_CRP_ACTIVIDAD_SEG_GIROS = "paCrpActividadSeg.giros";
    public static final String PA_CRP_ACTIVIDAD_SEG_ID_CRP = "paCrpActividadSeg.idCrp";
    public static final String PA_CRP_ACTIVIDAD_SEG_ID_PA_ACTIVIDAD = "paCrpActividadSeg.idPaActividad";

    /**
     * Nombres de campos de la tabla PaCronogramaPrograma
     */
    public static final String PA_CRONOGRAMA_PROGRAMA_ID_PROGRAMA = "PaCronogramaPrograma.idPrograma";
    public static final String PA_CRONOGRAMA_PROGRAMA_ID_TAREA = "PaCronogramaPrograma.idTarea";
    public static final String PA_CRONOGRAMA_PROGRAMA_TOTAL = "PaCronogramaPrograma.total";

    /**
     * Nombre de campos de la tabla: PddTechoHacienda
     */
    public static final String PDD_TECHO_HACIENDA_ID_TECHO = "PddTechoHacienda.idTecho";
    public static final String PDD_TECHO_HACIENDA_VIGENCIA = "PddTechoHacienda.vigencia";
    public static final String PDD_TECHO_HACIENDA_CODIGO_ENTIDAD = "PddTechoHacienda.codigoEntidad";
    public static final String PDD_TECHO_HACIENDA_ID_PLAN_DESARROLLO = "PddTechoHacienda.idPlanDesarrollo";

    /**
     * Nombre de campos de la tabla: SPDD_HisVPdd
     */
    public static final String PDD_HIS_V_PDD_ID_PLAN_DESARROLLO = "HisVPdd.idPlanDesarrollo";
    public static final String PDD_HIS_V_PDD_NOMBRE_PLAN = "HisVPdd.nombrePlan";
    public static final String PDD_HIS_V_PDD_SIGLA_PLAN = "HisVPdd.siglaPlan";
    public static final String PDD_HIS_V_PDD_ID_LS_ADOPTADO = "HisVPdd.idLsAdoptado";
    public static final String PDD_HIS_V_PDD_ACTO_ADMINISTRATIVO = "HisVPdd.actoAdministrativo";
    public static final String PDD_HIS_V_PDD_FECHA_ACTO = "HisVPdd.fechaActo";
    public static final String PDD_HIS_V_PDD_YEAR_INICIO = "HisVPdd.yearInicio";
    public static final String PDD_HIS_V_PDD_ID_LS_NIVELES = "HisVPdd.idLsNiveles";
    public static final String PDD_HIS_V_PDD_ID_LS_ESTADO_PLAN = "HisVPdd.idLsEstadoPlan";
    public static final String PDD_HIS_V_PDD_NOMBRE_ALCALDE = "HisVPdd.nombreAlcalde";
    public static final String PDD_HIS_V_PDD_CORREO_ALCALDE = "HisVPdd.correoAlcalde";
    public static final String PDD_HIS_V_PDD_PROGRAMA_GOBIERNO = "HisVPdd.programaGobierno";
    public static final String PDD_HIS_V_PDD_ID_LS_AVANCE_SGR = "HisVPdd.idLsAvanceSgr";
    public static final String PDD_HIS_V_PDD_YEAR_FINAL = "HisVPdd.yearFinal";
    public static final String PDD_HIS_V_PDD_ID_HIS_PLAN_DESARROLLO = "HisVPdd.idHisPlanDesarrollo";
    public static final String PDD_HIS_V_PDD_VERSION = "HisVPdd.version";
    public static final String PDD_ID = "Pdd.idPlanDesarrollo";
    public static final String PDD_BLOQUEO_CARGA = "Pdd.bloqueoCarga";

    /**
     * Nombre de campos de la tabla: PddMpIndicadorEntidad
     */
    public static final String PDD_MP_INDICADOR_ENTIDAD_ID_MP_IND_ENTIDAD = "PddMpIndicadorEntidad.idMpIndEntidad";
    public static final String PDD_MP_INDICADOR_ENTIDAD_CODIGO_ENTIDAD = "PddMpIndicadorEntidad.codigoEntidad";
    public static final String PDD_MP_INDICADOR_ENTIDAD_ID_META_PROD_IND = "PddMpIndicadorEntidad.idMetaProdInd";
    public static final String PDD_MP_INDICADOR_ENTIDAD_MAGNITUD = "PddMpIndicadorEntidad.magnitud";
    public static final String PDD_MP_INDICADOR_ENTIDAD_PONDERACION = "PddMpIndicadorEntidad.ponderacion";
    /**
     * Nombre de campos de la tabla: PddAjusteConcejo
     */
    public static final String PDD_AJUSTE_CONCEJO_ID_AJUSTE = "PddAjusteConcejo.idAjuste";
    public static final String PDD_AJUSTE_CONCEJO_FECHA_REGISTRO = "PddAjusteConcejo.fechaRegistro";
    public static final String PDD_AJUSTE_CONCEJO_COD_USUARIO = "PddAjusteConcejo.codUsuario";
    public static final String PDD_AJUSTE_CONCEJO_JUSTIFICACION = "PddAjusteConcejo.justificacion";
    public static final String PDD_AJUSTE_CONCEJO_ID_PLAN_DESARROLLO = "PddAjusteConcejo.idPlanDesarrollo";

    /**
     * Nombre de campos de la tabla: PddTemaTransversal
     */
    public static final String PDD_TEMA_TRANSVERSAL_ID_TEMA = "PddTemaTransversal.idTema";
    public static final String PDD_TEMA_TRANSVERSAL_DESCRIPCION = "PddTemaTransversal.descripcion";
    public static final String PDD_TEMA_TRANSVERSAL_ID_PLAN_DESARROLLO = "PddTemaTransversal.idPlanDesarrollo";

    /**
     * Nombre de campos de la tabla: PddSubtemaTransversal
     */
    public static final String PDD_SUBTEMA_TRANSVERSAL_ID_SUBTEMA = "PddSubtemaTransversal.idSubtema";
    public static final String PDD_SUBTEMA_TRANSVERSAL_DESCRIPCION = "PddSubtemaTransversal.descripcion";
    public static final String PDD_SUBTEMA_TRANSVERSAL_ID_TEMA = "PddSubtemaTransversal.idTema";

    /**
     * Nombre de campos de la tabla: PddSubtemaEntidad
     */
    public static final String PDD_SUBTEMA_ENTIDAD_ID_SUBTEMA_ENTIDAD = "PddSubtemaEntidad.idSubtemaEntidad";
    public static final String PDD_SUBTEMA_ENTIDAD_ID_SUBTEMA = "PddSubtemaEntidad.idSubtema";
    public static final String PDD_SUBTEMA_ENTIDAD_CODIGO_ENTIDAD = "PddSubtemaEntidad.codigoEntidad";

    /**
     * Nombre de campos de la tabla: BP_PROY_INV_FINANCIA
     */
    public static final String BP_PROY_INV_FINANCIA_LS_FUENTE = "BpProyInvFinancia.idLsFuente";
    public static final String BP_PROY_INV_FINANCIA_ID_PROY = "BpProyInvFinancia.idProyInversion";

    /**
     * Nombre de campos de la tabla: SPDD_PDD_MP_ENTIDAD_ANUALIZAR
     */
    public static final String PDD_MP_ENTIDAD_ANUALIZAR_ID_MP_ENTIDAD = "PddMpEntidadAnualizar.idMpEntidad";
    public static final String PDD_MP_ENTIDAD_ANUALIZAR_ID_MP_VIGENCIA = "PddMpEntidadAnualizar.vigencia";
    public static final String PDD_MP_ENTIDAD_ANUALIZAR_ID_MP_MAGNITUD = "PddMpEntidadAnualizar.magnitud";
    public static final String PDD_MP_ENTIDAD_ANUALIZAR_ID_MP_VALOR = "PddMpEntidadAnualizar.valor";

    /**
     * Nombre de campos de la tabla: SPDD_PDD_MP_ENTIDAD_POT
     */
    public static final String PDD_MP_ENTIDAD_POT_ID_MP_ENTIDAD = "PddMpEntidadPot.idMpEntPot";
    public static final String PDD_MP_ENTIDAD_POT_ID_OBRA_PROY = "PddMpEntidadPot.idObraProyPot.idObraProyPot";

    /**
     * Longitud campos
     */
    public static final int BUZON_USUARIO_ORIGINA_MIN_LENGTH = 1;
    public static final int BUZON_USUARIO_ORIGINA_MAX_LENGTH = 100;
    public static final int BUZON_USUARIO_DESTINO_MIN_LENGTH = 1;
    public static final int BUZON_USUARIO_DESTINO_MAX_LENGTH = 100;
    public static final int BUZON_USUARIO_MENSAJE_MIN_LENGTH = 1;
    public static final int BUZON_USUARIO_MENSAJE_MAX_LENGTH = 10000;

    /**
     * Porcentaje de cumplimiento
     */
    public static final Double CUMPLIMIENTO_INDICADOR_PORCENTAJE = 100.00;

    /**
     * Formatos
     */

    public static final String CORE_CONTROLER_PETICION_FORMAT_CONST = "%s_%s";
    public static final String FORMAT_DATETIME_SHORT_WITH_DASH = "yyyy-MM-dd HH:mm:ss";
    public static final String FORMAT_DATETIME_SHORT_MINUTES = "yyyy-MM-dd HH:mm";
    public static final String DATE_AND_TIME_FORMAT_WITH_MINUTES = "dd/MM/yyyy HH:mm";
    public static final String FORMAT_DATE_SHORT_WITH_DASH_DMY = "dd-MM-yyyy";
    public static final String FORMAT_DATE_SHORT_WITH_DASH_YMD = "yyyy-MM-dd";
    public static final String FORMAT_DATE_SHORT_WITH_SLASH_DMY = "dd/MM/yyyy";
    public static final String FORMAT_DATETIME_SHORT_WITH_SLASH = "yyyy/MM/dd HH:mm:ss";
    public static final String FORMAT_DATE_SHORT_WITH_SLASH = "yyyy/MM/dd";
    public static final String FORMAT_DATE_CREDITCARD_WITH_SLASH = "yyyy/MM";
    public static final String FORMAT_TIME = "HH:mm:ss";
    public static final String FORMAT_SHORT_TIME = "HH:mm";
    public static final String FECHA_HORA_INICIAL = " 00:00:00.000";

    public static final String FECHA_HORA_INICIAL_AUX = ":00.000";
    public static final String FECHA_HORA_FINAL = " 23:59:59.999";
    public static final String FORMATO_FECHA_FILTRO = "dd/MM/yyyy HH:mm:ss.SSS";

    /**
     * patrones de las fechas
     */
    public static final Pattern PATRONFECHA1 = Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2}");
    public static final Pattern PATRONFECHA2 = Pattern.compile("[0-9]{2}-[0-9]{2}-[0-9]{4}");
    public static final Pattern PATRONFECHA3 = Pattern.compile("[0-9]{4}/[0-9]{2}/[0-9]{2}");
    public static final Pattern PATRONFECHA4 = Pattern.compile("[0-9]{2}/[0-9]{2}/[0-9]{4}");

    /**
     * Mensajes normales
     */

    public static final String MENSAJE_OBTENER_CONFIGURACION_CARGUE_ARCHIVO = "obtener_configuracion_cargue_exitoso";

    public static final String MENSAJE_EXITO_CORREO = "mensaje_exito_correo";
    public static final String MENSAJE_INICIO_SESION_CORRECTO = "mensaje_inicio_sesion_correcto";
    public static final String MENSAJE_CAMBIAR_CLAVE_CORRECTO = "mensaje_cambiar_clave_correcto";
    public static final String MENSAJE_CAMBIAR_CLAVE_INCORRECTO = "mensaje_cambiar_clave_incorrecto";
    public static final String MENSAJE_RESTABLACER_CLAVE_CORRECTO = "mensaje_restablecer_clave_correcto";
    public static final String MENSAJE_CORREO_ENVIADO_CORRECTO = "mensaje_correo_enviado_correcto";
    public static final String MENSAJE_CREAR_COMPONENTE_GASTO_CORRECTO = "mensaje_crear_componente_gasto_correcto";
    public static final String MENSAJE_CAMBIAR_ESTADO_COMPONENTE_GASTO_CORRECTO = "mensaje_cambiar_estado_componente_gasto_correcto";
    public static final String MENSAJE_MODIFICAR_COMPONENTE_GASTO_CORRECTO = "mensaje_modificar_componente_gasto_correcto";
    public static final String MENSAJE_OBTENER_COMPONENTE_GASTO_TODOS_CORRECTO = "mensaje_obtener_componente_gasto_todos_correcto";
    public static final String MENSAJE_REGISTROS_ASOCIADOS = "mensaje_registros_asociados";
    public static final String MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA = "mensaje_registros_asociados_otra_tabla";
    public static final String MENSAJE_POT_PROYECTO_INSTRUMENTO_CON_REGISTROS_ASOCIADOS = "mensaje_pot_proyecto_instrumento_con_registros_asociados";

    public static final String MENSAJE_CREAR_EQUIPAMIENTO_CORRECTO = "mensaje_crear_equipamiento_correcto";
    public static final String MENSAJE_MODIFICAR_EQUIPAMIENTO_CORRECTO = "mensaje_modificar_equipamiento_correcto";
    public static final String MENSAJE_CAMBIAR_ESTADO_EQUIPAMIENTO_CORRECTO = "mensaje_cambiar_estado_equipamiento_correcto";
    public static final String MENSAJE_OBTENER_EQUIPAMIENTO_TODOS_CORRECTO = "mensaje_obtener_equipamientos_todos_correcto";

    public static final String MENSAJE_CREAR_ESTRUCTURA_META_CORRECTO = "mensaje_crear_estructura_meta_correcto";
    public static final String MENSAJE_MODIFICAR_ESTRUCTURA_META_CORRECTO = "mensaje_modificar_estructura_meta_correcto";
    public static final String MENSAJE_CAMBIAR_ESTADO_ESTRUCTURA_META_CORRECTO = "mensaje_cambiar_estado_estructura_meta_correcto";
    public static final String MENSAJE_OBTENER_ESTRUCTURA_METAS_TODOS_CORRECTO = "mensaje_obtener_estructura_metas_todos_correcto";

    public static final String MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_CORRECTO = "mensaje_crear_informacion_presupuestal_correcto";
    public static final String MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELES = "mensaje_crear_informacion_presupuestal_incorrecto_sin_niveles";
    public static final String MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELE_1 = "mensaje_crear_informacion_presupuestal_incorrecto_sin_nivel_1";
    public static final String MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELE_2 = "mensaje_crear_informacion_presupuestal_incorrecto_sin_nivel_2";
    public static final String MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELE_3 = "mensaje_crear_informacion_presupuestal_incorrecto_sin_nivel_3";

    public static final String MENSAJE_MODIFICAR_INFORMACION_PRESUPUESTAL_CORRECTO = "mensaje_modificar_informacion_presupuestal_correcto";
    public static final String MENSAJE_ELIMINAR_INFORMACION_PRESUPUESTAL_CORRECTO = "mensaje_eliminar_informacion_presupuestal_correcto";
    public static final String MENSAJE_ELIMINAR_INFORMACION_DESAGREGACION_CON_SEGUIMIENTO = "mensaje_eliminar_informacion_desagregacion_con_seguimiento";
    public static final String MENSAJE_CAMBIAR_ESTADO_INFORMACION_PRESUPUESTAL_CORRECTO = "mensaje_cambiar_estado_informacion_presupuestal_correcto";
    public static final String MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_TODOS_CORRECTO = "mensaje_obtener_informacion_presupuestal_todos_correcto";
    public static final String MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESARROLLO = "mensaje_obtener_informacion_presupuestal_plan_desarrollo";
    public static final String MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_ENTIDAD = "mensaje_obtener_informacion_presupuestal_plan_entidad";
    public static final String MENSAJE_OBTENER_NO_SE_ENCONTRARON_COINCIDENCIAS = "mensaje_obtener_no_se_encontraron_coincidencias";
    public static final String MENSAJE_ELIMINAR_TEMA_TRANSVERSAL_CORRECTO = "mensaje_eliminar_tema_transversal_correcto";

    public static final String MENSAJE_ELIMINAR_PA_AFS_POAI_GLOBAL = "mensaje_eliminar_pa_afs_poai_global";

    public static final String MENSAJE_CREAR_PROYECTO_INVERSION_CORRECTO = "mensaje_crear_proyecto_inversion_correcto";
    public static final String MENSAJE_BLOQUEAR_PROYECTO_INVERSION_CORRECTO = "mensaje_bloquear_proyecto_inversion_correcto";
    public static final String MENSAJE_BLOQUEAR_PROYECTO_INVERSION_INCORRECTO = "mensaje_bloquear_proyecto_inversion_incorrecto";
    public static final String MENSAJE_OBTENER_PROYECTO_INVERSION_ASIGNADOS_CORRECTO = "mensaje_obtener_proyectos_inversion_asignados_correcto";
    public static final String MENSAJE_DESBLOQUEAR_PROYECTO_INVERSION_CORRECTO = "mensaje_desbloquear_proyecto_inversion_correcto";

    public static final String MENSAJE_OBTENER_PROYECTO_INVERSION_DISPONIBLES_CORRECTO = "mensaje_obtener_proyectos_inversion_disponibles_correcto";
    public static final String MENSAJE_OBTENER_PROYECTO_INVERSION_TODOS_CORRECTO = "mensaje_obtener_proyectos_inversion_todos_correcto";
    public static final String MENSAJE_ASIGNAR_PROYECTOS_INVERSION_USUARIO_CORRECTO = "mensaje_asignar_proyectos_inversion_usuario_correcto";
    public static final String MENSAJE_REMOVER_PROYECTOS_INVERSION_USUARIO_CORRECTO = "mensaje_remover_proyectos_inversion_usuario_correcto";
    public static final String MENSAJE_OBTENER_PROYECTO_INVERSION_NO_DISPONIBLE = "mensaje_obtener_proyecto_inversion_no_disponibles";

    public static final String MENSAJE_ASIGNAR_COMPONENTE_GESTION_USUARIO_CORRECTO = "mensaje_asignar_componente_gestion_usuario_correcto";
    public static final String MENSAJE_REMOVER_COMPONENTE_GESTION_USUARIO_CORRECTO = "mensaje_remover_componente_gestion_usuario_correcto";
    public static final String MENSAJE_OBTENER_TODOS_COMPONENTES_GESTION_USUARIO_CORRECTO = "mensaje_obtener_todos_componente_gestion_correcto";
    public static final String MENSAJE_OBTENER_TODOS_COMPONENTES_LIBRES_CORRECTO = "mensaje_obtener_componentes_libres_correcto";
    public static final String MENSAJE_REGISTRAR_LISTA_SIMPLE = "mensaje_registrar_lista_simple_correcto";
    public static final String MENSAJE_OBTENER_TODOS_LISTA_SIMPLE = "mensaje_obtener_todos_lista_simple_correcto";

    public static final String MENSAJE_CREAR_ENTIDAD_CORRECTO = "mensaje_crear_entidad_correcto";
    public static final String MENSAJE_OBTENER_ENTIDAD_ASIGNADAS_CORRECTO = "mensaje_obtener_entidad_asignadas_correcto";
    public static final String MENSAJE_OBTENER_ENTIDAD_DISPONIBLES_CORRECTO = "mensaje_obtener_entidad_disponibles_correcto";
    public static final String MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO = "mensaje_obtener_entidad_todos_correcto";
    public static final String MENSAJE_ASIGNAR_USUARIO_ENTIDAD_CORRECTO = "mensaje_asignar_usuario_entidad_correcto";
    public static final String MENSAJE_REMOVER_USUARIO_ENTIDAD_CORRECTO = "mensaje_remover_usuario_entidad_correcto";

    public static final String MENSAJE_OBTENER_LISTA_COMPUESTA_CORRECTO = "mensaje_obtener_lista_compuesta_correcto";

    public static final String MENSAJE_MODIFICAR_LISTA_SIMPLE = "mensaje_modificar_lista_simple_correcto";
    public static final String MENSAJE_REGISTRAR_ARGUMENTO_LISTA_SIMPLE = "mensaje_registrar_argumento_lista_simple_correcto";
    public static final String MENSAJE_MODIFICAR_ARGUMENTO_LISTA_SIMPLE = "mensaje_modificar_argumento_lista_simple_correcto";
    public static final String MENSAJE_OBTENER_ARGUMENTO_LISTA_SIMPLE = "mensaje_obtener_argumento_lista_simple_correcto";
    public static final String MENSAJE_REGISTRAR_POT_PROYECTO_INSTRUMENTO = "mensaje_registrar_pot_proyecto_instrumento";
    public static final String MENSAJE_MODIFICAR_POT_PROYECTO_INSTRUMENTO = "mensaje_modificar_pot_proyecto_instrumento";
    public static final String MENSAJE_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO = "mensaje_obtener_todos_pot_proyecto_instrumento";
    public static final String MENSAJE_OBTENER_TODOS_POT_INSTRUMENTO = "mensaje_obtener_todos_pot_instrumento";
    public static final String MENSAJE_OBTENER_TODOS_POT_OBRA = "mensaje_obtener_todos_pot_obra";

    public static final String MENSAJE_REGISTRAR_LINEA_INVERSION_CORRECTO = "mensaje_registrar_linea_inversion_correcto";
    public static final String MENSAJE_MODIFICAR_LINEA_INVERSION_CORRECTO = "mensaje_modificar_linea_inversion_correcto";
    public static final String MENSAJE_OBTENER_TODOS_LINEA_INVERSION_CORRECTO = "mensaje_obtener_todos_linea_inversion_correcto";
    public static final String MENSAJE_CAMBIO_DE_ESTADO_CORRECTO = "mensaje_cambio_de_estado_correcto";
    public static final String MENSAJE_REGISTRAR_TERRITORIALIZACION_CORRECTO = "mensaje_registrar_territorializacion_correcto";
    public static final String MENSAJE_MODIFICAR_TERRITORIALIZACION_CORRECTO = "mensaje_modificar_territorializacion_correcto";
    public static final String MENSAJE_OBTENER_TODOS_TERRITORIALIZACION_CORRECTO = "mensaje_obtener_todos_territorializacion_correcto";
    public static final String MENSAJE_REGISTRAR_CONSECUTIVO_CORRECTO = "mensaje_registrar_consecutivo_correcto";
    public static final String MENSAJE_MODIFICAR_CONSECUTIVO_CORRECTO = "mensaje_modificar_consecutivo_correcto";
    public static final String MENSAJE_OBTENER_TODOS_CONSECUTIVO_CORRECTO = "mensaje_obtener_todos_consecutivo_correcto";
    public static final String MENSAJE_MODIFICAR_PARAMETRO_GENERAL_CORRECTO = "mensaje_modificar_parametro_general_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PARAMETRO_GENERAL_CORRECTO = "mensaje_obtener_todos_parametro_general";

    public static final String MENSAJE_OBTENER_TODOS_POR_USUARIO_BUZON_NOTIFICACION = "mensaje_obtener_todos_por_usuario_buzon_notificacion";
    public static final String MENSAJE_OBTENER_TODOS_ADMIN_BUZON_NOTIFICACION = "mensaje_obtener_todos_admin_buzon_notificacion";
    public static final String MENSAJE_OBTENER_POR_FILTRO_BUZON_NOTIFICACION = "mensaje_obtener_por_filtro_buzon_notificacion";
    public static final String MENSAJE_MODIFICAR_ESTADO_BUZON_NOTIFICACION = "mensaje_modificar_estado_buzon_notificacion";
    public static final String MENSAJE_OBTENER_TODOS_SERVICIOS = "mensaje_obtener_todos_servicios";
    public static final String MENSAJE_OBTENER_POR_ID_LISTA_SIMPLE = "mensaje_obtener_por_id_lista_simple";
    public static final String MENSAJE_OBTENER_NOTIFICACIONES_AUTOMATICO = "mensaje_obtener_notificaciones_automatico";
    public static final String MENSAJE_MODIFICAR_CONFIGURACION_NOTIFICACION = "mensaje_modificar_configuracion_notificacion";
    public static final String MENSAJE_OBTENER_POR_ID_LISTA_COMPUESTA = "mensaje_obtener_por_id_lista_compuesta";
    public static final String MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE = "mensaje_obtener_todos_argumento_lista_simple";
    public static final String MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE_POR_NOMBRE = "mensaje_obtener_todos_argumento_lista_simple_por_nombre";
    public static final String MENSAJE_OBTENER_POR_ID_TERRITORIALIZACION = "mensaje_obtener_por_id_territorializacion";

    public static final String MENSAJE_OBTENER_FUNCIONARIO_CLAVE_ENTIDAD_CORRECTO = "mensaje_obtener_funcionario_clave_entidad_correcto";
    public static final String MENSAJE_OBTENER_FUNCIONARIO_CLAVE_ENTIDAD_INCORRECTO = "mensaje_obtener_funcionario_clave_entidad_incorrecto";
    public static final String MENSAJE_CREAR_PROYECTO_FUNCIONARIO_CLAVE_ENTIDAD_CORRECTO = "mensaje_crear_proyecto_funcionario_clave_entidad_correcto";
    public static final String MENSAJE_CREAR_PROYECTO_FUNCIONARIO_CLAVE_ENTIDAD_INCORRECTO = "mensaje_crear_proyecto_funcionario_clave_entidad_incorrecto";

    public static final String MENSAJE_OBTENER_TODOS_USUARIO_ADMINISTRACION = "mensaje_obtener_todos_usuario_administracion";

    public static final String MENSAJE_CREAR_BUZON_EXITOSO = "mensaje_crear_buzon_exitoso";
    public static final String MENSAJE_SOLICITUD_AJUSTE_EXITOSO = "mensaje_solicitud_ajuste_exitoso";

    public static final String MENSAJE_ENVIO_ARCHIVO_UCM_EXITOSO = "mensaje_envio_archivo_ucm_exitoso";
    public static final String MENSAJE_ENVIO_ARCHIVO_UCM_ERROR = "mensaje_envio_archivo_ucm_error";

    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO_LEER_ARCHIVO_PLANO = "mensaje_cargue_archivo_exito_leer_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO_CON_ERROR_EN_LINEAS = "mensaje_cargue_archivo_exito_con_error_en_lineas";
    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO_LINEA_ARCHIVO_PLANO = "mensaje_cargue_archivo_exito_linea_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO_ARMAR_INSERT_ARCHIVO_PLANO = "mensaje_cargue_archivo_exito_armar_insert_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO_ARMAR_UPDATE_ARCHIVO_PLANO = "mensaje_cargue_archivo_exito_armar_update_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO_ARMAR_QUERY_ARCHIVO_PLANO = "mensaje_cargue_archivo_exito_armar_query_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_EXITO = "mensaje_cargue_archivo_exito";

    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML = "mensaje_cargue_archivo_error_no_existe_xml";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_LEER_ARCHIVO_PLANO = "mensaje_cargue_archivo_error_leer_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO = "mensaje_cargue_archivo_error_estructura_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_REGISTRO_ESTRUCTURA_INCORRECTA_ARCHIVO_PLANO = "mensaje_cargue_archivo_error_registro_estructura_incorrecta_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_LINEA_ARCHIVO_PLANO = "mensaje_cargue_archivo_error_linea_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_ARMAR_UPDATE_VALIDACION_ARCHIVO_PLANO = "mensaje_cargue_archivo_error_armar_update_validacion_archivo_plano";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_LINEA_ARCHIVO = "mensaje_cargue_archivo_error_guardar_linea_archivo";
    public static final String MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_ARCHIVO_DB = "mensaje_cargue_archivo_error_guardar_archivo_db";
    public static final String MENSAJE_CARGUES_MASIVOS_ERROR_QUERYJOIN_NO_EXISTE = "mensaje_cargues_masivos_queryjoin_no_existe";
    public static final String MENSAJE_GUARDAR_PLAN_APERTURA = "mensaje_guardar_plan_apertura";
    public static final String MENSAJE_ERROR_GUARDAR_PLAN_APERTURA = "mensaje_error_guardar_plan_apertura";
    public static final String MENSAJE_GUARDAR_CRONOGRAMA_TAREA = "mensaje_guardar_cronograma_tarea";
    public static final String MENSAJE_ERROR_GUARDAR_CRONOGRAMA_TAREA = "mensaje_error_guardar_cronograma_tarea";
    public static final String MENSAJE_MODIFICAR_CRONOGRAMA_TAREA = "mensaje_modificar_cronograma_tarea";
    public static final String MENSAJE_ERROR_MODIFICAR_CRONOGRAMA_TAREA = "mensaje_error_modificar_cronograma_tarea";
    // public static final String MENSAJE_PLAN_APERTURA_REPETIDA =
    // "mensaje_plan_apertura_repetida";

    public static final String MENSAJE_REGISTRAR_CRONOGRAMA_PROGRAMA_CORRECTAMENTE = "mensaje_registrar_cronograma_programa_correctamente";
    public static final String MENSAJE_MODIFICAR_CRONOGRAMA_PROGRAMA_CORRECTAMENTE = "mensaje_modificar_cronograma_programa_correctamente";
    public static final String MENSAJE_REGISTRAR_CRONOGRAMA_PROGRAMA_INCORRECTAMENTE_TOTAL_INCORRECTO = "mensaje_registrar_cronograma_programa_incorrectamente_total_incorrecto";

    public static final String CARGUE_ARCHIVO_NUMLINEA = "NUMLINEA";
    public static final String CARGUE_ARCHIVO_ERROR = "ERROR";
    public static final String CARGUE_ARCHIVO_CAMPOS = "CAMPOS";
    public static final String CARGUE_ARCHIVO_RESULTADO_CARGUE = "RESULTADO CARGUE";
    public static final String CARGUE_ARCHIVO_CON_ERROR = "Con error";
    public static final String CARGUE_ARCHIVO_ACTUALIZADO = "Actualizado";
    public static final String CARGUE_ARCHIVO_INSERTADO = "Insertado";

    /**
     * Mensajes Listas Compuesta
     */
    public static final String MENSAJE_CREAR_LISTA_COMPUESTA_EXITOSO = "mensaje_crear_lista_compuesta_exitoso";
    public static final String MENSAJE_ACTUALIZAR_LISTA_COMPUESTA = "mensaje_actualizar_compuesta";
    public static final String MENSAJE_ASOCIACION_EXISTENTE = "mensaje_asociacion_existente";
    public static final String MENSAJE_ASOCIACION_EXISTENTE_INDICADOR = "mensaje_asociacion_existente_indicador";
    public static final String MENSAJE_COPIAR_ASOCIACIONES_UBICACION_INCORRECTO = "mensaje_copiar_asociaciones_incorrecto";
    public static final String MENSAJE_COPIAR_ASOCIACIONES_EQUIPAMIENTO_UBICACION_INCORRECTO = "mensaje_copiar_asociaciones_equipamiento_incorrecto";
    public static final String MENSAJE_COPIAR_ASOCIACIONES_UBICACION_CORRECTO = "mensaje_copiar_asociaciones_correcto";
    /**
     *
     */

    /**
     * Modulo IP IPFORMULACION
     */
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_HISVPDDCOMPROMISO = "/ipformulacion/obtener_todos_hisvpddcompromiso";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_COMPROMISO_ESTRATEGICO = "/ipformulacion/obtener_todos_compromiso_estrategico";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_COMPROMISO_ESTRATEGICO = "/ipformulacion/registrar_compromiso_estrategico";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_COMPROMISO_ESTRATEGICO = "/ipformulacion/modificar_compromiso_estrategico";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO = "/ipformulacion/obtener_pdd_compromiso_especifico_por_id_compromiso/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_COMPROMISO_ESPECIFICO = "/ipformulacion/registrar_pdd_compromiso_especifico";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_COMPROMISO_ESPECIFICO = "/ipformulacion/modificar_pdd_compromiso_especifico";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_METAS_COMPROMISO_ESTRATEGICO = "/ipformulacion/obtener_metas_compromiso_estrategico/{id}";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_PR_VALORACION_POR_ID_PROBLEMATICA_Y_MOMENTO = "/ipformulacion/obtener_pdd_prb_valoracion_por_id_problematica_y_momento";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_INDICADORES = "/ipformulacion/obtener_todos_indicadores";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_INDICADORES_DE_PROBLEMATICA = "/ipformulacion/obtener_indicadores_problematica/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_INDICADORES_DE_PROBLEMATICA_FILTRADO = "/ipformulacion/obtener_indicadores_problematica_filtrado";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_COMPROMISOS_ESPECIFICOS_FILTRADO = "/ipformulacion/obtener_compromisos_especificos_filtrado";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_TODOS = "/ipformulacion/obtener_problematica_todos";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_INDICADOR_POR_ID = "/ipformulacion/obtener_pdd_indicador_por_id/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPROMISO_POR_ID = "/ipformulacion/obtener_pdd_compromiso_por_id/{id}";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDD_METARESULTADO_POR_IDPROBLEMATICA = "/ipformulacion/obtener_todos_pdd_metaresultado_por_idproblematica/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDDNIVELATRIBUTO_NIVEL_UNO_Y_DOS_POR_IDPROYECTOESTRATEGICO = "/ipformulacion/obtener_pddnivelatributo_nivel_uno_y_dos_por_idproyectoestrategico/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDDNIVELATRIBUTO_NIVEL_UNO_Y_DOS_POR_IDMETARESULTADO = "/ipformulacion/obtener_pddnivelatributo_nivel_uno_y_dos_por_idmetaresultado/{id}";

    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_METAPRODUCTO_ANUALIZAR = "/ipformulacion/registrar_pdd_metaproducto_anualizar";

    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_MP_ENTIDAD = "/ipformulacion/registrar_pdd_mp_entidad";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_MP_ENTIDAD = "/ipformulacion/modificar_pdd_mp_entidad";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMIMINAR_PDD_MP_ENTIDAD = "/ipformulacion/eliminar_pdd_mp_entidad/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_CONSULTAR_PDD_MP_ENTIDAD = "/ipformulacion/consultar_pdd_mp_entidad";

    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_TECHO_HACIENDA = "/ipformulacion/registrar_pdd_techo_hacienda";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_TECHO_HACIENDA = "/ipformulacion/modificar_pdd_techo_hacienda";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMIMINAR_PDD_TECHO_HACIENDA = "/ipformulacion/eliminar_pdd_techo_hacienda";
    public static final String CORE_CONTROLLER_IPFORMULACION_CONSULTAR_PDD_TECHO_HACIENDA = "/ipformulacion/consultar_pdd_techo_hacienda/{id}";

    /**
     * controller modulo PA
     */

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TEMAS_TRANSVERSALES_ACTIVIDAD = "/paprogramacion/obtener_temas_transversales_actividad/{idPaActividad}/{idPlanAperturaAnterior}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_ACTIVIDAD = "/paprogramacion/consultar_grupo_etario_por_actividad/{idPaActividad}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_UBICACION = "/obtener-grupo-etario-ubicacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_POBLACION_POR_UBICACION = "/obtener-anualizacion-poblacion-ubicacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_GRUPO_POR_UBICACION = "/obtener-anualizacion-grupo-poblacion-ubicacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_GRUPO_ETARIO_POR_UBICACION = "/registrar-grupo-etario-ubicacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GRUPO_ETARIO_POR_UBICACION = "/eliminar-grupo-etario-ubicacion/{id}";
    public static final String CORE_CONTROLLER_PROGRAMACION_REGISTRAR_PA_ACTIVDAD_ASOCIADA = "/registrar-actividad-asociada";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACTIVIDAD_ASOCIADA = "/eliminar-actividad-asociada";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_POLITICA = "/paprogramacion/eliminar-pa-act-ubi-politica/{id}/{idProyInv}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_UBICACION_ASOCIADA = "/eliminar-ubicacion-asociada";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD = "/paprogramacion/obtener_pa_afs_plan_apertura_por_planificacion_y_entidad";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD_SOLAMENTE = "/paprogramacion/obtener_pa_afs_plan_apertura_por_planificacion_y_entidad_solamente";

    public static final Long PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO = 1L;
    public static final Long PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO = 0L;
    public static final Long PLAN_APERTURA_CERRADO_SIN_VALIDAR = 2L;

    public static final Long PLAN_APERTURA_POAI_VALIDADO = 3L;

    // Controller Anualizacion Desagregacion
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACT_UBI_DESAGREGA_ANUA_POR_ID_PA_UBICACION_Y_VIG_ORIGEN = "/paprogramacion/obtener-todos_pa_act_ubi_desagrega_anua_por_id_pa_ubicacion_y_vig_origen";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACT_UBI_DESAGREGACION_POR_ID_DESAGREGA = "/paprogramacion/obtener-todos_pa_act_ubi_desagregacion_por_id_desagrega/{id}/{idPlanAperturaAnterior}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_DESAGREGACION_POR_ID_UBICACION = "/paprogramacion/eliminar-desagregacion-por-ubicacion/{id}/{idProyInv}/{tipoPlanAccion}/{idPlanLocal}/{planificacionActual}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_POR_UBICACION = "/obtener-anualizacion-por-ubicacion/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICACION_DESAGREGACION_MAGNITUD_RECURSOS = "/paprogramacion/modificar-desagregacion-magnitud-recurso";

    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_TODOS_PA_AFS_PLAN_VALIDACION = "/paafsplanificacion/obtener_todos_pa_afs_plan_validacion";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_TODOS_PA_AFS_PLAN_VALIDACION_POR_PLANIFICACION = "/paafsplanificacion/obtener_todos_pa_afs_plan_validacion_por_planificacion/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_MODIFICAR_ESTADO_PA_AFS_PLAN_VALIDACION = "/paafsplanificacion/modificar_estado_pa_afs_plan_validacion";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_AGREGAR_ENTIDAD_PA_AFS_PLAN_VALIDACION = "/paafsplanificacion/agregar_entidad_pa_afs_plan_validacion";

    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_PA_AFS_PLANIFICACION_CON_PDD_VIGENTE = "/paafsplanificacion/obtener_pa_afs_planificacion_con_pdd_vigente";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_REGISTRAR_PA_AFS_PLANIFICACION = "/paafsplanificacion/registrar_pa_afs_planificacion";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_ACTUALIZAR_PA_AFS_PLANIFICACION = "/paafsplanificacion/actualizar_pa_afs_planificacion";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_PA_AFS_PLANIFICACION_ORDEN_CONSECUTIVO_DESC = "/paafsplanificacion/obtener_pa_afs_planificacion_orden_consecutivo_desc";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_VALIDACION_SELECT_TIPO_PROCESO = "/paafsplanificacion/validacion_select_tipo_proceso/{idPdd}/{idLsTipoPlan}";
    public static final String CORE_CONTROLLER_PAAFSPLANIFICACION_OBTENER_ULTIMA_PLANIFICACION_FILTROS = "/paafsplanificacion/obtener_ultima_planificacion_filtros";

    public static final String CORE_CONTROLLER_PAAFSPOAI_OBTENER_PA_AFS_POAI = "/paafspoai/obtener_pa_afs_poai";
    public static final String CORE_CONTROLLER_PAAFSPOAI_ELIMINAR_CUOTA_GLOBAL = "/paafspoai/eliminar_pa_afs_poai_cuota_global/{id}";

    public static final String CORE_CONTROLLER_PAAFSPOAI_GLOBAL_ELIMINAR = "/paafspoai/eliminar_pa_afs_poai_global_eliminar/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_HIS_V_PDD = "/ipplandistrital/registrar_pdd_his_v_pdd/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_HIS_V_PDD_TECHO_HACIENDA = "/ipplandistrital/registrar_pdd_his_v_pdd_techo_hacienda";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_VIGENTE = "/ipformulacion/obtener_pdd_vigente";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDL_VIGENTE = "/ipplandistrital/obtener_pdl_vigente/{codigoEntidad}";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDD_COMPROMISO = "/ipformulacion/obtener_todos_pdd_compromiso";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPROMISO_POR_ID_PLAN_DESARROLLO = "/ipformulacion/obtener_pdd_compromiso_por_id_plan/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_OBRAS_POR_METAS = "/ipformulacion/obtener_obras_concretas/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_META_COMPROMISO = "/ipformulacion/obtener_todos_meta";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_META_COMPROMISO = "/ipformulacion/registrar_meta";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_OBRA_CONCRETA = "/ipformulacion/obtener_todos_obra_concreta";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_OBRA_CONCRETA = "/ipformulacion/registrar_obra_concreta";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_COMPROMISO = "/ipformulacion/registrar_pdd_compromiso";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_COMPROMISO = "/ipformulacion/modificar_pdd_compromiso";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PRB_INDICADOR = "/ipformulacion/registrar_indicador";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PRB_INDICADOR_CON_INFORMACION_INDICADOR = "/ipformulacion/registrar_prbindicador_con_informacion_indicador";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PRB_INDICADOR_CON_INFORMACION_INDICADOR = "/ipformulacion/modificar_prbindicador_con_informacion_indicador";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_INDICADOR_Y_PRB_INDICADOR = "/ipformulacion/registrar_indicador_y_prb_inficador";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_INDICADOR_Y_PRB_INDICADOR = "/ipformulacion/modificar_indicador_y_prb_inficador";

    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PBR_POBLACION = "/ipformulacion/registrar_pbr_poblacion";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_META_RESULTADO = "/ipformulacion/registrar_pdd_meta_resultado";

    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_OBRA_CONCRETA = "/ipformulacion/modificar_obra_concreta";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_METAS = "/ipformulacion/modificar_meta";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_META_RESULTADO_POR_ID_PRB_INDICADOR = "/ipformulacion/obtener_pdd_meta_resultado_por_id_prb_indicador/{id}";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_NIVEL_UNO_PRESUPUESTAL_PPI = "/ipformulacion/obtener_nivel_uno_presupuestal_ppi/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PRESUPUESTO_DE_NIVELATRIBUTO_DE_2_A_N = "/ipformulacion/obtener_presupuesto_de_nivelatributo_de_2_a_n";
    public static final String CORE_CONTROLLER_IPFORMULACION_VALIDAR_PDDNIVELATRIBUTO_SIN_PRESUPUESTO = "/ipformulacion/validar_pddnivelatributo_sin_presupuseto";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PRESUPUESTO_DE_PDDMETAPRODUCTO = "/ipformulacion/obtener_presupuesto_de_pddmetaproducto";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDNIVELATRIBUTO_DE_2_A_N_POR_IDPDDNIVEL_O_CODIGOENTIDAD = "/ipformulacion/obtener_todos_pddnivelatributo_de_2_a_n_por_idpddnivel_o_codigoentidad";

    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PBR_POBLACION = "/ipformulacion/modificar_pbr_poblacion";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PRB_INDICADOR = "/ipformulacion/modificar_prb_indicador";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PBR_POBLACION = "/ipformulacion/eliminar_pbr_poblacion/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_OBRA_CONCRETA = "/ipformulacion/eliminar_obra_concreta/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_META = "/ipformulacion/eliminar_meta/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDD_COMPROMISO_ESPECIFICO = "/ipformulacion/eliminar_pdd_compromiso_especifico/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDD_PRB_INDICADOR = "/ipformulacion/eliminar_indicador/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO = "/ipformulacion/modificar_pdd_meta_resultado";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_META_RESULTADO_CAPITULO8 = "/ipformulacion/modificar_pdd_meta_resultado_capitulo8";
    public static final String CORE_CONTROLLER_AFSPLANIFICAALERTA_OBTENER_PLAN_APERTURA_POR_PLANIFICACION = "/AFSPlanificaAlerta/obtener_plan_apertura_por_planificacion/{idPlanificacion}";
    public static final String CORE_CONTROLLER_AFSPLANIFICAALERTA_GUARDAR_PLAN_APERTURA = "/AFSPlanificaAlerta/guardar_plan_apertura";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PONDERACION_TAREAS_POR_PROYECTO_INVERSION = "/paprogramacion/obtener_ponderacion_tareas_por_proyecto_inversion/{idProyInversion}/{vigencia}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_CANTIDAD_PROGRAMACIONES_TAREA = "/paprogramacion/obtener_cantidad_programaciones_por_tarea/{idTarea}";
    public static final String CORE_CONTROLLER_PETICION_PAPROGRAMACION_OBTENER_CANTIDAD_PROGRAMACIONES_TAREA = "/paprogramacion/obtener_cantidad_programaciones_por_tarea/";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TAREAS_DESAGREGAR = "/paprogramacion/obtener_ponderacion_tareas_desagregar/{idProyInversion}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TAREA_POR_TAREA_PADRE = "/paprogramacion/consultar_tarea_por_tarea_padre/{idTareaPadre}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_TAREA_CRONOGRAMA = "/paprogramacion/regitrar_tarea_cronograma";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TAREA_CRONOGRAMA = "/paprogramacion/eliminar_tarea_cronograma/{id}/{idProyInv}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD = "/paprogramacion/obtener_todos_pa_indicador_por_id_pdd_vigencia_y_codigo_entidad";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_DESAGREGACION = "/paprogramacion/registrar_pa_act_ubi_desagregacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_EDITAR_PA_ACT_UBI_DESAGREGACION = "/paprogramacion/editar_pa_act_ubi_desagregacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA = "/paprogramacion/consultar_todos_pacronogramaprograma_por_idtarea/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_CRONOGRAMA_PROGRAMA = "/paprogramacion/registrar_cronograma_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_CRONOGRAMA_PROGRAMA = "/paprogramacion/modificar_cronograma_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_DESAGREGACION_POR_SU_ID = "/paprogramacion/obtener_pa_act_ubi_desagregacion_por_su_id/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_MAGNITUD_DISTRIBUIDA_UBICACIONES_DE_INVERSION_ACTIVIDAD = "/paprogramacion/obtener_total_magnitud_distribuida_ubicaciones_de_inversion_actividad/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_RECURSOS_DISTRIBUIDO_POR_PROYECTO = "/paprogramacion/obtener_total_recursos_distribuido_por_proyecto/{id}/{anio}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_PROY_INV_ETNICO_POR_ID_POBLACION = "/paprogramacion/obtener_todos_bp_proy_inv_etnico_por_id_poblacion/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_GRUPO_ETARIO_POR_ACTIVIDAD = "/paprogramacion/consultar_total_grupo_etario_por_actividad/{idPaActividad}/{idPoblacion}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_TAREA_CRONOGRAMA = "/paprogramacion/modificar_tarea_cronograma";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD = "/paprogramacion/obtener_pa_afs_plan_apertura_por_id_pdd_vigencia_y_codigo_entidad";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ABRIR_CERRAR_PA_AFS_PLAN_APERTURA = "/paprogramacion/abrir_cerrar_pa_afs_plan_apertura";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_GENERAR_REPORTE_CONSOLIDADO_ABRIR_CERRAR = "/paprogramacion/generar_reporte_consolidado_abrir_cerrar";

    public static final String CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA = "/pareprogramacion/consultar_todos_pacronogramaprograma_por_idtarea/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_PA_ACT_UBI_DESAGREGACION = "/pareprogramacion/registrar_pa_act_ubi_desagregacion";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_PONDERACION_TAREAS_POR_PROYECTO_INVERSION = "/pareprogramacion/obtener_ponderacion_tareas_por_proyecto_inversion/{idProyInversion}/{vigencia}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_TAREAS_DESAGREGAR = "/pareprogramacion/obtener_ponderacion_tareas_desagregar/{idProyInversion}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_TAREA_POR_TAREA_PADRE = "/pareprogramacion/consultar_tarea_por_tarea_padre/{idTareaPadre}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_TAREA_CRONOGRAMA = "/pareprogramacion/regitrar_tarea_cronograma";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_TAREA_CRONOGRAMA = "/pareprogramacion/eliminar_tarea_cronograma/{id}/{idProyInv}/{idPlanAccion}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_POR_ID_PDD_VIGENCIA_Y_CODIGO_ENTIDAD = "/pareprogramacion/obtener_todos_pa_indicador_por_id_pdd_vigencia_y_codigo_entidad";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_CRONOGRAMA_PROGRAMA = "/pareprogramacion/registrar_cronograma_programa";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_TODOS_TEMAS_TRANSVERSALES = "/pareprogramacion/eliminar_todos_temas_transversales/{id}/{idProyInv}/{idPlanAccion}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_MODIFICAR_TAREA_CRONOGRAMA = "/pareprogramacion/modificar_tarea_cronograma";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_TOTAL_RECURSOS_DISTRIBUIDOS_RESERVAS = "/pareprogramacion/obtener_total_recursos_distribuidos_reservas/{id}/{vigencia}";

    // Cargue Masivo
    public static final String CORE_CONTROLLER_PACARGUE_MASIVO_CARGAR_PLANO = "/pacarguemasivo/cargar_archivo_plano";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_INCONSISTENCIAS_ALERTAS = "/paprogramacion/validar_inconsistencias_alertas/{ids}/{idProyInv}/{tipoPlanAccion}/{rolUsuario}";
    public static final String CORE_CONTROLLER_INCONSISTENCIAS_REGISTRAR_INCONSISTENCIAS = "/paprogramacion/registrarInconsistencias";
    // POAI
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_AFS_POAI_POR_ID_PDD_Y_VIGENCIA = "/papoai/obtener_todos_pa_afs_poai_por_id_pdd_y_vigencia";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_PA_AFS_POAI_GLOBAL_POR_ID_PAPOAI_Y_CODIGO_ENTIDAD = "/papoai/obtener_pa_afs_poai_global_por_id_papoai_y_codigo_entidad";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_POAI_PROYECTO_POR_ID_PROY_INVERSION = "/papoai/obtener_todos_pa_poai_proyecto_por_id_proy_inversion/{id}";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_ACTIVIDADES_PA_POAI_POR_ID_PROY_INVERSION_Y_ANIO = "/papoai/obtener_activiades_pa_poai_por_id_proy_inversion_y_anio";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_VALOR_DISTRIBUIDO_POAI_POR_ID_PROY_INVERSION_Y_VIGENCIA = "/papoai/obtener_valor_distribuido_poai_por_id_proy_inversion_y_vigencia";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_VALOR_DISTRIBUIDO_POAI_POR_ID_PDD_Y_CODIGO_ENTIDAD = "/papoai/obtener_valor_distribuido_poai_por_id_pdd_y_codigo_entidad";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_UBICACION_INVERSION_MPD_PA_POAI_POR_ID_ACTIVIDAD_Y_ANIO = "/papoai/obtener_ubicacion_inversion_mpd_pa_poai_por_id_actividad_y_anio";
    public static final String CORE_CONTROLLER_PAPOAI_COPIAR_VERSION_POAI = "/papoai/copiar_version_poai";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_ID_PA_POAI_PROYECTO = "/papoai/obtener_id_pa_poai_proyecto";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PA_AFS_POAI_GLOGAL = "/poai/obtener_todos_pa_afs_poai_global";
    public static final String CORE_CONTROLLER_PAPOAI_VALIDAR_POAI = "/papoai/validar_poai";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POAI = "/papoai/obtener_vigencia_poai";
    public static final String CORE_CONTROLLER_PAPOAI_CAMBIAR_ESTADO_POAI_PROYECTO = "/papoai/cambiar_estado_poai_proyecto";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POR_PROCESO_Y_ROL = "/papoai/obtener_vigencia_pa_proceso_y_rol";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PAPOAIINCONSISTENCIAS_FILTRADO = "/papoai/obtener_todos_papoaiinconsistencias_filtrado";
    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_TODOS_PAPOAIINCONSISTENCIAS_FILTRADO_OPCION_TODOS_PROYECTOS = "/papoai/obtener_todos_papoaiinconsistencias_filtrado_opcion_todos_proyectos";

    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_VIGENCIA_POR_PROCESO = "/papoai/obtener_vigencia_pa_proceso";

    public static final String CORE_CONTROLLER_PAPOAI_OBTENER_ENTIDADES_CUOTA_POAI_POR_ID_PDD = "/papoai/obtener_entidades_cuota_poai_por_id_pdd/{id}";
    public static final String CORE_CONTROLLER_PAPOAI_GENERAR_INCONSISTENCIAS = "/papoai/generar_inconsistencias";

    // MODULO BP
    // public static final String
    // CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_FILTRO_BP_PROYECTO_INVERSION =
    // "/bpproyinv/obtener_todos_filtro_bp_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION = "/bpproyinv/registrar_bp_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROYECTO_INVERSION = "/bpproyinv/eliminar_bp_proyecto_inversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION = "/bpproyinv/obtener_todos_bp_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PAGINADO = "/bpproyinv/obtener_todos_bp_proyecto_inversion_paginado";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO9_REGISTRO = "/bpproyinv/obtener_todos_bp_proyecto_inversion_capitulo9_registro";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO10_ACTUALIZACION = "/bpproyinv/obtener_todos_bp_proyecto_inversion_capitulo10_actualizacion";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_PARA_CAPITULO11_VERSIONAMIENTO = "/bpproyinv/obtener_todos_bp_proyecto_inversion_capitulo11_versionamiento";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_ULTIMA_VERSIONE_APROBADA = "/bpproyinv/obtener_todos_bp_proyecto_inversion_ultima_version_aprobada";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYECTOINVERSION_DISPONIBLES_PARA_ASOCIAR_A_USUARIO = "/bpproyinv/obtener_todos_bpproyectoinversion_disponibles_para_asociar_a_usuario";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYECTOINVERSION_PARA_INFORMACIONPRESUPUETAL = "/bpproyinv/obtener_todos_bpproyectoinversion_para_informacionpresupuestal";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_APORTE_CIUDADANO_SIN_RELACION_CON_PROYECTO_INVERSION = "/bpproyinv/obtener_todos_bp_aporte_ciudadano_sin_relacion_con_proyecto_inversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_VALIDAR_ASOCIACION_DE_PROY_INV_CON_POT_NO_VIGENTE = "/bpproyinv/validar_asociacion_de_proy_inv_con_pot_no_vigente/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION = "/bpproyinv/obtener_todos_proyectos_inversion_poblacion_asociados_a_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION = "/bpproyinv/registrar_varios_proyectos_inversion_poblacion_asociados_a_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_PROYECTO_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION = "/bpproyinv/registrar_proyecto_inversion_etnico_asociados_a_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INV_POBLACION = "/bpproyinv/obtener_todos_proyectos_inversion_etnico_asociados_a_proyecto_inv_poblacion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_POBLACION = "/bpproyinv/modificar_bp_proy_inv_poblacion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_ETNICO = "/bpproyinv/modificar_bp_proy_inv_etnico";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_POBLACION = "/bpproyinv/eliminar_bp_proy_inv_poblacion";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_ETNICO = "/bpproyinv/eliminar_bp_proy_inv_etnico";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_APORTE_CIUDADANO_CON_RELACION_CON_PORYECTO_INVERSION = "/bpproyinv/obtener_todos_bp_aporte_ciudadano_con_relacion_con_proyecto_inversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_APORTE_CIUDADANO_CARGADO_POR_ARCHIVO = "/bpproyinv/obtener_todos_bp_aporte_ciudadano_cargado_por_archivo/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_BP_APORTE_CIUDADANO_CARGADOS_POR_ARCHIVO_CON_BP_PROYECTO_INVERSION = "/bpproyinv/registrar_varios_bp_aporte_ciudadano_cargados_por_archivo_con_bp_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_APORTE_POR_ID_PROYECTO_INVERSION = "/bpproyinv/obtener_todos_bp_proy_inv_aporte_por_id_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_INICIATIVA_CIUDADANA_CON_RELACION_CON_PORYECTO_INVERSION = "/bpproyinv/obtener_todos_bp_iniativa_ciudadana_con_relacion_con_proyecto_inversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_FILTRO_BP_INICIATIVA_CIUDADANA_VIABLE = "/bpproyinv/obtener_todos_filtro_bp_inciativa_ciudadana_viable";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_VARIOS_BP_INICIATIVA_CIUDADANA_VIABLES_CON_BP_PROYECTO_INVERSION = "/bpproyinv/registrar_varios_bp_iniciativa_ciudadana_viables_con_bp_proyecto_inversion";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_BP_PROYECTO_INVERSION_POR_ID = "/bpproyinv/obtener_bp_proyecto_inversion_por_id/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_BP_PROYECTO_ID_INVERSION_SECCIONES_PENDIENTES = "/bpproyinv/obtener_bp_proyecto_inversion_por_id_sec_pendientes/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_BP_APORTE_CIUDADANO_POR_ID = "/bpproyinv/obtener_bp_aporte_ciudadano_por_id/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_APORTE_CIUDADANO = "/bpproyinv/registrar_bp_aporte_ciudadano";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_APORTE_CIUDADANO = "/bpproyinv/modificar_bp_aporte_ciudadano";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_APORTE = "/bpproyinv/eliminar_bp_proy_inv_aporte/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION = "/bpproyinv/modificar_bp_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_CAMPO_POAI = "/bpproyinv/modificar_bp_proyecto_inversion_campo_poai";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_LOCALIZA = "/bpproyinv/resgitrar_bp_proyecto_inversion_localiza";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_ESPECIF = "/bpproyinv/resgitrar_bp_proyecto_inversion_especif";

    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_ESPECIF = "/bpproyinv/modificar_bp_proyecto_inversion_especif";

    public static final String CORE_CONTROLLER_BPPROYINV_AGREGAR_OBSERVACIONES_BP_PROY_INV = "/bpproyinv/agregar_observaciones_bp_proy_inv";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_META_PLAN = "/bpproyinv/resgitrar_bp_proyecto_inversion_meta_plan";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_META_PLAN = "/bpproyinv/modificar_bp_proyecto_inversion_meta_plan";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_PRODUCTO = "/bpproyinv/resgitrar_bp_proyecto_inversion_producto";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_PRODUCTO = "/bpproyinv/modificar_bp_proyecto_inversion_producto";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS = "/bpproyinv/obtener_todos_bp_proyecto_inversion_de_Acuerdo_a_gestion_de_proyectos";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROYECTO_INVERSION_ACTIVIDAD = "/bpproyinv/resgitrar_bp_proyecto_inversion_actividad";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_ENFOQUE_GENERO_PROYECTO_INVERSION = "/bpproyinv/modificar_enfoque_genero_proyecto_inversion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROYECTO_INVERSION_ACTIVIDAD = "/bpproyinv/modificar_bp_proyecto_inversion_actividad";
    public static final String CORE_CONTROLLER_BPPROYINV_ACTIVIDAD_TIENE_PA_ASOCIADO = "/bpproyinv/actividad_tiene_pa_asociado";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROYECTO_INVERSION_ACTIVIDAD = "/bpproyinv/eliminar_bp_proyecto_inversion_actividad/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROYECTO_INVERSION_ACTIVIDAD_2 = "/bpproyinv/eliminar_bp_proyecto_inversion_actividad_2";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV = "/bpproyinv/obtener_todos_bp_proy_inv_componente_asociados_a_proy_inv";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV = "/bpproyinv/registrar_bp_proy_inv_componente_asociados_a_proy_inv";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POSTERIOR_ASOCIADOS_A_PROY_INV = "/bpproyinv/obtener_todos_bp_proy_inv_posterior_asociados_a_proy_inv";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_FUTURA_ASOCIADOS_A_PROY_INV = "/bpproyinv/obtener_todos_bp_proy_inv_futura_asociados_a_proy_inv";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTOINVERSION_ACTUALIZAR = "/bpproyinv/obtener_todos_bp_proyectoinversion_actualizar";
    public static final String CORE_CONTROLLER_BPPROYINV_BLOQUEAR_BP_PROYECTOINVERSION_ENTIDAD = "/bpproyinv/bloquear_bp_proyectoinversion_entidad/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_DESBLOQUEAR_BP_PROYECTOINVERSION_ENTIDAD = "/bpproyinv/desbloquear_bp_proyectoinversion_entidad/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROYECTOINVERSION_ENTIDAD = "/bpproyinv/obtener_todos_bp_proyectoinversion_entidad/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_FILE_ESTUDIO = "/bpproyinv/obtener_todos_bp_proy_inv_file_estudio";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_FILE_FORMULA = "/bpproyinv/registrar_bp_proy_inv_file_formula";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BP_PROY_INV_FILE_ESTUDIO = "/bpproyinv/registrar_bp_proy_inv_file_estudio";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FILE_ESTUDIO = "/bpproyinv/eliminar_bp_proy_inv_file_estudio/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYINVVIABILIDAD_POR_IDPROYINVERSION = "/bpproyinv/obtener_bpproyinvviabilidad_por_idproyInversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVVIABILIDAD = "/bpproyinv/registrar_bpproyinvviabilidad";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVVIABILIDAD = "/bpproyinv/modificar_bpproyinvviabilidad";

    public static final String CORE_CONTROLLER_BPPROYINV_VALIDAR_REGLAS_DE_NEGOCIO_DE_CADENA_DE_VALOR = "/bpproyinv/validar_reglas_de_negocio_de_cadena_de_valor/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_BPPROYINVFILERESP_POR_ID = "/bpproyinv/obtener__bpproyinvfileresp_por_id/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVFILERESP_FILTRADO = "/bpproyinv/obtener_todos_bpproyinvfileresp_filtrado";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVFILERESP = "/bpproyinv/registrar_bpproyinvfileresp";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BPPROYINVFILERESP = "/bpproyinv/modificar_bpproyinvfileresp";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYINVFILERESP = "/bpproyinv/eliminar_bpproyinvfileresp/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_APORTE_CIUDADANO = "/bpproyinv/eliminar_todos_aporte_ciudadano/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_BPPROYINVAPORTE_CARGADOS_POR_ARCHIVO_POR_IDPROYINVERSION = "/bpproyinv/eliminar_todos_bpproyinvaporte_cargados_por_archivo_por_idproyinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_BPPROYINVAPORTE_CARGADOS_POR_PANTALLA_POR_IDPROYINVERSION = "/bpproyinv/eliminar_todos_bpproyinvaporte_cargados_por_pantalla_por_idproyinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_INICIATIVA_CIUDADANA = "/bpproyinv/eliminar_todos_iniciativa_ciudadana/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_VALIDAR_CERTIFICACION = "/bpproyinv/certificar_bpproyinvfileresp/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_TODOS_BP_PROYECTO_INVERSION_POR_ACTUALIZADO = "/bpproyinv/consultar_todos_bp_proyecto_inversion_por_actualizado";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_TODOS_BP_PROYECTO_INVERSION_POR_ACTUALIZADO_CODIGO_ENTIDAD = "/bpproyinv/consultar_todos_bp_proyecto_inversion_por_actualizado_codigo_entidad/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_VALIDAR_ASOCIACION_DE_ENTIDAD_CON_POT_VIGENTE = "/bpproyinv/validar_asociacion_de_entidad_con_pot_vigente/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_SOLICITUD_AJUSTE_CAP_9 = "/bpproyinv/solicitud_ajuste_cap_9/";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_BPPROYINV_VIABILIDAD_CABEZA = "/bpproyinv/consultar_viabilidad_cabeza_sector/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_PREGUNTAS_VIABILIDAD_POR_ID_PROYECTO_Y_LS_DIRIGIDO = "/bpproyinv/consultar_preguntas_viabilidad_por_id_proyecto_y_preguntas_viabilidad/{idProy}/{idLsDirigido}";
    public static final String CORE_CONTROLLER_BPPROYINV_APROBAR_VERSION_BPPROYECTOINVERSION = "/bpproyinv/aprobar_version_bpproyectoinversion/{id}/{codigoProyecto}/{idPlan}/{codigoEntidad}";
    public static final String CORE_CONTROLLER_BPPROYINV_SOLITAR_AJUSTE_VERSION_BPPROYECTOINVERSION = "/bpproyinv/solicitar_ajuste_version_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_PREGUNTAS_VIABILIDAD_POR_ID_LS_DIRIGIDO = "/bpproyinv/consultar_preguntas_viabilidad_por_id_ls_dirigido/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_BPPREGUNTASVIABILIDADDIRIGIDO_POR_ID_LS_DIRIGIDO = "/bpproyinv/consultar_bppreguntasviabilidaddirigido_por_id_ls_dirigido/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_ACTIVIDAD_POR_ID = "/bpproyinv/consultar_actividad_por_id/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_TODOS_BPPROYINVPREGUNTAVIA = "/bpproyinv/consultar_todos_bpproyinvpreguntavia/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_TODOS_BPPROYINVPREGUNTAVIA = "/bpproyinv/registrar_todos_bpproyinvpreguntavia";

    public static final String CORE_CONTROLLER_BPPROYINV_VALIDAR_ASOCIACIONES_DE_ENTIDAD_CON_OBRASPOT = "/bpproyinv/validar_asociaciones_de_entidad_con_obraspot/{codigoEntidad}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_METAS_CADENA_POR_NIVELES = "/bpproyinv/obtenerMetasCadenaValorPorNivel/{idProyInv}/{idNivel1}/{idNivel2}";
    public static final String CORE_CONTROLLER_BPPROYINV_ENVIAR_DOCUMENTOS_UCM = "/bpproyinv/enviar_documentos_ucm";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_DOCUMENTOS_UCM = "/bpproyinv/consultar_documentos_ucm";
    public static final String CORE_CONTROLLER_BPPROYINV_PUBLICO_NOTIFICAR_ESTADO_GEOPROCESO = "/bpproyinv/publico/notificar-estado-geoproceso";

    // Problematicas
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_POR_ID = "/ipformulacion/obtener_problematica/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICA_POR_ID_CON_SUBLOCALIZACION_Y_UPZUPR_CONCATENADAS = "/ipformulacion/obtener_problematica_con_sublocalizacion_y_upzupr_concatenadas/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POR_COMPROMISO = "/ipformulacion/obtener_problematica_por_compromiso";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_PROBLEMATICA = "/ipformulacion/registrar_pdd_problematica";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POR_ID_COMPROMISO = "/ipformulacion/obtener_problematica_por_id_compromiso/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PROBLEMATICA = "/ipformulacion/modificar_pdd_problematica";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_PROBLEMATICA_MULTIPLES_SUBLOCALIZACIONES_Y_UPZUPR = "/ipformulacion/modificar_pdd_problematica_multiples_sublocalizaciones_y_upzupr";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PROBLEMATICAS_POBLACION_POR_ID_PROBLEMATICA = "/ipformulacion/obtener_problematica_poblacion_por_id_problematica";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_PDD_COMPETENCIAS_ASOCIADAS_POR_ID_SECTOR = "/ipformulacion/obtener_pdd_competencias_asociadas_por_id_sector/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODAS_PDD_COMPETENCIAS_ASOCIADAS = "/ipformulacion/obtener_todas_pdd_competencias_asociadas";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_MODIFICAR_PDD_COMPETENCIA_ASOCIADA = "/ipformulacion/registrar_modificar_pdd_competencia_asociada";

    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_MODIFICAR_PDD_PRB_VALORACION = "/ipformulacion/registrar_modificar_pdd_prb_valoracion";

    // MpEntidadAnualizar
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDPMENTIDADANUALIZAR_POR_IDMPENTIDAD = "/ipformulacion/obtener_todos_pddpmentidadanualizar_por_idmpentidad/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDDMPENTIDADANUALIZAR = "/ipformulacion/registrar_pddmpentidadanualizar";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDDMPENTIDADANUALIZAR = "/ipformulacion/modificar_pddmpentidadanualizar";

    // MpEntidadPot
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDPMENTIDADPOT_POR_IDPROYPOT = "/ipformulacion/obtener_todos_pddpmentidadpot_por_idproypot/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDDMPENTIDADPOT = "/ipformulacion/registrar_pddmpentidadpot";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDDMPENTIDADPOT_POR_IDMPENTPOT = "/ipformulacion/eliminar_pddmpentidadpot_por_idmpentpot/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDDMPENTIDADPOT = "/ipformulacion/modificar_pddmpentidadpot";

    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_PDDMPENTIDAD_CON_ESTRUCTURA_PLAN_DE_DESARROLLO_POR_CODIGOENTIDAD = "/ipformulacion/obtener_todos_pddmpentidad_con_estructura_plan_de_desarrollo_por_codigoentidad";

    /**
     * Modulo IP IPPLANDISTRITAL
     */
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_DESARROLLO = "/ipplandistrital/obtener_componentes_desbalanceados_niveles_por_id_plan_desarrollo/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_LOCAL = "/ipplandistrital/obtener_componentes_desbalanceados_niveles_por_id_plan_local/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD = "/ipplandistrital/obtener_todos_pdd";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_PA = "/ipplandistrital/obtener_todos_pdd_pa";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD = "/ipplandistrital/registrar_pdd";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD = "/ipplandistrital/modificar_pdd";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_ACTIVO = "/ipplandistrital/obtener_todos_pdd_activo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_POR_ID = "/ipplandistrital/obtener_pdd_por_id/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_POR_ID_PLAN_DESARROLLO = "/ipplandistrital/obtener_todos_pdd_nivel/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PA_ACT_UBI_TRANSV_POR_ID_SUBTEMA = "/ipplandistrital/obtener_todos_pa_act_ubi_transv_por_id_subtema/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_META_RESULTADO_POR_PROYECTO = "/ipplandistrital/obtener_pddmr_proyecto";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_NIVEL = "/ipplandistrital/registrar_pdd_nivel";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_NIVEL = "/ipplandistrital/modificar_pdd_nivel";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_META_RESULTADO_PARA_CAPITULOS_DE_FORMULACION = "/ipplandistrital/eliminar_meta_resultado_para_capitulos_de_formulacion/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_META_RESULTADO = "/ipplandistrital/eliminar_meta_resultado/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_INDICADOR_META_RESULTADO = "/ipplandistrital/eliminar_meta_resultado_indicador/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_POTS = "/ipplandistrital/obtener_pots_repo_ip";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDDMETARESULTADO_PARA_PDL_POR_ID = "/ipplandistrital/obtener_pddmr_para_pdl_por_id/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDMETARESULTADO_PARA_PDL_FILTRADO = "/ipplandistrital/obtener_todos_pddmr_para_pdl_filtrado";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_RESULTADO_DISPONIBLES_PARA_ASOCIAR_A_PDL = "/ipplandistrital/obtener_todos_pddmetaresultado_disponibles_para_asociar_a_pdl";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ASOCIACION_META_RESULTADO_A_PDL = "/ipplandistrital/eliminar_asociacion_meta_resultado_a_pdl/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_RESULTADO_A_PDL = "/ipplandistrital/asociar_pdd_meta_resultado_a_pdl";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_RESULTADO_A_PDL = "/ipplandistrital/modificar_pdd_meta_resultado_a_pdl";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDACION_PDD_TEMA_Y_SUB_TEMA = "/ipplandistrital/validacion_pdd_tema_y_sub_tema";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_NIVEL_ATRIBUTO = "/ipplandistrital/registrar_pdd_nivel_atributo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_NIVEL_ATRIBUTO = "/ipplandistrital/modificar_pdd_nivel_atributo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_NIVEL_ATRIBUTO = "/ipplandistrital/eliminar_pdd_nivel_atributo/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_NIVEL = "/ipplandistrital/obtener_todos_pdd_nivel_atributo_por_id_nivel";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODA_ESTRUCTURA_PDD_NIVEL_ATRIBUTO_META_PRODUCTO = "/ipplandistrital/obtener_all_estructura_pdd_nivel_attr_por_id_nivel_hasta_mp";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_POR_ID_ATRIBUTO_PADRE = "/ipplandistrital/obtener_todos_pdd_nivel_atributo_por_id_atributo_padre";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO = "/ipplandistrital/obtener_todos_pdl_nivel_atributo_filtrado";
    /* Resportes IP Fernando D Manjarrés P */
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PROGRAMAS_GOBIERNO = "/ipplandistrital/obtener_programas_gobierno_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VERSIONES = "/ipplandistrital/obtener_versiones_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES = "/ipplandistrital/obtener_niveles_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES_F01 = "/ipplandistrital/obtener_niveles_repo_ip_f01";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_COMPONENTES = "/ipplandistrital/obtener_componentes_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES = "/ipplandistrital/obtener_sectores_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES_LIST_FRONT = "/ipplandistrital/obtener_sectores_combobox";

    /* Resportes IP Fernando D Manjarrés P */
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDL_POR_ID = "/ipplandistrital/obtener_pdl/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDL_NIVEL_POR_ID_PLAN_LOCAL = "/ipplandistrital/obtener_pdl_nivel/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_POR_ID_NIVEL = "/ipplandistrital/obtener_todos_pdl_nivel_atributo_por_id_nivel";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_POR_ID_ATRIBUTO_PADRE = "/ipplandistrital/obtener_todos_pdl_nivel_atributo_por_id_atributo_padre";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NEW = "/ipplandistrital/obtener_todos_pdl_new";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_POR_FILTRO_PDL = "/ipplandistrital/obtener_todos_filtro_pdl";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL = "/ipplandistrital/obtener_todos_pdl";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO_PDD = "/ipplandistrital/obtener_metas_resultado_pdd";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO_PROY_ESTRATEGICO = "/ipplandistrital/obtener_metas_resultado_proy_estrategico/{idAtributo}/{idPdd}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_PRODUCTO_RESULTADO_PDD = "/ipplandistrital/obtener_metas_producto_resultado_pdd";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ENTIDADES_PRODUCTO = "/ipplandistrital/obtener_entidades_producto_pdd";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SECTORES_PRODUCTO = "/ipplandistrital/obtener_sectores_producto_pdd";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDL = "/ipplandistrital/registrar_pdl";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL = "/ipplandistrital/modificar_pdl";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL_NIVEL = "/ipplandistrital/modificar_pdl_nivel";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDL_NIVEL_ATRIBUTO = "/ipplandistrital/registrar_pdl_nivel_atributo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL_NIVEL_ATRIBUTO = "/ipplandistrital/modificar_pdl_nivel_atributo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDL_NIVEL_ATRIBUTO = "/ipplandistrital/eliminar_pdl_nivel_atributo/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO = "/ipplandistrital/obtener_todos_pddindicador_cargado_de_archivo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO_MAS_OPCION_OTROINDICADOR = "/ipplandistrital/obtener_todos_pddindicador_cargado_de_archivo_mas_opcion_otroindicador";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_RESULTADO_INDICADOR = "/ipplandistrital/registrar_indicador_meta_resultado";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO = "/ipplandistrital/registrar_meta_producto";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_PRODUCTO = "/ipplandistrital/modificar_meta_producto";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_META_PRODUCTO = "/ipplandistrital/eliminar_meta_producto/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_INDICADOR = "/ipplandistrital/registrar_meta_producto_indicador";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_META_PRODUCTO_INDICADOR = "/ipplandistrital/modificar_meta_producto_indicador";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_META_PRODUCTO_INDICADOR = "/ipplandistrital/eliminar_meta_producto_indicador/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADOR_META_RESULTADO = "/ipplandistrital/obtener_todos_indicador_mr";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_MR = "/ipplandistrital/obtener_todos_meta_producto_mr";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR = "/ipplandistrital/obtener_todos_meta_producto_indicador";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_INDICADOR_POR_IDMETAPRODUCTO_Y_CODIGOENTIDAD = "/ipplandistrital/obtener_todos_meta_producto_indicador_por_idmetaproducto_y_codigoentidad/{idMetaProducto}/{codigoEntidad}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_ENTIDADES = "/ipplandistrital/obtener_todos_meta_producto_entidades";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_COPIAR_ESTRUCTURA_DE_PDD_A_PDL = "/ipplandistrital/copiar_estructura_de_pdd_a_pdl";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_META_PRODUCTO_POR_DOS_RUTAS = "/ipplandistrital/obtener_todos_meta_producto_por_dos_rutas/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_PDDMETAPRODUCTO_SIN_PRESUPUESTO = "/ipplandistrital/validar_pddmetaproducto_sin_presupuesto/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_COPIAR_A_PLAN_DE_ACCION = "/ipplandistrital/copiar_a_plan_de_accion/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_BALANCEO_PDD = "/ipplandistrital/validar_balanceo/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_BALANCEO_PDL = "/ipplandistrital/validar_balanceo_pdl/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_META_PRODUCTO_POR_ID = "/ipplandistrital/obtener_meta_producto_por_id/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_BLOQUEAR_PPI_POR_ID_PDD = "/ipplandistrital/bloquear_plan_plurianual_de_inversiones/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_CAPITULO8_CIERRE_DE_VERSIONES = "/ipplandistrital/validar_capitulo8_cierre_de_versiones/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TEMAS_POR_ENTIDAD = "/ipplandistrital/obtener_temas_por_codigo_distrital/{id}/{idPdd}/{esAlcaldia}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_INDICADORES_META_PRODUCTO = "/ipplandistrital/obtener_indicadores_meta_producto/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_AVANCE_DE_ENTIDADES = "/ipplandistrital/obtener_avance_de_entidades/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_AVANCE_DE_ENTIDADES_FECHA = "/ipplandistrital/obtener_avance_de_entidades-fecha/{id}/{idPlanificacion}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_INDICADORES_META_RESULTADO = "/ipplandistrital/obtener_indicadores_meta_resultado";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_METAS_RESULTADO = "/ipplandistrital/obtener_metas_resultado/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_SEGUIMIENTO_INDICADOR_META_RESULTADO = "/ipplandistrital/registrar_seguimiento_indicador_meta_resultado";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_METAS_RESULTADO = "/ipplandistrital/registrar_metas_resultado";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_METAS_PRODUCTO_SIN_AVANCE_TODAS_ENTIDADES = "/ipplandistrital/metas_producto_sin_avance_todas_entidades";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SEGUIMIENTO_GENERAL_DE_REGALIAS = "/ipplandistrital/obtener_seguimiento_general_de_regalias/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_SEGUIMIENTO_GENERAL_DE_REGALIAS_AVANCE = "/ipplandistrital/obtener_seguimiento_general_de_regalias_avance/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_PRODUCTO_SEG_POR_ID_META_PRODUCTO = "/ipplandistrital/obtener_todos_pdd_meta_producto_seg_por_id_meta_producto/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_MR_INDICADOR_SEG_POR_ID_IND_MR = "/ipplandistrital/obtener_todos_pdd_mr_indicador_seg_por_id_ind_mr/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_PROYECTO_SGR_AVANCE = "/ipplandistrital/registrar_pdd_proyecto_sgr_avance";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_AVANCE_DE_ENTIDADES = "/ipplandistrital/registrar_avance_de_entidades";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_META_PRODUCTO_SEG = "/ipplandistrital/registrar_pdd_meta_producto_seg";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PA_AFS_PLANIFICACION_POR_ID_PDD_Y_ID_LS_PROCESO = "/ipplandistrital/obtener_pa_afs_planificacion_por_id_pdd_y_id_ls_proceso";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_PDD_META_PRODUCTO = "/ipplandistrital/obtener_estructura_pdd_meta_producto/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_PDD_META_RESULTADO = "/ipplandistrital/obtener_estructura_pdd_meta_resultado/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_NIVEL_ATRIBUTO_POR_ID = "/ipplandistrital/obtener_pdd_nivel_atributo_por_id/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PA_IND_SEGUIMIENTO_POR_ID_IND_META_Y_PLANIFICACION = "/ipplandistrital/obtener_todos_pa_ind_seguimiento_por_id_ind_meta_planificacion/{idIndMeta}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_META_PRODUCTO_POR_ID_PDD_RUTA_NIVEL = "/ipplandistrital/obtener_todos_pdd_meta_producto_por_id_pdd_ruta_nivel/{id}/{esGerencia}";

    /**
     * Modulo IP Plan de ordenamiento territorial
     */
    public static final String CORE_CONTROLLER_IP_POT_MODIFICAR_POT = "/ippot/modificar_pot";
    public static final String CORE_CONTROLLER_IP_POT_RAMA_REGISTRAR_RAMA = "/ippot/registrar_rama_pot";
    public static final String CORE_CONTROLLER_IP_POT_RAMA_OBTENER_TODOS = "/ippot/obtener_todos_pot_rama/{id}";
    public static final String CORE_CONTROLLER_IP_POT_RAMA_OBTENER_TODOS_DESC = "/ippot/obtener_todos_pot_rama_desc/{id}";
    public static final String CORE_CONTROLLER_IP_POT_RAMA_ELIMINAR_RAMA = "/ippot/eliminar_rama_pot/{id}";
    public static final String CORE_CONTROLLER_IP_POT_NIVEL_POT_RAMA_OBTENER_TODOS = "/ippot/obtener_todos_nivel_pot_rama/{id}";
    public static final String CORE_CONTROLLER_IP_POT_NIVEL_POT_NIVEL_OBTENER_TODOS = "/ippot/obtener_todos_nivel_pot_nivel/{id}";
    public static final String CORE_CONTROLLER_IP_POT_NIVEL_REGISTRAR_NIVEL = "/ippot/registrar_nivel_pot";
    public static final String CORE_CONTROLLER_IP_POT_NIVEL_ELIMINAR_NIVEL = "/ippot/eliminar_nivel_pot/{id}";

    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_OBRA_POR_ID_NIVEL_POT = "/ippot/obtener_todos_pot_obra_por_id_nivel_pot";
    public static final String CORE_CONTROLLER_IP_POT_OBRA_REGISTRAR_POT_OBRA = "/ippot/registrar_pot_obra";
    public static final String CORE_CONTROLLER_IP_POT_OBRA_MODIFICAR_POT_OBRA = "/ippot/modificar_pot_obra";
    public static final String CORE_CONTROLLER_IP_POT_OBRA_ELIMINAR_POT_OBRA = "/ippot/eliminar_pot_obra/{id}";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_OBRA_ULTIMO_NIVEL_POT_VIGENTE = "/ippot/obtener_todos_pot_obra_ultimo_nivel_pot_vigente";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_OBRA_ULTIMO_NIVEL_POT_VIGENTE_POR_ENTIDAD = "/ippot/obtener_todos_pot_obra_ultimo_nivel_pot_vigente-por-entidad/{codigoEntidad}";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_OBRASPOT_POR_ENTIDAD = "/ippot/obtener_obraspot_por_entidad/{codigoEntidad}";

    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_INSTUMENTO_POR_ID_POT = "/ippot/obtener_todos_pot_instrumento_por_id_pot";
    public static final String CORE_CONTROLLER_IP_POT_REGISTRAR_POT_INSTUMENTO = "/ippot/registrar_pot_instrumento";
    public static final String CORE_CONTROLLER_IP_POT_MODIFICAR_POT_INSTUMENTO = "/ippot/modificar_pot_instrumento";
    public static final String CORE_CONTROLLER_IP_POT_ELIMINAR_POT_INSTUMENTO = "/ippot/eliminar_pot_instrumento/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_RANGO_PONDERACION = "/ipplandistrital/obtener_todos_pdd_rango_ponderacion";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_RANGO_PONDERACION_POR_ID_PDD = "/ipplandistrital/obtener_rango_ponderacion_por_id_pdd/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_RANGO_PONDERACION = "/ipplandistrital/registrar_rango_ponderacion";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_RANGO_PONDERACION = "/ipplandistrital/modificar_rango_ponderacion";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_RANGO_PONDERACION = "/ipplandistrital/eliminar_rango_ponderacion/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_MP_INDICADOR_ENTIDAD = "/ipplandistrital/registrar_mp_indicador_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_MP_INDICADOR_ENTIDAD = "/ipplandistrital/modificar_mp_indicador_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_MP_INDICADOR_ENTIDAD = "/ipplandistrital/eliminar_mp_indicador_entidad";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI = "/ipplandistrital/eliminar_entidad_y_anualizaciones_al_ppi";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_TEMA_TRANSVERSAL = "/ipplandistrital/eliminar_pdd_tema_transversal/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL = "/ipplandistrital/eliminar_pdd_subtema_transversal/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_SUBTEMA_ENTIDAD = "/ipplandistrital/eliminar_pdd_subtema_entidad";

    /**
     * Modulo BP Iniciativa Ciudadana
     */
    public static final String CORE_CONTROLLER_BP_INCIATIVA_CIUDADANA_OBTENER_TODOS = "/iniciativa_ciudadana/obtener_todos";
    public static final String CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_REGISTRAR = "/iniciativa_ciudadana/registrar";
    public static final String CORE_CONTROLLER_BP_INICIAITIVA_CIUDADANA_OBTENER_POR_ID = "/iniciativa_ciudadana/obtener/{id}";
    public static final String CORE_CONTROLLER_BP_INICIAITIVA_CIUDADANA_OBTENER_TODOS_BP_PROY_INV_INICIATIVA_POR_ID_INICIATIVA = "/bpiniciativaciudadana/obtener_todos_bp_proy_inv_iniciativa_por_id_iniciativa/{id}";
    public static final String CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_ELIMINAR = "/iniciativa_ciudadana/eliminar/{id}";
    public static final String CORE_CONTROLLER_BP_INICIATIVA_CIUDADANA_MODIFICAR = "/iniciativa_ciudadana/modificar";

    /**
     * Modulo reportes ip
     */
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_ESTRUCTURA_DEL_POT = "/ipreporte/generar_reporte_estructura_del_pot/{idPOT}/{formatoArchivo}";
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_ESTRUCTURA_PDD_ESTRUCTURA_POT = "/ipreporte/generar_reporte_estructura_pdd_estructura_pot/{idPOT}/{formatoArchivo}";

    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_SECTOR = "/ipreporte/generar_reporte_estructura_recursos_sector";
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_POR_NIVEL_Y_SECTOR = "/ipreporte/generar_reporte_recursos_por_nivel_y_sector";
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_RECURSOS_GLOBAL = "/ipreporte/generar_reporte_recursos_global";

    public static final String CORE_CONTROLLER_IP_REPORTE_CARGAR_TODOS_SECTORES_SEGURIDAD = "/ipreporte/cargar_todos_sectores_seguridad";

    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PLAN_DE_DESARROLLO_LOCAL = "/ipreporte/generar_reporte_plan_de_desarrollo_local/{idPdl}/{formatoArchivo}";
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PLAN_PLURIANUAL_INVERSION_PARA_CUATRO_ANIOS_POR_ALCALDIA_LOCAL = "/ipreporte/generar_reporte_plan_plurianual_inversion_para_cuatro_anios_por_alcaldia_local/{idPpi}/{formatoArchivo}";

    public static final String CORE_CONTROLLER_IP_REPORTE_OBTENER_PDD_POR_ID_PDD_Y_VERSION = "/ipreporte/obtener_pdd_por_id_pdd_y_version/{idPdd}/{version}";
    public static final String CORE_CONTROLLER_PETICION_IP_REPORTE_OBTENER_PDD_POR_ID_PDD_Y_VERSION = "/ipreporte/obtener_pdd_por_id_pdd_y_version/";
    public static final String CORE_CONTROLLER_IP_REPORTE_OBTENER_HISV_PDD_POR_ID_PDD_Y_VERSION = "/ipreporte/obtener_hisv_pdd_por_id_pdd_y_version/{idPdd}/{version}";
    public static final String CORE_CONTROLLER_PETICION_IP_REPORTE_OBTENER_HISV_PDD_POR_ID_PDD_Y_VERSION = "/ipreporte/obtener_hisv_pdd_por_id_pdd_y_version/";
    public static final String CORE_CONTROLLER_IP_REPORTE_OBTENER_TODOS_HISV_PDD_NIVEL_POR_ID_HISPDD = "/ipreporte/obtener_todos_hisv_pdd_nivel_por_id_hispdd/{idhisPdd}";
    public static final String CORE_CONTROLLER_PETICION_IP_REPORTE_OBTENER_TODOS_HISV_PDD_NIVEL_POR_ID_HISPDD = "/ipreporte/obtener_todos_hisv_pdd_nivel_por_id_hispdd/";
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PONDERACION_DEL_PDL = "/ipreporte/generar_reporte_ponderacion_del_pdl/{idPdl}/{formatoArchivo}";
    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_PDL_META_PRODUCTO_INDICADORES_POR_ID_PDL = "/ipreporte/generar_reporte_pdl_meta_producto_indicadores_por_id_pdl/{idPdl}/{formatoArchivo}";

    public static final String CORE_CONTROLLER_IP_REPORTE_GENERAR_REPORTE_ESTRUCTURA_PDD_POR_SECTOR = "/ipreporte/generar_reporte_estructura_pdd_sector";

    /**
     * Modulo reportes pa
     */

    public static final String CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_ACTIVIDADES_DEL_PROYECTO_SIN_UBICACION_INVERSION = "/pareporte/generar_reporte_actividades_sin_ubicacion";
    public static final String CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_PROYECTO_RECURSOS_SIN_PROGRAMAR = "/pareporte/generar_reporte_proyecto_recursos_sin_programar";
    public static final String CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_ACTIVIDADES_VIGENTES_SIN_PROGRAMAR = "/pareporte/generar_reporte_actividades_vigentes_sin_programar";
    public static final String CORE_CONTROLLER_PA_REPORTE_GENERAR_REPORTE_GRUPO_ETARIO_SIN_PROGRAMACION = "/pareporte/generar_reporte_grupo_etario_sin_programacion";
    public static final String CORE_CONTROLLER_PA_REPORTE_PROY_INV_POLITICAS_PUB_ASOCIADAS = "/pareporte/generar_reporte_proy_inv_politicas_pub_asociadas";

    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_INCONSISTENCIAS = "/pareporte/servicio_general_generacion_de_reportes_inconsistencias";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_PA = "/pareporte/servicio_general_generacion_de_reportes_pa";

    public static final String CORE_CONTROLLER_PA_REPORTE_OBTENER_FECHA_CORTE_REPORTES_PA = "/pareporte/obtener_fecha_corte_reportes_pa/{idPlanificacion}";

    public static final String PETICION_PA_REPORTE_OBTENER_FECHA_CORTE_REPORTES_PA = "/pareporte/obtener_fecha_corte_reportes_pa/";

    public static final String PETICION_PA_REPORTE_OBTENER_FECHA_CORTE_APERTURA_PA = "/pareporte/obtener_fecha_corte_reportes_apertura/";
    public static final String CORE_CONTROLLER_PA_REPORTE_OBTENER_FECHA_CORTE_APERTURA_PA = "/pareporte/obtener_fecha_corte_reportes_apertura/{idPlanificacion}";

    public static final String PETICION_PA_REPORTE_OBTENER_FECHA_CORTE_VALIDACION_PA = "/pareporte/obtener_fecha_corte_reportes_validacion/";
    public static final String CORE_CONTROLLER_PA_REPORTE_OBTENER_FECHA_CORTE_VALIDACION_PA = "/pareporte/obtener_fecha_corte_reportes_validacion/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_SEGUIMIENTO = "/pareporte/servicio_obtener_proyectos_historicos_ia_seguimiento";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_IA_APERTURA = "/pareporte/servicio_obtener_proyectos_historicos_ia_apertura";

    /**
     * Modulo reportes POAI
     */
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_POAI_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_poai_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_IA_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_ia_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CRP_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_crp_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CG_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_cg_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CI_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_ci_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_CT_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_ct_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_GENERAL_GENERACION_DE_REPORTES_UI_SUB_REPORTS = "/pareporte/servicio_general_generacion_de_reportes_ui_sub_reports";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_HISTORICOS_POAI = "/pareporte/servicio_obtener_proyectos_historicos_poai";
    public static final String CORE_CONTROLLER_PA_REPORTE_SERVICIO_OBTENER_PROYECTOS_VA_POAI = "/pareporte/servicio_obtener_proyectos_va_poai";


    /**
     * Mensajes de CRUD
     */
    public static final String MENSAJE_CREAR_COMPROMISO_ESTRATEGICO_CORRECTO = "mensaje_crear_compromiso_estrategico_correcto";
    public static final String MENSAJE_CREAR_PDD_MP_ENTIDAD_CORRECTO = "mensaje_crear_pdd_mp_entidad_correcto";
    public static final String MENSAJE_CREAR_PDD_MP_ENTIDAD_INCORRECTO = "mensaje_crear_pdd_mp_entidad_incorrecto";
    public static final String MENSAJE_JUSTIFICACION_INCONSISTENCIA_CORRECTO = "mensaje_correcto_inconsistencia_justificacion";
    public static final String MENSAJE_ENTIDAD_SIN_PROFESIONAL = "mensaje_entidad_sin_profesional";
    public static final String MENSAJE_CREAR_HIS_V_PDD_CORRECTO = "mensaje_crear_his_v_pdd_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO = "mensaje_modificar_pdd_mp_entidad_correcto";
    public static final String MENSAJE_CONSULTAR_PDD_MP_ENTIDAD_CORRECTO = "mensaje_consultar_pdd_mp_entidad_correcto";
    public static final String MENSAJE_CREAR_PDD_CORRECTO = "mensaje_crear_pdd_correcto";
    public static final String MENSAJE_CREAR_PDD_NIVEL_CORRECTO = "mensaje_crear_pdd_nivel_correcto";
    public static final String MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO = "mensaje_crear_pdd_compromiso_especifico_correcto";
    public static final String MENSAJE_COPIAR_UBICACIONES_CORRECTO = "mensaje_copiar_ubicaciones_correcto";
    public static final String MENSAJE_COPIAR_UBICACIONES_INCORRECTO = "mensaje_copiar_ubicaciones_incorrecto";
    public static final String MENSAJE_COPIAR_UBICACIONES_MAS_UNA_SELECCIONADA = "mensaje_copiar_ubicaciones_mas_una_seleccionada";
    public static final String MENSAJE_COPIAR_UBICACIONES_LIMITE_INCORRECTO = "mensaje_copiar_ubicaciones_limite_incorrecto";
    public static final String MENSAJE_CREAR_PDD_COMPROMISO_CORRECTO = "mensaje_crear_pdd_compromiso_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_COMPROMISO_CORRECTO = "mensaje_modificar_pdd_compromiso_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_PROBLEMATICA_CORRECTO = "mensaje_modificar_pdd_problematica_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO = "mensaje_modificar_pdd_techo_hacienda_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_CORRECTO = "mensaje_crear_bp_proyecto_inversion_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_incorrecto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_INCORRECTO_NOMBRE_REPETIDO = "mensaje_crear_bp_proyecto_inversion_incorrecto_nombre_repetido";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_NO_EXISTE_CONSECUTIVO = "mensaje_crear_bp_proyecto_inversion_no_existe_consecutivo";
    public static final String MENSAJE_CREAR_BP_ASIGNAR_INICIATIVA_CIUDADANA_CORRECTO = "mensaje_asignar_bp_iniciativa_ciudadana_correcto";
    public static final String MENSAJE_CREAR_BP_REGISTRAR_INICIATIVA_CIUDADANA_CORRECTO = "mensaje_registrar_bp_iniciativa_ciudadana_correcto";
    public static final String MENSAJE_CREAR_BP_INICIATIVA_CIUDADANA_INCORRECTO = "mensaje_crear_bp_iniciativa_ciudadana_incorrecto";
    public static final String MENSAJE_RELACIONAR_BP_APORTE_CIUDADANO_CORRECTO = "mensaje_relacionar_bp_aporte_ciudadano_correcto";
    public static final String MENSAJE_RELACIONAR_BP_INICIATIVA_CIUDADANA_CORRECTA = "mensaje_relacionar_bp_iniciativa_ciudadana_correcta";
    public static final String MENSAJE_RELACIONAR_BP_APORTE_CIUDADANO_INCORRECTO = "mensaje_relacionar_bp_aporte_ciudadano_incorrecto";
    public static final String MENSAJE_RELACIONAR_BP_INICIATIVA_CIUDADANA_INCORRECTA = "mensaje_relacionar_bp_iniciativa_ciudadana_incorrecta";
    public static final String MENSAJE_RELACIONAR_BP_APORTE_CIUDADANO_CORRECTO_INCORRECTO = "mensaje_relacionar_bp_aporte_ciudadano_correcto_incorrecto";
    public static final String MENSAJE_RELACIONAR_BP_INICIATIVA_CIUDADANA_CORRECTA_INCORRECTA = "mensaje_relacionar_bp_iniciativa_ciudadana_correcta_incorrecta";
    public static final String MENSAJE_CREAR_BP_APORTE_CIUDADANO_CORRECTO = "mensaje_crear_bp_aporte_ciudadano_correcto";
    public static final String MENSAJE_MODIFICAR_BP_APORTE_CIUDADANO_CORRECTO = "mensaje_modificar_bp_aporte_ciudadano_correcto";
    public static final String MENSAJE_CREAR_BP_APORTE_CIUDADANO_INCORRECTO = "mensaje_crear_bp_aporte_ciudadano_incorrecto";
    public static final String MENSAJE_ELIMINAR_BP_APORTE_CIUDADANO_CORRECTO = "mensaje_eliminar_bp_aporte_ciudadano_correcto";
    public static final String MENSAJE_CREAR_PDD_NIVEL_ATRIBUTO_CORRECTO = "mensaje_crear_pdd_nivel_atributo_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_NIVEL_ATRIBUTO_CORRECTO = "mensaje_modificar_pdd_nivel_atributo_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_NIVEL_ATRIBUTO_CORRECTO = "mensaje_eliminar_pdd_nivel_atributo_correcto";
    public static final String MENSAJE_COPIARESTRUCTURA_ELIMINAR_PDD_NIVEL_ATRIBUTO_INCORRECTO = "mensaje_copiarestructura_eliminar_pdd_nivel_atributo_incorrecto";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_CORRECTO = "mensaje_eliminar_bp_proyecto_inversion_correcto";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_INCORRECTO = "mensaje_eliminar_bp_proyecto_inversion_incorrecto";
    public static final String MENSAJE_CREAR_TODOS_PA_ACT_UBI_POLITICA = "mensaje_crear_todos_pa_act_ubi_politica";
    public static final String MENSAJE_CREAR_TODOS_PA_ACT_UBI_EQUIPAMENTO = "mensaje_crear_todos_pa_act_ubi_equipamento";
    public static final String MENSAJE_CREAR_TODOS_PA_ACT_UBI_TRANSV = "mensaje_crear_todos_pa_act_ubi_transv";

    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO = "mensaje_crear_relacion_proyectoinversion_con_politica_publica_correcto";
    public static final String MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO = "mensaje_modificar_relacion_proyectoinversion_con_politica_publica_correcto";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO = "mensaje_eliminar_relacion_proyectoinversion_con_politica_publica_correcto";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CON_PA = "mensaje_eliminar_relacion_proyectoinversion_con_politica_publica_con_pa";

    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_FILE_ARBOL_CORRECTO = "mensaje_crear_relacion_proyectoinversion_con_file_arbol_correcto";
    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO = "mensaje_crear_relacion_proyectoinversion_con_lineainversion_correcto";
    public static final String MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO = "mensaje_modificar_relacion_proyectoinversion_con_lineainversion_correcto";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO = "mensaje_eliminar_relacion_proyectoinversion_con_lineainversion_correcto";

    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO = "mensaje_crear_relacion_proyectoinversion_con_pddmrindicador_correcto";
    public static final String MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO = "mensaje_modificar_relacion_proyectoinversion_con_pddmrindicador_correcto";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO = "mensaje_eliminar_relacion_proyectoinversion_con_pddmrindicador_correcto";
    public static final String MENSAJE_ELIMINAR_TODOS_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO = "mensaje_eliminar_todos_relacion_proyectoinversion_con_pddmrindicador_correcto";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_FILE_ARBOL_POR_ID = "mensaje_eliminar_bp_proy_inv_file_arbol_por_id";

    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_ESPECIFICO_POR_ID = "mensaje_eliminar_bp_proy_inv_especifico_por_id";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_ESPECIFICO_CON_MP = "mensaje_eliminar_bp_proy_inv_especifico_con_mp";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_META_PLAN_POR_ID = "mensaje_eliminar_bp_proy_inv_meta_plan_por_id";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_META_PLAN_CON_PRODUCTOS = "mensaje_eliminar_bp_proy_inv_meta_plan_con_productos";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_PRODUCTO_POR_ID = "mensaje_eliminar_bp_proy_inv_producto_por_id";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_PRODUCTO_CON_ACTIVIDADES = "mensaje_eliminar_bp_proy_inv_producto_con_actividades";

    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO = "mensaje_crear_relacion_proyectoinversion_con_potobra_correcto";
    public static final String MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO = "mensaje_modificar_relacion_proyectoinversion_con_potobra_correcto";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO = "mensaje_eliminar_relacion_proyectoinversion_con_potobra_correcto";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CON_PA = "mensaje_eliminar_relacion_proyectoinversion_con_potobra_con_pa";
    public static final String MENSAJE_ELIMINAR_TODOS_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO = "mensaje_eliminar_todos_relacion_proyectoinversion_con_potobra_correcto";
    public static final String MENSAJE_ELIMINAR_TODOS_RELACION_PROYECTOINVERSION_CON_POTOBRA_CON_PA = "mensaje_eliminar_todos_relacion_proyectoinversion_con_potobra_con_pa";

    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_VIABILIDAD_CORRECTO = "mensaje_crear_relacion_proyectoinversion_con_viabilidad_correcto";
    public static final String MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_VIABILIDAD_CORRECTO = "mensaje_modificar_relacion_proyectoinversion_con_viabilidad_correcto";

    public static final String MENSAJE_CREAR_RELACION_PROYECTOINVERSION_CON_ARCHIVORESPALDO = "mensaje_crear_relacion_proyectoinversion_con_archivorespaldo";
    public static final String MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_ARCHIVORESPALDO = "mensaje_modificar_relacion_proyectoinversion_con_archivorespaldo";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_ARCHIVORESPALDO = "mensaje_eliminar_relacion_proyectoinversion_con_archivorespaldo";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_APORTE_CIUDADANO_TODOS = "mensaje_eliminar_relacion_proyectoinversion_con_aporte_ciudadano_todos";
    public static final String MENSAJE_ELIMINAR_RELACION_PROYECTOINVERSION_CON_INICIATIVA_CIUDADANA_TODOS = "mensaje_eliminar_relacion_proyectoinversion_con_iniciativa_ciudadana_todos";

    public static final String MENSAJE_MODIFICAR_BPPROYINVACTIVIDAD_CORRECTO = "mensaje_modificar_bpproyinvactividad_correcto";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_CORRECTO = "mensaje_eliminar_bpproyinvactividad_correcto";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_INCORRECTO = "mensaje_eliminar_bpproyinvactividad_incorrecto";
    public static final String MENSAJE_RETIRAR_BPPROYINVACTIVIDAD_INCORRECTO = "mensaje_retirar_bpproyinvactividad_incorrecto";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_INCORRECTO_COMPONENTE = "mensaje_eliminar_bpproyinvactividad_incorrecto_componente";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_SIN_JUSTIFICACION = "mensaje_eliminar_bpproyinvactividad_sin_justificacion";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_ERROR_MAGNITUD_SUMA_CRECIENTE = "mensaje_eliminar_bpproyinvactividad_error_magnitud_suma_creciente";
    public static final String MENSAJE_MODIFICAR_BPPROYINVACTIVIDAD_ERROR_TIENE_SEGUIMIENTO = "mensaje_modificar_bpproyinvactividad_error_tiene_seguimiento";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_ERROR_MAGNITUD_DECRECIENTE = "mensaje_eliminar_bpproyinvactividad_error_magnitud_decreciente";
    public static final String MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_ERROR_MAGNITUD_CONSTANTE = "mensaje_eliminar_bpproyinvactividad_error_magnitud_constante";

    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_CORRECTO = "mensaje_modificar_bp_proyecto_inversion_correcto";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_NO_EXISTE = "mensaje_modificar_bp_proyecto_inversion_poblacion_no_existe";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POB_SEGUIMIENTO_SUPERIOR = "mensaje_modificar_bp_proyecto_inversion_poblacion_seguimiento_superior";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_NUMERO_NO_VALIDO = "mensaje_modificar_bp_proyecto_inversion_poblacion_numero_no_valido";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_INCORRECTO = "mensaje_modificar_bp_proyecto_inversion_incorrecto";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_NOMBRE_POAI_INCORRECTO = "mensaje_modificar_bp_proyecto_inversion_nombre_poai_incorrecto";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_NOMBRE_POAI_CORRECTO = "mensaje_modificar_bp_proyecto_inversion_nombre_poai_correcto";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_TAB_IDENTIFICACION_PROBLEMA = "mensaje_crear_bp_proy_inversion_tab_identificacion_problema";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_LOCALIZA_CORRECTO = "mensaje_crear_bp_proyecto_inversion_localiza_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_LOCALIZA_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_localiza_incorrecto";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_ESPECIF_CORRECTO = "mensaje_crear_bp_proyecto_inversion_especif_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_ESPECIF_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_especif_incorrecto";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ESPECIF_CORRECTO = "mensaje_modificar_bp_proyecto_inversion_especif_correcto";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_META_PLAN_CORRECTO = "mensaje_crear_bp_proyecto_inversion_meta_plan_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_META_PLAN_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_meta_plan_incorrecto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_META_PLAN_ESPECIF = "mensaje_crear_bp_proyecto_inversion_meta_plan_especif";

    public static final String MENSAJE_EDITAR_BP_PROYECTO_INVERSION_META_PLAN_ERROR_IND = "mensaje_editar_bp_proyecto_inversion_meta_plan_error_ind";
    public static final String MENSAJE_EDITAR_BP_PROYECTO_INVERSION_META_PLAN_REPETIDA = "mensaje_editar_bp_proyecto_inversion_meta_plan_repetida";
    public static final String MENSAJE_EDITAR_BP_PROYECTO_INVERSION_META_PLAN_CORRECTO = "mensaje_editar_bp_proyecto_inversion_meta_plan_correcto";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_PRODUCTO_CORRECTO = "mensaje_crear_bp_proyecto_inversion_producto_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_PRODUCTO_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_producto_incorrecto";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_PRODUCTO_CORRECTO = "mensaje_modificar_bp_proyecto_inversion_producto_correcto";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_ACTIVIDAD_CORRECTO = "mensaje_crear_bp_proyecto_inversion_actividad_correcto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_ACTIVIDAD_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_actividad_incorrecto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_ACTIVIDAD_PRODUCTO = "mensaje_crear_bp_proyecto_inversion_actividad_producto";

    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_CORRECTO = "mensaje_crear_bp_proyecto_inversion_financia";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_INCORRECTO = "mensaje_crear_bp_proyecto_inversion_financia_incorrecto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_PROYECTO = "mensaje_crear_bp_proyecto_inversion_financia_proyecto";
    public static final String MENSAJE_CREAR_BP_PROYECTO_INVERSION_FINANCIA_IDS_FUENTES = "mensaje_crear_bp_proyecto_inversion_financia_ids_fuentes";

    public static final String MENSAJE_VALIDACION_SIN_BPPROYINVESPECIFIC = "mensaje_validacion_bpproyinvespecific";
    public static final String MENSAJE_VALIDACION_SIN_BPPROYINVMETAPLAN = "mensaje_validacion_bpproyinvmetaplan";
    public static final String MENSAJE_VALIDACION_SIN_BPPROYINVPRODUCTO = "mensaje_validacion_bpproyinvproducto";
    public static final String MENSAJE_VALIDACION_SIN_BPPROYINVACTIVIDAD = "mensaje_validacion_bpproyinvactividad";
    public static final String MENSAJE_VALIDACION_CADENA_VALOR_CORRECTA = "mensaje_validacion_cadena_valor_correcta";

    public static final String MENSAJE_OBTENER_PDL_VIGENTE = "mensaje_obtener_pdl_vigente";
    public static final String MENSAJE_PDL_VIGENTE_INEXISTENTE = "mensaje_pdl_vigente_inexistente";
    public static final String MENSAJE_NOMBRE_PROYECTO_EXISTE = "mensaje_nombre_proyecto_existe";
    public static final String MENSAJE_PDL_ENTIDAD_NO_ALCALDIA = "mensaje_pdl_entidad_no_alcaldia";

    public static final String MENSAJE_CREAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO = "mensaje_crear_pdd_competencia_asociada_correcto";
    public static final String MENSAJE_CREAR_PDD_PRB_VALORACION_CORRECTO = "mensaje_crear_pdd_prb_valoracion_correcto";

    public static final String MENSAJE_CREAR_PA_ACT_UBI_POLITICA_CORRECTO = "mensaje_crear_pa_act_ubipolitica_correcto";

    public static final String MENSAJE_MODIFICAR_PA_AFS_PLAN_APERTURA_CORRECTO = "mensaje_modificar_pa_AFS_PLA_APERTURA_correcto";

    public static final String MENSAJE_CREAR_COPIA_UBICACIONES_ACTIVIDAD_ASOCIADA_CORRECTO = "mensaje_crear_copia_ubicaciones_actividad_asociada_correcto";

    public static final String MENSAJE_CREAR_PDD_COMPROMISO_INCORRECTO = "mensaje_crear_pdd_compromiso_incorrecto";

    public static final String MENSAJE_CREAR_MODIFICAR_PDD_NIVELES_CORRECTO = "mensaje_crear_modificar_pdd_niveles_correcto";
    public static final String MENSAJE_CREAR_MODIFICAR_PDD_NIVELES_INCORRECTO = "mensaje_crear_modificar_pdd_niveles_incorrecto";
    public static final String MENSAJE_CREAR_PDD_NIVELES_CORRECTO = "mensaje_crear_pdd_niveles_correcto";
    public static final String MENSAJE_CREAR_PDD_NIVELES_INCORRECTO = "mensaje_crear_pdd_niveles_incorrecto";
    public static final String MENSAJE_MODIFICAR_PDD_NIVELES_CORRECTO = "mensaje_modificar_pdd_niveles_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_NIVELES_INCORRECTO = "mensaje_modificar_pdd_niveles_incorrecto";
    public static final String MENSAJE_CREAR_PDL_NIVELES_CORRECTO = "mensaje_crear_pdl_niveles_correcto";
    public static final String MENSAJE_CREAR_PDL_NIVELES_INCORRECTO = "mensaje_crear_pdl_niveles_incorrecto";
    public static final String MENSAJE_CREAR_PDL_NIVELES_CORRECTO_SIN_PDL_NUEVOS = "mensaje_crear_pdl_niveles_correcto_sin_pdl_nuevos";
    public static final String MENSAJE_CREAR_PDL_NIVELES_CORRECTO_SIN_PDL = "mensaje_crear_pdl_niveles_correcto_sin_pdl";

    public static final String MENSAJE_MODIFICAR_COMPROMISO_ESTRATEGICO_CORRECTO = "mensaje_modificar_compromiso_estrategico_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_CORRECTO = "mensaje_modificar_pdd_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_NIVEL_CORRECTO = "mensaje_modificar_pdd_nivel_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO = "mensaje_modificar_pdd_compromiso_especifico_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO = "mensaje_modificar_pdd_competencia_asociada_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_PRB_VALORACION_CORRECTO = "mensaje_modificar_pdd_prb_valoracion_correcto";
    public static final String MENSAJE_MODIFICAR_PDL_CORRECTO = "mensaje_modificar_pdl_correcto";

    public static final String MENSAJE_CREAR_PDDMR_INDICADOR_INCORRECTO = "mensaje_crear_pddmr_indicador_incorrecto";
    public static final String MENSAJE_CREAR_PDDMR_INDICADOR_CORRECTO = "mensaje_crear_pddmr_indicador_correcto";

    public static final String MENSAJE_REGISTRAR_PDD_META_RESULTADO_CORRECTO = "mensaje_registrar_pdd_meta_resultado_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_META_RESULTADO_INCORRECTO = "mensaje_registrar_pdd_meta_resultado_incorrecto";
    public static final String MENSAJE_MODIFICAR_PDD_META_RESULTADO_CORRECTO = "mensaje_modificar_pdd_meta_resultado_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO = "mensaje_modificar_pdd_meta_resultado_incorrecto";
    public static final String MENSAJE_REGISTRAR_PDD_META_RESULTADO_CAPITULO8_CORRECTO = "mensaje_registrar_pdd_meta_resultado_capitulo8_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_META_RESULTADO_CAPITULO8_CORRECTO = "mensaje_modificar_pdd_meta_resultado_capitulo8_correcto";

    public static final String MENSAJE_COPIA_A_PLAN_DE_ACCION_CORRECTO = "mensaje_copia_a_plan_de_accion_correcto";

    public static final String MENSAJE_REGISTRAR_PDD_INDICADOR_CORRECTO = "mensaje_registrar_pdd_indicador_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_INDICADOR_INCORRECTO = "mensaje_registrar_pdd_indicador_incorrecto";
    public static final String MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO = "mensaje_modificar_pdd_indicador_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_INDICADOR_INCORRECTO = "mensaje_modificar_pdd_indicador_incorrecto";
    public static final String MENSAJE_OBTENER_PDD_INDICADOR_CORRECTO = "mensaje_obtener_pdd_indicador_correcto";
    public static final String MENSAJE_OBTENER_PDD_INDICADOR_INCORRECTO = "mensaje_obtener_pdd_indicador_incorrecto";

    public static final String MENSAJE_OBTENER_PDD_COMPROMISO_CORRECTO = "mensaje_obtener_pdd_compromiso_correcto";
    public static final String MENSAJE_OBTENER_PDD_COMPROMISO_INCORRECTO = "mensaje_obtener_pdd_compromiso_incorrecto";

    public static final String MENSAJE_ELIMINAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO = "mensaje_eliminar_pdd_compromiso_especifico_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_COMPROMISO_ESPECIFICO_INCORRECTO = "mensaje_eliminar_pdd_compromiso_especifico_incorrecto";

    public static final String MENSAJE_OBTENER_TODOS_HISVPDDCOMPROMISO_CORRECTO = "mensaje_obtener_todos_hisvpddcompromiso_correcto";
    public static final String MENSAJE_OBTENER_TODOS_COMPROMISO_ESTRATEGICO_CORRECTO = "mensaje_obtener_todos_compromisoestrategico_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_CORRECTO = "mensaje_obtener_todos_pdd_correcto";
    public static final String MENSAJE_OBTENER_METAS_COMPROMISO_ESTRATEGICO_CORRECTO = "mensaje_obtener_metas_compromiso_estrategico_correcto";
    public static final String MENSAJE_OBTENER_PDD_METAS_RESULTADO_CORRECTO = "mensaje_obtener_pdd_metas_resultado_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_NIVEL_CORRECTO = "mensaje_obtener_todos_pdd_nivel_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_POR_ID_PLAN_DESARROLLO_CORRECTO = "mensaje_obtener_todos_pdd_compromiso_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_CORRECTO = "mensaje_obtener_todos_pdd_compromiso_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO = "mensaje_obtener_todos_pdd_compromiso_especifico_por_id_compromiso";
    public static final String MENSAJE_OBTENER_TODOS_COMPONENTES_DESBALANCEADOS_NIVELES_POR_ID_PLAN_DESARROLLO = "mensaje_obtener_todos_componentes_desbalanceados_niveles_por_id_plan_desarrollo";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO = "mensaje_obtener_todos_bp_proyecto_inversion_correcto";
    public static final String MENSAJE_FALTA_CERTIFICADO_POT_BP = "mensaje_falta_certificado_pot_bp";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_ACTUAIZAR_CORRECTO = "mensaje_obtener_todos_bp_proyecto_inversion_actualizar_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_POR_ENTIDAD_CORRECTO = "mensaje_obtener_todos_bp_proyecto_inversion_por_entidad_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROY_INV_FILE_CORRECTO = "mensaje_obtener_todos_bp_proy_inv_file_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_TERRITORIALIZACIONES_PROYECTO_INVERSION_CORRECTO = "mensaje_obtener_todos_bp_territorializaciones_proyecto_inversion_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_UPL_PROYECTO_INVERSION_CORRECTO = "mensaje_obtener_todos_bp_upl_proyecto_inversion_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_FILE_ARBOL_PROYECTO_INVERSION_CORRECTO = "mensaje_obtener_todos_bp_file_arbol_proyecto_inversion_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_APORTE_CIUDADANO_CORRECTO = "mensaje_obtener_todos_bp_aporte_ciudadano_correcto";
    public static final String MENSAJE_OBTENER_BP_PROYECTO_INVERSION_CORRECTO = "mensaje_obtener_bp_proyecto_inversion_correcto";
    public static final String MENSAJE_OBTENER_BP_PROYECTO_INVERSION_INCORRECTO = "mensaje_obtener_bp_proyecto_inversion_incorrecto";
    public static final String MENSAJE_OBTENER_BP_APORTE_CIUDADANO_CORRECTO = "mensaje_obtener_bp_aporte_ciudadano_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_CORRECTO = "mensaje_obtener_todos_pdd_nivel_atributo_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROY_INV_APORTE_CORRECTO = "mensaje_obtener_todos_bp_proy_inv_aporte";
    public static final String MENSAJE_OBTENER_TODOS_PDD_META_RESULTADO_SEG_CORRECTO = "mensaje_obtener_todos_pdd_meta_resultado_seg_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_PROYECTO_SGR_CORRECTO = "mensaje_obtener_todos_pdd_proyecto_sgr_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_META_PRODUCTO_SEG_CORRECTO = "mensaje_obtener_todos_pdd_meta_producto_seg_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_MR_INDICADOR_SEG_CORRECTO = "mensaje_obtener_todos_pdd_mr_indicador_seg_correcto";
    public static final String MENSAJE_OBTENER_PDD_NIVEL_ATRIBUO_CORRECTO = "mensaje_obtener_pdd_nivel_atributo_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_PROYECTO_SGR_AVANCE_CORRECTO = "mensaje_obtener_todos_pdd_proyecto_sgr_avance_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_MR_INDICADOR_CORRECTO = "mensaje_obtener_todos_pdd_mr_indicador_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_POR_ID_ENT_ARMONIZA_CORRECTO = "mensaje_obtener_todos_pdd_ent_armoniza_por_id_ent_armoniza_correcto";
    public static final String MENSAJE_ELIMINAR_PROYECTO_NUEVO_PDD_VIGENTE_NO_ENCONTRADO = "mensaje_eliminar_proyecto_nuevo_pdd_vigente_no_encontrado";
    public static final String MENSAJE_ELIMINAR_PROYECTO_NUEVO_ARMONIZACION_ENTIDAD_CERRADA = "mensaje_eliminar_proyecto_nuevo_armonizacion_entidad_cerrada";
    public static final String MENSAJE_ELIMINAR_PROYECTO_NUEVO_EXITOSO = "mensaje_eliminar_proyecto_nuevo_exitoso";
    public static final String MENSAJE_ELIMINAR_PROYECTO_NUEVO_YA_NO_EXISTE = "mensaje_eliminar_proyecto_nuevo_ya_no_existe";
    public static final String MENSAJE_OBTENER_TODOS_PDD_ENT_ARMONIZA_ENTIDAD_NO_ENCONTRADA = "mensaje_obtener_todos_pdd_ent_armoniza_entidad_no_encontrada";
    public static final String MENSAJE_OBTENER_TODOS_PDD_ARMONIZACION_PROY_DISTRIBUCION_SALDO_LIBRE_AFECTACION_INCORRECTO = "mensaje_obtener_todos_pdd_armonizacion_proy_distribucion_saldo_libre_afectacion_incorrecto";
    public static final String MENSAJE_REGISTRO_EVENTO_ARMONIZACION_ENTIDAD_INCORRECTO = "mensaje_registro_evento_armonizacion_entidad_incorrecto";
    public static final String MENSAJE_PDD_VIGENTE_O_PDD_FORMULACION_NO_ENCONTRADO = "mensaje_pdd_vigente_o_pdd_formulacion_no_encontrado";
    public static final String MENSAJE_FINALIZAR_ARMONIZACION_FALTAN_ENTIDADES_POR_CERRAR_ARMONIZACION = "mensaje_finalizar_armonizacion_faltan_entidades_por_cerrar_armonizacion";
    public static final String MENSAJE_FINALIZAR_ARMONIZACION_CORRECTO = "mensaje_finalizar_armonizacion_correcto";
    public static final String MENSAJE_FINALIZAR_ARMONIZACION_ENTIDAD_CORRECTO = "mensaje_finalizar_armonizacion_entidad_correcto";
    public static final String MENSAJE_OBTENER_PROYECTOS_DEL_BANCO_PARA_AGREGACION_ARMONIZACION_PDD_SALIENTE_NO_ENCONTRADO = "mensaje_obtener_proyectos_del_banco_para_agregacion_armonizacion_pdd_saliente_no_encontrado";
    public static final String MENSAJE_CERRAR_ARMONIZACION_ENTIDAD_DIFERENCIA_DE_SALDOS_DIFERENTE_DE_CERO = "mensaje_cerrar_armonizacion_entidad_diferencia_de_saldos_diferente_de_cero";
    public static final String MENSAJE_CERRAR_ARMONIZACION_ENTIDAD_CERRADA_CORRECTAMENTE = "mensaje_cerrar_armonizacion_entidad_cerrada_correctamente";
    public static final String MENSAJE_ABRIR_ARMONIZACION_ENTIDAD_CORRECTO = "mensaje_abrir_armonizacion_entidad_correcto";
    public static final String MENSAJE_CERRAR_ARMONIZACION_ENTIDAD_PROYECTOS_SIN_SALDO = "mensaje_cerrar_armonizacion_entidad_proyectos_sin_saldo";
    public static final String MENSAJE_CERRAR_ARMONIZACION_PROCESO_ARMONIZACION_ABIERTO_INCORRECTO = "mensaje_cerrar_armonizacion_proceso_armonizacion_abierto_incorrecto";
    public static final String MENSAJE_OBTENER_PROYECTOS_PARA_AGREGACION_ARMONIZACION_PROCESO_NO_ENCONTRADO = "mensaje_obtener_proyectos_para_agregacion_armonizacion_proceso_no_encontrado";
    public static final String MENSAJE_OBTENER_PROYECTOS_PARA_AGREGACION_ARMONIZACION_PROCESO_CERRADO = "mensaje_obtener_proyectos_para_agregacion_armonizacion_proceso_cerrado";
    public static final String MENSAJE_OBTENER_PROYECTOS_PARA_AGREGACION_ARMONIZACION_CORRECTO = "mensaje_obtener_proyectos_para_agregacion_armonizacion_correcto";
    public static final String MENSAJE_ABRIR_ARMONIZACION_PROCESO_ARMONIZACION_CERRADO_INCORRECTO = "mensaje_abrir_armonizacion_proceso_armonizacion_abierto_incorrecto";
    public static final String MENSAJE_OBTENER_ARMONIZACION_ENTIDAD_PDD_SALIENTE_NO_ENCONTRADO = "mensaje_obtener_armonizacion_entidad_pdd_saliente_no_encontrado";
    public static final String MENSAJE_ABRIR_ARMONIZACION_ENTIDAD_PDD_SALIENTE_PROCESO_FINALIZADO = "mensaje_abrir_armonizacion_entidad_pdd_saliente_proceso_finalizado";
    public static final String MENSAJE_ARMONIZACION_FINALIZADA_CORRECTAMENTE = "mensaje_armonizacion_finalizada_correctamente";
    public static final String MENSAJE_FINALIZAR_ARMONIZACION_FALTAN_ENTIDADES_POR_CERRRAR = "mensaje_finalizar_armonizacion_faltan_entidades_por_cerrrar";
    public static final String MENSAJE_FECHA_LIMITE_ALCANZADA_PARA_ARMONIZACION_ENTIDAD = "mensaje_fecha_limite_alcanzada_para_armonizacion_entidad";
    public static final String MENSAJE_OBTENER_DISTRIBUCION_SALDO_LIBRE_AFECTACION_PDD_SALIENTE_NO_ENCONTRADO = "mensaje_obtener_distribucion_saldo_libre_afectacion_pdd_saliente_no_encontrado";
    public static final String MENSAJE_ACTUALIZACION_ESTADO_FINALIZADO_CUMPLIMIENTO_PA_INDICADOR_CORRECTO = "mensaje_actualizacion_estado_finalizado_cumplimiento_pa_indicador_correcto";

    public static final String MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_POR_ACTUALIZADO_CORRECTO = "mensaje_obtener_todos_bp_proyecto_inversion_por_actualizado_correcto";

    public static final String MENSAJE_OBTENER_PDD_META_RESULTADO_INDICADOR_CORRECTO = "mensaje_obtener_pdd_meta_resultado_indicador_correcto";

    public static final String MENSAJE_OBTENER_PDD_META_RESULTADO_POR_PROYECTO = "mensaje_obtener_pdd_meta_resultado_por_proyecto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA_POR_ID_SECTOR_CORRECTO = "mensaje_obtener_todos_pdd_competencia_asociada_por_id_sector";
    public static final String MENSAJE_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA_POR_ID_SECTOR_INCORRECTO = "mensaje_obtener_todos_pdd_competencia_asociada_por_id_sector_incorrecto";
    public static final String MENSAJE_OBTENER_PDD_PRB_VALORACION_POR_ID_PROBLEMATICA_Y_MOMENTO = "mensaje_obtener_pdd_prb_valoracion";

    public static final String MENSAJE_REGISTRAR_PDD_PBR_POBLACION_CORRECTO = "mensaje_registrar_pdd_pbr_poblacion_correcto";
    public static final String MENSAJE_REGISTRO_REPETIDO_PDD_PBR_POBLACION = "mensaje_registro_repetido_pdd_pbr_poblacion";
    public static final String MENSAJE_MODIFICAR_PDD_PBR_POBLACION_CORRECTO = "mensaje_modificar_pdd_pbr_poblacion_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_PBR_POBLACION_CORRECTO = "mensaje_eliminar_pdd_pbr_poblacion_correcto";

    public static final String MENSAJE_OBTENER_PDD_CORRECTO = "mensaje_obtener_pdd_correcto";

    public static final String MENSAJE_OBTENER_PDL_CORRECTO = "mensaje_obtener_pdl_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDL_CORRECTO = "mensaje_obtener_todos_pdl_correcto";

    public static final String MENSAJE_CREAR_PDL_CORRECTO = "mensaje_crear_pdl_correcto";
    public static final String MENSAJE_CREAR_PDL_INCORRECTO = "mensaje_crear_pdl_incorrecto";

    public static final String MENSAJE_CREAR_PDL_ESTADO_VIGENTE = "mensaje_crear_pdl_estado_vigente";

    public static final String MENSAJE_CREAR_PDL_SIN_PDD_ESTADO_VIGENTE = "mensaje_crear_pdl_sin_pdd_estado_vigente";

    public static final String MENSAJE_OBTENER_PDL_NIVEL_CORRECTO = "mensaje_obtener_pdl_nivel_correcto";
    public static final String MENSAJE_CREAR_PDL_NIVEL_CORRECTO = "mensaje_crear_pdl_nivel_correcto";
    public static final String MENSAJE_MODIFICAR_PDL_NIVEL_CORRECTO = "mensaje_modificar_pdl_nivel_correcto";

    public static final String MENSAJE_PDL_ESTADO_VIGENTE = "mensaje_pdl_estado_vigente";

    public static final String MENSAJE_OBTENER_PDL_NIVEL_ATRIBUTO_CORRECTO = "mensaje_obtener_pdl_nivel_atributo_correcto";
    public static final String MENSAJE_CREAR_PDL_NIVEL_ATRIBUTO_CORRECTO = "mensaje_crear_pdl_nivel_atributo_correcto";

    public static final String MENSAJE_OBTENER_REPORTE_CORRECTO = "mensaje_obtener_reporte_correcto";
    public static final String MENSAJE_OBTENER_REPORTE_INCORRECTO = "mensaje_obtener_reporte_incorrecto";
    public static final String MENSAJE_NO_HAY_INFORMACION_RELACIONADA = "mensaje_no_hay_informacion_relacionada";
    public static final String MENSAJE_OBTENER_REPORTE_INFO_VACIA = "mensaje_obtener_reporte_info_vacia";
    public static final String MENSAJE_OBTENER_REPORTE_BACKGROUND = "mensaje_obtener_reporte_background";
    public static final String MENSAJE_REPORTE_BACKGROUND_EN_PROCESO = "mensaje_reporte_background_en_proceso";

    public static final String MENSAJE_OBTENER_METAS_COMPROMISO_ESTRATEGICO_INCORRECTO = "mensaje_obtener_metas_compromiso_estrategico_incorrecto";
    public static final String MENSAJE_OBTENER_PDD_METAS_RESULTADO_INCORRECTO = "mensaje_obtener_pdd_metas_resultado_incorrecto";
    public static final String MENSAJE_OBTENER_PDD_META_PRODUCTO_CORRECTO = "mensaje_obtener_pdd_meta_producto_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_META_PRODUCTO_CORRECTO = "mensaje_eliminar_pdd_meta_producto_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_META_PRODUCTO_CORRECTO = "mensaje_registrar_pdd_meta_producto_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_META_PRODUCTO_CORRECTO = "mensaje_modificar_pdd_meta_producto_correcto";
    public static final String MENSAJE_PDD_META_PRODUCTO_CON_ASOCIACIONES_EN_MPANUALIZAR = "mensaje_pdd_meta_producto_con_asociaciones_en_mpanualizar";
    public static final String MENSAJE_PDD_META_PRODUCTO_CON_ASOCIACIONES_EN_MPENTIDADANUALIZAR = "mensaje_pdd_meta_producto_con_asociaciones_en_mpentidadanualizar";

    public static final String MENSAJE_ELIMINAR_PDD_META_RESULTADO_CORRECTO = "mensaje_eliminar_pdd_meta_resultado_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_META_RESULTADO_INCORRECTO = "mensaje_eliminar_pdd_meta_resultado_incorrecto";
    public static final String MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_INCORRECTO = "mensaje_eliminar_pdd_meta_resultado_con_asociacion_incorrecto";
    public static final String MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_A_PDL_INCORRECTO = "mensaje_eliminar_pdd_meta_resultado_con_asociacion_a_pdl_incorrecto";
    public static final String MENSAJE_ELIMINAR_PDD_META_RESULTADO_INDICADOR_CORRECTO = "mensaje_eliminar_pdd_meta_resultado_correcto";
    public static final String MENSAJE_PDD_ESTADO_FORMULACION = "mensaje_pdd_estado_formulacion";
    public static final String MENSAJE_PDD_ESTADO_VIGENTE = "mensaje_pdd_estado_vigente";
    public static final String MENSAJE_PDD_ESTADO_FINALIZADO = "mensaje_pdd_estado_finalizado";
    public static final String MENSAJE_PDD_NIVEL_ESTADO_FORMULACION = "mensaje_pdd_nivel_estado_formulacion";
    public static final String MENSAJE_PDD_NIVEL_ESTADO_FINALIZADO = "mensaje_pdd_nivel_estado_finalizado";
    public static final String MENSAJE_REGISTRAR_PDD_NIVEL_ESTADO_VIGENTE = "mensaje_registrar_pdd_nivel_estado_vigente";
    public static final String MENSAJE_PDD_DEVOLVER_ESTADO = "mesanej_pdd_devolver_estado";
    public static final String MENSAJE_PDD_MODIFICAR_SIN_NIVELES = "mesanej_pdd_modificar_sin_niveles";
    public static final String MENSAJE_VALIDACION_PDDNUMERONIVELES_ASOCIACIONES_EXISTENTES = "mensaje_validacion_pddnumeroniveles_asociaciones_existentes";
    public static final String MENSAJE_VALIDACION_PDDVIGENCIAS_ASOCIACIONES_EXISTENTES = "mensaje_validacion_pddvigencias_asociaciones_existentes";

    public static final String MENSAJE_PDL_ESTADO_FINALIZADO = "mensaje_pdl_estado_finalizado";

    public static final String MENSAJE_OBTENER_TODOS_POT_OBRA_CORRECTO = "mensaje_obtener_todos_pot_obra_correcto";
    public static final String MENSAJE_OBTENER_TODOS_POT_OBRA_INCORRECTO = "mensaje_obtener_todos_pot_obra_incorrecto";

    public static final String MENSAJE_OBTENER_TODOS_POT_INTRUMENTO_CORRECTO = "mensaje_obtener_todos_pot_intrumento_correcto";
    public static final String MENSAJE_CREAR_POT_INSTRUMENTO_EXITOSO = "mensaje_crear_pot_instrumento_exitoso";
    public static final String MENSAJE_MODIFICAR_POT_INSTRUMENTO_EXITOSO = "mensaje_modificar_pot_instrumento_exitoso";
    public static final String MENSAJE_ELIMINAR_POT_INSTRUMENTO_EXITOSO = "mensaje_eliminar_pot_instrumento_exitoso";

    public static final String MENSAJE_CREAR_POT_OBRA_EXITOSO = "mensaje_crear_pot_obra_exitoso";
    public static final String MENSAJE_CREAR_POT_OBRA_EXITOSO_SIN_ENTIDADES = "mensaje_crear_pot_obra_exitoso_sin_entidades";
    public static final String MENSAJE_MODIFICAR_POT_OBRA_EXITOSO = "mensaje_modificar_pot_obra_exitoso";
    public static final String MENSAJE_ELIMINAR_POT_OBRA_EXITOSO = "mensaje_eliminar_pot_obra_exitoso";
    public static final String MENSAJE_ELIMINAR_POT_OBRA_CON_ASOCIACIONES = "mensaje_eliminar_pot_obra_con_asociaciones";

    public static final String MENSAJE_OBTENER_TODOS_POT_CORRECTO = "mensaje_obtener_todos_pot_correcto";
    public static final String MENSAJE_CREAR_POT_EXITOSO = "mensaje_crear_pot_exitoso";
    public static final String MENSAJE_CREAR_POT_INCORRECTO = "mensaje_crear_pot_incorrecto";
    public static final String MENSAJE_CREAR_POT_INCORRECTO_VIGENTE = "mensaje_crear_pot_incorrecto_vigente";
    public static final String MENSAJE_MODIFICAR_POT_CORRECTO = "mensaje_editar_pot_correcto";

    public static final String MENSAJE_CREAR_POT_RAMA_CORRECTO = "mensaje_crear_pot_rama_correcto";
    public static final String MENSAJE_OBTENER_TODOS_POT_RAMA_CORRECTO = "mensaje_obtener_todos_pot_rama_correcto";
    public static final String MENSAJE_ELIMINAR_RAMA_POT_CORRECTO = "mensaje_eliminar_rama_pot_correcto";
    public static final String MENSAJE_ELIMINAR_RAMA_POT_INCORRECTO = "mensaje_eliminar_rama_pot_incorrecto";

    public static final String MENSAJE_OBTENER_TODOS_POT_NIVEL_CORRECTO = "mensaje_obtener_todos_pot_nivel_correcto";
    public static final String MENSAJE_VALIDACION_ARBOL_POT_INCORRECTO = "mensaje_validacion_arbol_pot_incorrecto";
    public static final String MENSAJE_VALIDACION_ARBOL_POT_CORRECTO = "mensaje_validacion_arbol_pot_correcto";
    public static final String MENSAJE_CREAR_POT_NIVEL_CORRECTO = "mensaje_crear_pot_nivel_correcto";
    public static final String MENSAJE_ELIMINAR_NIVEL_POT_CORRECTO = "mensaje_eliminar_nivel_pot_correcto";
    public static final String MENSAJE_ELIMINAR_NIVEL_POT_INCORRECTO = "mensaje_eliminar_nivel_pot_incorrecto";

    public static final String MENSAJE_OBTENER_TODOS_PDD_RANGO_PONDERACION = "mensaje_obtener_todos_pdd_rango_ponderacion";
    public static final String MENSAJE_ELIMINAR_PDD_RANGO_PONDERACION_CORRECTO = "mensaje_eliminar_pdd_rango_ponderacion_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_CORRECTO = "mensaje_registrar_pdd_rango_ponderacion_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_INCORRECTO = "mensaje_registrar_pdd_rango_ponderacion_incorrecto";
    public static final String MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_RANGOS_INCORRECTOS = "mensaje_registrar_pdd_rango_ponderacion_rangos_incorrectos";

    public static final String MENSAJE_MODIFICAR_PDD_RANGO_PONDERACION_CORRECTO = "mensaje_modificar_pdd_rango_ponderacion_correcto";
    public static final String MENSAJE_ELIMINAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI_CORRECTO = "mensaje_eliminar_entidad_y_anualizaciones_al_ppi_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_TEMA_TRANSVERSAL_CORRECTO = "mensaje_eliminar_pdd_tema_transversal_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO = "mensaje_eliminar_pdd_subtema_transversal_correcto";
    public static final String MENSAJE_ELIMINAR_PDD_SUBTEMA_ENTIDAD_CORRECTO = "mensaje_eliminar_pdd_subtema_entidad_correcto";

    public static final String MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_CORRECTO = "mensaje_obtener_bp_proy_inv_actividad_correcto";
    public static final String MENSAJE_OBTENER_BP_PROY_INV_ACTIVIDAD_INCORRECTO = "mensaje_obtener_bp_proy_inv_actividad_incorrecto";
    public static final String MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_INCORRECTO = "mensaje_obtener_pa_actividad_asociada_incorrecto";
    public static final String MENSAJE_OBTENER_PA_ACTIVIDAD_ASOCIADA_CORRECTO = "mensaje_obtener_pa_actividad_asociada_correcto";
    public static final String MENSAJE_OBTENER_PA_ACT_UBICACION_CORRECTO = "mensaje_obtener_pa_act_ubicacion_correcto";
    public static final String MENSAJE_OBTENER_PA_ACT_UBICACION_INCORRECTO = "mensaje_obtener_pa_act_ubicacion_incorrecto";
    public static final String MENSAJE_OBTENER_PA_AFS_PLAN_VALIDACION_CORRECTO = "mensaje_obtener_pa_afs_plan_validacion_correcto";
    public static final String MENSAJE_OBTENER_PA_AFS_PLAN_VALIDACION_INCORRECTO = "mensaje_obtener_pa_afs_plan_validacion_incorrecto";
    public static final String MENSAJE_OBTENER_PA_CRP_CORRECTO = "mensaje_obtener_pa_crp_correcto";
    public static final String MENSAJE_OBTENER_PA_CRT_SEG_CORRECTO = "mensaje_obtener_pa_crt_seg_correcto";

    public static final String MENSAJE_ASOCIAR_PLAN_LOCAL_INCORRECTO = "mensaje_asociar_plan_local_incorrecto";
    public static final String MENSAJE_ASOCIAR_PLAN_DESARROLLO_INCORRECTO = "mensaje_asociar_plan_desarrollo_incorrecto";

    public static final String MENSAJE_OBTENER_BP_PROY_INV_GRUPO_CORRECTO = "mensaje_obtener_bp_proy_inv_grupo_correcto";
    public static final String MENSAJE_OBTENER_BP_PROY_INV_GRUPO_INCORRECTO = "mensaje_obtener_bp_proy_inv_grupo_incorrecto";

    public static final String MENSAJE_OBTENER_PA_ACT_UBI_TRANSV_CORRECTO = "mensaje_obtener_pa_act_ubi_transv_correcto";
    public static final String MENSAJE_OBTENER_PA_ACT_UBI_TRANSV_INCORRECTO = "mensaje_obtener_pa_act_ubi_transv_incorrecto";

    public static final String MENSAJE_OBTENER_PA_ACT_UBI_POT_OBRA_INCORRECTO = "mensaje_obtener_pa_act_ubi_pot_obra_incorrecto";

    public static final String MENSAJE_OBTENER_PA_ACT_UBI_EQUIPAMENTO_CORRECTO = "mensaje_obtener_pa_act_ubi_equipamento_correcto";
    public static final String MENSAJE_OBTENER_PA_ACT_UBI_EQUIPAMENTO_INCORRECTO = "mensaje_obtener_pa_act_ubi_equipamento_incorrecto";
    public static final String MENSAJE_OBTENER_PA_ACT_UBI_POLITICA_CORRECTO = "mensaje_obtener_pa_act_ubi_politica_correcto";
    public static final String MENSAJE_OBTENER_PA_ACT_UBI_POLITICA_INCORRECTO = "mensaje_obtener_pa_act_ubi_politica_incorrecto";

    /**
     * Mensajes de error
     */
    public static final String MENSAJE_NO_ENCONTRADO = "No se encontro el mensaje seleccionado";
    public static final String MENSAJE_ARCHIVO_PROCESADO_NO_ENCONTRADO = "mensaje_archivo_procesado_no_encontrado";
    public static final String MENSAJE_BANCO_DE_PROYECTOS_NO_ENCONTRADO = "mensaje_banco_de_proyectos_no_encontrado";
    public static final String MENSAJE_COMPONENTE_GASTO_NO_ENCONTRADO = "mensaje_componente_gasto_no_encontrado";
    public static final String MENSAJE_CONFIGURACION_CARGUE_ARCHIVO_NO_ENCONTRADO = "mensaje_configuracion_archivo_no_encontrado";
    public static final String MENSAJE_ENTIDAD_NO_ENCONTRADO = "mensaje_entidad_no_encontrado";
    public static final String MENSAJE_SEGUIMIENTO_TAREA_ELIMINADO_CORRECTAMENTE = "mensaje_seguimiento_tarea_eliminado_correctamente";
    public static final String MENSAJE_SEGUIMIENTO_IND_ELIMINADO_CORRECTAMENTE = "mensaje_seguimiento_ind_eliminado_correctamente";
    public static final String MENSAJE_MPENTIDAD_CON_ANUALIZACIONES = "mensaje_mpentidad_con_anualizaciones";
    public static final String MENSAJE_ERROR_TEMA_TRANSVERSAL_CON_SUBTEMAS_ASOCIADOS = "mensaje_error_tema_transversal_con_subtemas_asociados";//
    public static final String MENSAJE_ERROR_SUBTEMA_TRANSVERSAL_CON_REGISTROS_ASOCIADOS = "mensaje_error_subtema_transversal_con_registros_asociados";//
    public static final String MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN = "mensaje_entidad_no_existente_bd_segplan";
    public static final String MENSAJE_ENTIDADES_NO_EXISTENTES_BD_SEGPLAN = "mensaje_entidades_no_existentes_bd_segplan";
    public static final String MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGURIDAD = "mensaje_entidad_no_existente_bd_seguridad";
    public static final String MENSAJE_LISTA_UBICACION_NO_ENCONTRADO = "mensaje_lista_ubicacion_no_encontrado";
    public static final String MENSAJE_ACTIVIDAD_ASOCIADA_NO_ENCONTRADA = "mensaje_actividad_asociada_no_encontrada";
    public static final String MENSAJE_PROY_INV_ACTIVIDAD_NO_ENCONTRADO = "mensaje_proy_inv_actividad_no_encontrado";

    public static final String MENSAJE_CUOTA_POAI_GLOBAL_NO_ABIERTA = "mensaje_cuota_poai_global_no_abierta";

    public static final String MENSAJE_LISTA_VACIA = "mensaje_lista_vacia";

    public static final String MENSAJE_ENTIDAD_POT_RELACIONADA = "mensaje_entidad_pot_relacionada";

    public static final String MENSAJE_REGISTRO_YA_EXISTENTE = "mensaje_registro_ya_existente";
    public static final String MENSAJE_REGISTRO_NO_EXISTENTE = "mensaje_registro_no_existente";
    public static final String MENSAJE_DIRIGIDO_REGISTROS_HIJOS = "mensaje_dirigido_registros_hijos";
    public static final String MENSAJE_EQUIPAMIENTO_NO_ENCONTRADO = "mensaje_equipamiento_no_encontrado";
    public static final String MENSAJE_ESTRUCTURA_META_NO_ENCONTRADO = "mensaje_estructura_meta_no_encontrado";
    public static final String MENSAJE_PLAN_DESARROLLO_NO_ENCONTRADO = "mensaje_id_plan_desarrollo_no_encontrado";
    public static final String MENSAJE_CONFIG_NOTIFICACION_NO_ENCONTRADO = "mensaje_id_config_notificacion_no_encontrado";
    public static final String MENSAJE_INFORMACION_PRESUPUESTAL_NO_ENCONTRADO = "mensaje_informacion_presupuestal_no_encontrado";
    public static final String MENSAJE_LISTA_ASOCIACION_NO_ENCONTRADO = "mensaje_lista_asociacion_no_encontrado";
    public static final String MENSAJE_LISTA_CATEGORIA_NO_ENCONTRADO = "mensaje_lista_categoria_no_encontrado";
    public static final String MENSAJE_LISTA_CLASIFICACION_NO_ENCONTRADO = "mensaje_lista_clasificacion_no_encontrado";
    public static final String MENSAJE_LISTA_TIPO_PROYECTO_NO_ENCONTRADO = "mensaje_lista_tipo_proyecto_no_encontrado";
    public static final String MENSAJE_LISTA_SECTOR_NO_ENCONTRADO = "mensaje_lista_sector_no_encontrado";
    public static final String MENSAJE_LISTA_UNIDAD_MEDIDA_NO_ENCONTRADO = "mensaje_lista_unidad_medida_no_encontrado";
    public static final String MENSAJE_LISTA_VERBO_NO_ENCONTRADO = "mensaje_lista_verbo_no_encontrado";
    public static final String MENSAJE_PROYECTO_DE_INVERSION_NO_ENCONTRADO = "mensaje_proyecto_de_inversion_no_encontrado";
    public static final String MENSAJE_TIPO_ARCHIVO_NO_ENCONTRADO = "mensaje_tipo_archivo_no_encontrado";
    public static final String MENSAJE_USUARIO_ENTIDAD_NO_ENCONTRADO = "mensaje_usuario_entidad_no_encontrado";

    public static final String MENSAJE_ERROR_ASIGNAR_COMPONENTE = "mensaje_error_asignar_componente";
    public static final String MENSAJE_ERROR_INICIO_SESION_CREDENCIALES_INVALIDAS = "mensaje_error_inicio_sesion_credenciales_invalidas";
    public static final String MENSAJE_ERROR_VALIDACION = "mensaje_error_validacion";
    public static final String MENSAJE_LONGITUD_DE_CAMPOS_INCORRECTO = "mensaje_error_longitud_campos";
    public static final String MENSAJE_ERROR_OBLIGATORIEDAD = "mensaje_error_validacion_obligatoriedad";
    public static final String MENSAJE_ERROR_SELECCION = "mensaje_error_validacion_seleccion";
    public static final String MENSAJE_ERROR_SELECCION_COMPROMISO = "mensaje_error_validacion_seleccion_compromiso";
    public static final String MENSAJE_NO_SE_ENCUENTRA_LA_ENTIDAD = "mensaje_no_se_encuentra_la_entidad";
    public static final String MENSAJE_ERROR_VALIDACION_DILIGENCIAR = "mensaje_error_validacison_diligenciar";
    public static final String MENSAJE_ERROR_SELECCION_APORTES = "mensaje_error_validacion_seleccion_aportes";
    public static final String MENSAJE_ERROR_BP_APORTE_CIUDADANO_RELACIONADO_BP_PROYECTO_INVERSION = "mensaje_error_bp_aporte_ciudadano_relacionado_bp_proyecto_inversion";
    public static final String MENSAJE_ERROR_BP_INICIATIVA_CIUDADANA_RELACIONADA_BP_PROYECTO_INVERSION = "mensaje_error_bp_iniciativa_ciudadana_relacionada_bp_proyecto_inversion";

    public static final String MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO = "mensaje_relacionar_bppreguntaviabilidad_con_bpproyectoinversion_correcto";
    public static final String MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_CORRECTO_INCORRECTO = "mensaje_relacionar_bppreguntaviabilidad_con_bpproyectoinversion_correcto_incorrecto";
    public static final String MENSAJE_RELACIONAR_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION_INCORRECTO = "mensaje_relacionar_bppreguntaviabilidad_con_bpproyectoinversion_incorrecto";
    public static final String MENSAJE_ERROR_BP_BPPREGUNTAVIABILIDAD_RELACIONADA_BPPROYECTOINVERSION = "mensaje_error_bppreguntaviabilidad_relacionada_bpproyectoinversion";
    public static final String MENSAJE_NO_RELACIONARON_TODAS_BP_BPPREGUNTAVIABILIDAD_CON_BPPROYECTOINVERSION = "mensaje_no_relacionaron_bppreguntaviabilidad_con_bpproyectoinversion";

    public static final String MENSAJE_OBTENER_LINEAS_INVERSION_CORRECTAS = "mensaje_lineas_inversion_correctas";
    public static final String MENSAJE_OBTENER_LINEAS_INVERSION_INCORRECTAS = "mensaje_lineas_inversion_incorrectas";

    /**
     * Mensajes de validacion
     */
    public static final String MENSAJE_VALIDACION_APROPIACION_RESERVA_VACIO = "mensaje_validacion_apropiacion_reserva_vacio";
    public static final String MENSAJE_VALIDACION_APROPIACION_DEFINITIVA_VACIO = "mensaje_validacion_apropiacion_definitiva_vacio";
    public static final String MENSAJE_VALIDACION_ARGUMENTO_VACIO = "mensaje_validacion_argumento_vacio";
    public static final String MENSAJE_VALIDACION_ARGUMENTO_LISTA_SIMPLE_1_VACIO = "mensaje_validacion_argumento_lista_simple_1_vacio";
    public static final String MENSAJE_VALIDACION_ARGUMENTO_LISTA_SIMPLE_2_VACIO = "mensaje_validacion_argumento_lista_simple_2_vacio";
    public static final String MENSAJE_VALIDACION_CLAVE_VACIO = "mensaje_validacion_clave_vacio";
    public static final String MENSAJE_VALIDACION_CLAVE_ANTERIOR_VACIO = "mensaje_validacion_clave_anterior_vacio";
    public static final String MENSAJE_VALIDACION_CLAVE_NUEVA_VACIO = "mensaje_validacion_clave_nuevo_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_CLASIFICACION_PRESUPUESTAL_VACIO = "mensaje_validacion_codigo_componente_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_COMPONENTE_VACIO = "mensaje_validacion_codigo_componente_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_DISTRITAL_VACIO = "mensaje_validacion_codigo_distrital_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_ENTIDAD_VACIO = "mensaje_validacion_codigo_entidad_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_INTERNO_VACIO = "mensaje_validacion_codigo_interno_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_PARAMETRO_VACIO = "mensaje_validacion_codigo_parametro_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_PROYECTO_VACIO = "mensaje_validacion_codigo_proyecto_vacio";
    public static final String MENSAJE_VALIDACION_COMPONENTE_GESTION = "mensaje_validacion_componente_gestion_vacio";
    public static final String MENSAJE_VALIDACION_COMPONENTE_GESTION_USUARIO_USUARIO = "mensaje_validacion_componente_gestion_usuario_usuario_vacio";
    public static final String MENSAJE_VALIDACION_CONCEPTO_VACIO = "mensaje_validacion_concepto_vacio";
    public static final String MENSAJE_VALIDACION_CONFIGURACION_VACIO = "mensaje_validacion_configuracion_vacio";
    public static final String MENSAJE_VALIDACION_CONSTITUCION_RESERVA_VACIO = "mensaje_validacion_constitucion_reserva_vacio";
    public static final String MENSAJE_VALIDACION_CORREO_VACIO = "mensaje_validacion_correo_vacio";
    public static final String MENSAJE_VALIDACION_DETALLE_VACIO = "mensaje_validacion_detalle_vacio";
    public static final String MENSAJE_VALIDACION_EJECUCION_GIRO_RESERVAS_VACIO = "mensaje_validacion_ejecucion_giro_reservas_vacio";
    public static final String MENSAJE_VALIDACION_EJECUCION_VIGENCIA_VACIO = "mensaje_validacion_ejecucion_vigencia_vacio";
    public static final String MENSAJE_VALIDACION_ENTIDAD_VACIO = "mensaje_validacion_entidad_vacio";
    public static final String MENSAJE_VALIDACION_ESTABLECIDO_VACIO = "mensaje_validacion_establecido_vacio";
    public static final String MENSAJE_VALIDACION_ESTADO_VACIO = "mensaje_validacion_estado_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_VACIO = "mensaje_validacion_fecha_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_CARGUE_VACIO = "mensaje_validacion_fecha_cargue_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_CREACION_VACIO = "mensaje_validacion_fecha_creacion_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_MODIFICACION_VACIO = "mensaje_validacion_fecha_modificacion_vacio";
    public static final String MENSAJE_VALIDACION_GIROS_VIGENCIA_VACIO = "mensaje_validacion_giros_vigencia_vacio";
    public static final String MENSAJE_VALIDACION_GESTION_PROYECTOS_VACIO = "mensaje_validacion_gestion_proyectos_vacio";
    public static final String MENSAJE_VALIDACION_GESTION_USUARIOS_VACIO = "mensaje_validacion_gestion_usuarios_vacio";
    public static final String MENSAJE_VALIDACION_ID_ARCHIVO_VACIO = "mensaje_validacion_id_archivo_vacio";
    public static final String MENSAJE_VALIDACION_ID_ARGUMENTO_VACIO = "mensaje_validacion_id_argumento_vacio";
    public static final String MENSAJE_VALIDACION_ID_BANCO_PROYECTO_VACIO = "mensaje_validacion_id_banco_proyecto_vacio";
    public static final String MENSAJE_VALIDACION_ID_COMPONENTE_GESTION_USUARIO_VACIO = "mensaje_validacion_id_componente_gestion_usuario_vacio";
    public static final String MENSAJE_VALIDACION_ID_COMPONENTE_GASTO_VACIO = "mensaje_validacion_id_componente_gasto_vacio";
    public static final String MENSAJE_VALIDACION_ID_CONFIG_CARGUE_VACIO = "mensaje_validacion_id_config_cargue_vacio";
    public static final String MENSAJE_VALIDACION_ID_CONSECUTIVO_VACIO = "mensaje_validacion_id_consecutivo_vacio";
    public static final String MENSAJE_VALIDACION_ID_EQUIPAMIENTO = "mensaje_validacion_id_equipamiento_vacio";
    public static final String MENSAJE_VALIDACION_ID_ESTRUCTURA_META_VACIO = "mensaje_validacion_id_estructura_meta_vacio";
    public static final String MENSAJE_VALIDACION_ID_INFO_PRESUPUESTAL_VACIO = "mensaje_validacion_id_info_presupuestal_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_VEREDA_VACIO = "mensaje_validacion_id_ls_vereda_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_LOCALIDAD_VACIO = "mensaje_validacion_ls_localidad_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_ASOCIACION_VACIO = "mensaje_validacion_id_ls_asociacion_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_BARRIO_VACIO = "mensaje_validacion_id_ls_barrio_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_CATEGORIA_VACIO = "mensaje_validacion_id_ls_categoria_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_CLASIFICACION_VACIO = "mensaje_validacion_id_ls_clasificacion_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_LINEA_INVERSION_VACIO = "mensaje_validacion_id_ls_inversion_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_SECTOR_VACIO = "mensaje_validacion_id_ls_sector_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_UNIDAD_MEDIDA_VACIO = "mensaje_validacion_id_ls_unidad_medida_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_UPR_VACIO = "mensaje_validacion_id_ls_upd_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_UPZ_VACIO = "mensaje_validacion_id_ls_upz_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_VERBO_VACIO = "mensaje_validacion_id_ls_verbo_vacio";
    public static final String MENSAJE_VALIDACION_ID_LINEA_INVERSION_VACIO = "mensaje_validacion_id_linea_inversion_vacio";
    public static final String MENSAJE_VALIDACION_CONSECUTIVO_FUERA_DEL_RANGO_VIGENCIA_DE_PDD = "mensaje_validacion_consecutivo_fuera_del_rango_vigencia_de_pdd";

    public static final String MENSAJE_VALIDACION_ID_ESPECIFICO_VACIO = "mensaje_validacion_id_especifico_vacio";
    public static final String MENSAJE_VALIDACION_ID_COMPROMISO_VACIO = "mensaje_validacion_id_compromiso_vacio";
    public static final String MENSAJE_VALIDACION_DESCRIPCION_VACIO = "mensaje_validacion_descripcion_vacio";

    public static final String MENSAJE_VALIDACION_ID_META_RESULTADO_VACIO = "mensaje_validacion_id_meta_resultado_vacio";
    public static final String MENSAJE_VALIDACION_COMPLEMENTO_VACIO = "mensaje_validacion_complemento_vacio";
    public static final String MENSAJE_VALIDACION_ES_FORMULACION_VACIO = "mensaje_validacion_es_formulacion_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_TIPO_ANUALIZACION_VACIO = "mensaje_validacion_id_ls_tipo_anualizacion_vacio";
    public static final String MENSAJE_VALIDACION_MAGNITUD_VACIO = "mensaje_validacion_magnitud_vacio";

    public static final String MENSAJE_VALIDACION_ID_INDICADOR_VACIO = "mensaje_validacion_id_indicador_vacio";
    public static final String MENSAJE_VALIDACION_LINEA_BASE_DES_VACIO = "mensaje_validacion_linea_base_des_vacio";
    public static final String MENSAJE_VALIDACION_FUENTE_VACIO = "mensaje_validacion_fuente_vacio";
    public static final String MENSAJE_VALIDACION_YEAR_LINEA_BASE_VACIO = "mensaje_validacion_year_linea_base_vacio";
    public static final String MENSAJE_VALIDACION_INFORMACION_SOPORTE_VACIO = "mensaje_validacion_informacio_soporte_vacio";

    public static final String MENSAJE_VALIDACION_ID_META_PRODUCTO_VACIO = "mensaje_validacion_id_meta_producto_vacio";
    public static final String MENSAJE_VALIDACION_BLOQUEAR_PPI_VACIO = "mensaje_validacion_bloquear_ppi_vacio";
    public static final String MENSAJE_VALIDACION_META_PDD_VACIO = "mensaje_validacion_meta_pdd_vacio";
    public static final String MENSAJE_VALIDACION_OBSERVACION_VACIO = "mensaje_validacion_observacio_vacio";
    public static final String MENSAJE_VALIDACION_PONDERACION_VACIO = "mensaje_validacion_ponderacion_vacio";
    // Mensajes de validacion de bpProyectoInversion
    public static final String MENSAJE_VALIDACION_ID_PROYECTO_INVERSION_VACIO = "mensaje_validacion_id_proyecto_inversion_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_PROYECTO_BPIN_VACIO = "mensaje_validacion_codigo_proyecto_bpin_vacio";
    public static final String MENSAJE_VALIDACION_NOMBRE_PROYECTO_BPIN_VACIO = "mensaje_validacion_nombre_proyecto_bpin_vacio";
    public static final String MENSAJE_VALIDACION_TIPO_PROYECTO_VACIO = "mensaje_validacion_tipo_proyecto_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_ETAPA_VACIO = "mensaje_validacion_id_ls_etapa_vacio";
    public static final String MENSAJE_VALIDACION_BLOQUEO_VACIO = "mensaje_validacion_bloqueo_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_ESTADO_VACIO = "mensaje_validacion_id_ls_estado_vacio";
    public static final String MENSAJE_VALIDACION_TIPOS_PROYECTOS_VACIO = "mensaje_validacion_tipos_proyectos_vacio";

    // mENSAJES DE VALIDACION DE BpProyInvFinancia

    public static final String MENSAJE_PROY_INV_NO_EXISTE = "mensaje_proy_inv_no_existe";
    public static final String MENSAJE_PROY_NO_IDENTIFICA = "mensaje_proy_inv_no_identifica";
    public static final String MENSAJE_MODIFICAR_ENFOQUE_GENERO_EXITOSO = "mensaje_modificar_enfoque_genero_exitoso";

    public static final String MENSAJE_VALIDACION_IDLS_FUENTE_VACIO = "mensaje_validacion_idls_vacio";
    public static final String MENSAJE_VALIDACION_ID_PROYECTO_VACIO = "mensaje_validacion_id_proecto_vacio";

    // Mensajes Validacion de bp Iniciativas Ciudadanas
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ID_INICIATIVA_VACIO = "mensaje_validacion_id_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_RADICADO_VACIO = "mensaje_validacion_radicado_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_FECHA_RADICADO_VACIO = "mensaje_validacion_fecha_radicado_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_NUMERO_RADICADO_VACIO = "mensaje_validacion_numero_radicado_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_NOMBRE_VACIO = "mensaje_validacion_nombre_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ID_LS_ORIGEN_VACIO = "mensaje_validacion_id_ls_origen_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_APLICA_LINEA_VACIO = "mensaje_validacion_aplica_linea_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_PROBLEMATICA_VACIO = "mensaje_validacion_problematica_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ID_LC_TERRITORIALIZACION_UPZ_VACIO = "mensaje_validacion_id_lc_territorializacion_upz_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ID_LC_TERRITORIALIZACION_UPR_VACIO = "mensaje_validacion_id_lc_territorializacion_upz_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_GRUPOS_ETARIOS_VACIO = "mensaje_validacion_grupos_etarios_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_TOTAL_POBLACION_VACIO = "mensaje_validacion_total_poblacion_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ALTERNATIVA_SOLUCION_VACIO = "mensaje_validacion_total_alternativa_solucion_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_NOMBRE_PROP_VACIO = "mensaje_validacion_total_nombre_prop_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ID_LS_ESTADO_INICIA_VACIO = "mensaje_validacion_id_ls_estado_inicia_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_CONDICION_POBLACIONAL_VACIO = "mensaje_validacion_condicion_poblacional_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_CODIGO_INICIATIVA_VACIO = "mensaje_validacion_codigo_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_EMAIL_PROP_INICIATIVA_VACIO = "mensaje_validacion_email_prop_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_TEL_PROP_INICIATIVA_VACIO = "mensaje_validacion_tel_prop_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_IDENTIFICACION_PROP_INICIATIVA_VACIO = "mensaje_validacion_identificacion_prop_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_ID_LC_LINEA_INV_INICIATIVA_VACIO = "mensaje_validacion_id_lc_linea_inv_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_FECHA_CODIGO_VACIO = "mensaje_validacion_fecha_codigo_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_OBSERVACION_VACIO = "mensaje_validacion_observacion_iniciativa_ciudadana_vacio";
    public static final String MENSAJE_VALIDACION_BP_INICIATIVA_CIUDADANA_CODIGO_ENTIDAD_VACIO = "mensaje_validacion_codigo_entidad_iniciativa_ciudadana_vacio";

    /*
     * Mensaje validacion de BpNivelAtributo
     */
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_ID_ATRIBUTO_VACIO = "mesaje_validacion_bp_nivel_atributo_id_atributo_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_NUMERO_VACIO = "mesaje_validacion_bp_nivel_atributo_numero_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_DENOMINACION_VACIO = "mesaje_validacion_bp_nivel_atributo_denominacion_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_PONDERACION_VACIO = "mesaje_validacion_bp_nivel_atributo_ponderacion_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_NOMBRE_GERENTE_VACIO = "mesaje_validacion_bp_nivel_atributo_nombre_gerente_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_CORREO_GERENTE_VACIO = "mesaje_validacion_bp_nivel_atributo_correo_gerente_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_ID_LS_GENERO_GERENTE_VACIO = "mesaje_validacion_bp_nivel_atributo_id_ls_genero_gerente_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_ID_PDD_NIVEL_VACIO = "mesaje_validacion_bp_nivel_atributo_id_pdd_nivel_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_ID_ATRIBUTO_PADRE_VACIO = "mesaje_validacion_bp_nivel_atributo_id_atributo_padre_vacio";
    public static final String MENSAJE_VALIDACION_PDD_NIVEL_ATRIBUTO_PROYECTO_ESTRATEGICO_VACIO = "mesaje_validacion_bp_nivel_atributo_proyecto_estrategico_vacio";

    public static final String MENSAJE_VALIDACION_ID_ESTRATEGICO_VACIO = "mesaje_validacion_id_estrategico_vacio";

    public static final String MENSAJE_VALIDACION_ID_LS_COMPETENCIA_VACIO = "mensaje_validacion_id_ls_competencia_vacio";

    public static final String MENSAJE_VALIDACION_ID_VALORACION_VACIO = "mensaje_validacion_id_valoracion_vacio";
    public static final String MENSAJE_VALIDACION_GRAVEDAD_VACIO = "mensaje_validacion_gravedad_vacio";
    public static final String MENSAJE_VALIDACION_DURACION_VACIO = "mensaje_validacion_duracion_vacio";
    public static final String MENSAJE_VALIDACION_IMPACTO_VACIO = "mensaje_validacion_impacto_vacio";
    public static final String MENSAJE_VALIDACION_DEBILIDAD_VACIO = "mensaje_validacion_debilidad_vacio";
    public static final String MENSAJE_VALIDACION_BALANCE_INICIAL_VACIO = "mensaje_validacion_balance_inicial_vacio";
    public static final String MENSAJE_VALIDACION_OBSERVACIONES_VACIO = "mensaje_validacion_observaciones_vacio";
    public static final String MENSAJE_VALIDACION_MOMENTO_VACIO = "mensaje_validacion_momento_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_DIMENSION_VACIO = "mensaje_validacion_id_ls_dimension_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_COMPETENCIA_1__VACIO = "mensaje_validacion_id_ls_competencia_1_vacio";
    public static final String MENSAJE_VALIDACION_ID_LS_COMPETENCIA_2_VACIO = "mensaje_validacion_id_ls_competencia_2_vacio";
    public static final String MENSAJE_VALIDACION_ID_PROBLEMATICA_VACIO = "mensaje_validacion_id_problematica_vacio";

    public static final String MENSAJE_VALIDACION_IDCOMPROMISO_ESTRATEGICO_VACIO = "mensaje_validacion_idcompromiso_estrategico_vacio";
    public static final String MENSAJE_VALIDACION_ID_COMPROMISO_ESTRATEGICO_VACIO = "mensaje_validacion_id_compromiso_estrategico_vacio";
    public static final String MENSAJE_VALIDACION_ID_TEMATICA_VACIO = "mensaje_validacion_id_tematica_vacio";
    public static final String MENSAJE_VALIDACION_ID_LISTA_SIMPLE_VACIO = "mensaje_validacion_id_lista_simple_vacio";
    public static final String MENSAJE_VALIDACION_ID_PLAN_DESARROLLO_VACIO = "mensaje_validacion_id_plan_desarrollo_vacio";
    public static final String MENSAJE_VALIDACION_ID_POT_PROYECTO_INSTRUMENTO_VACIO = "mensaje_validacion_id_pot_proyecto_instrumento_vacio";
    public static final String MENSAJE_VALIDACION_ID_PROYECTO_INVERSION_USUARIO_VACIO = "mensaje_validacion_id_proyecto_inversion_usuario_vacio";
    public static final String MENSAJE_VALIDACION_ID_TERRITORIALIZACION_VACIO = "mensaje_validacion_id_territorializacion_vacio";
    public static final String MENSAJE_VALIDACION_ID_TIPO_ARCHIVO_VACIO = "mensaje_validacion_id_tipo_archivo_vacio";
    public static final String MENSAJE_VALIDACION_ID_USUARIO_VACIO = "mensaje_validacion_id_usuario_vacio";
    public static final String MENSAJE_VALIDACION_ID_USUARIO_ENTIDAD_VACIO = "mensaje_validacion_id_usuario_entidad_vacio";
    public static final String MENSAJE_VALIDACION_ID_VACIO = "mensaje_validacion_id_vacio";
    public static final String MENSAJE_VALIDACION_LISTA_SIMPLE_VACIO = "mensaje_validacion_lista_simple_vacio";
    public static final String MENSAJE_VALIDACION_MES_VACIO = "mensaje_validacion_mes_vacio";
    public static final String MENSAJE_VALIDACION_MODULO_VACIO = "mensaje_validacion_modulo_vacio";

    public static final String MENSAJE_VALIDACION_NOMBRE_PLAN_VACIO = "mensaje_nombre_plan_vacio";
    public static final String MENSAJE_VALIDACION_SIGLA_PLAN_VACIO = "mensaje_sigla_plan_vacio";
    public static final String MENSAJE_VALIDACION_YEAR_INICIO_VACIO = "mensaje_year_inicio_vacio";
    public static final String MENSAJE_VALIDACION_YEAR_FINAL_VACIO = "mensaje_year_final_vacio";

    public static final String MENSAJE_VALIDACION_URL_PLAN_VACIO = "mensaje_url_plan_vacio";

    public static final String MENSAJE_VALIDACION_PROGRAMA_GOBIERNO_VACIO = "mensaje_programa_gobierno_vacio";

    public static final String MENSAJE_VALIDACION_ID_PLAN_DESARROLLO = "mensaje_validacion_idplandesarrollo_vacio";
    public static final String MENSAJE_VALIDACION_ACTO_ADMINISTRATIVO_VACIO = "mensaje_validacion_acto_administrativo_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_ACTO_VACIO = "mensaje_validacion_fecha_acto_vacio";
    public static final String MENSAJE_VALIDACION_NOMBRE_ALCALDE_VACIO = "mensaje_validacion_nombre_alcalde_vacio";
    public static final String MENSAJE_VALIDACION_CORREO_ALCALDE_VACIO = "mensaje_validacion_correo_alcalde_vacio";
    public static final String MENSAJE_VALIDACION_IDLSADOPTADO_VACIO = "mensaje_validacion_idlsadoptado_vacio";
    public static final String MENSAJE_VALIDACION_IDLSAVANCESGR_VACIO = "mensaje_validacion_idlsavancesgr_vacio";
    public static final String MENSAJE_VALIDACION_IDESTADOPLAN_VACIO = "mensaje_validacion_idestadoplan_vacio";
    public static final String MENSAJE_VALIDACION_IDLSNIVELES_VACIO = "mensaje_validacion_idlsniveles_vacio";

    public static final String MENSAJE_VALIDACION_ID_PDD_NIVEL_VACIO = "mensaje_validacion_id_pdd_nivel_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_NIVEL_VACIO = "mensaje_validacion_codigo_nivel_vacio";
    public static final String MENSAJE_VALIDACION_DESCRIPCION_NIVEL_VACIO = "mensaje_validacion_descripcion_nivel_vacio";
    public static final String MENSAJE_VALIDACION_ID_PDD_VACIO = "mensaje_validacion_id_pdd_vacio";
    public static final String MENSAJE_VALIDACION_OBLIGATORIO_PDL_VACIO = "mensaje_validacion_obligatorio_pdl_vacio";

    public static final String MENSAJE_VALIDACION_ID_PDL_NIVEL_VACIO = "mensaje_validacion_pld_id_nivel_vacio";
    public static final String MENSAJE_VALIDACION_PDL_CODIGO_NIVEL_VACIO = "mensaje_validacion_pdl_codigo_nivel_vacio";
    public static final String MENSAJE_VALIDACION_PDL_DESCRIPCION_NIVEL_VACIO = "mensaje_validacion_pdl_descripcion_nivel_vacio";
    public static final String MENSAJE_VALIDACION__PDL_ID_PDL_VACIO = "mensaje_validacion_pdl_id_pdl_vacio";

    public static final String MENSAJE_VALIDACION_ID_MP_ENTIDAD_VACIO = "mensaje_validacion_id_mp_entidad_vacio";
    public static final String MENSAJE_VALIDACION_ID_META_PRODUCTO_INDICADOR = "mensaje_validacion_id_meta_prducto_indicador";

    public static final String MENSAJE_VALIDACION_NOMBRE_VACIO = "mensaje_validacion_nombre_vacio";
    public static final String MENSAJE_VALIDACION_NOMBRE_PROYECTO_VACIO = "mensaje_validacion_nombre_proyecto_vacio";
    public static final String MENSAJE_VALIDACION_ORIGEN_VACIO = "mensaje_validacion_origen_vacio";
    public static final String MENSAJE_VALIDACION_PD_VACIO = "mensaje_validacion_pd_vacio";
    public static final String MENSAJE_VALIDACION_PI_VACIO = "mensaje_validacion_pi_vacio";
    public static final String MENSAJE_VALIDACION_RECURSOS_SUSPENDIDOS_VACIO = "mensaje_validacion_recursos_suspendidos_vacio";
    public static final String MENSAJE_VALIDACION_RESULTADO_VACIO = "mensaje_validacion_resultado_vacio";
    public static final String MENSAJE_VALIDACION_SECUENCIA_VACIO = "mensaje_validacion_secuencia_vacio";
    public static final String MENSAJE_VALIDACION_TEMA_VACIO = "mensaje_validacion_tema_vacio";
    public static final String MENSAJE_VALIDACION_TIPO_VACIO = "mensaje_validacion_tipo_vacio";
    public static final String MENSAJE_VALIDACION_USUARIO_CREACION_VACIO = "mensaje_validacion_usuario_creacion_vacio";
    public static final String MENSAJE_VALIDACION_USUARIO_MODIFICACION_VACIO = "mensaje_validacion_usuario_modificacion_vacio";
    public static final String MENSAJE_VALIDACION_VIGENCIA_VACIO = "mensaje_validacion_vigencia_vacio";
    public static final String MENSAJE_VALIDACION_MENSAJE_VACIO = "mensaje_validacion_mensaje_vacio";
    public static final String MENSAJE_VALIDACION_ROL_VACIO = "mensaje_validacion_rol_vacio";
    public static final String MENSAJE_VALIDACION_ID_CONFIG_NOTIFICACION = "mensaje_validacion_id_config_notificacion";
    public static final String MENSAJE_VALIDACION_USUARIOS_VACIO = "mensaje_validacion_usuarios_vacio";
    public static final String MENSAJE_VALIDACION_ASUNTO_VACIO = "mensaje_validacion_asunto_vacio";
    public static final String MENSAJE_VALIDACION_REQUIERE_ACCION_VACIO = "mensaje_validacion_requiere_accion_vacio";
    public static final String MENSAJE_VALIDACION_OPERACION_ORIGEN_VACIO = "mensaje_validacion_operacion_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_ESCRITURA_VACIO = "mensaje_validacion_fecha_escritura_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_LECTURA_VACIO = "mensaje_validacion_fecha_lectura_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_RESPUESTA_VACIO = "mensaje_validacion_fecha_respuesta_vacio";
    public static final String MENSAJE_VALIDACION_ID_NOTIFICACION_VACIO = "mensaje_validacion_id_notificacion_vacio";
    public static final String MENSAJE_VALIDACION_RESPUESTA_VACIO = "mensaje_validacion_respuesta_vacio";
    public static final String MENSAJE_VALIDACION_TIPO_MENSAJE_VACIO = "mensaje_validacion_tipo_mensaje_vacio";
    public static final String MENSAJE_VALIDACION_USUARIO_DESTINO_VACIO = "mensaje_validacion_usuario_destino_vacio";
    public static final String MENSAJE_VALIDACION_USUARIO_ORIGINA_VACIO = "mensaje_validacion_usuario_origina_vacio";
    public static final String MENSAJE_VALIDACION_ESTADO_SOLICITUD_VACIO = "mensaje_validacion_estado_solicitud_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_SOLICITUD_VACIO = "mensaje_validacion_fecha_solicitud_vacio";
    public static final String MENSAJE_VALIDACION_ID_ESTADO_SOLICITUD_VACIO = "mensaje_validacion_id_estado_solicitud_vacio";
    public static final String MENSAJE_VALIDACION_NOMBRE_SERVICIO_VACIO = "mensaje_validacion_nombre_servicio_vacio";
    public static final String MENSAJE_VALIDACION_TAREA_VACIO = "mensaje_validacion_tarea_vacio";
    public static final String MENSAJE_VALIDACION_YEAR_VACIO = "mensaje_validacion_year_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_codigo_his_admin_vacio";
    public static final String MENSAJE_VALIDACION_NOMBRE_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_nombre_vacio";
    public static final String MENSAJE_VALIDACION_SIGLA_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_sigla_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_INICIO_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_fecha_inicio_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_FINAL_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_fecha_final_vacio";
    public static final String MENSAJE_VALIDACION_ACTO_ADMINISTRATIVO_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_acto_administrativo_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_ENTIDAD_HISTORIAL_SECTORIAL = "mensaje_validacion_codigo_entidad_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_HISTORIAL_SECTORIAL = "mensaje_validacion_codigo_his_sectorial_vacio";
    public static final String MENSAJE_VALIDACION_NOMBRE_HISTORIAL_SECTORIAL = "mensaje_validacion_nombre_vacio";
    public static final String MENSAJE_VALIDACION_ACTIVO_HISTORIAL_SECTORIAL = "mensaje_validacion_activo_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_INICIO_HISTORIAL_SECTORIAL = "mensaje_validacion_fecha_inicio_vacio";
    public static final String MENSAJE_VALIDACION_FECHA_FINAL_HISTORIAL_SECTORIAL = "mensaje_validacion_fecha_final_vacio";
    public static final String MENSAJE_VALIDACION_ACTO_ADMINISTRATIVO_HISTORIAL_SECTORIAL = "mensaje_validacion_acto_administrativo_vacio";
    public static final String MENSAJE_VALIDACION_CODIGO_ENTIDAD_HISTORIAL_ADMINISTRATIVO = "mensaje_validacion_codigo_entidad_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_ID_FUNCIONARIO_CLAVE_ENTIDAD = "mensaje_validacion_id_funcionario_clave_entidad_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_CODIDO_ENTIDAD = "mensaje_validacion_codigo_entidad_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_NOMBRE = "mensaje_validacion_nombre_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_ID_LS_FUNCION = "mensaje_validacion_id_ls_funcion_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_ID_LS_GENERO = "mensaje_validacion_id_ls_genero_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_CARGO = "mensaje_validacion_cargo_vacio";
    public static final String MENSAJE_VALIDACION_FUNCIONARIO_CLAVE_ENTIDAD_CORREO = "mensaje_validacion_correo_vacio";
    public static final String MENSAJE_VALIDACION_MENSAJE_TAMANO_INVALIDO = "mensaje_validacion_mensaje_tamano_invalido";

    public static final String MENSAJE_VALIDACION_ID_ET_GRUPO = "mensaje_validacion_id_et_grupo";
    public static final String MENSAJE_VALIDACION_ID_UBI_ETARIO = "mensaje_validacion_id_ubi_etario";
    public static final String MENSAJE_VALIDACION_ID_GRUPO_PROY = "mensaje_validacion_id_grupo_proy";

    public static final String MENSAJE_VALIDACION_VIGENCIA = "mensaje_validacion_vigencia";
    public static final String MENSAJE_VALIDACION_ID_LS_ESTADO_POAI = "mensaje_validacion_id_ls_estado_poai";

    public static final String MENSAJE_VALIDACION_PA_CRP_ACTIVIDAD_SEG_ID_CRP_SEG = "mensaje_validacion_pa_crp_actividad_seg_id_crp_seg";
    public static final String MENSAJE_VALIDACION_PA_CRP_ACTIVIDAD_SEG_COMPROMISOS = "mensaje_validacion_pa_crp_actividad_seg_compromisos";
    public static final String MENSAJE_VALIDACION_PA_CRP_ACTIVIDAD_SEG_GIROS = "mensaje_validacion_pa_crp_actividad_seg_giros";
    public static final String MENSAJE_VALIDACION_PA_CRP_ACTIVIDAD_SEG_ID_CRP = "mensaje_validacion_pa_crp_actividad_seg_id_crp";
    public static final String MENSAJE_VALIDACION_PA_CRP_ACTIVIDAD_SEG_ID_PA_ACTIVIDAD = "mensaje_validacion_pa_crp_actividad_seg_id_pa_actividad";

    /**
     * Mensajes de validacion Usuario - Seguridad
     */
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_USUARIO = "mensaje_validacion_seg_usuario_usuario";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_ESTADO = "mensaje_validacion_seg_usuario_estado";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_CODIGO_ENTIDAD = "mensaje_validacion_seg_usuario_codigo_entidad";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_CODIGO_TIPO_USUARIO = "mensaje_validacion_seg_usuario_codigo_tipo_usuario";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_FECHA_CADUCIDA = "mensaje_validacion_seg_usuario_fecha_caducida";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_FECHA_ULTIMO_INGRESO = "mensaje_validacion_seg_usuario_fecha_ultimo_ingreso";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_NOMBRE = "mensaje_validacion_seg_usuario_nombre";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_CORREO_ELECTRONICO = "mensaje_validacion_seg_usuario_correo_electronico";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_TELEFONO = "mensaje_validacion_seg_usuario_telefono";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_CAMBIAR_CONTRASENIA = "mensaje_validacion_seg_usuario_cambiar_contrasenia";
    public static final String MENSAJE_VALIDACION_SEG_USUARIO_NUMERO_INTENTOS = "mensaje_validacion_seg_usuario_numero_intentos";

    /**
     * Mensajes de validacion pddMeta
     */
    public static final String MENSAJE_VALIDACION_PDD_META_ID_META = "mensaje_validacion_pdd_meta_id_meta";
    public static final String MENSAJE_VALIDACION_PDD_META_ID_ESPECIFICO = "mensaje_validacion_pdd_meta_id_especifico";
    public static final String MENSAJE_VALIDACION_PDD_META_ID_TIPO_META_LS = "mensaje_validacion_pdd_meta_id_tipo_meta_ls";
    public static final String MENSAJE_VALIDACION_PDD_META_MAGNITUD = "mensaje_validacion_pdd_meta_magnitud";
    public static final String MENSAJE_VALIDACION_PDD_META_META = "mensaje_validacion_pdd_meta_meta";

    /**
     * Mensajes validacion pddMpEntidad
     */

    public static final String MENSAJE_VALIDACION_PDD_MP_ENTIDAD_ID_MP_ENTIDAD = "mensaje_validacion_pdd_mp_entidad_id_mp_entidad";
    public static final String MENSAJE_VALIDACION_PDD_MP_ENTIDAD_CODIGO_ENTIDAD = "mensaje_validacion_pdd_mo_entidad_codigo_entidad";
    public static final String MENSAJE_VALIDACION_PDD_MP_ENTIDAD_MAGNITUD = "mensaje_validacion_pdd_mp_entidad_magnitud";
    public static final String MENSAJE_VALIDACION_PDD_MP_ENTIDAD_ESTADO = "mensaje_validacion_pdd_mp_entidad_estado";
    public static final String MENSAJE_VALIDACION_PDD_MP_ENTIDAD_ID_META_PRODCUTO = "mensaje_validacion_pdd_mp_entidad_id_meta_producto";

    /**
     * Mensajes validacion pddTechoHacienda
     */

    public static final String MENSAJE_VALIDACION_PDD_TECHO_HACIENDA_ID_TECHO = "mensaje_validacion_pdd_techo_hacienda_id_techo";
    public static final String MENSAJE_VALIDACION_PDD_TECHO_HACIENDA_VIGENCIA = "mensaje_validacion_pdd_techo_hacienda_vigencia";
    public static final String MENSAJE_VALIDACION_PDD_TECHO_HACIENDA_CODIGO_ENTIDAD = "mensaje_validacion_pdd_techo_hacienda_codigo_entidad";
    public static final String MENSAJE_VALIDACION_PDD_TECHO_HACIENDA_ID_PLAN_DESARROLLO = "mensaje_validacion_pdd_techo_hacienda_id_plan_desarrollo";
    public static final String MENSAJE_VALIDACION_PDD_TECHO_HACIENDA_ESTADO_PLAN_DESARROLLO = "mensaje_validacion_pdd_techo_hacienda_estado_plan_desarrollo";
    /**
     * Mensajes validacion HisVPdd
     */

    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ID_PLAN_DESARROLLO = "mensaje_validacion_pdd_his_v_pdd_id_plan_desarrollo";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_NOMBRE_PLAN = "mensaje_validacion_pdd_his_v_pdd_nombre_plan";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_SIGLA_PLAN = "mensaje_validacion_pdd_his_v_pdd_sigla_plan";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ID_LS_ADOPTADO = "mensaje_validacion_pdd_his_v_pdd_id_ls_adoptado";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ACTO_ADMINISTRATIVO = "mensaje_validacion_pdd_his_v_pdd_acto_administrativo";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_FECHA_ACTO = "mensaje_validacion_pdd_his_v_pdd_fecha_acto";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_YEAR_INICIO = "mensaje_validacion_pdd_his_v_pdd_year_inicio";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ID_LS_NIVELES = "mensaje_validacion_pdd_his_v_pdd_id_ls_niveles";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ID_LS_ESTADO_PLAN = "mensaje_validacion_pdd_his_v_pdd_id_ls_estado_plan";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_NOMBRE_ALCALDE = "mensaje_validacion_pdd_his_v_pdd_nombre_alcalde";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_CORREO_ALCALDE = "mensaje_validacion_pdd_his_v_pdd_correo_alcalde";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_PROGRAMA_GOBIERNO = "mensaje_validacion_pdd_his_v_pdd_programa_gobierno";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ID_LS_AVANCE_SGR = "mensaje_validacion_pdd_his_v_pdd_id_ls_avance_sgr";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_YEAR_FINAL = "mensaje_validacion_pdd_his_v_pdd_year_final";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_ID_HIS_PLAN_DESARROLLO = "mensaje_validacion_pdd_his_v_pdd_id_his_plan_desarrollo";
    public static final String MENSAJE_VALIDACION_PDD_HIS_V_PDD_VERSION = "mensaje_validacion_pdd_his_v_pdd_version";

    /**
     * Mensajes de validacion obraConcreta
     */
    public static final String MENSAJE_VALIDACION_PDD_OBRA_CONCRETA_ID_CONCRETA = "mensaje_validacion_pdd_obra_conreta_id_concreta";
    public static final String MENSAJE_VALIDACION_PDD_OBRA_CONCRETA_ID_META = "mensaje_validacion_pdd_obra_concreta_id_meta";
    public static final String MENSAJE_VALIDACION_PDD_OBRA_CONCRETA_OBRA_CONCRETA = "mensaje_validacion_pdd_obra_obra_concreta";

    /**
     * Mensajes de validacion PddProblematica
     */
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_PROBLEMATICA = "mensaje_validacion_pdd_problematica_id_problematica";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_COMPROMISO = "mensaje_validacion_pdd_problematica_id_compromiso";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_LS_LOCALIZACION = "mensaje_validacion_pdd_problematica_id_localizacion";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_LS_SUBLOCALIZACION = "mensaje_validacion_pdd_problematica_id_sublocalizacion";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_LZ_UPZUPR = "mensaje_validacion_pdd_problematica_id_upzupr";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_PROBLEMATICA = "mensaje_validacion_pdd_problematica_problematica";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_OBJETIVO = "mensaje_validacion_pdd_problematica_objetivo";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_CAUSA = "mensaje_validacion_pdd_problematica_causa";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_CONSECUENCIA = "mensaje_validacion_pdd_problematica_consecuencia";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_DESCRIPCION = "mensaje_validacion_pdd_problematica_descripcion";
    public static final String MENSAJE_VALIDACION_PDD_PROBLEMATICA_ERROR_CAMPOS_VACIOS = "mensaje_validacion_pdd_problematica_error_campos_vacios";

    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_EXITO = "mensaje_obtener_pdd_problematica_por_id_exito";
    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_SIN_RESGISTROS = "mensaje_obtener_pdd_problematica_por_id_sin_registros";
    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_ERROR = "mensaje_obtener_pdd_problematica_por_id_error";

    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_EXITO = "mensaje_obtener_pdd_problematica_por_compromiso_exito";
    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_SIN_RESGISTROS = "mensaje_obtener_pdd_problematica_por_compromiso_sin_registros";
    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_ERROR = "mensaje_obtener_pdd_problematica_por_compromiso_error";
    public static final String MENSAJE_OBTENER_PDD_PROBLEMATICA_POBLACION_EXITO = "mensaje_obtener_pdd_problematica_problematica_exito";
    public static final String MENSAJE_REGISTRAR_PDD_PROBLEMATICA_CORRECTO = "mensaje_registrar_pdd_problematica_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_PROBLEMATICA_REPETIDO = "mensaje_registrar_pdd_problematica_repetido";
    public static final String MENSAJE_REGISTRAR_PDD_PROBLEMATICA_ERROR_FK = "mensaje_registrar_pdd_problematica_error_fk";

    public static final String MENSAJE_VALIDACION_PDD_TEMA_TRANSVERSAL_SIN_SUB_TEMAS = "mensaje_validacion_pdd_tema_transversal_sin_sub_temas";
    public static final String MENSAJE_VALIDACION_PDD_SUB_TEMA_SIN_ENTIDADES = "mensaje_validacion_pdd_sub_tema_sin_entidades";

    /**
     * Mensajes de validacion PrbIndicador
     */
    public static final String MENSAJE_VALIDACION_PDD_PRB_INDICADOR_ID_PROBIND = "mensaje_validacion_pdd_prb_indicador_id_probInd";
    public static final String MENSAJE_VALIDACION_PDD_PRB_INDICADOR_ID_INDICADOR = "mensaje_validacion_pdd_prb_indicador_id_indicador";
    public static final String MENSAJE_VALIDACION_PDD_PRB_INDICADOR_ID_PROBLEMATICA = "mensaje_validacion_pdd_prb_indicador_id_problematica";

    /**
     * Mesajes validacion BpProyInvPolitica
     */
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POLITICA_IDS_POL_PUB_COCATENADOS_VACIO = "mensaje_validacion_bp_proy_inv_politica_ids_pol_pul_concatenados_vacio";

    /*
     * Mensaje de validacion BpProyInvAporte
     */
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_APORTE_ID_PROY_INVERSION_VACIO = "mensaje_validacion_bp_proy_inv_aporte_id_proy_inversion_vacio";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_APORTE_ID_APORTE_VACIO = "mensaje_validacion_bp_proy_inv_aporte_id_aporte_vacio";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_APORTE_IDS_APORTES_VACIO = "mensaje_validacion_bp_proy_inv_aporte_ids_aportes_vacio";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_APORTE_ID_PROY_INV_APORTE_VACIO = "mensaje_validacion_bp_proy_inv_aporte_id_proy_inv_aporte_vacio";

    /*
     * Mensaje de validacino de BpProyInvIniciativa
     */
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_INICIATIVA_IDS_INICIATIVAS_CONCATENADAS_VACIO = "mensaje_validacion_bp_proy_inv_iniciativa_ids_iniciativas_concatenadas_vacio";

    /**
     * Mensaje de validacion de BpProyInvPreguntaVia
     */
    public static final String MENSAJE_VALIDACION_BPPROYINVPREGUNTAVIA_IDSPREGUNTAS_CONCATENADAS_VACIO = "mensaje_validacion_bpproyinvpreguntavia_idspreguntas_concatenadas_vacio";

    /**
     * Mensaje de validación IPpot
     */

    public static final String MENSAJE_VALIDACION_IP_POT_ID_POT_VACIO = "mensaje_validacion_ip_pot_id_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_CODIGO_POT_VACIO = "mensaje_validacion_ip_pot_codigo_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_YEAR_INICIO_POT_VACIO = "mensaje_validacion_ip_pot_year_inicio_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_YEAR_FIN_POT_VACIO = "mensaje_validacion_ip_pot_year_fin_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_ID_LS_ADOPTADO_POT_VACIO = "mensaje_validacion_ip_pot_id_ls_adoptado_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_ACTO_ADMINISTRATIVO_POT_VACIO = "mensaje_validacion_ip_pot_acto_administrativo_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_FECHA_POT_VACIO = "mensaje_validacion_ip_pot_fecha_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_URL_POT_VACIO = "mensaje_validacion_ip_pot_url_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_NOMBRE_POT_VACIO = "mensaje_validacion_ip_pot_nombre_pot_vacio";
    public static final String MENSAJE_VALIDACION_IP_POT_CAMPOS_VACIOS = "mensaje_validacion_ip_pot_campos_vacios";

    /**
     * Mensaje de validación potRama
     */
    public static final String MENSAJE_VALIDACION_IP_POT_RAMA_ID_RAMA = "mensaje_validacion_ip_pot_rama_id_rama";
    public static final String MENSAJE_VALIDACION_IP_POT_RAMA_NUMERO_RAMA = "mensaje_validacion_ip_pot_rama_numero_rama";
    public static final String MENSAJE_VALIDACION_IP_POT_RAMA_ID_POT = "mensaje_validacion_ip_pot_rama_id_pot";
    public static final String MENSAJE_VALIDACION_IP_POT_RAMA_CAMPOS_VACIOS = "mensaje_validacion_ip_pot_rama_campos_vacios";

    /**
     * Mensaje de validación potNivel
     */

    public static final String MENSAJE_VALIDACION_IP_POT_NIVEL_ID_NIVEL = "mensaje_validacion_ip_pot_nivel_id_nivel";
    public static final String MENSAJE_VALIDACION_IP_POT_NIVEL_NUMERO_NIVEL = "mensaje_validacion_ip_pot_nivel_numero_nivel";
    public static final String MENSAJE_VALIDACION_IP_POT_NIVEL_DESCRIPICION = "mensaje_validacion_ip_pot_nivel_descripcion";
    public static final String MENSAJE_VALIDACION_IP_POT_NIVEL_ID_NIVEL_PADRE = "mensaje_validacion_ip_pot_nivel_id_nivel_padre";
    public static final String MENSAJE_VALIDACION_IP_POT_NIVEL_ID_RAMA_POT = "mensaje_validacion_ip_pot_nivel_id_rama_pot";
    public static final String MENSAJE_VALIDACION_IP_POT_NIVEL_CAMPOS_VACIOS = "mensaje_validacion_ip_pot_nivel_campos_vacios";
    /*
     *
     * /** Mensaje de validacion PotObra
     */
    public static final String MENSAJE_VALIDACION_POT_OBRA_ID_OBRA_PROY_POT = "mensaje_validacion_pot_obra_id_obra_pry_por";
    public static final String MENSAJE_VALIDACION_POT_OBRA_CODIGO = "mensaje_validacion_pot_obra_codigo";
    public static final String MENSAJE_VALIDACION_POT_OBRA_OBRA = "mensaje_validacion_pot_obra_obra";
    public static final String MENSAJE_VALIDACION_POT_OBRA_ID_LS_PLAZO = "mensaje_validacion_pot_obra_id_ls_plazo";
    public static final String MENSAJE_VALIDACION_POT_OBRA_ID_NIVEL_POT = "mensaje_validacion_pot_obra_id_nivel_pot";
    public static final String MENSAJE_VALIDACION_POT_OBRA_CODIGO_ENTIDAD_CONCATENADOS = "mensaje_validacion_pot_obra_codigo_entidad_concatenadas";

    /*
     *
     * /** Mensaje de validacion BpProyInvPoblacion
     */
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POBLACION_ID_POBLACION = "mensaje_validacion_bp_proy_inv_poblacion_id_poblacion";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POBLACION_NUMERO = "mensaje_validacion_bp_proy_inv_poblacion_id_numero";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POBLACION_DESCRIPCION = "mensaje_validacion_bp_proy_inv_poblacion_descripcion";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POBLACION_ID_LS_ETARIO = "mensaje_validacion_bp_proy_inv_poblacion_id_ls_etario";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POBLACION_ID_PROYECTO_INVERSION = "mensaje_validacion_bp_proy_inv_poblacion_id_proyecto_inversion";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_POBLACION_IDS_LS_ETARIO_CONCATENADOS_VACIO = "mensaje_validacion_bp_proy_inv_poblacion_ids_ls_etario_concatenados_vacio";

    public static final String MENSAJE_CREACION_GRUPO_ETARIO_EXITOSO = "mensaje_creacion_grupo_etario_exitoso";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_EXITOSO = "mensaje_modificar_bp_proyecto_inversion_poblacion_exitoso";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_ERROR = "mensaje_modificar_bp_proyecto_inversion_poblacion_error";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_NO_EXISTENTE = "mensaje_eliminar_bp_proyecto_inversion_poblacion_no_existente";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_REGISTROS_ASOCIADOS = "mensaje_eliminar_bp_proyecto_inversion_poblacion_registros_asociados";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_CON_PA = "mensaje_eliminar_bp_proyecto_inversion_poblacion_con_pa";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_POBLACION_EXITOSO = "mensaje_eliminar_bp_proyecto_inversion_poblacion_exitoso";

    /*
     *
     * /** Mensaje de validacion BpProyInvEtnico
     */
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_ID_POBLACION = "mensaje_validacion_bp_proy_inv_etnico_id_poblacion";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_NUMERO = "mensaje_validacion_bp_proy_inv_etnico_id_numero";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_DESCRIPCION = "mensaje_validacion_bp_proy_inv_etnico_descripcion";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_ID_LS_ETARIO = "mensaje_validacion_bp_proy_inv_etnico_id_ls_etario";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_ID_PROYECTO_INVERSION = "mensaje_validacion_bp_proy_inv_etnico_id_proyecto_inversion";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_ID_ETNICO = "mensaje_validacion_bp_proy_inv_etnico_id_etnico";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_ID_LS_ETNICO = "mensaje_validacion_bp_proy_inv_etnico_id_ls_etnico";
    public static final String MENSAJE_VALIDACION_BP_PROY_INV_ETNICO_IDS_LS_ETARIO_CONCATENADOS_VACIO = "mensaje_validacion_bp_proy_inv_etnico_ids_ls_etario_concatenados_vacio";
    public static final String MENSAJE_CREACION_GRUPO_ETNICO_EXITOSO = "mensaje_creacion_grupo_etnico_exitoso";
    public static final String MENSAJE_CREACION_GRUPO_ETNICO_PROY_INV_POBLACION_NO_EXISTE = "mensaje_creacion_grupo_etnico_proy_inv_poblacion_no_existe";
    public static final String MENSAJE_CREACION_GRUPO_ETNICO_PROY_INV_POBLACION_NUMERO_NO_VALIDO = "mensaje_creacion_grupo_etnico_proy_inv_poblacion_numero_no_valido";
    public static final String MENSAJE_AGREGAR_BP_PROY_INV_ETNICO_EXITOSO = "mensaje_agregar_bp_proy_inv_etnico_exitoso";
    public static final String MENSAJE_AGREGAR_BP_PROY_INV_ETNICO_FALLIDO = "mensaje_agregar_bp_proy_inv_etnico_fallido";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_NO_EXISTE = "mensaje_modificar_bp_proyecto_inversion_etnico_no_existe";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_BP_PROY_INV_POBLACION_NO_EXISTE = "mensaje_modificar_bp_proyecto_inversion_etnico_bp_proy_inv_poblacion_no_existe";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_NUMERO_NO_VALIDO = "mensaje_modificar_bp_proyecto_inversion_etnico_numero_no_valido";
    public static final String MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_EXITOSO = "mensaje_modificar_bp_proyecto_inversion_etnico_exitoso";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_NO_EXISTENTE = "mensaje_eliminar_bp_proyecto_inversion_etnico_no_existente";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_CON_PA = "mensaje_eliminar_bp_proyecto_inversion_etnico_con_pa";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_CON_SEG_PA = "mensaje_eliminar_bp_proyecto_inversion_etnico_con_seg_pa";
    public static final String MENSAJE_ELIMINAR_BP_PROYECTO_INVERSION_ETNICO_EXITOSO = "mensaje_eliminar_bp_proyecto_inversion_etnico_exitoso";

    /**
     * Mensaje de validacion PotInstrumento
     */
    public static final String MENSAJE_VALIDACION_POT_INSTRUMENTO_ID_INSTRUMENTO_POT_VACIO = "mensaje_validacion_pot_instrumento_id_instrumento_pot_vacio";
    public static final String MENSAJE_VALIDACION_POT_INSTRUMENTO_CODIGO_VACIO = "mensaje_validacion_pot_instrumento_codigo_vacio";
    public static final String MENSAJE_VALIDACION_POT_INSTRUMENTO_DENOMINACION_VACIO = "mensaje_validacion_pot_instrumento_denominacion_vacio";
    public static final String MENSAJE_VALIDACION_POT_INSTRUMENTO_ID_POT_VACIO = "mensaje_validacion_pot_instrumento_id_pot_vacio";
    public static final String MENSAJE_VALIDACION_POT_INSTRUMENTO_ID_LS_NIVEL_INST_VACIO = "mensaje_validacion_pot_instrumento_id_ls_nivel_inst_vacio";

    /**
     * Mensaje de validacion de BbAporteCiudadano
     */
    public static final String MENSAJE_VALIDACION_BP_APORTE_CIUDADANO_ID_APORTE_VACIO = "mensaje_validacion_bp_aporte_ciudadano_id_aporte_vacio";
    public static final String MENSAJE_VALIDACION_BP_APORTE_CIUDADANO_CONSECUTIVO_VACIO = "mensaje_validacion_bp_aporte_ciudadano_consecutivo_vacio";
    public static final String MENSAJE_VALIDACION_BP_APORTE_CIUDADANO_ACCION_VACIO = "mensaje_validacion_bp_aporte_ciudadano_accion_vacio";
    public static final String MENSAJE_VALIDACION_BP_APORTE_CIUDADANO_FUENTE_VACIO = "mensaje_validacion_bp_aporte_ciudadano_fuente_vacio";
    public static final String MENSAJE_VALIDACION_BP_APORTE_CIUDADANO_ID_NIVEL_PDD_VACIO = "mensaje_validacion_bp_aporte_ciudadano_id_nivel_pdd_vacio";
    public static final String MENSAJE_VALIDACION_BP_APORTE_CIUDADANO_ID_ARCHIVO_VACIO = "mensaje_validacion_bp_aporte_ciudadano_id_archivo_vacio";

    public static final String MENSAJE_VALIDACION_CAMPO_VACIO = "mensaje_validacion_campo_vacio";

    /*
     * VALIDACION CARGA DE ARCHIVOS
     */
    public static final String MENSAJE_VALIDACION_NO_COINCIDE_LONGITUD_CAMPO = "mensaje_validacion_no_coincide_longitud_campo";
    public static final String MENSAJE_VALIDACION_NO_COINCIDE_EL_TIPO_DE_DATO = "mensaje_validacion_no_coincide_el_tipo_de_dato";
    public static final String MENSAJE_VALIDACION_NO_EXISTE_LLAVE_FORANEA = "mensaje_validacion_no_existe_llave_foranea";
    public static final String MENSAJE_VALIDACION_NO_COINCIDE_EL_NUMERO_DE_CAMPOS = "mensaje_validacion_no_coincide_el_numero_de_campos";
    public static final String MENSAJE_VALIDACION_ARCHIVO_CAMPO_VACIO = "mensaje_validacion_archivo_campo_vacio";
    public static final String MENSAJE_ERRORES_CAMPO_FILA = "mensaje_errores_campo_fila";
    public static final String MENSAJE_TODOS_LOS_CAMPOS = "mensaje_todos_los_campos";
    public static final String MENSAJE_VALIDACION_NOMBRETABLAFORANEA_Y_NOMBRELLAVEPRINCIPALDETABLAFORANEA = "mensaje_validacion_nombretablaforanea_y_nombrellaveprincipaldetablaforanea";

    /**
     * Validacion PbrPoblacion
     */

    public static final String MENSAJE_VALIDACION_PDD_PBR_ID_POBLACION = "mensaje_validacion_pdd_pbr_id_poblacion";
    public static final String MENSAJE_VALIDACION_PDD_PBR_DESCRIPCION = "mensaje_validacion_pdd_pbr_descripcion";
    public static final String MENSAJE_VALIDACION_PDD_PBR_ID_PROBLEMATICA = "mensaje_validacion_pdd_pbr_id_problematica";
    public static final String TIPO_DATO_CHAR = "CHAR";
    public static final String TIPO_DATO_INTEGER = "INTEGER";
    public static final String TIPO_DATO_DOUBLE = "DECIMAL";
    public static final String TIPO_DATO_URL = "URL";
    public static final String TIPO_DATO_DATE = "DATE";

    public static final String DESCRIPCION_NA = "NA";
    public static final String CARACTER_CONCATENAR = "|";
    public static final String CARACTER_CONCATENAR_AMPERSAND = "&";
    public static final String CARACTER_COMA = ",";
    public static final String CARACTER_PUNTOYCOMA = ";";
    public static final String CARACTER_SPLIT_ESPACIO = " ";
    public static final String CARACTER_PUNTO = ".";
    public static final String CARACTER_GUION = "-";
    public static final String CARACTER_GUION_BAJO = "_";

    /**
     * Constantes para identificar los nombres de los campos en el archivo y hacer
     * match con los campos de la base de datos.
     */
    public static final String INF_PRESPUESTAL_CASE_YEAR = "YEAR";
    public static final String INF_PRESPUESTAL_CODIGO_ENTIDAD = "A.CODIGO_ENTIDAD";
    public static final String INF_PRESPUESTAL_CASE_UNIDAD_EJECUTORA = "B.UNIDAD_EJECUTORA";
    public static final String INF_PRESPUESTAL_CASE_CODIGO_PROYECTO = "CODIGO_PROYECTO";
    public static final String INF_PRESPUESTAL_CASE_CODIGO_INTERNO = "CODIGO_INTERNO";
    public static final String INF_PRESPUESTAL_CASE_MES = "MES";
    public static final String INF_PRESPUESTAL_CASE_APROPIACION_DEFINITIVA = "APROPIACION_DEFINITIVA";
    public static final String INF_PRESPUESTAL_CASE_RECURSOS_SUSPENDIDOS = "RECURSOS_SUSPENDIDOS";
    public static final String INF_PRESPUESTAL_CASE_EJECUCION_VIGENCIA = "EJECUCION_VIGENCIA";
    public static final String INF_PRESPUESTAL_CASE_GIROS_VIGENCIA = "GIROS_VIGENCIA";
    public static final String INF_PRESPUESTAL_CASE_APROPIACION_RESERVA = "APROPIACION_RESERVA";
    public static final String INF_PRESPUESTAL_CASE_EJECUCION_GIRO_RESERVA = "EJECUCION_GIRO_RESERVA";
    public static final String INF_PRESPUESTAL_CASE_CODIGO_CLASIF_PRESUPUESTAL = "CODIGO_CLASIF_PRESUPUESTAL";
    public static final String INF_PRESPUESTAL_CASE_ID_PLAN_DESARROLLO = "ID_PLAN_DESARROLLO";

    /**
     * CONST SQL
     */
    public static final String SQL_SELECT_FROM = "SELECT * FROM ";
    public static final String SQL_WHERE = " WHERE ";
    public static final String SQL_TO_DATE = "TO_DATE('";
    /**
     * CONST HTML
     */
    public static final String HTML_MESSAGE = "<mensaje>";

    /**
     *
     */
    public static final int ESTADO_ACTIVO = 1;
    public static final int ESTADO_INACTIVO = 0;
    public static final int ESTADO_MENSAJE_LEIDO = 1;
    public static final int ESTADO_MENSAJE_NO_LEIDO = 0;

    public static final String VERSION_INICIAL = "0";

    /**
     * Paremetros generales
     */
    public static final String PARAMETRO_GENERAL_ANIO_VIGENTE = "ANIO_VIGENTE";
    public static final String PARAMETRO_GENERAL_ESTADO_PRECUOTA = "ESTADO_PRECUOTA";
    public static final String PARAMETRO_GENERAL_URL_MANUAL_USUARIO = "URL_MANUAL_DE_USUARIO";
    public static final String PARAMETRO_GENERAL_URL_MANUAL_USUARIO_PA = "URL_MANUAL_DE_USUARIO_PA";
    public static final String PARAMETRO_GENERAL_URL_MANUAL_USUARIO_BP = "URL_MANUAL_DE_USUARIO_BP";
    public static final String PARAMETRO_GENERAL_URL_MANUAL_USUARIO_IP = "URL_MANUAL_DE_USUARIO_IP";
    public static final String PARAMETRO_GENERAL_URL_MANUAL_USUARIO_AFS = "URL_MANUAL_DE_USUARIO_AFS";
    public static final String PARAMETRO_GENERAL_MAX_SIZE_ARCHIVOS_VIABILIDAD = "ARCHIVO_VIABILIDAD_LIMITE_MAXIMO";
    public static final String PARAMETRO_GENERAL_REQUIERE_VIABILIDAD_CABEZA_SECTOR= "BP_REQUIERE_VIABILIDAD_CABEZA_SECTOR";

    public static final String PARAMETRO_GENERAL_CODIGO_SDP = "CODIGO_SDP";
    public static final String APLICA_PRM_ENTIDAD = "APLICA_PMR_ENTIDAD";

    /**
     * Estado Balanceo de objetivo espefificos de cadena de valor
     */
    public static final Long BP_PROY_INV_ESPECIF_CREADO = 0L;
    public static final Long BP_PROY_INV_ESPECIF_CON_METAS_PLAN = 1L;
    public static final Long BP_PROY_INV_ESPECIF_CON_PRODUCTOS = 2L;
    public static final Long BP_PROY_INV_ESPECIF_CON_ACTIVIDADES = 3L;

    /**
     * Modulos PaInconsistencias
     */
    public static final String UBICACION_DE_LA_INVERSION_PA_INCONSISTENCIA = "Ubicación de la inversión";
    public static final String CRONOGRAMA_DE_TAREAS_PA_INCONSISTENCIA = "Cronograma de Tareas";
    public static final String INDICADORES_PA_INCONSISTENCIA = "Indicadores";

    /**
     * Tipos PaInconsistencias
     */
    public static final Long INCONSISTENCIAS_PA_INCONSISTENCIA = 0L;
    public static final Long ALERTAS_PA_INCONSISTENCIA = 1L;

    /**
     * Descripciones PaInconsistencias
     */
    // CUS044
    public static final String INCONSISTENCIAS_PA_REPORTE_PCRSPEPDA = "Proyecto con recursos, sin programar en plan de acción";
    public static final String INCONSISTENCIAS_PA_REPORTE_ADPSUDLI = "Actividades del proyecto sin Ubicación de la inversión";
    public static final String INCONSISTENCIAS_PA_REPORTE_AVEBDPSPEPDA = "Actividades vigentes en Banco de Proyectos sin programación en Plan de Acción";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLIPSADM = "Ubicación de la inversión programada, sin Anualización de magnitudes";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLICADMQNCETDA = "Ubicación de la inversión con Anualización de magnitudes que no corresponde con el tipo de Anualización";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLISADR = "Ubicación de la inversión sin Anualización de recursos";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDICADRCSNCCEP = "Ubicacion de inversión con Anualización de recursos cuya sumatoria no coincide con el presupuesto";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLICADMYSR = "Ubicación de la inversión con Anualización de magnitudes y sin recursos";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLICADRYSM = "Ubicación de la inversión con Anualización de recursos y sin magnitudes";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLICPDQNHSP = "Ubicación de la inversión con población directa que no ha sido programada";
    public static final String INCONSISTENCIAS_PA_REPORTE_PDMDPNCCNDPEFEBI = "Programación de magnitud de población no coincide con número de población en ficha EBI";
    public static final String INCONSISTENCIAS_PA_REPORTE_UDLICPDCANCATS = "Ubicación de la inversión con población directa, cuya Anualización no corresponde al tipo seleccionado";
    public static final String INCONSISTENCIAS_PA_REPORTE_PCAAPOTEFEBISNUDLIA = "Proyecto con asociación a POT en Ficha EBI sin ninguna ubicación de la inversión asociada";
    public static final String INCONSISTENCIAS_PA_REPORTE_PDICPPEBDPSPEPDAA = "Proyecto de Inversión con políticas públicas asociadas en Banco de proyectos sin programación en Plan de Acción asociación";
    public static final String INCONSISTENCIAS_PA_REPORTE_OGDELMADPDI = "Objeto geográfico duplicado en la misma actividad del proyecto de inversión";
    public static final String INCONSISTENCIAS_PA_REPORTE_PCSDPEIA100 = "Proyectos cuya sumatoria de ponderaciones es inferior al 100%";
    public static final String INCONSISTENCIAS_PA_REPORTE_PCPDACSEIA100 = "Proyectos con Ponderacion de actividades cuya sumatoria es diferente al 100%";

    public static final String INCONSISTENCIAS_PA_REPORTE_PDICGEDEBDPSPEPDA = "Proyecto de Inversión con grupo etario definido en Banco de Proyectos sin programación en Plan de Acción";
    public static final String INCONSISTENCIAS_PA_REPORTE_PDICGSCSDEBDPSPEPDA = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores definidos en Banco de Proyectos sin Programación en Plan de Acción";

    public static final String INCONSISTENCIAS_PA_REPORTE_VDFFDFEBIDALPEEPDA = "Valor del flujo financiero de Ficha EBI diferente a lo programado en el plan de acción";
    public static final String INCONSISTENCIAS_PA_REPORTE_ETDRAELADPEDAFFDLFEBI = "El total de recursos anualizados en las actividades del proyecto es diferente al Flujo financiero de la Ficha EBI";
    // CUS045
    public static final String INCONSISTENCIAS_PA_REPORTE_IADIDPQMHSPPLE = "Indicadores Asociados desde Instrumentos de Planeación que no han sido programados por la entidad";
    public static final String INCONSISTENCIAS_PA_REPORTE_ADINCCETDA = "Anualización de indicadores no corresponde con el tipo de anualización";
    // CUS046\"

    public static final String INCONSISTENCIAS_PA_REPORTE_1_CUS046 = "Proyectos con tareas de ultimo nivel de desagregación sin ponderación";
    public static final String INCONSISTENCIAS_PA_REPORTE_2_CUS046 = "Proyectos con descripción de tareas \"No desagregados\" cuya ponderación vertical de todas las tareas es diferente al 100%";
    public static final String INCONSISTENCIAS_PA_REPORTE_3_CUS046 = "Proyectos con descripción de tareas \"No desagregados\" que no han sido programados en la opción \"periodicidad\" en la vigencia del plan";
    public static final String INCONSISTENCIAS_PA_REPORTE_4_CUS046 = "Proyectos con descripción de tareas \"No desagregados\"  y que en la opción \"periodicidad\"  tienen sumatoria diferente al 100%";
    public static final String INCONSISTENCIAS_PA_REPORTE_6_CUS046 = "Actividades del proyecto de inversión que no tienen tarea del cronograma asociada";

    // CUS082
    public static final String INCONSISTENCIAS_PA_REPORTE_1_CUS082 = "No se realizó la copia a POAI";
    public static final String INCONSISTENCIAS_PA_REPORTE_2_CUS082 = "La información del plan de acción es diferente a la que tiene el POAI";
    public static final String INCONSISTENCIAS_PA_REPORTE_3_CUS082 = "Total distribuido en proyectos es diferente a cuota";
    public static final String INCONSISTENCIAS_PA_REPORTE_4_CUS082 = "Existen proyectos cuya asignación presupuestal no es múltiplo de mil";

    // Reportes y alertas de CUS 136 de PA
    public static final String ALERTA_PA_REPORTE_1_CUS136 = "Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones";
    public static final String INCONSISTENCIA_PA_REPORTE_2_CUS136 = "Seguimiento de recursos cuya sumatoria total reportada es diferente a la información de presupuesto";
    public static final String INCONSISTENCIA_PA_REPORTE_3_CUS136 = "Ubicación de la inversión con seguimiento de recursos y sin magnitudes";
    public static final String INCONSISTENCIA_PA_REPORTE_4_CUS136 = "Ubicación de la inversión con seguimiento de magnitudes y sin recursos";
    public static final String INCONSISTENCIA_PA_REPORTE_5_CUS136 = "La suma total de los Crps asociados a las actividades del proyecto supera el total del valor del proyecto tanto para valor neto (Compromisos) como para giros";
    public static final String INCONSISTENCIA_PA_REPORTE_6_CUS136 = "La suma total de los Crps asociados a las actividades del proyecto es inferior al total del valor del proyecto tanto para valor neto (Compromisos) como para giros";
    public static final String INCONSISTENCIA_PA_REPORTE_7_CUS136 = "Actividades con crps asociados sin información del valor neto ingresado";
    public static final String INCONSISTENCIA_PA_REPORTE_8_CUS136 = "Actividades con crps asociados sin información del valor giro ingresado";
    public static final String INCONSISTENCIA_PA_REPORTE_9_CUS136 = "La sumatoria de los recursos de seguimiento de las ubicaciones asociadas a la actividad son superiores o inferiores al total de los recursos de la actividad que fueron asociados a través de Crps. Esto solo para el caso de Alcaldías Locales";

    // Inconsistencias y alertas del CUS 137 de PA
    public static final String ALERTA_PA_REPORTE_1_CUS137 = "Proyecto de Inversión con grupo etario programado en plan de acción y sin seguimiento";
    public static final String ALERTA_PA_REPORTE_2_CUS137 = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";
    public static final String ALERTA_PA_REPORTE_3_CUS137 = "Proyecto de Inversión con seguimiento de grupo etario superior al programado en Plan de Acción";
    public static final String ALERTA_PA_REPORTE_4_CUS137 = "Proyecto de Inversión con seguimiento de  grupos/situaciones/condiciones/sectores superior al programado en plan de acción";
    public static final String ALERTA_PA_REPORTE_5_CUS137 = "Proyecto de Inversión con grupo etario y/o grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";

    /**
     * Opciones PDD o PDL
     */
    public static final String OPCION_PDD = "PDD";
    public static final String OPCION_PDL = "PDL";

    /**
     * Nombre de Listas Simples
     */
    public static final String LS_ESTADOS_PDD = "Estados PDD";
    public static final String LS_ESTADOS_PDL = "Estados PDL";
    public static final String LS_ESTADOS_PROYECTO_INVERSION = "EstadosProyectoInversion";
    public static final String LS_NIVELES_PDD = "Niveles PDD";
    public static final String LS_CLASIFICACION_ENTIDADES = "Clasificacion";
    public static final String LS_ESTADOS_ACTIVIDAD = "EstadosActividad";
    public static final String LS_ESTADOS_INICIATIVA = "Estado iniciativa";

    /**
     * Lista de argumentos de estados de pdd
     */
    public static final String ARGUMENTO_LS_PDD_ESTADO_FORMULACION = "FoPdd";
    public static final String ARGUMENTO_LS_PDD_ESTADO_VIGENTE = "ViPdd";
    public static final String ARGUMENTO_LS_PDD_ESTADO_FINALIZADO = "FiPdd";

    /**
     * Lista argumentos de estados de Pdl
     */
    public static final String ARGUMENTO_LS_PDL_ESTADO_VIGENTE = "ViPDL";
    public static final String ARGUMENTO_LS_PDL_ESTADO_FINALIZADO = "FiPDL";

    /**
     * Lista de estados de Actividad
     */
    public static final String ARGUMENTO_LS_ACTIVIDAD_ESTADO_VIGENTE = "AcVig";
    public static final String ARGUMENTO_LS_ACTIVIDAD_ESTADO_RETIRADA = "AcRet";

    /**
     * Lista de estados de POT
     */
    public static final String POT_ESTADO_VIGENTE = "Vigente";
    public static final String POT_ESTADO_FINALIZADO = "Finalizado";

    /**
     * Lista de estado de iniciativa ciudadana
     */
    public static final String PDD_ESTADO_VIABLE = "Viable";
    public static final String PDD_ESTADO_NO_VIABLE = "No Viable";

    /**
     * Lista de argumentos de estado de iniciativa ciudadana
     */
    public static final String ARGUMENTO_LS_INICIATIVA_ESTADO_VIABLE = "Viabl";
    public static final String ARGUMENTO_LS_INICIATIVA_ESTADO_NO_VIABLE = "NoVia";

    /**
     * Lista de argumento de estados de proyecto de inversion
     */
    public static final String ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_SIN_INSCRIPCION = "SinIn";
    public static final String ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_ELIMINADO = "Elimi";
    public static final String ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_INSCRITO = "Inscr";
    public static final String ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_PROCESO_INSCRIPCION = "ProIn";
    public static final String ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_REGISTRADO = "Regis";

    /**
     * Numero Niveles de Pdd
     */
    public static final String PDD_NUMERO_NIVELES_2 = "2";

    /**
     * Numero Niveles de Pdd
     */
    public static final String ARGUMENTO_LS_PDD_NUMERO_NIVELES_2 = "2";

    /**
     * Lista argumentos de clasificacion de entidades
     */
    public static final String ARGUMENTO_LS_ENTIDAD_ALCALDIA = "AL";
    public static final String ARGUMENTO_LS_ENTIDAD_EIC = "EIC";

    /**
     * Constantes de numero de niveles PDD
     */
    public static final String REGLA_LS_PDD_CANTIDAD_NIVELES_2 = "PDD_CANTIDAD_NIVELES_2";
    public static final String REGLA_LS_PDD_CANTIDAD_NIVELES_3 = "PDD_CANTIDAD_NIVELES_3";
    public static final String REGLA_LS_PDD_CANTIDAD_NIVELES_4 = "PDD_CANTIDAD_NIVELES_4";
    public static final String REGLA_LS_PDD_CANTIDAD_NIVELES_5 = "PDD_CANTIDAD_NIVELES_5";
    public static final String REGLA_LS_PDD_CANTIDAD_NIVELES_6 = "PDD_CANTIDAD_NIVELES_6";
    public static final String REGLA_LS_PDD_CANTIDAD_NIVELES_7 = "PDD_CANTIDAD_NIVELES_7";
    public static final String REGLA_LS_BP_NO_IDENTIFICA_GRUPO_ETARIO = "NO_IDENTIFICA_GRUPO_ETARIO";

    public static final String REGLA_LS_BP_DIRIGIDO_CABEZA_SECTOR = "DIRIGIDO_CABEZA_SECTOR";
    public static final String REGLA_LS_BP_DIRIGIDO_ENTIDAD = "DIRIGIDO_ENTIDAD";
    public static final String REGLA_LS_BP_DIRIGIDO_ALCALDIA_LOCAL = "DIRIGIDO_ALCALDIA_LOCAL";
    public static final String REGLA_LS_BP_DIRIGIDO_SDP = "DIRIGIDO_SECRETARIA_DISTRITAL_PLANEACION";
    public static final String REGLA_LS_BP_DIRIGIDO_ADSCRITA = "DIRIGIDO_ADSCRITA";

    /**
     * Constantes de clasificiación y asociación de entidades
     */
    public static final String REGLA_LS_AFS_CLASIFICACION_AL = "CLASIFICACION_AL";
    public static final String REGLA_LS_ENTIDAD_CABEZA_SECTOR = "ENTIDAD_CABEZA_SECTOR";
    public static final String REGLA_LS_ENTIDAD_ADSCRITA = "ENTIDAD_ADSCRITA";

    /**
     * Constante tema cargue archivo
     */
    public static final String REGLA_LS_CARGUE_TEMA_INFORMACION_PRESUPUESTAL = "CARGUE_TEMA_INFO_PRESUPUESTAL";
    public static final String REGLA_LS_CARGUE_TEMA_INDICADOR = "CARGUE_TEMA_INDICADOR";
    public static final String REGLA_LS_CARGUE_TEMA_ARCHIVO_SGR = "CARGUE_TEMA_ARCHIVO_SGR";
    public static final String REGLA_LS_PDD_HABILITADO_AVANCE_SGR = "PDD_NO_HABILITADO_SEGUIMIENTO_SGR";
    /**
     * Constantes de estado de PDD
     */
    public static final String REGLA_LS_PDD_ESTADO_FORMULACION = "PDD_ESTADO_FORMULACION";
    public static final String REGLA_LS_PDD_ESTADO_VIGENTE = "PDD_ESTADO_VIGENTE";
    public static final String REGLA_LS_PDD_ESTADO_FINALIZADO = "PDD_ESTADO_FINALIZADO";

    /**
     * Constantes de estados de PDL
     */
    public static final String REGLA_LS_PDL_ESTADO_VIGENTE = "PDL_ESTADO_VIGENTE";
    public static final String REGLA_LS_PDL_ESTADO_FINALIZADO = "PDL_ESTADO_FINALIZADO";

    /**
     * Constantes de adoptado pdd Acuerdo/Decreto
     */
    public static final String REGLA_LS_PDD_ADOPTADO_DECRETO = "PDD_ADOPTADO_DECRETO";
    public static final String REGLA_LS_PDD_ADOPTADO_ACUERDO = "PDD_ADOPTADO_ACUERDO";

    /**
     * Constantes de estados de BpProyectoInversion
     */
    public static final String REGLA_LS_BP_PROY_INV_ESTADO_SIN_INSCRIPCION = "BP_PROY_INV_ESTADO_SIN_INSCRIPCION";
    public static final String REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO = "BP_PROY_INV_ESTADO_INSCRITO";
    public static final String REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO = "BP_PROY_INV_ESTADO_REGISTRADO";
    public static final String REGLA_LS_BP_PROY_INV_ESTADO_ELIMINADO = "BP_PROY_INV_ESTADO_ELIMINADO";
    public static final String REGLA_LS_BP_PROY_INV_ESTADO_PROCESO_INCORPORACION = "BP_PROY_INV_ESTADO_PROCESO_INCORPORACION";

    // Reglas UPL
    public static final String REGLA_LS_BP_PROY_INV_NO_APLICA_UPL = "BP_NO_APLICA_UPL";
    public static final String REGLA_LS_BP_PROY_INV_TODAS_UPL = "BP_TODAS_UPL";

    /**
     * Constantes de estados de PaInconsistencia
     */

    public static final String REGLA_LS_PA_INCONSISTENCIA_ACTIVA = "PA_INCONSISTENCIA_ACTIVA";
    public static final String REGLA_LS_PA_INCONSISTENCIA_CERRADA = "PA_INCONSISTENCIA_CERRADA";

    /**
     * Constantes de tipologia PaActubiEtarioAnual
     */

    public static final String REGLA_LS_PA_ACT_UBI_ETARIO_ANUAL_CONSTANTE = "PA_ACT_UBI_ETARIO_ANUAL_CONSTANTE";
    public static final String REGLA_LS_PA_ACT_UBI_ETARIO_ANUAL_CRECIENTE = "PA_ACT_UBI_ETARIO_ANUAL_CRECIENTE";
    public static final String REGLA_LS_PA_ACT_UBI_ETARIO_ANUAL_DECRECIENTE = "PA_ACT_UBI_ETARIO_ANUAL_DECRECIENTE";
    public static final String REGLA_LS_PA_ACT_UBI_ETARIO_ANUAL_SUMA = "PA_ACT_UBI_ETARIO_ANUAL_SUMA";

    /**
     * Constantes de PA ubicacion
     */

    public static final String REGLA_LS_PA_POBLACION_INDIRECTA = "PA_POBLACION_INDIRECTA";
    public static final String REGLA_LS_PA_PROGRAMADO_POSTERIOR = "PA_PROGRAMADO_VIGENCIA_POSTERIOR";
    public static final String REGLA_LS_PA_GESTION_RECURSOS = "TIPO_PROGRAMACION_PA_GESTION_RECURSOS";
    public static final String REGLA_LS_PA_GESTION_PRODUCTOS = "TIPO_PROGRAMACION_PA_GESTION_PRODUCTOS";
    public static final String REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION = "PA_ESTADO_ACTIVIDAD_EJECUCION";
    public static final String REGLA_LS_PA_ACTIVIDAD_EJECUCION_RESERVAS = "TIPO_PROGRAMACION_PA_EJECUCION_RESERVA";
    public static final String REGLA_LS_PA_ACTIVIDAD_ENTREGA_PRODUCTO = "TIPO_PROGRAMACION_PA_ENTREGA_PRODUCTO";
    public static final String REGLA_LS_PA_ACTIVIDAD_PROGRAMACION_NORMAL = "TIPO_PROGRAMACION_PA_NORMAL";

    /**
     * Regla negocio lista simple seguimiento-ubicacion
     */
    public static final String NOMBRE_LISTA_SIMPLE_SEGUIMIENTO_CONDICIONES = "EstadoSeguimientoMagnitud";

    /**
     * Constantes de MpAnualiacionTipo
     */
    public static final String REGLA_LS_MP_ENT_ANUAL_SUMA = "MP_ENT_ANUAL_SUMA";
    public static final String REGLA_LS_MP_ENT_ANUAL_DECRE = "MP_ENT_ANUAL_DECRE";
    public static final String REGLA_LS_MP_ENT_ANUAL_CRECI = "MP_ENT_ANUAL_CRECI";
    public static final String REGLA_LS_MP_ENT_ANUAL_CONST = "MP_ENT_ANUAL_CONST";

    /**
     * Constantes de
     */
    public static final String REGLA_LS_BP_TIPO_APP_PRIVADA_PI = "TIPO_PI_APP_PRIVADA";
    public static final String REGLA_LS_BP_TIPO_APP_PUBLICA_PI = "TIPO_PI_APP_PUBLICA";
    public static final String REGLA_LS_BP_TIPO_APP_PUBLICA_PRIVADA_PI = "TIPO_PI_APP_PUBLICO_PRIVADA";

    /**
     * Constantes de estados de BpProyInvActividad
     */
    public static final String REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_RETIRADA = "BP_PROY_INV_ACTI_ESTA_RETIRA";
    public static final String REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_VIGENTE = "BP_PROY_INV_ACTI_ESTA_VIGENTE";
    public static final String REGLA_LS_BP_PROY_INV_ACTIVIDAD_ESTADO_EN_PROCESO = "BP_PROY_INV_ACTI_ESTA_EJECU";

    /**
     * Constantes de Agregacion de mp indicador
     */
    public static final String REGLA_LS_MP_INDICADOR_AGREGACION_AGREGA = "MP_INDICADOR_AGREGACION_AGREGA";
    public static final String REGLA_LS_MP_INDICADOR_AGREGACION_NO_AGREGA = "MP_INDICADOR_AGREGACION_NO_AGREGA";

    /**
     * Constantes de PA_AFS_PLANIFICIACION
     */
    public static final String REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO = "PA_AFS_PLANIFICACION_SEGUIMIENTO";
    public static final String REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION = "PA_AFS_PLANIFICACION_PROGRAMACION";
    public static final String REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION = "PA_AFS_PLANIFICACION_REPROGRAMACION";
    public static final String REGLA_LS_PA_AFS_PLANIFICACION_POAI = "PA_AFS_PLANIFICACION_POAI";
    public static final String REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION = "PA_AFS_PLANIFICACION_ACTUALIZACION";

    public static final String REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL = "PA_AFS_PLANIFICACION_DISTRITAL";
    public static final String REGLA_LS_PA_AFS_PLANIFICACION_LOCAL = "PA_AFS_PLANIFICACION_LOCAL";

    /**
     * Tipos de seguimiento - planificación de alertas
     */
    public static final String REGLA_LS_TIPO_SEGUIMIENTO_COMPLETO = "TIPO_SEGUIMIENTO_COMPLETO";
    public static final String REGLA_LS_TIPO_SEGUIMIENTO_INDICADORES = "TIPO_SEGUIMIENTO_INDICADORES";
    public static final String REGLA_LS_TIPO_SEGUIMIENTO_DOS_PLANES = "TIPO_SEGUIMIENTO_DOS_PLANES";

    /**
     * Constantes de PA_AFS_POAI_GLOBAL
     */

    public static final String REGLA_LS_PA_AFS_POAI_GLOBAL_FINALIZADO = "ESTADO_POAI_GLOBAL_FINALIZADO";
    public static final String REGLA_LS_PA_AFS_POAI_GLOBAL_ABIERTO = "ESTADO_POAI_GLOBAL_ABIERTO";
    public static final String REGLA_LS_PA_AFS_POAI_GLOBAL_CERRADO = "ESTADO_POAI_GLOBAL_CERRADO";

    /**
     * Constantes de PA_IND_SEGUIMIENTO
     */
    public static final String REGLA_LS_PA_IND_SEGUIMIENTO_VALIDADO = "PA_IND_SEGUIMIENTO_VALIDADO";
    public static final String REGLA_LS_PA_IND_SEGUIMIENTO_DEVUELTO = "PA_IND_SEGUIMIENTO_DEVUELTO";
    public static final String REGLA_LS_IP_SEGUIMIENTO_SIN_ESTADO = "IP_SEGUIMIENTO_SIN_ESTADO";
    public static final String REGLA_LS_PA_IND_SEGUIMIENTO_FINALIZADA_POR_CUMPLIMIENTO = "PA_ESTADO_ACTIVIDAD_FINALIZADA_CUMPLIMIENTO";

    /**
     * Constantes Estados de Inciativa ciudadana
     */
    public static final String REGLA_LS_BP_INICIATIVA_ESTADO_VIABLE = "BP_INICIATIVA_ESTA_VIABLE";
    public static final String REGLA_LS_BP_INICIATIVA_ESTADO_NO_VIABLE = "BP_INICIATIVA_ESTA_NO_VIABLE";

    /**
     * Constante estados indicadores de PA
     */
    public static final String REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO = "INDICADOR_ESTADO_PA_FINA";
    public static final String REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO_CUMPLIMIENTO = "INDICADOR_ESTADO_PA_FINA_CUMP";
    public static final String REGLA_LS_INDICADOR_ESTADO_PA_ACT_FINALIZADO_CUMPLIMIENTO = "PA_ESTADO_ACTIVIDAD_FINALIZADA_CUMPLIMIENTO";
    public static final String REGLA_LS_INDICADOR_ESTADO_PA_SUSPENDIDO = "INDICADOR_ESTADO_PA_SUSP";
    public static final String REGLA_LS_INDICADOR_ESTADO_PA_VIGENTE = "INDICADOR_ESTADO_PA_VIG";

    public static final String NOMBRE_LISTA_SIMPLE_SEGUIMIENTO = "Proceso";

    /**
     * Prefico para constantes de localidades
     */
    public static final String PREFIJO_REGLA_LS_LOCALIDADES = "LS_LOCALIDAD_";
    public static final String PREFIJO_REGLA_LS_SECTORES = "SECTOR_";

    /**
     *
     */
    public static final String ESTADO_STRING_ACTIVO = "Activo";
    public static final String ESTADO_STRING_INACTIVO = "Inactivo";

    // Estados seguimiento indicadores IP
    public static final Integer ESTADO_CERRADO_MP_IP = 1;
    public static final Integer ESTADO_EN_CONSOLIDACION_MP_IP = 0;

    /**
     * Momentos PddPrbValoracion
     */
    public static final String MOMENTO_STRING_ANTES = "Antes";
    public static final String MOMENTO_STRING_DURANTE = "Durante";
    public static final String MOMENTO_STRING_DESPUES = "Despues";

    /**
     * Constantes
     */
    public static final String STRING_DE_ENTIDAD_NO_APLICA = "Entidad No Aplica";
    public static final String CODIGO_ENTIDAD_DE_ENTIDAD_NO_APLICA = "0";
    public static final String NO_APLICA = "N/A";

    /**
     * Constantes para consecutivos
     */
    public static final String NOMBRE_CONSETIVO_INICIATIVA_CIUDADANA = "Iniciativa Ciudadana";
    public static final String NOMBRE_CONSETIVO_PDL = "SpddPdl";
    public static final String NOMBRE_CONSETIVO_BP_PROYECTO_INVERSION = "BpProyectoInversion";
    public static final String DESCRIPCION_CONSETIVO_INICIATIVA_CIUDADANA = "Consecutivos de Iniciativas Ciudadanas";
    public static final String DESCRIPCION_CONSETIVO_MR_PDL = "Consecutivos para crear una MR de PDL";
    public static final String DESCRIPCION_CONSETIVO_PLAND_DESARROLLO_LOCAL = "Consecutivos de Plan de Desarrollo Local";
    public static final String DESCRIPCION_CONSETIVO_BP_PROYECTO_INVERSION = "Consecutivos de Proyecto de Inversion";
    public static final List<String> NOMBRES_PARA_COSECUTIVOS_PARA_AL = new ArrayList<String>(
            Arrays.asList(NOMBRE_CONSETIVO_INICIATIVA_CIUDADANA, CORE_CONSECUTIVO_TABLA_MR_PDL));
    //	public static final List<String> NOMBRES_PARA_COSECUTIVOS_PARA_ENTIDAD = new ArrayList<String>(
//			Arrays.asList(NOMBRE_CONSETIVO_BP_PROYECTO_INVERSION));
    public static final List<String> DESCRIPCION_PARA_COSECUTIVOS_PARA_AL = new ArrayList<String>(
            Arrays.asList(DESCRIPCION_CONSETIVO_INICIATIVA_CIUDADANA, DESCRIPCION_CONSETIVO_MR_PDL));
//	public static final List<String> DESCRIPCION_PARA_COSECUTIVOS_PARA_ENTIDAD = new ArrayList<String>(
//			Arrays.asList(DESCRIPCION_CONSETIVO_BP_PROYECTO_INVERSION));

//	public static final List<String> NOMBRES_PARA_COSECUTIVOS = new ArrayList<String>(Arrays.asList(
//			NOMBRE_CONSETIVO_INICIATIVA_CIUDADANA, NOMBRE_CONSETIVO_PDL, NOMBRE_CONSETIVO_BP_PROYECTO_INVERSION));
//	public static final List<String> DESCRIPCION_PARA_COSECUTIVOS = new ArrayList<String>(
//			Arrays.asList(DESCRIPCION_CONSETIVO_INICIATIVA_CIUDADANA, DESCRIPCION_CONSETIVO_PLAND_DESARROLLO_LOCAL,
//					DESCRIPCION_CONSETIVO_BP_PROYECTO_INVERSION));

    /**
     *
     */
    public static final String TIPO_PD = "PD";
    public static final String TIPO_PI = "PI";

    /**
     * Respuestas HTTP
     */
    public static final int RESPUESTA_EXITOSA = 200;
    public static final int RESPUESTA_ERROR_EXTERNO = 400;
    public static final int RESPUESTA_TIEMPO_EXCEDIDO = 408;
    public static final int RESPUESTA_EXCEPCION = 500;
    public static final int RESPUESTA_EXITOSA_POST = 201;

    /**
     * Constantes email.
     */
    public static final String EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
            + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

    /*
     * Mensajes expcepciones
     */
    public static final String MENSAJE_EXCEPCION_GENERICA = "mensaje_excepcion_generica";
    public static final String MENSAJE_EXCEPCION_LOGO = "mensaje_excepcion_logo";
    public static final String MENSAJE_EXCEPCION_GENERICA_IO_FILE = "mensaje_excepcion_generica_io_file";
    public static final String MENSAJE_EXCEPCION_GENERICA_JRE = "mensaje_excepcion_generica_jre";
    public static final String MENSAJE_EXCEPCION_GENERICA_IO = "mensaje_excepcion_generica_io";
    public static final String MENSAJE_EXCEPCION_GENERICA_SQL = "mensaje_excepcion_generica_sql";

    public static final String MENSAJE_ENTIDAD_CERRADA_CARGUE_MASIVO = "mensaje_entidad_cerrada_cargue_masivo";
    public static final String MENSAJE_EXCEPCION_SIZE_ARCHIVO_VIABILIDAD = "mensaje_excepcion_size_archivo_viabilidad";
    /*
     * Mensajes Seguridad api
     */

    public static final int SEGURIDADAPI_CODIGO_OK = 0;
    public static final int SEGURIDADAPI_CODIGO_USUARIO_CONTRASENIA_EN_BLANCO = -1;
    public static final int SEGURIDADAPI_CODIGO_USUARIO_CONTRASENIA_INVALIDAS = -2;
    public static final int SEGURIDADAPI_CODIGO_TIPO_USUARIO_INVALIDO = -3;
    public static final int SEGURIDADAPI_CODIGO_USUARIO_ERROR_NO_EXISTE = -4;
    public static final int SEGURIDADAPI_CODIGO_LDAP_ERROR = -5;
    public static final int SEGURIDADAPI_CODIGO_ERROR_SERVICIO_NO_SE_ENCUENTRA = -6;
    public static final int SEGURIDADAPI_CODIGO_TOKEN_INVALIDO = -7;
    public static final int SEGURIDADAPI_CODIGO_USUARIO_USUARIO_INHABILITADO = -8;
    public static final int SEGURIDADAPI_CODIGO_USUARIO_CAMBIAR_CONTRASENIA = -9;
    public static final int SEGURIDADAPI_CODIGO_ROL_NO_EXISTE = -10;
    public static final int SEGURIDADAPI_CODIGO_USUARIO_NO_TIENE_PERMISO_APLICACION = -11;
    public static final int SEGURIDADAPI_CODIGO_ERROR = -99;
    public static final int SEGURIDADAPI_CODIGO_ADVERTENCIA = 2;

    public static final String MENSAJE_SEGURIDADAPI_OK = "mensaje_seguridadapi_ok";
    public static final String MENSAJE_SEGURIDADAPI_ADVERTENCIA = "mensaje_seguridadapi_advertencia";
    public static final String MENSAJE_SEGURIDADAPI_ERROR = "mensaje_seguridadapi_error";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_ERROR_EXISTE = "mensaje_seguridadapi_usuario_error_existe";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_ERROR_NO_EXISTE = "mensaje_seguridadapi_usuario_error_no_existe";
    public static final String MENSAJE_SEGURIDADAPI_TOKEN_INVALIDO = "mensaje_seguridadapi_token_invalido";
    public static final String MENSAJE_SEGURIDADAPI_TOKEN_VALIDO = "mensaje_seguridadapi_token_valido";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_CONTRASENIA_EN_BLANCO = "mensaje_seguridadapi_usuario_contrasenia_en_blanco";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_CONTRASENIA_INVALIDAS = "mensaje_seguridadapi_usuario_contrasenia_invalidas";
    public static final String MENSAJE_SEGURIDADAPI_ERROR_SERVICIO_NO_SE_ENCUENTRA = "mensaje_seguridadapi_error_servicio_no_se_encuentra";
    public static final String MENSAJE_SEGURIDADAPI_TIPO_USUARIO_INVALIDO = "mensaje_seguridadapi_tipo_usuario_invalido";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_USUARIO_INHABILITADO = "mensaje_seguridadapi_usuario_usuario_inhabilitado";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_CAMBIAR_CONTRASENIA = "mensaje_seguridadapi_usuario_cambiar_contrasenia";
    public static final String MENSAJE_SEGURIDADAPI_USUARIO_NO_TIENE_PERMISO_APLICACION = "mensaje_seguridadapi_usuario_no_tiene_permiso_aplicacion";
    public static final String MENSAJE_SEGURIDADAPI_ROL_NO_EXISTE = "mensaje_seguridadapi_rol_no_existe";
    public static final String MENSAJE_SEGURIDADAPI_LDAP_ERROR = "mensaje_seguridadapi_ldap_error";
    public static final String MENSAJE_SEGURIDADAPI_MENSAJE_CRITERIOS_CONTRASENA = "mensaje_seguridadapi_mensaje_criterios_contrasena";
    public static final String MENSAJE_SEGURIDADAPI_TIPO_USUARIO_INVALIDA = "mensaje_seguridadapi_tipo_usuario_invalida";
    public static final String MENSAJE_REGISTRO_REPETIDO = "mensaje_de_registro_repetido";
    public static final String MENSAJE_RECURSOS_PROGRAMADOS_MENORES_EJECUTADOS_SEGUIMIENTO = "mensaje_recursos_progrados_menores_ejecutados_seguimiento";
    public static final String MENSAJE_RECURSOS_EJECUTADOS_ANTERIOR_ERROR_CRECIENTE = "mensaje_recursos_ejecutados_anterior_error_creciente";
     public static final String MENSAJE_RECURSOS_EJECUTADOS_ANTERIOR_ERROR_DECRECIENTE = "mensaje_recursos_ejecutados_anterior_error_decreciente";
    public static final String MENSAJE_RECURSOS_EJECUTADOS_ANTERIOR_ERROR_SUM_CNTE = "mensaje_recursos_ejecutados_anterior_error_sum_cnte";
    public static final String MENSAJE_GIROS_ANTERIOR_ERROR_SUM_CNTE = "mensaje_giros_anterior_error_sum_cnte";
    public static final String MENSAJE_MAG_EJECUCION_ERROR_CRECIENTE = "mensaje_mag_ejecucion_error_creciente";
    public static final String MENSAJE_MAG_EJECUCION_ERROR_DECRECIENTE = "mensaje_mag_ejecucion_error_decreciente";
    public static final String MENSAJE_MAG_EJECUCION_ERROR_SUM_CNTE = "mensaje_mag_ejecucion_error_sum_cnte";
    public static final String MENSAJE_RECURSOS_PROGRAMADOS_MENORES_COMPROMISOS_AL = "mensaje_recursos_progrados_menores_compromisos_al_seguimiento";
    public static final String MENSAJE_ARCHIVO_SUPERA_TAMANIO_PERMITIDO = "mensaje_archivo_supera_tamanio_permitido";
    public static final String MENSAJE_ROLES_VACIO = "mensaje_roles_vacio";
    public static final String MENSAJE_TOTAL_EN_CERO = "mensaje_total_en_cero";

    /**
     * Mensajes IP
     */
    public static final String MENSAJE_OBTENER_OBRAS_CONCRETAS_POR_METAS_CORRECTO = "mensaje_obtener_obras_concretas_por_metas";
    public static final String MENSAJE_OBTENER_OBRAS_CONCRETAS_POR_METAS_INCORRECTO = "mensaje_obtener_obras_concretas_incorrecto";
    public static final String MENSAJE_ERROR_SERVICIO_INTERNO = "mensaje_error_servicio_interno";
    public static final String MENSAJE_ELIMINAR_PDD_META_CORRECTO = "mensaje_eliminar_pdd_meta";
    public static final String MENSAJE_ELIMINAR_OBRA_CONCRETA_CORRECTO = "mensaje_eliminar_obra_concreta_correcto";
    public static final String MENSAJE_CREAR_PDD_META_CORRECTO = "mensaje_crear_pdd_meta_correcto";
    public static final String MENSAJE_CREAR_PDD_META_INCORRECTO = "mensaje_crear_pdd_meta_incorrecto";
    public static final String MENSAJE_CREAR_PDD_OBRA_CONCRETA_CORRECTO = "mensaje_crear_pdd_obra_concreta_correcto";
    public static final String MENSAJE_CREAR_PDD_OBRA_CONCRETA_INCORRECTA = "mensaje_crear_pdd_obra_concreta_incorrecta";
    public static final String MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_CORRECTO = "mensaje_modificar_pdd_obra_concreta_correcta";
    public static final String MENSAJE_MODIFICAR_PDD_META_CORRECTO = "mensaje_modificar_pdd_meta_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_META_INCORRECTO = "mensaje_modificar_pdd_meta_incorrecto";
    public static final String MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_INCORRECTO = "mensaje_modificar_pdd_obra_concreta_incorrecta";
    public static final String MENSAJE_ELIMINAR_PDD_META_INCORRECTO = "mensaje_eliminar_pdd_meta_incorrecto";
    public static final String MENSAJE_ELIMINAR_OBRA_CONCRETA_INCORRECTO = "mensaje_eliminar_obra_concreta_incorrecto";
    public static final String MENSAJE_FATAL_JSON = "mensaje_fatal_json_error";
    public static final String MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_CORRECTO = "mensaje_pdd_prb_indicador_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_INCORRECTO = "mensaje_pdd_prb_indicador_incorrecto";
    public static final String MENSAJE_REGISTRO_REPETIDO_PDD_PRB_INDICADOR = "mensaje_registro_repetido_pdd_prb_indicador";
    public static final String MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO = "mensaje_modificar_pdd_prb_indicador_correcto";
    public static final String MENSAJE_ELMINAR_PDD_PRB_INDICADOR_CORRECTO = "mensaje_eliminar_pdd_prb_indicador_correcto";
    public static final String MENSAJE_ELMINAR_PDD_PRB_INDICADOR_INCORRECTO = "mensaje_eliminar_pdd_prb_indicador_incorrecto";
    public static final String MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_CORRECTO = "mensaje_obtener_todos_prb_indicador_correcto";
    public static final String MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_INCORRECTO = "mensaje_obtener_todos_prb_indicador_incorrecto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_INDICADOR_CORRECTO = "mensaje_obtener_todos_pdd_indicador_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_INDICADOR_INCORRECTO = "mensaje_obtener_todos_pdd_indicador_incorrecto";
    public static final String MENSAJE_OBTENER_PDD_ESTADO_FORMULACION_INCORRECTO = "mensaje_obtener_pdd_estado_formulacion_incorrecto";
    public static final String MENSAJE_OBTENER_PDD_ESTADO_FORMULACION_CORRECTO = "mensaje_obtener_pdd_estado_formulacion_correcto";
    public static final String MENSAJE_OBTENER_PLAN_APERTURA_POR_PLANIFICACION = "mensaje_obtener_plan_apertura_por_planificacion";
    public static final String MENSAJE_ERROR_OBTENER_PLAN_APERTURA_POR_PLANIFICACION = "mensaje_error_obtener_plan_apertura_por_planificacion";
    public static final String MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION = "mensaje_obtener_ponderacion_de_tareas_por_proyecto_de_inversion";
    public static final String MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION = "mensaje_error_obtener_ponderacion_de_tareas_por_proyecto_de_inversion";
    public static final String MENSAJE_ELIMINAR_CRONOGRAMA_TAREA = "mensaje_eliminar_cronograma_tarea";
    public static final String MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA = "mensaje_error_eliminar_cronograma_tarea";
    public static final String MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA_POR_HITO = "mensaje_error_eliminar_cronograma_tarea_por_hito";
    public static final String MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA_POR_SEGUIMIENTO = "mensaje_error_eliminar_cronograma_tarea_por_seguimiento";
    public static final String MENSAJE_ERROR_ELIMINAR_CRONOGRAMA_TAREA_POR_PROGRAMACION = "mensaje_error_eliminar_cronograma_tarea_por_programacion";

    public static final String MENSAJE_OBTENER_TODOS_PA_INDICADOR_CORRECTAMENTE = "mensaje_obtener_todos_pa_indicador_correctamente";
    // Llaves de mapa de ArbolDTO

    public static final String MENSAJE_OBTENER_TODOS_MP_ANUALIZAR_CORRECTO = "mensaje_obtener_todos_mp_anualizar_correcto";
    public static final String MENSAJE_OBTENER_TODOS_META_RESULTADO_CORRECTO = "mensaje_obtener_todos_meta_producto_correcto";
    public static final String MENSAJE_OBTENER_TODOS_MP_INDICADOR_CORRECTO = "mensaje_obtener_todos_mp_indicador_correcto";

    public static final String MAPA_LLAVE_COMPROMISO = "compromiso";
    public static final String MAPA_LLAVE_META = "meta";
    public static final String MAPA_LLAVE_OBRA = "obra";
    // public static final String MAPA_LLAVE_PDD_NIVEL = "pddNivel"
    public static final String MENSAJE_OBTENER_TODOS__PROY_INV_FINANCIA_POR_ID_PROYECTO = "mensaje_obtener_todos_proy_inversion_fiannciera_identificador_proyecto";
    public static final String MENSAJE_OBTENER_TODOS_PRESENTACION_INICIATIVA_CIUDADANA = "mensaje_obtener_todos_presentacion_iniciativa_ciudadana";
    public static final String MENSAJE_OBTENER_PDD_META_PRODUCTO_INDICADOR_CORRECTO = "mensaje_obtener_pdd_meta_producto_indicador_correcto";
    public static final String MENSAJE_CREAR_PDDMP_INDICADOR_CORRECTO = "mensaje_crear_pddmp_indicador_correcto";
    public static final String MENSAJE_CREAR_PDDMP_INDICADOR_INCORRECTO = "mensaje_crear_pddmp_indicador_incorrecto";
    public static final String MENSAJE_ELIMINAR_PDD_INDICADOR_META_PRODUCTO_CORRECTO = "mensaje_eliminar_pdd_indicador_meta_producto_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_MP_ENTIDADES_CORRECTO = "mensaje_obtener_todos_pdd_mp_entidades_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_TECHO_HACIENDA_CORRECTO = "mensaje_obtener_todos_pdd_techo_hacienda_correcto";
    public static final String MENSAJE_CREAR_PDD_TECHO_HACIENDA_CORRECTO = "mensaje_crear_pdd_techo_hacienda_correcto";

    public static final String MENSAJE_ELIMINAR_MP_ENTIDAD_CORRECTO = "mensaje_eliminar_mp_entidad_correcto";
    public static final String MENSAJE_ELIMINAR_MP_REGISTROS_ASOCIADOS = "mensaje_eliminar_mp_entidad_registros_asociados";
    public static final String MENSAJE_ELIMINAR_MP_ENTIDAD_INCORRECTO = "mensaje_eliminar_mp_entidad_incorrecto";
    public static final String MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO = "mensaje_eliminar_techo_hacienda_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_MP_ENTIDAD_CORRECTO = "mensaje_registrar_pdd_mp_entidad_correcto";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS = "/ippot/obtener_todos_pot";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_POR_ID = "/ippot/obtener_por_id/{id}";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_RUTA_ARBOL_POT = "/ippot/obtener_ruta_arbol_pot/{id}";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_POT_VIGENTE = "/ippot/obtener_pot_vigente";
    public static final String CORE_CONTROLLER_IP_VALIDAR_ESTRUCTURA_POT = "/ippot/validar_estructura_pot/{id}";
    public static final String CORE_CONTROLLER_IP_POT_CONSULTAR_NIVELES_OBRA_PROYECTO_POT_RAMA = "/ippot/consultar_niveles_obra_proyecto_por_rama/{id}";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS_ORDENADOS_POR_CODIGO_POT = "/ippot/obtener_todos_ordenados_por_codigo_pot";
    public static final String CORE_CONTROLLER_IP_POT_AGREGAR_POT = "/ippot/registrar_pot";
    public static final String CORE_CONTROLLER_IP_POT_MODIFICAR_POT_NIVEL = "/ippot/modificar_pot_nivel";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_POT_NIVEL = "/ippot/obtener_niveles_pot";
    public static final String CORE_CONTROLLER_IP_POT_MODIFICAR_ESTADO_POT_NIVEL = "/ippot/modificar_niveles/{idnivel}/{cerrado}";
    public static final String CORE_CONTROLLER_IP_POT_MODIFICAR_ESTADO_RAMA = "/ippot/modificar_rama/{idrama}/{cerrado}";
    public static final String CORE_CONTROLLER_IP_POT_MODIFICAR_RAMA = "/ippot/modificar_rama_nombre/{idrama}/{nombre}";
    public static final String CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_INSTRUMENTO_DE_POT_VIGENTE = "/ippot/obtener_todos_pot_instrumento_de_pot_vigente";
    public static final String MENSAJE_MODIFICAR_POT_RAMA_CORRECTO = "mensaje_modificar_pot_correcto";
    public static final String MENSAJE_REGISTRAR_MP_INDICADOR_ENTIDAD_CORRECTO = "mensaje_registrar_mp_indicador_entidad_correcto";
    public static final String MENSAJE_MODIFICAR_MP_INDICADOR_ENTIDAD_CORRECTO = "mensaje_modificar_mp_indicador_entidad_correcto";
    public static final String MENSAJE_REGISTRAR_BP_INCIATIVA_CIUDADANA_CORRECTO = "mensaje_registrar_bp_iniciativa_ciudadana_correcto";
    public static final String MENSAJE_ELIMINAR_INICIATIVA_CIUDADANA_CORRECTO = "mensaje_eliminar_iniciativa_ciudadana_correcto";
    public static final String MENSAJE_MODIFICAR_BP_INCIATIVA_CIUDADANA_CORRECTO = "mensaje_modificar_bp_iniciativa_ciudadana_correcto";
    public static final String MENSAJE_OBTENER_PDD_VIGENTE = "mensaje_obtener_pdd_vigente";
    public static final String MENSAJE_PDD_VIGENTE_INEXISTENTE = "mensaje_pdd_vigente_inexistente";
    public static final String MENSAJE_MODIFICAR_FUNCIONARIO_CLAVE_ENTIDAD_CORRECTO = "mensaje_modificar_funcionario_clave_entidad";
    public static final String MENSAJE_REGISTRO_REPETIDO_FUNCIONARIO_CLAVE_ENTIDAD = "mensaje_registro_repetido_funcionario_clave_entidad";
    public static final String MENSAJE_ELIMINAR_PA_ACT_UBI_POL_CORRECTAMENTE = "mensaje_eliminar_pa_act_ubi_pol_correctamente";
    public static final String MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_CORRECTAMENTE = "mensaje_eliminar_pa_act_ubi_etario_correctamente";
    public static final String MENSAJE_ELIMINAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO = "mensaje_eliminar_pa_act_ubi_etario_incorrectamente_con_seguimiento";
    public static final String MENSAJE_MODIFICAR_PA_ACT_UBI_ETARIO_INCORRECTAMENTE_CON_SEGUIMIENTO = "mensaje_modificar_pa_act_ubi_etario_incorrectamente_con_seguimiento";
    public static final String MENSAJE_MODIFICAR_PA_ACT_UBI_EQUIPAMENTO_INCORRECTAMENTE_CON_SEGUIMIENTO = "mensaje_modificar_pa_act_ubi_equipamiento_incorrectamente_con_seguimiento";
    public static final String MENSAJE_MODIFICAR_PA_INDICADOR_INCORRECTAMENTE_CON_SEGUIMIENTO = "mensaje_modificar_pa_indicador_incorrectamente_con_seguimiento";
    public static final String MENSAJE_MODIFICAR_PA_INDICADOR_SEGUIMIENTO_DIFERENTE_100_PORCIENTO = "mensaje_modificar_pa_indicador_seguimiento_diferente_100_porciento";
    public static final String MENSAJE_ELIMINAR_PA_ACT_UBI_POT_OBRA_CORRECTAMENTE = "MENSAJE_ELIMINAR_PA_ACT_UBI_POT_OBRA_CORRECTAMENTE";
    public static final String MENSAJE_ELIMINAR_PA_INDICADOR_ANUALIZA_CORRECTAMENTE = "mensaje_eliminar_pa_indicador_anualiza_correctamente";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_INDICADORES_META_PRODUCTO = "/ipplandistrital/obtener_ind_meta_productos";
    public static final String MENSAJE_ESTRUCTURA_PDD_VIGENTE_INCORRECTA = "mensaje_estructura_pdd_vigente_incorrecta";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_AJUSTE_CONSEJO_POR_ID_PDD = "/ipplandistrital/obtener_todos_pdd_ajuste_consejo_por_id_pdd/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_MP_ENTIDAD_Y_ANUALIZACION_POR_ID_META_PRODUCTO = "/ipplandistrital/obtener_todos_pdd_mp_entidad_y_anualizacion_por_id_meta_producto/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_SUBTEMA_ENTIDAD_POR_ID_SUBTEMA = "/ipplandistrital/consultar_todos_pdd_subtema_entidad_por_id_subtema/{id}";

    public static final String CORE_CONTROLLER_BP_MODIFICAR_FUENTE_FINANCIACION = "/bpproyinv/modificar_fuente_financiacion";
    public static final String CORE_CONTROLLER_BP_OBTENER_TODAS_FUENTES_FINANCIACION_PYOYECT = "/bpproyinv/obtener_todas_funetes_financia_proyect";
    public static final String CORE_CONTROLLER_BP_REGISTRAR_FUENTE_FINANCIACION_PYOYECT = "/bpproyinv/registrar_proy_inv_financia";

    public static final String CORE_CONTROLLER_BP_MODIFICAR_RESPONSABLE_PROYECTO_INVERSION = "/bpproyinv/modificar_responsable_proyecto_inv";

    public static final String CORE_CONTROLLER_BP_OBTENER_TODAS_TERRITORIALIZACIONES_POR_PROYECTO = "/bpproyinv/obtener_territorializaciones_por_proyecto/{id}";
    public static final String CORE_CONTROLLER_BP_OBTENER_TODAS_UPL_POR_PROYECTO = "/bpproyinv/obtener_upls_por_proyecto/{id}";
    public static final String CORE_CONTROLLER_BP_OBTENER_TODOS_ARCHIVO_ARBOL_POR_PROYECTO = "/bpproyinv/obtener_todos_archivo_arbol_por_proyecto/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FINANCIA = "/bpproyinv/eliminar_bp_proy_inv_financia";
    public static final String CORE_CONTROLLER_BPPROYINV_AGREGAR_BP_PROY_INV_FILE_ARBOL = "/bpproyinv/agregar_bp_proy_inv_file_arbol";
    public static final String CORE_CONTROLLER_BPPROYINV_AGREGAR_BP_PROY_INVERSION = "/bpproyinv/agregar_bp_proy_inversion";
    public static final String MENSAJE_FUENTE_FINANCIACION_NO_ENCONTRADA = "mensaje_fuente_financiacion_no_encontrada";
    public static final String MENSAJE_FUENTE_FINANCIACION_ELIMINADA = "mensaje_fuente_financiacion_eliminada";
    public static final String MENSAJE_MODIFICAR_BP_PROY_INV_ANUALIZA = "mensaje_modificar_bp_proy_inv_anualiza";
    public static final String MENSAJE_MODIFICAR_ERROR_BP_PROY_INV_ANUALIZA = "mensaje_modificar_error_bp_proy_inv_anualiza";
    public static final String MENSAJE_MODIFICAR_CORRECTO_BP_PROY_INV_ANUALIZA = "mensaje_modificar_correcto_bp_proy_inv_anualiza";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_FILTRADO = "/bpproyinv/obtener_todos_bp_proy_inv_politica_filtrado";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_POR_PROYECTO_NO_IN_UBICACION = "/bpproyinv/obtener_todos_bp_proy_inv_politica_porproy_noinubicacion";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDD_POLITICA_PUBLICA_FILTRADO = "/bpproyinv/obtener_todos_pdd_politica_publica_filtrado";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION = "/bpproyinv/registrar_relacion_pddpoliticapublic_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION = "/bpproyinv/modificar_relacion_pddpoliticapublic_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION = "/bpproyinv/eliminar_relacion_pddpoliticapublic_con_bpproyectoInversion/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_LINEA = "/bpproyinv/obtener_todos_bp_proy_inv_linea/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION = "/bpproyinv/registrar_relacion_lineainversion_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION = "/bpproyinv/modificar_relacion_lineainversion_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION = "/bpproyinv/eliminar_relacion_lineainversion_con_bpproyectoinversion/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION = "/bpproyinv/obtener_todos_bp_proy_inv_pmr";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION = "/bpproyinv/registrar_relacion_mrindicador_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION = "/bpproyinv/modificar_relacion_mrindicador_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION = "/bpproyinv/eliminar_relacion_mrindicador_con_bpproyectoinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION = "/bpproyinv/eliminar_todos_relacion_mrindicador_con_bpproyectoinversion/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_POTOBRA_CON_BPPROYECTOINVERSION_POR_IDPROYINVERSION = "/bpproyinv/obtener_todos_relacion_obrapot_con_bpproyectoinversion_por_idproyinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_RELACION_PA_POTOBRA_CON_BPPROYECTOINVERSION_POR_IDPROYINVERSION_Y_OBRAPOT = "/bpproyinv/obtener_relacion_pa_obrapot_con_bpproyectoinversion_por_idproyinversion_y_pot/{id}/{idObraPot}";
    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION = "/bpproyinv/registrar_relacion_obrapot_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION = "/bpproyinv/modificar_relacion_obrapot_con_bpproyectoinversion";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION = "/bpproyinv/eliminar_relacion_obrapot_con_bpproyectoinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_TODOS_RELACION_POTOBRA_CON_BPPROYECTOINVERSION = "/bpproyinv/eliminar_todos_relacion_obrapot_con_bpproyectoinversion/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVESPECIF_POR_IDPROYINVERSION = "/bpproyinv/obtener_todos_bpproyinvespecif_por_idproyinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYINVESPECIF_POR_IDESPECIFICO = "/bpproyinv/eliminar_bpproyinvespecif_por_idespecifico/{idEspecifico}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYMETAPLAN_POR_ID = "/bpproyinv/eliminar_bp_proyecto_inversion_meta_plan_por_id/{idProyMetaPlan}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BPPROYPRODUCTO_POR_ID = "/bpproyinv/eliminar_bp_proyecto_inversion_producto_por_id/{idProducto}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_PDDMETAPRODUCTO_CON_BPPROYOBJESPECIF_POR_IDPROYOBJESPECIF = "/bpproyinv/obtener_todos_relacion_pddmetaproducto_con_bpproyobjespecif_por_idproyobjespecif/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVPRODUCTO_POR_IDPROYMETAPLAN = "/bpproyinv/obtener_todos_bpproyinvproducto_por_idproymetaplan/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BPPROYINVACTIVIDAD_POR_IDPRODUCTO = "/bpproyinv/obtener_todos_bpproyinvactividad_por_idproducto/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDD_POLITICA_PUBLICA = "/bpproyinv/obtener_todos_pdd_politica_publica_sin_relacion_con_proyecto_inversion/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDDMETAPRODUCTO_RELACIONADOS_A_NIVELATRIBUTO_DE_NIVEL2_DE_PROYECTOINVERSION = "/bpproyinv/obtener_todos_pddmetaproducto_relacionados_a_nivelatributo_de_nivel2_de_proyectoInversion/{idProyecto}";
    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PDDMETAPRODUCTO_RELACIONADOS_A_NIVELATRIBUTO_DE_NIVEL2_DE_PROYECTOINVERSION_Y_ENTIDAD = "/bpproyinv/obtener_todos_pddmetaproducto_relacionados_a_nivelatributo_de_nivel2_de_proyectoInversion_y_entidad/{idProyecto}/{codigoEntidad}";

    public static final String CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_PRODUCTO_ASOCIADOS_PROYECTO_INVERSION = "/bpproyinv/obtener_todos_bpproyinvproducto_por_idproyectoinversion/{id}";

    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION = "mensaje_obtener_todos_proyectos_inversion_poblacion_asociados_a_proyecto_inversion";
    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA = "mensaje_obtener_todos_proyectos_inversion_poblacion_asociados_a_proyecto_inversion_lista_vacia";
    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA = "mensaje_obtener_todos_proyectos_inversion_etnico_asociados_a_proyecto_inversion_lista_vacia";
    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION = "mensaje_obtener_todos_proyectos_inversion_etnico_asociados_a_proyecto_inversion";

    public static final String CORE_CONTROLLER_ADMINISTRACION_VALIDAR_Y_REGISTRAR_ENTIDAD = "/administracion/validaryregistrarEntidad/{codigo}";

    public static final String MENSAJE_OBTENER_TODOS_CORRECTAMENTE = "mensaje_obtener_todos_correctamente";

    public static final String MENSAJE_POAI_VALIDADO_NO_EDITAR_RECURSOS = "mensaje_poai_validado_no_editar_recursos";
    public static final String MENSAJE_OBTENER_TODOS_INCORRECTAMENTE = "mensaje_obtener_todos_incorrectamente";
    public static final String MENSAJE_VALIDACION_MP_SIN_ENTIDAD = "mensaje_validacion_mp_sin_entidad";
    public static final String MENSAJE_VALIDACION_MPENTIDAD_SIN_ANUALIZAR = "mensaje_mpentidad_sin_anualizar";
    public static final String MENSAJE_VALIDACION_MPENTIDAD_ANUALIZAR_SIN_MAGNITUD = "mensaje_mpentidad_anualizar_sin_magnitud";
    public static final String MENSAJE_VALIDACION_MPENTIDAD_SIN_POT = "mensaje_mpentidad_sin_pot";
    public static final String MENSAJE_VALIDACION_MR_SIN_NIVEL_PDD = "mensaje_mr_sin_nivel_pdd";
    public static final String MENSAJE_OBTENER_INDICADOR_MP_CORRECTAMENTE = "mensaje_obtener_indicador_mp_correctamente";
    public static final String MENSAJE_OBTENER_INDICADOR_MP_INCORRECTAMENTE = "mensaje_obtener_indicador_mp_incorrectamente";

    public static final String MENSAJE_VALIDAR_COPIA_VERSION_POAI_CORRECTAMENTE = "mensaje_validar_copia_version_poai_correctamente";
    public static final String MENSAJE_VALIDAR_COPIA_VERSION_POAI_INCORRECTAMENTE = "mensaje_validar_copia_version_poai_incorrectamente";
    public static final String MENSAJE_VALIDAR_COPIA_VERSION_POAI_INCORRECTAMENTE_CERO = "mensaje_validar_copia_version_poai_incorrectamente_cero";
    public static final String MENSAJE_VALIDAR_POAI_INCORRECTAMENTE = "mensaje_validar_poai_incorrectamente";
    public static final String MENSAJE_VALIDAR_POAI_CORRECTAMENTE = "mensaje_validar_poai_correctamente";

    public static final String MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS_CORRECTO = "mensaje_obtener_todos_bp_proyecto_inversion_de_acuerdo_a_gestion_de_proyectos_correcto";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS_INCORRECTO = "mensaje_obtener_todos_bp_proyecto_inversion_de_acuerdo_a_gestion_de_proyectos_incorrecto";

    public static final String MENSAJE_PROY_INV_SELECCIONADO_NO_ENCONTRADO = "mensaje_proy_inv_seleccionado_no_encontrado";
    public static final String MENSAJE_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION = "mensaje_modificar_correcto_responsable_bp_proy_inversion";
    public static final String MENSAJE_PROY_INV_CORREO_NO_VALIDO = "mensaje_proy_inv_correo_no_valido";
    /**
     * VALIDACIONES CAMPOS PARA MODIFICAR GERENTE DE PROYECTO
     */
    public static final String MENSAJE_VALIDACION_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION_NOMBRE_GERENTE = "mensaje_validacion_modificar_correcto_responsable_bp_proy_inversion_nombre_gerente";
    public static final String MENSAJE_VALIDACION_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION_CORREO = "mensaje_validacion_modificar_correcto_responsable_bp_proy_inversion_correo";
    public static final String MENSAJE_VALIDACION_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION_TELEFONO = "mensaje_validacion_modificar_correcto_responsable_bp_proy_inversion_telefono";
    public static final String MENSAJE_VALIDACION_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION_CARGO = "mensaje_validacion_modificar_correcto_responsable_bp_proy_inversion_cargo";
    public static final String MENSAJE_VALIDACION_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION_AREA = "mensaje_validacion_modificar_correcto_responsable_bp_proy_inversion_area";

    // Mensajes de validacion de bpProyInvComponente
    public static final String MENSAJE_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_LISTA_VACIA = "mensaje_obtener_todos_bp_proy_inv_componente_lista_vacia";
    public static final String MENSAJE_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_EXITOSO = "mensaje_obtener_todos_bp_proy_inv_componente_exitoso";
    // Mensajes validacion campos bpProyInvComponente
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_COMPONENTE_INV = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_componente_inv";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_TIPO = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_tipo";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_PLAZO_INICIAL = "mensaje_campo_obligatorio_bp_proy_inv_componente_plazo_inicial";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_CAPEX = "mensaje_campo_obligatorio_bp_proy_inv_componente_capex";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_OPEX = "mensaje_campo_obligatorio_bp_proy_inv_componente_opex";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_COMPONENTE = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_componente";

    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_PRODUCTO = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_producto";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_INSUMO = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_insumo";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_ACTIVIDAD = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_actividad";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_COMPONENTE_ID_PROYECTO_INVERSION = "mensaje_campo_obligatorio_bp_proy_inv_componente_id_proyecto_inversion";

    public static final String MENSAJE_PLAN_ACCION_CON_INCONSISTENCIAS = "mensaje_plan_accion_con_inconsistencias";
    public static final String MENSAJE_DESAGREGACION_NO_CORRESPONDE_RESERVAS = "mensaje_desagregacion_no_corresponde_reservas";
    public static final String MENSAJE_PLAN_ACCION_ABIERTO_CON_EXITO = "mensaje_plan_accion_abierto_con_exito";
    public static final String MENSAJE_PLAN_ACCION_CERRADO_CON_EXITO = "mensaje_plan_accion_cerrado_con_exito";
    public static final String MENSAJE_PLAN_ACCION_VALIDADO_CON_EXITO = "mensaje_plan_accion_validado_con_exito";
    public static final String MENSAJE_PLAN_ACCION_SOLICITAR_VALIDACION_SEGUIMIENTO_CON_EXITO = "mensaje_plan_accion_solicitar_validacion_seguimiento_con_exito";
    public static final String MENSAJE_PLAN_ACCION_DEBE_SOLICITAR_VALIDACION_SEGUIMIENTO = "mensaje_plan_accion_debe_solicitar_validacion_seguimiento";

    /**
     * Nombres de campos tabla BpProyInvTipo
     */
    public static final String BP_PROY_INV_TIPO_ID_TIPO = "BpProyInvTipo.idProyInversion.idProyInversion";

    /**
     * Nombres de campos tabla BpProyInvComponente
     */
    public static final String BP_PROY_INV_COMPONENTE_ID_COMPONENTE_INV = "BpProyInvComponente.idComponenteInv";
    public static final String BP_PROY_INV_COMPONENTE_PLAZO_INICIAL = "BpProyInvComponente.plazoInicial";
    public static final String BP_PROY_INV_COMPONENTE_CAPEX = "BpProyInvComponente.capex";
    public static final String BP_PROY_INV_COMPONENTE_OPEX = "BpProyInvComponente.opex";
    public static final String BP_PROY_INV_COMPONENTE_ID_COMPONENTE = "BpProyInvComponente.idComponente";
    public static final String BP_PROY_INV_COMPONENTE_ID_INSUMO = "BpProyInvComponente.idLsInsumo.idArgumento";
    public static final String BP_PROY_INV_COMPONENTE_ID_ACTIVIDAD = "BpProyInvComponente.idActividad.idActividad";
    public static final String BP_PROY_INV_COMPONENTE_ID_PROYECTO_INVERSION = "BpProyInvComponente.idProyInversion.idProyInversion";

    /**
     * Mensajes validacion BpProyInvTipo
     */
    public static final String MENSAJE_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_BP_PROY_INV_TIPO = "mensaje_obtener_todos_bp_proy_inv_componente_asociados_a_bp_proy_inv_tipo";

    /**
     * Mesajes validación PddMpEntidadAnualizar
     */
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_ANUALIZAR_ID_ENTIDAD = "mensaje_modificar_pdd_mp_entidad_anualizar_id_entidad";
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_ANUALIZAR_VIGENCIA = "mensaje_modificar_pdd_mp_entidad_anualizar_vigencia";
    public static final String MENSAJE_ELIMINAR_PDD_MP_ENTIDAD_ANUALIZAR_CORRECTO = "mensaje_eliminar_pdd_mp_entidad_anualizar_correcto";
    public static final String MENSAJE_ENTIDAD_ENCONTRADA = "mensaje_entidad_encontrada";

    /**
     * Mensajes y validaciones para AnualizarMP
     */
    public static final String MENSAJE_IP_ANUALIZAR_MP_NO_EXISTE_MP = "mensaje_ip_anualizar_mp_no_existe_mp";
    public static final String MENSAJE_IP_ANUALIZA_MP_INCONSISTENCIAS = "mensaje_ip_anualiza_mp_inconsistencias";
    public static final String MENSAJE_IP_ANUALIZAR_MP_REGISTRO_CORRECTO = "mensaje_ip_anualizar_mp_registro_correcto";
    public static final String MENSAJE_IP_ANUALIZAR_MP_MAGNITUD_INCORRECTA = "mensaje_ip_anualizar_mp_magnitud_incorrecta";
    public static final String MENSAJE_IP_ANUALIZA_MP_ENTIDAD_SIN_RECURSOS = "mensaje_ip_anualizar_mp_entidad_sin_recursos";

    /**
     * Mensajes y validaciones para AnualizarMPEntidad
     */
    public static final String MENSAJE_IP_ANUALIZA_MP_ENTIDAD_INCONSISTENCIAS = "mensaje_ip_anualiza_mp_entidad_inconsistencias";

    /**
     * Transacciones AFS
     */
    public static final String TRANSACCION_CREAR_AFS = "CREAR_AFS";
    public static final String TRANSACCION_ACTUALIZAR_AFS = "ACTUALIZAR_AFS";
    public static final String TRANSACCION_CONSULTAR_AFS = "CONSULTAR_AFS";
    public static final String TRANSACCION_ELIMINAR_AFS = "ELIMINAR_AFS";

    /**
     * Transacciones BP
     */
    public static final String TRANSACCION_CREAR_BP = "CREAR_BP";
    public static final String TRANSACCION_ACTUALIZAR_BP = "ACTUALIZAR_BP";
    public static final String TRANSACCION_CONSULTAR_BP = "CONSULTAR_BP";
    public static final String TRANSACCION_ELIMINAR_BP = "ELIMINAR_BP";

    /**
     * Transacciones IP
     */
    public static final String TRANSACCION_CREAR_IP = "CREAR_IP";
    public static final String TRANSACCION_ACTUALIZAR_IP = "ACTUALIZAR_IP";
    public static final String TRANSACCION_CONSULTAR_IP = "CONSULTAR_IP";
    public static final String TRANSACCION_ELIMINAR_IP = "ELIMINAR_IP";

    /**
     * Transacciones PA
     */
    public static final String TRANSACCION_CREAR_PA = "CREAR_PA";
    public static final String TRANSACCION_ACTUALIZAR_PA = "ACTUALIZAR_PA";
    public static final String TRANSACCION_CONSULTAR_PA = "CONSULTAR_PA";
    public static final String TRANSACCION_ELIMINAR_PA = "ELIMINAR_PA";

    /**
     * Eventos de seguridad
     */
    public static final String EVENTO_REGISTRAR_POT = "REGISTRAR_POT";
    public static final String EVENTO_REGISTRAR_POT_RAMA = "CREAR_RAMA_POT";
    public static final String EVENTO_REGISTRAR_POT_NIVEL = "REGISTRAR_NIVEL_POT";
    public static final String EVENTO_REGISTRAR_POT_INSTRUMENTO = "REGISTAR_INSTRUMENTO_POT";
    public static final String EVENTO_MODIFICAR_POT = "MODIFICAR_POT";
    public static final String EVENTO_MODIFICAR_POT_OBRA = "MODIFICAR_OBRA_PROYECTO_POT";
    public static final String EVENTO_MODIFICAR_POT_INSTRUMENTO = "MODIFICAR_POT_INSTRUMENTOS";
    public static final String EVENTO_MODIFICAR_POT_NIVEL = "MODIFICAR_NIVEL_POT";
    public static final String EVENTO_ELIMINAR_POT_NIVEL = "ELIMINAR_NIVEL_POT";
    public static final String EVENTO_ELIMINAR_POT_OBRA = "ELIMINAR_OBRA_PROYECTO_POT";
    public static final String EVENTO_ELIMINAR_POT_RAMA = "ELIMINAR_RAMA_POT";
    public static final String EVENTO_REGISTRAR_POT_OBRA_PROYECTO = "REGISTRAR_OBRA_PROYECTO_POT";
    public static final String EVENTO_MODIFICAR_FUNCIONARIOS = "MODIFICAR_FUNCIONARIOS";
    public static final String EVENTO_ASOCIAR_FUNCIONARIOS = "ASOCIAR_FUNCIONARIOS";
    public static final String EVENTO_ASIGNAR_COMPONENTES_GESTION = "ASIGNAR_COMPONENTES_GESTION";
    public static final String EVENTO_ASIGNAR_PROYECTOS_INVERSION = "ASIGNAR_PROYECTOS_INVERSION";
    public static final String EVENTO_CREAR_EQUIPAMIENTOS = "CREAR_EQUIPAMIENTOS";
    public static final String EVENTO_ACTUALIZAR_EQUIPAMIENTOS = "ACTUALIZAR_EQUIPAMIENTOS";
    public static final String EVENTO_AGREGAR_ESTRUCTURA_META = "AGREGAR_ESTRUCTURA_META";
    public static final String EVENTO_ACTUALIZAR_ESTRUCTURA_META = "ACTUALIZAR_ESTRUCTURA_META";
    public static final String EVENTO_CREAR_LINEA_INVERSION = "CREAR_LINEA_INVERSION";
    public static final String EVENTO_ACTUALIZAR_LINEA_INVERSION = "ACTUALIZAR_LINEA_INVERSION";
    public static final String EVENTO_AGREGAR_POT_INSTRUMENTO = "AGREGAR_POT_INSTRUMENTO";
    public static final String EVENTO_ACTUALIZAR_POT_INSTRUMENTO = "ACTUALIZAR_POT_INSTRUMENTO";
    public static final String EVENTO_AGREGAR_TERRITORIALIZACION = "AGREGAR_TERRITORIALIZACION";
    public static final String EVENTO_ACTUALIZAR_TERRITORIALIZACION = "ACTUALIZAR_TERRITORIALIZACION";
    public static final String EVENTO_ADMIN_CONTENIDO_LS = "ADMIN_CONTENIDO_LS";
    public static final String EVENTO_CONSULTAR_EDITAR_CONSECUTIVOS = "CONSULTAR_EDITAR_CONSECUTIVOS";
    public static final String EVENTO_CONSULTAR_EDITAR_PARAMETROS = "CONSULTAR_EDITAR_PARAMETROS";
    public static final String EVENTO_AGREGAR_INFO_PRESUPUESTAL = "AGREGAR_INFO_PRESUPUESTAL";
    public static final String EVENTO_ACTUALIZAR_INFO_PRESUPUESTAL = "ACTUALIZAR_INFO_PRESUPUESTAL";
    public static final String EVENTO_ELIMINAR_INFO_PRESUPUESTAL = "ELIMINAR_INFO_PRESUPUESTAL";
    public static final String EVENTO_RGISTRAR_TECHO_HACIENDA = "RGISTRAR_TECHO_HACIENDA";
    public static final String EVENTO_ELIMINAR_TECHO_HACIENDA = "ELIMINAR_TECHO_HACIENDA";
    public static final String EVENTO_ACTUALIZAR_TECHO_HACIENDA = "ACTUALIZAR_TECHO_HACIENDA";
    public static final String EVENTO_REGISTRAR_AJUSTES_CONCEJO = "REGISTRAR_AJUSTES_CONCEJO";
    public static final String EVENTO_ACTUALIZAR_AJUSTES_CONCEJO = "ACTUALIZAR_AJUSTES_CONCEJO";
    public static final String EVENTO_REGISTRAR_ENTIDAD_Y_ANUZALIZACION_AL_PPI = "REGISTRAR_ENTIDAD_ANUA_PPI";
    public static final String EVENTO_ACTUALIZAR_ENTIDAD_Y_ANUZALIZACION_AL_PPI = "ACTUALIZAR_ENTI_ANUA_PPI";
    public static final String EVENTO_ELIMINAR_ENTIDAD_Y_ANUZALIZACION_AL_PPI = "ELIMINAR_ENTI_ANUA_PPI";
    public static final String EVENTO_REGISTRAR_PDD_TEMA_TRANSVERSAL = "REGISTRAR_PDD_TEMA_TRANSVERSAL";
    public static final String EVENTO_ACTUALIZAR_PDD_TEMA_TRANSVERSAL = "ACTUALIZAR_PDD_TEMA_TRANSVE";
    public static final String EVENTO_ELIMINAR_PDD_TEMA_TRANSVERSAL = "ELIMINAR_PDD_TEMA_TRANSV";
    public static final String EVENTO_REGISTRAR_PDD_SUBTEMA_TRANSVERSAL = "REGISTRAR_PDD_SUBTEMA_TRANS";
    public static final String EVENTO_ACTUALIZAR_PDD_SUBTEMA_TRANSVERSAL = "ACTUALIZAR_PDD_SUBTEMA_TRAN";
    public static final String EVENTO_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL = "ELIMINAR_PDD_SUBTEMA_TRAN";
    public static final String EVENTO_REGISTRAR_PDD_SUBTEMA_ENTIDAD = "REGISTRAR_PDD_SUBTEMA_ENTI";
    public static final String EVENTO_ACTUALIZAR_PDD_SUBTEMA_ENTIDAD = "ACTUALIZAR_PDD_SUBTEMA_ENTI";
    public static final String EVENTO_ELIMINAR_PDD_SUBTEMA_ENTIDAD = "ELIMINAR_PDD_SUBTEMA_ENTI";
    public static final String EVENTO_REGISTRAR_HISTORICO = "REGISTRAR_HISTORICO";
    public static final String EVENTO_ACTUALIZAR_BLOQUEO_CARGA_PDD = "ACTUALIZAR_BLOQUEO_CARGA_PDD";
    public static final String EVENTO_REGISTRAR_COMP_ESTRATEGICO = "REGISTRAR_COMP_ESTRATEGICO";
    public static final String EVENTO_ACTUALIZAR_COMP_ESTRATEGICO = "ACTUALIZAR_COMP_ESTRATEGICO";
    public static final String EVENTO_ACTUALIZAR_COMPET_ASOCIADA = "ACTUALIZAR_COMPET_ASOCIADA";
    public static final String EVENTO_ACTUALIZAR_COMP_ESPECIFICO = "ACTUALIZAR_COMP_ESPECIFICO";
    public static final String EVENTO_CREAR_COMPROMISO_ESPECIFICO = "CREAR_COMPROMISO_ESPECIFICO";
    public static final String EVENTO_REGISTRAR_COMPETENCIA_ASOCIADA = "REGISTRAR_COMPETENCIA_ASOCIADA";
    public static final String EVENTO_REGISTRAR_PDD = "REGISTRAR_PDD";
    public static final String EVENTO_MODIFICAR_PDD = "MODIFICAR_PDD";
    public static final String EVENTO_INICIAR_SESION = "INICIAR_SESION";
    public static final String EVENTO_CIERRES_PROCESO_ARMONIZACION = "CIERRES_PROCESO_ARMONIZACION";
    public static final String EVENTO_REGISTRAR_PDD_NIVEL = "REGISTRAR_PDD_NIVEL";
    public static final String EVENTO_ACTUALIZAR_PDD_NIVEL = "ACTUALIZAR_PDD_NIVEL";
    public static final String EVENTO_REGISTRAR_PDD_NIVEL_ATRIBUTO = "REGISTRAR_PDD_NIVEL_ATRIBUTO";
    public static final String EVENTO_ELIMINAR_META_RESULTADO = "ELIMINAR_META_RESULTADO";
    public static final String EVENTO_REGISTRAR_PDL = "REGISTRAR_PDL";
    public static final String EVENTO_ACTUALIZAR_PDL = "ACTUALIZAR_PDL";
    public static final String EVENTO_REGISTRAR_INDICADOR_MR = "REGISTRA_INDICADOR_MR";
    public static final String EVENTO_ELIMINAR_INDICADOR_MR = "ELIMINAR_INDICADOR_MR";
    public static final String EVENTO_ELIMINAR_META_PRODUCTO = "ELIMINAR_META_PRODUCTO";
    public static final String EVENTO_ELIMINAR_META_PRODUCTO_ANUAL = "ELIMINAR_META_PRODUCTO_ANUAL";
    public static final String EVENTO_ACTUALIZAR_META_PRODUCTO = "ACTUALIZAR_META_PRODUCTO";
    public static final String EVENTO_REGISTRAR_META_PRODUCTO_PDD = "REGISTRAR_META_PRODUCTO_PDD";
    public static final String EVENTO_REGISTRAR_META_PRODUCTO_INDICADOR = "REGISTRAR_INDICADOR_METAS";
    public static final String EVENTO_ELIMINAR_META_PRODUCTO_INDICADOR = "ELIMINAR_MP_INDICADOR";
    public static final String EVENTO_MODIFICAR_PDD_NIVEL_ATRIBUTO = "MODIFICAR_PDD_NIVEL_ATRIBUTO";
    public static final String EVENTO_ELIMINAR_PDD_NIVEL_ATRIBUTO = "ELIMINAR_PDD_NIVEL_ATRIBUTO";
    public static final String EVENTO_REGISTRAR_PDL_NIVEL_ATRIBUTO = "REGISTRAR_PDL_NIVEL_ATRIBUTO";
    public static final String EVENTO_REGISTRAR_PDL_NIVEL = "REGISTRAR_PDL_NIVEL";
    public static final String EVENTO_ACTUALIZAR_PDL_NIVEL_ATRIBUTO = "ACTUALIZAR_PDL_NIVEL_ATRIBUTO";
    public static final String EVENTO_ELIMINAR_PDD_RANGO_PONDERACION = "ELIMINAR_PDD_RANGO_PONDERACION";
    public static final String EVENTO_REGISTRAR_PDD_RANGO_PONDERACION = "CREAR_PDD_RANGO_PONDERACION";
    public static final String EVENTO_ACTUALIZAR_PDD_RANGO_PONDERACION = "MODIFICAR_PDD_RANGO_PONDE";
    public static final String EVENTO_REGISTRAR_META_RESUTADO_A_PDL = "REGISTRAR_META_RESUTADO_A_PDL";
    public static final String EVENTO_ACTUALIZAR_META_RESUTADO_A_PDL = "ACTUALIZAR_MR_A_PDL";
    public static final String EVENTO_ELIMINAR_META_RESUTADO_A_PDL = "ELIMINAR_META_RESUTADO_A_PDL";
    public static final String EVENTO_ACTUALIZAR_META = "ACTUALIZAR_META";
    public static final String EVENTO_ACTUALIZAR_PRB_VALORACION = "ACTUALIZAR_PRB_VALORACION";
    public static final String EVENTO_ACTUALIZAR_OBRA_CONCRETA = "ACTUALIZAR_OBRA_CONCRETA";
    public static final String EVENTO_ACTUALIZAR_PRB_POBLACION = "ACTUALIZAR_PRB_POBLACION";
    public static final String EVENTO_ACTUALIZAR_PRB_INDICADOR = "ACTUALIZAR_PRB_INDICADOR";
    public static final String EVENTO_ACTUALIZAR_META_RESULTADO = "ACTUALIZAR_META_RESULTADO";
    public static final String EVENTO_ELIMINAR_COMP_ESPECIFICO = "ELIMINAR_COMP_ESPECIFICO";
    public static final String EVENTO_CREAR_COMPROMISO = "CREAR_COMPROMISO";
    public static final String EVENTO_ACTUALIZAR_COMPROMISO = "ACTUALIZAR_COMPROMISO";
    public static final String EVENTO_CREAR_META = "CREAR_META";
    public static final String EVENTO_CREAR_OBRA_CONCRETA = "CREAR_OBRA_CONCRETA";
    public static final String EVENTO_ELIMINAR_OBRA_CONCRETA = "ELIMINAR_OBRA_CONCRETA";
    public static final String EVENTO_ELIMINAR_META = "ELIMINAR_META";
    public static final String EVENTO_CREAR_PRB_VALORACION = "CREAR_PRB_VALORACION";
    public static final String EVENTO_ELIMINAR_PRB_VALORACION = "ELIMINAR_PRB_VALORACION";
    public static final String EVENTO_ELIMINAR_PRB_POBLACION = "ELIMINAR_PRB_POBLACION";
    public static final String EVENTO_ELIMINAR_PRB_INDICADOR = "ELIMINAR_PRB_INDICADOR";
    public static final String EVENTO_ELIMINAR_MP_ENTIDAD = "ELIMINAR_MP_ENTIDAD";
    public static final String EVENTO_ELIMINAR_MP_ENTIDAD_POT = "ELIMINAR_MP_ENTIDAD_POT";
    public static final String EVENTO_ELIMINAR_MP_ENTIDAD_ANUALIZAR = "ELIMINAR_MP_ENTIDAD_ANUALIZAR";
    public static final String EVENTO_CREAR_PROBLEMATICA = "CREAR_PROBLEMATICA";
    public static final String EVENTO_CREAR_PRB_POBLACION = "CREAR_PRB_POBLACION";
    public static final String EVENTO_CREAR_PRB_INDICADOR = "CREAR_PRB_INDICADOR";
    public static final String EVENTO_CREAR_META_RESULTADO = "CREAR_META_RESULTADO";
    public static final String EVENTO_CREAR_IND_Y_PRB_IND = "CREAR_INDICADOR_Y_PRB_IND";
    public static final String EVENTO_CREAR_META_PRODUCTO_Y_ANUAL = "CREAR_META_PRODUCTO_Y_ANUAL";
    public static final String EVENTO_CREAR_MP_ENTIDAD = "CREAR_MP_ENTIDAD";
    public static final String EVENTO_CREAR_MP_ENTIDAD_ANUALIZAR = "CREAR_MP_ENTIDAD_ANUALIZAR";
    public static final String EVENTO_CREAR_MP_ENTIDAD_POT = "CREAR_MP_ENTIDAD_POT";
    public static final String EVENTO_ACTUALIZAR_PDD_INDICADOR = "ACTUALIZAR_PDD_INDICADOR";
    public static final String EVENTO_ACTUALIZAR_PDD_PROBLEMATICA = "ACTUALIZAR_PDD_PROBLEMATICA";
    public static final String EVENTO_ACTUALIZAR_MP_ENTIDAD = "ACTUALIZAR_MP_ENTIDAD";
    public static final String EVENTO_ACTUALIZAR_MP_ENTIDAD_ANUAL = "ACTUALIZAR_MP_ENTIDAD_ANUAL";
    public static final String EVENTO_ACTUALIZAR_MP_ENTIDAD_POT = "ACTUALIZAR_MP_ENTIDAD_POT";
    public static final String EVENTO_REGISTRAR_POLITICA_PUBLICA = "REGISTRAR_POLITICA_PUBLICA";
    public static final String EVENTO_PA_ACT_UBI_POL = "ELIMINAR_PA_ACT_UBI_POL";
    public static final String EVENTO_ACTUALIZAR_PLAN_APERTURA = "ACTUALIZAR_PLAN_APERTURA";

    public static final String EVENTO_CREAR_INICIATIVA_CIUDADANA = "CREAR_INICIATIVA_CIUDADANA";
    public static final String EVENTO_ELIMINAR_INICIATIVA_CIUDADANA = "ELIMINAR_INICIATIVA_CIUDADANA";
    public static final String EVENTO_MODIFICAR_INICIATIVA_CIUDADANA = "MODIFICAR_INICIATIVA_CIUDADANA";

    public static final String EVENTO_ELIMINAR_PROY_INV_APORTE = "ELIMINAR_PROY_INV_APORTE";
    public static final String EVENTO_ELIMINAR_PROYECTO_INVERSION = "ELIMINAR_PROYECTO_INVERSION";
    public static final String EVENTO_ELIMINAR_PROY_INV_FINAN_ID = "ELIMINAR_PROY_INV_FINAN_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_POLITICA = "ELIMINAR_PROY_INV_POLITICA";
    public static final String EVENTO_ELIMINAR_PROY_INV_LINEA = "ELIMINAR_PROY_INV_LINEA";
    public static final String EVENTO_ELIMINAR_PROY_INV_PMR = "ELIMINAR_PROY_INV_PMR";
    public static final String EVENTO_ELIMINAR_PROY_INV_POB = "ELIMINAR_PROY_INV_POB";
    public static final String EVENTO_ELIMINAR_PROY_INV_OBRAPOT = "ELIMINAR_PROY_INV_OBRAPOT";
    public static final String EVENTO_ELIMINAR_PROY_INV_ETNICO = "ELIMINAR_PROY_INV_ETNICO";
    public static final String EVENTO_ELIMINAR_PROY_INV_ACT_X_ID = "ELIMINAR_PROY_INV_ACT_X_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_COMP_X_ID = "ELIMINAR_PROY_INV_COMP_X_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_POST_X_ID = "ELIMINAR_PROY_INV_POST_X_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_FUT_X_ID = "ELIMINAR_PROY_INV_FUT_X_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_FILE_EST_X_ID = "ELIMINAR_PROY_INV_FIL_EST_X_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_FILE_RES_X_ID = "ELIMINAR_PROY_INV_FIL_RES_X_ID";
    public static final String EVENTO_ELIMINAR_PROY_INV_APO_X_PROYID = "ELIMINAR_PROY_INV_APO_X_PROYID";
    public static final String EVENTO_ELIMINAR_TODAS_PROY_INV_INI = "ELIMINAR_TODAS_PROY_INV_INI";
    public static final String EVENTO_ELIMINAR_PINV_FFORM_X_PROYID = "ELIMINAR_PINV_FFORM_X_PROYID";
    public static final String EVENTO_ELIMINAR_TODOS_PINV_OPOT_X_PRID = "ELIMINAR_TOD_PINV_OPOT_X_PRID";
    public static final String EVENTO_ELIMINAR_TODOS_PINV_PMR_X_PRID = "ELIMINAR_TOD_PINV_PMR_X_PRID";
    public static final String EVENTO_ELIMINAR_PINV_FILE_ARBOL_X_ID = "ELIMINAR_PINV_FILE_ARBOL_X_ID";
    public static final String EVENTO_ELIMINAR_PINV_ESPEC_X_ID = "ELIMINAR_PINV_ESPEC_X_ID";
    public static final String EVENTO_ELIMINAR_PINV_META_PLAN_X_ID = "ELIMINAR_PINV_META_PLAN_X_ID";
    public static final String EVENTO_ELIMINAR_PINV_PROD_X_ID = "ELIMINAR_PINV_PROD_X_ID";

    public static final String EVENTO_BLOQUEAR_PINV_X_ENTIDAD = "BLOQUEAR_PINV_X_ENTIDAD";
    public static final String EVENTO_DESBLOQUEAR_PINV_X_ENTIDAD = "DESBLOQUEAR_PINV_X_ENTIDAD";
    public static final String EVENTO_MODIFICAR_APORTE_CIUDADANO = "MODIFICAR_APORTE_CIUDADANO";
    public static final String EVENTO_MODIFICAR_PINV_CAMPO_POAI = "MODIFICAR_PINV_CAMPO_POAI";
    public static final String EVENTO_MODIFICAR_PINV = "MODIFICAR_PINV";
    public static final String EVENTO_MODIFICAR_REG_REL_CON_PINV = "MODIFICAR_REG_REL_CON_PINV";
    public static final String EVENTO_MODIFICAR_PINV_POBLACION = "MODIFICAR_PINV_POBLACION";
    public static final String EVENTO_MODIFICAR_PINV_ETNICO = "MODIFICAR_PINV_ETNICO";
    public static final String EVENTO_MODIFICAR_FUENTE_FINANCIACION = "MODIFICAR_FUENTE_FINANCIACION";
    public static final String EVENTO_MODIFICAR_PINV_POLITICA = "MODIFICAR_PINV_POLITICA";
    public static final String EVENTO_MODIFICAR_PINV_LINEA = "MODIFICAR_PINV_LINEA";
    public static final String EVENTO_MODIFICAR_RESPONSABLE_PINV = "MODIFICAR_RESPONSABLE_PINV";
    public static final String EVENTO_MODIFICAR_PINV_PMR = "MODIFICAR_PINV_PMR";
    public static final String EVENTO_MODIFICAR_PINV_OBRA_POT = "MODIFICAR_PINV_OBRA_POT";
    public static final String EVENTO_MODIFICAR_PINV_ACTIVIDAD = "MODIFICAR_PINV_ACTIVIDAD";
    public static final String EVENTO_MODIFICAR_ENFOQUE_GEN_PINV = "MODIFICAR_ENFOQUE_GEN_PINV";
    public static final String EVENTO_MODIFICAR_VIG_FUTURAS_PINV = "MODIFICAR_VIG_FUTURAS_PINV";
    public static final String EVENTO_MODIFICAR_PINV_COMPONENTE = "MODIFICAR_PINV_COMPONENTE";
    public static final String EVENTO_MODIFICAR_PINV_POSTERIOR = "MODIFICAR_PINV_POSTERIOR";
    public static final String EVENTO_MODIFICAR_PINV_FUTURA = "MODIFICAR_PINV_FUTURA";
    public static final String EVENTO_MODIFICAR_PINV_ESPECIFICO = "MODIFICAR_PINV_ESPECIFICO";
    public static final String EVENTO_MODIFICAR_PINV_VIABILIDAD = "MODIFICAR_PINV_VIABILIDAD";
    public static final String EVENTO_MODIFICAR_PINV_FILE_RESP = "MODIFICAR_PINV_FILE_RESP";
    public static final String EVENTO_MODIFICAR_PINV_PRODUCTO = "MODIFICAR_PINV_PRODUCTO";
    public static final String EVENTO_MODIFICAR_PINV_META_PLAN = "MODIFICAR_PINV_META_PLAN";
    public static final String EVENTO_APROBAR_VERSION_PINV = "APROBAR_VERSION_PINV";

    public static final String EVENTO_CREAR_PINV_IDENTIFICA_PROY = "CREAR_PINV_IDENTIFICA_PROY";
    public static final String EVENTO_CREAR_PINV_APORTE = "CREAR_PINV_APORTE";
    public static final String EVENTO_CREAR_APORTE_CIUDADANO = "CREAR_APORTE_CIUDADANO";
    public static final String EVENTO_CREAR_PINV_INICIATIVA = "CREAR_PINV_INICIATIVA";
    public static final String EVENTO_CREAR_PINV_LOCALIZA = "CREAR_PINV_LOCALIZA";
    public static final String EVENTO_CREAR_PINV_ESPECIF = "CREAR_PINV_ESPECIF";
    public static final String EVENTO_CREAR_PINV_META_PLAN = "CREAR_PINV_META_PLAN";
    public static final String EVENTO_CREAR_PINV_PRODUCTO = "CREAR_PINV_PRODUCTO";
    public static final String EVENTO_CREAR_PINV_ACTIVIDAD = "CREAR_PINV_ACTIVIDAD";
    public static final String EVENTO_CREAR_PINV_FINANCIA = "CREAR_PINV_FINANCIA";
    public static final String EVENTO_CREAR_POB_ASOCIADA_PINV = "CREAR_POB_ASOCIADA_PINV";
    public static final String EVENTO_CREAR_PINV_ETNICO = "CREAR_PINV_ETNICO";
    public static final String EVENTO_CREAR_PINV_POLITICA = "CREAR_PINV_POLITICA";
    public static final String EVENTO_CREAR_PINV_LINEA = "CREAR_PINV_LINEA";
    public static final String EVENTO_CREAR_PINV_FILE_ARBOL = "CREAR_PINV_FILE_ARBOL";
    public static final String EVENTO_CREAR_PINV_PMR = "CREAR_PINV_PMR";
    public static final String EVENTO_CREAR_PINV_OBRA_POT = "CREAR_PINV_OBRA_POT";
    public static final String EVENTO_CREAR_PINV_COMPONENTE = "CREAR_PINV_COMPONENTE";
    public static final String EVENTO_CREAR_PINV_POSTERIOR = "CREAR_PINV_POSTERIOR";
    public static final String EVENTO_CREAR_PINV_FUTURA = "CREAR_PINV_FUTURA";
    public static final String EVENTO_CREAR_PINV_FILE_FORMULA = "CREAR_PINV_FILE_FORMULA";
    public static final String EVENTO_CREAR_PINV_FILE_ESTUDIO = "CREAR_PINV_FILE_ESTUDIO";
    public static final String EVENTO_MODIFICAR_PINV_FILE_ESTUDIO = "MODIF_PINV_FILE_ESTUDIO";
    public static final String EVENTO_CREAR_PINV_VIABILIDAD = "CREAR_PINV_VIABILIDAD";
    public static final String EVENTO_CREAR_PINV_FILE_RESP = "CREAR_PINV_FILE_RESP";
    public static final String EVENTO_CREAR_AGREGAR_OBS_PINV = "CREAR_AGREGAR_OBS_PINV";
    public static final String EVENTO_CREAR_PINV_PREGUNTA_VIA = "CREAR_PINV_PREGUNTA_VIA";
    public static final String EVENTO_CREAR_PINV_CAPITULO10 = "CREAR_PINV_CAPITULO10";
    public static final String EVENTO_SOL_AJUSTE_PINV_CAPITULO11 = "SOL_AJUSTE_PINV_CAPITULO11";
    public static final String EVENTO_SOL_AJUSTE_PINV_CAPITULO9 = "SOL_AJUSTE_PINV_CAPITULO9";

    /* Eventos PA */
    public static final String EVENTO_PA_MODI_ESTADO_PLAN_VALI = "PA_MODI_ESTADO_PLAN_VALI";
    public static final String EVENTO_PA_CREAR_AFS_PLANIFICACION = "PA_CREAR_AFS_PLANIFICACION";
    public static final String EVENTO_PA_CREAR_PLAN_APERTURA = "PA_CREAR_PLAN_APERTURA";
    public static final String EVENTO_PA_CREAR_AFS_PLAN_VALIDACION = "PA_CREAR_AFS_PLAN_VALIDACION";
    public static final String EVENTO_PA_MODI_AFS_PLANIFICACION = "PA_MODI_AFS_PLANIFICACION";
    public static final String EVENTO_PA_CREAR_CRONOGRAMA_TAREA = "PA_CREAR_CRONOGRAMA_TAREA";
    public static final String EVENTO_PA_ACTUALIZAR_CRONOGRAMA_TAREA = "PA_ACTUALIZAR_CRONOGRAMA_TAREA";

    public static final String EVENTO_PA_ELIM_ACTIVIDAD_ASOCIADA = "PA_ELIM_ACTIVIDAD_ASOCIADA";
    public static final String EVENTO_PA_ELIM_UBICACION_ASOCIADA = "PA_ELIM_UBICACION_ASOCIADA";
    public static final String EVENTO_PA_ELIM_ACT_UBI_DESAGREGADA = "PA_ELIM_ACT_UBI_DESAGREGADA";
    public static final String EVENTO_PA_ELIM_CRONO_TAREA = "PA_ELIM_CRONO_TAREA";
    public static final String EVENTO_PA_ELIM_GRUPO_ETARIO_UBI = "PA_ELIM_GRUPO_ETARIO_UBI";
    public static final String EVENTO_PA_ELIM_ACT_UBI_TRANSV = "PA_ELIM_ACT_UBI_TRANSV";
    public static final String EVENTO_PA_ELIM_ACT_UBI_EQUIPAMENTO = "PA_ELIM_ACT_UBI_EQUIPAMENTO";
    public static final String EVENTO_PA_ELIM_ACT_UBI_POLITICA = "PA_ELIM_ACT_UBI_POLITICA";
    public static final String EVENTO_PA_ELIM_IND_ANUA_X_IDPAIND = "PA_ELIM_IND_ANUA_X_IDPAIND";
    public static final String EVENTO_PA_ELIM_ACT_UBI_ETARIO = "PA_ELIM_ACT_UBI_ETARIO";
    public static final String EVENTO_PA_ELIM_ACT_UBI_POT_OBRA_INST = "PA_ELIM_ACT_UBI_POT_OBRA_INST";
    public static final String EVENTO_PA_ELIM_ACT_UBI_POT_OBRA_REPO = "PA_ELIM_ACT_UBI_POT_OBRA_REPO";
    public static final String EVENTO_PA_ELIM_ACT_UBI_ETARIO_ANUAL = "PA_ELIM_ACT_UBI_ETARIO_ANUAL";
    public static final String EVENTO_PA_ELIM_GSCSPOBLACION = "PA_ELIM_GSCSPOBLACION";
    public static final String EVENTO_PA_MODI_VERSION_PINV_ASOCIADO = "PA_MODI_VERSION_PINV_ASOCIADO";
    public static final String EVENTO_PA_MODI_ACT_UBI_ETAGR_Y_ANUMAG = "PA_MODI_ACT_UBI_ETAGR_Y_ANUMAG";
    public static final String EVENTO_PA_MODI_GRUPO_ETARIO_ANUA = "PA_MODI_GRUPO_ETARIO_ANUA";
    public static final String EVENTO_PA_MODI_ESTADO_UN_PLAN_DESA = "PA_MODI_ESTADO_UN_PLAN_DESA";
    public static final String EVENTO_PA_MODI_INDICADOR = "PA_MODI_INDICADOR";
    public static final String EVENTO_PA_MODI_ACT_UBI_ETARIO_ANUAL = "PA_MODI_ACT_UBI_ETARIO_ANUAL";
    public static final String EVENTO_PA_MODI_ACT_UBI_ETARIO_GRUPO = "PA_MODI_ACT_UBI_ETARIO_GRUPO";
    public static final String EVENTO_PA_CREAR_ACTIVIDAD_ASOCIADA = "PA_CREAR_ACTIVIDAD_ASOCIADA";
    public static final String EVENTO_PA_MODIFICAR_ACTIVIDAD_ASOCIADA = "PA_MODIFICAR_ACTIVIDAD";
    public static final String EVENTO_PA_CREAR_GRUPO_ETARIO_UBICA = "PA_CREAR_GRUPO_ETARIO_UBICA";
    public static final String EVENTO_PA_MODIFICAR_GRUPO_ETARIO_UBICA = "PA_MODIFI_PA_ACT_UBI_ETARIO";
    public static final String EVENTO_PA_CREAR_COPIAR_UBICA_INVE = "PA_CREAR_COPIAR_UBICA_INVE";
    public static final String EVENTO_PA_CREAR_GRUPO_ETARIO_ANUAL = "PA_CREAR_GRUPO_ETARIO_ANUAL";
    public static final String EVENTO_PA_CREAR_ACT_UBI_ETAGR_Y_ANUMA = "PA_CREAR_ACT_UBI_ETAGR_Y_ANUMA";
    public static final String EVENTO_PA_MODI_PINV_ASOCIADO = "PA_MODI_PINV_ASOCIADO";
    public static final String EVENTO_PA_CREAR_TODOS_ACT_UBI_EQUIP = "PA_CREAR_TODOS_ACT_UBI_EQUIP";
    public static final String EVENTO_PA_CREAR_TODOS_ACT_UBI_POLI = "PA_CREAR_TODOS_ACT_UBI_POLI";
    public static final String EVENTO_PA_CREAR_TODOS_ACT_UBI_TRANSV = "PA_CREAR_TODOS_ACT_UBI_TRANSV";
    public static final String EVENTO_PA_CREAR_TEMA_TRANS_UBICA = "PA_CREAR_TEMA_TRANS_UBICA";
    public static final String EVENTO_PA_CREAR_INSTR_ASO_PROY_POT = "PA_CREAR_INSTR_ASO_PROY_POT";
    public static final String EVENTO_PA_CREAR_ACT_UBI_EQUIPAM = "PA_CREAR_ACT_UBI_EQUIPAM";
    public static final String EVENTO_PA_CREAR_ACT_UBI_POT_OBRA = "PA_CREAR_ACT_UBI_POT_OBRA";
    public static final String EVENTO_PA_MODI_ACT_UBI_POLITICA = "PA_MODI_ACT_UBI_POLITICA";
    public static final String EVENTO_PA_CREAR_INDICADOR_ANUALIZA = "PA_CREAR_INDICADOR_ANUALIZA";
    public static final String EVENTO_PA_CREAR_INDICADOR = "PA_CREAR_INDICADOR";
    public static final String EVENTO_PA_CREAR_ACT_UBI_ETARIO_ANUAL = "PA_CREAR_ACT_UBI_ETARIO_ANUAL";
    public static final String EVENTO_PA_MODI_DESAGR_MAG_Y_RECU = "PA_MODI_DESAGR_MAG_Y_RECU";
    public static final String EVENTO_PA_CREAR_COPIAR_ASOCIA_X_UBICA = "PA_CREAR_COPIAR_ASOCIA_X_UBICA";
    public static final String EVENTO_PA_CREAR_ACT_UBI_ETARIO_GRUPO = "PA_CREAR_ACT_UBI_ETARIO_GRUPO";
    public static final String EVENTO_PA_CREAR_CRONOGRAMA_PROGRAMA = "PA_CREAR_CRONOGRAMA_PROGRAMA";
    public static final String EVENTO_PA_MODIFICAR_CRONOGRAMA_PROGRAMA = "PA_MODIFI_CRONOGRAMA_PROGRAMA";
    public static final String EVENTO_PA_MODIFICAR_DESAGREGACION = "PA_MODIFICAR_DESAGREGACION";
    public static final String EVENTO_PA_CREAR_DESAGREGACION = "PA_CREAR_DESAGREGACION";
    public static final String EVENTO_PA_CREAR_PA_REPROGRAMACION_DESAGREGACION = "PA_CREAR_PA_REP_DESAGREGACION";
    public static final String EVENTO_PA_ELIM_TEMAS_TRANSVERSALES = "PA_ELIM_TEMAS_TRANSVERSALES";
    public static final String EVENTO_PA_MODIFICAR_PA_ACT_UBICACION = "PA_MODIFICAR_PA_ACT_UBICACION";
    public static final String EVENTO_PA_ELIM_AFS_CUOTA_GLOBAL = "PA_ELIM_AFS_CUOTA_GLOBAL";
    public static final String EVENTO_PA_CREAR_AFS_CUOTA_GLOBAL = "PA_CREAR_AFS_CUOTA_GLOBAL";
    public static final String EVENTO_PA_MODI_AFS_CUOTA_GLOBAL = "PA_MODI_AFS_CUOTA_GLOBAL";
    public static final String EVENTO_PA_CREAR_PA_CRP = "PA_CREAR_PA_CRP";
    public static final String EVENTO_PA_CREAR_PA_CRP_ACTIVIDAD_SEG = "PA_CREAR_PA_CRP_ACTIVIDAD_SEG";
    public static final String EVENTO_PA_ELIM_UBI_DE_ACTIVIDAD = "PA_ELIM_UBI_DE_ACTIVIDAD";
    public static final String EVENTO_PA_CREAR_UBI_DE_ACTIVIDAD = "PA_CREAR_UBI_DE_ACTIVIDAD";
    public static final String EVENTO_PA_CREAR_PA_AFS_POAI = "PA_CREAR_PA_AFS_POAI";
    public static final String EVENTO_PA_MODIFICAR_PA_AFS_POAI = "PA_MODIFICAR_PA_AFS_POAI";
    public static final String EVENTO_PA_CREAR_ACT_UBI_SEG_POB = "PA_CREAR_PA_ACT_UBI_SEG_POB";
    public static final String EVENTO_PA_MODIFICAR_ACT_UBI_SEG_POB = "PA_MODIFICAR_PA_ACTUBI_SEG_POB";
    public static final String EVENTO_PA_CREAR_IND_SEGUIMIENTO = "PA_CREAR_IND_SEGUIMIENTO";
    public static final String EVENTO_PA_MODIFICAR_IND_SEGUIMIENTO = "PA_MODIFICAR_IND_SEGUI";
    public static final String EVENTO_PA_CREAR_PA_TAREA_SEG = "PA_CREAR_PA_TAREA_SEG";

    public static final String EVENTO_PA_CREAR_AFS_POAI = "PA_CREAR_AFS_POAI";
    public static final String EVENTO_PA_MODIFICAR_AFS_POAI = "PA_MODIFI_AFS_POAI";
    public static final String EVENTO_PA_ELIMINAR_AFS_POAI = "PA_ELIMINAR_AFS_POAI";

    public static final String EVENTO_PA_MODIFICAR_PA_CRP_ACTIVIDAD_SEG = "PA_MODIFI_PA_CRP_ACTIVIDAD_SEG";

    public static final String EVENTO_PA_CREAR_INCONSISTENCIA = "PA_CREAR_INCONSISTENCIA";
    public static final String EVENTO_PA_ACTUA_INCONSISTENCIA = "PA_ACTUA_INCONSISTENCIA";
    public static final String EVENTO_PA_ELIMI_INCONSISTENCIA = "PA_ELIMI_INCONSISTENCIA";

    public static final String EVENTO_PA_CREAR_PA_ACT_UBI_SEG_MAG = "PA_CREAR_PA_ACT_UBI_SEG_MAG";
    public static final String EVENT_PA_MODIFICAR_PA_ACT_UBI_SEG_MAG = "PA_MODI_PA_ACT_UBI_SEG_MAG";
    public static final String EVENT_PA_ELIMINAR_PA_ACT_UBI_SEG_MAG = "PA_ELIM_PA_ACT_UBI_SEG_MAG";

    public static final String EVENTO_PA_CREAR_PA_ACT_UBI_SEG_MAG_VIG = "PA_CRE_PA_ACT_UBI_SEG_MAG_VIG";
    public static final String EVENT_PA_MODIFICAR_PA_ACT_UBI_SEG_MAG_VIG = "PA_MODI_PA_ACT_UBI_SEG_MAG_VIG";
    public static final String EVENT_PA_ELIMINAR_PA_ACT_UBI_SEG_MAG_VIG = "PA_ELIM_PA_ACT_UBI_SEG_MAG_VIG";

    /**
     * Eventos gerencia de programas
     */
    public static final String EVENTO_IP_CREAR_SEGUIMIENTO_MP = "IP_CREAR_SEGUIMIENTO_MP";
    public static final String EVENTO_IP_CREAR_CONSOLIDADO_MP = "IP_CREAR_CONSOLIDADO_MP";
    public static final String EVENTO_IP_CREAR_SEGUIMIENTO_MR = "IP_CREAR_SEGUIMIENTO_MR";
    public static final String EVENTO_IP_CREAR_AVANCE_SGR = "IP_CREAR_AVANCE_SGR";
    /**
     * Mensajes BPProyInvComponente
     */
    public static final String MENSAJE_CREAR_BP_PROY_INV_COMPONENTE = "mensaje_crear_bp_proy_inv_componente";
    public static final String MENSAJE_MODIFICAR_BP_PROY_INV_COMPONENTE = "mensaje_modificar_bp_proy_inv_componente";
    /**
     * Mensajes y validaciones para BpProyInvPosterior
     */
    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POSTERIOR_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA = "mensaje_obtener_todos_proyectos_inversion_posterior_asociados_a_proyecto_inversion_lista_vacia";
    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POSTERIOR_ASOCIADOS_A_PROYECTO_INVERSION_EXITOSO = "mensaje_obtener_todos_proyectos_inversion_osterior_asociados_a_proyecto_inversion_exitoso";

    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_FUTURA_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA = "mensaje_obtener_todos_proyectos_inversion_futura_asociados_a_proyecto_inversion_lista_vacia";
    public static final String MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_FUTURA_ASOCIADOS_A_PROYECTO_INVERSION_EXITOSO = "mensaje_obtener_todos_proyectos_inversion_futura_asociados_a_proyecto_inversion_exitoso";

    public static final String CORE_CONTROLLER_BP_AGREGAR_PROY_INV_POSTERIOR = "/bpproyinv/registrar_proy_inv_posterior";
    public static final String MENSAJE_CORRECTO_CREAR_BP_PROY_INV_POSTERIOR = "mensaje_correcto_crear_bp_proy_inv_posterior";
    public static final String MENSAJE_INCORRECTO_CREAR_BP_PROY_INV_POSTERIOR = "mensaje_incorrecto_crear_bp_proy_inv_posterior";
    public static final String MENSAJE_INCORRECTO_CREAR_BP_PROY_INV_POSTERIOR_NO_REGISTRADO = "mensaje_incorrecto_crear_bp_proy_inv_posterior_no_registrado";
    public static final String BP_PROY_INV_POSTERIOR_YEAR = "BpProyInvPosterior.year";
    public static final String BP_PROY_INV_POSTERIOR_VALOR = "BpProyInvPosterior.valor";
    public static final String BP_PROY_INV_POSTERIOR_ID_PROY_INV = "BpProyInvPosterior.idProyInversion.idProyInversion";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_POSTERIOR_YEAR = "mensaje_campo_obligatorio_bp_proy_inv_posterior_year";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_POSTERIOR_VALOR = "mensaje_campo_obligatorio_bp_proy_inv_posterior_valor";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_POSTERIOR_ID_PROY_INV = "mensaje_campo_obligatorio_bp_proy_inv_posterior_id_proy_inv";

    public static final String CORE_CONTROLLER_BP_AGREGAR_PROY_INV_FUTURA = "/bpproyinv/registrar_proy_inv_futura";
    public static final String BP_PROY_INV_FUTURA_ACTO_A = "BpProyInvFutura.acto_administrativo";
    public static final String BP_PROY_INV_FUTURA_NUMERO = "BpProyInvFutura.numero";
    public static final String BP_PROY_INV_FUTURA_FECHA = "BpProyInvFutura.fecha";
    public static final String BP_PROY_INV_FUTURA_ID_PROY_INV = "BpProyInvFutura.idProyInv.idProyInv";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_FUTURA_ACTO_A = "mensaje_campo_obligatorio_bp_proy_inv_futura_acto_a";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_FUTURA_NUMERO = "mensaje_campo_obligatorio_bp_proy_inv_futura_numero";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_FUTURA_FECHA = "mensaje_campo_obligatorio_bp_proy_inv_futura_fecha";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_BP_PROY_INV_FUTURA_ID_PROY_INV = "mensaje_campo_obligatorio_bp_proy_inv_posterior_id_proy_inv";
    public static final String MENSAJE_CORRECTO_CREAR_BP_PROY_INV_FUTURA = "mensaje_correcto_crear_bp_proy_inv_futura";

    public static final String CORE_CONTROLLER_BP_MODIFICAR_TIENE_VIGENCIAS_FUTURAS_EL_PROYECTOINV = "/bpproyinv/modificar_tiene_vigencias_futurar_proy_inv";
    public static final String MENSAJE_MODIFICAR_VIGENCIAS_FUTURAS_PROY_INV = "mensaje_modificar_vigencias_futuras_proy_inv";
    public static final String MENSAJE_ERROR_MODIFICAR_VIGENCIAS_FUTURAS_PROY_INV = "mensaje_error_modificar_vigencias_futuras_proy_inv";
    public static final String MENSAJE_ERROR_MODIFICAR_NULL_VIGENCIAS_FUTURAS_PROY_INV = "mensaje_error_modificar_null_vigencias_futuras_proy_inv";

    public static final String CORE_CONTROLLER_BP_ELIMINAR_PROY_INV_COMPONENTE_INV_POR_ID = "/bpproyinv/eliminar_proy_inv_componente_inv_por_id/{id}";

    /**
     * Mensajes y validadciones para PddMpEntidadAnualizar
     */
    public static final String MENSAJE_CREAR_PDD_MP_ENTIDAD_ANUALIZAR = "mensaje_crear_pdd_mp_entidad_anualizar_correcto";
    public static final String MENSAJE_CREAR_PDD_MP_ENTIDAD_ANUALIZAR_REPETIDA = "mensaje_crear_pdd_mp_entidad_anualizar_error";
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_ANUALIZAR_CORRECTO = "mensaje_modifica_pdd_mp_entidad_anualizar_correcto";

    public static final String MENSAJE_REGISTRAR_ANUALIZACION_PDD_MP_CORRECTO = "mensaje_registrar_anualizacion_pdd_mp_correcto";
    public static final String MENSAJE_REGISTRAR_ANUALIZACION_PDD_MP_INCORRECTO = "mensaje_registrar_anualizacion_pdd_mp_incorrecto";
    public static final String MENSAJE_MODIFICAR_ANUALIZACION_PDD_MP_CORRECTO = "mensaje_modifica_anualizacion_pdd_mp_correcto";
    public static final String MENSAJE_MODIFICAR_ANUALIZACION_PDD_MP_INCORRECTO = "mensaje_modifica_anualizacion_pdd_mp_incorrecto";

    public static final String MENSAJE_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_CORRECTO = "mensaje_modifica_pa_act_ubi_etario_grupo_y_anualizaciones_correcto";
    public static final String MENSAJE_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_INCORRECTO = "mensaje_modifica_pa_act_ubi_etario_grupo_y_anualizaciones_incorrecto";

    public static final String MENSAJE_REGISTRAR_ANUALIZACION_PA_ACT_UBI_ETARIO_GRUPO_CORRECTO = "mensaje_registrar_anualizacion_pa_act_ubi_etario_grupo_correcto";
    public static final String MENSAJE_REGISTRAR_ANUALIZACION_PA_ACT_UBI_ETARIO_GRUPO_INCORRECTO = "mensaje_registrar_anualizacion_pa_act_ubi_etario_grupo_incorrecto";
    public static final String MENSAJE_REGISTRAR_GRUPO_PA_ACT_UBI_ETARIO_GRUPO_INCORRECTO = "mensaje_registrar_grupo_pa_act_ubi_etario_grupo_incorrecto";

    public static final String MENSAJE_VALIDACION_PAPROYINVASOCIADO_PONDERACION = "mensaje_validadion_paproyinvasociado_ponderacion";
    public static final String MENSAJE_VALIDACION_PAPROYINVASOCIADO_SUMA_PONDERACION = "mensaje_validadion_paproyinvasociado_suma_ponderacion";
    public static final String MENSAJE_VALIDACION_ACTIVIDAD_SUMA_PONDERACION = "mensaje_validadion_actividad_suma_ponderacion";
    public static final String MENSAJE_REGISTRAR_PAPROYINVASOCIADO_CORRECTAMENTE = "mensaje_registrar_paproyinvasociado_correctamente";

    public static final String MENSAJE_PAPROYINVASOCIADO_ACTUALIZAR_VERSION_CORRECTAMENTE = "mensaje_paproyinvasociado_actualizar_version_correctamente";
    public static final String MENSAJE_PAPROYINVASOCIADO_ACTUALIZAR_VERSION_IGUAL = "mensaje_paproyinvasociado_actualizar_version_igual";

    public static final String MENSAJE_APROBAR_VERSION_BPPROYECTOINVERSION_CORRECTAMENTE = "mensaje_aprobar_version_bpproyectoinversion_correctamente";

    /**
     * Mensajes y validaciones para PddAjusteConsejo
     */
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_AJUSTE_CONCEJO = "/ipplandistrital/registrar_pdd_ajuste_concejo";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_AJUSTE_CONCEJO = "/ipplandistrital/modificar_pdd_ajuste_concejo";

    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_AJUSTE_CONCEJO_ID_AJUSTE = "mensaje_campo_obligatorio_pdd_ajuste_concejo_id_ajuste";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_AJUSTE_CONCEJO_FECHA_REGISTRO = "mensaje_campo_obligatorio_pdd_ajuste_concejo_fecha_resgistro";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_AJUSTE_CONCEJO_COD_USUARIO = "mensaje_campo_obligatorio_pdd_ajuste_concejo_cod_usuario";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_AJUSTE_CONCEJO_JUSTIFICACION = "mensaje_campo_obligatorio_pdd_ajuste_concejo_justificacion";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_AJUSTE_CONCEJO_ID_PLAN_DESARROLLO = "mensaje_campo_obligatorio_pdd_ajuste_concejo_id_plan_desarrollo";

    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_ID_PLAN_DESARROLLO = "mensaje_campo_obligatorio_pdd_id_plan_desarrollo";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_BLOQUEO_CARGA = "mensaje_campo_obligatorio_pdd_bloqueo_carga";

    public static final String MENSAJE_CREAR_PDD_AJUSTE_CONCEJO_CORRECTO = "mensaje_crear_pdd_ajuste_concejo_correcto";
    public static final String MENSAJE_CREAR_PDD_AJUSTE_CONCEJO_ERROR = "mensaje_crear_pdd_ajuste_concejo_error";
    public static final String MENSAJE_MODIFICAR_PDD_AJUSTE_CONCEJO_CORRECTO = "mensaje_modificar_pdd_ajuste_concejo_correcto";
    public static final String MENSAJE_JUSTIFICACION_NO_ENCONTRADA = "mensaje_justificacion_no_encontrada";

    public static final String MENSAJE_COPIA_A_PLAN_ACCION_EROR = "mensaje_copia_a_plan_accion_error";

    public static final String MENSAJE_MODIFICAR_PDD_BLOQUEO_CARGA_CORRECTO = "mensaje_modificar_pdd_bloqueo_carga_correcto";
    public static final String MENSAJE_BLOQUEO_CARGA_NO_ENCONTRADO = "mensaje_bloqueo_carga_no_encontrada";

    public static final String MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_CORRECTO = "mensaje_crear_pdd_tema_transversal_correcto";
    public static final String MENSAJE_CREAR_PDD_META_RESULTADO_SEG_CORRECTO = "mensaje_crear_pdd_meta_resultado_seg_correcto";
    public static final String MENSAJE_CREAR_PDD_META_RESULTADO_SEG_INCORRECTO = "mensaje_crear_pdd_meta_resultado_seg_incorrecto";
    public static final String MENSAJE_CREAR_PDD_META_PRODUCTO_SEG_CORRECTO = "mensaje_crear_pdd_meta_producto_seg_correcto";
    public static final String MENSAJE_CREAR_PDD_META_PRODUCTO_SEG_INCORRECTO = "mensaje_crear_pdd_meta_producto_seg_incorrecto";
    public static final String MENSAJE_CREAR_PDD_PROYECTO_SGR_AVANCE_CORRECTO = "mensaje_crear_pdd_proyecto_sgr_avance_correcto";
    public static final String MENSAJE_REGISTRAR_PA_IND_SEGUIMIENTO_CORRECTO = "mensaje_registrar_pa_ind_seguimiento_correcto";
    public static final String MENSAJE_ELIMINAR_SEGUIMIENTO_MAGNITUDES_CORRECTO = "mensaje_eliminar_seguimiento_magnitudes_correcto";
    public static final String MENSAJE_ELIMINAR_SEGUIMIENTO_POBLACION_CORRECTO = "mensaje_eliminar_poblacion_correcto";
    public static final String MENSAJE_ELIMINAR_SEGUIMIENTO_POBLACION_REGISTROS_ASOCIADOS = "mensaje_eliminar_poblacion_registros_asociados";
    public static final String MENSAJE_CREAR_PDD_PROYECTO_SGR_AVANCE_INCORRECTO = "mensaje_crear_pdd_proyecto_sgr_avance_incorrecto";
    public static final String MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_ERROR = "mensaje_crear_pdd_tema_transversal_error";
    public static final String MENSAJE_MODIFICAR_PDD_TEMA_TRANSVERSAL_CORRECTO = "mensaje_modificar_pdd_tema_transversal_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_TEMA_TRANSVERSAL_INCORRECTO = "mensaje_modificar_pdd_tema_transversal_incorrecto";
    public static final String MENSAJE_TEMA_NO_ENCONTRADO = "mensaje_tema_no_encontrado";
    public static final String MENSAJE_OBTENER_ESTRUCTURA_PDD_META_PRODUCTO_ERROR = "mensaje_obtener_estructura_pdd_meta_producto_error";
    public static final String MENSAJE_OBTENER_ESTRUCTURA_PDD_META_RESULTADO_ERROR = "mensaje_obtener_estructura_pdd_meta_resultado_error";
    public static final String MENSAJE_OBTENER_ESTRUCTURA_PDD_META_PRODUCTO_CORRECTO = "mensaje_obtener_estructura_pdd_meta_producto_correcto";
    public static final String MENSAJE_OBTENER_ESTRUCTURA_PDD_META_RESULTADO_CORRECTO = "mensaje_obtener_estructura_pdd_meta_resultado_correcto";

    public static final String MENSAJE_CREAR_PA_ACT_UBI_EQUIPAMENTO_CORRECTO = "mensaje_crear_pa_act_ubi_equipamento_correcto";
    public static final String MENSAJE_CREAR_PA_INDICADOR_ANUALIZA_CORRECTO = "mensaje_crear_pa_indicador_anualiza_correcto";
    public static final String MENSAJE_EDITAR_PA_INDICADOR_ANUALIZA_CORRECTO = "mensaje_editar_pa_indicador_anualiza_correcto";

    public static final String MENSAJE_CREAR_PDD_PROYECTO_POT_CORRECTO = "mensaje_crear_pdd_proyecto_pot_correcto";
    public static final String MENSAJE_CREAR_PA_INDICADOR_CORRECTO = "mensaje_crear_pa_indicador_correcto";
    public static final String MENSAJE_CREAR_PDD_PROYECTO_POT_INSTRU = "mensaje_crear_pdd_proyecto_pot_instru";

    public static final String MENSAJE_CREAR_PA_AFS_PLANIFICACION_CORRECTO = "mensaje_crear_pa_afs_planificacion_correcto";
    public static final String MENSAJE_CREAR_PA_AFS_PLANIFICACION_INCORRECTO = "mensaje_crear_pdd_proyecto_pot_correcto";

    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INCORRECTO = "mensaje_validacion_pa_afs_planificacion_fecha_incorrecto";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTA_INCORRECTO = "mensaje_validacion_pa_afs_planificacion_alerta_incorrecto";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_DEVOLUCION_MINUTOS_INCORRECTO = "mensaje_validacion_pa_afs_planificacion_devolucion_minutos_incorrecto";

    public static final String MENSAJE_ACTUALIZAR_PA_AFS_PLANIFICACION_CORRECTO = "mensaje_actualizar_pa_afs_planificacion_correcto";
    public static final String MENSAJE_ACTUALIZAR_PA_AFS_PLANIFICACION_INCORRECTO = "mensaje_actualizar_pa_afs_planificacion_incorrecto";

    public static final String MENSAJE_CREAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO = "mensaje_crear_pdd_subtema_transversal_correcto";
    public static final String MENSAJE_CREAR_PDD_SUBTEMA_TRANSVERSAL_ERROR = "mensaje_crear_pdd_subtema_transversal_error";
    public static final String MENSAJE_MODIFICAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO = "mensaje_modificar_pdd_subtema_transversal_correcto";
    public static final String MENSAJE_SUBTEMA_NO_ENCONTRADO = "mensaje_subtema_no_encontrado";

    public static final String MENSAJE_AGREGAR_OBSERVACIONES_PROYECTO_INVERSION_CORRECTO = "mensaje_agregar_observaciones_proyecto_inversion_correcto";
    public static final String MENSAJE_OBSERVACION_O_PROYETO_INVERSION_NO_ENCONTRADO = "mensaje_observacion_o_proyecto_inversion_no_encontrado";

    public static final String MENSAJE_CREAR_PDD_SUBTEMA_ENTIDAD_CORRECTO = "mensaje_crear_pdd_subtema_entidad_correcto";
    public static final String MENSAJE_CREAR_PDD_SUBTEMA_ENTIDAD_ERROR = "mensaje_crear_pdd_subtema_entidad_error";
    public static final String MENSAJE_MODIFICAR_PDD_SUBTEMA_ENTIDAD_CORRECTO = "mensaje_modificar_pdd_subtema_entidad_correcto";
    public static final String MENSAJE_SUBTEMA_ENTIDAD_NO_ENCONTRADO = "mensaje_subtema_entidad_no_encontrado";
    public static final String MENSAJE_SUBTEMA_ENTIDAD_ERROR_UNICIDAD = "mensaje_subtema_entidad_error_unicidad";

    public static final String MENSAJE_CREAR_HIS_V_PDD_HISTORICO_CORRECTO = "mensaje_crear_his_v_pdd_historico_correcto";

    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_TEMA_TRANSVERSAL_ID_TEMA = "mensaje_campo_obligatorio_pdd_tema_transversal_id_tema";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_TEMA_TRANSVERSAL_DESCRIPCION = "mensaje_campo_obligatorio_pdd_tema_transversal_descripcion";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_TEMA_TRANSVERSAL_ID_PLAN_DESARROLLO = "mensaje_campo_obligatorio_pdd_tema_transversal_id_plan_desarrollo";

    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_SUBTEMA_TRANSVERSAL_ID_SUBTEMA = "mensaje_campo_obligatorio_pdd_subtema_transversal_id_subtema";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_SUBTEMA_TRANSVERSAL_DESCRIPCION = "mensaje_campo_obligatorio_pdd_subtema_transversal_descripcion";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_SUBTEMA_TRANSVERSAL_ID_TEMA = "mensaje_campo_obligatorio_pdd_subtema_transversal_id_tema";

    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_SUBTEMA_ENTIDAD_ID_SUBTEMA_ENTIDAD = "mensaje_campo_obligatorio_pdd_subtema_entidad_id_subtema_entidad";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_SUBTEMA_ENTIDAD_ID_SUBTEMA = "mensaje_campo_obligatorio_pdd_subtema_entidad_id_subtema";
    public static final String MENSAJE_CAMPO_OBLIGATORIO_PDD_SUBTEMA_ENTIDAD_CODIGO_ENTIDAD = "mensaje_campo_obligatorio_pdd_subtema_entidad_codigo_entidad";

    /**
     * Mensajes y validadciones para PddMpEntidadPot
     */
    public static final String MENSAJE_CREAR_PDD_MP_ENTIDAD_POT = "mensaje_crear_mp_entidad_pot";
    public static final String MENSAJE_CREAR_PDD_MP_ENTIDAD_POT_REPETIDA = "mensaje_crear_pdd_mp_entidad_pot_error";
    public static final String MENSAJE_ELIMINAR_MP_ENTIDAD_POT = "mensaje_eliminar_mp_entidad_pot";
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO = "mensaje_modificar_pdd_mp_entidad_pot_correcto";
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_ID_ENTIDAD = "mensaje_modificar_pdd_mp_entidad_pot_id_entidad";
    public static final String MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_ID_OBRA_PROY = "mensaje_modificar_pdd_mp_entidad_pot_id_obra_proy";

    /**
     * Mensajes y validadcions para BpProyInvFileFormula
     */
    public static final String BP_PROY_INV_FILE_FORMULA_NOMBRE_ARCHIVO = "BpProyInvFileFormula.nombreArchivo";
    public static final String BP_PROY_INV_FILE_FORMULA_FECHA = "BpProyInvFileFormula.fecha";
    public static final String BP_PROY_INV_FILE_FORMULA_RUTA_TEMPORAL = "BpProyInvFileFormula.rutaTemporal";
    public static final String BP_PROY_INV_FILE_FORMULA_ID_ARCH_UCM = "BpProyInvFileFormula.idArchUcm";
    public static final String BP_PROY_INV_FILE_FORMULA_PESO = "BpProyInvFileFormula.peso";
    public static final String BP_PROY_INV_FILE_FORMULA_VERSION = "BpProyInvFileFormula.version";

    /**
     * Mensajes y validaciones para BpProyInvFileEstudio
     */
    public static final String BP_PROY_INV_FILE_ESTUDIO_CONSECUTIVO = "BpProyInvFileEstudio.consecutivo";
    public static final String BP_PROY_INV_FILE_ESTUDIO_NOMBRE_ARCHIVO = "BpProyInvFileEstudio.nombreArchivo";
    public static final String BP_PROY_INV_FILE_ESTUDIO_REALIZADO = "BpProyInvFileEstudio.realizado";
    public static final String BP_PROY_INV_FILE_ESTUDIO_FECHA = "BpProyInvFileEstudio.fecha";
    public static final String BP_PROY_INV_FILE_ESTUDIO_RUTA_TEMPORAL = "BpProyInvFileEstudio.rutaTemporal";
    public static final String BP_PROY_INV_FILE_ESTUDIO_ID_ARCH_UCM = "BpProyInvFileEstudio.idArchUcm";
    public static final String BP_PROY_INV_FILE_ESTUDIO_PESO = "BpProyInvFileEstudio.peso";
    public static final String BP_PROY_INV_FILE_ESTUDIO_ID_PROY_INVERSION = "BpProyInvFileEstudio.idProyInversion";

    public static final String MENSAJE_CORRECTO_CREAR_BP_PROY_INV_FILE_FORMULA = "mensaje_correcto_crear_bp_proy_inv_file_formula";

    public static final String MENSAJE_CORRECTO_CREAR_BP_PROY_INV_FILE_ESTUDIO = "mensaje_correcto_crear_bp_proy_inv_file_estudio";
    public static final String MENSAJE_ERORR_CREAR_BP_PROY_INV_FILE_ESTUDIO = "mensaje_error_crear_bp_proy_inv_file_estudio";

    public static final String CORE_CONTROLLER_BP_Eliminar_PROY_INV_COMPONENTE_INV_POR_ID = "/bpproyinv/eliminar_proy_inv_componente_inv_por_id/{id}";

    public static final String MENSAJE_ELIMINAR_BPPROYINV_COMPONENTE_CORRECTO = "mensaje_eliminar_bpproyinv_componente_correcto";
    public static final String MENSAJE_ELIMINAR_BPPROYINV_COMPONENTE_NO_EXISTE_COMPONENTE = "mensaje_eliminar_bpproyinv_componente_no_existe_componente";

    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_BP_PROY_INV_COMPONENTE_ASOCIADOS_A_PROY_INV = "/bpproyinv/modificar_bp_proy_inv_componente_asociados_a_proy_inv";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_ALL_VERSIONES_PI_POR_ID = "/bpproyinv_consultar_all_versiones_pi_por_id/{idproyInv}";
    public static final String CORE_CONTROLLER_BPPROYINV_MODIFICAR_COMPONENTES_SIN_GUARDAR = "/modificar_componentes_sin_guardar/{idproyInv}";

    public static final String CORE_CONTROLLER_BP_ELIMINAR_PROY_INV_POSTERIOR_POR_ID = "/bpproyinv/eliminar_proy_inv_posterior_por_id/{id}";
    public static final String MENSAJE_ELIMINAR_BPPROYINV_POSTERIOR_CORRECTO = "mensaje_eliminar_bpproyinv_posterior_correcto";
    public static final String MENSAJE_ELIMINAR_BPPROYIN_POSTERIOR_NO_EXISTE_COMPONENTE = "mensaje_eliminar_bpproyin_posterior_no_existe_componente";

    public static final String CORE_CONTROLLER_BP_MODIFICAR_PROY_INV_POSTERIOR = "/bpproyinv/modificar_proy_inv_posterior";
    public static final String MENSAJE_MODIFICAR_BPPROYIN_POSTERIOR_CORRECTO = "mensaje_modificar_bpproyin_posterior_correcto";

    public static final String CORE_CONTROLLER_BP_ELIMINAR_PROY_INV_FUTURA_POR_ID = "/bpproyinv/eliminar_proy_inv_futura_por_id/{id}";
    public static final String MENSAJE_ELIMINAR_BPPROYINV_FUTURA_CORRECTO = "mensaje_eliminar_bpproyinv_futura_correcto";
    public static final String MENSAJE_ELIMINAR_BPPROYIN_FUTURA_NO_EXISTE_COMPONENTE = "mensaje_eliminar_bpproyin_futura_no_existe_componente";

    public static final String MENSAJE_ELIMINAR_BPPROYINV_FILE_ESTUDIO_CORRECTO = "mensaje_eliminar_bpproyinv_file_estudio_correcto";
    public static final String MENSAJE_ELIMINAR_BPPROYINV_FILE_ESTUDIO_NO_EXISTE_COMPONENTE = "mensaje_eliminar_bpproyinv_file_estudio_no_existe_componente";

    public static final String CORE_CONTROLLER_BP_MODIFICAR_PROY_INV_FUTURA = "/bpproyinv/modificar_proy_inv_futura";
    public static final String MENSAJE_MODIFICAR_BPPROYIN_FUTURA_CORRECTO = "mensaje_modificar_bpproyin_futura_correcto";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI = "/ipplandistrital/registrar_entidad_y_anualizaciones_al_ppi";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI = "/ipplandistrital/modificar_entidad_y_anualizaciones_al_ppi";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_AJUSTE_CONSEJO_POR_FILTRO = "/ipplandistrital/consultar_todos_pdd_ajuste_consejo_por_filtro";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_TEMA_TRANSVERSAL_POR_FILTRO = "/ipplandistrital/consultar_todos_pdd_tema_transversal_por_filtro";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_CONSULTAR_TODOS_PDD_SUBTEMA_TRANSVERSAL_POR_FILTRO = "/ipplandistrital/consultar_todos_pdd_subtema_transversal_por_filtro";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_TEMA_TRANSVERSAL = "/ipplandistrital/registrar_pdd_tema_transversal";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_TEMA_TRANSVERSAL = "/ipplandistrital/modificar_pdd_tema_transversal";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_SUBTEMA_TRANSVERSAL = "/ipplandistrital/registrar_pdd_subtema_transversal";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_SUBTEMA_TRANSVERSAL = "/ipplandistrital/modificar_pdd_subtema_transversal";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_SUBTEMA_ENTIDAD = "/ipplandistrital/registrar_pdd_subtema_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_SUBTEMA_ENTIDAD = "/ipplandistrital/modificar_pdd_subtema_entidad";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_HIS_V_PDD_HISTORICO = "/ipplandistrital/registrar_his_v_pdd_historico/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_BLOQUEO_CARGA_PDD = "/ipplandistrital/modificar_bloqueo_carga_pdd/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_VIGENCIA_POR_ID_PLAN_DESARROLLO = "/ipplandistrital/obtener_vigencia_por_idplan";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_CIERRE_VERSIONES_PDD = "/ipplandistrital/validar_cierre_versiones_pdd/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_BP_PROY_INV_ACTIVIDAD_POR_ID_PROY_INVERSION = "/paprogramacion/consultar_todos_bp_proy_inv_actividad_por_id_proy_inversion/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_BP_PROY_INV_ACTIVIDAD_POR_ID_PROY_INVERSION_ASOCIADAS_PA = "/paprogramacion/consultar_todos_bp_proy_inv_actividad_por_id_proy_inversion_asociadas_pa/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_ACTIVIDAD_ASOCIADA_POR_ID_PROY_INVERSION = "/paprogramacion/consultar_todos_pa_actividad_asociada_por_id_proy_inversion/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_ACT_UBICACION_POR_ID_PA_ACTIVIDAD = "/paprogramacion/consultar_todos_pa_act_ubicacion_por_id_pa_actividad/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_PA_ACTIVIDAD_ASOCIADA_INFO_GENERAL_POR_ID_PA_ACTIVIDAD_Y_ID_PROY_INVERSION = "/paprogramacion/consultar_pa_actividad_asociada_info_general_por_id_pa_actividad_y_id_proy_inversion";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADA_POR_ID_PROY_INVERSION = "/paprogramacion/obtener_todos_pa_actividad_asociada_por_id_proy_inversion/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_LINEA_INVERSION_POR_ID_PROY_INVERSION = "/paprogramacion/obtener_todos_bp_linea_inversion_por_id_proy_inversion/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_BP_LINEA_INVERSION_POR_PROY_INVERSIONPMR = "/paprogramacion/obtener_bp_linea_inversion_por_id_proy_inversion/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_EQUIPAMENTO = "/paprogramacion/obtener_pa_act_ubi_equipamento/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_POLITICA = "/paprogramacion/obtener_pa_act_ubi_politica/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_TODOS_PA_ACT_UBI_EQUIPAMENTO = "/paprogramacion/guardar_todos_pa_act_ubi_equipamento";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_TODOS_PA_ACT_UBI_POLITICA = "/paprogramacion/guardar_todos_pa_act_ubi_politica";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_TODOS_PA_ACT_UBI_TRANSV = "/paprogramacion/guardar_todos_pa_act_ubi_transv";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_ACT_UBI_POLITICA = "/paprogramacion/guardar_pa_act_ubi_politica";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_POLITICAS_PUBLICAS_POR_ID_UBICACION = "/paprogramacion/consultar_todos_pa_politicas_publicas_por_id_ubicacion";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_AGREGAR_PA_ACT_UBI_POT_OBRA = "/paprogramacion/agregar_pa_act_ubi_pot_obra";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_MAGNITUD = "/paprogramacion/registrar_pa_act_ubi_etario_grupo_y_anualizaciones_magnitud";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO_Y_ANUALIZACIONES_MAGNITUD = "/paprogramacion/modificar_pa_act_ubi_etario_grupo_y_anualizaciones_magnitud";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_ESTADO_DE_PA_AFS_PLAN_APERTURA = "/paprogramacion/modificar_estado_de_pa_afs_plan_apertura";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_TEMA_TRANSVERSAL_UBICACION = "/paprogramacion/registrar_tema_transversal_ubicacion";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA = "/paprogramacion/obtener_todos_bpproyectoinversion_registrados_para_asociar_a_pa";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_HISTORICO = "/paprogramacion/obtener_todos_bpproyectoinversion_registrados_para_asociar_a_pa_historico";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_PARA_ASOCIAR_A_PA_OPCION_TODAS_ENTIDADES = "/paprogramacion/get_proyectoinversion_registrados_asociar_pa_all_entidades";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_POAI = "/paprogramacion/obtener_todos_bpproyectoinversion_registrados_poai";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BPPROYECTOINVERSION_REGISTRADOS_POAI_HISTORICOS = "/paprogramacion/obtener_todos_bpproyectoinversion_registrados_poai_historicos";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_INSTRUMENTO_PROYECTO_INSTRUMENTO = "/paprogramacion/registrar_instrumento_proyecto_instrumento";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_MODIFICAR_PAPROYINVASOCIADO = "/paprogramacion/registrar_modificar_paproyinvasociado";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ACTUALIZAR_VERSION_PAPROYINVASOCIADO = "/paprogramacion/actualizar_version_paproyinvasociado";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_PROY_INV_GRUPO_POR_ID_PROY_INVERSION = "/paprogramacion/obtener_todos_bp_proy_inv_grupo_por_id_proy_inversion/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_COPIAR_UBICACIONES_ACTIVIDAD_ASOCIADA = "/paprogramacion/copiar_ubicaciones_actividad_asociada";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_ENTRANTE = "/ipplandistrital/obtener_pdd_entrante";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDD_SALIENTE = "/ipplandistrital/obtener_pdd_saliente";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_REGISTRAR_ARMONIZACION_ENTIDAD = "/ipplandistrital/obtener_armonizacion_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ARMONIZACION_ENTIDAD_PARA_CONSULTA = "/ipplandistrital/obtener_armonizacion_entidad_para_consulta";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_DISTRIBUCION_SALDO_LIBRE_AFECTACION_PARA_CONSULTA = "/ipplandistrital/obtener_distribucion_saldo_libre_afectacion_para_consulta";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PROYECTOS_DEL_BANCO_PARA_AGREGACION_ARMONIZACION = "/ipplandistrital/obtener_proyectos_del_banco_para_agregacion_armonizacion";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_FINALIZAR_PROCESO_ARMONIZACION = "/ipplandistrital/finalizar_proceso_armonizacion";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_CERRAR_PROCESO_ARMONIZACION_ENTIDAD = "/ipplandistrital/cerrar_proceso_armonizacion_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ABRIR_PROCESO_ARMONIZACION_ENTIDAD = "/ipplandistrital/abrir_proceso_armonizacion_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_PDD_ARMONIZACION_PROY = "/ipplandistrital/eliminar_pdd_armonizacion_proy";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_DISTRIBUCION_SALDO_LIBRE_AFECTACION_ENTIDAD = "/ipplandistrital/obtener_distribucion_saldo_libre_afectacion_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_JUSTIFICACION_Y_CONTINUIDAD_PDD_ARMONIZACION_PROY = "/ipplandistrital/modificar_justificacion_y_continuidad_pdd_armonizacion_proy";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_ARMONIZACION_PROY = "/ipplandistrital/registrar_pdd_armonizacion_proy";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_EDITAR_PDD_ARMONIZACION_PROY = "/ipplandistrital/editar_pdd_armonizacion_proy";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDARMONIZACIONPROY_POR_CODIGOENTIDAD = "/ipplandistrital/obtener_todos_pddarmonizacionproy_por_codigoentidad/{codigoEntidad}/{idPlanDesarrolloSaliente}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PDDENTARMONIZACION_POR_IDPLANDESARROLLO = "/ipplandistrital/obtener_pddentarmonizacion_por_idplandesarrollo/{idPlan}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_DEL_PLANDESARROLLO_POR_IDPROYECTOESTRATEGICO = "/ipplandistrital/obtener_estructura_de_plandesarrollo_por_idproyectoestrategico/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_ESTRUCTURA_DEL_PLANDESARROLLOLOCAL_POR_IDPROYECTOESTRATEGICOLOCAL = "/ipplandistrital/obtener_estructura_de_plandesarrollolocal_por_idproyectoestrategicolocal/{id}";

    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDNIVELATRIBUTODTO_DE_NIVEL1_DE_PLANDESARROLLO_RELACIONADOS_A_ENTIDAD = "/ipplandistrital/obtener_todos_pddnivelatributo_de_nivel1_de_plandesarrollo_relacionados_a_entidad/{idPlanDesarrollo}/{codigoEntidad}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANDESARROLLO_RELACIONADOS_A_ENTIDAD = "/ipplandistrital/obtener_todos_pddnivelatributo_de_nivel_n_de_plandesarrollo_relacionados_a_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDLNIVELATRIBUTODTO_DE_NIVEL1_DE_PLANLOCAL_RELACIONADOS_A_ENTIDAD = "/ipplandistrital/obtener_todos_pdlnivelatributo_de_nivel1_de_planlocal_relacionados_a_entidad/{idPlanLocal}/{codigoEntidad}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDLNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANLOCAL_RELACIONADOS_A_ENTIDAD = "/ipplandistrital/obtener_todos_pdlnivelatributo_de_nivel_n_de_planlocal_relacionados_a_entidad";

    public static final String MENSAJE_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO_FILTRADO = "mensaje_obtenener_todos_pdd_mpanualizar_asociados_a_meta_producto_filtrado";
    public static final String MENSAJE_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO = "mensaje_obtenener_todos_pdd_mpanualizar_asociados_a_meta_producto";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO_FILTRADO = "/ipformulacion/obtener_mp_anualizar_asociado_a_meta_producto_filtrado";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO = "/ipformulacion/obtener_mp_anualizar_asociado_a_meta_producto/{id}";
    public static final String MENSAJE_RELACIONES_EN_BD = "mensaje_relaciones_en_bd";

    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_R_FILTRADO = "/ipformulacion/obtenener_todos_pdd_meta_producto_asociados_a_meta_r_filtrado";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_NIVELES_ATRIBUTO_ANCESTROS_POR_ID_PROYECTO_ESTRATEGICO = "/ipformulacion/obtenener_todos_niveles_atributo_ancestros_por_id_proyecto_estrategico/{id}";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_RESULTADO = "/ipformulacion/obtenener_todos_pdd_meta_producto_asociados_a_meta_resultado/{id}";
    public static final String MENSAJE_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_R_FILTRADO = "mensaje_obtenener_todos_pdd_meta_producto_asociados_a_meta_r_filtrado";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDD_MP_INDICADOR_ASOCIADOS_A_META_PRODUCTO_FILTRADO = "/ipformulacion/core_controller_obtenener_todos_pdd_mp_indicador_asociados_a_meta_producto_filtrado";
    public static final String MENSAJE_OBTENENER_TODOS_PDD_MP_INDICADOR_ASOCIADOS_A_META_PRODUCTO_FILTRADO = "mensaje_obtenener_todos_pdd_mp_indicador_asociados_a_meta_producto_filtrado";
    public static final String CORE_CONTROLLER_VALIDACION_TAB_2_CAP_8 = "/ipformulacion/validacion_de_mp_cap_8/{id}";
    public static final String CORE_CONTROLLER_VALIDACION_TAB_1_CAP_8 = "/ipformulacion/validacion_de_mr_pdd_cap_8/{id}";
    public static final String CORE_CONTROLLER_VALIDACION_TAB_3_CAP_8 = "/ipformulacion/validacion_de_mp_entidad_cap_8/{id}";
    public static final String MENSAJE_VALIDACION_COMO_VAMOS_A_SOLUCIONAR_CORRECTO = "mensaje_validacion_como_vamos_a_solucionar_correcto";
    public static final String CORE_CONTROLLER_VALIDACION_DE_COMO_VAMOS_A_SOLUCIONAR = "/ipformulacion/validacion_de_como_vamos_a_solucionar/{id}";
    public static final String MENSAJE_VALIDACION_SELECCIONAR_PROBLEMATICA = "mensaje_validacion_seleccionar_problematica";

    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDDPROBLEMATICASUBLOCAL_POR_IDPROBLEMATICA = "/ipformulacion/obtenener_todos_pddproblematicasublocal_por_idproblematica/{id}";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_PDDPROBLEMATILZUPZUPR_POR_IDPROBLEMATICA = "/ipformulacion/obtenener_todos_pddproblematilzupzupr_por_idproblematica/{id}";
    public static final String CORE_CONTROLLER_OBTENENER_TODOS_OPCIONES_PDDPROBLEMATILZUPZUPR_POR_SUBLOCALIZACIONES_CONCATENADAS = "/ipformulacion/obtenener_todos_opciones_pddproblematilzupzupr_por_sublocalizaciones_concatenadas/{ids}";

    public static final String MENSAJE_VALIDACION_CAPITULO8_CIERRE_DE_VERSIONES_CORRECTO = "mensaje_validacion_capitulo8_cierrer_de_versiones_correcto";

    public static final String MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_META_PLAN = "mensaje_validacion_asociacion_existente_meta_plan";
    public static final String MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_PRODUCTO = "mensaje_validacion_asociacion_existente_producto";
    public static final String MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_ACTIVIDAD = "mensaje_validacion_asociacion_existente_actividad";

    public static final String CORE_CONTROLLER_CONSULTAR_MP_CONANUALIZAR_Y_TOTAL = "/ipformulacion/consultar_MP_con_Anualizar_Y_Total/{id}";
    public static final String CORE_CONTROLLER_CONSULTAR_META_RESULTADO_POR_ID = "/ipformulacion/consultar_meta_resultado_por_id/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_TEMAS_TRANSVERSALES_POR_UBICACION = "/paprogramacion/consultar_todos_temas_transversales_por_ubicacion/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TEMA_TRANSVERSAL_POR_UBICACION = "/eliminar_tema_transversal_por_ubicacion/{id}/{idProyInv}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ESTRUCTURA_POT_POR_NIVEL = "/paprogramacion/consultar_estructura_pot_por_nivel/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ESTRUCTURA_POT_POR_ID_PA_UBICACION = "/paprogramacion/core_controller_paprogramacion_consultar_estructura_pot_por_id_pa_ubicacion/{idPaUbicacion}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_DESAGREGACION_POR_VIGENCIA_ORIGEN = "/paprogramacion/consultar_desagregacion_por_vigencia_origen/{vigencia}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PROYECTO_POT_POR_UBICACION = "/paprogramacion/eliminar_proyecto_pot_por_ubicacion/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_EQUIPAMENTO_POR_ID = "/paprogramacion/eliminar_pa_act_ubi_equipamento_por_id/{id}/{idProyInv}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_PROGRAMACION_ACT_UBI_TRANSVERSALES = "/paprogramacion/consultar_todos_pa_programacion_act_ubi_transversales";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR = "/paprogramacion/eliminar_todos_pa_indicador_anualiza_por_id_pa_indicador/{id}/{idPlanDesarrollo}/{codEntidad}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_BP_PROY_INV_REGISTRADOS_POR_COD_ENTIDAD_Y_ID_PDD = "/paprogramacion/consultar_todos_bp_proy_inv_registrados_por_cod_entidad_y_id_pdd";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_EQUIPAMENTO_POR_SECTOR = "/paprogramacion/obtener_todos_equipamento_por_sector/{id}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR = "/paprogramacion/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/{id}/{idPlanAperturaAnterior}/{esReprogramacion}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_INDICADORES_PMR_POR_ID_PROY_INVERSION = "/paprogramacion/obtener_todos_indicadores_pmr_por_id_proy_inversion/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_INDICADORES_AL_POR_ACTIVIDAD = "/paprogramacion/obtener_todos_indicadores_al_por_actividad/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_BP_PROY_INV_ACTIVIDAD_POR_ID = "/paprogramacion/obtener_bp_proy_inv_actividad_por_id/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_ACT_UBI_ETARIO_ANUAL_POR_ID_UBI_ETARIO = "/paprogramacion/obtener_pa_act_ubi_etario_anual_por_id_ubi_etario/{id}/{idPlanAperturaAnterior}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPOS_SITUACIONES_CONDICIONES_SECTORES_POR_ID_UBI_ETARIO = "/paprogramacion/obtener_grupos_situaciones_condiciones_sectores_por_id_ubi_etario/{id}/{idPlanAperturaAnterior}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_PROGRAMA_SEGUIMIENTO_PROGRAMA = "/paprogramacion/validar_programa_seguimiento_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_CONSOLIDACION_SEGUIMIENTO_PROGRAMA = "/paprogramacion/validar_meta_producto_consolidacion_seguimiento_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_CONSOLIDACION_CAMPO_SEGUIMIENTO_PROGRAMA = "/paprogramacion/validar_mp_consolidacion_campo_seguimiento_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_ENTIDADES_SEGUIMIENTO_PROGRAMA = "/paprogramacion/validar_meta_producto_entidades_seguimiento_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_VALIDAR_META_PRODUCTO_SIN_AVANCE_ENTIDADES_SEGUIMIENTO_PROGRAMA = "/paprogramacion/validar_mp_sin_avance_entidades_seguimiento_programa";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_NOTIFICAR_ESTADO_DEVUELTO_SEGUIMIENTO_PROGRAMA = "/paprogramacion/notificar_devuelto_seguimiento_programa";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TOTAL_DISTRIBUIDO_POR_ACTIVIDAD_GRUPO_ETARIO = "/paprogramacion/obtener_total_distribuido_por_actividad_grupo_etario";

    public static final String CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_PA_ACT_UBI_DESAGREGACION_POR_SU_ID_Y_VIGENCIA = "/pareprogramacion/obtener_pa_act_ubi_desagregacion_por_su_id/{id}/{vigencia}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_ANUAL = "/paprogramacion/registrar_pa_act_ubi_etario_anual";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO = "/paprogramacion/eliminar_pa_act_ubi_etario/{id}/{idProyInv}";


    public static final String CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA = "/paseguimiento/consultar_todos_pacronogramaprograma_por_idtarea/{id}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PETICION_PASEGUIMIENTO_CONSULTAR_TODOS_PACRONOGRAMAPROGRAMA_POR_IDTAREA = "/paseguimiento/consultar_todos_pacronogramaprograma_por_idtarea/";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PONDERACION_TAREAS_POR_PROYECTO_INVERSION = "/paseguimiento/obtener_ponderacion_tareas_por_proyecto_inversion/{idProyInversion}/{vigencia}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TAREAS_DESAGREGAR = "/paseguimiento/obtener_ponderacion_tareas_desagregar/{idProyInversion}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PETICION_PASEGUIMIENTO_OBTENER_TAREAS_DESAGREGAR = "/paseguimiento/obtener_ponderacion_tareas_desagregar/";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_GRUPO_ETARIO_POR_UBICACION = "/paseguimiento/obtener-grupo-etario-ubicacion";


    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO_POR_ID = "/pareprogramacion/eliminar_pa_act_ubi_etario_por_id/{id}/{idProyInv}/{tipoPlanAccion}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_REGISTRAR_PA_INDICADOR_ANUALIZAR = "/pareprogramacion/guardar_pa_indicador_anualiza";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_PA_INDICADOR_ANUALIZAR = "/pareprogramacion/eliminar_pa_indicador_anualiza/{idPaIndicador}/{idPDD}/{codEntidad}/{tipoPlanAccion}";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_COPIAR_PDD_INDICADOR_A_PAINDICADOR = "/paseguimiento/copiar_pdd_indicador_a_paindicador";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_COPIAR_PDD_INDICADOR_A_PAINDICADOR = "/pareprogramacion/copiar_pdd_indicador_a_paindicador";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_PA_INDICADOR_FILTRADO = "/pareprogramacion/consultar_pa_indicador_por_filtros";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_MAGNITUDES_INDICADORES_AL = "/pareprogramacion/consultar_magnitudes_indicadores_AL";

    public static final String CORE_CONTROLLER_PAREPROGRAMACION_CONSULTAR_ACT_ASOCIADAS_POR_PI = "/pareprogramacion/consultar_act_asociadas_por_pi/{id}/{idPlanAperturaAnterior}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_PA_DESAGREGACION = "/pareprogramacion/eliminar_desgragega/{idDesagrega}/{idUbicacion}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_ANUA_GRUPO_ETARIO = "/pareprogramacion/eliminar_anua_grupo_etario";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_CGS_POBLACION_REPROGRAMACION = "/pareprogramacion/eliminar_cgs_poblacion";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_TEMA_TRANSVERSAL = "/pareprogramacion/eliminar_tema_transversal/{idTema}/{idUbicacion}/{idProyInv}/{idPlanAccion}/{planificacionActual}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_OBRA_POT_UBICACION = "/pareprogramacion/eliminar_pa_obra_pot_ubicacion/{idUbiObra}/{idPaUbicacion}/{idProyInv}/{idPlanAccion}/{planificacionActual}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_INSTR_POT_UBI = "/pareprogramacion/eliminar_instrumento_pot_ubi/{idPotInstr}/{idPaUbicacion}/{idProyInv}/{idPlanAccion}/{planificacionActual}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_ELIMINAR_POLITICA_PUBLICA = "/pareprogramacion/eliminar_politica_publica/{idPaActUbiPolitica}/{idPaUbicacion}/{idProyInv}/{tipoPlanAccion}/{planificacionActual}";
    public static final String CORE_CONTROLLER_PA_REPROGRAMACION_ELIMINAR_EQUIPAMENTO_UBI = "/pareprogramacion/eliminar_equipamento_ubi/{idUbiEquip}/{idPaUbicacion}/{idProyInv}/{idPlanAccion}/{planificacionActual}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_OBTENER_TODOS_PA_ACT_UBI_POT_OBRA_INSTR_FILTRADO = "/paprogramacion/core_controller_paprogramacion_obtener_obtener_todos_pa_act_ubi_pot_obra_instr_filtrado";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO = "/paprogramacion/core_controller_paprogramacion_obtener_todos_pa_actividad_asociado_por_filtro";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO_UBICACION_INVERSION = "/paprogramacion/core_controller_paprogramacion_obtener_todos_pa_actividad_asociado_por_filtro_ubicacion_inversion";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PA_INCONSISTENCIA_POR_FILTRO = "/paprogramacion/core_controller_paprogramacion_consultar_todos_pa_inconsistencia_por_filtro";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_PROYECTOS_DESACTUALIZADOS_FICHA_EBI_ENTIDAD = "/paprogramacion/core_controller_proyectos_desactualizados_ficha_ebi_entidad/{codigoEntidad}/{idPlanDesarrollo}/{vigencia}/{esAlcaldia}";
    public static final String CORE_CONTROLLER_PAPOAI_PROYECTOS_DESACTUALIZADOS_FICHA_EBI = "/papoai/core_controller_proyectos_desactualizados_ficha_ebi";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_COPIAR_MPINDICADORENTIDAD_TO_PAINDICADOR = "/paprogramacion/copiar_mpindicadorentidad_to_paindicador";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_TODOS_PAINDICADOR_FILTRADOS_POR_CAMPOS = "/paprogramacion/consultar_todos_paindicador_filtrados_por_campos";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_SUMATORIA_DE_MAGNITUDES_DE_INDICADOR_AL_POR_IDPAINDICADOR = "/paprogramacion/consultar_sumatoria_de_magnitudes_de_indicador_al_por_idpaindicador";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_TODOS_TEMAS_TRANSVERSALES_POR_UBICACION = "/paprogramacion/eliminar_todos_temas_transversales_por_ubicacion/{id}/{idProyInv}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PAUBICACION = "/paprogramacion/modificar_pa_ubicacion_tema";
    public static final String CORE_CONTROLLER_MODIFICAR_JUSTIFICACION_INCOSISTENCIA = "/paprogramacion/modificar_justificacion_incosistencia";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_TODOS_BP_PROY_INV_OBRA_POT_ASIGNABLES_POR_ID_PROY_INVERSION = "/paprogramacion/core_controller_paprogramacion_obtener_todos_bp_proy_inv_obra_pot_asignables_por_id_proy_inversion/{idProyectoInversion}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_INVERSION = "/paprogramacion/obtener_ponderacion_de_tareas_por_proyecto_inversion/{id}";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CREAR_PA_ACT_UBI_EQUIPAMENTO = "/paprogramacion/crear_pa_act_ubi_equipamento";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_INDICADOR_ANUALIZA = "/paprogramacion/guardar_pa_indicador_anualiza";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_EQUIPAMENTOS_POR_SECTOR_Y_CATEGORIA = "/paprogramacion/obtener_equipamientos_por_sector_y_categoria";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_GUARDAR_PA_INDICADOR = "/paprogramacion/guardar_pa_indicador";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_INDICADOR = "/paprogramacion/modificar_pa_indicador";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR = "/paprogramacion/consultar_mp_indicador";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_POT_OBRA_INSTR = "/paprogramacion/eliminar_pa_act_ubi_pot_obra_instr/{idPotInstr}/{idProyInv}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_MODIFICAR_PA_INDICADOR = "/pareprogramacion/modificar_pa_indicador";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_MODIFICAR_PA_INDICADOR = "/paseguimiento/modificar_pa_indicador";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_POT_PROYECTO_INSTRUMENTO_POR_FILTRO = "/paprogramacion/consultar_pot_proyecto_instrumento_por_filtro";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_PA_ACT_UBICACION_FILTRADO = "/paprogramacion/core_controller_consultar_pa_act_ubicacion_filtrado";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_ACTIVIDADES_FILTRADO = "/paprogramacion/core_controller_consultar_actividades_filtrado";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PAACTUBIPOTOBRA_POR_ID = "/paprogramacion/core_controller_paprogramacion_eliminar_paactubipotobra_por_id/{idUbiObra}/{idProyInv}/{tipoPlanAccion}";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_COPIAR_ASOCIACIONES_UBICACIONES = "/paprogramacion/core_controller_copiar_asociaciones_ubicaciones";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_ANUAL = "/paprogramacion/core_controller_modificar_pa_act_ubi_etario_anual";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_ETARIO_GRUPO = "/paprogramacion/core_controller_registrar_pa_act_ubi_etario_grupo";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_PA_ACT_UBI_ETARIO_GRUPO = "/paprogramacion/core_controller_modificar_pa_act_ubi_etario_grupo";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_PA_ACT_UBI_ETARIO_ANUAL = "/paprogramacion/core_controller_paprogramacion_eliminar_pa_act_ubi_etario_anual";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GSCS_POBLACION = "/paprogramacion/core_controller_paprogramacion_eliminar_gscs_poblacion";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PACRP_POR_ID_PROY_INVERSION_FILTRADO = "/paseguimiento/core_controller_paseguimiento_obtener_todos_pacrp_por_id_proy_inversion_filtrado/{codEntidad}/{codigoProyecto}/{idActividad}/{vigencia}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PACRP = "/paseguimiento/core_controller_paseguimiento_guardar_pacrp";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PACRP_ACTIVIDAD_SEG = "/paseguimiento/core_controller_paseguimiento_guardar_pacrp_actividad_seg";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_EDITAR_PACRP_ACTIVIDAD_SEG = "/paseguimiento/core_controller_paseguimiento_editar_pacrp_actividad_seg";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_FECHA_CORTE_CRONOGRAMA_TAREAS = "/paseguimiento/core_controller_paseguimiento_obtener_fecha_corte_cronograma_tareas";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_TAREA_SEG_POR_ID_TAREA = "/paseguimiento/core_controller_paseguimiento_obtener_todos_pa_tarea_seg_por_id_tarea/{id}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_MES_EJECUTADO_EN_FECHA_CORTE = "/paseguimiento/core_controller_paseguimiento_obtener_todos_mes_ejecutado_en_fecha_corte";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_TODOS_PA_ACTIVIDAD_ASOCIADA_POR_ID_PROY_INVERSION = "/paseguimiento/consultar_todos_pa_actividad_asociada_por_id_proy_inversion/{id}/{idPlanValidacionAnterior}/{vigencia}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_TODOS_PA_ACT_UBICACION_POR_ID_PA_ACTIVIDAD = "/paseguimiento/consultar_todos_pa_act_ubicacion_por_id_pa_actividad/{id}/{vigencia}/{idPlanValidacionAnterior}";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACTIVIDAD_ASOCIADO_POR_FILTRO_UBICACION_INVERSION = "/paseguimiento/core_controller_paseguimiento_obtener_todos_pa_actividad_asociado_por_filtro_ubicacion_inversion";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_PA_ACT_UBICACION_FILTRADO = "/paseguimiento/core_controller_consultar_pa_act_ubicacion_filtrado";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_TAREA_SEG_POR_ID_TAREA_FILTRADO = "/paseguimiento/core_controller_paseguimiento_obtener_todos_pa_tarea_seg_por_id_tarea_filtrado";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_TAREA_SEG = "/paseguimiento/core_controller_paseguimiento_guardar_pa_tarea_seg";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CRONOGRAMA_SEGUIMIENTO_TAREAS = "/paubicacion/obtener_cronograma_seguimiento_tareas/{id}/{vigencia}/{idTipoTarea}/{idLsEstadoTarea}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PETICION_PASEGUIMIENTO_OBTENER_CRONOGRAMA_SEGUIMIENTO_TAREAS = "/paubicacion/obtener_cronograma_seguimiento_tareas/";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_ELIMINAR_TAREASEG_POR_VALIDACION_PLANIFICACION = "/paseguimiento/eliminar_seg_tarea_por_validacion_planificacion/{idTarea}/{idValidacionActual}";
    public static final String CORE_CONTROLLER_PETICION_PASEGUIMIENTO_ELIMINAR_TAREASEG_POR_VALIDACION_PLANIFICACION = "/paseguimiento/eliminar_seg_tarea_por_validacion_planificacion/";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_REGISTRAR_PA_ACT_UBI_SEG_POB = "/paseguimiento/registrar_pa_act_ubi_seg_pob";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_POB = "/paseguimiento/modificar_pa_act_ubi_seg_pob";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_COND = "/paseguimiento/modificar_pa_act_ubi_seg_cond";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_ELIMINAR_PA_ACT_UBI_SEG_COND = "/paseguimiento/eliminar-grupo-atendido/{idSegCond}";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_ETARIO_GRUPO_POR_ID_GRUPO_ETARIO = "/paseguimiento/obtener-todos-act-ubi-etario-grupo-por-id-ubi-etario/{idUbiEtario}";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_BPPROYECTOINVERSION_ASOCIADOS_A_PA = "/paseguimiento/obtener_todos_bpproyectoinversion_asociados_a_pa";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_BPPROYECTOINVERSION_ASOCIADOS_A_PA_HISTORICO = "/paseguimiento/obtener_todos_bpproyectoinversion_asociados_a_pa_historico";

    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PA_ACT_UBI_SEG_MAG_POR_ID = "/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_por_id/{id}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_OBSERVACION_ID_PA_UBICACION = "/paseguimiento/obtener_observacion_id_pa_ubicacion/{idPaUbicacion}/{idPlanValidacionAnterior}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PA_ACT_UBI_SEG_MAG_POR_ID_Y_PLANIFICACION = "/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_por_id_y_planificacion/{id}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_VIG_PARA_ENTIDADES = "/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_vig_para_entidades";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_PARA_ALCALDIAS = "/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_para_alcaldias";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_TODOS_PA_ACT_UBI_SEG_MAG_VIG_POR_ID_UBI_SEG_PARA_ALCALDIAS = "/paseguimiento/obtener_todos_pa_act_ubi_seg_mag_vig_por_id_ubi_seg_para_alcaldias/{idPaActividad}/{vigencia}/{idUbiSeg}/{idPlanificacion}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_MAGNITUDES_POR_ACTIVIDAD_PARA_ENTIDADES = "/paseguimiento/obtener_consolidado_de_maginitudes_por_actividad_para_entidades";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_ACTIVIDAD_PARA_ENTIDADES = "/paseguimiento/obtener_consolidado_de_recursos_por_actividad_para_entidades";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_PROYECTO_PARA_ENTIDADES = "/paseguimiento/obtener_consolidado_de_recursos_por_proyecto_para_entidades";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADO_RECURSOS_POR_ACTIVIDAD_Y_PROYECTO_PARA_ALCALDIAS = "/paseguimiento/obtener_consolidado_recursos_por_actividad_y_proyecto_para_alcaldias";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_ACT_UBI_SEG_MAG = "/paseguimiento/guardar_pa_act_ubi_seg_mag";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_PA_ACT_UBI_SEG_MAG = "/paseguimiento/modificar_pa_act_ubi_seg_mag";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_CREAR_SEGUIMIENTO_INDICADOR = "/paseguimiento/crear_ind_seguimiento";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_MODIFICAR_SEGUIMIENTO_INDICADOR = "/paseguimiento/modificar_ind_seguimiento";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_GUARDAR_PA_ACT_UBI_SEG_COND = "/paseguimiento/guardar_pa_act_ubi_cond";
    public static final String CORE_CONTROLLER_PA_SEGUIMIENTO_CONSULTAR_SEG_INDICADOR_ENTIDAD = "/paseguimiento/consultar_pa_seg_indicador";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PLAN_DESARROLLO_SALIENTE_PARA_PA = "/paseguimiento/obtener_plan_desarrollo_saliente_para_pa/{idPlanDesarrolloVigente}/{vigencia}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PLAN_DESARROLLO_LOCAL_SALIENTE_PARA_PA = "/paseguimiento/obtener_plan_desarrollo_local_saliente_para_pa/{idPlanDesarrolloLocalVigente}/{vigencia}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_MAGNITUDES_POR_ID_UBICACION = "/paseguimiento/obtener_pa_act_ubi_seg_mag_por_id_pa_ubicacion/{idPaUbicacion}/{vigencia}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_DESAGREGACION_POR_ID_UBICACION = "/paseguimiento/obtener_desagregacion_por_id_pa_ubicacion/{idPaUbicacion}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_CONSOLIDADOS = "paseguimiento/suma_compromisos_ingresados_nivel_ubicacion_activ_proy/{idPaUbicaciones}/{actividadSeleccionada}/{idProyInversion}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_POBLACION_ATENDIDA_POR_ETARIO_UBICACION = "/paseguimiento/obtener-poblacion-atendida-etario-ubicacion/{idUbiEtario}/{vigencia}/{idPaUbicacion}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_GRUPO_ATENDIDO_POR_ID_SEG_POB = "/paseguimiento/obtener-grupo-atendido-por-id-seg-pob/{idSegPob}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_ARGUMENTO_LS = "paseguimiento/obtener_arg_ls/{filtro}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_ACTUALIZAR_ESTADO_PA_ACTIVIDAD_ASOCIADA = "/paseguimiento/actualizar_estado_actividad_asociada/{idEstado}/{idPaActividad}";
    public static final String CORE_CONTROLLER_ELIMINAR_SEGUIMIENTO_MAGNITUDES_RECURSOS_POR_UBICACION_Y_PLANIFICACION = "/paseguimiento/core_eliminar_seguimiento_magrec_ubicacion_planificacion/{idUbicacion}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_ELIMINAR_SEGUIMIENTO_POBLACION_POR_UBICACION_Y_PLANIFICACION = "/paseguimiento/core_eliminar_seguimiento_poblacion_ubicacion_planificacion_ubietario/{idUbicacion}/{idPlanificacion}/{idUbiEtario}";

    /**
     * Mensajes validacion PaActUbiTransv
     */

    public static final String MENSAJE_OBTENER_TODOS_PA_ACT_UBI_TRANSV_POR_ID_SUBTEMA_LISTA_VACIA = "mensaje_obtener_todos_pa_act_ubi_transv_por_id_subtema_lista_vacia";
    public static final String MENSAJE_OBTENER_TODOS_PA_ACT_UBI_TRANSV_POR_ID_SUBTEMA_EXITOSO = "mensaje_obtener_todos_pa_act_ubi_transv_por_id_subtema_exitoso";

    /**
     * Mensajes y constantes BpProyInvCompApp
     */
    public static final String MENSAJE_MODIFICAR_BP_PROY_INV_COMP_APP_CORRECTO = "mensaje_modificar_bp_proy_inv_comp_app_correcto";
    public static final String MENSAJE_MODIFICAR_BP_PROY_INV_COMP_APP_NO_EXISTE = "mensaje_modificar_bp_proy_inv_comp_app_no_existe";
    public static final String MENSAJE_REGISTRAR_BP_PROY_INV_COMP_APP_CORRECTO = "mensaje_registrar_bp_proy_inv_comp_app_correcto";
    public static final String MENSAJE_ELIMINAR_BP_PROY_INV_COMP_APP_CORRECTO = "mensaje_eliminar_bp_proy_inv_comp_app_correcto";

    public static final String CORE_CONTROLLER_BPPROYINV_REGISTRAR_BPPROYINVCOMPAPP = "/bpproyinv/registrar_bp_proy_inv_comp_app";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_IDPROYINV_BPPROYINVCOMPAPP = "/bpproyinv/consultar_bp_proy_inv_comp_app_id_proyinversion/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_BPPROYINVCOMPAPP = "/bpproyinv/eliminar_todos_bp_proy_inv_comp_app/{id}";

    public static final String BP_PROY_INV_COMP_APP_CAPEX = "BpProyInvFileRespDTO.capex";
    public static final String BP_PROY_INV_COMP_APP_OPEX = "BpProyInvFileRespDTO.opex";
    public static final String BP_PROY_INV_COMP_APP_PLAZO_INICIAL = "BpProyInvFileRespDTO.plazoInicial";
    public static final String CORE_CONTROLLER_IPFORMULACION_OBTENER_TODOS_POTOBRA = "/ipformulacion/obtener_todos_pot_obra";

    public static final String BP_PREGUNTAS_VIABILIDAD_ID_PREGUNTA_VIAB = "BpPreguntasViabilidad.idPreguntaViab";
    public static final String BP_PREGUNTAS_VIABILIDAD_PREGUNTA = "BpPreguntasViabilidad.pregunta";
    public static final String BP_PREGUNTAS_VIABILIDAD_ID_LS_DIRIGIDO = "BpPreguntasViabilidad.idLsDirigidoConcatenado";
    public static final String BP_PREGUNTAS_VIABILIDAD_ESTADO = "BpPreguntasViabilidad.estado";

    public static final String AFS_CREAR_INFORMACION_PRESUPUESTAL_ANIO_INCORRECTO = "afs_crear_informacion_presupuestal_anio_incorrecto";
    public static final String AFS_PARAMETRO_NO_ENCONTRADO = "afs_parametro_no_encontrado";
    public static final String CORE_CONTROLLER_CONSULTAR_PDD_MP_ENTIDAD_POT_POR_ID = "/ipformulacion/obtener_pdd_mp_entidad_pot_por_id/{id}";
    public static final String CORE_CONTROLLER_IPFORMULACION_ELIMINAR_PDD_MP_ENTIDAD_ANUALIZAR = "/ipformulacion/eliminar_pdd_mp_entidad_anualizar/{id}";
    public static final String CORE_CONTROLLER_CONSULTAR_PDD_MP_ENTIDAD_ANUALIZAR_POR_ID = "/ipformulacion/consultar_pdd_mp_entidad_anualizar_por_id/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FILE_FORMULA_POR_ID_PROY_INV = "/bpproyinv/eliminar_bp_proy_inv_file_formula_por_id_proy_inv/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_ELIMINAR_BP_PROY_INV_FILE_ARBOL_POR_ID = "/bpproyinv/eliminar_bp_proy_inv_file_arbol_por_id/{id}";
    public static final String CORE_CONTROLLER_PAAFSPLANVALIDACION_OBTENER_PA_AFS_PLAN_VALIDACION_POR_COD_ENTIDAD_Y_ID_PLANIFICACION = "/paafsplanvalidacion_obtener_pa_afs_plan_validacion_por_codigoentidad_y_id_planificacion/{codigoEntidad}/{idPlanificacion}";

    public static final String CORE_CONTROLLER_OBTENER_TODOS_MP_ENTIDAD_POR_ID_PLAN_DESARROLLO = "/ipformulacion/consultar_pdd_todos_mp_entidad_por_id_plan_desarrollo/{id}";
    public static final String CORE_CONTROLLER_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA = "/ipformulacion/consultar_pdd_todos_competencia_asociada";

    public static final String CORE_CONTROLLER_PAPOAI_REGISTRAR_PA_AFS_POAI = "/papoai/registrar_pa_afs_poai";

    public static final String MENSAJE_OBTENER_BP_PROY_INV_FILE_FORMULA = "mensaje_obtener_bp_proy_inv_file_formula";
    public static final String MENSAJE_ERROR_OBTENER_BP_PROY_INV_FILE_FORMULA = "mensaje_error_obtener_bp_proy_inv_file_formula";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_BPPROYINVFILEFORMULA = "/bpproyinv/consultar_bpproyinvfileformula_asociado_proyinv/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_ENTIDAD_POR_ID_PROY_INV_CORRECTO = "core_controller_bpproyinv_consultar_entidad_por_id_proy_inv";
    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_ENTIDAD_POR_ID_PROY_INV = "/bpproyinv/core_controller_bpproyinv_consultar_entidad_por_id_proy_inv_c/{id}";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_OBTENER_TODOS_INFORMACIONPRESUPUESTAL_DE_ANIOS_ANTERIORES_DE_PROYECTOINVERSION = "/presupuesto/obtener_todos_informacionpresupuestal_de_anios_anteriores_de_proyectoinversion";

    public static final String CORE_CONTROLLER_BPPROYINV_REALIZAR_FICHA_EBI = "/bpproyinv/core_controller_bpproyinv_realizar_ficha_ebi/{id}";
    public static final String CORE_CONTROLLER_BPPROYINV_REPORTE_FICHA_EBI = "/bpproyinv/core_controller_bpproyinv_reporte_diferencia_ficha_ebi";

    public static final String CORE_CONTROLLER_BPPROYINV_CONSULTAR_FICHAS_EBI_INICIAL_FINAL_POR_CODIGO_PROYINV = "/bpproyinv/core_controller_bpproyinv_consultar_fichas_ebi_inicial_final_por_codigo_proyinv";

    public static final String MENSAJE_ERROR_OBTENER_FICHA_EBI_INCONSISTENCIAS = "mensaje_error_obtener_ficha_ebi_inconsistencias";
    public static final String MENSAJE_ERROR_OBTENER_FICHA_EBI_NO_EXISTE_PI = "mensaje_error_obtener_ficha_ebi_no_existe_pi";

    public static final String CORE_CONTROLLER_BPPROYINV_REALIZAR_VERSIONAMIENTO_DE_BPPROYECTOINVERSION = "/bpproyinv/reaizar_versionamiento_de_bpproyectoinversion/{id}";
    public static final String MENSAJE_REALIZAR_VERSIONAMIENTO_BPPROYINVERSION_CORRECTAMENTE = "mensaje_realizar_versionamiento_bpproyectoinversion_correctamente";
    public static final String MENSAJE_REALIZAR_VERSIONAMIENTO_BPPROYINVERSION_INCORRECTAMENTE = "mensaje_realizar_versionamiento_bpproyectoinversion_incorrectamente";

    public static final String MENSAJE_ELIMINAR_REGISTRO_PA_ACTIVIDAD_ASOCIADA_CORRECTO = "mensaje_registro_eliminado_con_exito";
    public static final String MENSAJE_REGISTRO_QUE_DESEA_ELIMINAR_CONTIENE_INFORMACION_PUNTOS_UBICACION = "mensaje_registro_que_desea_eliminar_contiene_informacion_puntos_ubicacion";
    public static final String MENSAJE_REGISTRO_QUE_DESEA_ELIMINAR_CONTIENE_POAI_VALIDADO = "mensaje_registro_que_desea_eliminar_contiene_poai_validado";
    public static final String MENSAJE_REGISTRO_SELECCIONADO_PRESENTA_SEGUIMIENTO_NO_POSIBLE_ELIMINAR = "mensaje_registro_seleccionado_presenta_seguimiento_no_posible_eliminar";
    public static final String MENSAJE_REGISTRO_QUE_DESEA_ELIMINAR_CONTIENE_REGISTROS_ASOCIADOS = "mensaje_registro_que_desea_eliminar_contiene_registros_asociados";

    public static final String MENSAJE_REGISTRO_ELIMINAR_UBICACION_CONTIENE_REGISTROS_ASOCIADOS = "mensaje_registro_eliminar_ubicacion_contiene_registros_asociados";

    /**
     * Programacion anualizar poblacion grupo etario
     */
    public static final String CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_GRUPO_ETARIO_ANUALIZACION = "/registrar-grupo-etario-anualizacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_MODIFICAR_GRUPO_ETARIO_ANUALIZACION = "/modificar-grupo-etario-anualizacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_ELIMINAR_GRUPO_ETARIO_ANUALIZACION = "/eliminar-grupo-etario-anualizacion/{id}";

    public static final String CORE_CONTROLLER_PAPOAI_MODIFICAR_PA_AFS_POAI_GLOBAL = "/papoai/modificar_pa_afs_poai_global";

    /**
     * Nombre de campos de la tabla PaActUbiEtarioAnual
     */
    public static final String PA_ACT_UBI_ETARIO_ANUAL_ID_ET_ANUAL = "PaActUbiEtarioAnual.idEtAnual";
    public static final String PA_ACT_UBI_ETARIO_ANUAL_MAGNITUD = "PaActUbiEtarioAnual.magnitud";
    public static final String PA_ACT_UBI_ETARIO_ANUAL_VIGENCIA = "PaActUbiEtarioAnual.vigencia";
    public static final String PA_ACT_UBI_ETARIO_ANUAL_ID_LS_TIPOLOGIA = "PaActUbiEtarioAnual.idLsTipologia";
    public static final String PA_ACT_UBI_ETARIO_ANUAL_ID_UBI_ETARIO = "PaActUbiEtarioAnual.idUbiEtario";

    /**
     * Mensajes para anualizar grupo etario
     */
    public static final String MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_REGISTRO_CORRECTO = "mensaje_pa_anualizar_grupo_etario_registro_correcto";
    public static final String MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_NO_EXISTE = "mensaje_pa_anualizar_grupo_etario_no_existe";
    public static final String MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_INCONSISTENCIAS = "mensaje_pa_anualizar_grupo_etario_inconsistencias";
    public static final String MENSAJE_PA_ANUALIZAR_GRUPO_ETARIO_MAGNITUD_INCORRECTA = "mensaje_pa_anualizar_grupo_etario_magnitud_incorrecta";

    /**
     * *********************************************************************REPORTES*************************************************************************
     */

    // Constantes para controladores
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_PARTICIPACION_CIUDADANA = "/bpreporte/obtener_reporte_participacion_ciudadano/{idProyecto}";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_FICHA_EBI_SIN_ADJUNTOS = "/bpreporte/obtener_reporte_ficha_ebi_sin_adjuntos";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_FICHA_EBI_ADJUNTOS = "/bpreporte/obtener_reporte_ficha_ebi_adjuntos";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_CONTROL_CAMBIOS = "/bpreporte/obtener_reporte_control_cambios";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_ARBOL_PROBLEMA = "/bpreporte/obtener_reporte_arbol_problema";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE = "/bpreporte/obtener_reporte";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_POR_SECTOR_USUARIO = "/administracion/obtener_entidades_por_sector_usuario/{stringNombreU}/{idArgumento}";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES = "/administracion/obtener_alcadias_locales";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_CLASIFICADAS_QUE_NO_SEAN_ALCALDIA_LOCAL = "/administracion/obtener_todos_registros_de_entidades_clasificadas_que_no_sean_alcaldia_local";

    //Entidades Distritales y Alcaldias - Tema Transversal
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ENTIDADES_DISTRITALES_TRANSVERSALES = "/administracion/obtener_todos_registros_de_entidades_distritales_transversales";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_DE_ALCALDIAS_DISTRITALES_TRANSVERSALES = "/administracion/obtener_todos_registros_de_entidades_alcaldias_transversales";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_ENTIDADES_TRANSVERSALES = "/administracion/obtener_todos_entidades_transversales";

    //Politica Publica por Entidad
    public static final String CORE_CONTROLLER_PAREPORTE_GET_OBTENER_ENTIDAD_POR_CLASIFICACION_SECTOR = "/pareporte/get-entidad-clasificacion-sector/{sector}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_OBTENER_ENTIDAD_DISTRITALES_POR_CLASIFICACION_SECTOR = "/pareporte/get-entidad-clasificacion-sector-distritales/{sector}";

    //Politica publica por Politicas y idPdd

    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_ENTIDADES_POR_POLITICA_PUBLICA_ID_PDD = "/pareporte/get-entidad-politica-publica-idPdd";

    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_ENTIDADES_ALCALDIAS = "/administracion/obtener_todos_registros_de_entidades_alcaldias";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ADSCRITAS = "/administracion/obtener_entidades_adscritas/{sector}";
    public static final String CORE_IP_FORMULACION_CONTROLLER_GET_TODAS_VERSIONES_HIS_PDD_POR_ID_PDD = "/ipformulacion/core_ip_formulacion_controller_get_todas_versiones_his_pdd_por_id/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDD_NIVEL_ATRIBUTO_FILTRADO = "/ipplandistrital/obtener_todos_pdd_nivel_atributo_filtrado";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_MP_ANUALIZAR_TOTAL_MAGNITUD_Y_VALOR_POR_VIGENCIA_Y_ID_MP = "/ipplandistrital/obtener_todos_mp_anualizar_total_magnitud_y_valor_por_vigencia_y_id_mp/{id}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ASOCIAR_ARCHIVO_INDICADOR = "/ipplandistrital/asociar_archivo_indicador";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_FICHA_EBI_ESPECIFICO = "/bpreporte/core_controller_bpreporte_reporte_ficha_ebi_especifico/{idProyecto}";
    public static final String CORE_CONTROLLER_BPREPORTE_REPORTE_POAI = "/bpreporte/core_controller_poai_reporte";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_INDICADOR_POR_SU_ID = "/programacion/obtener_pa_indicador_por_id/{idPaIndicador}";
    public static final String CORE_CONTROLLER_PAPOAI_REGISTRAR_PA_AFS_POAI_GLOBAL = "/papoai/registrar_poai_global";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODAS_LAS_ENTIDADES_ORDEN_DESC = "/administracion/obtener_todas_las_entidades_orden_desc";
    public static final String CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODAS_LAS_ENTIDADES_POR_SECTOR = "/administracion/obtener_todas_las_entidades_por_sector/{sector}";
    public static final String CORE_CONTROLLER_PAREPROGRAMACION_OBTENER_PA_INDICADOR_POR_SU_ID = "/reprogramacion/obtener_pa_indicador_por_id_reprogramacion/{idPaIndicador}";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_OBTENER_PA_INDICADOR_POR_SU_ID = "/seguimiento/obtener_pa_indicador_por_id/{idPaIndicador}";
    public static final String CORE_CONTROLLER_PASEGIND_POR_ID = "/seguimiento/obtener_pa_seg_ind_por_id/{idSegInd}";
    public static final String CORE_CONTROLLER_ELIMINAR_PASEGIND_POR_ID = "/seguimiento/eliminar_pa_seg_ind_por_id/{idSegInd}";

    // Mensajes
    public static final String MENSAJE_ENVIAR_NOTIFICACON_CORRECTAMENTE = "mensaje_enviar_notificacion_correcto";
    public static final String MENSAJE_ENVIAR_NOTIFICACON_INCORRECTAMENTE = "mensaje_enviar_notificacion_incorrecto";
    public static final String MENSAJE_SOLICITAR_AJUSTE_CORRECTO = "mensaje_solicitar_ajuste_correcto";
    public static final String MENSAJE_SOLICITAR_AJUSTE_INCORRECTO = "mensaje_solicitar_ajuste_incorrecto";
    public static final String MENSAJE_REALIZAR_PDD_NO_ENCONTRADO = "mensaje_realizar_pdd_no_encontrado";
    public static final String MENSAJE_MODIFICAR_NOMBRE_ARCHIVO_PDD_INDICADOR = "mensaje_modificar_nombre_archivo_pdd_indicador";
    public static final String MENSAJE_MODIFICAR_NOMBRE_ARCHIVO_PDD_INDICADOR_ERROR = "mensaje_modificar_nombre_archivo_pdd_indicador_error";
    public static final String MENSAJE_VALIDACION_SIN_COMPONENTES_CON_PONDERACION_CERO_Y_SUBNIVELES_PONDERADOS = "mensaje_validacion_sin_componentes_con_ponderacion_cero_y_subniveles_ponderados";

    // Rutas plantillas IP
    public static final String RUTA_PLANTILLA_REPORTE_IP_ESTRUCTURA_POT = "/ReportsIP/EstructuraPOTFile/EstructuraPOT_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_ESTRUCTURA_PDD_POT = "/ReportsIP/EstructuraPDDPOTFile/EstructuraPDDPOT_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_1 = "/ReportsIP/ResultadosRecursosSectorNivelFile/ResultadosRecursosSectorNivel1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_2 = "/ReportsIP/ResultadosRecursosSectorNivelFile/ResultadosRecursosSectorNivel2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_3 = "/ReportsIP/ResultadosRecursosSectorNivelFile/ResultadosRecursosSectorNivel3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_4 = "/ReportsIP/ResultadosRecursosSectorNivelFile/ResultadosRecursosSectorNivel4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_5 = "/ReportsIP/ResultadosRecursosSectorNivelFile/ResultadosRecursosSectorNivel5_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_1 = "/ReportsIP/ResultadoRecursosSectorFile/ResultadoRecursosSector1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_2 = "/ReportsIP/ResultadoRecursosSectorFile/ResultadoRecursosSector2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_3 = "/ReportsIP/ResultadoRecursosSectorFile/ResultadoRecursosSector3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_4 = "/ReportsIP/ResultadoRecursosSectorFile/ResultadoRecursosSector4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_5 = "/ReportsIP/ResultadoRecursosSectorFile/ResultadoRecursosSector5_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_GLOBAL = "/ReportsIP/ResultadoRecursosGlobalFile/ResultadosRecursosGlobal_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_METAS_PLAN_DESARROLLO_LOCAL_INDICADORES = "/ReportsIP/MetasPlanDesarrolloLocalIndicadoresFile/MetasPlanDesarrolloLocalIndicadores_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_ESTRUCTURA_PLAN_DESARROLLO_LOCAL = "/ReportsIP/EstructuraPlanDesarrolloLocalFile/EstructuraPlanDesarrolloLocal_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PONDERACION_PDL = "/ReportsIP/PonderacionPDLFile/PonderacionPDL_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_2 = "/ReportsIP/PPIparaLosCuatroAniosPorCadaAlcaldiaLocalFile/PPIparaLosCuatroAniosPorCadaAlcaldiaLocal2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_3 = "/ReportsIP/PPIparaLosCuatroAniosPorCadaAlcaldiaLocalFile/PPIparaLosCuatroAniosPorCadaAlcaldiaLocal3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_4 = "/ReportsIP/PPIparaLosCuatroAniosPorCadaAlcaldiaLocalFile/PPIparaLosCuatroAniosPorCadaAlcaldiaLocal4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_5 = "/ReportsIP/PPIparaLosCuatroAniosPorCadaAlcaldiaLocalFile/PPIparaLosCuatroAniosPorCadaAlcaldiaLocal5_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_6 = "/ReportsIP/PPIparaLosCuatroAniosPorCadaAlcaldiaLocalFile/PPIparaLosCuatroAniosPorCadaAlcaldiaLocal6_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_7 = "/ReportsIP/PPIparaLosCuatroAniosPorCadaAlcaldiaLocalFile/PPIparaLosCuatroAniosPorCadaAlcaldiaLocal7_files/main_jrxml";

    // Rutas plantillas BP
    public static final String RUTA_PLANTILLA_REPORTE_BP_INICIATIVA_CIUDADANA = "/ReportsBP/ReporteIniciativaCiudadanaFile/ReporteIniciativaCiudadana_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_BP_APORTE_CIUDADANO = "/ReportsBP/ReporteAporteCiudadanoFile/ReporteAporteCuidadano_files/main_jrxml";
    // Rutas plantillas PA
    public static final String RUTA_PLANTILLA_REPORTE_PA_PROYECTO_RECURSOS_SIN_PROGRAMAR = "/ReportsPA/InconsistenciaUno/ReporteInconsistenciaUno_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_ATIVIDADES_VIGENTES_SIN_PROGRAMACION = "/ReportsPA/InconsistenciaPlanAccion/ReporteInconsistenciaCuatro_files/Main_Jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_GRUPO_ETARIO_SIN_PROGRAMACION = "/ReportsPA/grupoEtario/ReporteGrupoEtario_files/Main_Jrxml";
//	public static final String RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PROYECTO_SIN_UBICACION = "/ReportsPA/actividadesSinUbicacion/main_files/main_jrxml";

    //public static final String RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PROYECTO_SIN_UBICACION = "/ReportsPA/actividadesSinUbicacion/main_3_files/main_jrxml";
//	public static final String RUTA_PLANTILLA_REPORTE_PA_POLITICAS_SIN_PROGRAMACION = "/ReportsPA/politicasSinProgramarEnPA/main_4_files/main_jrxml";
//	public static final String RUTA_PLANTILLA_REPORTE_PA_PROYECTOS_PONDERACION_MENOR_A_100 = "/ReportsPA/proyectosConPonderacionMenorA100/main_files/main_jrxml";
//	public static final String RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PONDERACION_MENOR_A_100 = "/ReportsPA/actividadesConPonderacionMenorA100/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PI_BANCO_PROYECTOS_SIN_PROGRAMACION_PA = "/ReportsPA/PiBancoProyectoSinProgramacionPA/ReportePiBancoProyectoSinProgramacionPA_files/Main_Jrxml";

    // CUS 044
//	public static final String RUTA_PLANTILLA_REPORTE_PA_PROYECTO_RECURSOS_SIN_PROGRAMAR = "/ReportsPA/InconsistenciaUno/ReporteInconsistenciaUno_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PROYECTO_SIN_UBICACION = "/ReportsPA/actividadesSinUbicacion/main_3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_POLITICAS_SIN_PROGRAMACION = "/ReportsPA/politicasSinProgramarEnPA/main_4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_PROYECTOS_PONDERACION_MENOR_A_100 = "/ReportsPA/proyectosConPonderacionMenorA100/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_ACTIVIDADES_PONDERACION_MENOR_A_100 = "/ReportsPA/actividadesConPonderacionMenorA100/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS044_REPORTE_24 = "/ReportsPA/CUS044_REPORTE_24/main_14_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS044_REPORTE_8 = "/ReportsPA/CUS044_REPORTE_8/main_15_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS044_REPORTE_10 = "";

    //	public static final String RUTA_PLANTILLA_REPORTE_GRUPO_ETARIO_SIN_PROGRAMACION = "/ReportsPA/grupoEtario/ReporteGrupoEtario_files/Main_Jrxml";
//	public static final String RUTA_PLANTILLA_REPORTE_ATIVIDADES_VIGENTES_SIN_PROGRAMACION = "/ReportsPA/InconsistenciaPlanAccion/ReporteInconsistenciaCuatro_files/Main_Jrxml";
    // CUS 045
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS45_REPORTE_1 = "/ReportsPA/CUS045_REPORTE_1/ReporteIndicadoresAsociadosNoProgramados_files/Main_Jrxml";

    // CUS 046
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_1 = "/ReportsPA/CUS046_REPORTE_1/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_2 = "/ReportsPA/CUS046_REPORTE_2/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_3 = "/ReportsPA/CUS046_REPORTE_3/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_4 = "/ReportsPA/CUS046_REPORTE_4/main_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS046_REPORTE_6 = "/ReportsPA/CUS046_REPORTE_6/main_files/main_jrxml";

    // CUS 082
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_1 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_1_SUBREPORT1 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia1_files/Subreporte1.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_3 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_3_SUBREPORT1 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia3_files/subreporte3.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_2 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_2_SUBREPORT1 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia2_files/subreporte2.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_4 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS082_REPORTE_4_SUBREPORT1 = "/ReportsPA/ReportesCUS82/ReporteInconsistencia4_files/subreporte5.jrxml";

    // Rutas de Reportes de CUS 136
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1 = "/ReportsPA/ReportesCUS136/Reporte1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1_SUBREPORT10 = "/ReportsPA/ReportesCUS136/Reporte1_files/subreporte10.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2 = "/ReportsPA/ReportesCUS136/Reporte2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2_SUBREPORT1 = "/ReportsPA/ReportesCUS136/Reporte2_files/subreporte1.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2_SUBREPORT2 = "/ReportsPA/ReportesCUS136/Reporte2_files/subreporte2.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3 = "/ReportsPA/ReportesCUS136/Reporte3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3_SUBREPORT3 = "/ReportsPA/ReportesCUS136/Reporte3_files/subreporte3.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3_SUBREPORT4 = "/ReportsPA/ReportesCUS136/Reporte3_files/subreporte4.jrxml";


    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4 = "/ReportsPA/ReportesCUS136/Reporte4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4_SUBREPORT5 = "/ReportsPA/ReportesCUS136/Reporte4_files/subreporte5.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4_SUBREPORT6 = "/ReportsPA/ReportesCUS136/Reporte4_files/subreporte6.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_5 = "/ReportsPA/ReportesCUS136/Reporte5_files/main_jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_6 = "/ReportsPA/ReportesCUS136/Reporte6_files/main_jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7 = "/ReportsPA/ReportesCUS136/Reporte7_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7_SUBREPORT7 = "/ReportsPA/ReportesCUS136/Reporte7_files/subreporte7.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7_SUBREPORT12 = "/ReportsPA/ReportesCUS136/Reporte7_files/subreporte12.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8 = "/ReportsPA/ReportesCUS136/Reporte8_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8_SUBREPORT8 = "/ReportsPA/ReportesCUS136/Reporte8_files/subreporte8.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8_SUBREPORT11 = "/ReportsPA/ReportesCUS136/Reporte8_files/subreporte11.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9 = "/ReportsPA/ReportesCUS136/Reporte9_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9_SUBREPORT9 = "/ReportsPA/ReportesCUS136/Reporte9_files/subreporte9.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_10 = "/ReportsPA/ReportesCUS136/Reporte10_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_10_SUBREPORT10 = "/ReportsPA/ReportesCUS136/Reporte10_files/subreporte10.jrxml";

    // Nombres de Reportes de CUS 136
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_1 = "Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_2 = "Seguimiento de recursos cuya sumatoria total reportada es diferente a la información de presupuesto";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_3 = "Ubicación de la inversión con seguimiento de recursos y sin magnitudes";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_4 = "Ubicación de la inversión con seguimiento de magnitudes y sin recursos";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_5 = "La suma total de los Crps asociados a las actividades del proyecto supera el total del valor del proyecto tanto para valor neto (Compromisos) como para giros";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_6 = "La suma total de los Crps asociados a las actividades del proyecto es inferior al total del valor del proyecto tanto para valor neto (Compromisos) como para giros";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_7 = "Actividades con crps asociados sin información del valor neto ingresado";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_8 = "Actividades con crps asociados sin información del valor giro ingresado";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_9 = "La sumatoria de los recursos de seguimiento de las ubicaciones asociadas a la actividad son superiores o inferiores al total de los recursos de la actividad que fueron asociados a través de Crps. Esto solo para el caso de Alcaldías Locales";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0136_REPORTE_10 = "La magnitud entregada es superior a la magnitud contratada";

    // Rutas de reportes de CUS 137
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1 = "/ReportsPA/ReportesCUS137/Reporte1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1_SUBREPORT1 = "/ReportsPA/ReportesCUS137/Reporte1_files/subreporte1.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1_SUBREPORT2 = "/ReportsPA/ReportesCUS137/Reporte1_files/subreporte2.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1_SUBREPORT3 = "/ReportsPA/ReportesCUS137/Reporte1_files/subreporte3.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2 = "/ReportsPA/ReportesCUS137/Reporte2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2_SUBREPORT4 = "/ReportsPA/ReportesCUS137/Reporte2_files/subreporte4.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2_SUBREPORT5 = "/ReportsPA/ReportesCUS137/Reporte2_files/subreporte5.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2_SUBREPORT6 = "/ReportsPA/ReportesCUS137/Reporte2_files/subreporte6.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3 = "/ReportsPA/ReportesCUS137/Reporte3_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3_SUBREPORT7 = "/ReportsPA/ReportesCUS137/Reporte3_files/subreporte7.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3_SUBREPORT8 = "/ReportsPA/ReportesCUS137/Reporte3_files/subreporte8.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3_SUBREPORT9 = "/ReportsPA/ReportesCUS137/Reporte3_files/subreporte9.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4 = "/ReportsPA/ReportesCUS137/Reporte4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4_SUBREPORT10 = "/ReportsPA/ReportesCUS137/Reporte4_files/subreporte10.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4_SUBREPORT11 = "/ReportsPA/ReportesCUS137/Reporte4_files/subreporte11.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4_SUBREPORT12 = "/ReportsPA/ReportesCUS137/Reporte4_files/subreporte12.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_5 = "cambiar por la ruta de la plantilla";

    // Nombres de reportes de CUS 137
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_1 = "Proyecto de Inversión con grupo etario programado en plan de acción y sin seguimiento";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_2 = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_3 = "Proyecto de Inversión con seguimiento de grupo etario superior al programado en Plan de Acción";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_4 = "Proyecto de Inversión con seguimiento de  grupos/situaciones/condiciones/sectores superior al programado en plan de acción";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0137_REPORTE_5 = "Proyecto de Inversión con grupo etario y/o grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";

    // Rutas de reportes de CUS 138
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_1 = "/ReportsPA/ReportesCUS138/Reporte1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_1_ALCALDIA = "/ReportsPA/ReportesCUS138/ReporteAlcaldia_files/main_jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_2 = "/ReportsPA/ReportesCUS138/Reporte2_files/main_jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_3 = "/ReportsPA/ReportesCUS138/Reporte3_files/main_jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_4 = "/ReportsPA/ReportesCUS138/Reporte4_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_4_SUBREPORT1 = "/ReportsPA/ReportesCUS138/Reporte4_files/subreporte1.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_IP_20_03_SUBREPORT1 = "/reports/ReportesIP/20.03_files/Sub1.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_20_22_HIS_SUBREPORT1 = "/reports/ReportesIP/20.22_HIS_files/Sub1.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_IP_20_22_SUBREPORT1 = "/reports/ReportesIP/20.22_files/Sub1.jrxml";


    // Nombres de reportes de CUS 138
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_1 = "Proyecto de Inversión con grupo etario programado en plan de acción y sin seguimiento";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_2 = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_3 = "Proyecto de Inversión con seguimiento de grupo etario superior al programado en Plan de Acción";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0138_REPORTE_4 = "Proyecto de Inversión con seguimiento de  grupos/situaciones/condiciones/sectores superior al programado en plan de acción";

    // Rutas de reportes de CUS 139
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1 = "/ReportsPA/ReportesCUS139/Reporte1_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1_SUBREPORT1 = "/ReportsPA/ReportesCUS139/Reporte1_files/subreporte1.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1_SUBREPORT2 = "/ReportsPA/ReportesCUS139/Reporte1_files/subreporte2.jrxml";

    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2 = "/ReportsPA/ReportesCUS139/Reporte2_files/main_jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2_SUBREPORT3 = "/ReportsPA/ReportesCUS139/Reporte2_files/subreporte3.jrxml";
    public static final String RUTA_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2_SUBREPORT4 = "/ReportsPA/ReportesCUS139/Reporte2_files/subreporte4.jrxml";

    // Nombres de reportes de CUS 139
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_1 = "Proyecto de Inversión con grupo etario programado en plan de acción y sin seguimiento";
    public static final String NOMBRE_PLANTILLA_REPORTE_PA_CUS0139_REPORTE_2 = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";

    public static final String NOMBRE_PLANTILLA_REPORTE_CONSOLIDADO_ESTADO_APERTURA_CIERRE = "Reporte de PA Estado de Apertura o Cierre de Entidades o Alcaldías Locales";
    public static final String RUTA_PLANTILLA_REPORTE_CONSOLIDADO_ESTADO_APERTURA_CIERRE = "/Reportes_POAI/Estado_apertura_cierre_files/main_jrxml";

    /**
     * Nombres campos validacion PddArmonizacionProy
     */

    public static final String PDD_ARMONIZACION_PROY_ID_ARMONIZA_PROY = "PddArmonizacionProy.idArmonizaProy";
    public static final String PDD_ARMONIZACION_PROY_CONTINUA = "PddArmonizacionProy.continua";
    public static final String PDD_ARMONIZACION_PROY_JUSTIFICACION = "PddArmonizacionProy.justificacion";
    public static final String PDD_ARMONIZACION_PROY_DENOMINACION = "PddArmonizacionProy.denominacion";
    public static final String PDD_ARMONIZACION_PROY_PRESUPUESTO = "PddArmonizacionProy.presupuesto";
    public static final String PDD_ARMONIZACION_PROY_PROY_NUEVO = "PddArmonizacionProy.proyNuevo";
    public static final String PDD_ARMONIZACION_PROY_CODIGO_PROYECTO = "PddArmonizacionProy.codigoProyecto";
    public static final String PDD_ARMONIZACION_PROY_EJECUCION = "PddArmonizacionProy.ejecucion";
    public static final String PDD_ARMONIZACION_PROY_SALDO = "PddArmonizacionProy.saldo";
    public static final String PDD_ARMONIZACION_PROY_ID_ENT_ARMONIZA = "PddArmonizacionProy.idEntArmoniza";
    public static final String PDD_ARMONIZACION_PROY_CODIGO_ENTIDAD = "PddArmonizacionProy.codigoEntidad";

    /**
     * Nombre de campos de la tabla : SPDD_PA_AFS_PLANIFICACION
     */
    public static final String PA_AFS_PLANIFICACION_ID_PLANIFICACION = "PaAfsPlanificacion.idPlanificacion";
    public static final String PA_AFS_PLANIFICACION_ID_LS_TIPO_PLAN = "PaAfsPlanificacion.idLsTipoPlan";
    public static final String PA_AFS_PLANIFICACION_ID_LS_PROCESO = "PaAfsPlanificacion.idLsProceso";
    public static final String PA_AFS_PLANIFICACION_FECHA_REPORTE = "PaAfsPlanificacion.fechaReporte";
    public static final String PA_AFS_PLANIFICACION_VIGENCIA = "PaAfsPlanificacion.vigencia";
    public static final String PA_AFS_PLANIFICACION_CONSECUTIVO = "PaAfsPlanificacion.consecutivo";
    public static final String PA_AFS_PLANIFICACION_ID_PLAN_DESARROLLO = "PaAfsPlanificacion.idPlanDesarrollo";
    public static final String PA_AFS_PLANIFICACION_FECHA_INICIO_EAL = "PaAfsPlanificacion.fechaInicioEal";
    public static final String PA_AFS_PLANIFICACION_HORA_INICIO_EAL = "PaAfsPlanificacion.horaInicioEal";
    public static final String PA_AFS_PLANIFICACION_FECHA_FINAL_EAL = "PaAfsPlanificacion.fechaFinalEal";
    public static final String PA_AFS_PLANIFICACION_HORA_FINAL_EAL = "PaAfsPlanificacion.horaFinalEal";
    public static final String PA_AFS_PLANIFICACION_ALERTA_MEDIA_EAL = "PaAfsPlanificacion.alMediaEal";
    public static final String PA_AFS_PLANIFICACION_ALERTA_ALTA_EAL = "PaAfsPlanificacion.alAltaEal";
    public static final String PA_AFS_PLANIFICACION_FECHA_INICIO_SDP = "PaAfsPlanificacion.fechaInicioSdp";
    public static final String PA_AFS_PLANIFICACION_HORA_INICIO_SDP = "PaAfsPlanificacion.horaInicioSdp";
    public static final String PA_AFS_PLANIFICACION_FECHA_FINAL_SDP = "PaAfsPlanificacion.fechaFinalSdp";
    public static final String PA_AFS_PLANIFICACION_HORA_FINAL_SDP = "PaAfsPlanificacion.horaFinalSdp";
    public static final String PA_AFS_PLANIFICACION_ID_LS_SEGUIMIENTO = "PaAfsPlanificacion.idLsTipoSeguimiento";

    /**
     * Nombre de campos de la tabla : SPDD_PA_TAREA_SEG
     */
    public static final String PA_TAREA_SEG_ID_SEG_TAREA = "PaTareaSeg.idSegTarea";
    public static final String PA_TAREA_SEG_ID_TAREA = "PaTareaSeg.idTarea";
    public static final String PA_TAREA_SEG_MES = "PaTareaSeg.mes";
    public static final String PA_TAREA_SEG_EJECUTADO = "PaTareaSeg.ejecutado";
    public static final String PA_TAREA_SEG_FECHA_CORTE = "PaTareaSeg.fechaCorte";
    public static final String PA_TAREA_SEG_VIGENCIA = "PaTareaSeg.vigencia";

    /**
     * Nombres campos tabla PddMetaProductoSeg
     */

    public static final String PDD_META_PRODUCTO_SEG_RETRASOS = "PddMetaProductoSeg.retrasos";
    public static final String PDD_META_PRODUCTO_SEG_AVANCE = "PddMetaProductoSeg.avance";
    public static final String PDD_META_PRODUCTO_SEG_BENEFICIOS = "PddMetaProductoSeg.beneficios";
    public static final String PDD_META_PRODUCTO_SEG_FECHA_REGISTRO = "PddMetaProductoSeg.fechaRegistro";
    public static final String PDD_META_PRODUCTO_SEG_ID_META_PRODUCTO = "PddMetaProductoSeg.idMetaProducto";

    /**
     * Nombres campos tabla PaActUbiEtario
     */
    public static final String PA_ACT_UBI_ETARIO_ID_PA_ACTIVIDAD = "PaActUbiEtario.idPaActividad";
    public static final String PA_ACT_UBI_ETARIO_ID_ARGUMENTO = "PaActUbiEtario.idArgumento";

    /**
     * Nombres campos validacion PddEntArmonizacion
     */

    public static final String PDD_ENT_ARMONIZACION_ID_ENT_ARMONIZACION = "PddEntArmonizacion.idEntArmoniza";
    public static final String PDD_ENT_ARMONIZACION_CODIGO_ENTIDAD = "PddEntArmonizacion.codigoEntidad";
    public static final String PDD_ENT_ARMONIZACION_ESTADO = "PddEntArmonizacion.estado";
    public static final String PDD_ENT_ARMONIZACION_YEAR_INICIO_PDD_SALIENTE = "PddEntArmonizacion.yearInicioPddSaliente";
    public static final String PDD_ENT_ARMONIZACION_ULTIMA_VIGENCIA_PDD_SALIENTE = "PddEntArmonizacion.ultimaVigenciaPddSaliente";
    public static final String PDD_ENT_ARMONIZACION_ID_PDD = "PddEntArmonizacion.idPlanDesarrollo";
    public static final String PDD_ENT_ARMONIZACION_VALIDACION_RESPONSABLE = "PddEntArmonizacion.validacionResponsable";
    public static final String PDD_ENT_ARMONIZACION_ES_ADMIN_AFS = "PddEntArmonizacion.esAdminAFS";

    /**
     * Mensajes armonizacion 19 ip
     */
    public static final String MENSAJE_MODIFICAR_CONTINUIDAD_Y_JUSTIFICACION_PDD_ARMONIZACION_PROY_CORRECTO = "mensaje_modificar_continuidad_y_justificacion_pdd_armonizacion_proy_correcto";
    public static final String MENSAJE_MODIFICAR_CONTINUIDAD_Y_JUSTIFICACION_PDD_ARMONIZACION_PROY_INCORRECTO = "mensaje_modificar_continuidad_y_justificacion_pdd_armonizacion_proy_incorrecto";
    public static final String MENSAJE_CREAR_PDD_ARMONIZACION_PROY_INCORRECTO = "mensaje_crear_pdd_armonizacion_proy_incorrecto";
    public static final String MENSAJE_CREAR_PDD_ARMONIZACION_PROY_PDD_VIGENTE_NO_ENCONTRADO = "mensaje_crear_pdd_armonizacion_proy_pdd_vigente_no_encontrado";
    public static final String MENSAJE_CREAR_PDD_ARMONIZACION_PROY_ARMONIZACION_ENTIDAD_NO_ENCONTRADA = "mensaje_crear_pdd_armonizacion_proy_armonizacion_entidad_no_encontrada";
    public static final String MENSAJE_CREAR_PDD_ARMONIZACION_PROY_CORRECTO = "mensaje_crear_pdd_armonizacion_proy_correcto";
    public static final String MENSAJE_OBTENER_TODOS_PDD_ARMONIZACION_PROY_POR_ID_ENT_ARMONIZA_Y_CONTINUA_CORRECTO = "mensaje_obtener_todos_pdd_armonizacion_proy_por_id_ent_armoniza_y_continua_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_ARMONIZACION_PROY_CORRECTO = "mensaje_registrar_pdd_armonizacion_proy_correcto";
    public static final String MENSAJE_REGISTRAR_PDD_ARMONIZACION_PROY_INCORRECTO = "mensaje_registrar_pdd_armonizacion_proy_incorrecto";

    public static final String CONSTANTE_NOMBRE_PARAMETRO_GENERAL_FECHA_LIMITE_ARMONIZACION = "FECHA_LIMITE_ARMONIZACION";

    /**
     * Rutas consultas desarrollo GEO
     */

    public static final String CORE_CONTROLLER_CONSULTAR_PA_ACTIVIDAD_ASOCIADA_POR_ID = "/paubicacion/obtener_actividad_asociada_por_id/{id}";
    public static final String CORE_CONTROLLER_CONSULTAR_GEO_TEMATIC_TX = "/paubicacion/consultar_tematic_geo_tx";
    public static final String CORE_CONTROLLER_CONSULTAR_PA_UBICACIONES_INFO_GEO_POR_ID_ACTIVIDAD = "/paubicacion/obtener_ubicaciones_con_info_geo_por_id_actividad/{id}";
    public static final String CORE_CONTROLLER_UBICACION_REGISTRAR_PA_ACT_UBICACION = "/paubicacion/registrar-actividad-ubicacion";
    public static final String CORE_CONTROLLER_UBICACION_ELIMINAR_UBICACION_POR_ACTIVIDAD = "/paubicacion/eliminar_ubicacion_por_actividad/{id}";
    public static final String CORE_CONTROLLER_CONSULTAR_PA_UBICACION_POR_ID = "/paubicacion/obtener_ubicacion_por_id/{id}";
    public static final String CORE_CONTROLLER_UBICACION_MODIFICAR_PA_ACT_UBICACION = "/paubicacion/modificar-actividad-ubicacion";
    public static final String CORE_CONTROLLER_UBICACION_NOTIFICACION_AGREGAR_UBICACION = "/paubicacion/agregar_notificacion_ubicacion";
    public static final String CORE_CONTROLLER_UBICACION_NOTIFICACION_RECHAZAR_UBICACION = "/paubicacion/rechazar_notificacion_ubicacion";
    public static final String CORE_CONTROLLER_CONSULTA_GEO = "/paubicacion/consulta_geo";
    public static final String CORE_CONTROLLER_CARGAR_META_PLAN = "/paubicacion/cargar_meta_plan";

    /**
     * Servicios singleton guardar, consultar y eliminar usuario
     */
    public static final String CORE_CONTROLLER_UBICACION_GUARDAR_USUARIO_SINGLETON = "/paubicacion/guardar_usuario_singleton";
    public static final String CORE_CONTROLLER_UBICACION_CONSULTAR_ELIMINAR_USUARIO_SINGLETON = "/paubicacion/consultar_eliminar_usuario_singleton";

    /**
     * Mensajes respuesa servicios GEO
     */
    public static final String MENSAJE_OBTENER_TEMATIC_ALL_INCORRECTO = "mensaje_obtener_tematic_all_incorrecto";
    public static final String MENSAJE_OBTENER_TEMATIC_ALL_CORRECTO = "mensaje_obtener_tematic_all_correcto";
    public static final String MENSAJE_ACTIVIDAD_NO_EXISTENTE_REGISTRO_UBICACION = "mensaje_actividad_no_existente_registro_ubicacion";
    public static final String MENSAJE_REGISTRAR_UBICACION_ACTIVIDAD_ASOCIADA_INCORRECTO = "mensaje_registrar_ubicacion_actividad_asociada_incorrecto";
    public static final String MENSAJE_REGISTRAR_UBICACION_ACTIVIDAD_ASOCIADA_CORRECTO = "mensaje_registrar_ubicacion_actividad_asociada_correcto";
    public static final String MENSAJE_ERROR_ELIMINAR_UBICACION_CONTIENE_ASOCICIONES = "mensaje_error_eliminar_ubicacion_contiene_asociaciones";

    public static final String MENSAJE_REGISTRAR_PAACTUBISEGMAGVIG_CORRECTO = "mensaje_registrar_paactubisegmagvig_correcto";
    public static final String MENSAJE_MODIFICAR_PAACTUBISEGMAGVIG_CORRECTO = "mensaje_modificar_paactubisegmagvig_correcto";

    /**
     * Mensaje respuesta de PaAfsPlanValidacion
     */
    public static final String MENSAJE_CREAR_PA_AFS_PLAN_VALIDACION_CORRECTO = "mensaje_crear_pa_afs_plan_validacion_correcto";
    public static final String MENSAJE_MODIFICAR_PA_AFS_PLAN_VALIDACION_CORRECTO = "mensaje_modificar_pa_afs_plan_validacion_correcto";

    /**
     * Mensaje modificación de recurso y Magnitud en desagregacion PA
     */
    public static final String MENSAJE_PA_ACT_UBI_REGISTRO_DESAGREGACION_MAGNITUD_RECURSO_CORRECTO = "mensaje_pa_act_ubi_registro_desagregacion_magnitud_recurso_correcto";
    public static final String MENSAJE_PA_ACT_UBI_REGISTRO_INCONSISTENCIA_DESAGREGACION_MAGNITUD_RECURSO = "mensaje_pa_act_ubi_registro_inconsistencia_desagregacion_magnitud_recurso";
    public static final String MENSAJE_CREAR_PA_AFS_POAI_CORRECTO = "mensaje_registrar_poai_correctamente";
    public static final String MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO = "mensaje_editar_poai_correctamente";

    public static final String MENSAJE_CREAR_PA_CRP_CORRECTO = "mensaje_registrar_pa_crp_correctamente";
    public static final String MENSAJE_CREAR_PA_CRP_INCORRECTO = "mensaje_registrar_pa_crp_incorrectamente";

    public static final String MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_CORRECTO = "mensaje_registrar_pa_crp_actividad_seg_correctamente";
    public static final String MENSAJE_CREAR_PA_IND_SEG_DECRE_INCORRECTO = "mensaje_registrar_pa_ind_seg_decre_incorrecto";
    public static final String MENSAJE_CREAR_PA_IND_SEG_CRE_INCORRECTO = "mensaje_registrar_pa_ind_seg_cre_incorrecto";
    public static final String MENSAJE_CREAR_PA_IND_SEG_SUM_CONST_INCORRECTO = "mensaje_registrar_pa_ind_seg_sumconst_incorrecto";
    public static final String MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_INCORRECTO = "mensaje_registrar_pa_crp_actividad_seg_incorrectamente";
    public static final String MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_CORRECTO = "mensaje_registrar_pa_act_ubi_seg_cond_correctamente";
    public static final String MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_INCORRECTO = "mensaje_registrar_pa_act_ubi_seg_cond_incorrectamente";
    public static final String MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_YA_EXISTE = "mensaje_registrar_pa_act_ubi_seg_cond_ya_existe";
    public static final String MENSAJE_CREAR_PA_ACT_UBI_SEG_COND_MAYOR_ATENDIDA = "mensaje_registrar_pa_act_ubi_seg_cond_mayor_atendida";
    public static final String MENSAJE_CREAR_PA_TAREA_SEG_CORRECTO = "mensaje_registrar_pa_tarea_seg_correctamente";
    public static final String MENSAJE_CREAR_PA_TAREA_SEG_INCORRECTO = "mensaje_registrar_pa_tarea_seg_incorrectamente";

    public static final String MENSAJE_ELIMINAR_PA_AFS_POAI_CUOTA_GLOBAL = "mensaje_eliminar_pa__afs_cuota_global";
    public static final String MENSAJE_ELIMINAR_PA_AFS_POAI_CUOTA_GLOBAL_TIENE_NIVELES_INFERIORES = "mensaje_eliminar_pa_afs_poai_cuota_global_tiene_niveles_inferiores";

    public static final String MENSAJE_ELIMINAR_PA_ACT_UBI_SEG_COND_CORRECTO = "mensaje_eliminar_pa_act_ubi_seg_cond_correcto";

    public static final String MENSAJE_COPIAR_INDICADORES_PA_CORRECTAMENTE = "mensaje_copiar_indicadores_pa_correctamente";

    public static final String MENSAJE_VALIDACION_SIN_POTOBRA_DE_POT_VIGENTE_ASOCIADAS_A_ENTIDAD = "mensaje_validacion_sin_potobra_de_pot_vigente_asociadas_a_entidad";
    public static final String MENSAJE_VALIDACION_CON_POTOBRA_DE_POT_VIGENTE_ASOCIADAS_A_ENTIDAD = "mensaje_validacion_con_potobra_de_pot_vigente_asociadas_a_entidad";

    public static final String MENSAJE_VALIDACION_INCONSISTENCIAS_NO_VALIDAS = "mensaje_validacion_inconsistencias_no_validas";
    public static final String MENSAJE_VALIDACION_INCONSISTENCIAS_VALIDAS = "mensaje_validacion_inconsistencias_validas";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR_REPROGRAMACION = "/paprogramacion/consultar_mp_indicador_reprogramacion";
    public static final String CORE_CONTROLLER_PAPROGRAMACION_CONSULTAR_MP_INDICADOR_SEGUIMIENTO = "/paprogramacion/consultar_mp_indicador_seguimiento";
    public static final Long ID_OPCION_TODAS_LAS_UPR = -2L;
    public static final String STRING_OPCION_TODAS_LAS_UPR = "Todas Las UPR";
    public static final Long ID_OPCION_TODAS_LAS_UPZ = -3L;
    public static final String STRING_OPCION_TODAS_LAS_UPZ = "Todas Las UPZ";

    /**
     * Rutas del controller para seguimiento
     */
    public static final String CORE_CONTROLLER_SEGUIMIENTO_CONSULTAR_SEGUIMIENTO_POBLACION_POR_ID_PA_UBICACION = "/seguimiento/consultar_seguimiento_poblacion/{idPaUbicacion}";

    public static final String MENSAJE_CONSULTAR_SEGUIMIENTO_POBLACION_POR_ID_UBICACION = "mensaje_consultar_seguimiento_poblacion_por_id_ubicacion";
    public static final String MENSAJE_ERROR_CONSULTAR_SEGUIMIENTO_POBLACION_POR_ID_UBICACION = "mensaje_error_consultar_seguimiento_poblacion_por_id_ubicacion";

    public static final String EVENTO_PA_CREAR_ACT_UBI_SEG_COND = "PA_CREAR_ACT_UBI_SEG_COND";

    public static final String EVENTO_PA_ELIMINAR_ACT_UBI_SEG_COND = "PA_ELIMINAR_ACT_UBI_SEG_COND";

    public static final String MENSAJE_VALIDACION_VIGENCIA_SELECCIONADA_NO_CORRESPONDE_A_PRIMER_ANIO = "mensaje_validacion_vigencia_seleccionada_no_corresponde_a_primer_anio";

    /* Resportes IP Fernando D Manjarrés P */
//	public static final String CORE_CONTROLLER_IPPLANDISTRITAL_POTS = "/ipplandistrital/obtener_pots_repo_ip";
//	public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PROGRAMAS_GOBIERNO = "/ipplandistrital/obtener_programas_gobierno_repo_ip";
//	public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VERSIONES = "/ipplandistrital/obtener_versiones_repo_ip";
//	public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NIVELES = "/ipplandistrital/obtener_niveles_repo_ip";
//	public static final String CORE_CONTROLLER_IPPLANDISTRITAL_COMPONENTES = "/ipplandistrital/obtener_componentes_repo_ip";
//	public static final String CORE_CONTROLLER_IPPLANDISTRITAL_SECTORES = "/ipplandistrital/obtener_sectores_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PDDS_X_POT = "/ipplandistrital/obtener_pdds_x_pot_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_X_POT = "/ipplandistrital/obtener_entidades_x_pot_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_FECHA_CORTE = "/ipplandistrital/obtener_fecha_corte_repo_ip";

    public static final String CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_DISTRITAL = "/ipplandistrital/get-pa-select-seguimiento-distrital/{pdd}/{vigencia}";

    public static final String CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_PDD_CODIGO_ENTIDAD = "/ipplandistrital/get-pa-select-seguimiento-por-pdd-codigoEntidad/{pdd}/{codigoEntidad}";

    public static final String CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_DISTRITAL_PDD_CODIGO_ENTIDAD = "/ipplandistrital/get-pa-select-seguimiento-distrital-por-pdd-codigoEntidad/{pdd}/{codigoEntidad}";
    public static final String CORE_CONTROLLER_FECHA_CORTE_PAFS_SEGUIMIENTO_LOCAL = "/ipplandistrital/get-pa-select-seguimiento-local/{pdd}/{vigencia}/{esAlcaldia}";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PDDE_X_PDDS = "/ipplandistrital/obtener_pdde_x_pdds_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ATRIB_X_NVL = "/ipplandistrital/obtener_atrib_x_nvl_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NVL1_REPO19 = "/ipplandistrital/obtener_nvl1_repo19_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NVL2_REPO19 = "/ipplandistrital/obtener_nvl2_repo19_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NVL8_REPO19 = "/ipplandistrital/obtener_nvl8_repo19_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO21 = "/ipplandistrital/obtener_entidades_repo21_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO23 = "/ipplandistrital/obtener_entidades_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_TEMAS_REPO21 = "/ipplandistrital/obtener_temas_repo21_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_SUBTEMAS_REPO21 = "/ipplandistrital/obtener_subtemas_repo21_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_UBICACIONES_REPO21 = "/ipplandistrital/obtener_ubicaciones_repo21_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VIGENCIAS_REPO22 = "/ipplandistrital/obtener_vigencias_repo22_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NIVEL2_X_PDD_REPO23 = "/ipplandistrital/obtener_nivel2_x_pdd_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_REGION_REPO23 = "/ipplandistrital/obtener_region_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OCAD_REPO23 = "/ipplandistrital/obtener_ocad_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_BPIN_REPO23 = "/ipplandistrital/obtener_bpin_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PROY_REPO23 = "/ipplandistrital/obtener_proy_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_SECTOR_REPO23 = "/ipplandistrital/obtener_sector_repo23_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_INDICADOR_REPO24 = "/ipplandistrital/obtener_indicador_repo24_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VIGENCIAS_REPO25 = "/ipplandistrital/obtener_vigencias_repo25_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_NIVEL3_REPO26 = "/ipplandistrital/obtener_nivel3_repo26_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PDDS_REPO20 = "/ipplandistrital/obtener_pdd_saliente_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_PDDE_REPO20 = "/ipplandistrital/obtener_pdd_entrante_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ENTIDADES_REPO20 = "/ipplandistrital/obtener_entidades_repo20_repo_ip";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_INSERTAR_ENTIDADES_TEMP = "/ipplandistrital/insertar_entidades_temp";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_ELIMINAR_ENTIDADES_TEMP = "/ipplandistrital/eliminar_entidades_temp";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO = "/ipplandistrital/validar-fecha-ingreso";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_VALIDAR_FECHA_INGRESO_SIN_ENTIDAD = "/ipplandistrital/validar-fecha-ingreso_sin_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA = "/ipplandistrital/obtener-planificacion-valida";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA_FECHAS = "/ipplandistrital/obtener-planificacion-valida-fechas";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_VALIDA_SIN_ENTIDAD = "/ipplandistrital/obtener-planificacion-valida_sin_entidad";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLANIFICACION_ANTERIOR = "/ipplandistrital/obtener-planificacion-anterior";
    public static final String CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_PLAN_VALIDACION_ANTERIOR = "/ipplandistrital/obtener-plan-apertura-anterior";
    /* Resportes IP Fernando D Manjarrés P */

    public static final Long PLAN_ACCION_PROGRAMACION = 513l;
    public static final Long PLAN_ACCION_REPROGRAMACION = 514l;
    public static final Long PLAN_ACCION_ACTUALIZACION = 515l;
    public static final Long PLAN_ACCION_SEGUIMIENTO = 516l;
    public static final Long PLAN_ACCION_POAI = 544l;

    public static final String MENSAJE_ERROR_TIEMPO_PLAN_ACCION = "mensaje_error_tiempos_plan_accion";

    public static final int CODIGO_ERROR_PLAN_ACCION = 600;

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ACTIVIDAD_ASOCIADA_POR_ID = "/paprogramacion/obtener_actividad_asociada_por_id/{idPaActividad}";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_REPORTE = "mensaje_validacion_pa_afs_planificacion_fecha_reporte";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_EAL = "mensaje_validacion_pa_afs_planificacion_fecha_inicio_eal";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_EAL = "mensaje_validacion_pa_afs_planificacion_fecha_final_eal";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_SDP = "mensaje_validacion_pa_afs_planificacion_fecha_inicio_sdp";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_SDP = "mensaje_validacion_pa_afs_planificacion_fecha_final_sdp";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_SOLAPAMIENTO_LOCAL = "mensaje_validacion_pa_afs_planificacion_solapamiento_local";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_SOLAPAMIENTO_DISTRITAL = "mensaje_validacion_pa_afs_planificacion_solapamiento_distrital";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTA_MEDIA_AEL = "mensaje_validacion_pa_afs_planificacion_alerta_media";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTA_ALTA_AEL = "mensaje_validacion_pa_afs_planificacion_alerta_alta";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_N2 = "mensaje_validacion_pa_afs_planificacion_fecha_inicio_n2";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_N2 = "mensaje_validacion_pa_afs_planificacion_fecha_fin_n2";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTAS_MEDIA_N2 = "mensaje_validacion_pa_afs_planificacion_alerta_media_n2";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTAS_ALTA_N2 = "mensaje_validacion_pa_afs_planificacion_alerta_alta_n2";
    public static final String MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_SOLAPAMIENTO_PROG_REPROG = "mensaje_validacion_pa_afs_planificacion_solapamiento_prog_reprog";

    public static final String ROL_PROFESIONAL_SPDD = "SPDD_PROFESIONAL";
    public static final String ROL_ADMINISTRADOR_AFS = "SPDD_ADMIN_AFS";
    public static final String ROL_GERENCIA_N2 = "SPDD_GERENCIAN2_PDD";

    public static final String REGLA_IP_ESTADO_VALIDADO = "IP_ESTADO_VALIDADO";
    public static final String REGLA_IP_ESTADO_DEVUELTO = "IP_ESTADO_DEVUELTO";

    public static final String MENSAJE_ERROR_TIEMPO_DEVOLUCION_PLAN_ACCION = "mensaje_error_devolucion_plan_accion";

    /**
     * Mensaje de retorno en caso de que el usuario no tenga permisos para modificar datos de ninguna entidad
     */
    public static final String MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS = "mensaje_no_tiene_permisos_modificar_datos";
    public static final String MENSAJE_NO_TIENE_PERMISOS_MODIFICAR_DATOS_ENTIDAD = "mensaje_no_tiene_permisos_modificar_datos_entidad";

    /**
     * Rutas Controller PaIndSeguimiento
     */
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR = "/seguimiento/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/{id}/{idPlanValidacionAnterior}/{vigencia}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_TODOS_PA_INDICADOR_ANUALIZA_POR_ID_PA_INDICADOR_ALCALDIA = "/seguimiento/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador_alcaldia/{id}/{vigencia}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_PDD_POR_ID = "/seguimiento/obtener_pdd_por_id/{id}/{vigencia}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_INDICADOR_ID_VIGENCIA = "/seguimiento/obtener_seguimiento_indicador/{id}/{vigencia}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_CONSULTAR_DEVOLUCION = "/seguimiento/consultar-devolucion/{codigoEntidad}/{idIndicador}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_INDICADOR_ID_VIGENCIA_ALCALDIA = "/seguimiento/obtener_seguimiento_indicador_alcaldia/{id}/{vigencia}/{idPlanValidacionAnterior}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_UBICACION_MAGNITUD_ENTREGADA = "/seguimiento/obtener_seguimiento_ubicacion_magnitud_entregada/{idMetaPlan}/{vigencia}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_ACTUALIZAR_ESTADO_INDICADOR = "/seguimiento/actualizar_seguimiento_indicador_por_finalizado/{idPaIndicador}";

    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_SEG_IND_POR_ID_INDICADOR_Y_FECHA_REPORTE = "/seguimiento/obtener_seg_ind_por_idIndicador/{id}/{idValidacion}/{idPlanValidacionAnterior}";

    /**
     * Consultar asociaciones a CodLimit
     */
    public static final String CORE_CONTROLLER_UBICACION_INVERSION_TIENE_ASOCIACIONES_CODLIMIT_PA = "/bpproyinv/tiene_asociaciones_codlimit_pa/{codLimit}";
    public static final String MENSAJE_TIENE_ASOCIACIONES_CODLIMIT_PA = "mensaje_tiene_asociaciones_codlimit_pa";
    public static final String CORE_CONTROLLER_TOKEN_ARCGIS = "/token_arcgis";

    /**
     * Momentos de inconsistencias por módulo

    public static final Long MOMENTO_PROGRAMACION = 1L;
    public static final Long MOMENTO_PROGRAMACION_EXCLUSIVO = 2L;
    public static final Long MOMENTO_REPROGRAMACION = 3L;
    public static final Long MOMENTO_REPROGRAMACION_EXCLUSIVO = 4L;
    */
    public static final Long MOMENTO_PROGRAMACION = 1L;
    public static final Long MOMENTO_RE_PROGRAMACION = 2L;
    public static final Long MOMENTO_ACTUALIZACION = 3L;

    public static final Integer ESTADO_DEVOLUCION_DILIGENCIADA_BUZON = 2;

    /* Filtros nuevos reportes */
    /* Ubicación de la inversión */
    public static final String CORE_CONTROLLER_PAREPORTE_GET_ALL_PA_SELECT_PDD = "/pareporte/get_pa_all_select_pdd";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_VERSION = "/pareporte/get-pa-select-version";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_PDD_POR_FILTROS = "/seguimiento/filtro-fecha-reporte/{id}/{vigencia}/{idLsProceso}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_FILTRO_FECHA_TODOS = "/seguimiento/filtro-fecha-todos/{id}/{idLsProceso}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD = "/pareporte/get-pa-select-entidades/{idArgumento}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_PLANIFICACION_VIGENTE_POAI = "/pareporte/planificaciones_vigentes_poai/{codigoEntidad}/{anio}";

    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_ULTIMA_VERSION = "/pareporte/get-pa-select-entidades_ultima_version/{idArgumento}";
    public static final String CORE_CONTROLLER_SEGUIMIENTO_OBTENER_ALL_PLANIFICACION = "/seguimiento/obtener-planificacion-idPlanDesarrollo/{id}";

    /* Temas transversale */
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_TEMA_TRANSVERSAL = "pareporte/get-pa-select-temaTransversal/{idPlanDesarrollo}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_TRANSVERSAL = "pareporte/get-pa-select-entidadTransversal/{idTema}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_TRANSVERSAL_SEG = "pareporte/get-pa-select-entidadTransversal-seg/{idTema}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_ENTIDAD_IDTEMA = "pareporte/get-pa-select-transversal-idTema/{idTema}";

    /* Población por entidad */
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_GRUPO_ETARIO = "pareporte/get-pa-select-grupoEtario/{idProyectoInversion}";

    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_SELECT_GRUPO_ETARIO_ID_LS_ETARIO = "pareporte/get-pa-select-grupoEtario-idlsetario/{idProyectoInversion}/{idLsEtario}";

    /* Reporte por equipamiento */
    public static final String CORE_CONTROLLER_PAREPORTE_GET_EQUIPAMIENTO_PLAN_DESARROLLO = "pareporte/get-pa-select-equipamientoIdPlanDesarrollo/{idPlanDesarrollo}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_ENTIDAD_EQUIPAMIENTO_PLANIFICACION = "/pareporte/get-pa-select-entidadEquipamientoPlanificacion";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_ENTIDAD_ID_EQUIPAMIENTO = "/pareporte/get-pa-select-entidadIdEquipamiento";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_VERSION_REPORTES = "pareporte/get-pa-version-reportes/{idArgumento}/{idPlanificacion}/{codigoEntidad}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_VERSION_ID_PLANIFICACION = "pareporte/get-pa-version-reportes-idPlanificacion/{idArgumento}/{idPlanificacion}";

    /* REPORTES IP 20.22 */

    public static final String CORE_CONTROLLER_IPREPORTE_GET_VERSION_ID_PLANIFICACION = "reportes/ip/get-ip-version-reportes-idPlanificacion/{idPlanificacion}";

    //Vista V_PLANIFICACION
    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_TIPO_VALIDACION_CODIGO_PLAN_VIGENCIA_SV = "/pareporte/get-pa-vtipo-validacion/";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_VALIDACION_CODIGO_PLAN_VIGENCIA_SV = "/pareporte/get-pa-validacion-planificacion";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_TIPO_VALIDACION_CODIGO_PLAN_VIGENCIA_PDD_ENTIDAD_SV = "/pareporte/get-pa-vtipo-validacion_pdd_entidad/";


    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_ENTIDAD_CODIGO_PLAN_VIGENCIA = "/pareporte/get-pa-vplanificacion-entidad/{codigoEntidad}/{idPlanDesarrollo}/{vigencia}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_ENTIDAD_CODIGO_PLAN = "/pareporte/get-pa-vplanificacion-entidad-plan/{codigoEntidad}/{idPlanDesarrollo}";

    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION = "/pareporte/get-pa-vplanificacion-version-validacion/{codigoEntidad}/{idPlanDesarrollo}/{idLsProceso}/{vigencia}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION_ENTIDAD_PDD_SV = "/pareporte/get-pa-vplanificacion-version-validacion-entidad-pdd/{codigoEntidad}/{idPlanDesarrollo}/{idPlanificacion}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION_ENTIDAD_PDD_RP_SV = "/pareporte/get-pa-vplanificacion-version-validacion-reporgramacion-entidad-pdd/{codigoEntidad}/{idPlanDesarrollo}/{idPlanificacion}";

    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_VERSION_VALIDACION_SEGUIMIENTO = "/pareporte/get-pa-vplanificacion-version-validacion-seguimiento/{codigoEntidad}/{idPlanDesarrollo}/{idLsProceso}/{vigencia}";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_V_PLANIFICAION_APERTURA = "/pareporte/get-pa-vplanificacion-apertura";
    /* Resportes PA Fernando D Manjarrés P */
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_PDD = "/pareporte/get_pa_ci_select_pdd";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_ANIO = "/pareporte/get_pa_ci_select_anio";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_VERSION = "/pareporte/get_pa_ci_select_version";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_FECHA = "/pareporte/get_pa_ci_select_fecha";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_ENTIDAD = "/pareporte/get_pa_ci_select_entidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_SECTOR = "/pareporte/get_pa_ci_select_sector";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_NIVEL1 = "/pareporte/get_pa_ci_select_nivel1";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_CI_SELECT_NIVEL2 = "/pareporte/get_pa_ci_select_nivel2";
    /*====================== UI ======================*/
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_TEMAT = "/pareporte/get_pa_ui_select_temat";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_POLITICA = "/pareporte/get_pa_ui_select_politica";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_PROYECTO = "/pareporte/get_pa_ui_select_proyecto";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_ETARIO = "/pareporte/get_pa_ui_select_etario";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_CONDICIONES = "/pareporte/get_pa_ui_select_condiciones";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_LOCALIZACION = "/pareporte/get_pa_ui_select_localizacion";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_LOCALIDAD = "/pareporte/get_pa_ui_select_localidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_UPZ = "/pareporte/get_pa_ui_select_upz";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_UPR = "/pareporte/get_pa_ui_select_upr";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_DEPARTAMENTO = "/pareporte/get_pa_ui_select_departamento";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_MUNICIPIO = "/pareporte/get_pa_ui_select_municipio";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_NIVEL = "/pareporte/get_pa_ui_select_nivel";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_NIVELV = "/pareporte/get_pa_ui_select_nivelv";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_PA_UI_SELECT_METAP = "/pareporte/get_pa_ui_select_metap";

    /* Junior Bonilla - Savne SAS - Resportes*/
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_LOCATIONS_ID = "/pareporte/get_pa_ui_locations_id";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_LOCATIONS_TYPE_CODES = "/pareporte/get_pa_ui_locations_type_code";

    /*====================== CRP ======================*/
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_PDD = "/pareporte/get_pa_crp_select_pdd";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_ENTIDAD = "/pareporte/get_pa_crp_select_entidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CRP_VALIDATE_PDD_PARAMS = "/pareporte/get_pa_crp_validate_pdd_param";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CRP_SELECT_PROJECT = "/pareporte/get_pa_crp_select_project";

    /*====================== POAI ======================*/
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ANIO = "/pareporte/get_pa_poai_select_anio";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ENTIDAD = "/pareporte/get_pa_poai_select_entidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_LOCALIDAD = "/pareporte/get_pa_poai_select_localidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_VALIDATE_ENTIDAD = "/pareporte/get_pa_poai_select_valid_entity";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UPZ = "/pareporte/get_pa_poai_select_upz";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UPR = "/pareporte/get_pa_poai_select_upr";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_DEPARTAMENTO = "/pareporte/get_pa_poai_select_departamento";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_MUNICIPIO = "/pareporte/get_pa_poai_select_municipio";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_UBICACIONES_ID = "/pareporte/get_pa_poai_select_ubications_id";

    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_PROYECTO = "/pareporte/get_pa_poai_select_proyecto";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_SECTOR = "/pareporte/get_pa_poai_select_sector";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_ENTIDAD_SEC = "/pareporte/get_pa_poai_select_entidad_sec";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_NIVEL1 = "/pareporte/get_pa_poai_select_nivel1";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_POAI_SELECT_NIVEL2 = "/pareporte/get_pa_poai_select_nivel2";
    /*====================== IA ======================*/
    public static final String CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_VERSION = "/pareporte/get_pa_ia_select_version";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_FECHA = "/pareporte/get_pa_ia_select_fecha";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_ENTIDAD = "/pareporte/get_pa_ia_select_entidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_PROYECTO = "/pareporte/get_pa_ia_select_proyecto";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_TIPO = "/pareporte/get_pa_ia_select_tipo";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_IA_SELECT_DATE_BY_PLAN = "/pareporte/get_pa_ia_select_date_by_plan";
    /*====================== CG ======================*/
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_VERSION = "/pareporte/get_pa_cg_select_version";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_FECHA = "/pareporte/get_pa_cg_select_fecha";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_ENTIDAD = "/pareporte/get_pa_cg_select_entidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_NIVEL1 = "/pareporte/get_pa_cg_select_nivel1";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_NIVEL2 = "/pareporte/get_pa_cg_select_nivel2";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_SECTOR = "/pareporte/get_pa_cg_select_sector";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_ALCALDIA = "/pareporte/get_pa_cg_select_alcaldia";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_LINEA_INVERSION = "/pareporte/get_pa_cg_select_linea_inversion";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_EQUIPAMIENTO = "/pareporte/get_pa_ui_select_equipamiento";

    public static final String CORE_CONTROLLER_PAREPORTE_GET_CG_SELECT_VALID_ESTATE_PLANIFICACION = "/pareporte/get_pa_cg_select_validate_planification";
    //*********************Reportes PA CT*********************
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_PROYECTO = "/pareporte/get_pa_ct_select_proyecto";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL1 = "/pareporte/get_pa_ct_select_nivel1";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL2 = "/pareporte/get_pa_ct_select_nivel2";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_NIVEL3 = "/pareporte/get_pa_ct_select_nivel3";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_CT_SELECT_PDD_NIVELES = "/pareporte/get_pa_ct_select_pdd_niveles";
    //*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_ENTIDAD = "/pareporte/get_pa_ui_select_entidad";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_PROYECTO = "/pareporte/get_pa_ui_select_proyectos";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_METAS = "/pareporte/get_pa_ui_select_metas";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL3 = "/pareporte/get_pa_ui_select_nivel3";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL4 = "/pareporte/get_pa_ui_select_nivel4";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL5 = "/pareporte/get_pa_ui_select_nivel5";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL6 = "/pareporte/get_pa_ui_select_nivel6";
    public static final String CORE_CONTROLLER_PAREPORTE_GET_UI_SELECT_NIVEL7 = "/pareporte/get_pa_ui_select_nivel7";



    /* Resportes PA Fernando D Manjarrés P */

    /**
     * Mensajes servicios singleton al agregar ubicación
     */
    public static final String MENSAJE_USUARIO_GUARDADO_SINGLETON = "mensaje_usuario_guardado_singleton";
    public static final String MENSAJE_USUARIO_NO_ENCONTRADO_SINGLETON = "mensaje_usuario_no_encontrado_singleton";
    public static final String MENSAJE_USUARIO_ENCONTRADO_SINGLETON = "mensaje_usuario_encontrado_singleton";
    public static final String MENSAJE_CUOTA_POAI_INCORRECTO_MILES = "mensaje_cuota_poai_incorrecto_miles";

    public static final String CORE_CONTROLLER_INCONSISTENCIAS_REGISTRAR_INCONSISTENCIAS_SEGUIMIENTO = "/paprogramacion/registrarInconsistenciasSeguimiento";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_CONSULTAR_PENDIENTES_VALIDACION = "/paseguimiento/consultarPlanPendienteValidacion";
    public static final String CORE_CONTROLLER_PASEGUIMIENTO_VALIDAR_SEGUIMIENTO = "/paseguimiento/validarSeguimientoSDP";

    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS136 = "Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS136 = "Seguimiento de recursos cuya sumatoria total reportada es diferente a la información de presupuesto";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_3_CUS136 = "Ubicación de la inversión con seguimiento de recursos y sin magnitudes sin observaciones";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_4_CUS136 = "Ubicación de la inversión con seguimiento de magnitudes y sin recursos y sin observaciones";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_5_CUS136 = "La suma total de los Crps asociados a las actividades del proyecto supera el total del valor del proyecto tanto para valor neto (Compromisos) como para giros.";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_6_CUS136 = "La suma total de los Crps asociados a las actividades del proyecto es inferior al total del valor del proyecto tanto para valor neto (Compromisos) como para giros.";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_7_CUS136 = "CRP Asociado sin valor neto.";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_8_CUS136 = "CRP Asociado sin valor de giro.";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_9_CUS136 = "La sumatoria de los recursos de seguimiento de las ubicaciones asociadas a la actividad son superiores o inferiores al total de los recursos de la actividad que fueron asociados a través de Crps";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_10_CUS136 = "La magnitud entregada es superior a la magnitud contratada";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS137 = "Proyecto de Inversión con grupo etario programado en plan de acción y sin seguimiento";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS137 = "Proyecto de Inversión con grupos/situaciones/condiciones/sectores programado en plan de acción y sin seguimiento";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_3_CUS137 = "Proyecto de Inversión con seguimiento de grupo etario superior al programado en Plan de Acción";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_4_CUS137 = "Proyecto de Inversión con seguimiento de  grupos/situaciones/condiciones/sectores superior al programado en plan de acción";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS138 = "Indicadores a los cuales no se les reporto ejecución";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS138 = "Indicadores a los cuales no se les reportó Avances y/o logros";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_3_CUS138 = "Inconsistencia Indicadores que no se le reportó retrasos y soluciones";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_4_CUS138 = "Inconsistencia Indicador con línea base cuyo seguimiento es inferior a la línea base";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_1_CUS139 = "Cronograma de tareas sin reporte de seguimiento";
    public static final String INCONSISTENCIAS_PA_SEG_REPORTE_2_CUS139 = "Cronograma de tareas con reporte acumulado superior al 100%";

    /**
     * Constante para notificaciones manuales
     */
    public static final String CONFIGURACION_MENSAJE_MANUAL = "MENSAJE_NOTIFICACION_MANUAL";

    public static final String CONSULTAR_PROYECTO_INVERSION_REPORTES_PA = "/pareportes/obtenerProyectosInversion";
    public static final String CONSULTAR_UBI_DETALLE_DEPARTAMENTOS = "/pareportes/obtenerUbiDetalleDepartamentos";
    public static final String CONSULTAR_UBI_DETALLE_CIUDADES = "/pareportes/obtenerUbiDetalleCiudades/{codDepartamento}";
    public static final String CONSULTAR_POLITICA_PUBLICA_PLAN_DESARROLLO = "/pareportes/obtenerPoliticaPublicaPorPlanDesarrollo/{idPlanDesarrollo}";
    public static final String CONSULTAR_UPZ_VISTA_UBICACION = "/pareportes/obtenerUpzVistaUbicacion/{nombreLoc}";
    public static final String CONSULTAR_UPR_VISTA_UBICACION = "/pareportes/obtenerUprVistaUbicacion/{nombreLoc}";

    public static final String PETICION_CONSULTAR_UPZ_VISTA_UBICACION = "/pareportes/obtenerUpzVistaUbicacion";
    public static final String PETICION_CONSULTAR_UPR_VISTA_UBICACION = "/pareportes/obtenerUprVistaUbicacion";
    public static final String CONSULTAR_ENTIDADES_SECTOR = "/pareportes/obtenerEntidadesPorSector/{version}/{idPlanificacion}/{codSector}";
    public static final String CONSULTAR_LOCALIDADES_REPORTES_PA = "/pareportes/obtenerLocalidades";

    public static final String CONSULTAR_ENTIDADES_SECTOR_ULTIMA_VERSION = "/pareportes/obtenerEntidadesPorSectorUltimaVersion/{version}/{codSector}";

    public static final String CONSULTAR_LOCALIDADES_EVW = "/pareportes/consultarLocalidadesEVW";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODOS_REGISTROS_ENTIDADES_ALCALDIAS_EQUIPAMIENTO = "/administracion/obtener_todos_registros_de_entidades_alcaldias-por-equipamiento";
    public static final String CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_TODAS_ENTIDADES_DISTRITALES_POR_EQUIPAMIENTO = "/administracion/obtener_todas_entidades_distritales_por_equipamiento";
    public static final String OBTENER_CONDICION_POBLACIONAL_POR_ID_POBLACION = "/pareportes/obtenerCondicionPoblacionPorIdPoblacion";
    public static final String OBTENER_ARGUMENTO_CONDICION_POBLACIONAL_POR_ID_POBLACION = "/pareportes/obtenerLSCondicionPoblacionPorIdPoblacion";
    public static final String OBTENER_PROYECTOS_HISTORICOS_UBICACION_DE_LA_INVERSION = "/pareportes/obtenerProyectosHistoricosUbicacionDeLaInversion";

    //Constantes varias
    public static final String ATTRIBUTE_MODAL_PROYECTO = "proyecto";
    public static final String HEADER_AUTHORIZATION = "Authorization";

    public static final String USUARIO_SESSION = "UsuarioSesion";
    public static final String REDIRECT_HOME = "redirect:/home";
    public static final String ATTRIBUTE_MODEL_MESSAGE_PERMISOS = "messagePermisos";

    public static final String ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION = "No tiene permisos para ingresar a esta dirección";
    public static final String ATTRIBUTE_MODEL_ROL_DETALLE = "rolDetalle";
    public static final String ATTRIBUTE_MODEL_ROL_JEFE = "rolJefe";
    public static final String CODIGO_USUARIO_INTERNO_VALIDACION = "Interno";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE = "/administracion_lista_simple/obtener_regla_negocio_ls_llave/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_NOMBRE = "/administracion/obtener_por_nombre/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PDL = "/ipplandistrital/obtener_pdl/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL = "/api/entidad/obtenerEntidadPorCodigoDistrital/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_POR_ID = "/administracion/obtener_por_id/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PDL_VIGENTE = "/ipplandistrital/obtener_pdl_vigente/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CATEGORIA = "/administracion_lista_simple/obtener_argumento/Categorias";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES = "/administracion_lista_simple/obtener_argumento/Sectores";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPOLOGIA = "/administracion_lista_simple/obtener_argumento/Tipologia";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PARAMETRO_GENERAL_POR_NOMBRE = "/administracion_lista_simple/obtener_parametro_general_por_nombre/";
    public static final String CORE_CONTROLLER_REGISTRAR_AUDITORIA_LOGIN = "/administracion/registrar_auditoria_login/";
    public static final String CORE_CONTROLLER_PETICION_API_ENTIDAD = "/api/entidad/";
    public static final String CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS = "/api/entidad/consultartodos";
    public static final String CORE_CONTROLLER_PETICION_BLOQUEAR_PROYECTO_INVERSION_ENTIDAD = "/bpproyinv/bloquear_bp_proyectoinversion_entidad/";
    public static final String CORE_CONTROLLER_PETICION_DESBLOQUEAR_PROYECTO_INVERSION_ENTIDAD = "/bpproyinv/desbloquear_bp_proyectoinversion_entidad/";
    public static final String CORE_CONTROLLER_PETICION_REALIZAR_VERSIONAMIENTO_BP_PROYECTO_INVERSION = "/bpproyinv/reaizar_versionamiento_de_bpproyectoinversion/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PROYECTO_INVERSION = "/administracion_lista_simple/obtener_argumento/EstadosProyectoInversion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_PROYECTO = "/administracion_lista_simple/obtener_argumento/TipoProyecto";

    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UPL = "/administracion_lista_simple/obtener_argumento/Upl";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ETAPAS_PROYECTO_INVERSION = "/administracion_lista_simple/obtener_argumento/EtapasProyectoInversion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LINEAS_INVERSION_LOCAL = "/administracion_lista_simple/obtener_argumento/LineaInversionLocal";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_FUENTES_FINANCIACION = "/administracion_lista_simple/obtener_argumento/FuentesFinanciacion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GRUPOS_ETARIOS = "/administracion_lista_simple/obtener_argumento/Grupos etarios";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CONDICION_POBLACIONAL = "/administracion_lista_simple/obtener_argumento/Condicion poblacional";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADOS_ACTIVIDAD = "/administracion_lista_simple/obtener_argumento/EstadosActividad";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LOCALIZACION = "/administracion_lista_simple/obtener_argumento/Localizacion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA = "/administracion_lista_simple/obtener_argumento/UnidadDeMedida";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ID_LOCALIDAD = "/administracion_lista_compuesta/obtener_id_localidad/";
    public static final String CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_PDD_POR_ID = "/ipplandistrital/obtener_pdd_por_id/";
    public static final String CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL = "/ipplandistrital/obtener_todos_pdd_nivel/";
    public static final String CORE_CONTROLLER_PETICION_BP_PROYECTO_ENVIAR_NOTIFICACION = "/bpproyinv/guardar_enviar_notificacion_bpproyectoinversion_capitulo10/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD = "/administracion_lista_simple/obtener_argumento/Estados PDD";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TEMATICAS_POR_ID_PLAN = "/administracion_lista_simple/obtener_tematicas_por_id_plan/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PDD_COMPROMISO_POR_ID_PLAN = "/ipformulacion/obtener_pdd_compromiso_por_id_plan/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_LOCALIDAD = "/administracion_lista_simple/obtener_argumento/Localidad";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_DIMENSION = "/administracion_lista_simple/obtener_argumento/Dimension";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODAS_UPZ_UPR = "/administracion_lista_simple/obtener_argumento/TodasUpzYUpr";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PROBLEMATICA_POR_ID_COMPROMISO = "/ipformulacion/obtener_problematica_por_id_compromiso/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PROBLEMATICA_SUBLOCALIZACION_UPZ_UPR_CONCAT = "/ipformulacion/obtener_problematica_con_sublocalizacion_y_upzupr_concatenadas/";
    public static final String CORE_CONTROLLER_PETICION_API_ENTIDAD_PUBLICO_CONSULTAR_TODOS = "/api/entidad/publico/consultartodos";
    public static final String CORE_CONTROLLER_PETICION_API_SECTOR_PUBLICO_OBTENER_TODOS = "/api/sector/publico/obtenerTodos";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_MODULOS = "/administracion_lista_simple/obtener_argumento/Modulos";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TEMATICA_AFS = "/administracion_lista_simple/obtener_argumento/tematicaAFS";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TEMATICA_IP = "/administracion_lista_simple/obtener_argumento/tematicaIP";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TEMATICA_BP = "/administracion_lista_simple/obtener_argumento/tematicaBP";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TEMATICA_PA = "/administracion_lista_simple/obtener_argumento/tematicaPA";
    public static final String CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTNER_MONIZACION_ID_PLAN_DESARROLLO = "/ipplandistrital/obtener_pddentarmonizacion_por_idplandesarrollo/";
    public static final String CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTNER_MONIZACION_CODIGO_ENTIDAD = "/ipplandistrital/obtener_todos_pddarmonizacionproy_por_codigoentidad/";
    public static final String CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR = "/api/entidad/consultarPorSector/";
    public static final String CORE_CONTROLLER_PETICION_API_SECTOR = "/api/sector/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_COMPONENTES_DESBALANCEADOS_ID_PLAN_DESARROLLO = "/ipplandistrital/obtener_componentes_desbalanceados_niveles_por_id_plan_desarrollo/";
    public static final String CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_VALIDAR_BALANCEO = "/ipplandistrital/validar_balanceo/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_COMPONENTES_DESBALANCEADOS_ID_PLAN_LOCAL = "/ipplandistrital/obtener_componentes_desbalanceados_niveles_por_id_plan_local/";
    public static final String CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_VALIDAR_BALANCEO_PDL = "/ipplandistrital/validar_balanceo_pdl/";
    public static final String CORE_CONTROLLER_PETICION_API_OBTENER_ROLES_POR_APLICACION = "/api/sincronizacion/traerrolesporaplicacion?Aplicacion=SPDD&tipoUsuario=I";

    public static final String CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION = "/bpproyinv/obtener_bp_proyecto_inversion_por_id/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION_SECCIONES_PENDIENTES = "/bpproyinv/obtener_bp_proyecto_inversion_por_id_sec_pendientes/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ESPECIFICO_ID_INVERSION = "/bpproyinv/obtener_todos_bpproyinvespecif_por_idproyinversion/";
    public static final String CORE_CONTROLLER_PETICION_ELIMINAR_BP_PROYECTO_ESPECIFICO_ID_INVERSION = "/bpproyinv/eliminar_bpproyinvespecif_por_idespecifico/";
    public static final String CORE_CONTROLLER_PETICION_ELIMINAR_BP_PROYECTO_INVERSION_META_PLAN = "/bpproyinv/eliminar_bp_proyecto_inversion_meta_plan_por_id/";
    public static final String CORE_CONTROLLER_PETICION_ELIMINAR_BP_PROYECTO_INVERSION_PRODUCTO = "/bpproyinv/eliminar_bp_proyecto_inversion_producto_por_id/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_META_PRODUCTO = "/bpproyinv/obtener_todos_pddmetaproducto_relacionados_a_nivelatributo_de_nivel2_de_proyectoInversion_y_entidad/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_META_PRODUCTO_INDICADOR = "/ipplandistrital/obtener_todos_meta_producto_indicador_por_idmetaproducto_y_codigoentidad/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_DENOMINACION_ACTIVIDADES = "/administracion_lista_simple/obtener_argumento/DenominacionActivades";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_RELACION_PDD_META_PRODUCTO = "/bpproyinv/obtener_todos_relacion_pddmetaproducto_con_bpproyobjespecif_por_idproyobjespecif/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_BP_ID_PROYECTO_META_PLAN = "/bpproyinv/obtener_todos_bpproyinvproducto_por_idproymetaplan/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_INATIVIDAD_ID_PRODUCTO = "/bpproyinv/obtener_todos_bpproyinvactividad_por_idproducto/";
    public static final String CORE_CONTROLLER_PETICION_VALIDAR_REGLAS_NEGOCIO_CADENA_VALOR = "/bpproyinv/validar_reglas_de_negocio_de_cadena_de_valor/";
    public static final String CORE_CONTROLLER_PETICION_MODIFICAR_BLOQUEO_CARGA_PDD = "/ipplandistrital/modificar_bloqueo_carga_pdd/";
    public static final String CORE_CONTROLLER_PETICION_REGISTRAR_HIS_PDD_HISTORICO = "/ipplandistrital/registrar_his_v_pdd_historico/";
    public static final String CORE_CONTROLLER_PETICION_COPIAR_PLAN_DE_ACCION = "/ipplandistrital/copiar_a_plan_de_accion/";
    public static final String CORE_CONTROLLER_PETICION_VALIDAR_CIERRE_VERSIONES_PDD = "/ipplandistrital/validar_cierre_versiones_pdd/";
    public static final String CORE_CONTROLLER_PETICION_VALIDAR_CAPITULO8_CIERRE_VERSIONES = "/ipplandistrital/validar_capitulo8_cierre_de_versiones/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_POLITICA_PUBLICA = "/bpproyinv/obtener_todos_pdd_politica_publica_sin_relacion_con_proyecto_inversion/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_FECHA_ESTADO_REGISTRO_PROYECTO = "/bpproyinv/obtener_fecha_registro_por_proyecto_inversion/";
    public static final String CORE_CONTROLLER_OBTENER_FECHA_ESTADO_REGISTRO_PROYECTO = "/bpproyinv/obtener_fecha_registro_por_proyecto_inversion/{idProyecto}";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_BP_PROY_INV_LINEA = "/bpproyinv/obtener_todos_bp_proy_inv_linea/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_POT_OBRA_ULTIMO_NIVEL = "/ippot/obtener_todos_pot_obra_ultimo_nivel_pot_vigente-por-entidad/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_OBRASPOT_POR_ENTIDAD = "/ippot/obtener_obraspot_por_entidad/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_RELACION_OBRAPOT_ID_PROY_INVERSION = "/bpproyinv/obtener_todos_relacion_obrapot_con_bpproyectoinversion_por_idproyinversion/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_RELACION_OBRAPOT_ID_PROY_INVERSION_POT = "/bpproyinv/obtener_relacion_pa_obrapot_con_bpproyectoinversion_por_idproyinversion_y_pot/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PDL_NIVEL = "/ipplandistrital/obtener_pdl_nivel/";
    public static final String CORE_CONTROLLER_PETICION_VALIDAR_ASOCIACIONES_DE_ENTIDAD_OBRASPOT = "/bpproyinv/validar_asociaciones_de_entidad_con_obraspot/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_METAS_CADENA_VALOR_NIVEL = "/bpproyinv/obtenerMetasCadenaValorPorNivel/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PDD_META_RESULTADO_ID_PRD = "/ipformulacion/obtener_pdd_meta_resultado_por_id_prb_indicador/";
    public static final String CORE_CONTROLLER_PETICION_VALIDACION_DE_SOLUCION = "/ipformulacion/validacion_de_como_vamos_a_solucionar/";
    public static final String CORE_CONTROLLER_PETICION_CONSULTAR_MP_ANUALIZACION_TOTAL = "/ipformulacion/consultar_MP_con_Anualizar_Y_Total/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_MP_ANUALIZAR_META_PRODUCTO = "/ipformulacion/obtener_mp_anualizar_asociado_a_meta_producto/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_COMPETENCIA_ASOCIADA = "/administracion_lista_simple/obtener_argumento/CompetenciaAsociada";
    public static final String CORE_CONTROLLER_PETICION_CONSULTAR_TODOS_PDD_SUBTEMA_ENTIDAD_ID_SUBTEMA = "/ipplandistrital/consultar_todos_pdd_subtema_entidad_por_id_subtema/";

    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GENERO = "/administracion_lista_simple/obtener_argumento/Genero";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_VERBO = "/administracion_lista_simple/obtener_argumento/Verbo";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION = "/administracion_lista_simple/obtener_argumento/TipoAnualizacion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INICIATIVA = "/administracion_lista_simple/obtener_argumento/Estado iniciativa";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INDICADOR = "/administracion_lista_simple/obtener_argumento/Estado indicador";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_AGREGACION = "/administracion_lista_simple/obtener_argumento/Agregacion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_MP_ANUALIZAR_POR_VIGENCIA_ID_MP = "/ipplandistrital/obtener_todos_mp_anualizar_total_magnitud_y_valor_por_vigencia_y_id_mp/";

    public static final String CORE_CONTROLLER_CONSULTAR_BP_PROY_INV_ID_PROYINVERSION = "/bpproyinv/consultar_bp_proy_inv_comp_app_id_proyinversion/";
    public static final String CORE_CONTROLLER_OBTNER_TODOS_BP_INV_PROYINVERSION_PRODUCTO_ID_PROYECTOINV = "/bpproyinv/obtener_todos_bpproyinvproducto_por_idproyectoinversion/";
    public static final String CORE_CONTROLLER_CONSULTAR_BP_PROY_INV_COMP_APP_ID_PROYECTOINV = "/administracion_lista_simple/obtener_argumento/Insumos";
    public static final String CORE_CONTROLLER_MODIFICAR_COMPONENTES_SIN_GUARDAR = "/modificar_componentes_sin_guardar/";

    public static final String CORE_CONTROLLER_PETICION_OBTENER_NIVEL_PRESUPUESTAL_PPI = "/ipformulacion/obtener_nivel_uno_presupuestal_ppi/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_ID_PROYPOT = "/ipformulacion/obtener_todos_pddpmentidadpot_por_idproypot/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PDD_MP_ENTIDAD_POT_ID = "/ipformulacion/obtener_pdd_mp_entidad_pot_por_id/";
    public static final String CORE_CONTROLLER_PETICION_ELIMINAR_PDD_ID_MP_ENT_POT = "/ipformulacion/eliminar_pddmpentidadpot_por_idmpentpot/";
    public static final String CORE_CONTROLLER_PETICION_VALIDAR_REGISTRAR_ENTIDAD = "/administracion/validaryregistrarEntidad/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_FUNCION = "/administracion_lista_simple/obtener_argumento/Funcion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_CLASIFICACION = "/administracion_lista_simple/obtener_argumento/Clasificacion";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ASOCIACION = "/administracion_lista_simple/obtener_argumento/Asociacion";
    public static final String CORE_CONTROLLER_PETICION_CONSULTAR_BANCO = "/consultar_banco";
    public static final String CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA = "messageRespuesta";
    public static final String CORE_CONTROLLER_PETICION_REDIRECT_VER_NIVELES = "redirect:/ver-niveles";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_PLAN_APERTURA_POR_PLANIFICACION = "/AFSPlanificaAlerta/obtener_plan_apertura_por_planificacion/";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDL = "/administracion_lista_simple/obtener_argumento/Estados PDL";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD = "/administracion_lista_simple/obtener_argumento/Adopcion PDD";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_NIVELES_PDD = "/administracion_lista_simple/obtener_argumento/Niveles PDD";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_OPCION_AVANCE_SGR = "/administracion_lista_simple/obtener_argumento/Opcion Avance SGR";
    public static final String CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_PLAZOS_DE_EJECUCION = "/administracion_lista_simple/obtener_argumento/Plazos de ejecucion";
    public static final String CORE_CONTROLLER_PETICION_CORE_AUTENTICACION = "/core/autenticacion/";

    public static final String CORE_CONTROLER_PETICION_CONSULTAR_ASOCIACIONES_UBICACION_POR_ID = "/paprogramacion/consultar-asociaciones-ubicacion-por-id/";
    public static final String CORE_CONTROLER_CONSULTAR_ASOCIACIONES_UBICACION_POR_ID = "/paprogramacion/consultar-asociaciones-ubicacion-por-id/{idPaUbicacion}";

    public static final String CORE_CONTROLER_PETICION_RUTA_LOGO = "/recursosI/logo.jpg";
    public static final String CORE_CONTROLER_PETICION_RUTA_LOGO_CHECK_TRUE = "/recursosI/chkVerda.png";
    public static final String CORE_CONTROLER_PETICION_RUTA_LOGO_CHECK_FALSE = "/recursosI/chkFalse.png";

    public static final String CORE_CONTROLER_OBTENER_AVANCE_RECURSO_PROY_PX_POR_IDS = "/paubicacion/obtener_avancerecursoproy_px_por_ids";

    public static final String CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACIONES_VIGENCIA_MENORIGUAL_ACTUAL_POR_ACTIVIDAD = "/paprogramacion/obtener-anualizaciones-vigactual-por-actividad/{idPaActividad}";
    public static final String CORE_CONTROLLER_PETICION_PAPROGRAMACION_OBTENER_ANUALIZACIONES_VIGENCIA_MENORIGUAL_ACTUAL_POR_ACTIVIDAD = "/paprogramacion/obtener-anualizaciones-vigactual-por-actividad/";

    public static final String CORE_CONTROLER_PETICION_CONSULTAR_ENTIDAD_ID_PROY_INV = "/bpproyinv/core_controller_bpproyinv_consultar_entidad_por_id_proy_inv_c/";
    public static final String CORE_CONTROLER_CONSULTAR_DOCUMENTO_UCM = "/bpproyinv/consultar_documentos_ucm/";

    public static final String REDIRECT_ATTRIBUTE_MSG_RESPUESTA = "msgRespuesta";
    public static final String ATTRIBUTE_CAMPO_SECTOR_AGREGAR_EQUIPAMIENTO_TAB_EQUIPAMIENTO = "campoSectorAgregarEquipamientoTabEquipamiento";

    public static final String CORE_CONTROLER_HISTORIAL_SECTORIAL_CONSULTAR_CODIGO_ENTIDAD = "/api/historial_sectorial/consultar_por_codigo_entidad/";

    public static final String CORE_CONTROLER_PETICION_OBTENER_ARGUMENTO_ORIGEN = "/administracion_lista_simple/obtener_argumento/Origen";

    public static final String CORE_CONTROLER_PETICION_OBTENER_TODOS_BP_INICIATIVA_POR_ID = "/bpiniciativaciudadana/obtener_todos_bp_proy_inv_iniciativa_por_id_iniciativa/";

    public static final String CORE_CONTROLER_PETICION_ACTIVIDADES_VIGENTES_BP = "4. Actividades vigentes en Banco de Proyectos sin programación en Plan de Acción";

    public static final String CORE_CONTROLER_PETICION_OBTENER_REPORTE_PARTICIPACION_CIUDADANA = "/bpreporte/obtener_reporte_participacion_ciudadano/";

    public static final String CORE_CONTROLER_PETICION_REPORTE_FICHA_EBI_ESPECIFICO = "/bpreporte/core_controller_bpreporte_reporte_ficha_ebi_especifico/";

    public static final String CORE_CONTROLER_PETICION_SECTOR_OBTENER_TODOS = "/api/sector/obtenerTodos";

    //Variables Reportes
    public static final String CORE_CONTROLER_STANDALONE_REPORT = "&standAlone=true";
    public static final String CORE_CONTROLER_USERNAME_REPORT = "&j_username=";
    public static final String CORE_CONTROLER_PASSWORD_REPORT = "&j_password=";
    public static final String CORE_CONTROLER_PDD_REPORT = "PDD";
    public static final String CORE_CONTROLER_PDL_REPORT = "PDL";
    public static final String CORE_CONTROLER_TPDD_REPORT = "TPDD";
    public static final String CORE_CONTROLER_METAR_REPORT = "METAR";
    public static final String CORE_CONTROLER_METAP_REPORT = "METAP";
    public static final String CORE_CONTROLER_IP_REPORT_NIVEL1 = "NIVEL1";
    public static final String CORE_CONTROLER_IP_REPORT_NIVEL2 = "NIVEL2";

    // Parametros reporte background
    public static final String PARAM_BACKGROUND_REPORT_USER = "USER_REQUEST";
    public static final String PARAM_BACKGROUND_REPORT_IS_ADMIN = "IS_ADMIN_REQUEST";
    public static final String PARAM_BACKGROUND_FILTERS = "FILTERS_REPORT";

    public static final String CORE_CONTROLER_IP_REPORT_VALIDATE = "VALIDATE";

    public static final String CORE_CONTROLER_ATRI_NVL_REPORT = "ATRI_NVL";
    public static final String CORE_CONTROLER_VERSION_REPORT = "VERSION";
    public static final String CORE_CONTROLER_SECTOR2_REPORT = "SECTOR2";
    public static final String CORE_CONTROLER_SECTOR_REPORT = "SECTOR";
    public static final String CORE_CONTROLER_TABLA_TEMP_REPORT = "TABLA_TEMP";
    public static final String CORE_CONTROLER_VALIDACION_REPORT = "VALIDACION";
    public static final String CORE_CONTROLER_CODIGO_ENTIDAD_REPORT = "CODIGO_ENTIDAD";

    public static final String CORE_CONTROLER_IP_ID_ENTIDAD_REPORT = "ENTIDAD";
    public static final String CORE_CONTROLER_IP_ID_TEMA_REPORT = "TEMA";
    public static final String CORE_CONTROLER_IP_ID_POT = "POT";
    public static final String CORE_CONTROLER_IP_PDD_2 = "PDD2";
    public static final String CORE_CONTROLER_IP_ENTIDAD_2 = "ENTIDAD2";
    public static final String CORE_CONTROLER_IP_ID_SUB_TEMA_REPORT = "SUBTEMA";
    public static final String CORE_CONTROLER_IP_ID_UBICACION_REPORT = "UBICACION";

    public static final String CORE_CONTROLER_PIE_PAGINA_REPORT = "PIE_PAGINA";
    public static final String CORE_CONTROLER_ID_PROY_INVERSION_REPORT = "ID_PROY_INVERSION";
    public static final String CORE_CONTROLER_TIPO_DOC_REPORT = "TIPO_DOC";

    public static final String CORE_CONTROLER_FECHA_CORTE = "FECHA_CORTE";
    public static final String CORE_CONTROLER_POBLACION = "POBLACION";
    public static final String CORE_CONTROLER_ID_PLANIFICACION = "ID_PLANIFICACION";
    public static final String CORE_CONTROLER_ID_NIVEL1 = "ID_ATRIBUTO";
    public static final String CORE_CONTROLER_ID_NIVEL2 = "ID_ATRIBUTO_N2";
    public static final String CORE_CONTROLER_ID_NIVEL3 = "ID_ATRIBUTO_N3";
    public static final String CORE_CONTROLER_ID_META_RESULTADO = "P_META_RESULTADO";
    public static final String CORE_CONTROLER_ID_META_PRODUCTO = "P_META_PRODUCTO";
    public static final String CORE_CONTROLER_YEAR_REPORT = "YEAR";
    public static final String CORE_CONTROLER_VIGENCIA_REPORT = "VIGENCIA";
    public static final String CORE_CONTROLER_OUTPUT_REPORT = "&output=";
    public static final String CORE_CONTROLER_ANIO_REPORT = "&ANIO=";
    public static final String CORE_CONTROLER_PLANIFICACION_REPORT = "&PLANIFICACION=";
    public static final String CORE_CONTROLER_NIVEL1_REPORT = "&NIVEL1=";
    public static final String CORE_CONTROLER_NIVEL2_REPORT = "&NIVEL2=";
    public static final String CORE_CONTROLER_ID_PROYECTO_REPORT = "&ID_PROYECTO=";
    public static final String CORE_CONTROLER_IS_ON_SERVER_REPORT = "&IsOnServer=true";
    public static final String CORE_CONTROLER_ENTIDAD_REPORT = "&ENTIDAD=";
    public static final String PARAMETER_REPORT_PDF = "PDF";
    public static final String PARAMETER_REPORT_EXCEL = "EXCEL";
    public static final String PARAMETER_REPORT_CSV = "CSV";
    public static final String PARAMETER_REPORT_PA = "PARAMETROS REPORTES PA";
    public static final String PARAMETER_REPORT_IP = "PARAMETROS REPORTES IP";
    public static final String PARAMETER_TIPO_PROCESO = "TIPO_PROCESO";
    public static final String SUB_REPORTS_JASPER_SERVE_PA = "SUB_REPORTS_JASPER_SERVE_PA";

    public static final String CORE_CONTROLER_ULTIMA_VERSION = "Ultima Versión Oficial";

    public static final String CORE_CONTROLER_FAILED_HTTP_ERROR_CODE_REPORT = "Failed with HTTP error code : ";

    //Variables reportes IP
    public static final String CORE_CONTROLER_PDD_REPORT_IP = "&PDD=";
    public static final String CORE_CONTROLER_VERSION_REPORT_IP = "&VERSION=";
    public static final String CORE_CONTROLER_VALIDACION_REPORT_IP = "&VALIDACION=";
    public static final String CORE_CONTROLER_CODIGO_ENTIDAD_REPORT_IP = "&CODIGO_ENTIDAD=";

    public static final String REGLA_LS_CLASIFICACION_EIC = "CLASIFICACION_EIC";
    public static final String PARAMETRO_GENERAL_VALIDACION_EIC_POAI = "VALIDACION_EIC_POAI";
    public static final String VALOR_VALIDACION_EIC_POAI_ACTIVO = "Activo";
    public static final String PARAMETRO_GENERAL_VALIDACION_OTRAS_CLS_POAI = "VALIDACION_OTRAS_CLS_POAI";

    public static final String CORE_CONTROLLER_PUBLICO_CONSULTA_DOCUMENTO_UCM_POR_ID_PROYECTO = "/bpproyinv/publico/consultar-documento-ucm-idroyecto-inversion/{id}";
    public static final String CORE_CONTROLLER_PUBLICO_CONSULTA_DOCUMENTO_UCM_POR_ID_UCM = "/bpproyinv/publico/consultar-documento-iducm/{id}";

    //Rutas SubReportes IP
    public static final String RUTA_PLANTILLA_SUB_REPORTE_LOGO_RANGO_AVANCE = "/reports/Reportes_POAI/Logo_RangoAvance_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_RANGO_PONDERACION = "/reports/ReportesIP/RangoPonderacion_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_OBSERVACIONES_SGR = "/reports/ReportesIP/ObservacionesSGR_files/main_jrxml";

    //Pantallas listar proyectos BP
    public static final String PANTALLA_CONSULTAR_PROYECTO_INSCRIPCION = "inscripcion";
    public static final String PANTALLA_CONSULTAR_PROYECTO_REGISTRO = "registro";
    public static final String PANTALLA_CONSULTAR_PROYECTO_ACTUALIZACION = "actualizacion";
    public static final String PANTALLA_CONSULTAR_PROYECTO_VERSIONAMIENTO = "versionamiento";

    // Regla issue 31634
    public static final String REGLA_LS_ETAPA_PREINVERSION_FACTIBILIDAD = "BP_ETAPA_PREINVERSION_FACTIBILIDAD";
    public static final String REGLA_LS_ETAPA_OPERACION = "BP_ETAPA_OPERACION";
    public static final String REGLA_LS_ETAPA_INVERSION = "BP_ETAPA_INVERSION";

    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS_HIS = "/reports/ReportesPA/Subreporte_PA_Todas_Vigencias_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA_HIS = "/reports/ReportesPA/Subreporte_PA_Por_Vigencia_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS = "/reports/ReportesPA/Subreporte_PA_Todas_Vigencias_VA_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA = "/reports/ReportesPA/Subreporte_PA_Por_Vigencia_VA_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS_POB_HIS = "/reports/ReportesPA/Subreporte_PA_Todas_Vigencias_Pob_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_TODAS_VIGENCIAS_POB = "/reports/ReportesPA/Subreporte_PA_Todas_Vigencias_Pob_VA_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA_POB_HIS = "/reports/ReportesPA/Subreporte_PA_Por_Vigencia_Pob_files/main_jrxml";
    public static final String RUTA_PLANTILLA_SUB_REPORTE_PA_UI_POR_VIGENCIA_POB = "/reports/ReportesPA/Subreporte_PA_Por_Vigencia_Pob_VA_files/main_jrxml";
}
