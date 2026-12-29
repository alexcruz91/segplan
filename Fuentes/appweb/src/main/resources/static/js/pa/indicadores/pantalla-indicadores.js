//Variables globales
let GLOBAL_ANIOS_VIGENCIA_PDD = [];
let ID_PA_INDICADOR;
let GLOBAL_TIPO_ANUALIZACION;
let magnitudGlobal;
let GLOBAL_TIPO_ANUALIZACION_CONSTANTE;
let TIPO_ANUALIZACION_SELECCIONADO;
let tienePermisosModificarDatosEntidad;
let tieneGestionCrudHabilitada;
let idPlanAperturaAnterior = 0;
// /*<![CDATA[*/
// let TIPOLOGIACRECIENTEGLOBAL = /*[[${tipologiaCreciente}]]*/;
// let TIPOLOGIADECRECIENTEGLOBAL = /*[[${tipologiaDecreciente}]]*/;
// let TIPOLOGIACONSTANTEGLOBAL = /*[[${tipologiaConstante}]]*/;
// /*]]>*/

///Script para la pantalla principal de indicadores
function main() {
  //accion documento cargado completamente
  $(document).ready(function () {
    agregarPddSelect();
    agregarFiltrosATabla();
    agregarFiltrosATablaEntidades();
    estilosSelect2();
    $("#btnEliminar").prop("disabled", true);
    $('#datemax').attr('disabled', true);
    // cargarVistaTablaIndicadores();

    //Select del plan de desarrollo
    $("#select_plan_desarrollo").on('change', function () {
      let idPdd = $(this).val();
      $("#select_Anio").empty();
      $("#select_Anio").append('<option value="" >Seleccione una opción</option>');
      $('#select_Anio').val("").trigger('change');
      if (idPdd != "") {
        obtenerVigenciasPdd(idPdd);
        // pintarArbolNivelesPdd($(this).val());
        agregarFiltrosATablaEntidades();
      }
    });

    $("#select_Anio").on('change', function () {
      let vigencia = $(this).val();
      if ($('#select_entidad').val() != "" && $('#select_Anio').val() != "") {

        // listarIndicadores();
        copiarIndicadoresAPaIndicadores();
      } else if ($('#select_Anio').val() == "") {
        $("#tablaIndicadorsIdPantallaIndicadores").DataTable().destroy();
        $("#tablaIndicadorsIdPantallaIndicadores tbody").empty();
        agregarFiltrosATabla();
        $("#dtablaEntidades").DataTable().destroy();
        $("#dtablaEntidades tbody").empty();
        agregarFiltrosATablaEntidades();
        $("#idBtnAnualizarProgramacion").prop("disabled", true);
      }
    });

    //Select de las entidades
    $("#select_entidad").on('change', function () {
      let entidad = $(this).val();
      if ($('#select_entidad').val() != "" && $('#select_Anio').val() != "") {
        // listarIndicadores();
        copiarIndicadoresAPaIndicadores();
      } else if ($('#select_entidad').val() == "") {
        $("#tablaIndicadorsIdPantallaIndicadores").DataTable().destroy();
        $("#tablaIndicadorsIdPantallaIndicadores tbody").empty();
        agregarFiltrosATabla();
        $("#dtablaEntidades").DataTable().destroy();
        $("#dtablaEntidades tbody").empty();
        agregarFiltrosATablaEntidades();
        $("#idBtnAnualizarProgramacion").prop("disabled", true);
      }
    });

    onload = function(){ 
      var ele = document.querySelectorAll('.validanumericos')[0];
      ele.onkeypress = function(e) {
         if(isNaN(this.value+String.fromCharCode(e.charCode)))
            return false;
      }
      ele.onpaste = function(e){
         e.preventDefault();
      }
    }

  });
  // acciones con el DOM
  acciones();
}

function agregarPddSelect(){
  $('#select_plan_desarrollo').empty();
	$('#select_plan_desarrollo').append(new Option("Seleccione una opción",""));
  for (let i = 0; i < ALLPDDS.length; i++) {
    if(ALLPDDS[i].idLsEstadoPlan != null && ALLPDDS[i].idLsEstadoPlan == PDDESTADOVIGENTEGLOBAL)
      $('#select_plan_desarrollo').append(new Option(ALLPDDS[i].idPlanDesarrollo+' - '+ ALLPDDS[i].nombrePlan,ALLPDDS[i].idPlanDesarrollo));
  }
}

//metodo que permite manejar las diferentes acciones sobre el DOM
function acciones() {
  // accion boton anualizar
  $("#idBtnAnualizarProgramacion").click(function () {
    if((esAdmin || tienePermisosModificarDatosEntidad) && tieneGestionCrudHabilitada){
      let valorFecha = $('#datemax').val();
      let deshabilitadoFecha = $('#datemax').attr('disabled');
      if(valorFecha !== "" && deshabilitadoFecha === undefined){
        limpiarModalAgregarGSCSPoblacion();
      }else if(deshabilitadoFecha !== undefined){
        limpiarModalAgregarGSCSPoblacion();
      }else{
        Swal.fire({
          title: "¡Información!",
          text: "Debe diligenciar la Fecha de línea base",
          confirmButtonText: 'Aceptar',
          allowOutsideClick: () => false
        })
      }
      // accionBotonAnualizar();
    }else if(!esAdmin && !tienePermisosModificarDatosEntidad){
      let mensaje = "No tiene permisos para modificar datos de la entidad seleccionada";
      Swal.fire({
        title: "¡Información!",
        text: mensaje,
        confirmButtonText: 'Aceptar',
        allowOutsideClick: () => false
      })
    }else{
      let mensaje = "La entidad ya se encuentra cerrada para gestionar información";
      Swal.fire({
        title: "¡Información!",
        text: mensaje,
        confirmButtonText: 'Aceptar',
        allowOutsideClick: () => false
      })
    }
  });
  // accion eliminar indicadores
  $("#btnEliminar").click(function () {
    if((esAdmin || tienePermisosModificarDatosEntidad) && tieneGestionCrudHabilitada){
      let idPaIndicador = document.getElementById('idPaIndicador').value;
      eliminarPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
    }else if(!esAdmin && !tienePermisosModificarDatosEntidad){
      let mensaje = "No tiene permisos para modificar datos de la entidad seleccionada";
      Swal.fire({
        title: "¡Información!",
        text: mensaje,
        confirmButtonText: 'Aceptar',
        allowOutsideClick: () => false
      })
    }else{
      let mensaje = "La entidad ya se encuentra cerrada para gestionar información";
      Swal.fire({
        title: "¡Información!",
        text: mensaje,
        confirmButtonText: 'Aceptar',
        allowOutsideClick: () => false
      })
    }
  });

}
// obtener vigencia del pdd
function obtenerVigenciasPdd(idPdd) {
  if (idPdd == "" || idPdd == undefined) {
    idPdd = -1;
  }
  $.ajax({
    type: "Get",
    url: "/Segplan/obtener-info-pdd-cierre-versiones/".concat(idPdd),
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
      llenarSelectVigencias(response);
    },
    error: function () {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: "Error de conexión",
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
  });
}


function editarIndicador(tbody, table) {
  $(tbody).on("click", "button#editarIndicadorAccion", function (e) {
    e.stopPropagation();
    let data = table.row($(this).parents("tr")).data();
    $("#modalEditarIndicadores").modal("show")
  });
}

// metodo para llenar vigencias de un pdd
function llenarSelectVigencias(response) {
  GLOBAL_ANIOS_VIGENCIA_PDD = []
  let $selectAnio = $("#select_Anio");
  $selectAnio.empty();
  let newOption = new Option("Seleccione una opción", "", false, false);
  $selectAnio.append(newOption);
  let anioInicial = 0;
  let anioFinal = 0;
  if (response != undefined || response != null) {
    anioInicial = parseInt(response.yearInicio);
    $('#datemax').attr('max', fechaActual);
    anioFinal = parseInt(response.yearFinal);
    for (let i = anioInicial; i <= anioFinal; i++) {
      GLOBAL_ANIOS_VIGENCIA_PDD.push(i)
      let data = {
        id: i,
        text: i,
      };
      let newOption = new Option(data.text, data.id, false, false);
      $selectAnio.append(newOption);
    }
  }
}
// accion al momento de querer realizar una anualizacion
function accionBotonAnualizar() {
  $("#modalAgregarAnualizacion").modal("show");
}
// accion al momento de querer editar un indicador
function accionBotonEditarIndicadores() {
  $("#modalEditarIndicadores").modal("show");
}
// funcion que agrega los estilos a los diferentes select
function estilosSelect2() {
  $.fn.modal.Constructor.prototype._enforceFocus = function () { };
  $(".js-example-basic-single").select2({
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
function pintarArbolNivelesPdd(idPdd) {
  let peticion = $.ajax({
    type: "Get",
    url: "/Segplan/obtenerEjesPilaresPdd/".concat(idPdd),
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

    },
    error: function () {
      Swal.close();
      Swal.fire({
        title: "¡Información!",
        text: "Error de conexión",
        confirmButtonText: "Aceptar",
        allowOutsideClick: () => false,
      });
    },
  });

  $.when(peticion).done(function (ejes) {

    let contenido = '';
    if (ejes.lstObjectsDTO != null) {
      for (var i = 0; i < ejes.lstObjectsDTO.length; i++) {
        // nivel1 = ejes[i].stringIdPddNivel;
        // document.getElementById("stringIdPddNivel").value = nivel1;
        contenido += '<ul id="menuBase1" class="padre' + ejes.lstObjectsDTO[i].idAtributo + '"><li class="alinearEjes">';
        contenido += '<span class="tituloPa nivel1Titulo despliega" id="titulo-' + ejes.lstObjectsDTO[i].idAtributo + '" onclick="funcionArbol(' + ejes.lstObjectsDTO[i].idAtributo + ', ' + ejes.lstObjectsDTO[i].codigoPddNivel + ', ' + ejes.lstObjectsDTO[i].proyectoEstrategico + ', \'' + ejes.lstObjectsDTO[i].denominacion + '\');"><img src="css/img/arbol-azul.png" id="' + ejes.lstObjectsDTO[i].idAtributo + '" class="flechas-despliegue">&nbsp;&nbsp;' + ejes.lstObjectsDTO[i].stringIdPddNivel + '</span><br>';
        contenido += '<input type="radio" name="nivelRadio" id="radio' + ejes.lstObjectsDTO[i].idAtributo + '" onclick="funcionArbol(' + ejes.lstObjectsDTO[i].idAtributo + ', ' + ejes.lstObjectsDTO[i].codigoPddNivel + ', ' + ejes.lstObjectsDTO[i].proyectoEstrategico + ', \'' + ejes.lstObjectsDTO[i].denominacion + '\');"><span class="titulo2">&nbsp;&nbsp;' + ejes.lstObjectsDTO[i].numero + ' - ' + ejes.lstObjectsDTO[i].denominacion + '</span>';
        contenido += '</ul></li></ul>';

      }
    }
    $('#menuBase').append(contenido);

    $.ajax({
      type: "Get",
      url: "/Segplan/consultarNivelesPddPa/".concat(idPdd),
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

      },
      error: function () {
        Swal.close();
        Swal.fire({
          title: "¡Información!",
          text: "Error de conexión",
          confirmButtonText: "Aceptar",
          allowOutsideClick: () => false,
        });
      },
    });
  });
}
function funcionArbol(idAtributo, codPddNivel, proyectoEstrategico, denominacion) {

  var consola = $('.padre' + idAtributo).find('ul');

  if ($("#titulo-" + idAtributo).hasClass('despliega')) {
    mostrarHijo(idAtributo, codPddNivel, proyectoEstrategico, denominacion);
    $("#titulo-" + idAtributo).addClass('claseLilaArbol');
    $("#titulo-" + idAtributo).find('img').attr("src", "css/img/arbol-morado.png");
    $("#titulo-" + idAtributo).removeClass('despliega');

    consola.slideDown();
  } else {

    $("#titulo-" + idAtributo).removeClass('claseLilaArbol');
    $("#titulo-" + idAtributo).find('img').attr("src", "css/img/arbol-azul.png");
    $("#titulo-" + idAtributo).addClass('despliega');

    consola.slideUp();
  }

}

function mostrarHijo(idAtributo, codPddNivel, proyectoEstrategico, denominacion) {

  $('#radio' + idAtributo).prop('checked', true);
  if (proyectoEstrategico == "0") {

    //peticion consultarhijos
    var data = $(this).serialize();
    // AJAX.
    let promesa = $.ajax({
      type: 'GET',
      url: '/Segplan/' + 'consultarHijos/' + idAtributo +"/"+false,
      data: data,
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
      success: function (data) {
      },
      error:
        function () {
          Swal.close();
        },
      complete: function () {
        Swal.close();
      }
    });

    $.when(promesa).done(function (data) {
      Swal.close();

      for (var i = 0; i < data.lstObjectsDTO.length; i++) {
        $('.' + 'padre' + data.lstObjectsDTO[i].idAtributo).remove();
        var contenido = "";
        contenido += '<ul id="menuBas" class="padre' + data.lstObjectsDTO[i].idAtributo + ' alinearHijos"><li>';
        contenido += '<span class="tituloPa titulo-nivel text-nowrap despliega" id="titulo-' + data.lstObjectsDTO[i].idAtributo + '" onclick="funcionArbol(' + data.lstObjectsDTO[i].idAtributo + ', ' + data.lstObjectsDTO[i].codigoPddNivel + ',' + data.lstObjectsDTO[i].proyectoEstrategico + ', \'' + data.lstObjectsDTO[i].denominacion + '\')"><img src="css/img/arbol-azul.png" id="' + data.lstObjectsDTO[i].idAtributo + '" class="flechas-despliegue" >&nbsp;&nbsp;' + data.lstObjectsDTO[i].stringIdPddNivel + '</span><br>';
        contenido += '<input type="radio" id="radio' + data.lstObjectsDTO[i].idAtributo + '" name="nivelRadio" onclick="funcionArbol(' + data.lstObjectsDTO[i].idAtributo + ', ' + data.lstObjectsDTO[i].codigoPddNivel + ',' + data.lstObjectsDTO[i].proyectoEstrategico + ', \'' + data.lstObjectsDTO[i].denominacion + '\')"><span class="titulo2">&nbsp;&nbsp;' + data.lstObjectsDTO[i].numero + ' - ' + data.lstObjectsDTO[i].denominacion + '</span>';
        contenido += '</li></ul>';
        $('.' + 'padre' + data.lstObjectsDTO[i].idAtributoPadre).append(contenido);
      }

      let codPddNivelAux = parseInt(codPddNivel);

    })

    return false;
  } else if (proyectoEstrategico == "1") {

    var data = $(this).serialize();
    // AJAX.
    let promesa2 = $.ajax({
      type: 'GET',
      url: '/Segplan/' + 'consultarMetaResultado/' + idAtributo,
      data: data,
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
      success: function (data) {

      },
      error:
        function () {
          Swal.close();

        },

      complete: function () {
        Swal.close();


      }
    });
    $.when(promesa2).done(function (data) {
      Swal.close();
      if (data.lstObjectsDTO.length > 0) {

        for (var i = 0; i < data.lstObjectsDTO.length; i++) {
          $('.' + 'meta' + data.lstObjectsDTO[i].idMetaResultado).remove();
          var contenido = "";
          let concatena = data.lstObjectsDTO[i].nombreVerbo + ', ' + data.lstObjectsDTO[i].magnitud + ', ' + data.lstObjectsDTO[i].nombreUnidadMedida + ', ' + data.lstObjectsDTO[i].complemento;
          contenido += '<ul id="menuBas" class="meta' + data.lstObjectsDTO[i].idMetaResultado + ' alinearMetas"><li class="">';
          contenido += '<span class="tituloPa text-nowrap despliega" id="meta-' + data.lstObjectsDTO[i].idMetaResultado + '" onclick="funcionArbolMeta(' + data.lstObjectsDTO[i].idMetaResultado + ', \'' + data.lstObjectsDTO[i].complemento + '\' )"><img src="css/img/arbol-azul.png" id="' + data.lstObjectsDTO[i].idMetaResultado + '" class="flechas-despliegue">&nbsp;&nbsp; Meta de resultado</span><br>';
          contenido += '<input type="radio" id="radioMeta' + data.lstObjectsDTO[i].idMetaResultado + '" name="nivelRadio" onclick="funcionArbolMeta(' + data.lstObjectsDTO[i].idMetaResultado + ', \'' + data.lstObjectsDTO[i].complemento + '\' )"><span class="titulo2">&nbsp;&nbsp;' + data.lstObjectsDTO[i].idMetaResultado + ' - ' + concatena + '</span>';
          contenido += '</li></ul>';
          $('.' + 'padre' + data.lstObjectsDTO[i].idProyEstrategico).append(contenido);
        }
      }
    });

    return false;
  }
}

function funcionArbolMeta(idMetaResultado, complemento) {
  var consola = $('.meta' + idMetaResultado).find('ul');

  if ($("#meta-" + idMetaResultado).hasClass('despliega')) {
    mostrarHijoMeta(idMetaResultado, complemento);
    $("#meta-" + idMetaResultado).css("color", "#A079E6");
    $("#meta-" + idMetaResultado).find('img').attr("src", "css/img/arbol-morado.png");
    $("#meta-" + idMetaResultado).removeClass('despliega');

    consola.slideDown();
  } else {

    $("#meta-" + idMetaResultado).css("color", "#00529C");
    $("#meta-" + idMetaResultado).find('img').attr("src", "css/img/arbol-azul.png");
    $("#meta-" + idMetaResultado).addClass('despliega');
    consola.slideUp();
  }

}
function mostrarHijoMeta(idMetaResultado, complemento) {
  $("#radioMeta" + idMetaResultado).prop('checked', true);

  var data = $(this).serialize();
  // AJAX.
  $.ajax({
    type: 'GET',
    url: '/Segplan/' + 'consultarMetaProductos/' + idMetaResultado,
    data: data,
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
    success: function (data) {
      Swal.close();

      for (var i = 0; i < data.lstObjectsDTO.length; i++) {
        $('.' + 'producto' + data.lstObjectsDTO[i].idMetaProducto).remove();
        var contenido = "";
        let concatena = data.lstObjectsDTO[i].nombreVerbo + ', ' + data.lstObjectsDTO[i].magnitud + ', ' + data.lstObjectsDTO[i].nombreUnidadMedida + ', ' + data.lstObjectsDTO[i].complemento;
        contenido += '<ul id="menuBas" class="producto' + data.lstObjectsDTO[i].idMetaProducto + ' alinearProductos"><li>';
        contenido += '<span class="tituloPa text-nowrap despliega" id="producto-' + data.lstObjectsDTO[i].idMetaProducto + '" onclick="funcionArbolProducto(' + data.lstObjectsDTO[i].idMetaProducto + ')"><img src="css/img/arbol-azul.png" id="' + data.lstObjectsDTO[i].idMetaProducto + '" class="flechas-despliegue" >&nbsp;&nbsp; Meta producto</span><br>';
        contenido += '<input type="radio" name="nivelRadio" id="radioProducto' + data.lstObjectsDTO[i].idMetaProducto + '" onclick="funcionArbolProducto(' + data.lstObjectsDTO[i].idMetaProducto + ')"><span class="titulo2">&nbsp;&nbsp;' + data.lstObjectsDTO[i].idMetaProducto + ' - ' + concatena + '</span>';
        contenido += '</li></ul>';
        $('.' + 'meta' + data.lstObjectsDTO[i].idMetaResultado).append(contenido);
      }
    },
    error:
      function () {
        Swal.close();
      },

    complete: function () {
      Swal.close();
    }
  });

  return false;
}

function copiarIndicadoresAPaIndicadores() {

  let pdd = $('#select_plan_desarrollo').val();
  let vigencia = $('#select_Anio').val();
  let entidad = $('#select_entidad').val();

  let promesaTabla = $.ajax({
    type: "POST",
    url: "/Segplan/copiar_todos_pdd_mp_indicador_entidad_to_pa_indicador",
    data: { idPlanDesarrollo: pdd, vigencia: vigencia, codigoEntidad: entidad },
    beforeSend: function () {
      Swal.fire({
        title: 'Cargando...',
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        }
      });
    },
    success: function (response) {

    }
  });
  $.when(promesaTabla).done(function (response) {
    Swal.close();
    listarIndicadores(pdd, vigencia, entidad);
  })
}

function listarIndicadores(pdd, vigencia, entidad) {

  // let pdd = 3;
  // let vigencia = 2020;
  // let entidad = "0003";
  // let pdd = $('#select_plan_desarrollo').val();
  // let vigencia = $('#select_Anio').val();
  // let entidad = $('#select_entidad').val();

  //Para peticiones Ajax siempre Utilizar Promesas!

  let promesaTabla = $.ajax({
    type: "POST",
    url: "/Segplan/consultar_mp_indicador",
    data: { idPlanDesarrollo: pdd, vigencia: vigencia, codigoEntidad: entidad },
    beforeSend: function () {
      Swal.fire({
        title: 'Cargando...',
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        }
      });
    },
    success: function (response) {

    }
  });
  $.when(promesaTabla).done(function (response) {
    Swal.close();
    tienePermisosModificarDatosEntidad = response.tienePermisosModificarDatosEntidad;
    tieneGestionCrudHabilitada = response.tieneGestionCrudHabilitada;
    idPlanAperturaAnterior = response.idPlanAperturaAnterior;
    if(idPlanAperturaAnterior == null){
      idPlanAperturaAnterior = 0;
    }
    renderizarDatos(response.lstObjectsDTO)
  })
}

function mostrarDatosLB(datosLB) {
  $('#valorMagnitudLB').val(datosLB.magnitudLbIndicador);
  $('#valorTipoAnualizacion').val(datosLB.idLsTipoAnualiza);
  if (datosLB.lineaBaseIndicador == 1) {
    document.getElementById("lBase").value = "Si";
    if(!esProfesionalSDP && (esAdmin || tienePermisosModificarDatosEntidad) && tieneGestionCrudHabilitada){
      $('#datemax').attr('disabled', false);
    }
    if(datosLB.fechaLB != null){
      let fecha = datosLB.fechaLB.split("/");
          let fecha2 =  fecha[2]+"-"+fecha[1]+"-"+fecha[0];
          document.getElementById("datemax").value = fecha2;
          document.getElementById("datemaxAux").value = fecha2;
      }
    else {
      document.getElementById("datemax").value = "";
      document.getElementById("datemaxAux").value = "";
    }
  } else if (datosLB.lineaBaseIndicador == 0) {
    document.getElementById("lBase").value = "No";
    $('#datemax').attr('disabled', true);
    if(datosLB.fechaLB != null){
      let fecha = datosLB.fechaLB.split("/");
      let fecha2 =  fecha[2]+"-"+fecha[1]+"-"+fecha[0];
      document.getElementById("datemax").value = fecha2;
      document.getElementById("datemaxAux").value = fecha2;
    }
    else {
      document.getElementById("datemax").value = "";
      document.getElementById("datemaxAux").value = "";
    }
  }

  if(datosLB.descripcionLineaBaseIndicador != null){
    document.getElementById("Descripcion").value = datosLB.descripcionLineaBaseIndicador;
  } else{
    document.getElementById("Descripcion").value = "";
  }

  if (datosLB.magnitudLbIndicador != undefined)
    document.getElementById("magnitudlineaBase").value = formatBigDecimalBigJsV3(datosLB.magnitudLbIndicador.toString());
  else
    document.getElementById("magnitudlineaBase").value = "";

  if(datosLB.idLsTipoAnualiza==TIPOLOGIACONSTANTEGLOBAL ||
      datosLB.idLsTipoAnualiza == TIPOLOGIASUMAGLOBAL){
    $('#lBase').val('');
    $('#Descripcion').val('');
    $('#magnitudlineaBase').val('');
    $('#datemax').val('');
    $('#datemax').attr('disabled', true);
  }

  if(document.getElementById("lBase").value === "No"){
    $('#valorMagnitudLB').val("");
    document.getElementById("Descripcion").value = "";
    document.getElementById("magnitudlineaBase").value = "";
    document.getElementById("datemax").value = "";
    document.getElementById("datemaxAux").value = "";
  }

  if(!datosLB.fechaModificada){
    document.getElementById("datemax").value = "";
    document.getElementById("datemaxAux").value = "";
  }

}

function renderizarDatos(datos) {
  $("#tablaIndicadorsIdPantallaIndicadores").DataTable().clear().destroy();

  let contenido;

  datos.forEach(indicador => {

    contenido="";

    contenido += '<tr id="'+indicador.idPaIndicador+'">';
    if(indicador.idMetaProdInd != null){
      contenido += '<td class="derechaPresupuesto">' + indicador.idMetaProdInd + '</td>';
    }else{
      contenido += '<td></td>';
    }
    
    contenido += '<td>' + indicador.nombreIndicador + '</td>';

    if(indicador.stringLsTipoAgregacionMpIndicador != null){
      contenido += '<td>' + indicador.stringLsTipoAgregacionMpIndicador + '</td>';
    }else{
      contenido += '<td></td>';
    }
    
    if(indicador.magnitud != null){
      contenido += '<td class="derechaPresupuesto">' + formatBigDecimalBigJsV3(indicador.magnitud.toString()).replace(/\B(?=(\d{3})+(?!\d))/g, '.') + '</td>';
    }else{
      contenido += '<td></td>';
    }

    if(indicador.resultadoLsTipoAnualiza != null){
      contenido += '<td>' + indicador.resultadoLsTipoAnualiza + '</td>';
    }else{
      contenido += '<td></td>';
    }
    contenido += '<td>' + indicador.resultadoLsEstadoPa + '</td>';
    contenido += '<td>' + indicador.fecha + '</td>';
    contenido += '<td>' + indicador.idMetaProducto + '</td>';
    contenido += '<td>' + indicador.idLsTipoAnualiza + '</td>';
    contenido += '<td>' + indicador.yearLB + '</td>';
    contenido += '</tr>';
    $('#bodyIndicadores').append(contenido);

    // if (indicador.resultadoLsEstadoPa == "Vigente") {
    //   $('#editarIndicadorAccion').attr('disabled', false);
    // } else {
    //   $('#editarIndicadorAccion').attr('disabled', true);
    // }
  });
  agregarFiltrosATabla();
}

function editarPaIndicador(idPaIndicador, magnitud, resultadoLsEstadoPa, stringLsTipoAgregacionMpIndicador, codIndicador, nombreIndicador, idLsTipoAnualiza) {
	 $('.requerido').removeClass('requerido');
	$('#select_tipoAnualizacion').val(idLsTipoAnualiza).trigger('change');
  $('.requiredPaIndicador').removeClass('requerido');
  $('.requiredPaIndicador').next().find('.select2-selection').removeClass('requerido');
  document.getElementById("idPaIndicador2").value = idPaIndicador;
  document.getElementById("idCodigo").value = codIndicador;
  document.getElementById("idIndicador").value = nombreIndicador;
  if(stringLsTipoAgregacionMpIndicador != "null"){
    document.getElementById("idTipoDeAgregacion").value = stringLsTipoAgregacionMpIndicador;
  }else{
    document.getElementById("idTipoDeAgregacion").value = "";
    $("#idMagnitud").prop("disabled", true);
		document.getElementById("idMagnitud").value = "";
  }
  if (magnitud == null) {
    document.getElementById("idMagnitud").value = "";
  } else
    document.getElementById("idMagnitud").value = formatBigDecimalBigJsV3(magnitud.toString());
  document.getElementById("idEstado").value = resultadoLsEstadoPa;
 
  $("#modalEditarIndicadores").modal("show");
}

function agregarFiltrosATabla() {

  let tablaIndicador = $("#tablaIndicadorsIdPantallaIndicadores");

  tablaIndicador.find('thead th').each(function () {
    var title = $(this).text();
    if (title != "Acción") {
      $(this).html(
        '<div class="form-group" id="centrado2">' +
        '<label for="th" class="blanco">' +
        title +
        "</label>" +
        '<div class="centrado">' +
        '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' +
        title +
        '" />' +
        "</div>" +
        "</div>"
      );
    }
  });

  tablaIndicador = tablaIndicador.DataTable({
    "orderCellsTop": true,
    "order": [0, 'desc'],
    "columnDefs": [
      { "orderable": false, "targets": 5 },
      {
        "targets": [6, 7, 8, 9],
        "visible": false,
        "searchable": false
    }
    ],
    "processing": true,
    "ordering": true,
    "destroy": true,
    "language": {
      "processing": 'Cargando...',
      "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
      "infoEmpty": '<div class="formato">0 de 0.</div>',
      "infoFiltered": '<div class="formato">(filtrados de un total de _MAX_ registros)</div>',
      "zeroRecords": "No se han encontrado coincidencias.",
      "responsive": true,
      "paginate": {
        "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
        "last": '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
        "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
        "previous": '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
      },
      "lengthMenu": "_MENU_",
    },

    "lengthMenu": [[5, 10, 25, 50, -1],
    [ 5, 10, 25, 50, "Todos" ] ],
    "pageLength": 5,
    "pagingType": "full_numbers",
    "dom": "<'row'<'col-sm-5 col-md-7'>>" +
      "<'row'<'col-sm-8 col-md-7'tr>>" +
      "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

  });
  $('div.dataTables_length select').addClass("formato-2");
  $.fn.DataTable.ext.pager.numbers_length = 5;
  verTablaAnualizacion("#tablaIndicadorsIdPantallaIndicadores tbody", tablaIndicador);
  tablaIndicador.columns().every(function () {
    var that = this;

    $('input', this.header()).on('keyup change clear', function () {
      if (that.search() !== this.value) {
        that
          .search(this.value)
          .draw();
      }
    });
  });
  $('.filter').on('click', function (e) {
    e.stopPropagation();
  });

  $('.botonEditar').on('click', function (e) {
    e.stopPropagation();
  });

}

function obtenerPaIndicadorPorId(idPaIndicador) {
  //Para peticiones Ajax siempre Utilizar Promesas!
  let promesaTabla = $.ajax({
    type: "GET",
    url: "/Segplan/obtener_pa_indicador_por_id_pa_indicador/".concat(idPaIndicador),
    success: function (response) {
    }
  });
  $.when(promesaTabla).done(function (response) {
    mostrarDatosLB(response);
  })
}

function verTablaAnualizacion(tbody, table) {

  $(tbody).off("click").on("click", 'tr', function () {
    var data = table.row(this).data();
    let id = $(this).attr("id");
    obtenerPaIndicadorPorId(id)
    ID_PA_INDICADOR = id;
    $.when(data).done(function (datos) {
      magnitudGlobal = data[3];
      if(data[9] != null)
        GLOBAL_TIPO_ANUALIZACION = data[9];
      else
        GLOBAL_TIPO_ANUALIZACION = "";
      if(data[9] == TIPOLOGIACONSTANTEGLOBAL){
        GLOBAL_TIPO_ANUALIZACION_CONSTANTE=data[3]
      }
      
     
    if(GLOBAL_TIPO_ANUALIZACION == TIPOLOGIASUMAGLOBAL) {
        $("#totalTipologiaAnualizacionPoblacion").css("display","none");
    } else {
      $("#totalTipologiaAnualizacionPoblacion").css("display","block");
    }
      listarAnualizacionPorIdPaIndicador(id);
      if(!esProfesionalSDP){
        $("#idBtnAnualizarProgramacion").prop("disabled", false);
      }
      document.getElementById("idPaIndicador").value = id;
      arbolUno(data[7]);
    });
    $(tbody).children().removeClass('seleccionada-fila-aux-taba-dtabla');
    $(this).addClass('seleccionada-fila-aux-taba-dtabla');
    TIPO_ANUALIZACION_SELECCIONADO = data[4];
    if(TIPO_ANUALIZACION_SELECCIONADO != "Suma"){
      $("#footTablaTotalesTd").hide();
      $("#totalTipologiaAnualizacionPoblacion").css("display","none");
    }else{
      $("#footTablaTotalesTd").show();
      $("#totalTipologiaAnualizacionPoblacion").css("display","block");
    }
  });
}

// function limitarFecha(anio){
//   document.getElementById("datemax").setAttribute("max", anio+"-12-31");
// }

function arbolUno(idMetaProducto){
  console.log(idMetaProducto);
  let promesaTabla = $.ajax({
    type: "GET",
    url: "/Segplan/obtener_meta_producto_por_id_pa_indicador/".concat(idMetaProducto),
    beforeSend: function () {
      Swal.fire({
        title: 'Cargando...',
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        }
      });
    },
    success: function (response) {
      console.log(response);
    }
  });
  $.when(promesaTabla).done(function (response) {
    let promesaTabla2 = $.ajax({
      type: "GET",
      url: "/Segplan/obtener_meta_resultado_por_id_pa_indicador/".concat(response.idMetaResultado),
      success: function (response2) {
      }
    });
    $.when(promesaTabla2).done(function (response2) {
      let promesaTabla3 = $.ajax({
        type: "GET",
        url: "/Segplan/obtener_estructura_por_id_pa_indicador/".concat(response2.idProyEstrategico),
        success: function (response2) {
        }
      });
      $.when(promesaTabla3).done(function (response3) {
        Swal.close();
        pintado(response,response2,response3);
      });
    });
  });
}

function pintado(response,response2,response3){

  $('#menuBase').empty();

  if(response3.lstObjectsDTO != null){
    let contenido="";
    contenido += '<ul id="menuBase1" class="padre'+response3.lstObjectsDTO[0].idAtributo+'"><li class="alinearEjes">';
    contenido += '<span class="tituloPa nivel1Titulo despliega claseLilaArbol" id="titulo-'+response3.lstObjectsDTO[0].idAtributo+'"><img src="css/img/arbol-morado.png" id="'+response3.lstObjectsDTO[0].idAtributo+'" class="flechas-despliegue">&nbsp;&nbsp;'+response3.lstObjectsDTO[0].stringIdPddNivel+'</span><br>';
    contenido += '<span class="titulo2">&nbsp;&nbsp;'+response3.lstObjectsDTO[0].numero+ ' - '+response3.lstObjectsDTO[0].denominacion+'</span>';
    contenido += '</ul></li></ul>';
    $('#menuBase').append(contenido);
  }
  
  for (let i = 1; i < response3.lstObjectsDTO.length; i++) {
    var contenido = "";
    contenido += '<ul id="menuBas" class="padre'+response3.lstObjectsDTO[i].idAtributo+' alinearHijos"><li>';
    contenido += '<span class="tituloPa titulo-nivel text-nowrap despliega claseLilaArbol" id="titulo-'+response3.lstObjectsDTO[i].idAtributo+'"><img src="css/img/arbol-morado.png" id="'+response3.lstObjectsDTO[i].idAtributo+'" class="flechas-despliegue" >&nbsp;&nbsp;'+response3.lstObjectsDTO[i].stringIdPddNivel+'</span><br>';
    contenido += '<span class="titulo2">&nbsp;&nbsp;'+response3.lstObjectsDTO[i].numero+' - '+response3.lstObjectsDTO[i].denominacion+'</span>';
    contenido += '</li></ul>';
    $('.'+'padre'+response3.lstObjectsDTO[i].idAtributoPadre).append(contenido);
  }

  if(response2 != null){
    var contenido = "";
    let concatena = response2.nombreVerbo + ', ' + response2.magnitud + ', ' + response2.nombreUnidadMedida + ', ' + response2.complemento;
    contenido += '<ul id="menuBas" class="meta' + response2.idMetaResultado + ' alinearMetas"><li class="">';
    contenido += '<span class="tituloPa text-nowrap despliega claseLilaArbol" id="meta-' + response2.idMetaResultado + '"><img src="css/img/arbol-morado.png" id="' + response2.idMetaResultado + '" class="flechas-despliegue">&nbsp;&nbsp; Meta de resultado</span><br>';
    contenido += '<span class="titulo2">&nbsp;&nbsp;' + response2.idMetaResultado + ' - ' + concatena + '</span>';
    contenido += '</li></ul>';
    $('.' + 'padre' + response2.idProyEstrategico).append(contenido);
  }

  if(response != null){
    var contenido = "";
    let concatena = response.nombreVerbo + ', ' + response.magnitud + ', ' + response.nombreUnidadMedida + ', ' + response.complemento;
    contenido += '<ul id="menuBas" class="producto' + response.idMetaProducto + ' alinearProductos"><li>';
    contenido += '<span class="tituloPa text-nowrap despliega claseLilaArbol" id="producto-' + response.idMetaProducto + '"><img src="css/img/arbol-morado.png" id="' + response.idMetaProducto + '" class="flechas-despliegue" >&nbsp;&nbsp; Meta producto</span><br>';
    contenido += '<span class="titulo2">&nbsp;&nbsp;' + response.idMetaProducto + ' - ' + concatena + '</span>';
    contenido += '</li></ul>';
    $('.' + 'meta' + response.idMetaResultado).append(contenido);
  }

}


function listarAnualizacionPorIdPaIndicador(idPaIndicador) {
  //Para peticiones Ajax siempre Utilizar Promesas!
  let promesaTabla = $.ajax({
    type: "GET",
    url: "/Segplan/obtener_todos_pa_indicador_anualiza_por_id_pa_indicador/".concat(idPaIndicador)+"/"+idPlanAperturaAnterior+"/"+false,
    success: function (response) {
    }
  });
  $.when(promesaTabla).done(function (response) {
    renderizarDatosAnualiza(response.lstObjectsDTO)
  })
}

function renderizarDatosAnualiza(datos) {
  let contenido;
  crearAnualizacionPaIndicador();
  $("#dtablaEntidades").DataTable().clear().destroy();
  let total = 0;
  datos.forEach(indicadorAnualiza => {
    if (indicadorAnualiza != null) {
      $("#idBtnAnualizarProgramacion").prop("disabled", true);
      if(!esProfesionalSDP){
        $("#btnEliminar").prop("disabled", false);
      }
    }
    total += indicadorAnualiza.magnitud;
    contenido += '<tr id="' + indicadorAnualiza.idPaIndicador + '">';
    contenido += '<td class="azul">' + indicadorAnualiza.vigencia + '</td>';
    contenido += '<td class="azul derechaPresupuesto">' + formatBigDecimalBigJsV3(indicadorAnualiza.magnitudString.toString()).replace(/\B(?=(\d{3})+(?!\d))/g, '.') + '</td>';
    contenido += '</tr>';

  });

  $('#idtBodyEntidades').append(contenido)
  if(GLOBAL_TIPO_ANUALIZACION == TIPOLOGIACRECIENTEGLOBAL|| GLOBAL_TIPO_ANUALIZACION == TIPOLOGIADECRECIENTEGLOBAL){
    document.getElementById("totalMagnitud").innerHTML = "";
  }else if(GLOBAL_TIPO_ANUALIZACION == TIPOLOGIACONSTANTEGLOBAL ){  
    document.getElementById("totalMagnitud").innerHTML = GLOBAL_TIPO_ANUALIZACION_CONSTANTE;  
  }else{
    document.getElementById("totalMagnitud").innerHTML = formatBigDecimalBigJsV3(total.toFixed(2).toString()).replace(/\B(?=(\d{3})+(?!\d))/g, '.');;
  }
  agregarFiltrosATablaEntidades();
}

function agregarFiltrosATablaEntidades() {
  $('#dtablaEntidades thead th').each(function () {
    var title_1 = $(this).text();
    $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title_1 + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"   placeholder="&#xf0b0; Filtrar ' + title_1 + '" />' + '</div>' + '</div>');
  });

  let tablaEntidades = $("#dtablaEntidades").DataTable({
    "orderCellsTop": true,
    "order": [0, 'asc'],
    "processing": true,
    "ordering": true,
    "destroy": true,
    "language": {
      "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
      "infoEmpty": '<div class="formato">0 de 0.</div>',
      "infoFiltered": "(filtrados de un total de _MAX_ registros)",
      "zeroRecords": "No se han encontrado coincidencias.",
      "responsive": true,
      "paginate": {
        "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
        "last": '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
        "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
        "previous": '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
      },
      "lengthMenu": "_MENU_",
    },

    "lengthMenu": [[5, 10, 25, 50, -1],
    [ 5, 10, 25, 50, "Todos" ] ],
    "pageLength": 5,
    "pagingType": "full_numbers",
    "dom": "<'row'<'col-sm-5 col-md-7'>>" +
      "<'row'<'col-sm-8 col-md-7'tr>>" +
      "<'row'<'col-sm-7 col-md-1'><'col-sm-2 col-md-2'l><'col-sm-1 col-md-3'i><'col-sm-1 col-md-4'p>>",

  });
  $('div.dataTables_length select').addClass("formato-2");




  tablaEntidades.columns().every(function () {
    var that = this;

    $('input', this.header()).on('keyup change clear', function () {
      if (that.search() !== this.value) {
        that
          .search(this.value)
          .draw();
      }
    });
  });

  $('.filter').on('click', function (e) {
    e.stopPropagation();
  });
}


function crearAnualizacionPaIndicador() {

  let contador = 1;
  // document.getElementById('idtotalMagnitud').value = 0;
  if (GLOBAL_TIPO_ANUALIZACION == TIPOLOGIACONSTANTEGLOBAL) {
    document.getElementById("idtotalMagnitud").value = GLOBAL_TIPO_ANUALIZACION_CONSTANTE;
  }
  // document.getElementById("idtotalMagnitud").value = 9;
  $("#inputsAgregarAnualizacionPaIndicador").empty();

  for (let i = 0; i < GLOBAL_ANIOS_VIGENCIA_PDD.length; i++) {
    $('#inputsAgregarAnualizacionPaIndicador').append(
      `
            <input type="hidden" class="form-control" id="idAnualPoblacion${contador}" name="idAnualizaInd${contador}">
            <div class="row">
                <div class="col-6">
                    <input class="form-control inputGenerico w-100 mb-2 text-right" value="${GLOBAL_ANIOS_VIGENCIA_PDD[i]}" type="text" id="vigenciaAnualizacionPoblacion${contador}" name="vigencia${contador}" readonly="readonly">
                </div>
                <div class="col-6">
                    <input class="form-control inputGenerico w-100 mb-2 text-right magnitudAnualizacionPaIndicador" type="text" id="magnitudAnualizacionPoblacion${contador}" onkeyup="validarMagnitudYCalcularAnualizacion('magnitudAnualizacionPoblacion${contador}')" name="magnitud${contador}">
                </div>
            </div>
            `
    );
    contador++;
  }
  agregarEventosInputsFormatoMonedaBigJsV2('magnitudAnualizacionPaIndicador');
}

function validarMagnitudYCalcularAnualizacion(id){
  validarMagnitud(id);
  calcularTotalAnualizacionIndicador();
}

function validarMagnitud(id){
  var valor = document.getElementById(id).value;
  let aux = "";
  if (valor.includes(',')){
     aux = valor.substr(0, valor.indexOf(','))
     if (aux.length >20){
          Swal.fire({
                 title:"¡Advertencia!",
                 text: "La longitud del campo supera lo establecido en base de datos (longitud entera = 20, longitud decimal = 2), intente nuevamente",
                 icon: "warning",
                 confirmButtonText: 'Aceptar',
                 allowOutsideClick: () => false
        }) 
        document.getElementById(id).value = "";
     }
 }else{
     if (valor.length > 20){
      Swal.fire({
             title:"¡Advertencia!",
             text: "La longitud del campo supera lo establecido en base de datos (longitud entera = 20, longitud decimal = 2), intente nuevamente",
             icon: "warning",
             confirmButtonText: 'Aceptar',
             allowOutsideClick: () => false
    }) 
    document.getElementById(id).value = "";
     }
 }
}	

function eliminarPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador) {
  Swal.fire({
    title: '¡Advertencia!',
    text: "¿Está seguro de eliminar Anualización del indicador seleccionado?",
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#3085d6',
    cancelButtonColor: '#d33',
    confirmButtonText: 'Aceptar',
    cancelButtonText: 'Cancelar'
  }).then((result) => {
    if (result.value) {

      let promesa = $.ajax({
        url: '/Segplan/eliminar_todos_pa_indicador_anualiza_por_id_pa_indicador/'.concat(idPaIndicador)+"/"+$('#select_plan_desarrollo').val()+"/"+$('#select_entidad').val(),
        type: 'GET',

        beforeSend: function () {
          Swal.fire({
            title: 'Cargando...',
            allowOutsideClick: () => !Swal.isLoading(),
            onBeforeOpen: () => {
              Swal.showLoading();
            }
          });
        }
      })
      $.when(promesa).done(function (datos) {
        Swal.fire({
          title: '¡Información!',
          text: datos.msgRespuesta,
          confirmButtonText: 'Aceptar',
          allowOutsideClick: () => false
        }).then((result) => {
          if (result.value) {
            if(datos.codigoRespuesta == 600){
              window.location.href="/Segplan/home"
            }else{
              $("#dtablaEntidades").DataTable().destroy();
              $("#dtablaEntidades tbody").empty();
              agregarFiltrosATablaEntidades();
              listarAnualizacionPorIdPaIndicador(idPaIndicador)
            if(!esProfesionalSDP){
              $("#idBtnAnualizarProgramacion").prop("disabled", false);
            }
              $("#btnEliminar").prop("disabled", true);
            }

          }

        })
      })
    }
  })
}

function calcularTotalAnualizacionIndicador() {

  let aux = true;
  let contador = 1;
  let resultado = 0;
  let numAux;

  while (aux) {
    if (document.getElementById("magnitudAnualizacionPoblacion" + contador)) {
      if (document.getElementById("magnitudAnualizacionPoblacion" + contador).value != "") {
        let numero = document.getElementById("magnitudAnualizacionPoblacion" + contador).value.replaceAll(".","").replaceAll(",",".")
        numAux = parseFloat(numero);
        resultado += numAux;
      }
    } else
      aux = false;
    contador++;
  }
  if(TIPO_ANUALIZACION_SELECCIONADO == "Suma") {
    $("#totalTipologiaAnualizacionPoblacion").css("display","block");
    document.getElementById("idtotalMagnitud").value = resultado.toFixed(2);
  }
   else {
    $("#totalTipologiaAnualizacionPoblacion").css("display","none");
  }

}

function eliminarElemento(id){
	// input = document.getElementById(id);	
	
	// 	padre = input.parentNode;
  // 	padre.removeChild(input);
  // $(id).empty();
	
}

function pruebaefecha(){
  let yearLB = document.getElementById('datemax').value;
  let yearLBAux = document.getElementById('datemaxAux').value;

  if(yearLB === "" && yearLBAux !== ""){
    Swal.fire({
      title: '¡Información!',
      text: "La fecha de línea base es obligatoria no se puede eliminar",
      confirmButtonText: 'Aceptar',
      allowOutsideClick: () => false
    }).then((result) => {
      if (result.value) {
        document.getElementById('datemax').value = yearLBAux;
      }
    });
  }else{
    let fecha = yearLB.split("-");
    yearLB = fecha[2]+"/"+fecha[1]+"/"+fecha[0];

    let magnitud = validarCampoMonedaBigJs(magnitudGlobal)[1];
    // if(yearLB.length == 4){
    let idIndicador = ID_PA_INDICADOR;
    let pdd = $('#select_plan_desarrollo').val();
    let entidad = $('#select_entidad').val();
    let promesaTabla = $.ajax({
      type: "POST",
      url: "/Segplan/modificar_pa_indicador",
      data: { idPaIndicador: idIndicador, fechaLB: yearLB, magnitud: magnitud, idPlanDesarrollo: pdd, codigoEntidad: entidad, tipoPlanAccion:'PA_AFS_PLANIFICACION_PROGRAMACION', fechaModificada: true},
      beforeSend: function () {
        Swal.fire({
          title: 'Cargando...',
          allowOutsideClick: () => !Swal.isLoading(),
          onBeforeOpen: () => {
            Swal.showLoading();
          }
        });
      },
      success: function (response) {
      }
    });
    $.when(promesaTabla).done(function (response) {
      Swal.fire({
        title: '¡Información!',
        text: response.msgRespuesta,
        confirmButtonText: 'Aceptar',
        allowOutsideClick: () => false
      }).then((result) => {
        if (result.value) {
          if(response.codigoRespuesta== 600){
            window.location.href="/Segplan/home"
          }else{
            let pdd = $('#select_plan_desarrollo').val();
            let vigencia = $('#select_Anio').val();
            let entidad = $('#select_entidad').val();
            // listarIndicadores(pdd, vigencia, entidad);
            // $('#datemax').attr('disabled', true);
          }
        }
      });
    });
    // }else if(yearLB.length > 4){
    //   document.getElementById('datemax').value = yearLB.substring(0,4);
    // }
  }

}

function limpiarModalAgregarGSCSPoblacion() {
  $("#modalAgregarAnualizacion").modal("show");
  auxiliarAgregarModificarGSCSPoblacion = 2;

  let variables = $('.obligatoriedadAnualizacionPoblacion');
  for (var i = 0; i < variables.length; i++) {
    $(variables[i]).removeClass('requerido');
  }

  if (document.getElementById('magnitudAnualizacionPoblacion1'))
    document.getElementById('magnitudAnualizacionPoblacion1').value = "";
  if (document.getElementById('magnitudAnualizacionPoblacion2'))
    document.getElementById('magnitudAnualizacionPoblacion2').value = "";
  if (document.getElementById('magnitudAnualizacionPoblacion3'))
    document.getElementById('magnitudAnualizacionPoblacion3').value = "";
  if (document.getElementById('magnitudAnualizacionPoblacion4'))
    document.getElementById('magnitudAnualizacionPoblacion4').value = "";
  if (document.getElementById('magnitudAnualizacionPoblacion5'))
    document.getElementById('magnitudAnualizacionPoblacion5').value = "";
  document.getElementById('idtotalMagnitud').value = "";
}

let tableIndicadoresPlanDeAccion;
function tablaIndicadoresPaRende() {


  'use strict';
  tableIndicadoresPlanDeAccion = $('#tablaIndicadorsIdPantallaIndicadores').DataTable({
    "destroy": true,
    "colReorder": true,
    "processing": true,
    "serverSide": true,
    "lengthChange": true,
    "searching": true,
    "ordering": true,
    "info": true,
    "autoWidth": true,
    "lengthMenu": [[5, 10, 25, 50, -1], [5, 10, 25, 50, "Todos"]],
    "pageLength": 5,

    "language": {
      "processing": 'Cargando...',
      "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
      "infoEmpty": '<div class="formato">0 de 0.</div>',
      "infoFiltered": "(filtrados de un total de _MAX_ registros)",
      "zeroRecords": "No se han encontrado coincidencias.",
      "responsive": true,
      "paginate": {
        "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
        "last": '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
        "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
        "previous": '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
      },
      "lengthMenu": "_MENU_",
    },
    "pagingType": "full_numbers",
    "dom": "<'row'<'col-sm-5 col-md-7'>>" +
      "<'row'<'col-sm-8 col-md-7'tr>>" +
      "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",
    "ajax": {
      "url": "/Segplan/listaPaProgramacionIndicadoresByPage/".concat(idMetaProducto),
      "type": "POST"
    },
    "columns": [
      { data: "vigencia" },
      { data: "nombrePlanDesarrollo" },
      { data: "resultadoLsTipoPlan" },
      { data: "resultadoLsProceso" },
      { data: "fechaReporte" },
      {
        "render": function (param1, param2, row) {
          let proceso = row.resultadoLsProceso;
          if (proceso !== "Seguimiento") {
            return `<div class="centrar-acciones">
								<button id="idEditarNuevaPlanificacion" class="boton-editar-eliminar-anualizacion-ubicacion claseeditarplanificacion">
									<img src="css/img/icono-1-azul.png" class="editar" alt="Icono editar">
								</button>
								<button id="btnAperturaCierre" type="submit" class="ver claseCandado">
									<img src="css/img/candado-abierto.png" class="editar" alt="Icono candado-abierto">
								</button>
							</div>`
          } else {
            return `<div class="centrar-acciones">
							<button id="idEditarNuevaPlanificacion" class="boton-editar-eliminar-anualizacion-ubicacion claseeditarplanificacion">
								<img src="css/img/icono-1-azul.png" class="editar" alt="Icono editar">
							</button>
								<button id="btnvalidacion" type="submit" class="ver claseCheck">
									<input type="checkbox" class="checkI editar" id="idCheckTareaPrimerNivel">
								</button>
						</div>`
          }

        }, "orderable": false, className: "icon centrarIconosTablas"
      }
    ],

  });

  yadcf.init(tableIndicadoresPlanDeAccion, [{
    column_number: 0,
    filter_type: "text",
    filter_reset_button_text: false,
    filter_delay: 500
  }, {
    column_number: 1,
    filter_type: "text",
    filter_reset_button_text: false,
    filter_delay: 500
  }, {
    column_number: 2,
    filter_type: "text",
    filter_reset_button_text: false,
    filter_delay: 500
  }, {
    column_number: 3,
    filter_type: "text",
    filter_reset_button_text: false,
    filter_delay: 500
  }, {
    column_number: 4,
    filter_type: "text",
    filter_reset_button_text: false,
    filter_delay: 500
  }
  ]);

  $('div.dataTables_length select').addClass("formato-2");

  // // permite accion de seleccion
  // //seleccionarMetaProducto("#dtablaMetaProducto tbody", tableMetaProducto);
  // permite accion de editar una planificacion
  editarPlanificacion("#tablaPlanificacionPA tbody", tableIndicadoresPlanDeAccion);
  //permite la seleccion del check o del candado para pasar a los cus siguientes
  datosPlanificacioncheck("#tablaPlanificacionPA tbody", tableIndicadoresPlanDeAccion);

  //  $('#dtablaMetaProducto tbody').on('mouseover','tr',function(){
  //  	    $(this).find('.icon').find('.edit').find('.edita').attr("src","css/img/editar-rollover.png");
  //  	    $(this).find('.icon').find('.delete').find('.elimina').attr("src","css/img/eliminar-rollover.png");
  //  });
  //  $('#dtablaMetaProducto tbody').on('mouseleave','tr',function(){
  //  	    $(this).find('.icon').find('.edit').find('.edita').attr("src","css/img/icono-1-azul.png") ;
  //  	    $(this).find('.icon').find('.delete').find('.elimina').attr("src","css/img/icono-eliminar.png");
  //  });
}

// metodo principal
main();
