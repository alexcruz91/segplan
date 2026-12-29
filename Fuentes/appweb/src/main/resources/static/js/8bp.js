let idProyectoDeInversion = "";
let idPlanDeDesarrollo = "";
//let pddVigente;
let nivelesConcantenados1 = "";
let nivelesConcantenados2 = "";
let clasificacionEntidad = "";
let enfoqueGeneroProyectoInversion = "";
let vigenciasFuturasProyectoInversion = "";
let observacionProyectoInversion = "";
let concatenadosTipoProyectoInversion = "";
let tipoDeAccion = "";
let pestania = "";
let tipProyecto = "";
let tamanioEspecificos = "";
let idLsClasificacionAl;
let idLsTipoPiPrivada;
let idLsTipoPiPublico;
let idLsTipoPiPublicoPrivada;
let entidadCampoGlobal = "";
var admin = false;
let anioVigente;
let listEntidadProyecto;
$(function () {
  var $tabButtonItem = $("#tab-button li"),
    $tabSelect = $("#tab-select"),
    $tabContents = $(".tab-contents"),
    activeClass = "is-active";

  $tabButtonItem.first().addClass(activeClass);
  $tabContents.not(":first").hide();

  $tabButtonItem.find("a").on("click", function (e) {
    var target = $(this).attr("href");

    $tabButtonItem.removeClass(activeClass);
    $(this).parent().addClass(activeClass);
    $tabSelect.val(target);
    $tabContents.hide();
    $(target).show();
    e.preventDefault();
  });

  $tabSelect.on("change", function () {
    var target = $(this).val(),
      targetSelectNum = $(this).prop("selectedIndex");

    $tabButtonItem.removeClass(activeClass);
    $tabButtonItem.eq(targetSelectNum).addClass(activeClass);
    $tabContents.hide();
    $(target).show();
  });

  $(".nav-tabs > .active").next("li").find("a").trigger("click");
});
//segundo script
// var proyecto;
// var agregar;
// var editar;
$(document).ready(function () {
  
  //CDATA
  //agregando
  if(aplicaSeccionPmr=="0"){
  	$('.seccionPmr').hide();
  }
  $('#tap-Responsabe-proyecto').click(function (e) {
    inicializarTabGerencia();
  });
  $("#versiones").css("display", "none");
  if (agregar === "1") {
     
     $("#inputSectorEntidad").val(listEntidadProyecto.nombreEntidad)
    document.getElementById("migaPanBp").innerHTML = "Crear proyecto";
    $("#idTabInsEditar").css("display", "none");
    $("#idTabsIdentificacionEditar").css("display", "none");
    $("#disabledtab01").attr("disabled", true);
    $(".boton-regresar").css("display", "none");

    document.getElementById("codigoProyectoGenerico").value = consecutivo;
    document.getElementById("codigoProyectoInscripcion").value = consecutivo;
    if (listEntidadProyecto != null) {
      document.getElementById("bancoProyecto").value =
        listEntidadProyecto.stringBancoProyecto;
      document.getElementById("inputCodigoDistrital").value =
        listEntidadProyecto.codigoEntidad;
      entidadCampoGlobal = listEntidadProyecto.codigoEntidad;
      document.getElementById("codigoEntiDistriEdit").value =
        listEntidadProyecto.codigoEntidad;
      
      
      document.getElementById("sectorEic").value = listEntidadProyecto.sector;
      document.getElementById("codigoEntiDistri").value =
        listEntidadProyecto.codigoEntidad;
      
    
      var sector = proyecInversion.idLsClasificacion;

      clasificacionEntidad = proyecInversion.idLsClasificacion;
    
      if (sector == idLsClasificacionAl) {
    	  document.getElementById("sectorEic").value = "";
    	 $("#idSeccionLineaInversion").css('display', 'block');
    	 document.getElementById("labelTipoEntidadClasifica").innerHTML= "Alcaldía local"; 
        document.getElementById("labelPddl").innerHTML =
          "Estructura del plan de desarrollo local (PDL)";
        idPddoPdlGlobal = pddVigente.idPlanLocal;
        codigoEntidadGlobal = listEntidadProyecto.codigoEntidad;
        cargarDatosNivelesPdl(pddVigente.idPlanLocal, listEntidadProyecto.codigoEntidad);
      } else {
        //  				  $('#lineaBaseActividad').attr('readonly',true);
        //  				  $('#lineaBaseActividad').removeClass('requiredActividad');
        //  				  $('#lineaBaseEditCadena').attr('readonly',true);
        //  				 $('#lineaBaseEditCadena').removeClass('requiredActividadEdit');
    	document.getElementById("labelTipoEntidadClasifica").innerHTML= "Entidad"; 
    	idPddoPdlGlobal = pddVigente.idPlanDesarrollo;
    	codigoEntidadGlobal = listEntidadProyecto.codigoEntidad;
        cargarDatosNivelesPdd(pddVigente.idPlanDesarrollo, listEntidadProyecto.codigoEntidad);
      }
      for (let i = 0; i < rolAdminUser.length; i++) {
        if (rolAdminUser[i].authority.includes(rolAdminProperties)) {
          $("#seccionNombrePoai").css("display", "block");
        }
      }

      $("#idTab002").addClass("deshabilitar-tab");
      $("#idTab003").addClass("deshabilitar-tab");
      $("#idTab004").addClass("deshabilitar-tab");
      $("#idTab005").addClass("deshabilitar-tab");
      $("#idTab006").addClass("deshabilitar-tab");
      $("#idTab007").addClass("deshabilitar-tab");
      $("#idTab008").addClass("deshabilitar-tab");
      $("#idTab009").addClass("deshabilitar-tab");
      $("#idTab0010").addClass("deshabilitar-tab");
      $("#idTab0011").addClass("deshabilitar-tab");

  
      $("#check1").addClass("quitarIcono");
      $("#check2").addClass("quitarIcono");
      $("#check3").addClass("quitarIcono");
      $("#check4").addClass("quitarIcono");
      $("#check5").addClass("quitarIcono");
      $("#check6").addClass("quitarIcono");
      $("#check7").addClass("quitarIcono");
      $("#check8").addClass("quitarIcono");
      $("#check9").addClass("quitarIcono");
      $("#check10").addClass("quitarIcono");
      $("#check11").addClass("quitarIcono");
    }
  }

  //editando
  if (editar === "1") {
  $("#inputSectorEntidad").val(proyecto.nombreEntidad);
  
	  for (let i = 0; i < rolAdminUser.length; i++) {
	        if (rolAdminUser[i].authority.includes(rolAdminProperties)) {
	          $("#seccionNombrePoai").css("display", "block");
	          admin = true;
	        }
	      }
    if(document.getElementById("migaPanBp") !== null){
      document.getElementById("migaPanBp").innerHTML = "Editar proyecto";
    }
    $("#idTabIns").css("display", "none");
    $("#idTabsIdentificacion").css("display", "none");
    $("#versiones").css("display", "block");

    if (proyecto != null) {
      if (proyecto.aporteCiudadano == 1) {
        $("#radioApCiudaFPDD").prop("checked", true);
      }
     
      if (proyecto.aplicaPot == 1) {
        $("#btonAgregarPot").attr("disabled", false);
        $(".aplica1").prop("checked", true);
      } else {
    	  if (proyecto.aplicaPot == null){
    		  $('#exampleRadios').prop('checked',true);
    	  }else{
    		   $(".no-aplica-pot").prop("checked", true);
    	        $("#btonAgregarPot").attr("disabled", true);
    	  }
    	  
     
      }
      if (proyecto.aplicaPmr == 1) {
        $(".aplica4").prop("checked", true);
        $("#btonAgregarProducto").attr("disabled", false);
      } else {
        $(".no-aplica2").prop("checked", true);
        $("#btonAgregarProducto").attr("disabled", true);
      }
      // validar tabs flujo financiero, fuentes de financiacion
     
      tipProyecto = proyecto.idsTipoProy;
      if (tipProyecto.includes(idLsTipoPiPrivada.toString())) {
        $("#idTab007").addClass("deshabilitar-tab");
        $("#idTab008").addClass("deshabilitar-tab");
      }

      entidadCampoGlobal = proyecto.codigoEntidad;
      document.getElementById("inputCodigoDistrital").value =
        proyecto.codigoEntidad;
      document.getElementById("idProyInvEdit").value = proyecto.idProyInversion;
    
      document.getElementById("idLsSectorAlLocalEdit").value =
        proyecto.idLsSectorAl;
      document.getElementById("codigoProyectoGenerico").value =
        proyecto.codigoProyecto;
      document.getElementById("codigoProyectoInscripcionEdit").value =
        proyecto.codigoProyecto;
      document.getElementById("nombreProyGeneral").value =
        proyecto.nombreProyecto;
      document.getElementById("nombreProyectoInscripcionEdit").value =
        proyecto.nombreProyecto;
     
      document.getElementById("nombreBpinGeneral").value = proyecto.codigoBpin;
      if(proyecto != null && proyecto.idLsEstado == estadoInscrito.valor){
       $("#idDel").val(proyecto.fechaVersion);
      $("#idInscripcion").val(proyecto.fechaEstado);
      $('#idVersion').val(proyecto.version);
      }
     
      document.getElementById("bpinInscripcionEdit").value =
        proyecto.codigoBpin;
      $("#etapaInscripcionEdit").val(proyecto.idLsEtapa).trigger("change");
      $('#idLsEtapaHidden').val(proyecto.idLsEtapa);
      $('#nombreProyectoInscripcionEditar').val(proyecto.nombrePoai);
      console.log('nombrePOAI',proyecto.nombrePoai);
      document.getElementById("nombreProyectoInscripcionEditar").value =
        proyecto.nombrePoai;
      $("#campoAuxParaNombrePOAI").val(proyecto.nombrePoai);
      $("#campoAuxIdVersionOriginalFichaEBI").val(proyecto.idProyInversionUltimaVersionOficialFichaEbi);
      document.getElementById("bancoProyecto").value =
        proyecto.stringBancoProyecto;
      document.getElementById("textareaDescripcionProyecto").value =
        proyecto.descripcion;
      // document.getElementById("idEtapa").value = proyecto.stringLsEtapa;
      $("#idEtapa").val(proyecto.stringLsEtapa);
      // document.getElementById("idTipo").value = proyecto.stringstipoProy;
      $("#idTipo").val(proyecto.stringstipoProy);
      if (proyecto.objetivo != "null") {
        document.getElementById("objetivoCadena").value = proyecto.objetivo;
      }

  
      var proyectosTipo = proyecto.idsTipoProy.split(";");
    
      $("#tipoProyEditInscripcion").val(proyectosTipo).trigger("change");
      nivelesConcantenados1 = proyecto.idsNivelAtributoDeNivel1Concatenados;
      nivelesConcantenados2 = proyecto.idsNivelAtributoDeNivel2Concatenados;

      //idPlanDeDesarrollo = data.idPlanDesarrolloDistrital;
      var clasificacion = proyecto.idLsClasificacionEntidad;
      clasificacionEntidad = proyecto.idLsClasificacionEntidad;
    
      if (clasificacion == idLsClasificacionAl) {
       document.getElementById("labelTipoEntidadClasifica").innerHTML= "Alcaldía local";   
       $("#idSeccionLineaInversion").css('display', 'block');
       document.getElementById("sectorEic").value = proyecto.stringSector;
    	  
    	  console.log("alex")
    	  console.log(listEntidadProyecto.nombreEntidad)
      
      
        document.getElementById("labelPddl").innerHTML =
          "Estructura del plan de desarrollo local (PDL)";
        
        
        cargarDatosNivelesPdl(pddVigente.idPlanLocal, proyecto.codigoEntidad);
        cargarChecks(proyecto.idProyInversion);
      } else {
    		document.getElementById("labelTipoEntidadClasifica").innerHTML= "Entidad"; 
        
        document.getElementById("sectorEic").value = proyecto.stringSector;
      

        // $('#idSeccionLineaInversion').css('display', 'none');
        cargarDatosNivelesPdd(pddVigente.idPlanDesarrollo, proyecto.codigoEntidad);
      }
      idProyectoDeInversion = proyecto.idProyInversion;
      // $('#nombreFechaDelEstado').val(proyecto.fechaEstado);
      obtenerFechaEstadoRegistro();
      // ids proyecto para tabs de editar
      document.getElementById("idProyectoDescripcion").value =
        proyecto.idProyInversion;
      document.getElementById("idProyInvAgregarMr").value =
        proyecto.idProyInversion;
      document.getElementById("idProyInObjetivo").value =
        proyecto.idProyInversion;

      document.getElementById("idProyInvNiveles").value =
        proyecto.idProyInversion;
      
      for (let i = 0; i < rolAdminUser.length; i++) {
        if (rolAdminUser[i].authority.includes(rolAdminProperties)) {
          $("#seccionNombrePoaiEdit").css("display", "block");
          admin = true;
        }
      }

      $(".boton-regresar").css("display", "none");
      // tabs de solo consulta
      tipoDeAccion = proyecto.tipoAccion;
      if (tipoDeAccion === "consul") {
        document.getElementById("migaPanBp").innerHTML = "Consultar proyecto";
        $(".boton-regresar").css("display", "block");
        $('.btnAgregarEspecifico').attr('disabled',true);
        bloquearTodasAcciones();
        
      }
      
		if(proyecto.pestana !== null && proyecto.pestana !== undefined){
          pestana = proyecto.pestana.split(";");
          if (pestana.includes("2")) {
            $("#check2").addClass("quitarIcono");
          }
          if (pestana.includes("3")) {
            $("#check3").addClass("quitarIcono");
          }
          if (pestana.includes("4")) {
            $("#check4").addClass("quitarIcono");
          }
          if (pestana.includes("5")) {
            $("#check5").addClass("quitarIcono");
          }
          if (pestana.includes("6")) {
            $("#check6").addClass("quitarIcono");
          }
          if (pestana.includes("7")) {
            $("#check7").addClass("quitarIcono");
          }
          if (pestana.includes("8")) {
            $("#check8").addClass("quitarIcono");
          }
          if (pestana.includes("9")) {
            $("#check9").addClass("quitarIcono");
          }
          if (pestana.includes("10")) {
            $("#check10").addClass("quitarIcono");
          }
          if (pestana.includes("11")) {
            $("#check11").addClass("quitarIcono");
          }
        }

      if (proyecto.pestanaParticipacion === "1") {
        $("#idTab003").removeClass("deshabilitar-tab");
        $("#idTab001").removeClass("is-active");
        $("#idTab003").addClass("is-active");
        $("#tab01").hide();
        $("#tab03").show();
        inicializarTabParticipacion();
        $("#radioApCiudaFPDD").attr("checked", true);
        
       } else if(tipoDeAccion == "consul"){
       
        
        $("#idTab001").addClass("is-active");
      
        $("#tab01").show();
        
       
       
      } else {
          
        // debugger
        if(proyecto.pestana !== null && proyecto.pestana !== undefined){
          let filtered = proyecto.pestana.split(";");
          let pestaniasUbicar = filtered.filter(Boolean);

          $("#idTab001").removeClass("is-active");
          if (pestaniasUbicar[0] === "7" || pestaniasUbicar[0] === "8"){
            if (editar === "1"){

              var argumTipoProyecto = document.getElementById("tipoProyEditInscripcion").value;
              if (argumTipoProyecto.includes(idLsTipoPiPrivada.toString())){

                $("#idTab00" + pestaniasUbicar[2]).addClass("is-active");
                $('#tab01').show();
                $('#tab07').hide();
                $("#tab0" + pestaniasUbicar[2]).show();
                inicializarTabGerencia();
              }else{
                $("#idTab00" + pestaniasUbicar[0]).addClass("is-active");
                $("#tab01").hide();
                $("#tab0" + pestaniasUbicar[0]).show();
              }
            }
          }else {
            if(admin && proyecto.tipoAccion!="consul"){
              if(!proyecto.idsTipoProy.includes(tipoAppPrivada)){
                $("#idTab008").addClass("is-active");
                $("#idTab001").removeClass("is-active");
                $("#tab01").hide();
                $("#tab08").show();
                inicializarTabComponentes();

              }else{
                $("#tab01").show();
                $("#idTab001").addClass("is-active");
                $("#idTab008").addClass("deshabilitar-tab");
              }

              $('#nombreProyectoInscripcionEdit').attr('readonly','true');
              $('#bpinInscripcionEdit').attr('readonly','true');
              $('#tipoProyEditInscripcion').attr('disabled','true');
              $('#etapaInscripcionEdit').attr('disabled','true');
              $("#idTab002").addClass("deshabilitar-tab");
              $("#idTab003").addClass("deshabilitar-tab");
              $("#idTab004").addClass("deshabilitar-tab");
              $("#idTab005").addClass("deshabilitar-tab");
              //  $("#idTab006").addClass("deshabilitar-tab");
              $("#idTab007").addClass("deshabilitar-tab");
              $("#idTab009").addClass("deshabilitar-tab");
              $("#idTab0010").addClass("deshabilitar-tab");
              $("#idTab0011").addClass("deshabilitar-tab");

              // $("#objetivoCadena").attr('readonly', true);
              // $(".btnAgregarModificarObjetivoGeneral").attr('disabled', true);
              $("#btnModalAgregarEspecifico").attr('disabled', true);
              $("#btnModalEditarEspecifico").attr('disabled', true);
              $("#btnModalAgregarMeta").attr('disabled', true);
              $("#btnModalAgregarProducto").attr('disabled', true);
              $("#btnModalAgregarActividad").attr('disabled', true);
              $(".btnValidarRamasCadena").attr('disabled', true);

            }else{
              $("#idTab00" + pestaniasUbicar[0]).addClass("is-active");
              $("#tab01").hide();
              $("#tab0" + pestaniasUbicar[0]).show();
            }

          }


          if (pestaniasUbicar[0] === "2") {
            inicializarTabClasificacion();
          }
          if (pestaniasUbicar[0] === "3") {
            inicializarTabParticipacion();
          }
          if (pestaniasUbicar[0] === "4") {
            inicializarTabIdentificacion();
          }
          if (pestaniasUbicar[0] === "6") {
            inicializarTabCadenaValor();
          }

          if (pestaniasUbicar[0] === "7") {

            if (editar === "1"){
              var argumTipoProyecto = document.getElementById("tipoProyEditInscripcion").value;
              if (!argumTipoProyecto.includes(idLsTipoPiPrivada.toString())){
                inicializarTabFuentes();
              }

            }

          }
          if (pestaniasUbicar[0] === "8") {
            inicializarTabComponentes();
          }
          if (pestaniasUbicar[0] === "9") {
            inicializarTabPoblacion();
          }

          if (pestaniasUbicar[0] === "11"){
            inicializarTabGerencia();
          }
        }
      }
    }
  }

  $(".titulo").click(function (e) {
    //funcionalidad de desplegar el tap de metas
    var opciones = $(".opciones").children().not(".metas");

    for (var i = 0; i < opciones.length; i++) {
      if ($(opciones[i]).is(":visible")) {
        $(opciones[i]).css("display", "none");
      }
    }
    if ($(".metas").is(":hidden")) {
      $(".metas").fadeIn();
    }
    //fin de funcionalidad de tab de metas

    var padre = $(this).parent();
    var consola = $(padre).find(".compromiso");

    if ($(consola).is(":visible")) {
      $(consola).slideUp();
      $(this).removeClass("activo");
      $(padre).find("#radio").prop("checked", false);
      $(this).find("i").removeClass("fa-minus-square");
      $(this).find("i").addClass("fa-plus-square");
    } else {
      $(this).addClass("activo");
      $(this).find("i").removeClass("fa-plus-square");
      $(this).find("i").addClass("fa-minus-square");
      $(padre).find("#radio").prop("checked", true);
      $(consola).slideDown();
    }
  });
  // Funcionalidad del arbol
  $(".nivel2").click(function () {
    var padre = $(this).parent();

    var menu = $(padre).find("ul");

    if ($(menu).is(":visible")) {
      $(this).css("color", "#00529C");
      $(this).find("i").removeClass("fa-minus-square");
      $(this).find("i").addClass("fa-plus-square");
      $(menu).slideUp();
    } else {
      $(this).css("color", "#A079E6");
      $(this).find("i").removeClass("fa-plus-square");
      $(this).find("i").addClass("fa-minus-square");
      $(menu).slideDown();
    }
  });

  //funcionalidad Del Tab Producto
  $(".producto-tab").click(function (e) {
    var opciones = $(".opciones").children().not(".producto");

    for (var i = 0; i < opciones.length; i++) {
      if ($(opciones[i]).is(":visible")) {
        $(opciones[i]).css("display", "none");
      }
    }

    $(".producto").fadeIn();
  });

  $(".actividad-tab").click(function (e) {
    var opciones = $(".opciones").children().not(".actividad");

    for (var i = 0; i < opciones.length; i++) {
      if ($(opciones[i]).is(":visible")) {
        $(opciones[i]).css("display", "none");
      }
    }

    $(".actividad").fadeIn();
  });

  // tab clasificacion
  $("#idTab002").click(function (e) {
    inicializarTabClasificacion();
  });

  // tab cadena de valor
  $("#idTab006").click(function (e) {
    inicializarTabCadenaValor();
  });

  // tab cadena de valor
  $("#idTab008").click(function (e) {
    inicializarTabComponentes();
  });

  for (let i = 0; i < rolAdminUser.length; i++) {
    if (rolAdminUser[i].authority.includes(rolAdminProperties)) {
      admin = true;
    }
  }

  if (admin) {
    $("#idTab003").addClass("deshabilitar-tab");
    $("#idTab004").addClass("deshabilitar-tab");
    $("#idTab005").addClass("deshabilitar-tab");
    $("#idTab007").addClass("deshabilitar-tab");
    $("#idTab009").addClass("deshabilitar-tab");
  }

  //tab gerencia
});
function inicializarTabClasificacion() {
  document.getElementById("idProyClasificacion").value = idProyectoDeInversion;
  document.getElementById("idProyInvLinea").value = idProyectoDeInversion;
  document.getElementById("idProyInvPotObra").value = idProyectoDeInversion;
  $("#dtablaPoliticaPublica").DataTable().clear();
  $("#dtablaPoliticaPublica").empty();
  cargarDatosPp(idProyectoDeInversion);
  cargarSelectPoliticaPublica(idProyectoDeInversion);

  $("#dtablaIndMr").DataTable().clear();
  $("#dtablaIndMr").empty();
  cargarDatosMr(idProyectoDeInversion);
  $("#dtablaLi").DataTable().clear().destroy();
  cargarDatosLineaInversion(idProyectoDeInversion);
 
  cargarDatosSelectPot();
  $("#dtablaPot").DataTable().clear().destroy();
  cargarDatosPot(idProyectoDeInversion);
  if (clasificacionEntidad == idLsClasificacionAl) {
    cargarDatosPdl(pddVigente);
  } else {
    $("#btnAgregaLineasInv").attr("disabled", true);
    cargarDatosPdd(pddVigente);
  }
}

function inicializarTabCadenaValor() {
  let objetivoGeneral = document.getElementById("objetivoCadena").value;
  cargarObjetivosEspecificos(idProyectoDeInversion);
 
  cargarDatosSelectDenominacion();
  cargarDatosSelectUnidaMedidaCadena();
  if (objetivoGeneral === "") {
    $("#btnModalAgregarEspecifico").attr("disabled", true);
    $("#btnModalEditarEspecifico").attr("disabled", true);
  } else {
    $("#btnModalAgregarEspecifico").attr("disabled", false);
    $("#btnModalEditarEspecifico").attr("disabled", false);
  }
  
  if(proyecto.tipoAccion!= null && proyecto.tipoAccion == "consul"){
  
  $('.btnAgregarEspecifico ').attr('disabled',true);
  }
  document.getElementById("idProyInvObjetivoEspecifico").value = idProyectoDeInversion;
  $("#idProyInversionActividad").val(idProyectoDeInversion);
  
}

function obtenerFechaEstadoRegistro(){
  $.ajax({
    type: "GET",
    async: false,
    url: "/Segplan/" + "obtenerFechaEstadoRegistro/" + idProyectoDeInversion,
    success: function (data) {
      Swal.close();
      $('#nombreFechaDelEstado').val(data.fechaEstado);
    },
    error: function () {
      Swal.close();
    },
    complete: function () {},
  });
}
function cargarDatosSelectDenominacion() {
  var data = $(this).serialize();
  var peticion = $.ajax({
    type: "GET",
    url: "/Segplan/" + "listaSimpleDenominacionCadena",
    data: data,
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        position: "top",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (data) {
      Swal.close();
    },
    error: function () {
      Swal.close();
    },
    complete: function () {},
  });

  $.when(peticion).done(function (data) {
    var select = document.getElementById("denominacionProductoValor");
    select.innerHTML = '<option value="">Seleccione una opción</option>';
    for (var j = 0; j < data.lstObjectsDTO.length; j++) {
      let opcion = document.createElement("option");
      opcion.value = data.lstObjectsDTO[j].idArgumento;
      opcion.text = data.lstObjectsDTO[j].resultado;
      select.add(opcion);
    }
  });
}
function cargarDatosSelectUnidaMedidaCadena() {
  var data = $(this).serialize();
  var peticion = $.ajax({
    type: "GET",
    url: "/Segplan/" + "listaSimpleUnidadMedida",
    data: data,
    beforeSend: function () {
      Swal.fire({
        title: "Cargando...",
        position: "top",
        allowOutsideClick: () => !Swal.isLoading(),
        onBeforeOpen: () => {
          Swal.showLoading();
        },
      });
    },
    success: function (data) {
      Swal.close();
    },
    error: function () {
      Swal.close();
    },
    complete: function () {},
  });

  $.when(peticion).done(function (data) {
    var select = document.getElementById("selectUnidadMedidaCadena");
    var select2 = document.getElementById("selectUnidadMedidaCadenaEdit");
    select.innerHTML = '<option value="">Seleccione una opción</option>';
    select2.innerHTML = '<option value="">Seleccione una opción</option>';
    for (var j = 0; j < data.lstObjectsDTO.length; j++) {
      let opcion = document.createElement("option");
      let opcion2 = document.createElement("option");
      opcion.value = data.lstObjectsDTO[j].idArgumento;
      opcion.text = data.lstObjectsDTO[j].resultado;
      opcion2.value = data.lstObjectsDTO[j].idArgumento;
      opcion2.text = data.lstObjectsDTO[j].resultado;
      select.add(opcion);
      select2.add(opcion2);
    }
  });
}
function cargarSelectPoliticaPublica(idProyectoDeInversion) {
  var data = $(this).serialize();
  $.ajax({
    type: "GET",
    url: "/Segplan/" + "listaPoliticaPublica/" + idProyectoDeInversion,
    data: data,
    success: function (data) {
      Swal.close();
      var select = document.getElementById("pp");
      var select1 = document.getElementById("ppEdit");
      select.innerHTML = '<option value="">Seleccione una opción</option>';
      select1.innerHTML = '<option value="">Seleccione una opción</option>';
      for (var j = 0; j < data.lstObjectsDTO.length; j++) {
        let opcion = document.createElement("option");
        opcion.value = data.lstObjectsDTO[j].idPolPub;
        opcion.text = data.lstObjectsDTO[j].politica;
        select.add(opcion);
      }
      for (var j = 0; j < data.lstObjectsDTO.length; j++) {
        let opcion = document.createElement("option");
        opcion.value = data.lstObjectsDTO[j].idPolPub;
        opcion.text = data.lstObjectsDTO[j].politica;
        select1.add(opcion);
      }
    },
    error: function () {
      Swal.close();
    },
    complete: function () {},
  });
  return false;
}
function bloquearTodasAcciones() {
  //opciones tab 1
  $("#nombreProyectoInscripcionEdit").attr("disabled", true);
  $("#bpinInscripcionEdit").attr("disabled", true);
  $("#tipoProyEditInscripcion").attr("disabled", true);
  $("#etapaInscripcionEdit").attr("disabled", true);
  $("#nombreProyectoInscripcionEditar").attr("disabled", true);
  $(".botonEditarInscripcion").css("display", "none");
  $(".cancelar").css("display", "none");

  //opciones tab 2
  $("#btonAgregarPolitPblica").attr("disabled", true);
  $(".btonEditarPoliticaP").attr("disabled", true);
  $("#btonAgregarPot").attr("disabled", true);
  $("#btonAgregarProducto").attr("disabled", true);
  $("#btnAgregaLineasInv").attr("disabled", true);
  $(".botonAgregarNiveles").css("display", "none");

  $("#idNivel1Denominacion").attr("disabled", true);
  $("#idNivel2Denominacion").attr("disabled", true);

  //opciones tab 3
  $("#agregarOtrosAportes").attr("disabled", true);
  $(".guardarParticipacion").css("display", "none");
  $(".checkI").attr("disabled", true);

  $("#radioApCiudaFPDD").attr("disabled", true);
  $("#exampleRadios2").attr("disabled", true);
  $("#exampleRadios3").attr("disabled", true);

  //opciones tab 4
  $(".botoAgregarIdentificacion").css("display", "none");
  $(".botoAgregarIdentificacionA").css("display", "none");
  $("#antecedenteEditar").attr("disabled", true);
  $("#situacionEditar").attr("disabled", true);
  $("#descripcionUniversoEditar").attr("disabled", true);
  $("#cuantificacionEditar").attr("disabled", true);
  $("#idLsUnidadEditar").attr("disabled", true);
  $("#idLslocazilacionEditar").attr("disabled", true);
  $("#file_1E").attr("disabled", true);
  $("#uplEdit").attr("disabled", true);

  //opciones tab 5
  $(".botonAgregarDescripcion").css("display", "none");
  $("#textareaDescripcionProyecto").attr("disabled", true);

  //opciones tab 6
  $(".btnAgregarModificarObjetivoGeneral").css("display", "none");
  $("#btnModalAgregarEspecifico").attr("disabled", true);
  $("#btnModalEditarEspecifico").attr("disabled", true);
  $("#btnModalAgregarMeta").attr("disabled", true);
  $("#btnModalAgregarProducto").attr("disabled", true);
  $("#btnModalAgregarActividad").attr("disabled", true);
  $(".btnEditarActibloquear").attr("disabled", true);
  $(".btnEliminarActiBloquear").attr("disabled", true);
  $(".btnValidarRamasCadena").css("display", "none");
  $("#objetivoCadena").attr("disabled", true);

  //opciones tab 7
  $("#btnAgregarFuente").attr("disabled", true);
  //$('.btnEditarFuentesBloquear').attr('disabled', true);
  //$('.btnEliminarFuentesBloquear').attr('disabled', true);
  $(".btnGuararFuentes").css("display", "none");

  //opciones tab 8
  $("#botonAgregarComponenteModalApp").attr("disabled", true);
  $("#botonAgregarComponenteModalNoApp").attr("disabled", true);
  $("#botonAgregarProyeccionAnioPosteriorTamComponentes").attr(
    "disabled",
    true
  );
  $(".botonEditarObservacionesTabComponentesAux").css("display", "none");
  //	$('#campoObservacionesTabComponentesAux').attr('disabled', true);

  //opciones tab 9
  $("#btn_agregar_grupo_etario").attr("disabled", true);
  $("#btn_agregar_sector_condicion").attr("disabled", true);
  $(".botonEditarEnfoqueGenero").css("display", "none");
  $("#campoAggGrupoEtarioEnfoqueGenero").attr("disabled", true);

  //opciones tab 11
  $(".botonguardarResponsable").css("display", "none");
  $("#inputNombreResponsable").attr("disabled", true);
  $("#inputCorreoResponsable").attr("disabled", true);
  $("#inputTelefonoResponsable").attr("disabled", true);
  $("#inputCargoResponsable").attr("disabled", true);
  $("#inputAreaResponsable").attr("disabled", true);
  $("#dateResponsable").attr("disabled", true);
}
function onChange(select) {
  if (agregar === "1") {
    const value = select.value;
    let option = select.querySelector(`option[value="${value}"]`);
    option.disabled = true;
  }

  if ("#tab07" === select.value) {
    inicializarTabFuentes();
  }

  if ("#tab08" === select.value) {
    inicializarTabComponentes();
  }
}
