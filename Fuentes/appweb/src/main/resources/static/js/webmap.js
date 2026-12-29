let layer_limites_distritales, layer_localidades, layer_departamentos, layer_municipios, layer_upz, layer_upr, layer_barrios, layer_limites, layer_limites_proyectos;
let view, feat_distrito, polygon_graphic, feat_seleccion;
let tabla_resumen, id_proyecto, feature_delete;
let lista_feat_localidades, lista_feat_departamentos, lista_feat_municipios, lista_feat_barrios;
let val_tipo_localidad, val_codigo_localidad, val_nivel_dpto_mpio;

function load_mapa(){
require(["esri/Map", "esri/views/MapView", "esri/layers/FeatureLayer", "esri/Graphic"], function (
  Map, MapView, FeatureLayer, Graphic) {
    val_tipo_localidad = '';
    id_proyecto = 200;
    

    var map = new Map({
      basemap: "osm"
    });

    view = new MapView({
      container: "viewDiv",
      map: map,
      center: [-74.0721, 4.3111],
      //zoom: 14
    });
    
    console.log('load mapa: ', view);
    
    /*************************
     * Agregar feature layer
     *************************/
    layer_limites_distritales = retorna_layer(url_limites_distritales);
    layer_localidades = retorna_layer(url_layer_localidades);
    layer_upz = retorna_layer(url_upz);
    layer_upr = retorna_layer(url_upr);
    layer_barrios = retorna_layer(url_barrios);
    layer_departamentos = retorna_layer(url_departamentos);
    layer_municipios = retorna_layer(url_municipios);
    layer_limites = retorna_layer(url_limites);
    layer_limites_proyectos = retorna_layer(url_limites_proyectos);

    function retorna_layer(url) {
      return new FeatureLayer({
        url: url,
        visible: true
      });
    }

    map.addMany([layer_limites_distritales, layer_localidades]);

    var popupTemplateDistrito = {
      title: "Código Municipio: {CODIGO_ID}",
      outFields: ["*"],
      content: cargarContenidoDistrito,
      fieldInfos: [
        {
          fieldName: "NOMBRE"
        }
      ]
    };

    var popupTemplateLocalidad = {
      title: "Código Localidad: {CODIGO_LOCALIDAD}",
      outFields: ["*"],
      content: cargarContenidoLocalidad,
      fieldInfos: [
        {
          fieldName: "NOMBRE"
        }
      ]
    };

    var popupTemplateUPZ = {
      title: "Código UPZ: {CODIGO_UPZ}",
      outFields: ["*"],
      content: cargarContenidoUPZ,
      fieldInfos: [
        {
          fieldName: "NOMBRE"
        }
      ]
    };

    var popupTemplateUPR = {
      title: "Código UPR: {CODIGO_UPR}",
      outFields: ["*"],
      content: cargarContenidoUPR,
      fieldInfos: [
        {
          fieldName: "NOMBRE"
        }
      ]
    };

    var popupTemplateBarrio = {
      title: "Código Barrio: {CODIGO_SECTOR}",
      outFields: ["*"],
      content: cargarContenidoBarrio,
      fieldInfos: [
        {
          fieldName: "NOMBRE"
        }
      ]
    };

    var popupTemplateDepartamento = {
      // autocasts as new PopupTemplate()
      title: "Código Departamento: {CODIGO_DEPARTAMENTO}",
      outFields: ["*"],
      content: cargarContenidoDpto,
      fieldInfos: [
        {
          fieldName: "NOMBRE"
        }
      ]
    };

    var popupTemplateMunicipio = {
      // autocasts as new PopupTemplate()
      title: "Código Municipio: {CODIGO_MUNICIPIO}",
      outFields: ["*"],
      content: cargarContenidoMpio,
      fieldInfos: [
        {
          fieldName: "NOMBRE_MUNICIPIO"
        }
      ]
    };

    //Se agregan los popupstemplate a la capa correspondiente
    layer_limites_distritales.popupTemplate = popupTemplateDistrito;
    layer_localidades.popupTemplate = popupTemplateLocalidad;
    layer_upz.popupTemplate = popupTemplateUPZ;
    layer_upr.popupTemplate = popupTemplateUPR;
    layer_barrios.popupTemplate = popupTemplateBarrio;
    layer_departamentos.popupTemplate = popupTemplateDepartamento;
    layer_municipios.popupTemplate = popupTemplateMunicipio;

    function cargarContenidoDistrito(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE;
      div.innerHTML += "<div id='btn_guardar_capa_distrital' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaDistrital()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    function cargarContenidoLocalidad(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE;
      div.innerHTML += "<div id='btn_guardar_capa_localidad' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaLocalidad()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    function cargarContenidoUPZ(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE;
      div.innerHTML += "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaUPZ()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    function cargarContenidoUPR(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE;
      div.innerHTML += "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaUPR()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    function cargarContenidoBarrio(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE;
      div.innerHTML += "<div id='btn_guardar_capa_upz' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaBarrio()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    function cargarContenidoDpto(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE;
      div.innerHTML += "<div id='btn_guardar_capa_dpto' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaDpto()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    function cargarContenidoMpio(feature) {
      var div = document.createElement("div");

      div.innerHTML = "<div style='background-color: white;'><b>NOMBRE: </b>" + feature.graphic.attributes.NOMBRE_MUNICIPIO;
      div.innerHTML += "<div id='btn_guardar_capa_mpio' style='text-align: right;background-color: white; padding: 5px;'><button type='button' class='btn btn-primary btn-sm' onclick='guardarCapaMpio()'><i class='fas fa-save'></i> Guardar</button></div></div>";
      
      return div;
    }

    // Create a symbol for rendering the graphic
    var fillSymbol = {
      type: "simple-fill", // autocasts as new SimpleFillSymbol()
      color: [227, 139, 79, 0.8],
      outline: {
        // autocasts as new SimpleLineSymbol()
        color: [255, 255, 255],
        width: 1
      }
    };

    // Add the geometry and symbol to a new graphic
    polygon_graphic = new Graphic({
      symbol: fillSymbol
    });

    $('#selectBarrios').change(function () {
      var codigo = $('#selectBarrios').val();

      view.popup.close();
      view.graphics.removeAll();

      layer_barrios.queryFeatures({
        where: "OBJECTID = " + codigo,
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });
    });

    $('#selectMunicipioCun').change(function () {
      var codigo = $('#selectMunicipioCun').val();

      view.popup.close();
      view.graphics.removeAll();

      layer_municipios.queryFeatures({
        where: "CODIGO_MUNICIPIO = '" + codigo + "'",
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });
    });

    $('#selectMunicipioCol').change(function () {
      var codigo = $('#selectMunicipioCol').val();
      view.popup.close();
      view.graphics.removeAll();

      layer_municipios.queryFeatures({
        where: "CODIGO_MUNICIPIO = '" + codigo + "'",
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });
    });

    $('#selectDepartamentoCol').change(function () {
      var dpto = $('#selectDepartamentoCol').val();

      view.popup.close();
      view.graphics.removeAll();

      layer_departamentos.queryFeatures({
        where: "CODIGO_DEPARTAMENTO = '" + dpto + "'",
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);
      });

      layer_municipios
          .queryFeatures({
            where: "CODIGO_MUNICIPIO LIKE '" + dpto + "%'",
            returnGeometry: true,
            outFields: ["*"],
            orderByFields: ["NOMBRE_MUNICIPIO"],
            outSpatialReference: view.spatialReference
          })
          .then(function (results) {
            lista_feat_municipios = results.features;

            var select_municipios = $("#selectMunicipioCol");
            select_municipios.empty();
            select_municipios.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

            results.features.forEach(function(feature, index) {
              const attributes = feature.attributes;
              select_municipios.append("<option value='" + attributes.CODIGO_MUNICIPIO + "' class='select-items'>" + attributes.NOMBRE_MUNICIPIO.toLocaleUpperCase() + "</option>");

              //view.graphics.add(getGraphic(feature.geometry));
            });

            //zoomToLayer(results);
          })
          .catch(function (error) {
            console.error("Error en consulta: ", error);
          });
    });

    $('#selectLocalidades').change(function () {
      var codigo = $('#selectLocalidades').val();
      val_codigo_localidad = codigo;
      
      view.popup.close();
      view.graphics.removeAll();

      layer_localidades.queryFeatures({
        where: "CODIGO_LOCALIDAD = '" + codigo + "'",
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        feat_seleccion = results.features[0];
        view.graphics.add(getGraphic(results.features[0].geometry));

        zoomToLayer(results);

        if(val_tipo_localidad == valor_upz){

          layer_upz.queryFeatures({
            where: "CODIGO_LOCALIDAD = '" + codigo + "'",
            returnGeometry: true,
            outFields: ["*"],
            outSpatialReference: view.spatialReference
          }).then(function(results) {
            var select_UpzUpr = $("#selectUpzUpr");
            select_UpzUpr.empty();
            select_UpzUpr.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

            results.features.forEach(function(feature, index) {
              const attributes = feature.attributes;
              select_UpzUpr.append("<option value='" + attributes.CODIGO_UPZ + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
            });
          });
        }
        else{
          if(val_tipo_localidad == valor_upr){
            layer_upr.queryFeatures({
              geometry: results.features[0].geometry,
              returnGeometry: true,
              outFields: ["*"],
              outSpatialReference: view.spatialReference
            }).then(function(results) {  
              var select_UpzUpr = $("#selectUpzUpr");
              select_UpzUpr.empty();
              select_UpzUpr.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");
  
              results.features.forEach(function(feature, index) {
                const attributes = feature.attributes;
                select_UpzUpr.append("<option value='" + attributes.CODIGO_UPR + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
              });
            });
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

      if(val_tipo_localidad == valor_upz){
        layer_upz.queryFeatures({
          where: "CODIGO_UPZ = '" + codigo + "'",
          returnGeometry: true,
          outFields: ["*"],
          outSpatialReference: view.spatialReference
        }).then(function(results) {
          feat_seleccion = results.features[0];
          view.graphics.add(getGraphic(results.features[0].geometry));
  
          zoomToLayer(results);
        });
      }
      else{
        if(val_tipo_localidad == valor_upr){
          layer_upr.queryFeatures({
            where: "CODIGO_UPR = '" + codigo + "'",
            returnGeometry: true,
            outFields: ["*"],
            outSpatialReference: view.spatialReference
          }).then(function(results) {
            feat_seleccion = results.features[0];
            view.graphics.add(getGraphic(results.features[0].geometry));
    
            zoomToLayer(results);
          });
        }
      }
    });

    view.when(layer_localidades).then(function () {
      layer_localidades
          .queryFeatures({
            where: '1=1',
            returnGeometry: true,
            outFields: ["*"],
            orderByFields: ["NOMBRE"],
            outSpatialReference: view.spatialReference
          })
          .then(function (results) {
            lista_feat_localidades = results.features;

            var select_localidades = $("#selectLocalidades");
            select_localidades.empty();
            select_localidades.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

            results.features.forEach(function(feature, index) {
              const attributes = feature.attributes;
              select_localidades.append("<option value='" + attributes.CODIGO_LOCALIDAD + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
            });
          })
          .catch(function (error) {
            console.error("Error en consulta: ", error);
          });
      
      layer_departamentos
          .queryFeatures({
            where: '1=1',
            returnGeometry: true,
            outFields: ["*"],
            orderByFields: ["NOMBRE"],
            outSpatialReference: view.spatialReference
          })
          .then(function (results) {
            lista_feat_departamentos = results.features;

            var select_dptos = $("#selectDepartamentoCol");
            select_dptos.empty();
            select_dptos.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

            results.features.forEach(function(feature, index) {
              const attributes = feature.attributes;
              select_dptos.append("<option value='" + attributes.CODIGO_DEPARTAMENTO + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
            });
          })
          .catch(function (error) {
            console.error("Error en consulta: ", error);
          });
    });
  });
  }

  /*********************************************
   * Guarda la capa distrital como ubicación
   *********************************************/
  function guardarCapaDistrital(){
    var existe = false;
    var form_data  = tabla_resumen.rows().data();

    var f = form_data;
    for(var i=0 ; f.length>i;i++){
      var n = f[i].length;
      for(var j = 0 ; n>j;j++){
        if(f[i][j] == 'Distrital'){
          existe = true;
          break;
        }
      }
    }

    if(existe){
      document.getElementById("mensaje").innerHTML = '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Ubicación ya registrada dentro del proyecto de inversión.';
      document.getElementById("mensaje").style.display = "block";
    }
    else{
      var d = new Date();

      var data = {
        NIVEL_GEOGRAFICO: 0,
        NOMBRE: feat_seleccion.attributes.NOMBRE,
        FECHA: d.getTime(),
        ID_GEO_LIMIT: 0,
        COD_LIMIT: feat_seleccion.attributes.CODIGO_ID
      }

      guardarUbicacion(data);

      $("#modalVisor").modal('hide');
    }
  }

  /**************************************************
   * Guarda el límite de la ubicación de la inversión
   **************************************************/
  function guardarUbicacion(att){
    require(["esri/Graphic", "esri/widgets/Feature"], function (Graphic, Feature) {
  
      var feat_ubicacion = new Graphic({
        geometry: feat_seleccion.geometry
      });

      feat_ubicacion.attributes = att;

      var edits = {
        addFeatures: [feat_ubicacion]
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
            ID_GEO_LIMIT: oid
          }

          var feature = new Feature();
          feature.attributes = data;

          edits = {
            addFeatures: [feature]
          };

          layer_limites_proyectos
              .applyEdits(edits)
              .then(function (editsResult) {
                var oid_pr;
                
                if (editsResult.addFeatureResults.length > 0) {
                  oid_pr = editsResult.addFeatureResults[0].objectId;
                }

                cargarTablaUbicacion();
              })
              .catch(function (error) {
                console.log("===============================================");
                console.error(
                  "[ applyEdits ] FAILURE: ",
                  error.code,
                  error.name,
                  error.message
                );
                console.log("error = ", error);
              });
        })
        .catch(function (error) {
          console.log("===============================================");
          console.error(
            "[ applyEdits ] FAILURE: ",
            error.code,
            error.name,
            error.message
          );
          console.log("error = ", error);
        });
  
    });
  }

  /*********************************************
   * Guarda la capa localidad como ubicación
   *********************************************/
  function guardarCapaLocalidad(){
    var existe = false;
    var form_data  = tabla_resumen.rows().data();

    var f = form_data;
    for(var i=0 ; f.length>i;i++){
      var n = f[i].length;
      for(var j = 0 ; n>j;j++){
        if(f[i][j] == feat_seleccion.attributes.NOMBRE){
          existe = true;
          break;
        }
      }
    }

    if(existe){
      document.getElementById("mensaje").innerHTML = '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Ubicación ya registrada dentro del proyecto de inversión.';
      document.getElementById("mensaje").style.display = "block";
    }
    else{
      var d = new Date();

      var data = {
        NIVEL_GEOGRAFICO: 1,
        NOMBRE: feat_seleccion.attributes.NOMBRE,
        FECHA: d.getTime(),
        ID_GEO_LIMIT: 0,
        COD_LIMIT: feat_seleccion.attributes.CODIGO_LOCALIDAD
      }

      guardarUbicacion(data);   
    }
  }

  /*********************************************
   * Guarda la capa upz como ubicación
   *********************************************/
  function guardarCapaUPZ(){
    agregarRegistroUbicacion(valor_localidad, '', feat_seleccion.attributes.CODIGO_UPZ);
  }

  /*********************************************
   * Guarda la capa upr como ubicación
   *********************************************/
  function guardarCapaUPR(){
    agregarRegistroUbicacion(valor_localidad, '', feat_seleccion.attributes.CODIGO_UPR);
  }

  /*********************************************
   * Guarda la capa barrio como ubicación
   *********************************************/
  function guardarCapaBarrio(){
    agregarRegistroUbicacion(valor_localidad, '', feat_seleccion.attributes.CODIGO_SECTOR);
  }

  /*********************************************
   * Guarda la capa departamento como ubicación
   *********************************************/
  function guardarCapaDpto(){
    agregarRegistroUbicacion(val_nivel_dpto_mpio, '', feat_seleccion.attributes.CODIGO_DEPARTAMENTO);
  }

  /*********************************************
   * Guarda la capa municipio como ubicación
   *********************************************/
  function guardarCapaMpio(){
    agregarRegistroUbicacion(val_nivel_dpto_mpio, valor_municipio, feat_seleccion.attributes.CODIGO_MUNICIPIO);
  }

  /*****************************************************
   * Agrega registro a la tabla de ubicación geográfica
   *****************************************************/
  function agregarRegistroUbicacion(nivel_geo, localizacion, valor_id){
    var existen = 0;
    var form_data  = tabla_resumen.rows().data();
    var nombre_capa = '';

    if(localizacion == valor_municipio){
      nombre_capa = feat_seleccion.attributes.NOMBRE_MUNICIPIO;
    }
    else{
      nombre_capa = feat_seleccion.attributes.NOMBRE;
    }

    var f = form_data;
    for(var i=0 ; f.length>i;i++){
      var n = f[i].length;
      for(var j = 0 ; n>j;j++){
        if(f[i][j] == nivel_geo){
          existen += 1;
        }

        if(f[i][j] == nombre_capa){
          existen += 1;
        }
      }
    }

    if(existen == 2){
      document.getElementById("mensaje").innerHTML = '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Ubicación ya registrada dentro del proyecto de inversión.';
      document.getElementById("mensaje").style.display = "block";
    }
    else{
      var d = new Date();

      var data = {
        NIVEL_GEOGRAFICO: nivel_geo,
        NOMBRE: nombre_capa,
        FECHA: d.getTime(),
        ID_GEO_LIMIT: 0,
        COD_LIMIT: valor_id
      }

      guardarUbicacion(data);
    }
  }

  /*********************************************
   * Realiza la selección de la capa distrital
   *********************************************/
  function seleccionDistrital(){
    view.graphics.removeAll();

    document.getElementById("card_colombia").style.display = "none";
    document.getElementById("card_cundinamarca").style.display = "none";
    document.getElementById("card_localidades").style.display = "none";

    layer_limites_distritales
      .queryFeatures({
        where: '1=1',
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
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
              location: featureSet.features[0].geometry.centroid
            });
          })
          .catch(function (error) {
            if (error.name != "AbortError") {
              console.error(error);
            }
          });
      })
      .catch(function (error) {
        console.error("Error en consulta: ", error);
      });    
  }

  /***********************************************
   * Realiza la selección de la capa localidades
   ***********************************************/
  function seleccionLocalidades(){
    

    document.getElementById("card_colombia").style.display = "none";
    document.getElementById("card_cundinamarca").style.display = "none";
    document.getElementById("card_localidades").style.display = "block";
    
    var graphics_localidades = [];

    // Create a query off of the feature layer
    const query = layer_localidades.createQuery();
    
    // Set the query's objectId
    query.where = '1=1';
    // Make sure to return the geometry to zoom to
    query.returnGeometry = true;
    query.outSpatialReference = view.spatialReference;
    // Call queryFeatures on the feature layer and zoom to the resulting features
    layer_localidades.queryFeatures(query).then(function (results) {
      view.popup.close();
      view.graphics.removeAll();
      
      results.features.forEach(function (result, index) {
        view.graphics.add(getGraphic(result.geometry));        
      });

      view.goTo(results.features).catch(function (error) {
        if (error.name != "AbortError") {
          console.error(error);
        }
      });
    });
  }

  /*******************************************************
   * Realiza la selección de la capa regional cundinamarca
   *******************************************************/
  function seleccionRegionalCundinamarca(){
    val_nivel_dpto_mpio = valor_reg_cundinamarca;

    view.popup.close();
    view.graphics.removeAll();

    document.getElementById("txtRegional").value = "CUNDINAMARCA";

    // Create a query off of the feature layer
    const query = layer_localidades.createQuery();
    
    // Set the query's objectId
    query.where = "CODIGO_DEPARTAMENTO = '25'";
    // Make sure to return the geometry to zoom to
    query.returnGeometry = true;
    query.outSpatialReference = view.spatialReference;
    // Call queryFeatures on the feature layer and zoom to the resulting features
    layer_departamentos.queryFeatures(query).then(function (results) {
      
      results.features.forEach(function (result, index) {
        feat_seleccion = result;
        view.graphics.add(getGraphic(result.geometry));        
      });

      zoomToLayer(results);
    });

    layer_municipios
      .queryFeatures({
        where: "CODIGO_MUNICIPIO like '25%'",
        returnGeometry: true,
        outFields: ["*"],
        orderByFields: ["NOMBRE_MUNICIPIO"]
      })
      .then(function (results) {
        lista_feat_municipios = results.features;

        var select_municipios = $("#selectMunicipioCun");
        select_municipios.empty();
        select_municipios.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

        results.features.forEach(function(feature, index) {
          const attributes = feature.attributes;
          select_municipios.append("<option value='" + attributes.CODIGO_MUNICIPIO + "' class='select-items'>" + attributes.NOMBRE_MUNICIPIO.toLocaleUpperCase() + "</option>");
        });

        document.getElementById("card_localidades").style.display = "none";
        document.getElementById("card_colombia").style.display = "none";
        document.getElementById("card_cundinamarca").style.display = "block";
      })
      .catch(function (error) {
        console.error("Error en consulta: ", error);
      });

  }

  /*******************************************************
   * Realiza la selección de la capa regional colombia
   *******************************************************/
  function seleccionRegionalColombia(){
    val_nivel_dpto_mpio = valor_reg_colombia;

    view.popup.close();
    view.graphics.removeAll();

    // Create a query off of the feature layer
    const query = layer_departamentos.createQuery();
    
    // Set the query's objectId
    query.where = '1=1';
    // Make sure to return the geometry to zoom to
    query.returnGeometry = true;
    query.outSpatialReference = view.spatialReference;
    // Call queryFeatures on the feature layer and zoom to the resulting features
    layer_departamentos.queryFeatures(query).then(function (results) {
      
      results.features.forEach(function (result, index) {
        view.graphics.add(getGraphic(result.geometry));        
      });

      view.goTo(results.features).catch(function (error) {
        if (error.name != "AbortError") {
          console.error(error);
        }
      });

      document.getElementById("card_localidades").style.display = "none";
      document.getElementById("card_cundinamarca").style.display = "none";
      document.getElementById("card_colombia").style.display = "block";
    });

  }

  /**
   * Carga las UPZ al seleccionar la opción
   */
  function seleccionUPZ(){
    var codigo = $('#selectLocalidades').val();

    var tipo_localidad = document.getElementsByName("radioTipoLocalidad");

    for (var i = 0, length = tipo_localidad.length; i < length; i++) {
      if (tipo_localidad[i].checked) {
        val_tipo_localidad = tipo_localidad[i].value;
        break;
      }
    }

    if(codigo == null){
      document.getElementById("mensaje").innerHTML = '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Debe seleccionar localidad previamente.';
      document.getElementById("mensaje").style.display = "block";
    }
    else{
      layer_upz.queryFeatures({
        where: "CODIGO_LOCALIDAD = '" + codigo + "'",
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        var select_UpzUpr = $("#selectUpzUpr");
        select_UpzUpr.empty();
        select_UpzUpr.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

        results.features.forEach(function(feature, index) {
          const attributes = feature.attributes;
          select_UpzUpr.append("<option value='" + attributes.CODIGO_UPZ + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
        });
      });
      
      document.getElementById("mensaje").style.display = "none";
    }
  }

  /**
   * Carga las UPR al seleccionar la opción
   */
  function seleccionUPR(){
    var codigo = $('#selectLocalidades').val();
    var tipo_localidad = document.getElementsByName("radioTipoLocalidad");

    for (var i = 0, length = tipo_localidad.length; i < length; i++) {
      if (tipo_localidad[i].checked) {
        val_tipo_localidad = tipo_localidad[i].value;
        break;
      }
    }

    if(codigo == null){
      document.getElementById("mensaje").innerHTML = '<i class="fas fa-exclamation-triangle"></i> <strong>Advertencia</strong> <br><br> Debe seleccionar localidad previamente.';
      document.getElementById("mensaje").style.display = "block";
    }
    else{
      layer_localidades.queryFeatures({
        where: "CODIGO_LOCALIDAD = '" + codigo + "'",
        returnGeometry: true,
        outFields: ["*"],
        outSpatialReference: view.spatialReference
      }).then(function(results) {
        
        layer_upr.queryFeatures({
          geometry: results.features[0].geometry,
          returnGeometry: true,
          outFields: ["*"],
          outSpatialReference: view.spatialReference
        }).then(function(results) {  
          var select_UpzUpr = $("#selectUpzUpr");
          select_UpzUpr.empty();
          select_UpzUpr.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");
  
          results.features.forEach(function(feature, index) {
            const attributes = feature.attributes;
            select_UpzUpr.append("<option value='" + attributes.CODIGO_UPR + "' class='select-items'>" + attributes.NOMBRE.toLocaleUpperCase() + "</option>");
          });
        });
      });
      
      document.getElementById("mensaje").style.display = "none";
    }
  }

  /**
   * Abre el visor para mostrar la ubicación de la inversión
   */
  function abrirVisor(data){
    

    var select_dptos = $("#selectDepartamentoCol");
    select_dptos.empty();
    select_dptos.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

    var select_mpios = $("#selectMunicipioCol");
    select_mpios.empty();
    select_mpios.append("<option value='0' class='select-items' disabled selected hidden>Seleccione..</option>");

    document.getElementById("mensaje").innerHTML = '';
    document.getElementById("mensaje").style.display = "none";

    document.getElementById("card_localidades").style.display = "none";
    document.getElementById("card_cundinamarca").style.display = "none";
    document.getElementById("card_colombia").style.display = "none";

    if(data != null){
      view.popup.close();
      view.graphics.removeAll();
      view.graphics.add(getGraphic(data[2].geometry));
      
      view.goTo({geometry: data[2].geometry, zoom:10})
        .then(function(){
        })
        .catch(function (error) {
          if (error.name != "AbortError") {
            console.error(error);
          }
        });
    }
    else{
      seleccionLocalidades();
    }

    $("#modalVisor").modal('show');
  }

  /**
   * Acerca a la capa solicitada
   * @param {*} results 
   */
  function zoomToLayer(results) {
    view.goTo(results.features)
    .then(function(){
      view.popup.open({
        features: [feat_seleccion],
        location: feat_seleccion.geometry.centroid
      });
    })
    .catch(function (error) {
      if (error.name != "AbortError") {
        console.error(error);
      }
    });
  }

  /**
   * Dibuja el gráfico a visualizar
   * @param {*} geom 
   */
  function getGraphic(geom){
    var polygon;

    require(["esri/Graphic"], function (Graphic) {
      // Create a symbol for rendering the graphic
      var fillSymbol = {
        type: "simple-fill", // autocasts as new SimpleFillSymbol()
        color: [227, 139, 79, 0.6],
        outline: {
          // autocasts as new SimpleLineSymbol()
          color: [255, 255, 255],
          width: 1
        }
      };

      // Add the geometry and symbol to a new graphic
      polygon = new Graphic({
        geometry: geom,
        symbol: fillSymbol
      });
      
    });

    return polygon;
  }

  /**
   * Muestra mensaje de confirmación a la eliminación 
   * de una ubicación de inversión
   */
  function confirma_eliminacion(){
    $("#modalConfirmarEliminar").modal('show');
  }

  /**
   * Carga la tabla de resultados
   */
  function cargarTablaUbicacion(){
    tabla_resumen.clear();

    layer_limites_proyectos
      .queryFeatures({
        where: "ID_PROY_INVERSION =" + id_proyecto,
        outFields: ["*"]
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
            where: "OBJECTID in " + oids,
            outFields: ["*"],
            returnGeometry: true,
            outSpatialReference: view.spatialReference
          })
          .then(function (results) {
            results.features.forEach(function (result, index) {
              const attributes = result.attributes;  
              const val_nivel_geo = result.layer.fields.filter(f => f.alias == "Nivel Geográfico")[0].domain.codedValues.filter(d => d.code == attributes.NIVEL_GEOGRAFICO)[0].name;
              
              tabla_resumen.row.add( [ val_nivel_geo, attributes.NOMBRE, result ] ).draw().node();
            });

            $('#dataTable tbody').on('click', 'button', function(e){
              //What is to be done to get the id and button type
              var tr = $(this).closest("tr");
              var data = $("#dataTable").DataTable().row(tr).data();

              if(e.currentTarget.id == "btnConsultar"){
                abrirVisor(data);
              }
              else{
                feature_delete = data[2];
                confirma_eliminacion();
              }
            
            }); 
            
          })
          .catch(function (error) {
            console.error("Error en consulta: ", error);
          });
      })
      .catch(function (error) {
        console.error("Error en consulta: ", error);
      });

      $("#modalVisor").modal('hide');
  }

  /**
   * Elimina la ubicación de la inversión
   */
  function eliminar_ubicacion(){
    const deleteFeatures = [
      { objectId: feature_delete.attributes.OBJECTID }
    ];

    layer_limites
      .applyEdits({
        deleteFeatures: deleteFeatures
      })
      .then(function (editsResult) {
        var oid;
        
        if (editsResult.deleteFeatureResults.length > 0) {
          oid = editsResult.deleteFeatureResults[0].objectId;
        }

        cargarTablaUbicacion();
        $("#modalConfirmarEliminar").modal('hide');
      });
  }

/**
 * Inicia el formulario
 */
$(document).ready(function() {
console.log('inicio formulario: ');
require(["esri/Map", "esri/views/MapView", "esri/layers/FeatureLayer", "esri/Graphic"], function (
  Map, MapView, FeatureLayer, Graphic) {
      val_tipo_localidad = '';
    id_proyecto = 200;
    

    var map = new Map({
      basemap: "osm"
    });

    view = new MapView({
      container: "viewDiv",
      map: map,
      center: [-74.0721, 4.3111],
      //zoom: 14
    });
    
    console.log('load mapa: ', view);
    
    /*************************
     * Agregar feature layer
     *************************/
    layer_limites_distritales = retorna_layer(url_limites_distritales);
    layer_localidades = retorna_layer(url_layer_localidades);
    layer_upz = retorna_layer(url_upz);
    layer_upr = retorna_layer(url_upr);
    layer_barrios = retorna_layer(url_barrios);
    layer_departamentos = retorna_layer(url_departamentos);
    layer_municipios = retorna_layer(url_municipios);
    layer_limites = retorna_layer(url_limites);
    layer_limites_proyectos = retorna_layer(url_limites_proyectos);

    function retorna_layer(url) {
      return new FeatureLayer({
        url: url,
        visible: true
      });
    }

    map.addMany([layer_limites_distritales, layer_localidades]);
      
      console.log('inicio jquery: ');

      layer_limites_proyectos = new FeatureLayer({
        url: url_limites_proyectos
      });

      layer_limites = new FeatureLayer({
        url: url_limites
      });

      document.getElementById("mensaje").style.display = "none";
      document.getElementById("card_localidades").style.display = "none";
      document.getElementById("card_cundinamarca").style.display = "none";
      document.getElementById("card_colombia").style.display = "none";

      $('#selectLocalidades').change(function () {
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
      });

      tabla_resumen = $('#dataTable').DataTable({
        "pageLength": 5,
        "lengthChange": false,
        "language": {
          "sSearch": "Buscar",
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
          "defaultContent": "<button type='button' class='btn btn-secondary' id='btnConsultar'><i class='fas fa-search'></i></button>   <button type='button' class='btn btn-danger' id='btnEliminar'><i class='fas fa-trash'></i></button>"
        } ]
      });

	  
      cargarTablaUbicacion();
    });  
});