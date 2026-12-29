$(document).ready(function () {
  let $nombreProyectoInscripcionEdit = $("#nombreProyectoInscripcionEdit");
  let $bpinInscripcionEdit = $("#bpinInscripcionEdit");
  let $nombreProyectoInscripcionEditar = $("#nombreProyectoInscripcionEditar");
  let $magnitudEditCadena = $("#magnitudEditCadena");
  let $idLsEstadoActividadEdit = $("#idLsEstadoActividadEdit");

  main();

  function main() {
    reglasDeNegocio();
  }

  function reglasDeNegocio() {
    let roles = validarRolesUsuario10BP();
    if (roles.includes(rolAdminProperties)) {
      $("#idTab002").removeClass("deshabilitar-tab");
      $("#idTab0012").addClass("deshabilitar-tab");  
      $("#idTab0014").addClass("deshabilitar-tab");  
      
      $nombreProyectoInscripcionEdit.attr("readonly", false);
      $bpinInscripcionEdit.attr("readonly", false);
      $nombreProyectoInscripcionEditar.attr("readonly", false);
      $magnitudEditCadena.attr("readonly", false);
    } else {
      $nombreProyectoInscripcionEdit.attr("readonly", true);
      $bpinInscripcionEdit.attr("readonly", true);
      $nombreProyectoInscripcionEditar.attr("readonly", true);
      $magnitudEditCadena.attr("readonly", true);
    }
    if(roles.includes(rolOperadorReal) || roles.includes(rolJefePlanReal)){
      $magnitudEditCadena.attr("readonly", false);
    }
  }
});
