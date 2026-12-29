let $tabPotProgramacion = $('#optionPotProgramacion');
let $selectorDesplegableTabs = $('#tab-select');
let $cambaArbolEstructuraPOT = $('#arbol_estructura_pot_programacion');
let $btnAsociarPOTEstructura = $('#idBotonAgregarPlanOrdenamientoTerritorialEstructura');
// variables modal agregar pot obra
let $selectObraProyectoPOT = $('#select_obra_proyecto_ubi_POT');
let $campoHiddenIdPAUbicacion = $('#identificadorPAUbicacionPOT');
let $formAgregarObraPotUbicacion ='#formularioAgregarPOTObraUbicacion';
let $btnIdAgregarPotObraUbicacion = $('.btnIdAgregarPotObraUbicacion');
let $modalAggPOTObraUb = $('#modalAgregarProyectoPOT');
//////////////////////////////////
//Variable modal agregar pot instrumento
let $btnAsocialPotInstrumento = $('#idBotonAgregarPlanOrdenamientoTerritorialInstrumento');
let $instrumentoSelectPotUbi = $('#instrumentoSelectPotUbi');
let $formularioAgregarPotInstrumento = '#formularioAgregarPotInstrumento';
let $campoAggInstrIdUbiObra = $('#aggInstrIdUbiObra');
let $btnAgregarPotInstrumentoUbicacion = $('.btnAgregarPotInstrumentoUbicacion');
let $modalAgregarInstrumentoPot = $('#modalAgregarInstrumentoPot');
/////////////////////////////////
//Variables auxiliares
let isChargedTabPOT = false;
let idUbiObraPot = null;
let idObraProyPot = null;

/////////////////////////////////
$(document).ready(function () {
    acciones();
});
// funcion que contiene las acciones sobre el DOM
function acciones() {
    $tabPotProgramacion.on('click', function () {
        if (!isChargedTabPOT) {
            isChargedTabPOT = true;
            actionCargarPOTEstructura();
        }
    });
    $selectorDesplegableTabs.on('change', function () {
        if ($selectorDesplegableTabs.val() == '#tab05' && !isChargedTabPOT) {
                isChargedTabPOT = true;
                actionCargarPOTEstructura();  
        }
    });
    $btnAsociarPOTEstructura.on('click', function (){
        if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
            if (!isEstructuraAgg) {
                $campoHiddenIdPAUbicacion.val(GLOBAL_id_pa_ubicacion_seleccionada);
                consultarObrasPOTAsignablesAlPI();
                $selectObraProyectoPOT.next().find('.select2-selection').removeClass('requerido');
                $('#modalAgregarProyectoPOT').modal('show')
            } else {
                Swal.fire({
                    title: '¡Información!',
                    text: "Ya se encuentra asociada una Obra/Proyecto",
                    confirmButtonText: 'Aceptar',
                    allowOutsideClick: () => false
                });

                return false;
            }
        }else if(!esAdmin && !tienePermisosModificarDatos){
            let mensaje = "";
            if (clasificiacionALEntidad == clasificiacionAL ){
                mensaje = "No tiene permisos para modificar datos de la alcaldía seleccionada";
            }else{
                mensaje = "No tiene permisos para modificar datos de la entidad seleccionada";
            }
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
    $btnIdAgregarPotObraUbicacion.click(function (){

        if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
                let select1 = $selectObraProyectoPOT.val();
                if (select1 == "" || select1 == 0) {
                    $selectObraProyectoPOT.next().find('.select2-selection').addClass('requerido');
                    Swal.fire({
                        title: '¡Información!',
                        text: "Existen campos obligatorios que no se han registrado",
                        confirmButtonText: 'Aceptar',
                        allowOutsideClick: () => false
                    })
                    return false;
                } else {
                    $selectObraProyectoPOT.next().find('.select2-selection').removeClass('requerido');
                }
            }else if(!esAdmin && !tienePermisosModificarDatos){
                let mensaje = "";
                if (clasificiacionALEntidad == clasificiacionAL ){
                    mensaje = "No tiene permisos para modificar datos de la alcaldía seleccionada";
                }else{
                    mensaje = "No tiene permisos para modificar datos de la entidad seleccionada";
                }
                Swal.fire({
                    title: "¡Información!",
                    text: mensaje,
                    confirmButtonText: 'Aceptar',
                    allowOutsideClick: () => false
                });
                return false;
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
    $(document).on('submit', $formAgregarObraPotUbicacion, function (e) {
        e.preventDefault();
        let idProyInv = $('#idProyCopiarAsociacion').val();
        $('#idProyInvAgreProyPot').val(idProyInv);
        $('#idPlanAccionProyPot').val('PA_AFS_PLANIFICACION_PROGRAMACION');
        agregarObraProyectoPOTUbicacion($(this).serialize());
    });
    //accion boton asociar instrumento
    $btnAsocialPotInstrumento.on('click', function(){
        if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
            if(!isEstructuraAgg){
                Swal.fire({
                    title: '¡Información!',
                    text: " No se encuentra asignado ningún proyecto POT a la ubicación actual",
                    confirmButtonText: 'Aceptar',
                    allowOutsideClick: () => false
                });

                return false;
            }else {
                $campoAggInstrIdUbiObra.val(idUbiObraPot);
                consultarInstrumentosPorIdObraProyPot();
                $('#modalAgregarInstrumentoPot').modal('show');
            }
        }else if(!esAdmin && !tienePermisosModificarDatos){
            let mensaje = "";
            if (clasificiacionALEntidad == clasificiacionAL ){
                mensaje = "No tiene permisos para modificar datos de la alcaldía seleccionada";
            }else{
                mensaje = "No tiene permisos para modificar datos de la entidad seleccionada";
            }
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

    //accion boton guardar instrumento
    $btnAgregarPotInstrumentoUbicacion.click(function(){
        let select2 = $instrumentoSelectPotUbi.val();
        if (select2 == "" || select2 == 0) {
            $instrumentoSelectPotUbi.next().find('.select2-selection').addClass('requerido');
            Swal.fire({
                title: '¡Información!',
                text: "Existen campos obligatorios que no se han registrado",
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
            })
            return false;
        } else {
            $instrumentoSelectPotUbi.next().find('.select2-selection').removeClass('requerido');
        }

    });
    $(document).on('submit', $formularioAgregarPotInstrumento, function (e) {
        e.preventDefault();
        if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
            let idProyInv = $('#idProyCopiarAsociacion').val();
            $('#idProyInvPotInst').val(idProyInv);
            $('#idPlanAccionPoyInst').val('PA_AFS_PLANIFICACION_PROGRAMACION');
            agregarObraProyectoInstrumentoPOTUbicacion($(this).serialize());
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
}
// funcion que permite cargar la estructura POT
function actionCargarPOTEstructura(){
    let promesaPOT = $.ajax({
        type: "GET",
        url: `/Segplan/core_controller_paprogramacion_consultar_estructura_pot_por_id_pa_ubicacion/${GLOBAL_id_pa_ubicacion_seleccionada}/${idPlanAperturaAnterior}`,
        beforeSend: function(){
            Swal.fire({
                title: 'Cargando...',
                allowOutsideClick: () => !Swal.isLoading(),
                onBeforeOpen: () => {
                  Swal.showLoading();
                }
              });
        },
        success: function (response) {
            
        },
        error: function (){
            Swal.close();
            Swal.fire({
                title: "¡Información!",
                text: 'Error de conexión',
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              })
        }
    });
    $.when(promesaPOT).done(function (response) {
        Swal.close();
        if(response.lstObjectsDTO.length>0){
            isEstructuraAgg = true;
            tieneObrasPot = true;
        }else{
            tieneObrasPot = false;
            isEstructuraAgg = false;
        }
        accionPintarEstructuraPot(response.lstObjectsDTO.reverse());
        idUbiObraPot = response.idUbiObra;
        idObraProyPot = response.idObraProyPot;
        if(idUbiObraPot == null || idUbiObraPot == undefined){
            idUbiObraPot=-1;
        }
        if(idObraProyPot == null || idObraProyPot == undefined){
            idObraProyPot =-1;
        }
        consultarTablaPOTInstrumento();
      })
}
// Metodo que permite pintar la estructura POT
function accionPintarEstructuraPot(estructuraPOT){
    let padre = $cambaArbolEstructuraPOT;
    padre.empty();
    for(let i=0; i<estructuraPOT.length; i++){
        if(i===0){
            padre.append(`<ul id='padre${i}' class="mt-2 texto-archivo-plano">
            <li style="color: #00529c;font-size:12px">Nivel ${i+1}</li>
            <li style="font-size:12px" id="descNivel${i}">${estructuraPOT[i].descripcion}</li>
            </ul>`);
            padre=$(`#padre${i}`);
        }else{
            padre.append(`<ul id='padre${i}' style="margin-left:15px" class="mt-2 texto-archivo-plano">
                <li style="color: #00529c;font-size:12px">Nivel ${i+1}</li>
                <li style="font-size:12px" id="descNivel${i}">${estructuraPOT[i].descripcion}</li>
                </ul>`);
            padre=$(`#padre${i}`);
        }
    }
    let boton;
    if (esProfesional){
        boton = `<button disabled type="button" style="margin-left: 10px;" class="contenedor-botones-acciones__btn-accion" onClick="eliminarPoTProyectoEstructura()">
                <img src="css/img/icono-eliminar.png" class="eliminar-pp contenedor-botones-acciones__img" >
                </button>`
    }else{
       boton = `<button type="button" style="margin-left: 10px;" class="contenedor-botones-acciones__btn-accion" onClick="eliminarPoTProyectoEstructura()">
                <img src="css/img/icono-eliminar.png" class="eliminar-pp contenedor-botones-acciones__img" >
                </button>`
    }
    $(`#descNivel${estructuraPOT.length-1}`).append(boton);
}

// metodo que pinta la tabla de POT instrumentos
function consultarTablaPOTInstrumento(){
    'use strict';
    $('#idTablePOTInstrumentosprogramacion').DataTable().clear();
    $('#idTablePOTInstrumentosprogramacion').empty();

    let  tablePOTInstrumento = $('#idTablePOTInstrumentosprogramacion').DataTable({
        "initComplete": function(settings, json) {
            
            instrumentosAsociados=json.recordsTotal;
            if(esProfesional){
                $('#btnEliminarPaActUbiPotObraInstr').attr('disabled',true);
            }
          },
        "destroy": true,
        "colReorder": true,
        "processing": true,
        "serverSide": true,
        "lengthChange": true,
        "searching": true,
        "ordering": true,
        "info": true,
        "autoWidth": true,
        "lengthMenu": [[5, 10, 25, 50, -1], [ 5, 10, 25, 50, "Todos" ] ],
        "pageLength": 5,

        "language": {
            "processing" : 'Cargando...',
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
            "url": "/Segplan/paprogramacionObtenerTodosPaActUbiPotObraInstrFiltrado/" + idUbiObraPot+"/"+idPlanAperturaAnterior,
            "type": "POST"
        },
        "columns": [
            { data: "stringCodigoPotInstrumento", className: "derechaPresupuesto", "width": "6%" },
            { data: "stringLsDenominacionPotInstrumento" },
            {
                "render": function () {
                    return `<div class="contenedor-botones-acciones">
                    <button  type="button" id="btnEliminarPaActUbiPotObraInstr" class="stopProp EliminarPaActUbiPotObraInstr contenedor-botones-acciones__btn-accion delete btnEliminarInstr">
                    <img src="css/img/icono-eliminar.png" class="contenedor-botones-acciones__img elimina">
                    </button>
                    </div>`
                }, "orderable": false, className: "icon centrarIconosTablas", "width": "15%"
            }
        ],

    });
    yadcf.init(tablePOTInstrumento, [{
        column_number: 0,
        filter_type: "text",
        filter_reset_button_text: false,
        filter_delay: 500
    }, {
        column_number: 1,
        filter_type: "text",
        filter_reset_button_text: false,
        filter_delay: 500
    }
    ]);

    $('div.dataTables_length select').addClass("formato-2");

    // Permite la posterior eliminacion de un PotObraInstr
    PaActUbiPotObraInstrDTO("#idTablePOTInstrumentosprogramacion tbody", tablePOTInstrumento);
    
    $('#idTablePOTInstrumentosprogramacion tbody').on('mouseleave','tr',function(){
        $(this).find('.icon').find('.btnEliminarInstr').find('.elimina').attr("src","css/img/icono-eliminar.png");
});

$('#idTablePOTInstrumentosprogramacion tbody').on('mouseover','tr',function(){
    $(this).find('.icon').find('.btnEliminarInstr').find('.elimina').attr("src","css/img/eliminar-rollover.png");
});
}

// consultar POT Asignables
function consultarObrasPOTAsignablesAlPI(){
    $.ajax({
        type: "GET",
        url: `/Segplan/paprogramacion_obtener_todos_bp_proy_inv_obra_pot_asignables_por_id_proy_inversion/${GLOBAL_id_proyecto_inversion}`,
        beforeSend: function(){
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
            Swal.close();
            llenarSelectObraPOT(response.lstObjectsDTO);
        },
        error: function(){
            Swal.close();
            Swal.fire({
                title: "¡Información!",
                text: 'Error de conexión',
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              })
        }
    });
}

//llenar select de obras pot disponibles
function llenarSelectObraPOT(potObraDisponibles){
    $selectObraProyectoPOT.empty();
	let newOption = new Option("Seleccione una opción", "", false, false);
    $selectObraProyectoPOT.append(newOption);
    potObraDisponibles.forEach(obraPot => {
            let data = {
				id: obraPot.idPiObraPot,
				text: obraPot.stringObraProyPot
			}
			let newOption = new Option(data.text, data.id, false, false);
			$selectObraProyectoPOT.append(newOption);
        });

        $selectObraProyectoPOT.val('').trigger('change');
}

//agregar un proyecto POT
function agregarObraProyectoPOTUbicacion(data){
    $.ajax({
        type: "POST",
        url: "/Segplan/agregar_pa_act_ubi_pot_obra",
        data: data,
        beforeSend: function (){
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
            Swal.close();
            Swal.fire({
                title: "¡Información!",
                text: response.msgRespuesta,
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              }).then((result) => {
                  if(response.codigoRespuesta == 600){
                      window.location.href="/Segplan/home"
                  }else if(response.codigoRespuesta==200){
                    $modalAggPOTObraUb.modal('hide');
                    actionCargarPOTEstructura();
                    }
              });
        },
        error: function(){
            Swal.close();
            Swal.fire({
                title: "¡Información!",
                text: 'Error de conexión',
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              })
        }
    });
}
// consulta instrumentos pot
function consultarInstrumentosPorIdObraProyPot(){
    $.ajax({
        type: "GET",
        url: `/Segplan/consultar_pot_proyecto_instrumento_por_filtro/${idObraProyPot}`,
        beforeSend: function(){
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
            Swal.close();
            if(response.lstObjectsDTO.length > 0){
                llenarSelectInstrumentosUbicacion(response.lstObjectsDTO);
            }
            console.log("Instrumentos");
            console.log(response);
        },
        error: function(){
            Swal.close();
            Swal.fire({
                title: "¡Información!",
                text: 'Error de conexión',
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              })
        }
    });
}
// llena select de agregar instrumentos
function llenarSelectInstrumentosUbicacion(instrumentos){
    $instrumentoSelectPotUbi.empty();
	let newOption = new Option("Seleccione una opción", "", false, false);
    $instrumentoSelectPotUbi.append(newOption);
    instrumentos.forEach(instrumento => {
            let data = {
				id: instrumento.idProyectoInstrumento,
				text: instrumento.nombreInstrumento
			}
			let newOption = new Option(data.text, data.id, false, false);
			$instrumentoSelectPotUbi.append(newOption);
        });

        $instrumentoSelectPotUbi.val('').trigger('change');
    
}
// funcion que permite agregar un potInstrumento ubicacion
function agregarObraProyectoInstrumentoPOTUbicacion(data){
    data.idProyInv= $('#idProyCopiarAsociacion').val();
    console.log(data);
    $.ajax({
        type: "post",
        url: "/Segplan/registrar_instrumento_proyecto_instrumento",
        data: data,
        beforeSend: function (){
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
            Swal.fire({
                title: "¡Información!",
                text: response.msgRespuesta,
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              }).then((result) => {
                  if(response.codigoRespuesta == 600){
                      window.location.href="/Segplan/home"
                  }else if(response.codigoRespuesta==200){
                    $modalAgregarInstrumentoPot.modal('hide');
                    consultarTablaPOTInstrumento();
                    }
              });
        },
        error: function(){
            Swal.close();
            Swal.fire({
                title: "¡Información!",
                text: 'Error de conexión',
                confirmButtonText: 'Aceptar',
                allowOutsideClick: () => false
              })
        }
    });
}

// metodo para eliminar Plan de ordenamiento territorial (POT) - Estructura
function eliminarPoTProyectoEstructura() {
    if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
        Swal.fire({
            title: '¡Advertencia!',
            text: "¿Está seguro de eliminar el registro seleccionado?",
            showCancelButton: true,
            confirmButtonColor: '#3085d6',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Aceptar',
            cancelButtonText: 'Cancelar',
        }).then((result) => {
            let idProyInv = $('#idProyCopiarAsociacion').val();
            let tipoPLanAccion = 'PA_AFS_PLANIFICACION_PROGRAMACION';
            if (result.value) {
                $.ajax({
                    type: "GET",
                    url: `/Segplan/eliminar_paactubipotobra_por_id/${idUbiObraPot}/${idProyInv}/${tipoPLanAccion}`,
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
                        Swal.fire({
                            title: "¡Información!",
                            text: response.msgRespuesta,
                            confirmButtonText: 'Aceptar',
                            allowOutsideClick: () => false
                        }).then((result) => {
                            if(response.codigoRespuesta== 600){
                                window.location.href="Segplan/home"
                            }else if (response.codigoRespuesta == 200) {
                                isEstructuraAgg=false;
                                actionCargarPOTEstructura();
                            }
                        });
                    },
                    error: function(){
                        Swal.close();
                        Swal.fire({
                            title: "¡Información!",
                            text: 'Error de conexión',
                            confirmButtonText: 'Aceptar',
                            allowOutsideClick: () => false
                        })
                    }
                });
            }
        })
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

//  metodo para eliminar Plan de ordenamiento territorial (POT) - Instrumento
function PaActUbiPotObraInstrDTO (tbody, table) {
	$(tbody).on(
        "click",
        "button.btnEliminarInstr",
        function (e) {
            e.stopPropagation();

            if((esAdmin || tienePermisosModificarDatos) && tieneGestionCrudHabilitada){
                if (table.row(this).child.isShown()) {
                    var data = table.row(this).data();
                } else {
                    var data = table.row($(this).parents("tr")).data();
                }
                var data = table.row($(this).parents("tr")).data();


                // peticion de eliminar

                Swal.fire({
                    title: '¡Información!',
                    text: "¿Está seguro de eliminar el registro seleccionado?",
                    showCancelButton: true,
                    confirmButtonColor: '#3085d6',
                    cancelButtonColor: '#d33',
                    confirmButtonText: '¡Aceptar!',
                    cancelButtonText: 'Cancelar'
                }).then((result) => {
                    if (result.value) {
                        let idProyInv = $('#idProyCopiarAsociacion').val();
                        $.ajax({
                            type: "get",
                            url: `/Segplan/eliminar_pa_act_ubi_pot_obra_instr/${data.idPotInstr}/${idProyInv}`,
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
                                Swal.fire({
                                    title: "¡Información!",
                                    text: response.msgRespuesta,
                                    confirmButtonText: 'Aceptar',
                                    allowOutsideClick: () => false
                                }).then((result) => {
                                    if(response.codigoRespuesta== 600){
                                        window.location.href="/Segplan/home"
                                    }else if (response.codigoRespuesta == 200) {

                                        consultarTablaPOTInstrumento();
                                    }
                                });
                            }
                        });

                    }
                })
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

        })
}
