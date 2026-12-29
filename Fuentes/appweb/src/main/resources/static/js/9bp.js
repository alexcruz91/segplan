var spd = "";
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
});
let isEditar = 2;
let isVisible=false;
let pestaniasUbicar;
if(proyecto.pestana !== null && proyecto.pestana !== undefined){
  let filtered = proyecto.pestana.split(";");
  pestaniasUbicar = filtered.filter(Boolean);
}else{
  pestaniasUbicar = [];
  pestaniasUbicar[0]="";
}
$(document).ready(function () {
	if (esOperador == 1){
		
			  $("#idTab0014").addClass("deshabilitar-tab");
			  $("#idTab0015").addClass("deshabilitar-tab");
		}
  if(enti.idLsAsociacion == adscrita.valor){
    $("#inputAreaCV").attr("placeholder", "Longitud 50")
    $("#inputAreaCV").attr("maxlength", "50");
    $('#esAdscritaPreg').val(1);
  }else{
    $("#inputAreaCV").attr("placeholder", "Longitud 100")
    $("#inputAreaCV").attr("maxlength", "100");
    $('#esAdscritaPreg').val(0);
  }
  // if (enti.idLsAsociacion == adscrita.valor &&  enti.idLsClasificacion != idLsClasificacionAl) {
  //
  //   $("#viabilidadTexto").text("Entidad adscritas");
  //   $("#contenendorArchivos").hide();
  //   $("#nombreViabiliza").text("Nombre viabiliza proyecto entidad adscrita:*");
  // }else {
  //     isVisible=false;
  //     for (let i = 0; i < roles.length; i++) {
  //       let item = roles[i];
  //       if (item.authority.includes(rolJefe) || item.authority.includes(rolCertificadorPot)) {
  //         isVisible=true;
  //       }
  //     }
  //
  //     if(!isVisible){
  //       $("#contenendorArchivos").hide();
  //     }
  //
  //
  //
  // }
  
	
  if (proyecto.obseracionReg != null) {
    $("#observacionesTbObservaciones").val(proyecto.obseracionReg);
  }
  if(proyecto.pestana !== null && proyecto.pestana !== undefined){
    if (proyecto.pestana.includes("12")) {
      $("#check12").addClass("quitarIcono");
    }
    if (proyecto.pestana.includes("13")) {
      $("#check13").addClass("quitarIcono");
    }
    if (proyecto.pestana.includes("14")) {
      $("#check14").addClass("quitarIcono");
    }
    if (proyecto.pestana.includes("15")) {
      $("#check15").addClass("quitarIcono");
    }
  }


  for (var i = 0; i < roles.length; i++) {

    if (roles[i].authority.includes(rolCertificadorPot)) {
      esCertificadorpot = true;
    } else {
      esCertificadorpot = false;
    }
  }

  if(esCertificadorpot){
    $('#estadoCertificador').attr('disabled', false);
  }else{
    $('#estadoCertificador').attr('disabled', true);
  }

  if (esCertificadorpot) {
	$('.requiredVAC').attr('readonly', true);  
	$(".botonViabilidad").attr('disabled', true);
    $("#idTab0012").removeClass("is-active");
    $("#idTab0014").addClass("is-active");
    $("#tab012").hide();
    $("#tab014").show();
    cargarTabViabilidad();
    $("#idTab0012").addClass("deshabilitar-tab");
    $("#idTab0013").addClass("deshabilitar-tab");
    $("#idTab0015").addClass("deshabilitar-tab");
  }else if(esCabeza == "1"){
			$("#tab012").hide();
			$("#tab014").show();
			$("#idTab0012").removeClass("is-active");
   			 $("#idTab0014").addClass("is-active");
			 cargarTabViabilidad();
			 $("#idTab0015").addClass("deshabilitar-tab");
			 $("#idTab0012").addClass("deshabilitar-tab");
			 $("#idTab0013").addClass("deshabilitar-tab");

		
  }else if (tipoDeAccion == "consul") {
	  
	        document.getElementById('migaPan9').innerHTML = "Consultar registro de proyecto";
			$('#observacionesTbObservaciones').attr('disabled','true');
			  $("#idTab0014").removeClass("deshabilitar-tab");
			  $("#idTab0015").removeClass("deshabilitar-tab");
			$('.botonAgregarFormulacion').attr('disabled','true');
			$('.btnGuardarT1').attr('disabled','true');
			$("#tab012").show();
			$('.boton-normal').hide();
			$('.boton-consulta').show();
   			 $("#idTab0012").addClass("is-active");
			 // cargarTabFormulacion();
		}
	 	else if(proyecto.pestana !== null && proyecto.pestana !==undefined && proyecto.pestana.includes("14")){
			  $("#idTab0015").addClass("deshabilitar-tab");
		}
   else {


    $("#idTab0012").removeClass("is-active");
    if(pestaniasUbicar[0]!=7){ //Para no activar la pestaña "Fuentes de financiación" en "Actualización"
      $("#idTab00" + pestaniasUbicar[0]).addClass("is-active");
    }
    $("#tab012").hide();
    if(pestaniasUbicar[0]!=7) {
      $("#tab0" + pestaniasUbicar[0]).show();
    }



    if (pestaniasUbicar[0] === "12") {
      cargarTabFormulacion();
    }



    if (pestaniasUbicar[0] === "14") {
      cargarTabViabilidad();
    }
    if (pestaniasUbicar[0] === "15") {
      fichaEBIDatos();
    }
  }

   if(requiereViabilidadCabeza!=="1" && !(proyecto.pestana !== null && proyecto.pestana !==undefined && proyecto.pestana.includes("14"))){
     $("#idTab0015").removeClass("deshabilitar-tab");
   }

  isEditar = editar;

  // permite cargar la informacion del encabezado
  function cargarInfoEncabezado() {
    $("#bancoProyecto").val(proyecto.stringBancoProyecto);
    $("#inputCodigoDistrital").val(proyecto.codigoEntidad);
    $("#tipoSectorAlLocal").val(proyecto.idLsSectorAl);
    $("#codigoProyectoGenerico").val(proyecto.codigoProyecto);
    $("#nombreProyGeneral").val(proyecto.nombreProyecto);
    $("#nombreBpinGeneral").val(proyecto.codigoBpin);
   
    $("#nombreTipo").val(proyecto.stringstipoProy);
    $("#nombreEtapa").val(proyecto.stringLsEtapa);
    $("#nombreEstadoDeProyecto").val(proyecto.stringLsEstado);

    
    // $("#nombreFechaDelEstado").val(proyecto.fechaEstado);
    obtenerFechaEstadoRegistro();

    yearActualCamparacionVigenciaPdd = $('#nombreFechaDelEstado').val().split("/")[2]

    if(proyecto.versionUltimaVersionOficialFichaEbi != null && proyecto.fechaVersionUltimaVersionOficialFichaEbi !=null){
      $("#nombreFechaDeVersion").val(proyecto.fechaVersionUltimaVersionOficialFichaEbi);
      $("#nombreVersiónDelProyecto").val(proyecto.versionUltimaVersionOficialFichaEbi);
    }else{
      $("#nombreFechaDeVersion").val(proyecto.fechaVersion);
      $("#nombreVersiónDelProyecto").val(proyecto.version);
    }

    
    var clasificacion = proyecto.idLsClasificacionEntidad;
 

    if (clasificacion == idLsClasificacionAl) {
      $("#idSectorProyIn").css("display", "none");
      document.getElementById("labelTipoEntidadClasifica").innerHTML = "Alcaldía local";
    } else {
      document.getElementById("labelTipoEntidadClasifica").innerHTML = "Entidad";
      document.getElementById("sectorEic").value = proyecto.stringSector;
      $("#idSectorAlEntidad").css("display", "none");
    }
  }

  // metodo que ejecuta los metodos generales
  function main() {
    cargarInfoEncabezado();
  }
  main();

  function obtenerFechaEstadoRegistro(){
    $.ajax({
      type: "GET",
      async: false,
      url: "/Segplan/" + "obtenerFechaEstadoRegistro/" + proyecto.idProyInversion,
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

  if(esAdmin == 1){
      $("#idTab007").addClass("deshabilitar-tab");
      $("#idTab0010").addClass("deshabilitar-tab");
      $("#idTab0011").addClass("deshabilitar-tab");
      $("#idTab0012").addClass("deshabilitar-tab");
      $("#idTab0014").addClass("deshabilitar-tab");
      $('#idTab0012').removeClass('is-active');
      $('#idTab0013').addClass('is-active');
      $('#tab012').hide();
      $('#tab013').hide();
      $("#idTab0013").trigger("click");
  }else if(isCertificadorPOT){
    $("#idTab001").addClass("deshabilitar-tab");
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
    $("#idTab0012").addClass("deshabilitar-tab");
    $("#idTab0013").addClass("deshabilitar-tab");
    $('#idTab001').removeClass('is-active');
    $('#idTab002').removeClass('is-active');
    $('#idTab003').removeClass('is-active');
    $('#idTab004').removeClass('is-active');
    $('#idTab005').removeClass('is-active');
    $('#idTab006').removeClass('is-active');
    $('#idTab007').removeClass('is-active');
    $('#idTab008').removeClass('is-active');
    $('#idTab009').removeClass('is-active');
    $('#idTab0010').removeClass('is-active');
    $('#idTab0011').removeClass('is-active');
    $('#idTab0012').removeClass('is-active');
    $('#idTab0013').removeClass('is-active');
    $('#idTab0014').addClass('is-active');
    $('#tab014').show();
    $("#idTab0014").trigger("click");
  }

  
});
