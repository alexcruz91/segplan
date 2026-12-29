$(document).ready(function () {
  main();
  
  if (!MODEL_esAdminAFS){
	  $("#botonFinalizarProcesoArmonizacion19IP").hide();
  }
  
  
 
});

function main() {
  cargarMapaTodasLasEntidades();
  initSelects2();
  cargarDatosPantalla();
  validacionVistaAFS();
  crearDataTable_idTablaSaldoLibreAfectacion();
  crearDataTable_idTablaDistribucionSaldoLibreAfectacion();
  $('#botonCargarInformacionPresupuestal').attr('disabled',true);
  if(MODEL_consultarInfoArmonizacion){
    eventosConsulta();
    $("#validacionResponsable19IP").prop("readonly", true);
  }else{
    eventos();
  }
}

function cargarMapaTodasLasEntidades() {
  MODEL_todasLasEntidades.forEach((entidad) => {
    GLOBAL_mapaTodasLasEntidades.set(
      entidad.codigoEntidad,
      entidad.nombreEntidad
    );
  });
  MODEL_todasLasEntidadesSeguridad.forEach((entidad) => {
    GLOBAL_mapaTodasLasEntidadesSeguridad.set(
      entidad.codigoDistrital,
      entidad.nombre
    );
  });
}

function limpiarFormularios() {
  $(".claseAuxLimpiarFormularios").val("");
}

function destruirDataTableFront(idTabla) {
  $(`#${idTabla}`).DataTable().destroy();
  $(`#${idTabla}`).find("tbody").empty();
}

/**
 * permite guardar en el mapa GLOBAL_mapaAuxEstadosContinuidad
 * el estado inicial del proyecto
 * @param  {PddArmonizacionProy} proyecto, proyecto de la peticion
 * de carga de la tabla saldo libre afectacion
 */
function guardarEntradaMapaEstadosContinuidad(proyecto){
  if(proyecto.idArmonizaProy !== null){
    GLOBAL_mapaAuxEstadosContinuidad.set(proyecto.idArmonizaProy, proyecto);
  }
}

function construirDatos_idTablaSaldoLibreAfectacionParaConsulta(datos) {
  GLOBAL_totalSaldoLibreAfectacion = new Big("0");
  datos.forEach((item) => {
    GLOBAL_totalSaldoLibreAfectacion = GLOBAL_totalSaldoLibreAfectacion.add(item.saldo);
    let radioButtons;
    if (item.continua === 1) {
      radioButtons = `
          <input class="mr-1 ml-1" type="radio" value="1" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}" checked>
          <input class="mr-1 ml-1" type="radio" value="0" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">`;
    } else if(item.continua === 0) {
      radioButtons = `
          <input class="mr-1 ml-1" type="radio" value="1" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">
          <input class="mr-1 ml-1" type="radio" value="0" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}" checked>`;
    } else{
      radioButtons = `
          <input class="mr-1 ml-1" type="radio" value="1" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">
          <input class="mr-1 ml-1" type="radio" value="0" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">`;
    }
    let TR = `
    <tr>
      <td class="text-nowrap text-right">${item.codigoProyecto}</td>
      <td style="word-break: normal;">
          ${item.denominacion}
      </td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.presupuesto)}</td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.ejecucion)}</td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.saldo)}</td>
      <td class="text-nowrap">
        <div class="d-flex justify-content-center align-items-center">
          ${radioButtons}
        </div>
      </td>
    </tr>
    `;
    $("#idTablaSaldoLibreAfectacion__tbody").append(TR);
    //---------------------------------------------------------------------------
    $(`input[name=continuaNameAuxPddArmonizaProy${item.idArmonizaProy}]`).on("click", function () {
        return false;
      }
    );
  });
  $("#campoParaMostrarTotalSaldoLibreAfectacion").val(
    formatBigDecimalBigJs(GLOBAL_totalSaldoLibreAfectacion.toFixed())
  );

}

function construirDatos_idTablaSaldoLibreAfectacion(datos) {
  GLOBAL_totalSaldoLibreAfectacion = new Big("0");
  destruirDataTableFront("idTablaSaldoLibreAfectacion");
  
  datos.forEach((item) => {
   
    guardarEntradaMapaEstadosContinuidad(item);
    GLOBAL_totalSaldoLibreAfectacion = GLOBAL_totalSaldoLibreAfectacion.add(item.saldo);
    let radioButtons;
    if (item.continua === 1) {
      radioButtons = `
          <input class="mr-1 ml-1" type="radio" value="1" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}" checked>
          <input class="mr-1 ml-1" type="radio" value="0" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">`;
    } else if(item.continua === 0) {
      radioButtons = `
          <input class="mr-1 ml-1" type="radio" value="1" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">
          <input class="mr-1 ml-1" type="radio" value="0" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}" checked>`;
    } else{
      radioButtons = `
          <input class="mr-1 ml-1" type="radio" value="1" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">
          <input class="mr-1 ml-1" type="radio" value="0" name="continuaNameAuxPddArmonizaProy${item.idArmonizaProy}">`;
    }
    let TR = `
    <tr>
      <td class="text-nowrap text-right">${item.codigoProyecto}</td>
      <td style="word-break: normal;">
          ${item.denominacion}
      </td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.presupuesto)}</td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.ejecucion)}</td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.saldo)}</td>
      <td class="text-nowrap">
        <div class="d-flex justify-content-center align-items-center">
          ${radioButtons}
        </div>
      </td>
    </tr>
    `;
    $("#idTablaSaldoLibreAfectacion__tbody").append(TR);
    //---------------------------------------------------------------------------
    $(`input[name=continuaNameAuxPddArmonizaProy${item.idArmonizaProy}]`).on("click", function () {
        if(item.estadoPddEntArmonizacion === "0"){
          return false;
        }
        $("#formularioPddArmonizacionProyDTO__continua").val($(this).val());
        $("#formularioPddArmonizacionProyDTO__idArmonizaProy").val(item.idArmonizaProy);
        $("#formularioPddArmonizacionProyDTO__justificacion").val(item.justificacion);

        $("#denominacionModalAgregarJustificacionProy").val(item.denominacion);
        $("#descripcionJustificacionContinuidadPddArmonizacionProy").val(item.justificacion);
        limpiarCamposObligatorios();
        GLOBAL_proyectoAnteriorJustificacionContinuidad = item;
        GLOBAL_huboCambiosEnContinuidadProyectoSeleccionado = false;
        if(item.justificacion === null){
          $("#tituloParaCambiarloJustificacionCAP19").html("Agregar justificación");
          GLOBAL_editandoJustificacionModalSaldoLibre = false;
        }else{
          $("#tituloParaCambiarloJustificacionCAP19").html("Editar justificación");
          GLOBAL_editandoJustificacionModalSaldoLibre = true;
        }
        $("#modalAgregarJustificacionArmonizacion").modal("show");
      }
    );
  });
  crearDataTable_idTablaSaldoLibreAfectacion();
  $("#campoParaMostrarTotalSaldoLibreAfectacion").val(
    formatBigDecimalBigJs(GLOBAL_totalSaldoLibreAfectacion.toFixed())
  );
}

function construirDatos_idTablaDistribucionSaldoLibreAfectacionParaConsulta(datos) {
  GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion = new Big("0");
  datos.forEach((item) => {

    GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion = GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion.add(item.presupuestoAsignado);

    let proyectoNuevo = (item.proyNuevo === 1) ? "Si" : "No";

    let botonEditar = `
      <button style="margin-left: 10px;" class="btnAction m-1 p-0 contenedor-botones-acciones__btn-accion">
        <img src="css/img/icono-1-azul.png" style="width:20px; height:20px;" class="m-0 p-0 contenedor-botones-acciones__img">
      </button>`;
    let botonEliminar = `
      <button style="margin-left: 10px;" class="btnAction m-1 p-0 contenedor-botones-acciones__btn-accion">
        <img src="css/img/icono-eliminar.png" style="width:20px; height:20px;" class="m-0 p-0 contenedor-botones-acciones__img">
      </button>`;
    let botonesAcciones;
    if(item.proyNuevo === 1){
      botonesAcciones =`
      ${botonEditar}
      ${botonEliminar}
      `;
    }else{
      botonesAcciones =`
        ${botonEditar}
      `;
    }
    let TR = `
    <tr>
      <td class="text-nowrap text-right">${item.codigoProyecto}</td>
      <td style="word-break: normal;">
          ${item.denominacion}
      </td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.presupuestoAsignado)}</td>
      <td style="word-break: normal;">${item.justificacion}</td>
      <td class="text-nowrap text-right">${proyectoNuevo}</td>
      <td class="text-nowrap">
        <div class="d-flex justify-content-center align-items-center">
          ${botonesAcciones}
        </div>
      </td>
    </tr>
    `;
    $("#idTablaDistribucionSaldoLibreAfectacion__tbody").append(TR);
    //-----acciones tabla eventos
  });

  GLOBAL_diferenciaTotalSaldo_TotalDistribucion = GLOBAL_totalSaldoLibreAfectacion.minus(
    GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion
  );

  $("#campoDiferenciaParaMostraEnRojoSiNoEsCero").val(
    formatBigDecimalBigJs(GLOBAL_diferenciaTotalSaldo_TotalDistribucion.toFixed())
  );

  let comparacionDiferencia = GLOBAL_diferenciaTotalSaldo_TotalDistribucion.cmp("0");
  if(comparacionDiferencia !== 0){
    $("#campoDiferenciaParaMostraEnRojoSiNoEsCero").addClass("text-danger");
  }else{
    $("#campoDiferenciaParaMostraEnRojoSiNoEsCero").removeClass("text-danger");
  }

  $("#campoParaMostrarTotalDistribucionSaldoLibreAfectacion").val(
      formatBigDecimalBigJs(GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion.toFixed())
  );
}
function construirDatos_idTablaDistribucionSaldoLibreAfectacion(datos) {
  GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion = new Big("0");
  datos.forEach((item) => {

    GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion = GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion.add(item.presupuestoAsignado);

    let proyectoNuevo = (item.proyNuevo === 1) ? "Si" : "No";

    let botonEditar = `
      <button id="editarProyectoDistribucionSaldoId${item.idArmonizaProy}" style="margin-left: 10px;" class="btnAction m-1 p-0 contenedor-botones-acciones__btn-accion">
        <img src="css/img/icono-1-azul.png" style="width:20px; height:20px;" class="m-0 p-0 contenedor-botones-acciones__img">
      </button>`;
    let botonEliminar = `
      <button id="eliminarProyectoDistribucionSaldoId${item.idArmonizaProy}" style="margin-left: 10px;" class="btnAction m-1 p-0 contenedor-botones-acciones__btn-accion">
        <img src="css/img/icono-eliminar.png" style="width:20px; height:20px;" class="m-0 p-0 contenedor-botones-acciones__img">
      </button>`;
    let botonesAcciones;
    if(item.proyNuevo === 1){
      botonesAcciones =`
      ${botonEditar}
      ${botonEliminar}
      `;
    }else{
      botonesAcciones =`
        ${botonEditar}
      `;
    }
    let TR = `
    <tr>
      <td class="text-nowrap text-right">${item.codigoProyecto}</td>
      <td style="word-break: normal;">
          ${item.denominacion}
      </td>
      <td class="text-nowrap text-right">${formatBigDecimalBigJs(item.presupuestoAsignado)}</td>
      <td style="word-break: normal;">${item.justificacion}</td>
      <td class="text-nowrap text-right">${proyectoNuevo}</td>
      <td class="text-nowrap">
        <div class="d-flex justify-content-center align-items-center">
          ${botonesAcciones}
        </div>
      </td>
    </tr>
    `;
    $("#idTablaDistribucionSaldoLibreAfectacion__tbody").append(TR);
    //-----acciones tabla eventos
    $(`#editarProyectoDistribucionSaldoId${item.idArmonizaProy}`).click(function (e) {
      e.preventDefault();
      
      $(".requeridoProyectoNuevoArmonizacion").removeClass("requerido");
      
      if(item.estadoPddEntArmonizacion === "0"){
        return false;
      }
      $("#modalAgregarEditarProyectoTabDistribucionSaldoID").html("Editar proyecto");
      configurarModalParaEdicion(item);
      $("#modalAgregarProyectoArmonizacion").modal("show");
    });
    $(`#eliminarProyectoDistribucionSaldoId${item.idArmonizaProy}`).click(function (e) {
      e.preventDefault();
      if(item.estadoPddEntArmonizacion === "0"){
        return false;
      }
      Swal.fire({
        title: '¡Advertencia!',
        text: "¿Está seguro de eliminar este registro?",
        showCancelButton: true,
        confirmButtonColor: '#3085d6',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Aceptar',
        cancelButtonText: 'Cancelar'
      }).then((result) => {
        if (result.value) {
          $("#deleteFormularioPddArmonizacionProyDTO__idArmonizaProy").val(item.idArmonizaProy);
          $("#deleteFormularioPddArmonizacionProyDTO__codigoEntidad").val(item.codigoEntidad);
          $("#deleteFormularioPddArmonizacionProyDTO__idPlanDesarrolloSaliente").val($('#encabezado2_codigo_pdd_saliente').val());
          ajaxEliminarProyecto();
        }
      })
    });

  });
  if(GLOBAL_totalSaldoLibreAfectacion != undefined){
    GLOBAL_diferenciaTotalSaldo_TotalDistribucion = GLOBAL_totalSaldoLibreAfectacion.minus(
      GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion
    );
    $("#campoDiferenciaParaMostraEnRojoSiNoEsCero").val(
      formatBigDecimalBigJs(GLOBAL_diferenciaTotalSaldo_TotalDistribucion.toFixed())
    );
  
    let comparacionDiferencia = GLOBAL_diferenciaTotalSaldo_TotalDistribucion.cmp("0");
    if(comparacionDiferencia !== 0){
      $("#campoDiferenciaParaMostraEnRojoSiNoEsCero").addClass("text-danger");
    }else{
      $("#campoDiferenciaParaMostraEnRojoSiNoEsCero").removeClass("text-danger");
    }
  
    $("#campoParaMostrarTotalDistribucionSaldoLibreAfectacion").val(
        formatBigDecimalBigJs(GLOBAL_sumaTotalDistribucionSaldoLibreAfectacion.toFixed())
    );
  }
 

  
}

function configurarModalParaEdicion(proyecto){
  $('.requerido').removeClass('requerido');
  $("#contenedorAuxParaMostrarAlAgregarModal").addClass("d-none");
  $("#contenedorAuxParaMostrarAlEditarModal").removeClass("d-none");
  $("#campoNombreProyAlEditar").val(proyecto.denominacion);
  $("#campoNombreProyAlEditar").prop("disabled", true);
  $("#selectNombreProyectoNuevoArmonizacion").removeClass("requeridoProyectoNuevoArmonizacion");
  //campos peticion
  $("#campoIdArmonizaProyAgregacionProyectoNuevoArmonizacion").val(proyecto.idArmonizaProy);
  $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").val(
    formatBigDecimalBigJs(proyecto.presupuestoAsignado)
  );
  $("#campoJustificacionProyectoNuevoArmonizacion").val(proyecto.justificacion);
}

function configurarModalParaAgregacion(){
  $("#contenedorAuxParaMostrarAlAgregarModal").removeClass("d-none");
  $("#contenedorAuxParaMostrarAlEditarModal").addClass("d-none");
  $("#selectNombreProyectoNuevoArmonizacion").addClass("requeridoProyectoNuevoArmonizacion");
  //campos peticion
  $("#campoIdArmonizaProyAgregacionProyectoNuevoArmonizacion").val("");
}

function ajaxAgregarJustificacionProyecto() {
  $("#botonGuardarJustificacionContinuidadProyecto").prop("disabled", true);

  $.ajax({
    type: "POST",
    url: "/Segplan/AgregarEditarContinuidadJustificacionPddArmonizacionProy",
    data: $("#formularioPddArmonizacionProyDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      let mensaje200OK = "";
      if (response.codigoRespuesta === 200) {
        GLOBAL_huboCambiosEnContinuidadProyectoSeleccionado = true;
        if (GLOBAL_editandoJustificacionModalSaldoLibre) {
          mensaje200OK = "Se modificó la justificación correctamente";
        } else {
          mensaje200OK = "La justificación fue registrada satisfactoriamente";
        }
        Swal.fire({
          title: "¡Información!",
          text: mensaje200OK,
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        }).then(() => {
          $("#modalAgregarJustificacionArmonizacion").modal("hide");
          ajaxProyectosSaldoLibreAfectacion();
        });
        return;
      } else {
        GLOBAL_huboCambiosEnContinuidadProyectoSeleccionado = false;
      }
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      }).then(() => {
        $("#modalAgregarJustificacionArmonizacion").modal("hide");
        ajaxProyectosSaldoLibreAfectacion();
      });
    },
    error: function (response) {
      GLOBAL_huboCambiosEnContinuidadProyectoSeleccionado = false;
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {
      $("#botonGuardarJustificacionContinuidadProyecto").prop(
        "disabled",
        false
      );
    },
  });
}

function ajaxEliminarProyecto() {

  $.ajax({
    type: "POST",
    url: "/Segplan/eliminarPddArmonizacionProy",
    data: $("#deleteFormularioPddArmonizacionProyDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      }).then(() => {
        // ajaxObtenerDistribucionSaldoLibreAfectacion();
        ajaxProyectosSaldoLibreAfectacion();
      });
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {},
  });
}

function limpiarTablas(){
  destruirDataTableFront("idTablaDistribucionSaldoLibreAfectacion");
  construirDatos_idTablaDistribucionSaldoLibreAfectacion([]);
  crearDataTable_idTablaDistribucionSaldoLibreAfectacion();

  destruirDataTableFront("idTablaSaldoLibreAfectacion");
  construirDatos_idTablaSaldoLibreAfectacion([]);
  crearDataTable_idTablaSaldoLibreAfectacion();
}

function ajaxAbrirProcesoArmonizacion() {
  $("#cerrarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad)
  $("#cerrarArmoFormularioPddArmonizacionProyDTO__idPlanSaliente").val($('#encabezado2_codigo_pdd_saliente').val())
  $.ajax({
    type: "POST",
    url: "/Segplan/abrirProcesoArmonizacionEntidad",
    data: $("#cerrarArmoFormularioPddArmonizacionProyDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      $("#validacionResponsable19IP").attr('readonly', false);  
      document.getElementById("estadoEntidd").innerHTML = "Abierto";
      $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      }).then(() => {
        ajaxProyectosSaldoLibreAfectacion();
      });
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {},
  });
}

function configurarMensajeEntidadesFinalizacionProceso(datos) {
  let entidades = "";

  datos.forEach((element) => {
    let LI = `<li class="text-left" style="border-bottom: 1px solid rgba(0,0,0,.2); width: 90%;">${element.codigoEntidad} - ${GLOBAL_mapaTodasLasEntidadesSeguridad.get(element.codigoEntidad)}</li>`;
    entidades += LI;
  });
  return `
  <h4>Existen entidades que no han cerrado el proceso de armonización</h4>
  <ul style="overflow-y: scroll; overflow-x: scroll; height: 50vh;">${entidades}</ul>`;
}

function ajaxFinalizarProcesoArmonizacion() {

  $.ajax({
    type: "POST",
    url: "/Segplan/finalizarProcesoArmonizacion",
    data: {idPlanDesarrollo: $('#encabezado2_codigo_pdd_saliente').val(), codigoEntidad: GLOBAL_codigoEntidad},
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      if (response.codigoRespuesta === 200) {
        $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
        $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
        $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
        if(MODEL_esAdminAFS){
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
        }
        document.getElementById("estadoEntidd").innerHTML = "Finalizado";
        // limpiarTablas();
        Swal.fire({
          title: "¡Información!",
          text: response.msgRespuesta,
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        })
      } else {
        if (response.entidadesSinArmonizacion.length !== 0) {
          let mensaje = configurarMensajeEntidadesFinalizacionProceso(response.entidadesSinArmonizacion);
          Swal.fire({
            title: "¡Información!",
            html: mensaje,
            confirmButtonText: "Aceptar",
            allowOutsideClick: () => false,
          }).then(() => {
            ajaxProyectosSaldoLibreAfectacion();
          });
        } else {
          Swal.fire({
            title: "¡Información!",
            text: response.msgRespuesta,
            confirmButtonText: "Aceptar",
            allowOutsideClick: () => false,
          }).then(() => {
            // ajaxProyectosSaldoLibreAfectacion();
          });
        }
      }
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {},
  });
}

function ajaxCargarInformacionArmonizacionParaConsulta(){
  $.ajax({
    type: "POST",
    url: "/Segplan/obtenerInformacionArmonizacionParaConsulta",
    data: $("#consultarArmoFormularioPddArmonizacionProyDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      limpiarDatos();
      Swal.close();
      if(response.estadoPddEntArmonizacion==null || response.estadoPddEntArmonizacion=="1"){
        $('#estadoEntidd').html("Abierto");
      }else if(response.estadoPddEntArmonizacion=="0"){
        $('#estadoEntidd').html("Cerrado");
      }else if(response.estadoPddEntArmonizacion=="2"){
        $('#estadoEntidd').html("Finalizado");
      }

      let estado = $('#estadoEntidd').text();
      if(estado == "Cerrado"){
        $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
        $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
        $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',false);
      }else if(estado == "Finalizado"){
        $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
        $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
        $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
        if(MODEL_esAdminAFS){
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
        }
      }else{
        $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',false);
        $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
        $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
      }
      if (response.codigoRespuesta === 200) {
        destruirDataTableFront("idTablaSaldoLibreAfectacion");
        construirDatos_idTablaSaldoLibreAfectacionParaConsulta(response.lstObjectsDTO);
        crearDataTable_idTablaSaldoLibreAfectacion();
         
         
       
        destruirDataTableFront("idTablaDistribucionSaldoLibreAfectacion");
        console.log("wer------------------")
        console.log(response.lstObjectsDTO2)
        
        construirDatos_idTablaDistribucionSaldoLibreAfectacionParaConsulta(response.lstObjectsDTO2);
        crearDataTable_idTablaDistribucionSaldoLibreAfectacion();

        $("#textParametroFechaLimite2").html(
          `Presupuesto definitivo con corte al ${response.parametroSistemaFechaLimiteArmonizacion}`
        );
        $("#textParametroFechaLimite3").html(
          `Ejecución Presupuestal con corte al ${response.parametroSistemaFechaLimiteArmonizacion}`
        );
        $("#validacionResponsable19IP").val(
          response.validacionResponsable
        );
      }
      
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {},
  });
}

function ajaxCerrarProcesoArmonizacion() {
  $("#cerrarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad)
  $("#cerrarArmoFormularioPddArmonizacionProyDTO__idPlanSaliente").val($('#encabezado2_codigo_pdd_saliente').val())
  $.ajax({
    type: "POST",
    url: "/Segplan/cerrarProcesoArmonizacionEntidad",
    data: $("#cerrarArmoFormularioPddArmonizacionProyDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        html: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      }).then(() => {
        if(response.codigoRespuesta === 200){
          $("#validacionResponsable19IP").attr('readonly', true); 
          document.getElementById("estadoEntidd").innerHTML = "Cerrado";	
          ajaxProyectosSaldoLibreAfectacion();
        }
      });
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {},
  });
}

function limpiarCamposFormulario_formularioPddArmonizacionProyDTO(){
  $(".claseAuxLimpiarFormulariosProy").val("");
}

function ajaxAgregarEditarProyectoNuevoArmonizacion() {
  $("#botonGuardarNuevoProyectoArmonizacion").prop("disabled", true);
  $.ajax({
    type: "POST",
    url: "/Segplan/registrarEditarPddArmonizacionProy",
    data: $("#formularioAgregarEditarNuevoProyectoArmonizacion").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      if (response.codigoRespuesta === 200) {
        Swal.fire({
          title: "¡Información!",
          text: response.msgRespuesta,
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        }).then(() => {
          $("#modalAgregarProyectoArmonizacion").modal("hide");
          // ajaxObtenerDistribucionSaldoLibreAfectacion();
          ajaxProyectosSaldoLibreAfectacion();
        });
      } else {
        Swal.fire({
          title: "¡Información!",
          text: response.msgRespuesta,
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
      }
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {
      $("#botonGuardarNuevoProyectoArmonizacion").prop("disabled", false);
    },
  });
}

// function ajaxProyectosSaldoLibreAfectacion() {
//   Swal.fire({
//     title: "Cargando...",
//     allowOutsideClick: () => !Swal.isLoading(),
//     onBeforeOpen: () => {
//       Swal.showLoading();
//     },
//   });
//   $.when(
//     ajaxProyectosSaldoLibreAfectacion(),
//     ajaxObtenerDistribucionSaldoLibreAfectacion()
//   )
//     .done(function () {
//       Swal.close();
//     })
//     .catch(function () {
//       Swal.close();
//       Swal.fire({
//         title: "Oops...",
//         text: "Algo salió mal",
//       });
//     });
// }

function ajaxObtenerDistribucionSaldoLibreAfectacion() {
  return $.ajax({
    type: "POST",
    url: "/Segplan/obtenerSaldoLibreAfectacionEntidad",
    data: $("#formularioPddEntArmonizacionDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      if (response.codigoRespuesta === 200) {
        GLOBAL_estadoArmonizacionEntidad = true;
        if (response.estadoPddEntArmonizacion === "0") {
          document.getElementById("estadoEntidd").innerHTML = "Cerrado";	
          $("#validacionResponsable19IP").attr('readonly', true);	
          GLOBAL_estadoArmonizacionEntidad = false;
        }else{
            document.getElementById("estadoEntidd").innerHTML = "Abierto";	
        }

        let estado = $('#estadoEntidd').text();
        if(estado == "Cerrado"){
          $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
          $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',false);
        }else if(estado == "Finalizado"){
          $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
          if(MODEL_esAdminAFS){
            $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
          }
        }else{
          $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',false);
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
        }
   
        destruirDataTableFront("idTablaDistribucionSaldoLibreAfectacion");
        construirDatos_idTablaDistribucionSaldoLibreAfectacion(
          response.lstObjectsDTO
        );
        crearDataTable_idTablaDistribucionSaldoLibreAfectacion();
        
        // $("#enlace-distribucion-saldo-libre-afectacion").tab("show");
      } else {
        Swal.fire({
          title: "¡Información!",
          text: response.msgRespuesta,
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
      }
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {},
  });
}

function cargarSelectProyectosAgregacion(datos) {
  $("#selectNombreProyectoNuevoArmonizacion").empty();
  let newOption = new Option("Seleccione una opción", "", false, false);
  $("#selectNombreProyectoNuevoArmonizacion")
    .append(newOption)
    .trigger("change");
    datos.forEach(function (item) {
    let data = {
      id: item.codigoProyecto,
      text: item.codigoProyecto+" - "+item.nombreProyecto,
    };
    let newOption = new Option(data.text, data.id, false, false);
    $("#selectNombreProyectoNuevoArmonizacion")
      .append(newOption)
      .trigger("change");
  });
}

function limpiarFormularioAgregarProyectoNuevoArmonizacion(){
  $(".requerido").removeClass("requerido");
  $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").val("");
  $("#campoJustificacionProyectoNuevoArmonizacion").val("");
}

function ajaxProyectosParaAgregacionArmonizacion() {
  return $.ajax({
    type: "POST",
    url: "/Segplan/obtenerProyectosParaAgregacionArmonizacion",
    data: $("#formularioPddEntArmonizacionDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      cargarSelectProyectosAgregacion(response.lstObjectsDTO);
      limpiarFormularioAgregarProyectoNuevoArmonizacion();
      $("#modalAgregarProyectoArmonizacion").modal("show");
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
    complete: function () {
    },
  });
}

function ajaxProyectosSaldoLibreAfectacion() {
  let estado = $('#estadoEntidd').text();
  if(estado == "Cerrado"){
    $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
    $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
    $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',false);
  }else if(estado == "Finalizado"){
    $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
    $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
    $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
    if(MODEL_esAdminAFS){
      $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
    }
  }else{
    $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',false);
    $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
    $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
  }
  return $.ajax({
    type: "POST",
    url: "/Segplan/obtenerArmonizacionEntidad",
    data: $("#formularioPddEntArmonizacionDTO").serialize(),
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (response) {
      Swal.close();
      if(response.lstObjectsDTO.length>0){
        $('#botonCargarInformacionPresupuestal').attr('disabled',true);
      }
      if (response.codigoRespuesta === 200) {
        GLOBAL_accionCargarInfoPresupuestal = true;
        destruirDataTableFront("idTablaSaldoLibreAfectacion");
        construirDatos_idTablaSaldoLibreAfectacion(response.lstObjectsDTO);
        
        $("#campoIdEntArmonizaAgregacionProyectoNuevoArmonizacion").val(
          response.idEntArmoniza
        );
        $("#validacionResponsable19IP").val(
          response.validacionResponsable
        );
        $("#cerrarArmoFormularioPddArmonizacionProyDTO__validacionResponsable").val(
          response.validacionResponsable
        );
        $("#textParametroFechaLimite2").html(
          `Presupuesto definitivo con corte al ${response.parametroSistemaFechaLimiteArmonizacion}`
        );
        $("#textParametroFechaLimite3").html(
          `Ejecución Presupuestal con corte al ${response.parametroSistemaFechaLimiteArmonizacion}`
        );
        ajaxObtenerDistribucionSaldoLibreAfectacion();
      } else {
        Swal.fire({
          title: "¡Información!",
          text: response.msgRespuesta,
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
        $("#campoIdEntArmonizaAgregacionProyectoNuevoArmonizacion").val("");
      }
    },
    error: function (response) {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: response.msgRespuesta,
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
      $("#campoIdEntArmonizaAgregacionProyectoNuevoArmonizacion").val("");
    },
    complete: function () {
      
    },
  });
}

function cargarDatosPantalla() {
  $("#encabezado1_vigencia_pdd_saliente").val(anioVigente);

  if (PDDSeleccionado.idLsEstadoPlan == idLsEstadoPddFinalizado){ 
   
	  $("#encabezado2_codigo_pdd_saliente").val(PDDSeleccionado.idPlanDesarrollo);
	  $("#encabezado2_nombre_pdd_saliente").val(PDDSeleccionado.nombrePlan);
	  
	  $("#encabezado2_codigo_pdd_entrante").val(MODEL_pddDTOFinalizado.idPddEntrante);
	  $("#encabezado2_nombre_pdd_entrante").val(MODEL_pddDTOFinalizado.stringPddEntrante);
	    
  }else{
	  $("#encabezado2_codigo_pdd_saliente").val(MODEL_pddSaliente.idPlanDesarrollo);
	  $("#encabezado2_nombre_pdd_saliente").val(MODEL_pddSaliente.nombrePlan);
	  
	  $("#encabezado2_codigo_pdd_entrante").val(MODEL_pddEntrante.idPlanDesarrollo);
	  $("#encabezado2_nombre_pdd_entrante").val(MODEL_pddEntrante.nombrePlan);
  }
  if(MODEL_consultarInfoArmonizacion){
			
			$("#encabezado1_vigencia_pdd_saliente").val(anioVigente);
	}
 
  //formularios
  $("#formularioPddEntArmonizacionDTO__idPlanDesarrollo").val(MODEL_pddSaliente.idPlanDesarrollo);
  $("#formularioPddEntArmonizacionDTO__ultimaVigenciaPddSaliente").val(MODEL_pddSaliente.yearFinal);
  $("#formularioPddEntArmonizacionDTO__yearInicioPddSaliente").val(MODEL_pddSaliente.yearInicio);
  $("#cerrarArmoFormularioPddArmonizacionProyDTO__esAdminAFS").val(MODEL_esAdminAFS);
  $("#consultarArmoFormularioPddArmonizacionProyDTO__idPlanDesarrollo").val(MODEL_pddDTOPantallaAnterior.idPlanDesarrollo);
}

function eventosConsulta(){
  $("#select_codigosEntidadesAFS").on("select2:select", function (e) {
    
    if($(this).val() === ""){
      $('#estadoEntidd').html("")
      $("#select_nombresEntidadesAFS").val("").trigger("change");
      limpiarDatos();
    }else{
      
      $("#select_nombresEntidadesAFS").val(e.params.data.text).trigger("change");
      GLOBAL_codigoEntidad = e.params.data.text;
      $("#formularioPddEntArmonizacionDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
      $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
      ajaxCargarInformacionArmonizacionParaConsulta();
    }
    
    
  });

  $("#select_nombresEntidadesAFS").on("select2:select", function (e) {
    
    if($(this).val() === ""){
      $('#estadoEntidd').html("")
      $("#select_codigosEntidadesAFS").val("").trigger("change");
      limpiarDatos();
    }else{
      
      $("#select_codigosEntidadesAFS").val(e.params.data.text).trigger("change");
      GLOBAL_codigoEntidad = e.params.data.id;
      $("#formularioPddEntArmonizacionDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
      $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
      ajaxCargarInformacionArmonizacionParaConsulta();
    }
    
  });

  $("#enlace-distribucion-saldo-libre-afectacion").click(function (e) { 
    e.preventDefault();
    $("#enlace-distribucion-saldo-libre-afectacion").tab("show")
  });
  
  $("#btnSeguirDistribucionSaldoLibre").click(function (e) { 
    e.preventDefault();
    $("#enlace-distribucion-saldo-libre-afectacion").tab("show")
  });

  $("#botonCargarInformacionPresupuestal").click(function (e) {
    e.preventDefault();
    ajaxCargarInformacionArmonizacionParaConsulta();
  });
}

function eventos() {

  agregarEventosInputsFormatoMonedaBigJs("inputFormatoMonedaArmonizacion");

  $("#select_codigosEntidadesAFS").on("select2:select", function (e) {
    if($(this).val() === ""){
      document.getElementById("estadoEntidd").innerHTML = "";	
      $('#nav-saldo-libre-afectacion').tab('show');
      $('#enlace-saldo-libre-afectacion').addClass('active');
      $('#enlace-distribucion-saldo-libre-afectacion').removeClass('active');
      $('#nav-distribucion-saldo-libre-afectacion').removeClass('active');
      $("#select_nombresEntidadesAFS").val("").trigger("change");
      
      GLOBAL_codigoEntidad = "";
      $("#formularioPddEntArmonizacionDTO__codigoEntidad").val("");
      $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val("");
      destruirDataTableFront("idTablaSaldoLibreAfectacion");
      crearDataTable_idTablaSaldoLibreAfectacion();
      destruirDataTableFront("idTablaDistribucionSaldoLibreAfectacion");
      crearDataTable_idTablaDistribucionSaldoLibreAfectacion();
      $('#campoParaMostrarTotalSaldoLibreAfectacion').val('$0,00');
      $('#campoParaMostrarTotalDistribucionSaldoLibreAfectacion').val('$0,00');
      $('#campoDiferenciaParaMostraEnRojoSiNoEsCero').val('$0,00');
      $('#campoDiferenciaParaMostraEnRojoSiNoEsCero').removeClass('text-danger');
      $('#validacionResponsable19IP').val("");
      $('#botonCargarInformacionPresupuestal').attr('disabled',true);
    }else{
        $("#select_nombresEntidadesAFS").val(e.params.data.text).trigger("change");
        GLOBAL_codigoEntidad = e.params.data.text;
        $("#formularioPddEntArmonizacionDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
        $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
        let idPlanSaliente = 0;
        if (PDDSeleccionado.idLsEstadoPlan == idLsEstadoPddFinalizado){
          idPlanSaliente =PDDSeleccionado.idPlanDesarrollo;
        }else{
          idPlanSaliente = MODEL_pddSaliente.idPlanDesarrollo;
        }
        let promesa = $.ajax({
        type: "GET",
        url: "/Segplan/conusltarArmonizacionPorEntidad/"+GLOBAL_codigoEntidad+"/"+idPlanSaliente,
     
        beforeSend: function () {
          Swal.fire({
            title: 'Cargando...',
            position: 'top',
            allowOutsideClick: () => !Swal.isLoading(),
            onBeforeOpen: () => {
              Swal.showLoading();
            }
          });
        },
        success: function (response) {
          
        }
      });
      $.when(promesa).done(function (data){
            Swal.close();
           let cant = data.lstObjectsDTO.length;
           
           if (data.estadoPddEntArmonizacion == null || data.estadoPddEntArmonizacion == "1" ){
        	   document.getElementById("estadoEntidd").innerHTML = "Abierto";
        	   $('#validacionResponsable19IP').attr('readonly', false)
           }else{
        	   document.getElementById("estadoEntidd").innerHTML = "Cerrado";
        	   $('#validacionResponsable19IP').attr('readonly', true)
           }

        let estado = $('#estadoEntidd').text();
        if(estado == "Cerrado"){
          $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
          $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',false);
        }else if(estado == "Finalizado"){
          $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
          if(MODEL_esAdminAFS){
            $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',false);
          }
        }else{
          $('#botonCerrarProcesoArmonizacion19IP').attr('disabled',false);
          $('#botonAbrirProcesoArmonizacion19IP').attr('disabled',true);
          $('#botonFinalizarProcesoArmonizacion19IP').attr('disabled',true);
        }
         
           if(cant>0){
            $('#botonCargarInformacionPresupuestal').attr('disabled',true);
            ajaxProyectosSaldoLibreAfectacion();
            construirDatos_idTablaSaldoLibreAfectacion(data.lstObjectsDTO);
            
           
            
            
          }else{
            limpiarDatos();
          
          }
          $('#validacionResponsable19IP').val(data.validacionResponsable).trigger('input');
      })
      
    }
    
  });

  $("#select_nombresEntidadesAFS").on("select2:select", function (e) {
    if($(this).val() === ""){
      document.getElementById("estadoEntidd").innerHTML = "";	
      $('#botonCargarInformacionPresupuestal').attr('disabled',true);
      $('#nav-saldo-libre-afectacion').tab('show');
      $('#enlace-saldo-libre-afectacion').addClass('active');
      $('#enlace-distribucion-saldo-libre-afectacion').removeClass('active');
      $('#nav-distribucion-saldo-libre-afectacion').removeClass('active');
      $("#select_codigosEntidadesAFS").val("").trigger("change");
      
      GLOBAL_codigoEntidad = "";
      $("#formularioPddEntArmonizacionDTO__codigoEntidad").val("");
      $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val("");
     
      destruirDataTableFront("idTablaSaldoLibreAfectacion");
      crearDataTable_idTablaSaldoLibreAfectacion();
      destruirDataTableFront("idTablaDistribucionSaldoLibreAfectacion");
      crearDataTable_idTablaDistribucionSaldoLibreAfectacion();
      $('#campoParaMostrarTotalSaldoLibreAfectacion').val('$0,00');
      $('#campoParaMostrarTotalDistribucionSaldoLibreAfectacion').val('$0,00');
      $('#campoDiferenciaParaMostraEnRojoSiNoEsCero').val('$0,00');
      $('#campoDiferenciaParaMostraEnRojoSiNoEsCero').removeClass('text-danger');
      $('#validacionResponsable19IP').val("");
    }else{
      $("#select_codigosEntidadesAFS").val(e.params.data.text).trigger("change");
      GLOBAL_codigoEntidad = e.params.data.id;
      $("#formularioPddEntArmonizacionDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
      $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
      let idPlanSaliente = 0;
      if (PDDSeleccionado.idLsEstadoPlan == idLsEstadoPddFinalizado){
        idPlanSaliente =PDDSeleccionado.idPlanDesarrollo;
      }else{
        idPlanSaliente = MODEL_pddSaliente.idPlanDesarrollo;
      }
      let promesa = $.ajax({
        type: "GET",
        url: "/Segplan/conusltarArmonizacionPorEntidad/"+GLOBAL_codigoEntidad+"/"+idPlanSaliente,
     
        beforeSend: function () {
          Swal.fire({
            title: 'Cargando...',
            position: 'top',
            allowOutsideClick: () => !Swal.isLoading(),
            onBeforeOpen: () => {
              Swal.showLoading();
            }
          });
        },
        success: function (response) {
          
        }
      });
      $.when(promesa).done(function (data){
            Swal.close();
           let cant = data.lstObjectsDTO.length;
           console.log(data.validacionResponsable);
          
           if (data.estadoPddEntArmonizacion == null || data.estadoPddEntArmonizacion == "1" ){
        	   document.getElementById("estadoEntidd").innerHTML = "Abierto";
        	   $('#validacionResponsable19IP').attr('readonly', false)
           }else{
        	   document.getElementById("estadoEntidd").innerHTML = "Cerrado";
        	   $('#validacionResponsable19IP').attr('readonly', true)
           }
         
           
           if(cant>0){
            $('#botonCargarInformacionPresupuestal').attr('disabled',true);
            construirDatos_idTablaSaldoLibreAfectacion(data.lstObjectsDTO);
            ajaxProyectosSaldoLibreAfectacion();
           
            
            
          }else{
            limpiarDatos();
         
          }
          $('#validacionResponsable19IP').val(data.validacionResponsable).trigger('input');
      })
      
      
    }
   
  });
  
  $("#botonCargarInformacionPresupuestal").click(function (e) {
    e.preventDefault();
    if (GLOBAL_elUsuarioTieneMasDeUnaEntidaAsociada) {
      if (validarFormularioCargarInformacionPresupuestal()) {
        ajaxProyectosSaldoLibreAfectacion();
      } else {
        Swal.fire({
          title: "¡Advertencia!",
          text: "Existen campos obligatorios que no se han registrado",
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
      }
    } else {
      ajaxProyectosSaldoLibreAfectacion();
    }
  });

  $("#botonGuardarJustificacionContinuidadProyecto").click(function (e) {
    e.preventDefault();
    if (validarFormularioAgregarEditarJustificacionContinuidadProyecto()) {
      ajaxAgregarJustificacionProyecto();
    } else {
      Swal.fire({
        title: "¡Advertencia!",
        text: "Existen campos obligatorios que no se han registrado",
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    }
  });

  $("#descripcionJustificacionContinuidadPddArmonizacionProy").change(function (e) {
    e.preventDefault();
    $("#formularioPddArmonizacionProyDTO__justificacion").val($(this).val());
  });

  $("#botonGuardarNuevoProyectoArmonizacion").click(function (e) {
    e.preventDefault();
    $("#campoCodigoEntidadAgregacionProyectoNuevoArmonizacion").val(GLOBAL_codigoEntidad);
    $("#campoIdProyectoInversionAgregacionProyectoNuevoArmonizacion").val($('#encabezado2_codigo_pdd_saliente').val());
    let respuestaValidacion = validarFormularioAgregarProyectoNuevoArmonizacion();
    if (respuestaValidacion[0]) {
      ajaxAgregarEditarProyectoNuevoArmonizacion();
    } else {
      Swal.fire({
        title: "¡Advertencia!",
        text: respuestaValidacion[1],
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    }
  });

  $("#modalAgregarJustificacionArmonizacion").on("hidden.bs.modal", function (e) {
    if(!GLOBAL_huboCambiosEnContinuidadProyectoSeleccionado){
      cambiarEstadoEnPantallaRadioButtonProyectoSeleccionado();
    }
  })

  $("#botonAgregarProyectoArmonizacion19").click(function (e) {
    e.preventDefault();
    if(!GLOBAL_estadoArmonizacionEntidad){
      return false;
    }
    $("#modalAgregarEditarProyectoTabDistribucionSaldoID").html("Agregar proyecto");
    cambiarValorInputProyNuevoA_1();
    configurarModalParaAgregacion();
    if (GLOBAL_elUsuarioTieneMasDeUnaEntidaAsociada) {
      if (validarFormularioCargarInformacionPresupuestal()) {
        ajaxProyectosParaAgregacionArmonizacion();
      } else {
        Swal.fire({
          title: "¡Advertencia!",
          text: "Existen campos obligatorios que no se han registrado",
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
      }
    } else {
      ajaxProyectosParaAgregacionArmonizacion();
    }
  });

  $("#selectNombreProyectoNuevoArmonizacion").change(function (e) {
    e.preventDefault();
    $("#campoDenominacionAgregacionProyectoNuevoArmonizacion").val(
      $(this).select2("data")[0].text
    );
    $("#campoCodigoProyectoAgregacionProyectoNuevoArmonizacion").val(
      $(this).val()
    );
  });

  $("#btnSeguirDistribucionSaldoLibre").click(function (e) {
    e.preventDefault();
   
    $('#enlace-distribucion-saldo-libre-afectacion').tab('show');
    
  });

  $("#enlace-distribucion-saldo-libre-afectacion").click(function (e) {
    e.preventDefault();
    $("#enlace-distribucion-saldo-libre-afectacion").tab("show")
    // if(GLOBAL_accionCargarInfoPresupuestal){
    //   accionPasarATabDistribucion();
    // }
  });

  $("#botonAbrirProcesoArmonizacion19IP").click(function (e) {
    e.preventDefault();
    ajaxAbrirProcesoArmonizacion();
  });

  $("#botonCerrarProcesoArmonizacion19IP").click(function (e) {
    e.preventDefault();
    console.log($("#validacionResponsable19IP").val());
    if($("#validacionResponsable19IP").val() === ""){
        Swal.fire({
          title: "¡Advertencia!",
          text: "Existen campos obligatorios que no se han registrado",
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
        $("#validacionResponsable19IP").addClass("requerido");
    }else{
        $("#validacionResponsable19IP").removeClass("requerido");
        ajaxCerrarProcesoArmonizacion();
    }
  });

  $("#validacionResponsable19IP").on("input", function () {
    $("#cerrarArmoFormularioPddArmonizacionProyDTO__validacionResponsable").val(
      $(this).val()
    );
  });

  $("#botonFinalizarProcesoArmonizacion19IP").click(function (e) {
    e.preventDefault();
    if(MODEL_esAdminAFS){
      ajaxFinalizarProcesoArmonizacion();
    }
  });

  // $("#enlace-distribucion-saldo-libre-afectacion").click(function (e) {
  //   e.preventDefault();
  //   $("#enlace-distribucion-saldo-libre-afectacion").tab("show");
  //   ajaxObtenerDistribucionSaldoLibreAfectacion();
  // });
}

function validarAccionPasarTabDistribucion() {
  if (GLOBAL_elUsuarioTieneMasDeUnaEntidaAsociada) {
    return validarFormularioCargarInformacionPresupuestal();
  } else {
    return true;
  }
}

function accionPasarATabDistribucion() {
  if (validarAccionPasarTabDistribucion()) {
   
    ajaxObtenerDistribucionSaldoLibreAfectacion();
  } else {
    Swal.fire({
      title: "¡Advertencia!",
      text: "Existen campos obligatorios que no se han registrado",
      confirmButtonText: "Aceptar",
      allowOutsideClick: () => false,
    });
  }
}

function cambiarValorInputProyNuevoA_1(){
  $("#campoProyNuevoAgregacionProyectoNuevoArmonizacion").val("1");
}

function cambiarValorInputProyNuevoA_0(){
  $("#campoProyNuevoAgregacionProyectoNuevoArmonizacion").val("0");
}

function cambiarEstadoEnPantallaRadioButtonProyectoSeleccionado(){
  if(GLOBAL_proyectoAnteriorJustificacionContinuidad.continua === 1){
    $($(`input[name=continuaNameAuxPddArmonizaProy${GLOBAL_proyectoAnteriorJustificacionContinuidad.idArmonizaProy}]`)[0]).prop("checked", true).trigger("change");
  }else if(GLOBAL_proyectoAnteriorJustificacionContinuidad.continua === 0){
    $($(`input[name=continuaNameAuxPddArmonizaProy${GLOBAL_proyectoAnteriorJustificacionContinuidad.idArmonizaProy}]`)[1]).prop("checked", true).trigger("change");
  }else{
    $($(`input[name=continuaNameAuxPddArmonizaProy${GLOBAL_proyectoAnteriorJustificacionContinuidad.idArmonizaProy}]`)[0]).prop("checked", false).trigger("change");
    $($(`input[name=continuaNameAuxPddArmonizaProy${GLOBAL_proyectoAnteriorJustificacionContinuidad.idArmonizaProy}]`)[1]).prop("checked", false).trigger("change");
  }
}

function limpiarCamposObligatorios() {
  $(".requerido").removeClass("requerido");
}

function validarFormularioAgregarProyectoNuevoArmonizacion() {
  let respuesta = [true, ""];
  let validacionCamposObligatorios = true;
  let validacionPresupuestoAsignado = true;
  let validacionPresupuestoAsignado_CERO = true;
  let camposValidacion = $(".requeridoProyectoNuevoArmonizacion");
  for (var i = 0; i < camposValidacion.length; i++) {
    if ($(camposValidacion[i]).val() === "" || $(camposValidacion[i]).val() === undefined || $(camposValidacion[i]).val() === null) {
      validacionCamposObligatorios = false;
      $(camposValidacion[i]).addClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").addClass("requerido");
    } else {
      $(camposValidacion[i]).removeClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").removeClass("requerido");
    }
  }
  
  if(!validacionCamposObligatorios){
    respuesta[0] = false;
    respuesta[1] = "Existen campos obligatorios que no se han registrado";
    return respuesta;
  }
  
  let valorPresupuestoAsignado = $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").val();
  
  let resultadoValidacionPresupuestoAsignado = validarCampoMonedaBigJs(valorPresupuestoAsignado);
  if(resultadoValidacionPresupuestoAsignado[0]){
    $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion_peticion").val(resultadoValidacionPresupuestoAsignado[1]);
    $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").removeClass("requerido");
    if(new Big("0").cmp(new Big(resultadoValidacionPresupuestoAsignado[1])) === 0){
      validacionPresupuestoAsignado_CERO = false;
      $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").addClass("requerido");
    }else{
      $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").removeClass("requerido");
    }
  }else{
    $("#campoPresupuestoAsignadoProyectoNuevoArmonizacion").addClass("requerido");
    validacionPresupuestoAsignado = false;
  }

  if(!validacionPresupuestoAsignado_CERO){
    respuesta[0] = false;
    respuesta[1] = "El presupuesto asignado debe ser mayor a cero";
    return respuesta;
  }
  
  if(!validacionPresupuestoAsignado){
    respuesta[0] = false;
    respuesta[1] = "La longitud del campo supera lo establecido en base de datos (longitud entera = 20, longitud decimal = 2), intente nuevamente";
    return respuesta;
  }
  
  // const regex = /^[\s]*$/gm;
  // if($("#campoJustificacionProyectoNuevoArmonizacion").val().match(regex)){
  //   respuesta[0] = false;
  //   respuesta[1] = "Existen campos obligatorios que no se han registrado";
  //   $("#campoJustificacionProyectoNuevoArmonizacion").addClass("requerido");
  //   return respuesta;
  // }else{
  //   $("#campoJustificacionProyectoNuevoArmonizacion").removeClass("requerido");
  // }
  return respuesta;
}

function validarFormularioAgregarEditarJustificacionContinuidadProyecto() {
  let validacion = true;
  // const regex = /^[\s]*$/gm;
  let camposValidacion = $(".requeridoJustificacionProy");
  for (var i = 0; i < camposValidacion.length; i++) {
    if ($(camposValidacion[i]).val() === "" || $(camposValidacion[i]).val() === undefined || $(camposValidacion[i]).val() === null) {
      validacion = false;
      $(camposValidacion[i]).addClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").addClass("requerido");
    } else {
      $(camposValidacion[i]).removeClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").removeClass("requerido");
    }
  }
  if($("#descripcionJustificacionContinuidadPddArmonizacionProy").val().trim()  === ""){
    validacion = false;
    $("#descripcionJustificacionContinuidadPddArmonizacionProy").addClass("requerido");
  }else{
    $("#descripcionJustificacionContinuidadPddArmonizacionProy").removeClass("requerido");
  }
  return validacion;
}

function validarFormularioCargarInformacionPresupuestal() {
  let validacion = true;
  let camposValidacion = $(".inputArmonizacionRequerido");
  for (var i = 0; i < camposValidacion.length; i++) {
    if ($(camposValidacion[i]).val() === "" || $(camposValidacion[i]).val() === undefined || $(camposValidacion[i]).val() === null) {
      validacion = false;
      $(camposValidacion[i]).addClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").addClass("requerido");
    } else {
      $(camposValidacion[i]).removeClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").removeClass("requerido");
    }
  }
  return validacion;
}

function validarEventoCargaDistribucionSaldoLibreAfectacion() {
  let validacion = true;
  let camposValidacion = $(".inputArmonizacionRequerido");
  for (var i = 0; i < camposValidacion.length; i++) {
    if ($(camposValidacion[i]).val() === "" || $(camposValidacion[i]).val() === undefined || $(camposValidacion[i]).val() === null) {
      validacion = false;
      $(camposValidacion[i]).addClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").addClass("requerido");
    } else {
      $(camposValidacion[i]).removeClass("requerido");
      $(camposValidacion[i]).next().find(".select2-selection").removeClass("requerido");
    }
  }
  return validacion;
}

function validacionVistaAFS() {
  if (MODEL_todasLasEntidades.length > 1) {
    GLOBAL_elUsuarioTieneMasDeUnaEntidaAsociada = true;
    cargarTodasLasEntidadesAsociadas();
    $("#input_codigoEntidadeUsuario").addClass("d-none");
    $("#input_nombreEntidadeUsuario").addClass("d-none");
  } else if (MODEL_todasLasEntidades.length === 1) {
    GLOBAL_elUsuarioTieneMasDeUnaEntidaAsociada = false;
    $("#select_codigosEntidadesAFS").select2().next().hide();
    $("#select_nombresEntidadesAFS").select2().next().hide();
    $("#input_codigoEntidadeUsuario").val(MODEL_todasLasEntidades[0].codigoEntidad);
    $("#input_nombreEntidadeUsuario").val(MODEL_todasLasEntidades[0].nombreEntidad);
    GLOBAL_codigoEntidad = MODEL_todasLasEntidades[0].codigoEntidad;
    $("#formularioPddEntArmonizacionDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
    $("#consultarArmoFormularioPddArmonizacionProyDTO__codigoEntidad").val(GLOBAL_codigoEntidad);
    let idPlanSaliente = 0;
    if (PDDSeleccionado.idLsEstadoPlan == idLsEstadoPddFinalizado){
      idPlanSaliente =PDDSeleccionado.idPlanDesarrollo;
    }else{
      idPlanSaliente = MODEL_pddSaliente.idPlanDesarrollo;
    }
    if(!MODEL_consultarInfoArmonizacion){
      let promesa = $.ajax({
        type: "GET",
        url: "/Segplan/conusltarArmonizacionPorEntidad/"+GLOBAL_codigoEntidad+"/"+idPlanSaliente,
     
        beforeSend: function () {
          Swal.fire({
            title: 'Cargando...',
            position: 'top',
            allowOutsideClick: () => !Swal.isLoading(),
            onBeforeOpen: () => {
              Swal.showLoading();
            }
          });
        },
        success: function (response) {
          
        }
      });
      $.when(promesa).done(function (data){
            Swal.close();
           let cant = data.lstObjectsDTO.length;
           if(data.estadoPddEntArmonizacion==null || data.estadoPddEntArmonizacion!="1"){
              $('#estadoEntidd').html("Abierto");
              $('#validacionResponsable19IP').attr('readonly',true);
           }else{
              $('#estadoEntidd').html("Cerrado");
              $('#validacionResponsable19IP').attr('readonly',false);
           }
           if(cant>0){
            $('#botonCargarInformacionPresupuestal').attr('disabled',true);
            construirDatos_idTablaSaldoLibreAfectacion(data.lstObjectsDTO);
            ajaxProyectosSaldoLibreAfectacion();
           
            
            
          }else{
            $('#botonCargarInformacionPresupuestal').attr('disabled',false);
          }
      })
    }else{
      ajaxCargarInformacionArmonizacionParaConsulta();
    }
    
    
  }else{
    GLOBAL_elUsuarioTieneMasDeUnaEntidaAsociada = false;
    $("#select_codigosEntidadesAFS").select2().next().hide();
    $("#select_nombresEntidadesAFS").select2().next().hide();
  }
}

function cargarTodasLasEntidadesAsociadas() {
  $("#select_codigosEntidadesAFS").empty();
  $("#select_nombresEntidadesAFS").empty();
  let defaultOption = new Option("Seleccione una opción", "", false, false);
  let defaultOption1 = new Option("Seleccione una opción", "", false, false);
  $("#select_codigosEntidadesAFS").append(defaultOption).trigger("change");
  $("#select_nombresEntidadesAFS").append(defaultOption1).trigger("change");
  MODEL_todasLasEntidades.forEach(function (item) {
    let data = {
      id: item.codigoEntidad,
      text: item.nombreEntidad,
    };
    let opcionNombreEntidad = new Option(data.text, data.id, false, false);
    let opcionCodigoEntidad = new Option(data.id, data.text, false, false);
    $("#select_codigosEntidadesAFS").append(opcionCodigoEntidad).trigger("change");
    $("#select_nombresEntidadesAFS").append(opcionNombreEntidad).trigger("change");
  });
}

function crearDataTable_idTablaDistribucionSaldoLibreAfectacion() {
  agregarCamposFiltros_dataTable_Front("idTablaDistribucionSaldoLibreAfectacion");

  let dataTable = $("#idTablaDistribucionSaldoLibreAfectacion").DataTable({
	  language: {
      	"processing" : 'Cargando...',
          "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
          "infoEmpty": '<div class="formato">0 de 0.</div>',
          "infoFiltered": '<div class="formato">(filtrados de un total de _MAX_ registros)</div>',
          "zeroRecords": "No se han encontrado coincidencias.",
          "responsive": true,
          "paginate": {
              "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
              "last":  '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
              "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
              "previous":'<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
          },
          "lengthMenu": "_MENU_",
      },
    lengthMenu: [
      [5, 10, 25, 50, -1],
      [5, 10, 25, 50, "Todos"],
    ],
    pageLength: 5,
    columnDefs: [
      // { orderable: false, targets: -1, width: "70px" },
      { width: "9%", targets: 0 },
      // { width: "500px", targets: 1 },
      // { width: "350px", targets: 2 },
      // { width: "350px", targets: 3 },
    ],
    pagingType: "full_numbers",
    dom: "<'row'<'col-sm-5 col-md-7'>>" +
            "<'row'<'col-sm-8 col-md-7'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    initComplete: function () {
      // $("#idTablaDistribucionSaldoLibreAfectacion_info").addClass("ml-3 mr-2");
      $("div.dataTables_length select").addClass("formato-2");
    },
    footerCallback: function (row, data, start, end, display){
      if(data.length === 0) {
        $("#idTablaDistribucionSaldoLibreAfectacion__totalPresupuestoAsignado").html("");
      } else {
        let totalPresupuestoAsignado = new Big("0");
        data.forEach(element => {
          let aux1 = validarCampoMonedaBigJs(element[2])[1];

          totalPresupuestoAsignado = totalPresupuestoAsignado.add(aux1);
        });
        $("#idTablaDistribucionSaldoLibreAfectacion__totalPresupuestoAsignado").html(
          formatBigDecimalBigJs(totalPresupuestoAsignado.toFixed())
        );
      }
    }
  });

  agregarFunciomientoDeFiltrosDataTable(dataTable);
}
function crearDataTable_idTablaSaldoLibreAfectacion() {
  agregarCamposFiltros_dataTable_Front_tabla1("idTablaSaldoLibreAfectacion");

  let dataTable = $("#idTablaSaldoLibreAfectacion").DataTable({
	 language: {
      	"processing" : 'Cargando...',
          "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
          "infoEmpty": '<div class="formato">0 de 0.</div>',
          "infoFiltered": '<div class="formato">(filtrados de un total de _MAX_ registros)</div>',
          "zeroRecords": "No se han encontrado coincidencias.",
          "responsive": true,
          "paginate": {
              "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
              "last":  '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
              "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
              "previous":'<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
          },
          "lengthMenu": "_MENU_",
      },
    lengthMenu: [
      [5, 10, 25, 50, -1],
      [5, 10, 25, 50, "Todos"],
    ],
    pageLength: 5,
    pagingType: "full_numbers",
    columnDefs: [
      // { orderable: false, targets: -1, width: "220px" },
      { width: "9%", targets: 0 },
      // { width: "500px", targets: 1 },
      // { width: "350px", targets: 2 },
      // { width: "350px", targets: 3 },
      // { width: "350px", targets: 4 },
    ],
    dom : "<'row'<'col-sm-5 col-md-7'>>" +
    "<'row'<'col-sm-8 col-md-7'tr>>" +
    "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    initComplete: function () {
      $("#idTablaSaldoLibreAfectacion_info").addClass("ml-3 mr-2");
      $("div.dataTables_length select").addClass("formato-2");
    },
    footerCallback: function (row, data, start, end, display){
      if(data.length === 0) {
        $("#idTablaSaldoLibreAfectacion__totalPresupuestoDefinitivo").html("");
        $("#idTablaSaldoLibreAfectacion__totalEjecucionPresupuestal").html("");
        $("#idTablaSaldoLibreAfectacion__saldoLibreAfectacion").html("");
      } else {
        let totalPresupuestoDefinitivo = new Big("0");
        let totalEjecucionPresupuestal = new Big("0");
        let totalSaldoLibreAfectacion = new Big("0");
        data.forEach(element => {
          let aux1 = validarCampoMonedaBigJs(element[2])[1].replace(/,/g, ".");
          let aux2 = validarCampoMonedaBigJs(element[3])[1].replace(/,/g, ".");
          let aux3 = validarCampoMonedaBigJs(element[4])[1].replace(/,/g, ".");

          totalPresupuestoDefinitivo = totalPresupuestoDefinitivo.add(aux1);
          totalEjecucionPresupuestal = totalEjecucionPresupuestal.add(aux2);
          totalSaldoLibreAfectacion = totalSaldoLibreAfectacion.add(aux3);
        });


        $("#idTablaSaldoLibreAfectacion__totalPresupuestoDefinitivo").html(
          formatBigDecimalBigJs(totalPresupuestoDefinitivo.toFixed())
        );
        $("#idTablaSaldoLibreAfectacion__totalEjecucionPresupuestal").html(
          formatBigDecimalBigJs(totalEjecucionPresupuestal.toFixed())
        );
        $("#idTablaSaldoLibreAfectacion__saldoLibreAfectacion").html(
          formatBigDecimalBigJs(totalSaldoLibreAfectacion.toFixed())
        );
      }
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
              <input class="form-control NHSPDD_estilo_campo_filtro_datatable" type="text" placeholder="&#xf0b0; Filtrar"/>
              </div>
          </div>`
      );
    }
  });

  $(".NHSPDD_stopPropagation_aux").click(function (e) {
    e.stopPropagation();
  });
}

function agregarCamposFiltros_dataTable_Front_tabla1(idTabla) {
  let ultimo_indice = $(`#${idTabla} thead th`).length - 1;
  $(`#${idTabla} thead th`).each(function (i, obj) {
    if (i != ultimo_indice) {
      if (i === 2 || i === 3) {
        $(this).html(
          `
            <div class="form-group NHSPDD_centrado2 NHSPDD_stopPropagation_aux">
                <label id="textParametroFechaLimite${i}" for="th" class="blanco">
                    ${obj.textContent}
                </label>
                <div class="centrado">
                <input class="form-control NHSPDD_estilo_campo_filtro_datatable" type="text" placeholder="&#xf0b0; Filtrar"/>
                </div>
            </div>`
        );
      } else {
        $(this).html(
          `
            <div class="form-group NHSPDD_centrado2 NHSPDD_stopPropagation_aux">
                <label for="th" class="blanco">
                    ${obj.textContent}
                </label>
                <div class="centrado">
                <input class="form-control NHSPDD_estilo_campo_filtro_datatable" type="text" placeholder="&#xf0b0; Filtrar"/>
                </div>
            </div>`
        );
      }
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
function limpiarDatos(){
  destruirDataTableFront("idTablaSaldoLibreAfectacion");
  crearDataTable_idTablaSaldoLibreAfectacion();
  destruirDataTableFront("idTablaDistribucionSaldoLibreAfectacion");
  crearDataTable_idTablaDistribucionSaldoLibreAfectacion();
  $('#campoParaMostrarTotalSaldoLibreAfectacion').val('$0,00');
  $('#campoParaMostrarTotalDistribucionSaldoLibreAfectacion').val('$0,00');
  $('#campoDiferenciaParaMostraEnRojoSiNoEsCero').val('$0,00');
  $('#campoDiferenciaParaMostraEnRojoSiNoEsCero').removeClass('text-danger');
  $('#validacionResponsable19IP').val("");
  $('#validacionResponsable19IP').removeClass('requerido');
  $('#botonCargarInformacionPresupuestal').attr('disabled',false);
}
function initSelects2() {
  //selects sin modal

  ["#select_codigosEntidadesAFS", "#select_nombresEntidadesAFS"].forEach(
    (selector) => {
      $(selector).select2({
        language: {
          noResults: function () {
            return "No hay resultado";
          },
          searching: function () {
            return "Buscando..";
          },
        },
      });
    }
  );

  
  //
  
  $("#selectNombreProyectoNuevoArmonizacion").select2({
    dropdownParent: $("#modalAgregarProyectoArmonizacion"),
    language: {
      noResults: function () {
        return "No hay resultado";
      },
      searching: function () {
        return "Buscando..";
      },
    },
  });
}
