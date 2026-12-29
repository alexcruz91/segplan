$(document).ready(function () {
  main();
});

/**
 * función principal
 * ruta_html: pa/programacion/programacion-ubicacion/tabs/tab-poblacion.html
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function main() {
  crearDataTable_table_tabPoblacion_grupoEtario();
  crearDataTable_tabla_anualizacion_poblacion();
  crearDataTable_tabla_grupos_situaciones_condiciones_sectores();
}

/**
 * crea el DataTable para el elemento $("#table_tabPoblacion_grupoEtario")
 * ruta del html que contiene la tabla: pa/programacion/programacion-ubicacion/tabs/tab-poblacion.html
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function crearDataTable_table_tabPoblacion_grupoEtario() {

  agregarCamposFiltros_dataTable_Front("table_tabPoblacion_grupoEtario");

  let dataTable = $("#table_tabPoblacion_grupoEtario").DataTable({
    language: {
      info: '<div class="formato">_END_ de _TOTAL_ registros</div>',
      infoEmpty: '<div class="formato">0 de 0.</div>',
      infoFiltered: "(filtrados de un total de _MAX_ registros)",
      zeroRecords: "No hay información para mostrar",
      paginate: {
        first:
          '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
        last:
          '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
        next:
          '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
        previous:
          '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">',
      },
      lengthMenu: "_MENU_",
    },
    lengthMenu: [ [ 5, 10, 25, 50, -1 ], [ 5, 10, 25, 50, "Todos" ] ],
	  pageLength: 5,
    columnDefs: [{ orderable: false, targets: -1 }],
    dom: "<'table-responsive'tr>" + "<'d-flex justify-content-center align-items-center'lip>",
    initComplete: function(){
        $("#table_tabPoblacion_grupoEtario_info").addClass("ml-3 mr-2");
    }
  });

  agregarFunciomientoDeFiltrosDataTable(dataTable);
}

/**
 * crea el DataTable para el elemento $("#table_tabPoblacion_grupoEtario")
 * ruta del html que contiene la tabla: pa/programacion/programacion-ubicacion/tabs/tab-poblacion.html
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function crearDataTable_tabla_anualizacion_poblacion() {

    agregarCamposFiltros_dataTable_Front("tabla_anualizacion_poblacion");
  
    let dataTable = $("#tabla_anualizacion_poblacion").DataTable({
      language: {
        info: '<div class="formato">_END_ de _TOTAL_ registros</div>',
        infoEmpty: '<div class="formato">0 de 0.</div>',
        infoFiltered: "(filtrados de un total de _MAX_ registros)",
        zeroRecords: "No hay información para mostrar",
        paginate: {
          first:
            '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
          last:
            '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
          next:
            '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
          previous:
            '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">',
        },
        lengthMenu: "_MENU_",
      },
      lengthMenu: [ [ 5, 10, 25, 50, -1 ], [ 5, 10, 25, 50, "Todos" ] ],
      pageLength: 5,
      columnDefs: [{ orderable: false, targets: -1 }],
      dom: "<'table-responsive'tr>" + "<'d-flex justify-content-center align-items-center'lip>",
      initComplete: function(){
          $("#tabla_anualizacion_poblacion_info").addClass("ml-3 mr-2");
      }
    });
  
    agregarFunciomientoDeFiltrosDataTable(dataTable);
  }

  /**
 * crea el DataTable para el elemento $("#tabla_grupos_situaciones_condiciones_sectores")
 * ruta del html que contiene la tabla: pa/programacion/programacion-ubicacion/tabs/tab-poblacion.html
 * @version 11/20/2020
 * @author Luis Figueroa
 */
function crearDataTable_tabla_grupos_situaciones_condiciones_sectores() {

  agregarCamposFiltros_dataTable_Front("tabla_grupos_situaciones_condiciones_sectores");

  let dataTable = $("#tabla_grupos_situaciones_condiciones_sectores").DataTable({
    language: {
      info: '<div class="formato">_END_ de _TOTAL_ registros</div>',
      infoEmpty: '<div class="formato">0 de 0.</div>',
      infoFiltered: "(filtrados de un total de _MAX_ registros)",
      zeroRecords: "No hay información para mostrar",
      paginate: {
        first:
          '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
        last:
          '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
        next:
          '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
        previous:
          '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">',
      },
      lengthMenu: "_MENU_",
    },
    lengthMenu: [ [ 5, 10, 25, 50, -1 ], [ 5, 10, 25, 50, "Todos" ] ],
    pageLength: 5,
    columnDefs: [{ orderable: false, targets: -1 }],
    dom: "<'table-responsive'tr>" + "<'d-flex justify-content-center align-items-center'lip>",
    initComplete: function(){
        $("#tabla_grupos_situaciones_condiciones_sectores_info").addClass("ml-3 mr-2");
    }
  });

  agregarFunciomientoDeFiltrosDataTable(dataTable);
}

/**
 * @param  {string} idTabla, id de la tabla para agregación de campos de filtro
 */
function agregarCamposFiltros_dataTable_Front(idTabla) {
  let ultimo_indice = $(`#${idTabla} thead th`).length - 1;
  $(`#${idTabla} thead th`).each(function (i, obj) {
    if (i != ultimo_indice) {
      $(this).html(
        `
          <div class="form-group NHSPDD_centrado2 NHSPDD_stopPropagation_aux">
              <label for="th" class="blanco">
                  ${obj.textContent}
              </label>
              <div class="centrado">
              <input class="form-control NHSPDD_estilo_campo_filtro_datatable" type="text" placeholder="&#xf0b0; Filtrar ${obj.textContent}"/>
              </div>
          </div>`
      );
    }
  });

  $(".NHSPDD_stopPropagation_aux").click(function (e) {
    e.stopPropagation();
  });
}
/**
 * @param  {DataTable} dataTable, instancia de la invocación del método .DataTable({...})
 */
function agregarFunciomientoDeFiltrosDataTable(dataTable) {
    dataTable.columns().every(function () {
    let that = this;
    $("input", this.header()).on("keyup change clear", function (e) {
      e.stopPropagation();
      if (that.search() !== this.value) {
        that.search(this.value).draw();
      }
    });
  });
}

/**
 * petición ajax para traer los datos de la tabla $("#table_tabPoblacion_grupoEtario")
 * ruta del html que contiene la tabla: pa/programacion/programacion-ubicacion/tabs/tab-poblacion.html
 * NOTA: para $("#form_PaActUbiEtarioDTO") se deben setear los campos del PaActUbiEtarioDTO:
 * $("#form_PaActUbiEtarioDTO_idPaUbicacion") --> nombre en el DTO: idPaUbicacion
 * $("#form_PaActUbiEtarioDTO_idPaActividad") --> nombre en el DTO: idPaActividad
 * ENDPOINT BACKEND: CORE_CONTROLLER_PAPROGRAMACION_OBTENER_GRUPO_ETARIO_POR_UBICACION
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function ajax_obtenerListaGrupoEtarioPorUbicacion() {
  $.ajax({
    type: "POST",
    url: "/Segplan/obtener_grupo_etario_por_ubicacion",
    data: $("#form_PaActUbiEtarioDTO").serialize(),
    success: function (response) {
        // TODO: destruir datatable $("#table_tabPoblacion_grupoEtario")
        dibujarDatos_table_tabPoblacion_grupoEtario(response.lstObjectsDTO);
        // TODO: llamar esta funcion -> crearDataTable_table_tabPoblacion_grupoEtario
    },
    error: function(){
        Swal.close();
        Swal.fire({
            title: 'Oops...',
            text: 'Algo salio mal',
        })
    }
  });
}

/**
 * petición ajax para traer los datos de la tabla $("#tabla_anualizacion_poblacion")
 * ruta del html que contiene la tabla: pa/programacion/programacion-ubicacion/tabs/tab-poblacion.html
 * NOTA: para $("#form_PaActUbiEtarioAnualDTO") se deben setear los campos del PaActUbiEtarioAnualDTO:
 * $("#form_PaActUbiEtarioAnualDTO_idPaUbicacion") --> nombre en el DTO: idPaUbicacion
 * ENDPOINT BACKEND: CORE_CONTROLLER_PAPROGRAMACION_OBTENER_ANUALIZACION_POBLACION_POR_UBICACION
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function ajax_obtenerListaAnualizacionPoblacion() {
    $.ajax({
      type: "POST",
      url: "/Segplan/obtener_lista_anualizacion_poblacion",
      data: $("#form_PaActUbiEtarioAnualDTO").serialize(),
      success: function (response) {
          // TODO: destruir datatable $("#tabla_anualizacion_poblacion")
          dibujarDatos_table_tabPoblacion_grupoEtario(response.lstObjectsDTO);
          // TODO: llamar esta funcion -> crearDataTable_table_tabPoblacion_grupoEtario
      },
      error: function(){
          Swal.close();
          Swal.fire({
              title: 'Oops...',
              text: 'Algo salio mal',
          })
      }
    });
  }

/**
 * @param  {Array} lstObjectsDTO, lista de datos provenientes de la función: "ajax_obtenerListaGrupoEtarioPorUbicacion"
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function dibujarDatos_table_tabPoblacion_grupoEtario(lstObjectsDTO){
    // TODO: pintar datos
    lstObjectsDTO.forEach(element => {
        
    });
}

/**
 * @param  {Array} lstObjectsDTO, lista de datos provenientes de la función: "ajax_obtenerListaAnualizacionPoblacion"
 * @version 10/20/2020
 * @author Luis Figueroa
 */
function dibujarDatos_table_tabPoblacion_grupoEtario(lstObjectsDTO){
    // TODO: pintar datos
    lstObjectsDTO.forEach(element => {
        
    });
}
