$(document).ready(function () {


    $('#dtablaEntidades  thead th').each(function () {
        var title = $(this).text();
        if (title !== "Acción") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
    });


    $('#dtabla2 thead th').each(function () {
        var title_1 = $(this).text();

        if (title_1 !== "Acción") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title_1 + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"   placeholder="&#xf0b0; Filtrar ' + title_1 + '" />' + '</div>' + '</div>');
        }

    });

    $('#dtablaPlantilla thead th').each(function () {
        var title_2 = $(this).text();

        if (title_2 !== "Acción") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title_2 + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"   placeholder="&#xf0b0; Filtrar ' + title_2 + '" />' + '</div>' + '</div>');
        }

    });

    // $('#dtableBp  thead th').each(function () {
    //     var title = $(this).text();
    //     if (title !== "Acción" && title !== "Sector" && title !== "Versión" && title !== "Estado" && $(this).attr('id') !== "idThAccionConsultarProyectoEntidad") {
    //         $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="word-break: break-word; !important;">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
    //     }else if(title === "Sector" || title === "Versión" || title === "Estado"){
    //         $(this).html('<div class="form-group" id="centrado2">' + '<label for="th">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
    //     } else if(title === "Acción"){
    //         $(this).html('<div class="form-group" id="centrado2">' + '<label for="th">' + title + '</label>');
    //     }
    // });

    $('#dtableBpFichaEbi  thead th').each(function () {
        var title = $(this).text().trim();
        if (title !== "Ficha EBI" && title !== "Seleccione Ficha" && title !== "Adicionar Adjuntos" && title !== "Arbol de problemas" && title !== "Formulación del Proyecto" && title !== "Participación Ciudadana") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
        if(title == "Código del proyecto"){
            var titleAux = "Código del\nproyecto";
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="white-space: break-spaces; !important;">' + titleAux + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
        if(title == "Número de Versión"){
            var titleAux = "Número de\nVersión";
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="white-space: break-spaces; !important;">' + titleAux + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
        if(title == "Fecha de Versión"){
            var titleAux = "Fecha de\nVersión";
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="white-space: break-spaces; !important;">' + titleAux + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
    });

    var table_2 = $('#dtabla2').DataTable({

        "processing": true,
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-7'>>" +
            "<'row'<'col-sm-8 col-md-7'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });
    $('div.dataTables_length select').addClass("formato-2");

    $.fn.DataTable.ext.pager.numbers_length = 5;

    $('div.dataTables_length select').addClass("formato-2");

    // var tableBp = $('#dtableBp').DataTable({
    //     "orderCellsTop": true,
    //     "order": [3, 'desc'],
    //     "columnDefs": [
    //         {"orderable": false, "targets": 11},
    //         { "width": "4%", "targets": [5] },
    //         { "width": "5%", "targets": [3,6,7,8] },
    //         { "width": "5.5%", "targets": [11] }
    //     ],
    //     "processing": true,
    //     "ordering": true,
    //     "language": {
    //         "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
    //         "infoEmpty": '<div class="formato">0 de 0.</div>',
    //         "infoFiltered": '<div class="formato">(filtrados de un total de _MAX_ registros)</div>',
    //         "zeroRecords": "No se han encontrado coincidencias.",
    //         "responsive": true,
    //         "paginate": {
    //             "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
    //             "last": '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
    //             "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
    //             "previous": '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
    //         },
    //         "lengthMenu": "_MENU_",
    //     },
    //
    //     "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
    //     "pageLength": 5,
    //     "pagingType": "full_numbers",
    //     "dom": "<'row'<'col-sm-5 col-md-7'>>" +
    //         "<'row'<'col-sm-8 col-md-5'tr>>" +
    //         "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",
    //
    // });

    var tableBpFichaEbi = $('#dtableBpFichaEbi').DataTable({
        "orderCellsTop": true,
        "order": [1, 'desc'],
        "columnDefs": [
            {"orderable": false, "targets": 12},
            {"width": "1%", "targets": 0}
        ],
        "processing": true,
        "ordering": true,
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-7'>>" +
            "<'row'<'col-sm-8 col-md-7'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });


    var dtableBpFichaEbiRegistrado = $('#dtableBpFichaEbiRegistrado').DataTable({
        "orderCellsTop": true,
        "order": [1, 'desc'],
        "columnDefs": [
            {"orderable": true, "targets": 5, "sortable": true},
            { "width": "18%", "targets": [3] },
            { "width": "18%", "targets": [5] },
        ],
        "processing": true,
        "ordering": true,
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-7'>>" +
            "<'row'<'col-sm-8 col-md-7'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });
    $('div.dataTables_length select').addClass("formato-2");
    // Apply the search
    
    table_2.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });

    tableBpFichaEbi.columns().every(function () {
        var that = this;
        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value && this.value !== "-1") {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });
    
    // tableBp.columns().every(function () {
    //     var that = this;
    //
    //     $('input', this.header()).on('keyup change clear', function () {
    //         if (that.search() !== this.value) {
    //             that
    //                 .search(this.value)
    //                 .draw();
    //         }
    //     });
    // });

    dtableBpFichaEbiRegistrado.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });

    });
    $('#dtablaConsecutivo  thead th').each(function () {
        var title = $(this).text();
        if (title !== "Acción") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
    });

    $.fn.DataTable.ext.pager.numbers_length = 5;

    var tableConsecutivo = $('#dtablaConsecutivo').DataTable({
        "orderCellsTop": true,
        "order": [0, 'desc'],
        "columnDefs": [
            {"orderable": false, "targets": 6},
        ],
        "processing": true,
        "ordering": true,
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-12'>>" +
            "<'row'<'col-sm-8 col-md-12'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });
    $('div.dataTables_length select').addClass("formato-2");

    tableConsecutivo.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });


    hoverPlantilla();
    hoverUsuario();
    hoverEntidades();
    hoverProyectosInscripcion();

});

$(document).ready(function () {

    var buttonpressed;
    $('.myFormButton').click(function () {
        buttonpressed = $(this).attr('name')
    })
    $(document).on('submit', '#form', function (e) {

        e.preventDefault();
        var alerta = "";

        var data = $(this).serialize();
        var table = $('#dtabla').DataTable();
        var pagina_actual = table.page();
        var pag_len = table.page.len();

        if (buttonpressed === "save") {
            gestion = document.getElementById("agregar").value;
            alerta = "agregar";
        } else {
            gestion = document.getElementById("edit").value;
            alerta = "edit";
        }
        // AJAX.
        $.ajax({
            type: 'POST',
            url: '/appweb/' + gestion,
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

                table.destroy();
                filtro(table, data, pag_len, pagina_actual);

            },
            error:
                function () {
                    Swal.close();

                }
            ,
            complete:
                function () {
                    Swal.close();
                    if (alerta === "agregar") {
                        exitoLoad();
                    } else {
                        editarLoad();
                    }

                }
        });
        return false;
    });
});//
function exitoLoad() {
    Swal.fire({
        title: 'Operación exitosa!',
        text: "Registro creado",
        icon: 'success',
        allowOutsideClick: () => false
    })
}

function editarLoad() {
    Swal.fire({
        title: 'Operación exitosa!',
        text: "Registro modificado",
        icon: 'success',
        allowOutsideClick: () => false
    })
}

function crearEntidad(codigo, entidad, sigla, dominio) {

    $.ajax({

        type: 'GET',
        url: '/appweb/' + 'crear-ent/' + entidad + '/' + sigla + '/' + dominio + '/' + codigo,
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
            href.location.replace(data);

        },
        error:
            function () {
                Swal.close();

            }
        ,
        complete:
            function () {
                Swal.close();


            }
    });


}

function cargarTablaUsuarios(listUsuarios) {
    var rol = document.getElementById("rolJefe").value;
    var rolUsuario = document.getElementById("rolUser").value;
    var entidad = document.getElementById("entidadUser").value;
    var codigoInterno = document.getElementById("codigoUserInterno").value;
    console.log(listUsuarios)


    for (var i = 0; i < listUsuarios.length; i++) {
        if (rolUsuario.includes(rol)) {

            if (entidad === listUsuarios[i].segEntidad.codigoEntidad) {
                var contenido = "";
                var estadoUsuario = "";
                contenido += '<tr>';
                contenido += '<td>' + cutText(listUsuarios[i].usuario) + '</td>';
                contenido += '<td>' + cutText(listUsuarios[i].correoElectronico) + '</td>';
                contenido += '<td>' + listUsuarios[i].nombre + '</td>';
                contenido += '<td>' + listUsuarios[i].segRol.codigoRol + '</td>';
                contenido += '<td>' + listUsuarios[i].identificacion + '</td>';
                contenido += '<td>' + listUsuarios[i].segEntidad.nombre + '</td>';
                if (listUsuarios[i].estado == 1) {
                    estadoUsuario = 'Activo';
                    contenido += '<td>' + estadoUsuario + '</td>';
                } else {
                    estadoUsuario = 'Inactivo';
                    contenido += '<td>' + estadoUsuario + '</td>';
                }
                contenido += '<td>' + listUsuarios[i].fechaCreacionFormato + '</td>'
                contenido += '<td><button href="" type="submit" onclick="enviar(\'' + listUsuarios[i].usuario + '\', \'' + listUsuarios[i].correoElectronico + '\',\'' + listUsuarios[i].segEntidad.nombre + '\', \'' + listUsuarios[i].nombre + '\', \'' + listUsuarios[i].segRol.codigoRol + '\', \'' + listUsuarios[i].segEntidad.codigoDistrital + '\',\'' + listUsuarios[i].identificacion + '\')"  class="ver">';
                contenido += '<img src="css/img/icono-1-azul.png" class="editar"></button></td>';
                contenido += '</tr>';
                $('#idBody').append(contenido);
            }
            if (entidad === "Interno") {
                if (codigoInterno === listUsuarios[i].segEntidad.codigoDistrital) {
                    var contenido = "";
                    contenido += '<tr>';
                    contenido += '<td>' + cutText(listUsuarios[i].usuario) + '</td>';
                    contenido += '<td>' + cutText(listUsuarios[i].correoElectronico) + '</td>';
                    contenido += '<td>' + listUsuarios[i].nombre + '</td>';
                    contenido += '<td>' + listUsuarios[i].segRol.codigoRol + '</td>';
                    contenido += '<td>' + listUsuarios[i].identificacion + '</td>';
                    contenido += '<td>' + listUsuarios[i].segEntidad.nombre + '</td>';
                    if (listUsuarios[i].estado == 1) {
                        estadoUsuario = 'Activo';
                        contenido += '<td>' + estadoUsuario + '</td>';
                    } else {
                        estadoUsuario = 'Inactivo';
                        contenido += '<td>' + estadoUsuario + '</td>';
                    }
                    contenido += '<td>' + listUsuarios[i].fechaCreacionFormato + '</td>'
                    contenido += '<td><button href="" type="submit" onclick="enviar(\'' + listUsuarios[i].usuario + '\', \'' + listUsuarios[i].correoElectronico + '\',\'' + listUsuarios[i].segEntidad.nombre + '\', \'' + listUsuarios[i].nombre + '\', \'' + listUsuarios[i].segRol.codigoRol + '\', \'' + listUsuarios[i].segEntidad.codigoDistrital + '\',\'' + listUsuarios[i].identificacion + '\')"  class="ver">';
                    contenido += '<img src="css/img/icono-1-azul.png" class="editar"></button></td>';
                    contenido += '</tr>';
                    $('#idBody').append(contenido);
                }
            }

        } else {

            var contenido = "";
            contenido += '<tr>';
            contenido += '<td>' + cutText(listUsuarios[i].usuario) + '</td>';
            contenido += '<td>' + cutText(listUsuarios[i].correoElectronico) + '</td>';
            contenido += '<td>' + listUsuarios[i].nombre + '</td>';
            contenido += '<td>' + listUsuarios[i].segRol.codigoRol + '</td>';
            contenido += '<td>' + listUsuarios[i].identificacion + '</td>';
            contenido += '<td>' + listUsuarios[i].segEntidad.nombre + '</td>';
            if (listUsuarios[i].estado == 1) {
                estadoUsuario = 'Activo';
                contenido += '<td>' + estadoUsuario + '</td>';
            } else {
                estadoUsuario = 'Inactivo';
                contenido += '<td>' + estadoUsuario + '</td>';
            }
            contenido += '<td>' + listUsuarios[i].fechaCreacionFormato + '</td>'
            contenido += '<td><button href="" type="submit" onclick="enviar(\'' + listUsuarios[i].usuario + '\', \'' + listUsuarios[i].correoElectronico + '\',\'' + listUsuarios[i].segEntidad.nombre + '\', \'' + listUsuarios[i].nombre + '\', \'' + listUsuarios[i].segRol.codigoRol + '\', \'' + listUsuarios[i].segEntidad.codigoDistrital + '\',\'' + listUsuarios[i].identificacion + '\')"  class="ver">';
            contenido += '<img src="css/img/icono-1-azul.png" class="editar"></button></td>';
            contenido += '</tr>';
            $('#idBody').append(contenido);
        }

    }


    $('#dtablaUsuarios thead th').each(function () {
        var title = $(this).text();
        if (title === "Fecha de creación") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="date"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
        if (title !== "Acción" && title !== "Fecha de creación") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }


        var tableUsuarios = $('#dtablaUsuarios').DataTable({
            "order": [[0, "desc"]],
            "columnDefs": [
                {"orderable": false, "targets": 8},
                { "width": "1%", "targets": [7,8] },
                { "width": "14%", "targets": [0,1,2,3,4,5,6] },
            ],
            "destroy": true,
            "processing": true,
            "language": {
                "info": '<div class="formato">_END_ de _TOTAL_ registros</div>',
                "infoEmpty": '<div class="formato">0 de 0.</div>',
                "infoFiltered": '<div class="formato">(filtrados de un total de _MAX_ registros)</div>',
                "zeroRecords": "No se han encontrado coincidencias.",
                "paginate": {
                    "first": '<img src="css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
                    "last": '<img src="css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
                    "next": '<img src="css/img/icono-flecha-derecha.png" class="flecha-paginador">',
                    "previous": '<img src="css/img/icono-flecha-izquierda.png" class="flecha-paginador">'
                },
                "lengthMenu": "_MENU_",
            },

            "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
            "pageLength": 5,
            "pagingType": "full_numbers",
            "dom": "<'row'<'col-sm-5 col-md-12'>>" +
                "<'row'<'col-sm-8 col-md-12'tr>>" +
                "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

        });
        $('div.dataTables_length select').addClass("formato-2");
        $.fn.DataTable.ext.pager.numbers_length = 5;


        tableUsuarios.columns().every(function () {
            var that = this;

            $('input', this.header()).on('keyup change clear', function () {
                if (that.search() !== this.value) {
                    that
                        .search(this.value)
                        .draw();
                }
            });
        });

    });
    $("#dtablaUsuarios_wrapper").css("width","99%");
}

function cargarTablaEntidades() {

    var tableEntidades = $('#dtablaEntidades').DataTable({
        "orderCellsTop": true,
        "order": [0, 'desc'],
        "columnDefs": [
            {"orderable": false, "targets": 5},
            { "width": "5%", "targets": [0,3] }
        ],
        "processing": true,
        "ordering": true,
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-12'>>" +
            "<'row'<'col-sm-8 col-md-12'tr>>" +
            "<'row'<'col-sm-2 col-md-2'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });
    $('div.dataTables_length select').addClass("formato-2");
    $.fn.DataTable.ext.pager.numbers_length = 5;
    tableEntidades.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });
    $("#dtablaEntidades_wrapper").css("width","99%");
}

function hoverPlantilla() {
    $('#dtablaPlantilla tbody').on('mouseover', 'tr', function () {
        $(this).find('#idEditPlantilla').find('.editar').attr("src", "css/img/editar-rollover.png");
    });
    $('#dtablaPlantilla tbody').on('mouseleave', 'tr', function () {
        $(this).find('#idEditPlantilla').find('.editar').attr("src", "css/img/icono-1-azul.png");
    });
}

function hoverUsuario() {
    $('#dtablaUsuarios tbody').on('mouseover', 'tr', function () {
        $(this).find('.ver').find('.editar').attr("src", "css/img/editar-rollover.png");
    });
    $('#dtablaUsuarios tbody').on('mouseleave', 'tr', function () {
        $(this).find('.ver').find('.editar').attr("src", "css/img/icono-1-azul.png");
    });
}

function hoverEntidades() {
    $('#dtablaEntidades tbody').on('mouseover', 'tr', function () {
        $(this).find('.ver').find('.editar').attr("src", "css/img/editar-rollover.png");
    });
    $('#dtablaEntidades tbody').on('mouseleave', 'tr', function () {
        $(this).find('.ver').find('.editar').attr("src", "css/img/icono-1-azul.png");
    });
}

function hoverFichaEbi() {
     $('#dtableBpFichaEbi  thead th').each(function () {
         var title = $(this).text().trim();
         if (title !== "Ficha EBI" && title !== "Seleccione Ficha" && title !== "Adicionar Adjuntos" && title !== "Arbol de problemas" && title !== "Formulación del Proyecto" && title !== "Participación Ciudadana") {
             $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
         }
         if(title == "Código del\nproyecto"){
             var titleAux = "Código del\nproyecto";
             $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="white-space: break-spaces; !important;">' + titleAux + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
         }
         if(title == "Número de\nVersión"){
             var titleAux = "Número de\nVersión";
             $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="white-space: break-spaces; !important;">' + titleAux + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
         }
         if(title == "Fecha de\nVersión"){
             var titleAux = "Fecha de\nVersión";
             $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" style="white-space: break-spaces; !important;">' + titleAux + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
         }
     });
    var tableBpFichaEbi = $('#dtableBpFichaEbi').DataTable({
        "orderCellsTop": true,
        "order": [1, 'desc'],
        "columnDefs": [
            {"orderable": true, "targets": 0, "sortable": true},
            {"orderable": true, "targets": 1, "sortable": true},
            {"orderable": true, "targets": 2, "sortable": true},
            {"orderable": true, "targets": 3, "sortable": true},
            {"orderable": true, "targets": 4, "sortable": true},
            {"orderable": true, "targets": 5, "sortable": true},
            {"orderable": true, "targets": 6, "sortable": true},
            {"orderable": false, "targets": 7, "sortable": false},
            {"orderable": false, "targets": 8, "sortable": false},
            {"orderable": false, "targets": 9, "sortable": false},
            {"orderable": false, "targets": 10, "sortable": false},
            {"orderable": false, "targets": 11, "sortable": false},
            {"orderable": false, "targets": 12, "sortable": false},
        ],
        "processing": true,
        "ordering": true,
        "language": {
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
        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-12'>>" +
            "<'row'<'col-sm-8 col-md-12'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });

     tableBpFichaEbi.columns().every(function () {
         var that = this;

         $('input:not([type="checkbox"])', this.header()).on('keyup change clear', function () {
             if (that.search() !== this.value) {
                 that
                     .search(this.value)
                     .draw();
             }
         });
     });


    $('#tableBpFichaEbi tbody').on('mouseover', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/lupa-rollover.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/editar-rollover.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/eliminar-rollover.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear-morado.png");
    });
    $('#tableBpFichaEbi tbody').on('mouseleave', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/icono-lupa.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/icono-1-azul.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/icono-eliminar.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear.png");
    });
}


function hoverReporteProyectoRegistrado() {
    $('#dtableBpFichaEbiRegistrado  thead th').each(function () {
        var title = $(this).text();
        $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
    });
    var dtableBpFichaEbiRegistrado = $('#dtableBpFichaEbiRegistrado').DataTable({
        "orderCellsTop": true,
        "order": [1, 'desc'],
        "columnDefs": [
            {orderable: true, targets: 5, sortable: true},
            {"width": '18%', "targets": 0},
            {"width": '18%', "targets": 1},
            {"width": '18%', "targets": 2},
            {"width": '18%', "targets": 3},
            {"width": '18%', "targets": 4}
        ],
        "processing": true,
        "ordering": true,
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-12'>>" +
            "<'row'<'col-sm-8 col-md-12'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });

    dtableBpFichaEbiRegistrado.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });


    $('#dtableBpFichaEbiRegistrado tbody').on('mouseover', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/lupa-rollover.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/editar-rollover.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/eliminar-rollover.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear-morado.png");
    });
    $('#dtableBpFichaEbiRegistrado tbody').on('mouseleave', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/icono-lupa.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/icono-1-azul.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/icono-eliminar.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear.png");
    });
}

function hoverAporteCiudadano() {
    $('#dtablaAporteCiudadano  thead th').each(function () {
        var title = $(this).text().trim();
        if (title !== "Informe Iniciativa Ciudadana") {
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
        if(title == "Estado Iniciativa"){
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 100px !important;" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
        if(title == "Viabilidad"){
            $(this).html('<div class="form-group" id="centrado2">' + '<label for="th" class="blanco">' + title + '</label>' + '<div class="centrado">' + '<input class="form-control filter" style="width: 80px !important;" id="nombre1" type="text"  placeholder="&#xf0b0; Filtrar ' + title + '" />' + '</div>' + '</div>');
        }
    });
    var dtablaAporteCiudadano = $('#dtablaAporteCiudadano').DataTable({
        "orderCellsTop": true,
        "order": [1, 'desc'],
        "columnDefs": [
            {"orderable": false, "targets": 8},
            { "width": "1%", "targets": [0] }
        ],
        "processing": true,
        "ordering": true,
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-12'>>" +
            "<'row'<'col-sm-8 col-md-12'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });

    dtablaAporteCiudadano.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });


    $('#dtablaAporteCiudadano tbody').on('mouseover', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/lupa-rollover.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/editar-rollover.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/eliminar-rollover.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear-morado.png");
    });
    $('#dtablaAporteCiudadano tbody').on('mouseleave', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/icono-lupa.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/icono-1-azul.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/icono-eliminar.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear.png");
    });
}

function hoverProyectosInscripcion() {
    $('#dtableBp tbody').on('mouseover', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/lupa-rollover.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/editar-rollover.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/eliminar-rollover.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear-morado.png");
    });
    $('#dtableBp tbody').on('mouseleave', 'tr', function () {
        $(this).find('.lupa-ver').find('.editar').attr("src", "css/img/icono-lupa.png");
        $(this).find('.edit-bp').find('.editar').attr("src", "css/img/icono-1-azul.png");
        $(this).find('.elimina-bp').find('.eliminar-bp').attr("src", "css/img/icono-eliminar.png");
        $(this).find('.bloquear-bp').find('.bloquear-bp').attr("src", "css/img/icono-desbloquear.png");
    });


}

function cargarTablaPlantilla() {
    var tablePlantilla = $('#dtablaPlantilla').DataTable({
        "processing": true,
        "columnDefs": [
            {"orderable": false, "targets": 6},
            { "width": "5%", "targets": [0] },
            { "width": "10%", "targets": [1,2,3,4,5] },
            { "width": "5%", "targets": [6] },
        ],
        "language": {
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

        "lengthMenu": [[5, 10, 20, 50, -1], [5, 10, 20, 50, "Todos"]],
        "pageLength": 5,
        "pagingType": "full_numbers",
        "dom": "<'row'<'col-sm-5 col-md-12'>>" +
            "<'row'<'col-sm-8 col-md-12'tr>>" +
            "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",

    });
    $('div.dataTables_length select').addClass("formato-2");
    
    tablePlantilla.columns().every(function () {
        var that = this;

        $('input', this.header()).on('keyup change clear', function () {
            if (that.search() !== this.value) {
                that
                    .search(this.value)
                    .draw();
            }
        });
    });
    $("#dtablaPlantilla_wrapper").css("width","99%");
}

function cutText(text)
{
    if(text !== null)
    {
        let lon = text.length;
        if(lon < 30)
        {
            return text;
        }
        let cont = 30;
        let ini = 0;
        let cant = Math.round(lon/30) + 1;
        let res = '';
        for(let i = 0; i<cant; i++){res = res + '<br>' + text.substring(ini,cont);ini = cont; cont = cont*2;}
        return res;
    } else {
        return text;
    }
}