let contadorSeccion1 = 0;
let contadorSeccion2 = 0
let contadorSeccion3 = 0
let contadorSeccion4 = 0
let contadorSeccion5 = 0
let contadorSeccion6 = 0
let contadorSeccion7 = 0
let contadorSeccion8 = 0
let contadorSeccion9 = 0
let contadorSeccion10 = 0
let contadorSeccion11 = 0
let contadorSeccion12 = 0
let contadorSeccion13 = 0
let contadorSeccion14 = 0

function seccionesModificadas(ficha1, ficha2) {

    //seccion 1
    compararSeccion1(ficha1, ficha2);

    //seccion 2
    compararSeccion2(ficha1, ficha2);

    //seccion 3
    compararSeccion3();

    //seccion 4
    compararSeccion4();

    //seccion 5
    compararSeccion5();

    //seccion 6
    compararSeccion6(ficha1, ficha2);

    //seccion 7
    compararSeccion7(ficha1, ficha2);

    //seccion 8
    compararSeccion8(ficha1, ficha2);

    //seccion 9
    comprobarSeccion9(ficha1, ficha2);

    //seccion 10
    comprobarSeccion10(ficha1, ficha2);

    //seccion 11
    comprobarSeccion11();

     //seccion 12
     comprobarSeccion12(ficha1, ficha2);

     //seccion 13
     comprobarSeccion13();

     //seccion 14
     comprobarSeccion14(ficha1, ficha2);
     comprobarSeccion14Cabeza(ficha1, ficha2);

}


// coparador para la seccion 1
function compararSeccion1(ficha1, ficha2) {
    contadorSeccion1 = 0;
    if (ficha1.nombreEntidad != ficha2.nombreEntidad) {
        contadorSeccion1++;

        $('#rowNombreEntidadM1').attr('style', 'background-color:#FF0000')
        $('#rowNombreEntidadM2').attr('style', 'background-color:#00FF00')
    }

    if (ficha1.nombreProyecto != ficha2.nombreProyecto) {
        contadorSeccion1++;

        $('#rowNombreProyM1').attr('style', 'background-color:#FF0000')
        $('#rowNombreProyM2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.version != ficha2.version) {
        contadorSeccion1++;

        $('#rowVersionM1').attr('style', 'background-color:#FF0000')
        $('#rowVersionM2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.stringBancoProyecto != ficha2.stringBancoProyecto) {
        contadorSeccion1++;

        $('#rowSbancoM1').attr('style', 'background-color:#FF0000')
        $('#rowSbancoM2').attr('style', 'background-color:#00FF00')


    }

    if (ficha1.stringLsEstado != ficha2.stringLsEstado || ficha1.fechaEstado != ficha2.fechaEstado) {
        contadorSeccion1++;

        $('#rowEstadoM1').attr('style', 'background-color:#FF0000')
        $('#rowEstadoM2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.stringstipoProy != ficha2.stringstipoProy) {
        contadorSeccion1++;

        $('#rowTipoProyM1').attr('style', 'background-color:#FF0000')
        $('#rowTipoProyM2').attr('style', 'background-color:#00FF00')
    }

    if (ficha1.stringLsEtapa != ficha2.stringLsEtapa) {
        contadorSeccion1++;

        $('#rowEtapaM1').attr('style', 'background-color:#FF0000')
        $('#rowEtapaM2').attr('style', 'background-color:#00FF00')
    }

    if (ficha1.nombrePoai != ficha2.nombrePoai) {
        contadorSeccion1V++;

        $('#rowNombrePOAIM1').attr('style', 'background-color:#FF0000')
        $('#rowNombrePOAIM2').attr('style', 'background-color:#00FF00')

    }

    if (contadorSeccion1 == 0) {

        $('#seccionIdentiProyectoM1').hide();
        $('#seccionIdentiProyectoM2').hide();

    }

}

// coparador para la seccion 2
function compararSeccion2(ficha1, ficha2) {
    contadorSeccion2 = 0;

    if (ficha1.stringPlanDesarrolloDistrital != ficha2.stringPlanDesarrolloDistrital) {
        contadorSeccion2++;
        $('#rowpandesarrolloM1').addClass('seleccionadoFE1');
        $('#rowpandesarrolloM2').addClass('seleccionadoFE2');
    }


    if ($('#EjeEstrateEBI2M').html() != $('#EjeEstrateEBI1M').html()) {
        contadorSeccion2++;
        $('#rowEjesEstrategicosM1').addClass('seleccionadoFE1');
        $('#rowEjesEstrategicosM2').addClass('seleccionadoFE2');

    }

    if ($('#ProgramaEBI2M').html() != $('#ProgramaEBI1M').html()) {
        contadorSeccion2++;
        $('#rowProgramaM1').addClass('seleccionadoFE1');
        $('#rowProgramaM2').addClass('seleccionadoFE2');

    }

    if ($('#politicaProyectoEBI2M').html() != $('#PoliticaPEBI1M').html()) {
        contadorSeccion2++;
        $('#rowPoliticasM1').addClass('seleccionadoFE1');
        $('#rowPoliticasM2').addClass('seleccionadoFE2');
    }

    if ($('#nombrePotProyectoEBI2M').html() != $('#PotEBI1M').html()) {
        contadorSeccion2++;
        $('#rowPotM1').addClass('seleccionadoFE1');
        $('#rowPotM2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion2 == 0) {
        $('#seccionClasificacionDelProyectoM1').hide();
        $('#seccionClasificacionDelProyectoM2').hide();
    }


}

// comparador seccion 3
function compararSeccion3() {
    contadorSeccion3 = 0;
    if ($('#aporteCiudadanoFEBI2M').html() != $('#aporteCiudadanoFEBI1M').html()) {
        contadorSeccion3++;
        $('#rowAporte1').addClass('seleccionadoFE1');
        $('#rowAporte2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion3 == 0) {

        $('#seccionParticipacionM1').hide();
        $('#seccionParticipacionM2').hide();
    }
}

// comparador de la seccion 4
function compararSeccion4() {
    contadorSeccion4 = 0;

    if ($('#antecedenteFEBI2M').html() != $('#antecedenteFEBI1M').html()) {

        contadorSeccion4++;
        $('#rowAntecedentesM1').addClass('seleccionadoFE1');
        $('#rowAntecedentesM2').addClass('seleccionadoFE2');

    }

    if ($('#situacionFEBI2M').html() != $('#situacionFEBI1M').html()) {
        contadorSeccion4++;
        $('#rowSituacionActualM1').addClass('seleccionadoFE1');
        $('#rowSituacionActualM2').addClass('seleccionadoFE2');

    }

    if ($('#descripcionUniversoFEBI2M').html() != $('#descripcionUniversoFEBI1M').html()) {
        contadorSeccion4++;
        $('#rowDescuniversoM1').addClass('seleccionadoFE1');
        $('#rowDescuniversoM2').addClass('seleccionadoFE2');
    }

    if ($('#cuantificacionEBI2M').html() != $('#cuantificacionEBI1M').html()) {
        contadorSeccion4++;
        $('#rowCuantiUniveM1').addClass('seleccionadoFE1');
        $('#rowCuantiUniveM2').addClass('seleccionadoFE2');
    }

    if ($('#localizacionEBI2M').html() != $('#localizacionEBI1M').html()) {
        contadorSeccion4++;
        $('#localizaUniversoM1').addClass('seleccionadoFE1');
        $('#localizaUniversoM2').addClass('seleccionadoFE2');
    }

    if ($('#uplEBI2M').html() != $('#uplEBI1M').html()) {
        contadorSeccion4++;
        $('#uplM1').addClass('seleccionadoFE1');
        $('#uplM2').addClass('seleccionadoFE2');
    }

    if ($('#fechaIncorporacionEBI2M').html() != $('#fechaIncorporacionEBI1M').html()) {
        contadorSeccion4++;
        $('#rowFechaArbolM1').addClass('seleccionadoFE1');
        $('#rowFechaArbolM2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion4 == 0) {
        $('#seccionIdProblemaM1').hide();
        $('#seccionIdProblemaM2').hide();
    }

}

// comparador para la seccion 5
function compararSeccion5() {
    contadorSeccion5 = 0;
    if ($('#descripcionFEBI2M').html() != $('#descripcionFEBI1M').html()) {
        contadorSeccion5++;
        $('#rowDescrProyM1').addClass('seleccionadoFE1');
        $('#rowDescrProyM2').addClass('seleccionadoFE2');
    }

    if ($('#descripcionFEBI2').html() != $('#descripcionFEBI1').html()) {
        contadorSeccion5++;
        $('#rowDescripcionProyecto1').addClass('seleccionadoFE1');
        $('#rowDescripcionProyecto2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion5 == 0) {

        $('#seccionDescProblemaM1').hide();
        $('#seccionDescProblemaM2').hide();

    }

}

// comparador para la seccion 6
function compararSeccion6(ficha1, ficha2) {
    contadorSeccion6 = 0;
    if ($('#generalObjetivoFEBI2').html() != $('#generalObjetivoFEBI1').html()) {
        contadorSeccion6++;
        $('#rowObjEspac1').addClass('seleccionadoFE1');
        $('#rowObjEspac2').addClass('seleccionadoFE2');
    }

    if ($('#generalObjetivoFEBI2M').html() != $('#generalObjetivoFEBI1M').html()) {
        contadorSeccion6++;
        $('#rowObjEspac1M').addClass('seleccionadoFE1');
        $('#rowObjEspac2M').addClass('seleccionadoFE2');
    }

    // validar lista objetivos especificos
    validarObjetivosEspecificos(ficha1, ficha2);
    validarObjetivosEspecificos2(ficha1, ficha2);
    // validar metas de plan de desarrollo vigente
    validarMetasPddVigente(ficha1, ficha2);

    for(let i =0; i<ficha1.listaBpProyInvEspecifCadenaValor.length; i++){
        let data3 = ficha1.listaBpProyInvEspecifCadenaValor[i];
        if(data3 !== undefined){
            for(let j =0; j<ficha2.listaBpProyInvEspecifCadenaValor.length; j++){
                let data32 = ficha2.listaBpProyInvEspecifCadenaValor[j];
                if((data32 !== undefined && data32.especifico === data3.especifico) || (j === ficha1.listaBpProyInvEspecifCadenaValor.length-1 && (data32=== undefined || data32.especifico !== data3.especifico) )){
                    let idsObjetivos = ficha1.listaBpProyInvEspecifCadenaValor.map(function (e){
                        return e.idProyObjEspecif
                    })
                    let noExiste =  $.inArray(ficha2.listaBpProyInvEspecifCadenaValor[i].idProyObjEspecif, idsObjetivos);
                    noExiste = noExiste==-1?false:true;
                    validarMetaPlanDesarrolloCadenaValor(i,data3, data32);
                    for(let k= 0; k<data3.listaBpProyInvMetaPlanAsociados.length; k++){
                        let data4 = data3.listaBpProyInvMetaPlanAsociados[k];
                        if(data4 !== undefined){
                            for (let l= 0; l<data32.listaBpProyInvMetaPlanAsociados.length; l++){
                                let data42 = data32.listaBpProyInvMetaPlanAsociados[l];
                                if((data42 !== undefined && data4.idMetaProducto === data42.idMetaProducto) || (noExiste && i === (ficha1.listaBpProyInvEspecifCadenaValor.length-1))){
                                    validarProductoCadenaValor(i,data4, data42);
                                    for(let m =0; m<data4.listaBpProyInvProducto.length; m++){
                                        let data5 = data4.listaBpProyInvProducto[m];
                                        if(data5 !== undefined){
                                            for (let n =0; n<data42.listaBpProyInvProducto.length; n++){
                                                let data52 = data42.listaBpProyInvProducto[n];
                                                if((data52 !== undefined && data52.idLsDenominacion === data5.idLsDenominacion) || noExiste){
                                                    validarCadenaDeValor(i,data5.listaBpProyInvActividad, data52.listaBpProyInvActividad);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    for(let i =0; i<ficha2.listaBpProyInvEspecifCadenaValor.length; i++){
        let data3 = ficha2.listaBpProyInvEspecifCadenaValor[i];
        if(data3!== undefined){
            for(let j =0; j<ficha1.listaBpProyInvEspecifCadenaValor.length; j++){
                let data32 = ficha1.listaBpProyInvEspecifCadenaValor[j];
                if((data32!== undefined && data32.especifico ===data3.especifico) || (j === ficha1.listaBpProyInvEspecifCadenaValor.length-1 && (data32=== undefined || data32.especifico !== data3.especifico) )){
                    let idsObjetivos = ficha2.listaBpProyInvEspecifCadenaValor.map(function (e){
                        return e.idProyObjEspecif
                    })
                    let noExiste =  $.inArray(ficha1.listaBpProyInvEspecifCadenaValor[i].idProyObjEspecif, idsObjetivos);
                    noExiste = noExiste==-1?false:true;
                    validarMetaPlanDesarrolloCadenaValor(i,data3, data32);
                    for(let k= 0; k<data3.listaBpProyInvMetaPlanAsociados.length; k++){
                        let data4 = data3.listaBpProyInvMetaPlanAsociados[k];
                        if(data4!== undefined){
                            for (let l= 0; l<data32.listaBpProyInvMetaPlanAsociados.length; l++){
                                let data42 = data32.listaBpProyInvMetaPlanAsociados[l];
                                if((data42!== undefined  && data4.idMetaProducto === data42.idMetaProducto) || (noExiste && (i === ficha2.listaBpProyInvEspecifCadenaValor.length-1))){
                                    validarProductoCadenaValor(i,data4, data42);
                                    for(let m =0; m<data4.listaBpProyInvProducto.length; m++){
                                        let data5 = data4.listaBpProyInvProducto[m];
                                        if(data5!== undefined){
                                            for (let n =0; n<data42.listaBpProyInvProducto.length; n++){
                                                let data52 = data42.listaBpProyInvProducto[n];
                                                if((data52!== undefined && data52.idLsDenominacion === data5.idLsDenominacion) || noExiste){
                                                    validarCadenaDeValor(i,data5.listaBpProyInvActividad, data52.listaBpProyInvActividad);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // validación cadena de valor
    // validarCadenaDeValor(ficha1, ficha2);

    if(contadorSeccion6==0){
        $('#seccionCadenaDeValorM1').hide();
        $('#seccionCadenaDeValorM2').hide();
    }

}

// comparador para la seccion 7
function compararSeccion7(ficha1, ficha2){
    contadorSeccion7=0;

    for (let i = 0; i < ficha1.listBpProyInvFinancia.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha2.listBpProyInvFinancia.length; j++) {


            if ($(`#fuenteclaseFuentes3${i}1`).html() == $(`#fuenteclaseFuentes2${j}1`).html() &&
                $(`#fuenteclaseFuentes3${i}2`).html() == $(`#fuenteclaseFuentes2${j}2`).html() &&
                $(`#fuenteclaseFuentes3${i}3`).html() == $(`#fuenteclaseFuentes2${j}3`).html() &&
                $(`#fuenteclaseFuentes3${i}4`).html() == $(`#fuenteclaseFuentes2${j}4`).html() &&
                $(`#fuenteclaseFuentes3${i}5`).html() == $(`#fuenteclaseFuentes2${j}5`).html() &&
                $(`#fuenteclaseFuentes3${i}6`).html() == $(`#fuenteclaseFuentes2${j}6`).html()) {

               bandera1 = true;


            }
        }

        if (bandera1 == false) {
            contadorSeccion7++;
            $(`#fuenteclaseFuentes3${i}1`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes3${i}2`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes3${i}3`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes3${i}4`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes3${i}5`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes3${i}6`).addClass('seleccionadoFE1')

        }

    }
    

    for (let i = 0; i < ficha2.listBpProyInvFinancia.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha1.listBpProyInvFinancia.length; j++) {


            if ($(`#fuenteclaseFuentes3${j}1`).html() == $(`#fuenteclaseFuentes2${i}1`).html() &&
                $(`#fuenteclaseFuentes3${j}2`).html() == $(`#fuenteclaseFuentes2${i}2`).html() &&
                $(`#fuenteclaseFuentes3${j}3`).html() == $(`#fuenteclaseFuentes2${i}3`).html() &&
                $(`#fuenteclaseFuentes3${j}4`).html() == $(`#fuenteclaseFuentes2${i}4`).html() &&
                $(`#fuenteclaseFuentes3${j}5`).html() == $(`#fuenteclaseFuentes2${i}5`).html() &&
                $(`#fuenteclaseFuentes3${j}6`).html() == $(`#fuenteclaseFuentes2${i}6`).html()) {
                bandera1 = true;



            }
        }

        if (bandera1 == false) {
            contadorSeccion7++;
            $(`#fuenteclaseFuentes0${i}1`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes0${i}2`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes0${i}3`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes0${i}4`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes0${i}5`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes0${i}6`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes1${i}1`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes1${i}2`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes1${i}3`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes1${i}4`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes1${i}5`).addClass('seleccionadoFE1')
            $(`#fuenteclaseFuentes1${i}6`).addClass('seleccionadoFE1')
        }

    }

    if(contadorSeccion7==0){
        $('#seccionFunetesM1').hide();
        $('#seccionFunetesM2').hide();

    }

}

// validador de seccion8
function compararSeccion8(ficha1, ficha2){

    contadorSeccion8=0;

    // validar tabla de componentes 
    validarTablaComponentes(ficha1, ficha2);

    // validar ejecutados en anios anteriores
    validarTablaAniosAnteriores(ficha1, ficha2);

    // validar anios posteriores
    validarTablaAniosPosteriores(ficha1, ficha2);
    
    // validar vigencias futuras
    validarTablaVigenciasFuturas(ficha1, ficha2);

    if(contadorSeccion8==0){

        $('#seccionComponentesDeInversionM1').hide();
        $('#seccionComponentesDeInversionM2').hide();

    }

}

// validador seccion 9
function comprobarSeccion9(ficha1, ficha2){
    contadorSeccion9=0;
    for (let i = 0; i < ficha1.listaBpProyInvPoblacio.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listaBpProyInvPoblacio.length; j++) {


            if (($(`#PoblaclasePoblacion3${i}1`).html() == $(`#PoblaclasePoblacion4${j}1`).html()) &&
                ($(`#PoblaclasePoblacion3${i}2`).html() == $(`#PoblaclasePoblacion4${j}2`).html()) &&
                ($(`#PoblaclasePoblacion3${i}3`).html() == $(`#PoblaclasePoblacion4${j}3`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion9++;
            $(`#PoblaclasePoblacion3${i}1`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion3${i}2`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion3${i}3`).addClass('seleccionadoFE1');
        }
    }

    for (let i = 0; i < ficha2.listaBpProyInvPoblacio.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listaBpProyInvPoblacio.length; j++) {


            if (($(`#PoblaclasePoblacion3${j}1`).html() == $(`#PoblaclasePoblacion4${i}1`).html()) &&
                ($(`#PoblaclasePoblacion3${j}2`).html() == $(`#PoblaclasePoblacion4${i}2`).html()) &&
                ($(`#PoblaclasePoblacion3${j}3`).html() == $(`#PoblaclasePoblacion4${i}3`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion9++;
            $(`#PoblaclasePoblacion4${i}1`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion4${i}2`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion4${i}3`).addClass('seleccionadoFE2');
        }
    }

    if(contadorSeccion9==0){

        $('#seccionPoblacionObjM1').hide();
        $('#seccionPoblacionObjM2').hide();

    }
    
}

// validador seccion 10
function comprobarSeccion10(ficha1, ficha2){
    contadorSeccion10=0;
    console.log("ficha1 lenght: "+ficha1.listaGeoLimit.length);
    console.log("ficha2 lenght: "+ficha2.listaGeoLimit.length);
    for (let i = 0; i < ficha1.listaGeoLimit.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listaGeoLimit.length; j++) {


            if (($(`#UbiclaseUbicacion3${i}1`).html() == $(`#UbiclaseUbicacion4${j}1`).html()) &&
                ($(`#UbiclaseUbicacion3${i}2`).html() == $(`#UbiclaseUbicacion4${j}2`).html()) &&
                ($(`#UbiclaseUbicacion1${i}1`).html() == $(`#UbiclaseUbicacion2${j}1`).html()) &&
                ($(`#UbiclaseUbicacion1${i}2`).html() == $(`#UbiclaseUbicacion2${j}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion10++;
            $(`#UbiclaseUbicacion3${i}1`).addClass('seleccionadoFE1');
            $(`#UbiclaseUbicacion3${i}2`).addClass('seleccionadoFE1');
            $(`#UbiclaseUbicacion1${i}1`).addClass('seleccionadoFE1');
            $(`#UbiclaseUbicacion1${i}2`).addClass('seleccionadoFE1');
        }
    }

    for (let i = 0; i < ficha2.listaGeoLimit.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listaGeoLimit.length; j++) {

            if (($(`#UbiclaseUbicacion3${j}1`).html() == $(`#UbiclaseUbicacion4${i}1`).html()) &&
                ($(`#UbiclaseUbicacion3${j}2`).html() == $(`#UbiclaseUbicacion4${i}2`).html()) &&
                ($(`#UbiclaseUbicacion1${j}1`).html() == $(`#UbiclaseUbicacion2${i}1`).html()) &&
                ($(`#UbiclaseUbicacion1${j}2`).html() == $(`#UbiclaseUbicacion2${i}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion10++;
            $(`#UbiclaseUbicacion4${i}1`).addClass('seleccionadoFE2');
            $(`#UbiclaseUbicacion4${i}2`).addClass('seleccionadoFE2');
            $(`#UbiclaseUbicacion2${i}1`).addClass('seleccionadoFE2');
            $(`#UbiclaseUbicacion2${i}2`).addClass('seleccionadoFE2');
        }
    }

    if(contadorSeccion10==0){

        $('#seccionUbicacionM1').hide();
        $('#seccionUbicacionM2').hide();

    }

}

// validador seccion 11
function comprobarSeccion11(){
    contadorSeccion11=0;

    if($('#nombreGerenteFEBI2M').html() != $('#nombreGerenteFEBI1M').html()){
        contadorSeccion11++;
        $('#rowNombreGM1').addClass('seleccionadoFE1');
        $('#rowNombreGM2').addClass('seleccionadoFE2');
        
    }
    if($('#correoGerenteFEBI2M').html() != $('#correoGerenteFEBI1M').html()){
        contadorSeccion11++;
        $('#CorreoGM1').addClass('seleccionadoFE1');
        $('#CorreoGM2').addClass('seleccionadoFE2');
        
    }
    if($('#telefonoGerenteFEBI2M').html() != $('#telefonoGerenteFEBI1M').html()){
        contadorSeccion11++;
        $('#telefonoGM1').addClass('seleccionadoFE1');
        $('#telefonoGM2').addClass('seleccionadoFE2');
        
    }
    if($('#cargoGerenteFEBI2M').html() != $('#cargoGerenteFEBI1M').html()){
        contadorSeccion11++;
        $('#CargoGM1').addClass('seleccionadoFE1');
        $('#CargoGM2').addClass('seleccionadoFE2');
        
    }
    if($('#areaGerenteFEBI2M').html() != $('#areaGerenteFEBI1M').html()){
        contadorSeccion11++;
        $('#AreaGM1').addClass('seleccionadoFE1');
        $('#AreaGM2').addClass('seleccionadoFE2');
        
    }
    if($('#fechaGerenteFEBI2M').html() != $('#fechaGerenteFEBI1M').html()){
        contadorSeccion11++;
        $('#FechaGM1').addClass('seleccionadoFE1');
        $('#FechaGM2').addClass('seleccionadoFE2');

    }

    if(contadorSeccion11==0){

        $('#seccionGerenteM1').hide();
        $('#seccionGerenteM2').hide();

    }

}

// validador seccion 12
function comprobarSeccion12(ficha1, ficha2){
    contadorSeccion12=0;
    if($('#nombreArchFormEBI2M').html() !== $('#nombreArchFormEBI1M').html()){
        contadorSeccion12++;
        $('#archivoFormulacionM1').addClass('seleccionadoFE1');
        $('#archivoFormulacionM2').addClass('seleccionadoFE2');
    }
    if($('#fechaCargueFormEBI2M').html() !== $('#fechaCargueFormEBI1M').html()){
        contadorSeccion12++;
        $('#fechaArchivoFormulacionM1').addClass('seleccionadoFE1');
        $('#fechaArchivoFormulacionM2').addClass('seleccionadoFE2');
    }
    if(ficha1.listaBpProyInvFileEstudio != null && ficha2.listaBpProyInvFileEstudio!=null){
        for (let i = 0; i < ficha1.listaBpProyInvFileEstudio.length; i++) {
            let bandera1 = false;
            for (let j = 0; j < ficha2.listaBpProyInvFileEstudio.length; j++) {


                if (($(`#formulacclaseFormulacion5${i}2`).html() == $(`#formulacclaseFormulacion2${j}2`).html()) &&
                    ($(`#formulacclaseFormulacion5${i}3`).html() == $(`#formulacclaseFormulacion2${j}3`).html()) &&
                    ($(`#formulacclaseFormulacion5${i}4`).html() == $(`#formulacclaseFormulacion2${j}4`).html()) &&
                    ($(`#formulacclaseFormulacion5${i}5`).html() == $(`#formulacclaseFormulacion2${j}5`).html())) {

                    bandera1 = true;

                }
            }
            if (bandera1 == false) {
                contadorSeccion12++;
                $(`#formulacclaseFormulacion5${i}1`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion5${i}2`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion5${i}3`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion5${i}4`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion5${i}5`).addClass('seleccionadoFE1');
            }
        }

        for (let i = 0; i < ficha2.listaBpProyInvFileEstudio.length; i++) {
            let bandera1 = false;
            for (let j = 0; j < ficha1.listaBpProyInvFileEstudio.length; j++) {


                if (($(`#formulacclaseFormulacion5${j}2`).html() == $(`#formulacclaseFormulacion2${i}2`).html()) &&
                    ($(`#formulacclaseFormulacion5${j}3`).html() == $(`#formulacclaseFormulacion2${i}3`).html()) &&
                    ($(`#formulacclaseFormulacion5${j}4`).html() == $(`#formulacclaseFormulacion2${i}4`).html()) &&
                    ($(`#formulacclaseFormulacion5${j}5`).html() == $(`#formulacclaseFormulacion2${i}5`).html())) {
                    bandera1 = true;
                }

            }
            if (bandera1 == false) {
                contadorSeccion12++;
                $(`#formulacclaseFormulacion2${i}1`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion2${i}2`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion2${i}3`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion2${i}4`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion2${i}5`).addClass('seleccionadoFE2');
            }
        }

        if(contadorSeccion12==0){

        $('#seccionFormulacionM1').hide();
        $('#seccionFormulacionM2').hide();

        }
    }
}

// validador seccion 13
function comprobarSeccion13(){

    contadorSeccion13 = 0;

    if($('#observacionesRegFEBI2M').html() != $('#observacionesRegFEBI1M').html()){
        contadorSeccion13++;

        $('#rowObservaM1').addClass('seleccionadoFE1');
        $('#rowObservaM2').addClass('seleccionadoFE2');

    }

    if(contadorSeccion13==0){

        $('#seccionObservacionesM2').hide();
        $('#seccionObservacionesM1').hide();

    }
    

}

// validador seccion 14
function comprobarSeccion14(ficha1, ficha2){
    contadorSeccion14=0;
    if(ficha1.listaBpProyInvPreguntaVia!=null && ficha2.listaBpProyInvPreguntaVia!=null){
    for (let i = 0; i < ficha1.listaBpProyInvPreguntaVia.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listaBpProyInvPreguntaVia.length; j++) {
            if (($(`#preguVclaseViablidad3${i}1`).html() == $(`#preguVclaseViablidad4${j}1`).html()) &&
                ($(`#preguVclaseViablidad3${i}2`).html() == $(`#preguVclaseViablidad4${j}2`).html())) {
                bandera1 = true;
            }
        }
        if (bandera1 == false) {
            contadorSeccion14++;
            $(`#preguVclaseViablidad3${i}1`).addClass('seleccionadoFE1');
            $(`#preguVclaseViablidad3${i}2`).addClass('seleccionadoFE1');
            $(`#preguVclaseViablidad3${i}3`).addClass('seleccionadoFE1');
        }
    }

    for (let i = 0; i < ficha2.listaBpProyInvPreguntaVia.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listaBpProyInvPreguntaVia.length; j++) {

            if (($(`#preguVclaseViablidad3${j}1`).html() == $(`#preguVclaseViablidad4${i}1`).html()) &&
                ($(`#preguVclaseViablidad3${j}2`).html() == $(`#preguVclaseViablidad4${i}2`).html())) {
                bandera1 = true;
            }
        }
        if (bandera1 == false) {
            contadorSeccion14++;
            $(`#preguVclaseViablidad4${i}1`).addClass('seleccionadoFE2');
            $(`#preguVclaseViablidad4${i}2`).addClass('seleccionadoFE2');
            $(`#preguVclaseViablidad4${i}3`).addClass('seleccionadoFE2');
        }
    }


    if($('#susten1claseViablidad4').html() != $('#susten1claseViablidad3').html()){
        contadorSeccion14++;
        $(`#susten1claseViablidad3`).addClass('seleccionadoFE1');
        $(`#susten1claseViablidad4`).addClass('seleccionadoFE2');
    }

        if($('#susten1claseViablidad1').html() != $('#susten1claseViablidad2').html()){
            contadorSeccion14V++;
            $(`#susten1claseViablidad1`).addClass('seleccionadoFE1');
            $(`#susten1claseViablidad2`).addClass('seleccionadoFE2');
        }

    if($('#observclaseViablidad4').html() != $('#observclaseViablidad3').html()){
        contadorSeccion14++;
        $(`#observclaseViablidad3`).addClass('seleccionadoFE1');
        $(`#observclaseViablidad4`).addClass('seleccionadoFE2');
    }

        if($('#observclaseViablidad1').html() != $('#observclaseViablidad2').html()){
            contadorSeccion14V++;
            $(`#observclaseViablidad1`).addClass('seleccionadoFE1');
            $(`#observclaseViablidad2`).addClass('seleccionadoFE2');
        }

    
    if($('#nombreViabilidadEBI1M').html() != $('#nombreViabilidadEBI2M').html()){
        contadorSeccion14++;
        $(`#rowNombre2G1M`).addClass('seleccionadoFE1');
        $(`#rowNombre2G2M`).addClass('seleccionadoFE2');
    }
    if($('#correoViabilidadEBI1M').html() != $('#correoViabilidadEBI2M').html()){
        contadorSeccion14++;
        $(`#rowCorreo2G1M`).addClass('seleccionadoFE1');
        $(`#rowCorreo2G2M`).addClass('seleccionadoFE2');
        

    }
    if($('#telefonoTelefonoEBI1M').html() != $('#telefonoTelefonoEBI2M').html()){
        contadorSeccion14++;
        $(`#rowTelefono2G1M`).addClass('seleccionadoFE1');
        $(`#rowTelefono2G2M`).addClass('seleccionadoFE2');
        

    }
    if($('#cargoViabiliadEBI1M').html() != $('#cargoViabiliadEBI2M').html()){
        contadorSeccion14++;
        $(`#rowCargo2G1M`).addClass('seleccionadoFE1');
        $(`#rowCargo2G2M`).addClass('seleccionadoFE2');
        

    }
    if($('#areaViabilidadEBI1M').html() != $('#areaViabilidadEBI2M').html()){
        contadorSeccion14++;
        $(`#rowArea2G1M`).addClass('seleccionadoFE1');
        $(`#rowArea2G2M`).addClass('seleccionadoFE2');
        

    }
    if($('#fechaViabilidadEBI1M').html() != $('#fechaViabilidadEBI2M').html()){
        contadorSeccion14++;
        $(`#rowFecha2G1M`).addClass('seleccionadoFE1');
        $(`#rowFecha2G2M`).addClass('seleccionadoFE2');
        

    }

    //G
        if($('#nombreViabilidadEBI1').html() != $('#nombreViabilidadEBI2').html()){
            contadorSeccion14++;
            $(`#rowNombre2G1M`).addClass('seleccionadoFE1');
            $(`#rowNombre2G2M`).addClass('seleccionadoFE2');
        }
        if($('#correoViabilidadEBI1').html() != $('#correoViabilidadEBI2').html()){
            contadorSeccion14++;
            $(`#rowCorreo2G1M`).addClass('seleccionadoFE1');
            $(`#rowCorreo2G2M`).addClass('seleccionadoFE2');


        }
        if($('#telefonoTelefonoEBI1').html() != $('#telefonoTelefonoEBI2').html()){
            contadorSeccion14++;
            $(`#rowTelefono2G1M`).addClass('seleccionadoFE1');
            $(`#rowTelefono2G2M`).addClass('seleccionadoFE2');


        }
        if($('#cargoViabiliadEBI1').html() != $('#cargoViabiliadEBI2').html()){
            contadorSeccion14++;
            $(`#rowCargo2G1M`).addClass('seleccionadoFE1');
            $(`#rowCargo2G2M`).addClass('seleccionadoFE2');


        }
        if($('#areaViabilidadEBI1').html() != $('#areaViabilidadEBI2').html()){
            contadorSeccion14++;
            $(`#rowArea2G1M`).addClass('seleccionadoFE1');
            $(`#rowArea2G2M`).addClass('seleccionadoFE2');


        }
        if($('#fechaViabilidadEBI1').html() != $('#fechaViabilidadEBI2').html()){
            contadorSeccion14++;
            $(`#rowFecha2G1M`).addClass('seleccionadoFE1');
            $(`#rowFecha2G2M`).addClass('seleccionadoFE2');


        }

        if(contadorSeccion14==0){
            $(`#seccionViabilidadM1`).hide()
            $(`#seccionViabilidadM2`).hide()

        }

}
    

}

// validacion seccion 14 cabeza
function comprobarSeccion14Cabeza (ficha1, ficha2){

    if(ficha1.listaBpProyInvPreguntaViaCabeza!=null && ficha2.listaBpProyInvPreguntaViaCabeza!=null){

    
    for (let i = 0; i < ficha1.listaBpProyInvPreguntaViaCabeza.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listaBpProyInvPreguntaViaCabeza.length; j++) {
            
            
            if (($(`#preguVclaseViabilidadCabeza2${i}1`).html() == $(`#preguVclaseViabilidadCabeza4${j}1`).html()) &&
                ($(`#preguVclaseViabilidadCabeza2${i}2`).html() == $(`#preguVclaseViabilidadCabeza4${j}2`).html())) {
                bandera1 = true;
            }
        }
        if (bandera1 == false && ficha2.listaBpProyInvPreguntaViaCabeza.length !=null && ficha2.listaBpProyInvPreguntaViaCabeza.length !=0) {
            contadorSeccion14++;
            $(`#preguVclaseViabilidadCabeza2${i}1`).addClass('seleccionadoFE1');
            $(`#preguVclaseViabilidadCabeza2${i}2`).addClass('seleccionadoFE1');
            $(`#preguVclaseViabilidadCabeza2${i}3`).addClass('seleccionadoFE1');
        }
    }
    

    for (let i = 0; i < ficha2.listaBpProyInvPreguntaViaCabeza.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listaBpProyInvPreguntaViaCabeza.length; j++) {
            console.log(ficha2.listaBpProyInvPreguntaViaCabeza)
            console.log(ficha1.listaBpProyInvPreguntaViaCabeza)

            
         
            if (($(`#preguVclaseViabilidadCabeza2${j}1`).html() == $(`#preguVclaseViabilidadCabeza4${i}1`).html()) &&
                ($(`#preguVclaseViabilidadCabeza2${j}2`).html() == $(`#preguVclaseViabilidadCabeza4${i}2`).html())) {
                bandera1 = true;
            }
        }
        if (bandera1 == false && ficha1.listaBpProyInvPreguntaViaCabeza.length !=null && ficha1.listaBpProyInvPreguntaViaCabeza.length !=0) {
            contadorSeccion14++;
            
            
            $(`#preguVclaseViabilidadCabeza4${i}1`).addClass('seleccionadoFE2');
            $(`#preguVclaseViabilidadCabeza4${i}2`).addClass('seleccionadoFE2');
            $(`#preguVclaseViabilidadCabeza4${i}3`).addClass('seleccionadoFE2');
        }
    }

   

    if($('#susten1claseViabilidadCabeza2').html() != $('#susten1claseViabilidadCabeza4').html()){
        contadorSeccion14++;
        $(`#susten1claseViabilidadCabeza2`).addClass('seleccionadoFE1');
        $(`#susten1claseViabilidadCabeza4`).addClass('seleccionadoFE2');
    }

    if($('#observclaseViabilidadCabeza2').html() != $('#observclaseViabilidadCabeza4').html()){
        contadorSeccion14++;
        $(`#observclaseViabilidadCabeza2`).addClass('seleccionadoFE1');
        $(`#observclaseViabilidadCabeza4`).addClass('seleccionadoFE2');
    }

    
    if($('#nombreViabilidadEBI1CM').html() != $('#nombreViabilidadEBI2CM').html()){
        contadorSeccion14++;
        $(`#rowNombre1G1MC`).addClass('seleccionadoFE1');
        $(`#rowNombre2G1MC`).addClass('seleccionadoFE2');
        

    }
    if($('#correoViabilidadEBI1CM').html() != $('#correoViabilidadEBI2CM').html()){
        contadorSeccion14++;
        $(`#rowCorreo1G1MC`).addClass('seleccionadoFE1');
        $(`#rowCorreo2G1MC`).addClass('seleccionadoFE2');
        

    }
    if($('#telefonoTelefonoEBI1CM').html() != $('#telefonoTelefonoEBI2CM').html()){
        contadorSeccion14++;
        $(`#rowTelefono1G1MC`).addClass('seleccionadoFE1');
        $(`#rowTelefono2G1MC`).addClass('seleccionadoFE2');
        

    }
    if($('#cargoViabiliadEBI2CM').html() != $('#cargoViabiliadEBI1CM').html()){
        contadorSeccion14++;
        $(`#rowCargo1G1MC`).addClass('seleccionadoFE1');
        $(`#rowCargo2G1MC`).addClass('seleccionadoFE2');
        

    }
    if($('#areaViabilidadEBI2CM').html() != $('#areaViabilidadEBI1CM').html()){
        contadorSeccion14++;
        $(`#rowArea1G1MC`).addClass('seleccionadoFE1');
        $(`#rowArea2G1MC`).addClass('seleccionadoFE2');
        

    }
    if($('#fechaViabilidadEBI2CM').html() != $('#fechaViabilidadEBI1CM').html()){
        contadorSeccion14++;
        $(`#rowFecha1G1MC`).addClass('seleccionadoFE1');
        $(`#rowFecha2G1MC`).addClass('seleccionadoFE2');
        

    }

    if(contadorSeccion14==0){
        $(`#seccionViabilidadM1`).hide()
        $(`#seccionViabilidadM2`).hide()
        
    }
}
}

// validador de vigencias futuras
function validarTablaVigenciasFuturas(ficha1, ficha2){
    for (let i =0; i<ficha1.listaBpProyInvFutura.length; i++){
        let bandera1=false;
        for (let j =0; j<ficha2.listaBpProyInvFutura.length; j++){

                if (($(`#vigFutclaseComponentes2${i}1`).html() == $(`#vigFutclaseComponentes3${j}1`).html()) &&
                    ($(`#vigFutclaseComponentes2${i}2`).html() == $(`#vigFutclaseComponentes3${j}2`).html()) &&
                    ($(`#vigFutclaseComponentes2${i}3`).html() == $(`#vigFutclaseComponentes3${j}3`).html())) {
                        bandera1=true;
                }
        }

        if (bandera1 == false) {
            contadorSeccion8++;
            $(`#vigFutclaseComponentes2${i}1`).addClass('seleccionadoFE1');
            $(`#vigFutclaseComponentes2${i}2`).addClass('seleccionadoFE1');
            $(`#vigFutclaseComponentes2${i}3`).addClass('seleccionadoFE1');
            $(`#vigFutclaseComponentes1${i}1`).addClass('seleccionadoFE1');
            $(`#vigFutclaseComponentes1${i}2`).addClass('seleccionadoFE1');
            $(`#vigFutclaseComponentes1${i}3`).addClass('seleccionadoFE1');

        }
    }

    for (let i =0; i<ficha2.listaBpProyInvFutura.length; i++){
        let bandera1=false;
        for (let j =0; j<ficha1.listaBpProyInvFutura.length; j++){
           
               
                if (($(`#vigFutclaseComponentes2${j}1`).html() == $(`#vigFutclaseComponentes3${i}1`).html()) &&
                    ($(`#vigFutclaseComponentes2${j}2`).html() == $(`#vigFutclaseComponentes3${i}2`).html()) &&
                    ($(`#vigFutclaseComponentes2${j}3`).html() == $(`#vigFutclaseComponentes3${i}3`).html())) {
                        bandera1=true;
                }

            
        }

        if (bandera1 == false) {
            contadorSeccion8++;
            $(`#vigFutclaseComponentes3${i}1`).addClass('seleccionadoFE2');
            $(`#vigFutclaseComponentes3${i}2`).addClass('seleccionadoFE2');
            $(`#vigFutclaseComponentes3${i}3`).addClass('seleccionadoFE2');
            $(`#vigFutclaseComponentes4${i}1`).addClass('seleccionadoFE2');
            $(`#vigFutclaseComponentes4${i}2`).addClass('seleccionadoFE2');
            $(`#vigFutclaseComponentes4${i}3`).addClass('seleccionadoFE2');

        }
    }
        
}

// validador de anios posteriores
function validarTablaAniosPosteriores(ficha1, ficha2){

    for (let i = 0; i < ficha1.listaBpProyInvPosterior.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listaBpProyInvPosterior.length; j++) {



            if (($(`#posterclaseComponentes2${i}1`).html() == $(`#posterclaseComponentes3${j}1`).html()) &&
                ($(`#posterclaseComponentes2${i}2`).html() == $(`#posterclaseComponentes3${j}2`).html())) {
                bandera1 = true;
            }



        }

        if (bandera1 == false) {
            contadorSeccion8++;
            $(`#posterclaseComponentes2${i}1`).addClass('seleccionadoFE1');
            $(`#posterclaseComponentes2${i}2`).addClass('seleccionadoFE1');
        }

    }
    
    for (let i =0; i<ficha2.listaBpProyInvPosterior.length; i++){
        let bandera1=false;
        for (let j =0; j<ficha1.listaBpProyInvPosterior.length; j++){

                
                if (($(`#posterclaseComponentes2${j}1`).html() == $(`#posterclaseComponentes3${i}1`).html()) &&
                    ($(`#posterclaseComponentes2${j}2`).html() == $(`#posterclaseComponentes3${i}2`).html())) {
                        bandera1=true;
                }

        }

        if(bandera1==false){
            contadorSeccion8++;
            $(`#posterclaseComponentes3${i}1`).addClass('seleccionadoFE2');
            $(`#posterclaseComponentes3${i}2`).addClass('seleccionadoFE2');
        }

    }

}

// validadore de anios anteriores
function validarTablaAniosAnteriores(ficha1, ficha2){

    for (let i = 0; i < ficha1.listInformacionPresupuestal.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listInformacionPresupuestal.length; j++) {

            if (($(`#infoPreclaseComponentes2${i}1`).html() == $(`#infoPreclaseComponentes3${j}1`).html()) &&
                ($(`#infoPreclaseComponentes2${i}2`).html() == $(`#infoPreclaseComponentes3${j}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            contadorSeccion8++;
            $(`#infoPreclaseComponentes2${i}1`).addClass('seleccionadoFE1');
            $(`#infoPreclaseComponentes2${i}2`).addClass('seleccionadoFE1');
        }

    }

    for (let i = 0; i < ficha2.listInformacionPresupuestal.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listInformacionPresupuestal.length; j++) {


            if (($(`#infoPreclaseComponentes2${j}1`).html() == $(`#infoPreclaseComponentes3${i}1`).html()) &&
                ($(`#infoPreclaseComponentes2${j}2`).html() == $(`#infoPreclaseComponentes3${i}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            contadorSeccion8++;
            $(`#infoPreclaseComponentes3${i}1`).addClass('seleccionadoFE2');
            $(`#infoPreclaseComponentes3${i}2`).addClass('seleccionadoFE2');
        }

    }

}


// validador de componentes de inversión
function  validarTablaComponentes(ficha1, ficha2){

    for (let i = 0; i < ficha1.listBpProyInvComponente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha2.listBpProyInvComponente.length; j++) { 
            
                if (($(`#compclaseComponentes1${i}1`).html() == $(`#compclaseComponentes4${j}1`).html()) &&
                    ($(`#compclaseComponentes1${i}2`).html() == $(`#compclaseComponentes4${j}2`).html()) &&
                    ($(`#compclaseComponentes1${i}3`).html() == $(`#compclaseComponentes4${j}3`).html()) &&
                    ($(`#compclaseComponentes1${i}4`).html() == $(`#compclaseComponentes4${j}4`).html()) &&
                    ($(`#compclaseComponentes1${i}5`).html() == $(`#compclaseComponentes4${j}5`).html()) &&
                    ($(`#compclaseComponentes1${i}6`).html() == $(`#compclaseComponentes4${j}6`).html())) {
                        bandera1 = true;

                }
        }
        if(bandera1==false){
               
            contadorSeccion8++;
            $(`#compclaseComponentes1${i}1`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes1${i}2`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes1${i}3`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes1${i}4`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes1${i}5`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes1${i}6`).addClass('seleccionadoFE1');

        }
    }

    for (let i = 0; i < ficha2.listBpProyInvComponente.length; i++) {
        let bandera1 = false;
        
        for (let j = i; j < ficha1.listBpProyInvComponente.length; j++) { 
            
                if (($(`#compclaseComponentes1${j}1`).html() == $(`#compclaseComponentes4${i}1`).html()) &&
                    ($(`#compclaseComponentes1${j}2`).html() == $(`#compclaseComponentes4${i}2`).html()) &&
                    ($(`#compclaseComponentes1${j}3`).html() == $(`#compclaseComponentes4${i}3`).html()) &&
                    ($(`#compclaseComponentes1${j}4`).html() == $(`#compclaseComponentes4${i}4`).html()) &&
                    ($(`#compclaseComponentes1${j}5`).html() == $(`#compclaseComponentes4${i}5`).html()) &&
                    ($(`#compclaseComponentes1${j}6`).html() == $(`#compclaseComponentes4${i}6`).html())) {
                    
                        bandera1 = true;
                      

                }

        }

        if(bandera1==false){
               
            contadorSeccion8++;
            $(`#compclaseComponentes4${i}1`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes4${i}2`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes4${i}3`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes4${i}4`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes4${i}5`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes4${i}6`).addClass('seleccionadoFE2');

        }
    }

}

// validador de cadena de valor
function validarCadenaDeValor(posicion,ficha1, ficha2){
    for (let i = 0; i < ficha1.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.length; j++) {



            if (($(`#actividad${posicion}idEspecificos4${i}1`).html() == $(`#actividad${posicion}idEspecificos3${j}1`).html()) &&
                ($(`#actividad${posicion}idEspecificos4${i}2`).html() == $(`#actividad${posicion}idEspecificos3${j}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            $(`#actividad${posicion}idEspecificos4${i}1`).children().addClass('seleccionadoFE2');

            $(`#actividad${posicion}idEspecificos4${i}2`).children().addClass('seleccionadoFE2');

        }
    }
    for (let i = 0; i < ficha2.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.length; j++) {

            if (($(`#actividad${posicion}idEspecificos4${i}1`).html() == $(`#actividad${posicion}idEspecificos3${j}1`).html()) &&
                ($(`#actividad${posicion}idEspecificos4${i}2`).html() == $(`#actividad${posicion}idEspecificos3${j}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            $(`#actividad${posicion}idEspecificos3${i}1`).children().addClass('seleccionadoFE1');
            $(`#actividad${posicion}idEspecificos3${i}2`).children().addClass('seleccionadoFE1');

        }

    }

    for (let i = 0; i < ficha1.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.length; j++) {



            if (($(`#actividad${posicion}idEspecificos1${i}1`).html() == $(`#actividad${posicion}idEspecificos2${j}1`).html()) &&
                ($(`#actividad${posicion}idEspecificos1${i}2`).html() == $(`#actividad${posicion}idEspecificos2${j}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            $(`#actividad${posicion}idEspecificos2${i}1`).children().addClass('seleccionadoFE2');

            $(`#actividad${posicion}idEspecificos2${i}2`).children().addClass('seleccionadoFE2');

        }
    }
    for (let i = 0; i < ficha2.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.length; j++) {

            if (($(`#actividad${posicion}idEspecificos1${i}1`).html() == $(`#actividad${posicion}idEspecificos2${j}1`).html()) &&
                ($(`#actividad${posicion}idEspecificos1${i}2`).html() == $(`#actividad${posicion}idEspecificos2${j}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            $(`#actividad${posicion}idEspecificos1${i}1`).children().addClass('seleccionadoFE1');
            $(`#actividad${posicion}idEspecificos1${i}2`).children().addClass('seleccionadoFE1');

        }

    }

}

// validadir de metas de pdd vigentes
function validarMetasPddVigente(ficha1, ficha2) {

    for (let i = 0; i < ficha1.listaPddMetaProductoDTOMetasPDDvigente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha2.listaPddMetaProductoDTOMetasPDDvigente.length; j++) {



            if (($(`#metaProidEspecificos4${i}1`).html() == $(`#metaProidEspecificos3${j}1`).html()) &&
                ($(`#metaProidEspecificos4${i}2`).html() == $(`#metaProidEspecificos3${j}2`).html()) &&
                ($(`#metaProidEspecificos4${i}3`).html() == $(`#metaProidEspecificos3${j}3`).html()) &&
                ($(`#metaProidEspecificos4${i}4`).html() == $(`#metaProidEspecificos3${j}4`).html()) &&
                ($(`#metaProidEspecificos4${i}5`).html() == $(`#metaProidEspecificos3${j}5`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion6++;
            $(`#metaProidEspecificos4${i}1`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos4${i}2`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos4${i}3`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos4${i}4`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos4${i}5`).addClass('seleccionadoFE2');
        }


    }

    for (let i = 0; i < ficha2.listaPddMetaProductoDTOMetasPDDvigente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha1.listaPddMetaProductoDTOMetasPDDvigente.length; j++) {

           
            bandera1 = true;
            if (($(`#metaProidEspecificos4${j}1`).html() == $(`#metaProidEspecificos3${i}1`).html()) &&
                ($(`#metaProidEspecificos4${j}2`).html() == $(`#metaProidEspecificos3${i}2`).html()) &&
                ($(`#metaProidEspecificos4${j}3`).html() == $(`#metaProidEspecificos3${i}3`).html()) &&
                ($(`#metaProidEspecificos4${j}4`).html() == $(`#metaProidEspecificos3${i}4`).html()) &&
                ($(`#metaProidEspecificos4${j}5`).html() == $(`#metaProidEspecificos3${i}5`).html())) {
               
            }

        }
        if(bandera1==false){
            contadorSeccion6++;
            $(`#metaProidEspecificos3${i}1`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos3${i}2`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos3${i}3`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos3${i}4`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos3${i}5`).addClass('seleccionadoFE1');
        }


    }



    for (let i = 0; i < ficha1.listaPddMetaProductoDTOMetasPDDvigente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha2.listaPddMetaProductoDTOMetasPDDvigente.length; j++) {



            if (($(`#metaProidEspecificos2${i}1`).html() == $(`#metaProidEspecificos1${j}1`).html()) &&
                ($(`#metaProidEspecificos2${i}2`).html() == $(`#metaProidEspecificos1${j}2`).html()) &&
                ($(`#metaProidEspecificos2${i}3`).html() == $(`#metaProidEspecificos1${j}3`).html()) &&
                ($(`#metaProidEspecificos2${i}4`).html() == $(`#metaProidEspecificos1${j}4`).html()) &&
                ($(`#metaProidEspecificos2${i}5`).html() == $(`#metaProidEspecificos1${j}5`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion6++;
            $(`#metaProidEspecificos2${i}1`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos2${i}2`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos2${i}3`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos2${i}4`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos2${i}5`).addClass('seleccionadoFE2');
        }


    }

    for (let i = 0; i < ficha2.listaPddMetaProductoDTOMetasPDDvigente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha1.listaPddMetaProductoDTOMetasPDDvigente.length; j++) {


            bandera1 = true;
            if (($(`#metaProidEspecificos2${j}1`).html() == $(`#metaProidEspecificos1${i}1`).html()) &&
                ($(`#metaProidEspecificos2${j}2`).html() == $(`#metaProidEspecificos1${i}2`).html()) &&
                ($(`#metaProidEspecificos2${j}3`).html() == $(`#metaProidEspecificos1${i}3`).html()) &&
                ($(`#metaProidEspecificos2${j}4`).html() == $(`#metaProidEspecificos1${i}4`).html()) &&
                ($(`#metaProidEspecificos2${j}5`).html() == $(`#metaProidEspecificos1${i}5`).html())) {

            }

        }
        if(bandera1==false){
            contadorSeccion6++;
            $(`#metaProidEspecificos1${i}1`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos1${i}2`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos1${i}3`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos1${i}4`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos1${i}5`).addClass('seleccionadoFE1');
        }


    }
   
}



// validador de objetivos especificos Cadena de valor
function validarObjetivosEspecificos(ficha1, ficha2) {

    for (let i = 0; i < ficha1.listabpProyInvEspecif.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listabpProyInvEspecif.length; j++) {



            if (($(`#EspecifidEspecificos4${i}1`).html() == $(`#EspecifidEspecificos3${j}1`).html()) &&
                ($(`#EspecifidEspecificos4${i}2`).html() == $(`#EspecifidEspecificos3${j}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            contadorSeccion6++;
            $(`#EspecifidEspecificos4${i}1`).addClass('seleccionadoFE2');
            $(`#EspecifidEspecificos4${i}2`).addClass('seleccionadoFE2');

        }

    }

    for (let i = 0; i < ficha2.listabpProyInvEspecif.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listabpProyInvEspecif.length; j++) {

            if (($(`#EspecifidEspecificos4${i}1`).html() == $(`#EspecifidEspecificos3${j}1`).html()) &&
                ($(`#EspecifidEspecificos4${i}2`).html() == $(`#EspecifidEspecificos3${j}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {

            $(`#EspecifidEspecificos3${i}1`).addClass('seleccionadoFE1');
            $(`#EspecifidEspecificos3${i}2`).addClass('seleccionadoFE1');

        }

    }

    for (let i = 0; i < ficha1.listabpProyInvEspecif.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listabpProyInvEspecif.length; j++) {



            if (($(`#EspecifidEspecificos2${i}1`).html() == $(`#EspecifidEspecificos1${j}1`).html()) &&
                ($(`#EspecifidEspecificos2${i}2`).html() == $(`#EspecifidEspecificos1${j}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            contadorSeccion6++;
            $(`#EspecifidEspecificos2${i}1`).addClass('seleccionadoFE1');

            $(`#EspecifidEspecificos2${i}2`).addClass('seleccionadoFE1');

        }

    }

    for (let i = 0; i < ficha2.listabpProyInvEspecif.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listabpProyInvEspecif.length; j++) {

            if (($(`#EspecifidEspecificos2${i}1`).html() == $(`#EspecifidEspecificos1${j}1`).html()) &&
                ($(`#EspecifidEspecificos2${i}2`).html() == $(`#EspecifidEspecificos1${j}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {

            $(`#EspecifidEspecificos1${i}1`).addClass('seleccionadoFE1');
            $(`#EspecifidEspecificos1${i}2`).addClass('seleccionadoFE1');

        }

    }

}

// validador de objetivos especificos Cadena de valor
function validarObjetivosEspecificos2(ficha1, ficha2) {
    for (let i = 0; i < ficha1.listabpProyInvEspecif.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.listabpProyInvEspecif.length; j++) {



            if (($(`#EspecifidEspecificos2${i}1`).html() == $(`#EspecifidEspecificos1${j}1`).html()) &&
                ($(`#EspecifidEspecificos2${i}2`).html() == $(`#EspecifidEspecificos1${j}2`).html())) {
                bandera1 = true;
            }



        }
        if (bandera1 == false) {
            contadorSeccion6++;
            $(`#EspecifidEspecificos1${i}1`).addClass('seleccionadoFE1');

            $(`#EspecifidEspecificos1${i}2`).addClass('seleccionadoFE1');

        }

    }

    for (let i = 0; i < ficha2.listabpProyInvEspecif.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha1.listabpProyInvEspecif.length; j++) {

            if (($(`#EspecifidEspecificos1${i}1`).html() == $(`#EspecifidEspecificos2${j}1`).html()) &&
                ($(`#EspecifidEspecificos1${i}2`).html() == $(`#EspecifidEspecificos2${j}2`).html())) {
                bandera1 = true;
            }

        }
        if (bandera1 == false) {
            contadorSeccion6++;
            $(`#EspecifidEspecificos2${i}1`).addClass('seleccionadoFE2');
            $(`#EspecifidEspecificos2${i}2`).addClass('seleccionadoFE2');

        }

    }

}

