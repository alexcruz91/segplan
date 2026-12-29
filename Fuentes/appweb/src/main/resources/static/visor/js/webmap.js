let layer_limites_distritales,
  layer_localidades,
  layer_departamentos,
  layer_municipios,
  layer_upz,
  layer_upr,
  layer_barrios,
  layer_veredas,
  layer_limites,
  layer_limites_proyectos;
let map, view, feat_distrito, polygon_graphic, feat_seleccion;
let tabla_resumen, id_proyecto, feature_delete;
let lista_feat_localidades,
  lista_feat_departamentos,
  lista_feat_municipios,
  lista_feat_barrios;
let val_tipo_localidad, val_codigo_localidad, val_nivel_dpto_mpio;
var FLayer, popupTemplateMunicipio, popupTemplateDepartamento;

require([
  'esri/Map',
  'esri/views/MapView',
  'esri/layers/FeatureLayer',
  'esri/Graphic',
], function (Map, MapView, FeatureLayer, Graphic) {
  FLayer = FeatureLayer;
  val_tipo_localidad = '';

  var parameters = location.search.substring(1).split('&');
  var temp = parameters[0].split('=');
  id_proyecto = unescape(temp[1]);

  //id_proyecto = 999;

  map = new Map({
    basemap: 'osm',
  });

  view = new MapView({
    container: 'viewDiv',
    map: map,
    center: [-74.0721, 4.3111],
    //zoom: 14
  });

  /*************************
   * Agregar feature layer
   *************************/
  token = null;
  layer_limites_distritales = retorna_layer(url_limites_distritales);
  layer_localidades = retorna_layer(url_layer_localidades);
  layer_upz = retorna_layer(url_upz);
  layer_upr = retorna_layer(url_upr);
  layer_barrios = retorna_layer(url_barrios);
  layer_departamentos = retorna_layer(url_departamentos);
  layer_municipios = retorna_layer(url_municipios);
  layer_veredas = retorna_layer(url_veredas);
  //layer_limites = retorna_layer(url_limites);
  //layer_limites_proyectos = retorna_layer(url_limites_proyectos);

  function retorna_layer(url) {
    return new FeatureLayer({
      url: url,
      visible: true,
    });
  }

  //map.addMany([layer_localidades/*, layer_limites_distritales, layer_municipios, layer_departamentos*/]);

  var popupTemplateDistrito = {
    title: 'Código Municipio: {CODIGO_ID}',
    outFields: ['*'],
    content: cargarContenidoDistrito,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  var popupTemplateLocalidad = {
    title: 'Código Localidad: {CODIGO_LOCALIDAD}',
    outFields: ['*'],
    content: cargarContenidoLocalidad,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  var popupTemplateUPZ = {
    title: 'Código UPZ: {CODIGO_UPZ}',
    outFields: ['*'],
    content: cargarContenidoUPZ,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  var popupTemplateUPR = {
    title: 'Código UPR: {CODIGO_UPR}',
    outFields: ['*'],
    content: cargarContenidoUPR,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  var popupTemplateBarrio = {
    title: 'Código Barrio: {CODIGO_BARRIO}',
    outFields: ['*'],
    content: cargarContenidoBarrio,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  var popupTemplateVereda = {
    title: 'Código Vereda: {CODIGO_ID}',
    outFields: ['*'],
    content: cargarContenidoVereda,
    fieldInfos: [
      {
        fieldName: 'NOMB_BARR',
      },
    ],
  };

  popupTemplateDepartamento = {
    // autocasts as new PopupTemplate()
    title: 'Código Departamento: {CODIGO_DEPARTAMENTO}',
    outFields: ['*'],
    content: cargarContenidoDpto,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  popupTemplateMunicipio = {
    // autocasts as new PopupTemplate()
    title: 'Código Municipio: {CODIGO_MUNICIPIO}',
    outFields: ['*'],
    content: cargarContenidoMpio,
    fieldInfos: [
      {
        fieldName: 'NOMBRE_MUNICIPIO',
      },
    ],
  };

  popupTemplateLimite = {
    // autocasts as new PopupTemplate()
    //title: "",
    outFields: ['*'],
    content: cargarContenidoLimite,
    fieldInfos: [
      {
        fieldName: 'NOMBRE',
      },
    ],
  };

  //Se agregan los popupstemplate a la capa correspondiente
  layer_limites_distritales.popupTemplate = popupTemplateDistrito;
  layer_localidades.popupTemplate = popupTemplateLocalidad;
  layer_upz.popupTemplate = popupTemplateUPZ;
  layer_upr.popupTemplate = popupTemplateUPR;
  layer_barrios.popupTemplate = popupTemplateBarrio;
  layer_departamentos.popupTemplate = popupTemplateDepartamento;
  layer_municipios.popupTemplate = popupTemplateMunicipio;
  layer_veredas.popupTemplate = popupTemplateVereda;

  function cargarContenidoDistrito(feature) {
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes.NOMBRE;
    div.innerHTML +=
      "<div id='btn_guardar_capa_distrital' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaDistrital(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoLocalidad(feature) {
    $('#selectLocalidades').val(feature.graphic.attributes.CODIGO_LOCALIDAD);
    /*var tipo_localidad = document.getElementsByName("radioTipoLocalidad");
    	tipo_localidad[0].checked = false;
    	tipo_localidad[1].checked = false;*/
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes.NOMBRE;
    div.innerHTML +=
      "<div id='btn_guardar_capa_localidad' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaLocalidad(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoUPZ(feature) {
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes.NOMBRE;
    div.innerHTML +=
      "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaUPZ(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoUPR(feature) {
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes.NOMBRE;
    div.innerHTML +=
      "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaUPR(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoBarrio(feature) {
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes['NOMBRE'];
    div.innerHTML +=
      "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaBarrio(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoVereda(feature) {
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes['NOMB_BARR'];
    div.innerHTML +=
      "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaVereda(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoDpto(feature) {
    $('#selectDepartamentoCol').val(
      feature.graphic.attributes.CODIGO_DEPARTAMENTO
    );
    cargarMunicipios();
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes.NOMBRE;
    div.innerHTML +=
      "<div id='btn_guardar_capa_dpto' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaDpto(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  function cargarContenidoMpio(feature) {
    $('#selectMunicipioCun').val(feature.graphic.attributes.CODIGO_MUNICIPIO);
    feat_seleccion = feature.graphic;
    var div = document.createElement('div');

    div.innerHTML =
      "<div style='background-color: white;'><b>NOMBRE: </b>" +
      feature.graphic.attributes.NOMBRE_MUNICIPIO;
    div.innerHTML +=
      "<div id='btn_guardar_capa_mpio' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaMpio(this)'><i class='fas fa-save'></i> Guardar</button></div></div>";

    return div;
  }

  // Create a symbol for rendering the graphic
  var fillSymbol = {
    type: 'simple-fill', // autocasts as new SimpleFillSymbol()
    color: [227, 139, 79, 0.8],
    outline: {
      // autocasts as new SimpleLineSymbol()
      color: [255, 255, 255],
      width: 1,
    },
  };

  // Add the geometry and symbol to a new graphic
  polygon_graphic = new Graphic({
    symbol: fillSymbol,
  });

  $('#selectBarrios').change(function () {
    var codigo = $('#selectBarrios').val();

    view.popup.close();
    view.graphics.removeAll();

    if (val_tipo_localidad == valor_upz) {
      layer_barrios
        .queryFeatures({
          where: "CODIGO_BARRIO = '" + codigo + "'",
          returnGeometry: true,
          outFields: ['*'],
          outSpatialReference: view.spatialReference,
        })
        .then(function (results) {
          feat_seleccion = results.features[0];
          view.graphics.add(getGraphic(results.features[0].geometry));

          zoomToLayer(results);
        });
    } else if (val_tipo_localidad == valor_upr) {
      layer_veredas
        .queryFeatures({
          where: "CODIGO_ID = '" + codigo + "'",
          returnGeometry: true,
          outFields: ['*'],
          outSpatialReference: view.spatialReference,
        })
        .then(function (results) {
          feat_seleccion = results.features[0];
          view.graphics.add(getGraphic(results.features[0].geometry));

          zoomToLayer(results);
        });
    }
  });

  $('#selectMunicipioCun').change(function () {
    var codigo = $('#selectMunicipioCun').val();

    view.popup.close();
    view.graphics.removeAll();

    layer_municipios
      .queryFeatures({
        where: "CODIGO_MUNICIPIO = '" + codigo + "'",
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });
  });

  $('#selectMunicipioCol').change(function () {
    var codigo = $('#selectMunicipioCol').val();
    view.popup.close();
    view.graphics.removeAll();

    layer_municipios
      .queryFeatures({
        where: "CODIGO_MUNICIPIO = '" + codigo + "'",
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });
  });

  $('#selectDepartamentoCol').change(function () {
    var dpto = $('#selectDepartamentoCol').val();

    view.popup.close();
    view.graphics.removeAll();

    layer_departamentos
      .queryFeatures({
        where: "CODIGO_DEPARTAMENTO = '" + dpto + "'",
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });

    layer_municipios
      .queryFeatures({
        where: "CODIGO_MUNICIPIO LIKE '" + dpto + "%'",
        returnGeometry: true,
        outFields: ['*'],
        orderByFields: ['NOMBRE_MUNICIPIO'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        lista_feat_municipios = results.features;

        var select_municipios = $('#selectMunicipioCol');
        select_municipios.empty();
        select_municipios.append(
          "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
        );

        results.features.forEach(function (feature, index) {
          const attributes = feature.attributes;
          select_municipios.append(
            "<option value='" +
              attributes.CODIGO_MUNICIPIO +
              "' class='select-items'>" +
              attributes.NOMBRE_MUNICIPIO.toLocaleUpperCase() +
              '</option>'
          );

          //view.graphics.add(getGraphic(feature.geometry));
        });

        //zoomToLayer(results);
      })
      .catch(function (error) {
        console.error('Error en consulta: ', error);
      });
  });

  function cargarMunicipios() {
    var dpto = $('#selectDepartamentoCol').val();
    layer_municipios
      .queryFeatures({
        where: "CODIGO_MUNICIPIO LIKE '" + dpto + "%'",
        returnGeometry: true,
        outFields: ['*'],
        orderByFields: ['NOMBRE_MUNICIPIO'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        lista_feat_municipios = results.features;

        var select_municipios = $('#selectMunicipioCol');
        select_municipios.empty();
        select_municipios.append(
          "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
        );

        results.features.forEach(function (feature, index) {
          const attributes = feature.attributes;
          select_municipios.append(
            "<option value='" +
              attributes.CODIGO_MUNICIPIO +
              "' class='select-items'>" +
              attributes.NOMBRE_MUNICIPIO.toLocaleUpperCase() +
              '</option>'
          );

          //view.graphics.add(getGraphic(feature.geometry));
        });

        //zoomToLayer(results);
      })
      .catch(function (error) {
        console.error('Error en consulta: ', error);
      });
  }

  $('#selectLocalidades').change(function () {
    document.getElementById('mensaje').style.display = 'none';
    var codigo = $('#selectLocalidades').val();
    val_codigo_localidad = codigo;

    view.popup.close();
    view.graphics.removeAll();

    layer_localidades
      .queryFeatures({
        where: "CODIGO_LOCALIDAD = '" + codigo + "'",
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);

        if (val_tipo_localidad == valor_upz) {
          layer_upz
            .queryFeatures({
              where: "CODIGO_LOCALIDAD = '" + codigo + "'",
              returnGeometry: true,
              outFields: ['*'],
              outSpatialReference: view.spatialReference,
            })
            .then(function (results) {
              var select_UpzUpr = $('#selectUpzUpr');
              select_UpzUpr.empty();
              select_UpzUpr.append(
                "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
              );

              results.features.forEach(function (feature, index) {
                const attributes = feature.attributes;
                select_UpzUpr.append(
                  "<option value='" +
                    attributes.CODIGO_UPZ +
                    "' class='select-items'>" +
                    attributes.NOMBRE.toLocaleUpperCase() +
                    '</option>'
                );
              });
            });
        } else {
          if (val_tipo_localidad == valor_upr) {
            layer_upr
              .queryFeatures({
                geometry: results.features[0].geometry,
                returnGeometry: true,
                outFields: ['*'],
                outSpatialReference: view.spatialReference,
              })
              .then(function (results) {
                var select_UpzUpr = $('#selectUpzUpr');
                select_UpzUpr.empty();
                select_UpzUpr.append(
                  "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
                );

                results.features.forEach(function (feature, index) {
                  const attributes = feature.attributes;
                  select_UpzUpr.append(
                    "<option value='" +
                      attributes.CODIGO_UPR +
                      "' class='select-items'>" +
                      attributes.NOMBRE.toLocaleUpperCase() +
                      '</option>'
                  );
                });
              });
            //listarVeredas();
          }
        }

        layer_barrios.queryFeatures({
          geometry: results.features[0].geometry,
          returnGeometry: true,
          outFields: ["*"],
          outSpatialReference: view.spatialReference
        }).then(function(results) {
          var select_UpzUpr = $("#selectBarrios");
          select_UpzUpr.empty();
          select_UpzUpr.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

          results.features.forEach(function(feature, index) {
            const attributes = feature.attributes;
            select_UpzUpr.append("<option value='" + attributes.OBJECTID + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
          });
        });
      });
  });

  $('#selectUpzUpr').change(function () {
    var codigo = $('#selectUpzUpr').val();

    view.popup.close();
    view.graphics.removeAll();

    if (val_tipo_localidad == valor_upz) {
      layer_upz
        .queryFeatures({
          where: "CODIGO_UPZ = '" + codigo + "'",
          returnGeometry: true,
          outFields: ['*'],
          outSpatialReference: view.spatialReference,
        })
        .then(function (results) {
          feat_seleccion = results.features[0];
          view.graphics.add(getGraphic(results.features[0].geometry));

          zoomToLayer(results);
        });
      // cargar barrios:
      layer_barrios
        .queryFeatures({
          where: 'CODIGO_UPZ = ' + Number(codigo),
          //geometry: results.features[0].geometry,
          returnGeometry: false,
          outFields: ['*'],
          outSpatialReference: view.spatialReference,
        })
        .then(function (results) {
          var select_UpzUpr = $('#selectBarrios');
          select_UpzUpr.empty();
          select_UpzUpr.append(
            "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
          );

          results.features.forEach(function (feature, index) {
            const attributes = feature.attributes;
            select_UpzUpr.append(
              "<option value='" +
                (attributes['CODIGO_BARRIO'] || attributes['CODIGO_BARRIO']) +
                "' class='select-items'>" +
                (
                  attributes['NOMBRE'] || attributes['NOMBRE']
                ).toLocaleUpperCase() +
                '</option>'
            );
          });
        });
    } else {
      if (val_tipo_localidad == valor_upr) {
        layer_upr
          .queryFeatures({
            where: "CODIGO_UPR = '" + codigo + "'",
            returnGeometry: true,
            outFields: ['*'],
            outSpatialReference: view.spatialReference,
          })
          .then(function (results) {
            feat_seleccion = results.features[0];
            view.graphics.add(getGraphic(results.features[0].geometry));

            zoomToLayer(results);
          });
      } else {
        layer_veredas
          .queryFeatures({
            where: "CODIGO_ID = '" + codigo + "'",
            returnGeometry: true,
            outFields: ['*'],
            outSpatialReference: view.spatialReference,
          })
          .then(function (results) {
            feat_seleccion = results.features[0];
            view.graphics.add(getGraphic(results.features[0].geometry));

            zoomToLayer(results);
          });
      }
    }
  });

  window.alcaldiaLocal =
    top.proyecInversion.stringClasificacion.toLowerCase() == 'al';

  view.when(layer_localidades).then(function () {
    layer_localidades
      .queryFeatures({
        where: alcaldiaLocal
          ? "CODIGO_ID = " +
            Number(top.proyecInversion.codigoEntidad)
          : '1=1',
        returnGeometry: true,
        outFields: ['*'],
        orderByFields: ['NOMBRE'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        lista_feat_localidades = results.features;

        var select_localidades = $('#selectLocalidades');
        select_localidades.empty();
        select_localidades.append(
          "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
        );

        results.features.forEach(function (feature, index) {
          const attributes = feature.attributes;
          select_localidades.append(
            "<option value='" +
              attributes.CODIGO_LOCALIDAD +
              "' class='select-items'>" +
              attributes.NOMBRE.toLocaleUpperCase() +
              '</option>'
          );
        });
      })
      .catch(function (error) {
        console.error('Error en consulta: ', error);
      });

    layer_departamentos
      .queryFeatures({
        where: "CODIGO_DEPARTAMENTO <> '25'",
        returnGeometry: true,
        outFields: ['*'],
        orderByFields: ['NOMBRE'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        lista_feat_departamentos = results.features;

        var select_dptos = $('#selectDepartamentoCol');
        select_dptos.empty();
        select_dptos.append(
          "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
        );

        results.features.forEach(function (feature, index) {
          const attributes = feature.attributes;
          select_dptos.append(
            "<option value='" +
              attributes.CODIGO_DEPARTAMENTO +
              "' class='select-items'>" +
              attributes.NOMBRE.toLocaleUpperCase() +
              '</option>'
          );
        });
      })
      .catch(function (error) {
        console.error('Error en consulta: ', error);
      });
  });
});

function cargarContenidoLimite(feature) {
  var div = document.createElement('div');

  div.innerHTML =
    "<div style='background-color: white;'><b>NOMBRE: </b>" +
    feature.graphic.attributes.NOMBRE;
  div.innerHTML +=
    "<div id='btn_guardar_capa_mpio' style='text-align: right;background-color: white; padding: 5px;'></div></div>";

  return div;
}

function listarVeredas() {
  var tipo_localidad = document.getElementsByName('radioTipoLocalidad');

  for (var i = 0, length = tipo_localidad.length; i < length; i++) {
    if (tipo_localidad[i].checked) {
      val_tipo_localidad = tipo_localidad[i].value;
      break;
    }
  }
  var codigo = $('#selectLocalidades').val();
  if (codigo && val_tipo_localidad == 'VER') {
    if (codigo.length == 1) {
      codigo = '0' + codigo;
    }
    
    layer_veredas
      .queryFeatures({
        where: "COD_LOC = '" + codigo + "'",
        //geometry: results.features[0].geometry,
        returnGeometry: false,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        var select_UpzUpr = $('#selectUpzUpr');
        select_UpzUpr.empty();
        select_UpzUpr.append(
          "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
        );

        results.features.forEach(function (feature, index) {
          const attributes = feature.attributes;
          select_UpzUpr.append(
            "<option value='" +
              attributes['CODIGO_ID'] +
              "' class='select-items'>" +
              attributes['NOMB_BARR'].toLocaleUpperCase() +
              '</option>'
          );
        });
      });
  }
}

/*********************************************
 * Guarda la capa distrital como ubicación
 *********************************************/
function guardarCapaDistrital(button) {
  button.disabled = true;
  var existe = false;
  var form_data = tabla_resumen.rows().data();

  var f = form_data;
  for (var i = 0; f.length > i; i++) {
    var n = f[i].length;
    for (var j = 0; n > j; j++) {
      if (f[i][j] == 'Distrital') {
        existe = true;
        break;
      }
    }
  }

  if (existe) {
    document.getElementById('mensaje').innerHTML =
      '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Ubicación ya registrada dentro del proyecto de inversión.';
    document.getElementById('mensaje').style.display = 'block';
  } else {
    var d = new Date();

    var data = {
      NIVEL_GEOGRAFICO: 0,
      NOMBRE: feat_seleccion.attributes.NOMBRE,
      FECHA: d.getTime(),
      ID_GEO_LIMIT: 0,
      COD_LIMIT: feat_seleccion.attributes.CODIGO_ID,
      COD_DISTRITO: feat_seleccion.attributes.CODIGO_ID,
    };

    guardarUbicacion(data);

    $('#modalVisor').modal('hide');
  }
}

/**************************************************
 * Guarda el límite de la ubicación de la inversión
 **************************************************/
function guardarUbicacion(att) {
  require(['esri/Graphic', 'esri/widgets/Feature'], function (
    Graphic,
    Feature
  ) {
    var feat_ubicacion = new Graphic({
      geometry: feat_seleccion.geometry,
    });

    feat_ubicacion.attributes = att;

    var edits = {
      addFeatures: [feat_ubicacion],
    };

    layer_limites
      .applyEdits(edits)
      .then(function (editsResult) {
        var oid;

        if (editsResult.addFeatureResults.length > 0) {
          oid = editsResult.addFeatureResults[0].objectId;
        }

        var d = new Date();

        var data = {
          ID_GEO_LIMIT_TX: 0,
          ID_PROY_INVERSION: id_proyecto,
          FECHA: d.getTime(),
          ID_GEO_LIMIT: oid,
        };

        var feature = new Feature();
        feature.attributes = data;

        edits = {
          addFeatures: [feature],
        };

        layer_limites_proyectos
          .applyEdits(edits)
          .then(function (editsResult) {
            var oid_pr;

            if (editsResult.addFeatureResults.length > 0) {
              oid_pr = editsResult.addFeatureResults[0].objectId;
            }

            cargarTabla();
          })
          .catch(function (error) {
            console.log('===============================================');
            console.error(
              '[ applyEdits ] FAILURE: ',
              error.code,
              error.name,
              error.message
            );
            console.log('error = ', error);
          });
      })
      .catch(function (error) {
        console.log('===============================================');
        console.error(
          '[ applyEdits ] FAILURE: ',
          error.code,
          error.name,
          error.message
        );
        console.log('error = ', error);
      });
  });
}

/*********************************************
 * Guarda la capa localidad como ubicación
 *********************************************/
function guardarCapaLocalidad(button) {
  button.disabled = true;
  var existe = false;
  var form_data = tabla_resumen.rows().data();

  var f = form_data;
  for (var i = 0; f.length > i; i++) {
    var n = f[i].length;
    for (var j = 0; n > j; j++) {
      if (f[i][j] == feat_seleccion.attributes.NOMBRE) {
        existe = true;
        break;
      }
    }
  }

  if (existe) {
    document.getElementById('mensaje').innerHTML =
      '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Ubicación ya registrada dentro del proyecto de inversión.';
    document.getElementById('mensaje').style.display = 'block';
  } else {
    var d = new Date();

    var data = {
      NIVEL_GEOGRAFICO: 1,
      NOMBRE: feat_seleccion.attributes.NOMBRE,
      FECHA: d.getTime(),
      ID_GEO_LIMIT: 0,
      COD_LIMIT: feat_seleccion.attributes.CODIGO_LOCALIDAD,
      COD_LOCALIDAD: feat_seleccion.attributes.CODIGO_LOCALIDAD,
    };

    guardarUbicacion(data);
  }
}

/*********************************************
 * Guarda la capa upz como ubicación
 *********************************************/
function guardarCapaUPZ(button) {
  button.disabled = true;
  agregarRegistroUbicacion(
    valor_localidad,
    'UPZ',
    feat_seleccion.attributes.CODIGO_UPZ,
    'COD_UPZ',
    {
      COD_LOCALIDAD: $('#selectLocalidades').val(),
    }
  );
}

/*********************************************
 * Guarda la capa upr como ubicación
 *********************************************/
function guardarCapaUPR(button) {
  button.disabled = true;
  agregarRegistroUbicacion(
    valor_localidad,
    'UPR',
    feat_seleccion.attributes.CODIGO_UPR,
    'COD_UPR',
    {
      COD_LOCALIDAD: $('#selectLocalidades').val(),
    }
  );
}

/*********************************************
 * Guarda la capa barrio como ubicación
 *********************************************/
function guardarCapaBarrio(button) {
  button.disabled = true;
  agregarRegistroUbicacion(
    valor_localidad,
    'BARRIO',
    feat_seleccion.attributes['CODIGO_BARRIO'],
    'COD_BARRIO',
    {
      COD_LOCALIDAD: $('#selectLocalidades').val(),
      COD_UPZ: $('#selectUpzUpr').val(),
    }
  );
}

/*********************************************
 * Guarda la capa vereda como ubicación
 *********************************************/
function guardarCapaVereda(button) {
  button.disabled = true;
  agregarRegistroUbicacion(
    valor_localidad,
    'VEREDA',
    feat_seleccion.attributes['CODIGO_ID'],
    'COD_BARRIO',
    'COD_UPR',
    {
      COD_LOCALIDAD: $('#selectLocalidades').val(),
    }
  );
}

/*********************************************
 * Guarda la capa departamento como ubicación
 *********************************************/
function guardarCapaDpto(button) {
  button.disabled = true;
  agregarRegistroUbicacion(
    val_nivel_dpto_mpio,
    '',
    feat_seleccion.attributes.CODIGO_DEPARTAMENTO,
    'COD_DEPARTAMENTO'
  );
}

/*********************************************
 * Guarda la capa municipio como ubicación
 *********************************************/
function guardarCapaMpio(button) {
  button.disabled = true;
  agregarRegistroUbicacion(
    val_nivel_dpto_mpio,
    valor_municipio,
    feat_seleccion.attributes.CODIGO_MUNICIPIO,
    'COD_MUNICIPIO'
  );
}

/*****************************************************
 * Agrega registro a la tabla de ubicación geográfica
 *****************************************************/
function agregarRegistroUbicacion(
  nivel_geo,
  localizacion,
  valor_id,
  campo,
  otros_campos
) {
  var existen = 0;
  var form_data = tabla_resumen.rows().data();
  var nombre_capa = '';

  if (localizacion == valor_municipio) {
    var dep;
    if (document.getElementById('radioComponenteGeografico2').checked) {
      dep = 'CUNDINAMARCA';
    } else {
      dep = $('#selectDepartamentoCol option:selected').text();
    }
    nombre_capa = dep + ', ' + feat_seleccion.attributes.NOMBRE_MUNICIPIO;
  } else if (localizacion == valor_upz) {
    nombre_capa =
      $(
        '#selectLocalidades > option[value=' +
        otros_campos.COD_LOCALIDAD +
          ']'
      ).text() +
      ', ' +
      feat_seleccion.attributes.NOMBRE;
  } else if (localizacion == valor_upr) {
    nombre_capa =
      $(
        '#selectLocalidades > option[value=' +
        otros_campos.COD_LOCALIDAD +
          ']'
      ).text() +
      ', ' +
      feat_seleccion.attributes.NOMBRE;
  } else if (localizacion == 'BARRIO') {
    nombre_capa =
      $(
        '#selectLocalidades > option[value=' +
        otros_campos.COD_LOCALIDAD +
          ']'
      ).text() +
      ', ' +
      $(
        '#selectUpzUpr > option[value=' +
          Number(feat_seleccion.attributes['CODIGO_UPZ']) +
          ']'
      ).text() +
      ', ' +
      feat_seleccion.attributes['NOMBRE'];
  } else if (localizacion == 'VEREDA') {
    nombre_capa =
      $(
        '#selectLocalidades > option[value=' +
          Number(feat_seleccion.attributes['COD_LOC']) +
          ']'
      ).text() +
      ', ' +
      feat_seleccion.attributes['NOMB_BARR'];
  } else {
    nombre_capa = feat_seleccion.attributes.NOMBRE;
  }

  var f = form_data;
  for (var i = 0; f.length > i; i++) {
    var n = f[i].length;
    for (var j = 0; n > j; j++) {
      /*if(f[i][j] == nivel_geo){
          existen += 1;
        }*/

      if (f[i][j] == nombre_capa) {
        existen += 1;
      }
    }
  }

  if (existen >= 1) {
    document.getElementById('mensaje').innerHTML =
      '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Ubicación ya registrada dentro del proyecto de inversión.';
    document.getElementById('mensaje').style.display = 'block';
  } else {
    var d = new Date();

    var data = {
      NIVEL_GEOGRAFICO: nivel_geo,
      NOMBRE: nombre_capa,
      FECHA: d.getTime(),
      ID_GEO_LIMIT: 0,
      COD_LIMIT: valor_id,
    };
    if (campo) {
      data[campo] = valor_id;
    }
    if (otros_campos) {
      var keys = Object.keys(otros_campos);
      for (var i = 0; i < keys.length; i++) {
        data[keys[i]] = otros_campos[keys[i]];
      }
    }

    guardarUbicacion(data);
  }
}

/*********************************************
 * Realiza la selección de la capa distrital
 *********************************************/
function seleccionDistrital() {
  document.getElementById('mensaje').style.display = 'none';
  map.layers.removeAll();
  map.layers.add(layer_limites_distritales);

  view.graphics.removeAll();

  document.getElementById('card_colombia').style.display = 'none';
  document.getElementById('card_cundinamarca').style.display = 'none';
  document.getElementById('card_localidades').style.display = 'none';

  layer_limites_distritales
    .queryFeatures({
      where: '1=1',
      returnGeometry: true,
      outFields: ['*'],
      outSpatialReference: view.spatialReference,
    })
    .then(function (featureSet) {
      feat_seleccion = featureSet.features[0];

      view.popup.close();
      view.graphics.removeAll();

      view.graphics.add(getGraphic(featureSet.features[0].geometry));

      view
        .goTo(featureSet.features[0].geometry)
        .then(function () {
          view.popup.open({
            features: [featureSet.features[0]],
            location: featureSet.features[0].geometry.centroid,
          });
        })
        .catch(function (error) {
          if (error.name != 'AbortError') {
            console.error(error);
          }
        });
    })
    .catch(function (error) {
      console.error('Error en consulta: ', error);
    });
}

/***********************************************
 * Realiza la selección de la capa localidades
 ***********************************************/
function seleccionLocalidades() {
  document.getElementById('mensaje').style.display = 'none';
  document.getElementById('selectLocalidades').selectedIndex = 0;
  document.getElementById('selectUpzUpr').selectedIndex = 0;
  document.getElementById('selectBarrios').selectedIndex = 0;
  $('#selectUpzUpr > option[value!=0]').remove();
  $('#selectBarrios > option[value!=0]').remove();

  map.layers.removeAll();
  map.layers.add(layer_localidades);

  view.popup.close();
  view.graphics.removeAll();

  document.getElementById('card_colombia').style.display = 'none';
  document.getElementById('card_cundinamarca').style.display = 'none';
  document.getElementById('card_localidades').style.display = 'block';

  var graphics_localidades = [];

  // Create a query off of the feature layer
  const query = layer_localidades.createQuery();

  // Set the query's objectId
  if (top.proyecInversion.stringClasificacion.toLowerCase() == 'al') {
    query.where =
      "CODIGO_LOCALIDAD = '" + Number(top.proyecInversion.codigoEntidad) + "'";
  } else {
    query.where = '1=1';
  }
  // Make sure to return the geometry to zoom to
  query.returnGeometry = true;
  query.outSpatialReference = view.spatialReference;
  // Call queryFeatures on the feature layer and zoom to the resulting features
  layer_localidades.queryFeatures(query).then(function (results) {
    results.features.forEach(function (result, index) {
      view.graphics.add(getGraphic(result.geometry));
    });

    view.goTo(results.features).catch(function (error) {
      if (error.name != 'AbortError') {
        console.error(error);
      }
    });
  });
}

/*******************************************************
 * Realiza la selección de la capa regional cundinamarca
 *******************************************************/
function seleccionRegionalCundinamarca() {
  document.getElementById('mensaje').style.display = 'none';
  document.getElementById('selectMunicipioCun').selectedIndex = 0;

  map.layers.removeAll();
  //map.layers.add(layer_municipios);

  val_nivel_dpto_mpio = valor_reg_cundinamarca;

  view.popup.close();
  view.graphics.removeAll();

  document.getElementById('txtRegional').value = 'CUNDINAMARCA';

  // Create a query off of the feature layer
  const query = layer_departamentos.createQuery();

  // Set the query's objectId
  query.where = "CODIGO_DEPARTAMENTO = '25'";
  // Make sure to return the geometry to zoom to
  query.returnGeometry = true;
  query.outSpatialReference = view.spatialReference;
  // Call queryFeatures on the feature layer and zoom to the resulting features
  layer_departamentos.queryFeatures(query).then(function (results) {
    results.features.forEach(function (result, index) {
      feat_seleccion = result;
      //view.graphics.add(getGraphic(result.geometry));
    });

    zoomToLayer(results);
  });

  layer_municipios
    .queryFeatures({
      where: "CODIGO_MUNICIPIO like '25%'",
      returnGeometry: true,
      outFields: ['*'],
      orderByFields: ['NOMBRE_MUNICIPIO'],
    })
    .then(function (results) {
      lista_feat_municipios = results.features;

      var select_municipios = $('#selectMunicipioCun');
      select_municipios.empty();
      select_municipios.append(
        "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
      );

      var gs = [];
      results.features.forEach(function (feature, index) {
        //feat_seleccion = feature;
        const attributes = feature.attributes;
        var g = getGraphic(feature.geometry, attributes);
        gs.push(g);
        view.graphics.add(g);

        select_municipios.append(
          "<option value='" +
            attributes.CODIGO_MUNICIPIO +
            "' class='select-items'>" +
            attributes.NOMBRE_MUNICIPIO.toLocaleUpperCase() +
            '</option>'
        );
      });
      map.layers.add(
        new FLayer({
          source: gs,
          popupTemplate: popupTemplateMunicipio,
          visible: true,
        })
      );

      document.getElementById('card_localidades').style.display = 'none';
      document.getElementById('card_colombia').style.display = 'none';
      document.getElementById('card_cundinamarca').style.display = 'block';

      //zoomToLayer(results);
    })
    .catch(function (error) {
      console.error('Error en consulta: ', error);
    });
}

/*******************************************************
 * Realiza la selección de la capa regional colombia
 *******************************************************/
function seleccionRegionalColombia() {
  document.getElementById('mensaje').style.display = 'none';
  document.getElementById('selectDepartamentoCol').selectedIndex = 0;
  document.getElementById('selectMunicipioCol').selectedIndex = 0;
  $('#selectMunicipioCol > option[value!=0]').remove();

  map.layers.removeAll();
  //map.layers.add(layer_departamentos);

  val_nivel_dpto_mpio = valor_reg_colombia;

  view.popup.close();
  view.graphics.removeAll();

  // Create a query off of the feature layer
  const query = layer_departamentos.createQuery();

  // Set the query's objectId
  query.where = "CODIGO_DEPARTAMENTO <> '25'";
  // Make sure to return the geometry to zoom to
  query.returnGeometry = true;
  query.outSpatialReference = view.spatialReference;
  // Call queryFeatures on the feature layer and zoom to the resulting features
  layer_departamentos.queryFeatures(query).then(function (results) {
    var gs = [];
    results.features.forEach(function (result, index) {
      const attributes = result.attributes;
      var g = getGraphic(result.geometry, attributes);
      gs.push(g);
      view.graphics.add(g);
    });
    map.layers.add(
      new FLayer({
        source: gs,
        popupTemplate: popupTemplateDepartamento,
        visible: true,
      })
    );

    view.goTo(results.features).catch(function (error) {
      if (error.name != 'AbortError') {
        console.error(error);
      }
    });

    document.getElementById('card_localidades').style.display = 'none';
    document.getElementById('card_cundinamarca').style.display = 'none';
    document.getElementById('card_colombia').style.display = 'block';
  });
}

/**
 * Carga las UPZ al seleccionar la opción
 */
function seleccionUPZ() {
  var codigo = parseInt($('#selectLocalidades').val());

  var tipo_localidad = document.getElementsByName('radioTipoLocalidad');

  for (var i = 0, length = tipo_localidad.length; i < length; i++) {
    if (tipo_localidad[i].checked) {
      val_tipo_localidad = tipo_localidad[i].value;
      break;
    }
  }

  if (codigo == null) {
    document.getElementById('mensaje').innerHTML =
      '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Debe seleccionar localidad previamente.';
    document.getElementById('mensaje').style.display = 'block';
  } else {
    layer_upz
      .queryFeatures({
        where: "CODIGO_LOCALIDAD = '" + codigo + "'",
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        var select_UpzUpr = $('#selectUpzUpr');
        select_UpzUpr.empty();
        select_UpzUpr.append(
          "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
        );

        results.features.forEach(function (feature, index) {
          const attributes = feature.attributes;
          select_UpzUpr.append(
            "<option value='" +
              attributes.CODIGO_UPZ +
              "' class='select-items'>" +
              attributes.NOMBRE.toLocaleUpperCase() +
              '</option>'
          );
        });
      });

    document.getElementById('mensaje').style.display = 'none';
  }
}

/**
 * Carga las UPR al seleccionar la opción
 */
function seleccionUPR() {
  var codigo = $('#selectLocalidades').val();
  var tipo_localidad = document.getElementsByName('radioTipoLocalidad');

  for (var i = 0, length = tipo_localidad.length; i < length; i++) {
    if (tipo_localidad[i].checked) {
      val_tipo_localidad = tipo_localidad[i].value;
      break;
    }
  }

  if (codigo == null) {
    document.getElementById('mensaje').innerHTML =
      '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Debe seleccionar localidad previamente.';
    document.getElementById('mensaje').style.display = 'block';
  } else {
    layer_localidades
      .queryFeatures({
        where: "CODIGO_LOCALIDAD = '" + codigo + "'",
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        layer_upr
          .queryFeatures({
            geometry: results.features[0].geometry,
            returnGeometry: true,
            outFields: ['*'],
            outSpatialReference: view.spatialReference,
          })
          .then(function (results) {
            var select_UpzUpr = $('#selectUpzUpr');
            select_UpzUpr.empty();
            select_UpzUpr.append(
              "<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>"
            );

            results.features.forEach(function (feature, index) {
              const attributes = feature.attributes;
              select_UpzUpr.append(
                "<option value='" +
                  attributes.CODIGO_UPR +
                  "' class='select-items'>" +
                  attributes.NOMBRE.toLocaleUpperCase() +
                  '</option>'
              );
            });
          });
      });
    listarVeredas();
    document.getElementById('mensaje').style.display = 'none';
  }
}

/**
 * Abre el visor para mostrar la ubicación de la inversión
 */
function abrirVisor(data) {
  view.popup.close();
  view.graphics.removeAll();

  var select_dptos = $('#selectDepartamentoCol');
  /*select_dptos.empty();
    select_dptos.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");*/
  select_dptos[0].selectedIndex = 0;

  var select_mpios = $('#selectMunicipioCol');
  /*select_mpios.empty();
    select_mpios.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");*/
  select_mpios[0].selectedIndex = 0;

  document.getElementById('mensaje').innerHTML = '';
  document.getElementById('mensaje').style.display = 'none';

  document.getElementById('card_localidades').style.display = 'none';
  document.getElementById('card_cundinamarca').style.display = 'none';
  document.getElementById('card_colombia').style.display = 'none';

  var consulta = data != null;
  document.getElementById('radioComponenteGeografico0').disabled =
    consulta || alcaldiaLocal;
  document.getElementById('radioComponenteGeografico1').disabled = consulta;
  document.getElementById('radioComponenteGeografico2').disabled =
    consulta || alcaldiaLocal;
  document.getElementById('radioComponenteGeografico3').disabled =
    consulta || alcaldiaLocal;

  $('#modalVisor').modal('show');

  if (consulta) {
    map.layers.removeAll();
    var radio = document.getElementById(
      'radioComponenteGeografico' + data[2].attributes.NIVEL_GEOGRAFICO
    );
    radio.checked = true;
    //radio.click();
    view.graphics.add(getGraphic(data[2].geometry));

    layer_limites
      .queryFeatures({
        where: 'OBJECTID = ' + data[2].attributes.OBJECTID,
        returnGeometry: true,
        outFields: ['*'],
        outSpatialReference: view.spatialReference,
      })
      .then(function (results) {
        feat_seleccion = results.features[0];
        //view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });
    /*view.goTo({geometry: data[2].geometry, zoom:10})
        .then(function() {
        })
        .catch(function (error) {
          if (error.name != "AbortError") {
            console.error(error);
          }
        });*/
  } else {
    document.getElementById('radioComponenteGeografico1').checked = true;
    seleccionLocalidades();
  }
}

/**
 * Acerca a la capa solicitada
 * @param {*} results
 */
function zoomToLayer(results) {
  view
    .goTo(results.features)
    .then(function () {
      view.popup.open({
        features: [feat_seleccion],
        location: feat_seleccion.geometry.centroid,
      });
    })
    .catch(function (error) {
      if (error.name != 'AbortError') {
        console.error(error);
      }
    });
}

/**
 * Dibuja el gráfico a visualizar
 * @param {*} geom
 */
function getGraphic(geom, attrs) {
  var polygon;

  require(['esri/Graphic'], function (Graphic) {
    // Create a symbol for rendering the graphic
    var fillSymbol = {
      type: 'simple-fill', // autocasts as new SimpleFillSymbol()
      color: [227, 139, 79, 0.6],
      outline: {
        // autocasts as new SimpleLineSymbol()
        color: [255, 255, 255],
        width: 1,
      },
    };

    // Add the geometry and symbol to a new graphic
    polygon = new Graphic({
      geometry: geom,
      symbol: fillSymbol,
    });
    if (attrs) {
      polygon.attributes = attrs;
    }
  });

  return polygon;
}

/**
 * Muestra mensaje de confirmación a la eliminación
 * de una ubicación de inversión
 */
function confirma_eliminacion() {
  $('#modalConfirmarEliminar').modal('show');
}

/**
 * Carga la tabla de resultados
 */
function cargarTabla() {
  tabla_resumen.clear();

  layer_limites_proyectos
    .queryFeatures({
      where: 'ID_PROY_INVERSION =' + id_proyecto,
      outFields: ['*'],
    })
    .then(function (results) {
      var oids = '(';

      results.features.forEach(function (result, index) {
        const attributes = result.attributes;
        oids += attributes.ID_GEO_LIMIT + ',';
      });

      oids += '-1)';

      layer_limites
        .queryFeatures({
          where: 'OBJECTID in ' + oids,
          outFields: ['*'],
          returnGeometry: true,
          outSpatialReference: view.spatialReference,
        })
        .then(function (results) {
          results.features.forEach(function (result, index) {
            const attributes = result.attributes;
            const val_nivel_geo = result.layer.fields
              .filter((f) => f.alias == 'Nivel Geográfico')[0]
              .domain.codedValues.filter(
                (d) => d.code == attributes.NIVEL_GEOGRAFICO
              )[0].name;

            tabla_resumen.row
              .add([val_nivel_geo, attributes.NOMBRE, result])
              .draw()
              .node();
          });

          $('#dataTable tbody').on('click', 'button', function (e) {
            //What is to be done to get the id and button type
            var tr = $(this).closest('tr');
            var data = $('#dataTable').DataTable().row(tr).data();

            if (e.currentTarget.id == 'btnConsultar') {
              abrirVisor(data);
            } else {
              top.Swal.fire({
                title: '¡Advertencia!',
                text: '¿Está seguro de eliminar este registro?',
                showCancelButton: true,
                confirmButtonColor: '#3085d6',
                cancelButtonColor: '#d33',
                confirmButtonText: 'Aceptar',
                cancelButtonText: 'Cancelar',
              }).then((result) => {
                if (result.value) {
                  feature_delete = data[2];
                  // AJAX.
                  $.ajax({
                    type: 'GET',
                    url:
                      '/Segplan/tieneUbicacionesAsociadasACodLimit/' +
                      feature_delete.attributes.OBJECTID,
                    beforeSend: function () {
                      top.Swal.fire({
                        title: 'Cargando...',
                        position: 'top',
                        allowOutsideClick: () => !top.Swal.isLoading(),
                        onBeforeOpen: () => {
                          top.Swal.showLoading();
                        },
                      });
                    },
                    success: function (data) {
                      top.Swal.close();
                      if (data.msgRespuesta) {
                        top.Swal.close();
                        top.Swal.fire({
                          title: '¡Información!',
                          text: data.msgRespuesta,
                          confirmButtonText: 'Aceptar',
                          allowOutsideClick: () => false,
                        });
                      } else {
                        eliminar_ubicacion();
                      }
                    },
                    error: function () {
                      top.Swal.close();
                    },
                  });
                }
              });
              //confirma_eliminacion();
            }
          });
        })
        .catch(function (error) {
          console.error('Error en consulta: ', error);
        });
    })
    .catch(function (error) {
      console.error('Error en consulta: ', error);
    });

  tabla_resumen.draw();

  $('#modalVisor').modal('hide');
}

/**
 * Elimina la ubicación de la inversión
 */
function eliminar_ubicacion() {
  const deleteFeatures = [{ objectId: feature_delete.attributes.OBJECTID }];

  layer_limites
    .applyEdits({
      deleteFeatures: deleteFeatures,
    })
    .then(function (editsResult) {
      var oid;

      if (editsResult.deleteFeatureResults.length > 0) {
        oid = editsResult.deleteFeatureResults[0].objectId;
      }

      cargarTabla();
      $('#modalConfirmarEliminar').modal('hide');
    });
}

/**
 * Inicia el formulario
 */
$(document).ready(function () {
  require([
    'esri/layers/FeatureLayer',
    'esri/config',
  ], function (FeatureLayer, esriConfig) {
    //id_proyecto = 999;
    var parameters = location.search.substring(1).split('&');
    var temp = parameters[0].split('=');
    id_proyecto = unescape(temp[1]);

    document.getElementById('mensaje').style.display = 'none';
    document.getElementById('card_localidades').style.display = 'none';
    document.getElementById('card_cundinamarca').style.display = 'none';
    document.getElementById('card_colombia').style.display = 'none';

    /*$('#selectLocalidades').change(function () {
        var resultId = $('#selectLocalidades').val();

        const result = resultId && lista_feat_localidades && lista_feat_localidades[parseInt(resultId, 10)];

        if (result) {
          view.goTo(result.geometry.extent.expand(2))
          .then(function() {
            //clearGraphics();
            //graphicsLayer.add(getGraficoPoligono(result));
          })
          .catch(function(error) {
            if (error.name != "AbortError") {
              console.error(error);
            }
          });
        }
      });*/


    // Evento change para los botones de radio del tipo de localidad
    $('input[name="radioTipoLocalidad"]').change(function () {
      var tipo_localidad = $(this).val();

      // Deshabilita y vacía la lista de barrios si se selecciona "Vereda" o "UPR"
      if (tipo_localidad === 'VER' || tipo_localidad === 'UPR') {
          $('#selectBarrios').prop('disabled', true).empty();
          $('#selectBarrios').append("<option value='0' disabled selected hidden>Seleccione..</option>");
      } 
      // Habilita la lista de barrios para otras selecciones
      else {
          $('#selectBarrios').prop('disabled', false);
      }
  });


    if (top.tipoDeAccion == 'consul') {
      document.getElementById('btnAgregarUbicacion').disabled = true;
      document.getElementById('btnVolver').style.display = '';
    } else {
      document.getElementById('cancelar').style.display = '';
      document.getElementById('boton-modal').style.display = '';
      if (top.actualizacion10BP) {
        document.getElementById('guardarEnviar').style.display = '';
      }
    }

    tabla_resumen = $('#dataTable').DataTable({
      /*searching: false,
        "pageLength": 5,
        "lengthChange": false,
        "language": {
          //"sSearch": "Buscar",
          "info": "Mostrando _START_ a _END_ de _TOTAL_ registros",
          "sLengthMenu": "Mostrar _MENU_ registros",
          "infoEmpty": "No hay registros",
          "zeroRecords": "No hay registros",
          "oPaginate": {
            "sFirst": "Primera página", // This is the link to the first page
            "sPrevious": "Anterior", // This is the link to the previous page
            "sNext": "Siguiente", // This is the link to the next page
            "sLast": "Anterior" // This is the link to the last page
          }
        },
        //data: dataSet,
        columns: [
          { title: "Nivel Geográfico" },
          { title: "Nombre" },
          { title: "Acciones" }
        ],
        "columnDefs": [ {
          "targets": -1,
          "data": null,
          "defaultContent": "<button type='button' class='btnAction' id='btnConsultar'><img style='width: 20px; height:20px' class='ver-editar-etario-aux' src='../css/img/icono-lupa.png' class='editar'></button>   <button type='button' class='btnAction' id='btnEliminar'><img style='width: 20px; height:20px' class='ver-eliminar-etario-aux' src='../css/img/icono-eliminar.png' class='eliminar-pp'></button>"
        } ]*/
      language: {
        info: '<div class="formato">_END_ de _TOTAL_ registros</div>',
        infoEmpty: '<div class="formato">0 de 0.</div>',
        infoFiltered: '(filtrados de un total de _MAX_ registros)',
        zeroRecords: 'No hay información para mostrar',
        responsive: true,
        paginate: {
          first:
            '<img src="../css/img/icono-flecha-doble-izquierda.png" class="flecha-paginador">',
          last: '<img src="../css/img/icono-flecha-doble-derecha.png" class="flecha-paginador">',
          next: '<img src="../css/img/icono-flecha-derecha.png" class="flecha-paginador">',
          previous:
            '<img src="../css/img/icono-flecha-izquierda.png" class="flecha-paginador">',
        },
        lengthMenu: '_MENU_',
        columnDefs: [
          {
            targets: -1,
            data: null,
            defaultContent: '<button class"btn btn-primary">editar<button>',
          },
        ],
      },
      /*initComplete: function (settings, json) {
								if (tipoDeAccion === "consul") {
									$('.btn-aux-disabled-consulta-tabla-etarios').attr('disabled', true);
									$btnAgregarGrupoEtario.attr('disabled', true);
								}

							},
							drawCallback: function (settings) {
								let api = this.api();
								let data = api.rows({ page: 'current' }).data();
								let suma = 0;
								for (let i = 0; i < data.length; i++) {
									const element = data[i];
									suma += parseInt(element[1]);
								}

								$("#totalGruposEtarios").html(suma.toString());
								// $("#campoTotalSumaEtarios").val(suma.toString())
							},*/
      lengthMenu: [
        [5, 10, 25, 50, -1],
        [5, 10, 25, 50, 'Todos'],
      ],
      pageLength: 5,
      pagingType: 'full_numbers',
      dom:
        "<'row'<'col-sm-5 col-md-7'>>" +
        "<'row'<'col-sm-8 col-md-7'tr>>" +
        "<'row'<'col-sm-8 col-md-6'><'col-sm-2 col-md-1'l><'col-sm-1 col-md-2'i><'col-sm-1 col-md-3'p>>",
      columnDefs: [
        {
          targets: -1,
          data: null,
          defaultContent:
            "<div class='centrarItems'><button type='button' class='btnAction' id='btnConsultar'><img style='width: 20px; height:20px' class='ver-editar-etario-aux' src='../css/img/icono-lupa.png' class='editar'></button>   <button type='button' class='btnAction' id='btnEliminar'" +
            (top.tipoDeAccion == 'consul' ? ' disabled' : '') +
            "><img style='width: 20px; height:20px' class='ver-eliminar-etario-aux' src='../css/img/icono-eliminar.png' class='eliminar-pp'></button></div>",
        },
      ],
    });
    $('div.dataTables_length select').addClass('formato-2');
    agregarFiltrosDataTable(tabla_resumen);
    $.ajax({
      type: 'GET',
      url: '/Segplan/token_arcgis',
      success: function (data) {
        esriConfig.request.interceptors.push(
          {
            urls: url_limites,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_limites_proyectos,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_limites_distritales,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_layer_localidades,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_upz,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_upr,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_barrios,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_departamentos,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_municipios,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
          {
            urls: url_veredas,
            before: function (params) {
              params.requestOptions.query = params.requestOptions.query || {};
              params.requestOptions.query.token = data.token;
            },
          },
        );

        layer_limites_proyectos = new FeatureLayer({
          url: url_limites_proyectos,
        });

        layer_limites = new FeatureLayer({
          url: url_limites,
        });

        layer_limites.popupTemplate = popupTemplateLimite;

        cargarTabla();
      },
      error: function () {
        console.log('error');
      },
    });
  });

  function agregarFiltrosDataTable($dataTable) {
    $dataTable.columns().every(function () {
      var that = this;

      $('input', this.header()).on('keyup change clear', function (e) {
        if (that.search() !== this.value) {
          that.search(this.value).draw();
        }
      });
    });
  }
});

function accionPasarTab(enviarNotificacion) {
  if (!tabla_resumen.rows().data().length) {
    top.Swal.close();
    top.Swal.fire({
      title: '¡Información!',
      text: 'Existen tablas obligatorias que no se han registrado',
      confirmButtonText: 'Aceptar',
      allowOutsideClick: () => false,
    });
    return;
  }
  // AJAX.
  $.ajax({
    type: 'GET',
    url: '/Segplan/completarPestaniaUbicacionInversion/' + id_proyecto,
    beforeSend: function () {
      top.Swal.fire({
        title: 'Cargando...',
        position: 'top',
        allowOutsideClick: () => !top.Swal.isLoading(),
        onBeforeOpen: () => {
          top.Swal.showLoading();
        },
      });
    },
    success: function (data) {
      top.Swal.close();
    },
    error: function () {
      top.Swal.close();
    },
    complete: function () {
      if (!enviarNotificacion) {
        finTab();
      } else {
        top.Swal.fire({
          title: '¡Advertencia!',
          text: '¿Desea notificar al Jefe de Planeación o quien haga sus veces para la aprobación de la nueva versión?',
          showCancelButton: true,
          confirmButtonColor: '#3085d6',
          cancelButtonColor: '#d33',
          confirmButtonText: 'Aceptar',
          cancelButtonText: 'Cancelar',
        }).then((result) => {
          if (result.value) {
            top.enviarNotificacionActualizacion10BP(id_proyecto);
          } else {
            finTab();
          }
        });
      }
    },
  });
}

function finTab() {
  top.Swal.close();
  top.Swal.fire({
    title: 'Operación exitosa!',
    text: 'El proyecto de inversión se ha actualizado exitosamente',
    allowOutsideClick: () => false,
  }).then(() => {
    top.$('#check10').removeClass('quitarIcono');
    top.$('#idTab0010').removeClass('is-active');
    top.$('#idTab0011').addClass('is-active');
    top.$('#tab010').hide();
    top.$('#tab011').show();
    //top.$("#idTab0011").trigger("click");
    top.inicializarTabGerencia();
  });
}
