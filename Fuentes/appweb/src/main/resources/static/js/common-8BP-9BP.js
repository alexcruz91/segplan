

/**
 * rolAdminUser, son todos los roles
 * rolAdminProperties, es el rol admin AFS que esta en el properties
 */
function validarRolesUsuario10BP() {
  let isAdminAfs = "";
  let res = [];
  for (let i = 0; i < rolAdminUser.length; i++) {
    let item = rolAdminUser[i];
    if (item.authority.includes(rolAdminProperties)) {
      isAdminAfs = rolAdminProperties;
      res.push(isAdminAfs);
    }else if (item.authority.includes(rolJefePlanReal)) {
      isAdminAfs = rolJefePlanReal;
      res.push(isAdminAfs);
    }else if (item.authority.includes(rolOperadorReal)) {
      isAdminAfs = rolOperadorReal;
      res.push(isAdminAfs);
    }
  }

  return res;
}

function enviarNotificacionActualizacion10BP(idProyectoInversion) {
  $.ajax({
    type: "GET",
    url: `/Segplan/obtenerSeccionesPendientesActualizacionPorIdProy/${idProyectoInversion}`,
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
        $.ajax({
          type: "GET",
          url: `/Segplan/enviarNotificacionActualizacion10BP/${idProyectoInversion}`,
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
                title: 'Cargando...',
                position: 'top',
                allowOutsideClick: () => !Swal.isLoading(),
                onBeforeOpen: () => {
                  Swal.showLoading();
                }
              });
              $('#formRedirigirPantallaConsulta').submit();
            } else {
              Swal.fire({
                title: "Oops...",
                text: response.msgRespuesta,
              });
            }
          },
          error: function () {
            Swal.close();
            Swal.fire({
              title: "Oops...",
              text: "Algo salio mal",
            });
          },
          complete: function () {
          },
        });
      } else if(response.codigoRespuesta === 400){
        Swal.fire({
          title: "¡Información!",
          text: response.msgRespuesta,
        });
      } else if (response.codigoRespuesta === 500) {
        $("#pestaniaTab02").css('display', 'none');
        $("#pestaniaTab03").css('display', 'none');
        $("#pestaniaTab04").css('display', 'none');
        $("#pestaniaTab05").css('display', 'none');
        $("#pestaniaTab06").css('display', 'none');
        $("#pestaniaTab07").css('display', 'none');
        $("#pestaniaTab08").css('display', 'none');
        $("#pestaniaTab09").css('display', 'none');
        $("#pestaniaTab010").css('display', 'none');
        $("#pestaniaTab09").css('display', 'none');
        $("#pestaniaTab010").css('display', 'none');
        $("#pestaniaTab011").css('display', 'none');
        $("#pestaniaTab012").css('display', 'none');

        if (response.pestana.includes('10')) {
          $("#pestaniaTab010").css('display', 'block');
        }else if (response.pestana.includes('11')) {
          $("#pestaniaTab011").css('display', 'block');
        }else  if (response.pestana.includes('12')) {
          $("#pestaniaTab012").css('display', 'block');
        }else if (response.pestana.includes('2')) {
          $("#pestaniaTab02").css('display', 'block');
        }
        if (response.pestana.includes('3')) {
          $("#pestaniaTab03").css('display', 'block');
        }
        if (response.pestana.includes('4')) {
          $("#pestaniaTab04").css('display', 'block');
        }
        if (response.pestana.includes('5')) {
          $("#pestaniaTab05").css('display', 'block');
        }
        if (response.pestana.includes('6')) {
          $("#pestaniaTab06").css('display', 'block');
        }

        if (response.pestana.includes('7')) {
          $("#pestaniaTab07").css('display', 'block');
        }
        if (response.pestana.includes('8')) {
          $("#pestaniaTab08").css('display', 'block');
        }

        if (response.pestana.includes('9')) {
          $("#pestaniaTab09").css('display', 'block');
        }

        $('#pestaniasModal').modal('show');
        return false;
      } else {
        Swal.fire({
          title: "Oops...",
          text: response.msgRespuesta,
        });
      }
    },
    error: function () {
      Swal.close();
      Swal.fire({
        title: "Oops...",
        text: "Algo salio mal",
      });
    },
    complete: function () {
    },
  });
}
