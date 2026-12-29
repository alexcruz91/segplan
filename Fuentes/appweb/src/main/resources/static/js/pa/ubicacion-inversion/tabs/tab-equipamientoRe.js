let GLOBAL_AUXILIAR_EQUIPAMENTO;

$(document).ready(function () {
    main_tabEquipamiento();
    GLOBAL_AUXILIAR_EQUIPAMENTO = "";
    $('#selectEquipamentos').on('change', function () {
        let selectedValueId = $(this).val();
        if (selectedValueId != "") {
            GLOBAL_equipamientos.forEach(element => {
                if (element.idEquipamento == selectedValueId) {
                    $('#codigoEquipamento').val(selectedValueId);
                }
            })
        } else {
            $('#codigoEquipamento').val("");
        }
    });
});

function main_tabEquipamiento() {
    crearDataTableEquipamiento_tabEquipamiento();
    eventos_tabEquipamiento();
}

function destruirDataTableFront_tabEquipamiento(idTabla) {
    $(`#${idTabla}`).DataTable().destroy();
    $(`#${idTabla}`).find("tbody").empty();
}

function eventos_tabEquipamiento() {

    $("#tabEquipamiento01").click(function (e) {
        e.preventDefault();
        if(!tieneObrasPot && instrumentosAsociados != 0){
            ajaxObtenerEquipamientoTabEquipamiento_tabEquipamiento();
        }
    });

    $("#botonAgregarEquipamientoTabEquipamientos").click(function (e) {
        if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
            e.preventDefault();
            $('#idUbiEquip').val("");
            document.getElementById("tituloEquipamento").innerHTML = "Agregar equipamiento";
            let camposValidacion = $(".campoRequeridoAgregacionEquipamiento");
            for (var i = 0; i < camposValidacion.length; i++) {
                $(camposValidacion[i]).next().find(".select2-selection").removeClass("requerido");
            }
            $('#codigoEquipamento').val("")
            $('#descripcionPaEquipameto').val("")
            $('#idPlanificacionActualEquip').val(planificacionActual)
            $('#categoriaEquipamento').val("").trigger('change');
            $('#selectEquipamentos').val("").trigger('change');
            $('#descripcionPaEquipameto').removeClass('requerido');
            $("#modalAgregarEquipamiento").modal("show");
        }else if(!esAdmin && !tienePermisosModificarDatos){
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

    $("#formModalAgregarEquipamiento").submit(function (e) {
        e.preventDefault();
        $('#idProyInvEquip').val(GLOBAL_id_proyecto_inversion);
        $('#idPlanAccionEquip').val(GLOBAL_tipoPlanAccion);
        $('#idPlanificacionActualFrontEquip').val(planificacionActual);
        if (validarFormularioAgregarEquipamiento()) {
            $("#idUbicacion").val(GLOBAL_id_pa_ubicacion_seleccionada);
            $.ajax({
                type: "POST",
                url: "/Segplan/guardarEquipamientoPaProgramacion",
                data: $("#formModalAgregarEquipamiento").serialize(),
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
                    let mensajeRespuesta = "";
                    let idEquip = $("#idUbiEquip").val();
                    if (idEquip != "") {
                        mensajeRespuesta = "Se modificó el equipamiento exitosamente";
                    } else {
                        mensajeRespuesta = response.msgRespuesta;
                    }

                    if (response.codigoRespuesta === 600) {
                        Swal.fire({
                            title: "¡Información!",
                            text: response.msgRespuesta,
                            confirmButtonText: "Aceptar",
                            allowOutsideClick: () => false,
                        }).then((result) => {
                            if (result.value) {
                                window.location.href="/Segplan/home"
                            }
                        });
                    }
                    else if (response.codigoRespuesta === 200) {
                        Swal.fire({
                            title: "¡Información!",
                            text: mensajeRespuesta,
                            confirmButtonText: "Aceptar",
                            allowOutsideClick: () => false,
                        }).then((result) => {
                            if (result.value) {
                                $("#modalAgregarEquipamiento").modal("hide");
                                ajaxObtenerEquipamientoTabEquipamiento_tabEquipamiento();
                            }
                        });
                    }
                    else {
                        Swal.fire({
                            title: "¡Información!",
                            text: response.msgRespuesta,
                            confirmButtonText: "Aceptar",
                            allowOutsideClick: () => false,
                        });
                    }
                },
                error: function () {
                    Swal.close();
                    Swal.fire({
                        title: "¡Información!",
                        text: response.msgRespuesta,
                        confirmButtonText: "Aceptar",
                        allowOutsideClick: () => false,
                    });
                }
            });
        }
        else {
            Swal.fire({
                title: '¡Información!',
                text: "Existen campos obligatorios que no se han registrado",
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
            })
        }
    });
}

function construirDatosTablaEquipamiento_tabEquipamiento(datos) {

    // if (datos.length > 0) {
    //     $('#botonAgregarEquipamientoTabEquipamientos').attr('disabled', true);
    // } else {
    //     $('#botonAgregarEquipamientoTabEquipamientos').attr('disabled', false);
    // }
    $('#botonAgregarEquipamientoTabEquipamientos').attr('disabled', false);
    if (esProfesional) {
        $('#botonAgregarEquipamientoTabEquipamientos').attr('disabled', true);
    }
    let acciones;
    let accionEditar;
    let accionEliminar;
    datos.forEach((element) => {
        let escapeDescripcion = escape(element.descripcion);
        if (esProfesional) {
            accionEditar = '<button disabled id="accionEditarEquipamiento' + element.idEquipamento + '" style="border: none; background: none" type="button" class="p-0 m-0 mr-2" onclick="editarEquipamento(' + element.idUbiEquip + ',' + element.idLsCategoria + ',' + element.idEquipamento + ',\'' + escapeDescripcion + '\','+element.versionOrigen+')"><img style="width:20px; height:20px" src="css/img/icono-1-azul.png" class=""></button>';
            accionEliminar = ` <button disabled id="accionEliminarEquipamiento${element.idEquipamento}" style="border: none; background: none" type="button" class="p-0 m-0">
                      <img style="width:20px; height:20px" src="css/img/icono-eliminar.png" class="">
                  </button>`;
        } else {
            accionEditar = '<button id="accionEditarEquipamiento' + element.idEquipamento + '" style="border: none; background: none" type="button" class="p-0 m-0 mr-2" onclick="editarEquipamento(' + element.idUbiEquip + ',' + element.idLsCategoria + ',' + element.idEquipamento + ',\'' + escapeDescripcion + '\','+element.versionOrigen+')"><img style="width:20px; height:20px" src="css/img/icono-1-azul.png" class=""></button>';
            accionEliminar = ` <button id="accionEliminarEquipamiento${element.idEquipamento}" style="border: none; background: none" type="button" class="p-0 m-0">
                      <img style="width:20px; height:20px" src="css/img/icono-eliminar.png" class="">
                  </button>`;
        }
        acciones = `<div class="d-flex justify-content-center align-items-center">
                ${accionEditar}
                ${accionEliminar} 
            </div>
        `;

        let TR = `
            <tr>
                <td class="derechaPresupuesto" style="width: 10%;">${element.idEquipamento}</td>
                <td style="width: 15%;">${element.nombreSector} </td>
                <td style="width: 20%;">${element.nombreCategoria} </td>
                <td style="width: 20%;">${element.nombre} </td>
                <td style="width: 30%;">${element.descripcion} </td>
                <td style="width: 5%;">${acciones}</td>
            </tr>`;

        $("#tabEquipamiento_tabla_equipamiento__tbody").append(TR);
        //---------------------------acciones---------------------------
        $(`#accionEditarEquipamiento${element.idEquipamento}`).click(function (e) {
            e.preventDefault();
        });
        $(`#accionEliminarEquipamiento${element.idEquipamento}`).click(function (e) {
            // e.preventDefault();
            // alert("eliminar" + element.idEquipamento);
            eliminarEquipamentoUbicacion(element.idUbiEquip);
        });
    });
}

function ajaxObtenerEquipamientoTabEquipamiento_tabEquipamiento() {
    let equipamentoPromesa = $.ajax({
        type: "GET",
        url: `/Segplan/obtenerEquipamientoPaProgramacion/${GLOBAL_id_pa_ubicacion_seleccionada}/${idPlanAperturaAnterior}`,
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
        complete: function () { },
    });
    $.when(equipamentoPromesa).done(function (response) {
        Swal.close();
        if (response.codigoRespuesta === 200) {
            destruirDataTableFront_tabEquipamiento(
                "tabEquipamiento_tabla_equipamiento"
            );
            construirDatosTablaEquipamiento_tabEquipamiento(response.lstObjectsDTO);
            crearDataTableEquipamiento_tabEquipamiento();
        } else {
            destruirDataTableFront_tabEquipamiento(
                "tabEquipamiento_tabla_equipamiento"
            );
            construirDatosTablaEquipamiento_tabEquipamiento(response.lstObjectsDTO);
            crearDataTableEquipamiento_tabEquipamiento();
        }
    })
}

function crearDataTableEquipamiento_tabEquipamiento() {
    
    let dataTable = $("#tabEquipamiento_tabla_equipamiento").DataTable({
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
        lengthMenu: [
            [5, 10, 25, 50, -1],
            [ 5, 10, 25, 50, "Todos" ],
         ],
        pageLength: 5,
        columnDefs: [
            { orderable: false, targets: -1 },
            //   { width: "220px", targets: 0 },
            //   { width: "500px", targets: 1 },
            //   { width: "350px", targets: 2 },
            //   { width: "350px", targets: 3 },
            //   { width: "350px", targets: 4 },
        ],
        "dom": "<'row'<'col-sm-5 col-md-7'>>" +
            "<'row'<'col-sm-8 col-md-7'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",
        initComplete: function () {
            $("#tabEquipamiento_tabla_equipamiento_info").addClass("ml-3 mr-2");
            $("div.dataTables_length select").addClass("formato-2");
        },
        footerCallback: function (row, data, start, end, display) { },
    });
    $('#tabEquipamiento_tabla_equipamiento thead th').each(function () {
        var title_2 = $(this).text();

        if (title_2 !== "Acción") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title_2 + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"   placeholder="&#xf0b0; Filtrar ' + title_2 + '" />' + '</div>' + '</div>');
        }

    });

    $(".filter").click(function (e) {
        e.stopPropagation();
    });
    agregarFunciomientoDeFiltrosDataTable_tabEquipamiento(dataTable);
}



function agregarFunciomientoDeFiltrosDataTable_tabEquipamiento(dataTable) {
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

function validarFormularioAgregarEquipamiento() {
    let validacionCamposObligatorios = true;
    let camposValidacion = $(".campoRequeridoAgregacionEquipamiento");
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

    return validacionCamposObligatorios;
}

function eliminarEquipamentoUbicacion(idEliminarEquipamento) {
    if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
        Swal.fire({
            title: 'Eliminar registro',
            text: "¿Está seguro de eliminar el registro seleccionado?",
            showCancelButton: true,
            showCloseButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Aceptar',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.value) {
                let promesaEliminar = $.ajax({
                    type: "GET",
                    url: "/Segplan/eliminar-pa-act-ubi-equipamento/" + idEliminarEquipamento+"/"+GLOBAL_id_pa_ubicacion_seleccionada+"/"+GLOBAL_id_proyecto_inversion+"/"+GLOBAL_tipoPlanAccion+"/"+planificacionActual,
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
                    }
                });
                $.when(promesaEliminar).done(function (response) {
                    Swal.close();
                    Swal.fire({
                        title: "¡Información!",
                        text: response.msgRespuesta,
                        confirmButtonText: 'Aceptar',
                        allowOutsideClick: () => false
                    }).then((result) => {
                        if (result.value) {
                            if(response.codigoRespuesta == 600){
                            window.location.href="/Segplan/home"
                        }else {
                            $(`#${"tabEquipamiento_tabla_equipamiento"}`).DataTable().destroy();
                            $(`#${"tabEquipamiento_tabla_equipamiento"}`).find("tbody").empty();
                            ajaxObtenerEquipamientoTabEquipamiento_tabEquipamiento();
                        }
                    }
                });
            });
        }
    });
    }else if(!esAdmin && !tienePermisosModificarDatos){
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
}

function llenarSelectCategoria() {

}

function editarEquipamento(idUbiEqui, idCategoria, equipamento, descripcion, idPlanificacionOrigen) {
    if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
        $('#categoriaEquipamento').val(idCategoria).trigger('change');
        let campos = $('.campoRequeridoAgregacionEquipamiento');
        for (let index = 0; index < campos.length; index++) {
            $(campos[index]).removeClass("requerido");
            $(campos[index]).next().find(".select2-selection").removeClass("requerido");
        }
        document.getElementById("tituloEquipamento").innerHTML = "Editar equipamiento";
        $("#modalAgregarEquipamiento").modal("show");
        $('#idUbiEquip').val(idUbiEqui)
        $('#idPlanificacionActualEquip').val(idPlanificacionOrigen)

        $('#selectEquipamentos').val(equipamento).trigger('change');
        $('#descripcionPaEquipameto').val(unescape(descripcion))
    }else if(!esAdmin && !tienePermisosModificarDatos){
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
}
