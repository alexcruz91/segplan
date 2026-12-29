let contadorSeccion1V = 0;
let contadorSeccion2V = 0
let contadorSeccion3V = 0
let contadorSeccion4V = 0
let contadorSeccion5V = 0
let contadorSeccion6V = 0
let contadorSeccion7V = 0
let contadorSeccion8V = 0
let contadorSeccion9V = 0
let contadorSeccion10V = 0
let contadorSeccion11V = 0
let contadorSeccion12V = 0
let contadorSeccion13V = 0
let contadorSeccion14V = 0

function seccionesModificadasVerificar(ficha1, ficha2) {

    //seccion 1
    compararSeccionVerificar1(ficha1, ficha2);

    //seccion 2
    compararSeccionVerificar2(ficha1, ficha2);

    //seccion 3
    compararSeccionVerificar3();

    //seccion 4
    compararSeccionVerificar4();

    //seccion 5
    compararSeccionVerificar5();

    //seccion 6
    compararSeccionVerificar6(ficha1, ficha2);

    //seccion 7
    compararSeccionVerificar7(ficha1, ficha2);

    //seccion 8
    compararSeccionVerificar8(ficha1, ficha2);

    //seccion 9
    comprobarSeccionVerificar9(ficha1, ficha2);

    //seccion 10
    comprobarSeccionVerificar10(ficha1, ficha2);

    //seccion 11
    comprobarSeccionVerificar11();

    //seccion 12
    comprobarSeccionVerificar12(ficha1, ficha2);

    //seccion 13
    comprobarSeccionVerificar13();

    //seccion 14
    comprobarSeccionVerificar14(ficha1, ficha2);
    comprobarSeccionVerificar14Cabeza(ficha1, ficha2);

}


// coparador para la seccion 1
function compararSeccionVerificar1(ficha1, ficha2) {
    contadorSeccion1V = 0;
    if (ficha1.nombreEntidad != ficha2.nombreEntidad) {
        contadorSeccion1V++;

        $('#rowNombreEntidadV1').attr('style', 'background-color:#FF0000')
        $('#rowNombreEntidadV2').attr('style', 'background-color:#00FF00')
    }

    if (ficha1.nombreProyecto != ficha2.nombreProyecto) {
        contadorSeccion1V++;

        $('#rowNombreProyV1').attr('style', 'background-color:#FF0000')
        $('#rowNombreProyV2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.version != ficha2.version) {
        contadorSeccion1V++;

        $('#rowVersionV1').attr('style', 'background-color:#FF0000')
        $('#rowVersionV2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.nombrePoai != ficha2.nombrePoai) {
        contadorSeccion1V++;

        $('#rowNombrePOAIV1').attr('style', 'background-color:#FF0000')
        $('#rowNombrePOAIV2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.stringBancoProyecto != ficha2.stringBancoProyecto) {
        contadorSeccion1V++;

        $('#rowSbancoV1').attr('style', 'background-color:#FF0000')
        $('#rowSbancoV2').attr('style', 'background-color:#00FF00')


    }

    if (ficha1.stringLsEstado != ficha2.stringLsEstado || ficha1.fechaEstado != ficha2.fechaEstado) {
        contadorSeccion1V++;

        $('#rowEstadoV1').attr('style', 'background-color:#FF0000')
        $('#rowEstadoV2').attr('style', 'background-color:#00FF00')

    }

    if (ficha1.stringstipoProy != ficha2.stringstipoProy) {
        contadorSeccion1V++;

        $('#rowTipoProyV1').attr('style', 'background-color:#FF0000')
        $('#rowTipoProyV2').attr('style', 'background-color:#00FF00')
    }

    if (ficha1.stringLsEtapa != ficha2.stringLsEtapa) {
        contadorSeccion1V++;

        $('#rowEtapaV1').attr('style', 'background-color:#FF0000')
        $('#rowEtapaV2').attr('style', 'background-color:#00FF00')
    }

    if (contadorSeccion1V == 0) {

        $('#seccionIdentiProyectoV1').hide();
        $('#seccionIdentiProyectoV2').hide();

    }

}

// coparador para la seccion 2
function compararSeccionVerificar2(ficha1, ficha2) {
    contadorSeccion2V = 0;

    if (ficha1.stringPlanDesarrolloDistrital != ficha2.stringPlanDesarrolloDistrital) {
        contadorSeccion2V++;
        $('#rowpandesarrolloV1').addClass('seleccionadoFE1');
        $('#rowpandesarrolloV2').addClass('seleccionadoFE2');
    }


    if ($('#EjeEstrateEBI2M').html() != $('#EjeEstrateEBI1M').html()) {
        contadorSeccion2V++;
        $('#rowEjesEstrategicosV1').addClass('seleccionadoFE1');
        $('#rowEjesEstrategicosV2').addClass('seleccionadoFE2');

    }
    if ($('#ejeProyectoEBI22').html() != $('#EjeEstrateEBI11').html()) {
        contadorSeccion2V++;
        $('#rowEjesEstrategicosV11').addClass('seleccionadoFE1');
        $('#rowEjesEstrategicosV22').addClass('seleccionadoFE2');
    }

    if ($('#ProgramaEBI2M').html() != $('#ProgramaEBI1M').html()) {
        contadorSeccion2V++;
        $('#rowProgramaV1').addClass('seleccionadoFE1');
        $('#rowProgramaV2').addClass('seleccionadoFE2');

    }

    if ($('#politicaProyectoEBI2M').html() != $('#PoliticaPEBI1M').html()) {
        contadorSeccion2V++;
        $('#rowPoliticasV1').addClass('seleccionadoFE1');
        $('#rowPoliticasV2').addClass('seleccionadoFE2');
    }

    if ($('#nombrePotProyectoEBI2M').html() != $('#PotEBI1M').html()) {
        contadorSeccion2V++;
        $('#rowPotV1').addClass('seleccionadoFE1');
        $('#rowPotV2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion2V == 0) {
        $('#seccionClasificacionDelProyectoV1').hide();
        $('#seccionClasificacionDelProyectoV2').hide();
    }


}

// comparador seccion 3
function compararSeccionVerificar3() {
    contadorSeccion3V = 0;
    if ($('#aporteCiudadanoFEBI2M').html() != $('#aporteCiudadanoFEBI1M').html()) {
        contadorSeccion3V++;
        $('#rowAporte1M').addClass('seleccionadoFE1');
        $('#rowAporte2M').addClass('seleccionadoFE2');
    }

    if (contadorSeccion3V == 0) {

        $('#seccionParticipacionV1').hide();
        $('#seccionParticipacionV2').hide();
    }
}

// comparador de la seccion 4
function compararSeccionVerificar4() {
    contadorSeccion4V = 0;

    if ($('#antecedenteFEBI2').html() != $('#antecedenteFEBI1').html()) {

        contadorSeccion4V++;
        $('#rowAntecedentesV1').addClass('seleccionadoFE1');
        $('#rowAntecedentesV2').addClass('seleccionadoFE2');

    }

    if ($('#situacionFEBI2').html() != $('#situacionFEBI1').html()) {
        contadorSeccion4V++;
        $('#rowSituacionActualV1').addClass('seleccionadoFE1');
        $('#rowSituacionActualV2').addClass('seleccionadoFE2');

    }

    if ($('#descripcionUniversoFEBI2').html() != $('#descripcionUniversoFEBI1').html()) {
        contadorSeccion4V++;
        $('#rowDescuniversoV1').addClass('seleccionadoFE1');
        $('#rowDescuniversoV2').addClass('seleccionadoFE2');
    }

    if ($('#cuantificacionEBI2').html() != $('#cuantificacionEBI1').html()) {
        contadorSeccion4V++;
        $('#rowCuantiUniveV1').addClass('seleccionadoFE1');
        $('#rowCuantiUniveV2').addClass('seleccionadoFE2');
    }

    if ($('#cuantificacionEBI1').html() != $('#cuantificacionEBI2').html()) {
        contadorSeccion4V++;
        $('#rowCuantiUniveV1').addClass('seleccionadoFE1');
        $('#rowCuantiUniveV2').addClass('seleccionadoFE2');
    }

    if ($('#localizacionEBI2').html() != $('#localizacionEBI1').html()) {
        contadorSeccion4V++;
        $('#localizaUniversoV1').addClass('seleccionadoFE1');
        $('#localizaUniversoV2').addClass('seleccionadoFE2');
    }

    if ($('#uplEBI2').html() != $('#uplEBI1').html()) {
        contadorSeccion4V++;
        $('#uplV1').addClass('seleccionadoFE1');
        $('#uplV2').addClass('seleccionadoFE2');
    }

    if ($('#fechaIncorporacionEBI2').html() != $('#fechaIncorporacionEBI1').html()) {
        contadorSeccion4V++;
        $('#rowFechaArbolV1').addClass('seleccionadoFE1');
        $('#rowFechaArbolV2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion4V == 0) {
        $('#seccionIdProblemaV1').hide();
        $('#seccionIdProblemaV2').hide();
    }

}

// comparador para la seccion 5
function compararSeccionVerificar5() {
    contadorSeccion5V = 0;
    if ($('#descripcionFEBI2').html() != $('#descripcionFEBI1').html()) {
        contadorSeccion5V++;
        $('#rowDescrProyV1').addClass('seleccionadoFE1');
        $('#rowDescrProyV2').addClass('seleccionadoFE2');
    }

    if (contadorSeccion5V == 0) {

        $('#seccionDescProblemaV1').hide();
        $('#seccionDescProblemaV2').hide();

    }

}

// comparador para la seccion 6
function compararSeccionVerificar6(ficha1, ficha2) {
    contadorSeccion6V = 0;
    if ($('#generalObjetivoFEBI2M').html() != $('#generalObjetivoFEBI1M').html()) {
        contadorSeccion6V++;
        $('#rowObjEspacV1').addClass('seleccionadoFE1');
        $('#rowObjEspacV2').addClass('seleccionadoFE2');
    }

    // validar lista objetivos especificos
    validarObjetivosEspecificos(ficha1, ficha2);
    validarObjetivosEspecificos2(ficha1, ficha2);
    // validar metas de plan de desarrollo vigente
    validarMetasPddVigente(ficha1, ficha2);

    validarObjEspecificosCadenaValor(ficha1, ficha2);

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

    if(contadorSeccion6V==0){
        $('#seccionCadenaDeValorV1').hide();
        $('#seccionCadenaDeValorV2').hide();
    }

}

function validarCadenaDeValor(posicion,ficha1,ficha2){

    for (let i = 0; i < ficha1.length; i++) {
        let bandera1 = false;
        for (let j = 0; j < ficha2.length; j++) {
            if (($(`#actividad${posicion}idEspecificos4${i}1`).html() == $(`#actividad${posicion}idEspecificos3${j}1`).html()) &&
                ($(`#actividad${posicion}idEspecificos4${i}2`).html() == $(`#actividad${posicion}idEspecificos3${j}2`).html())) {
                bandera1 = true;
            }
        }
        if (bandera1 == false) {
            $(`#actividad${posicion}idEspecificos4${i}1`).children().addClass('seleccionadoFE1');
            $(`#actividad${posicion}idEspecificos4${i}2`).children().addClass('seleccionadoFE1');
            contadorSeccion6++;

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
            $(`#actividad${posicion}idEspecificos3${i}1`).children().addClass('seleccionadoFE2');
            $(`#actividad${posicion}idEspecificos3${i}2`).children().addClass('seleccionadoFE2');
            contadorSeccion6++;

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
            contadorSeccion6++;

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
            contadorSeccion6++;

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
            contadorSeccion6V++;
            $(`#EspecifidEspecificos4${i}1`).addClass('seleccionadoFE1');
            $(`#EspecifidEspecificos4${i}2`).addClass('seleccionadoFE1');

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
            contadorSeccion6V++;
            $(`#EspecifidEspecificos3${i}1`).addClass('seleccionadoFE2');
            $(`#EspecifidEspecificos3${i}2`).addClass('seleccionadoFE2');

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
            contadorSeccion6V++;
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
            contadorSeccion6V++;
            $(`#EspecifidEspecificos2${i}1`).addClass('seleccionadoFE2');
            $(`#EspecifidEspecificos2${i}2`).addClass('seleccionadoFE2');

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
            contadorSeccion6V++;
            $(`#metaProidEspecificos4${i}1`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos4${i}2`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos4${i}3`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos4${i}4`).addClass('seleccionadoFE1');
            $(`#metaProidEspecificos4${i}5`).addClass('seleccionadoFE1');
        }


    }

    for (let i = 0; i < ficha2.listaPddMetaProductoDTOMetasPDDvigente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha1.listaPddMetaProductoDTOMetasPDDvigente.length; j++) {


            if (($(`#metaProidEspecificos4${j}1`).html() == $(`#metaProidEspecificos3${i}1`).html()) &&
                ($(`#metaProidEspecificos4${j}2`).html() == $(`#metaProidEspecificos3${i}2`).html()) &&
                ($(`#metaProidEspecificos4${j}3`).html() == $(`#metaProidEspecificos3${i}3`).html()) &&
                ($(`#metaProidEspecificos4${j}4`).html() == $(`#metaProidEspecificos3${i}4`).html()) &&
                ($(`#metaProidEspecificos4${j}5`).html() == $(`#metaProidEspecificos3${i}5`).html())) {
                bandera1 = true;
            }

        }
        if(bandera1==false){
            contadorSeccion6V++;
            $(`#metaProidEspecificos3${i}1`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos3${i}2`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos3${i}3`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos3${i}4`).addClass('seleccionadoFE2');
            $(`#metaProidEspecificos3${i}5`).addClass('seleccionadoFE2');
        }


    }

}

// validadir de objetivos especificos por cadena de valore
function validarObjEspecificosCadenaValor(ficha1, ficha2) {
    for (let i =0; i<ficha1.listaBpProyInvEspecifCadenaValor.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha2.listaBpProyInvEspecifCadenaValor.length; j++){
            if($(`#objEspecificosCadenaValoridEspecificos4${i}1`).html() == $(`#objEspecificosCadenaValoridEspecificos3${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#objEspecificosCadenaValoridEspecificos3${i}1`).addClass('seleccionadoFE2');
        }
    }
    for (let i =0; i<ficha2.listaBpProyInvEspecifCadenaValor.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha1.listaBpProyInvEspecifCadenaValor.length; j++){
            if($(`#objEspecificosCadenaValoridEspecificos4${i}1`).html() == $(`#objEspecificosCadenaValoridEspecificos3${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#objEspecificosCadenaValoridEspecificos4${i}1`).addClass('seleccionadoFE1');
        }
    }



    for (let i =0; i<ficha1.listaBpProyInvEspecifCadenaValor.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha2.listaBpProyInvEspecifCadenaValor.length; j++){
            if($(`#objEspecificosCadenaValoridEspecificos2${i}1`).html() == $(`#objEspecificosCadenaValoridEspecificos1${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#objEspecificosCadenaValoridEspecificos1${i}1`).addClass('seleccionadoFE1');
        }
    }
    for (let i =0; i<ficha2.listaBpProyInvEspecifCadenaValor.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha1.listaBpProyInvEspecifCadenaValor.length; j++){
            if($(`#objEspecificosCadenaValoridEspecificos2${i}1`).html() == $(`#objEspecificosCadenaValoridEspecificos1${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#objEspecificosCadenaValoridEspecificos2${i}1`).addClass('seleccionadoFE2');
        }
    }
}

//Valida las metas de plan de desarrollo a medida que recorre la cadena de valor
function validarMetaPlanDesarrolloCadenaValor(posicion,ficha1, ficha2){
    for (let i =0; i<ficha1.listaBpProyInvMetaPlanAsociados.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha2.listaBpProyInvMetaPlanAsociados.length; j++){
            if($(`#metaPlanCadenaValor${posicion}idEspecificos4${i}1`).html() == $(`#metaPlanCadenaValor${posicion}idEspecificos3${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#metaPlanCadenaValor${posicion}idEspecificos3${i}1`).addClass('seleccionadoFE2');
        }
    }
    for (let i =0; i<ficha2.listaBpProyInvMetaPlanAsociados.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha1.listaBpProyInvMetaPlanAsociados.length; j++){
            if($(`#metaPlanCadenaValor${posicion}idEspecificos4${i}1`).html() == $(`#metaPlanCadenaValor${posicion}idEspecificos3${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#metaPlanCadenaValor${posicion}idEspecificos4${i}1`).addClass('seleccionadoFE1');
        }
    }



    for (let i =0; i<ficha1.listaBpProyInvMetaPlanAsociados.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha2.listaBpProyInvMetaPlanAsociados.length; j++){
            if($(`#metaPlanCadenaValor${posicion}idEspecificos2${i}1`).html() == $(`#metaPlanCadenaValor${posicion}idEspecificos1${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#metaPlanCadenaValor${posicion}idEspecificos1${i}1`).addClass('seleccionadoFE1');
        }
    }
    for (let i =0; i<ficha2.listaBpProyInvMetaPlanAsociados.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha1.listaBpProyInvMetaPlanAsociados.length; j++){
            if($(`#metaPlanCadenaValor${posicion}idEspecificos2${i}1`).html() == $(`#metaPlanCadenaValor${posicion}idEspecificos1${j}1`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#metaPlanCadenaValor${posicion}idEspecificos2${i}1`).addClass('seleccionadoFE2');
        }
    }
}

//Valida los productos MGA a medida que recorre la cadena de valor
function validarProductoCadenaValor(posicion,ficha1, ficha2) {
    for (let i =0; i<ficha1.listaBpProyInvProducto.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha2.listaBpProyInvProducto.length; j++){
            if($(`#productoCadenaValor${posicion}idEspecificos4${i}1`).html() == $(`#productoCadenaValor${posicion}idEspecificos3${j}1`).html()
                && $(`#productoCadenaValor${posicion}idEspecificos4${i}2`).html() == $(`#productoCadenaValor${posicion}idEspecificos3${j}2`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#productoCadenaValor${posicion}idEspecificos3${i}1`).addClass('seleccionadoFE2');
            $(`#productoCadenaValor${posicion}idEspecificos3${i}2`).addClass('seleccionadoFE2');
        }
    }
    for (let i =0; i<ficha2.listaBpProyInvProducto.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha1.listaBpProyInvProducto.length; j++){
            if($(`#productoCadenaValor${posicion}idEspecificos4${i}1`).html() == $(`#productoCadenaValor${posicion}idEspecificos3${j}1`).html()
                && $(`#productoCadenaValor${posicion}idEspecificos4${i}2`).html() == $(`#productoCadenaValor${posicion}idEspecificos3${j}2`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#productoCadenaValor${posicion}idEspecificos4${i}1`).addClass('seleccionadoFE1');
            $(`#productoCadenaValor${posicion}idEspecificos4${i}2`).addClass('seleccionadoFE1');
        }
    }



    for (let i =0; i<ficha1.listaBpProyInvProducto.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha2.listaBpProyInvProducto.length; j++){
            if($(`#productoCadenaValor${posicion}idEspecificos2${i}1`).html() == $(`#productoCadenaValor${posicion}idEspecificos1${j}1`).html()
                && $(`#productoCadenaValor${posicion}idEspecificos2${i}2`).html() == $(`#productoCadenaValor${posicion}idEspecificos1${j}2`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#productoCadenaValor${posicion}idEspecificos1${i}1`).addClass('seleccionadoFE1');
            $(`#productoCadenaValor${posicion}idEspecificos1${i}2`).addClass('seleccionadoFE1');
        }
    }
    for (let i =0; i<ficha2.listaBpProyInvProducto.length; i++){
        let bandera1 = false;
        for (let j =0; j<ficha1.listaBpProyInvProducto.length; j++){
            if($(`#productoCadenaValor${posicion}idEspecificos2${i}1`).html() == $(`#productoCadenaValor${posicion}idEspecificos1${j}1`).html()
                && $(`#productoCadenaValor${posicion}idEspecificos2${i}2`).html() == $(`#productoCadenaValor${posicion}idEspecificos1${j}2`).html()){
                bandera1 = true;
            }
        }
        if (!bandera1) {
            $(`#productoCadenaValor${posicion}idEspecificos2${i}1`).addClass('seleccionadoFE2');
            $(`#productoCadenaValor${posicion}idEspecificos2${i}2`).addClass('seleccionadoFE2');
        }
    }
}


// comparador para la seccion 7
function compararSeccionVerificar7(ficha1, ficha2){
    contadorSeccion7V=0;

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
            contadorSeccion7V++;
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
            contadorSeccion7V++;
            $(`#fuenteclaseFuentes2${i}1`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes2${i}2`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes2${i}3`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes2${i}4`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes2${i}5`).addClass('seleccionadoFE2')
            $(`#fuenteclaseFuentes2${i}6`).addClass('seleccionadoFE2')

        }

    }

    if(contadorSeccion7V==0){
        $('#seccionFunetesV1').hide();
        $('#seccionFunetesV2').hide();

    }

}

// validador de seccion8
function compararSeccionVerificar8(ficha1, ficha2){

    contadorSeccion8V=0;

    // validar tabla de componentes 
    validarTablaComponentesVerificador(ficha1, ficha2);

    // validar ejecutados en anios anteriores
    validarTablaAniosAnteriores(ficha1, ficha2);

    // validar anios posteriores
    validarTablaAniosPosteriores(ficha1, ficha2);

    // validar vigencias futuras
    validarTablaVigenciasFuturas(ficha1, ficha2);

    if(contadorSeccion8V==0){

        $('#seccionComponentesDeInversionV1').hide();
        $('#seccionComponentesDeInversionV2').hide();

    }

}

// validador seccion 9
function comprobarSeccionVerificar9(ficha1, ficha2){
    contadorSeccion9V=0;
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
            contadorSeccion9V++;
            $(`#PoblaclasePoblacion3${i}1`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion3${i}2`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion3${i}3`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion1${i}1`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion1${i}2`).addClass('seleccionadoFE1');
            $(`#PoblaclasePoblacion1${i}3`).addClass('seleccionadoFE1');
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
            contadorSeccion9V++;
            $(`#PoblaclasePoblacion4${i}1`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion4${i}2`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion4${i}3`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion2${i}1`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion2${i}2`).addClass('seleccionadoFE2');
            $(`#PoblaclasePoblacion2${i}3`).addClass('seleccionadoFE2');
        }
    }

    if(contadorSeccion9V==0){

        $('#seccionPoblacionObjV1').hide();
        $('#seccionPoblacionObjV2').hide();

    }

}

// validador seccion 10
function comprobarSeccionVerificar10(ficha1, ficha2){
    contadorSeccion10V=0;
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
            contadorSeccion10V++;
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
            contadorSeccion10V++;
            $(`#UbiclaseUbicacion4${i}1`).addClass('seleccionadoFE2');
            $(`#UbiclaseUbicacion4${i}2`).addClass('seleccionadoFE2');
            $(`#UbiclaseUbicacion2${i}1`).addClass('seleccionadoFE2');
            $(`#UbiclaseUbicacion2${i}2`).addClass('seleccionadoFE2');
        }
    }

    if(contadorSeccion10V==0){

        $('#seccionUbicacionM1').hide();
        $('#seccionUbicacionM2').hide();

    }

}

// validador seccion 11
function comprobarSeccionVerificar11(){
    contadorSeccion11V=0;

    if($('#nombreGerenteFEBI2M').html() != $('#nombreGerenteFEBI1M').html()){
        contadorSeccion11V++;
        $('#rowNombreGV1').addClass('seleccionadoFE1');
        $('#rowNombreGV2').addClass('seleccionadoFE2');

    }
    if($('#correoGerenteFEBI2M').html() != $('#correoGerenteFEBI1M').html()){
        contadorSeccion11V++;
        $('#CorreoGV1').addClass('seleccionadoFE1');
        $('#CorreoGV2').addClass('seleccionadoFE2');

    }
    if($('#telefonoGerenteFEBI2M').html() != $('#telefonoGerenteFEBI1M').html()){
        contadorSeccion11V++;
        $('#telefonoGV1').addClass('seleccionadoFE1');
        $('#telefonoGV2').addClass('seleccionadoFE2');

    }
    if($('#cargoGerenteFEBI2M').html() != $('#cargoGerenteFEBI1M').html()){
        contadorSeccion11V++;
        $('#CargoGV1').addClass('seleccionadoFE1');
        $('#CargoGV2').addClass('seleccionadoFE2');

    }
    if($('#areaGerenteFEBI2M').html() != $('#areaGerenteFEBI1M').html()){
        contadorSeccion11V++;
        $('#AreaGV1').addClass('seleccionadoFE1');
        $('#AreaGV2').addClass('seleccionadoFE2');

    }
    if($('#fechaGerenteFEBI2M').html() != $('#fechaGerenteFEBI1M').html()){
        contadorSeccion11V++;
        $('#FechaGV1').addClass('seleccionadoFE1');
        $('#FechaGV2').addClass('seleccionadoFE2');

    }

    if($('#nombreGerenteFEBI2').html() != $('#nombreGerenteFEBI1').html()){
        contadorSeccion11V++;
        $('#rowNombreGV1').addClass('seleccionadoFE1');
        $('#rowNombreGV2').addClass('seleccionadoFE2');

    }
    if($('#correoGerenteFEBI2').html() != $('#correoGerenteFEBI1').html()){
        contadorSeccion11V++;
        $('#CorreoGV1').addClass('seleccionadoFE1');
        $('#CorreoGV2').addClass('seleccionadoFE2');

    }
    if($('#telefonoGerenteFEBI2').html() != $('#telefonoGerenteFEBI1').html()){
        contadorSeccion11V++;
        $('#telefonoGV1').addClass('seleccionadoFE1');
        $('#telefonoGV2').addClass('seleccionadoFE2');

    }
    if($('#cargoGerenteFEBI2').html() != $('#cargoGerenteFEBI1').html()){
        contadorSeccion11V++;
        $('#CargoGV1').addClass('seleccionadoFE1');
        $('#CargoGV2').addClass('seleccionadoFE2');

    }
    if($('#areaGerenteFEBI2').html() != $('#areaGerenteFEBI1').html()){
        contadorSeccion11V++;
        $('#AreaGV1').addClass('seleccionadoFE1');
        $('#AreaGV2').addClass('seleccionadoFE2');

    }
    if($('#fechaGerenteFEBI2').html() != $('#fechaGerenteFEBI1').html()){
        contadorSeccion11V++;
        $('#FechaGV1').addClass('seleccionadoFE1');
        $('#FechaGV2').addClass('seleccionadoFE2');

    }

    if(contadorSeccion11V==0){

        $('#seccionGerenteV1').hide();
        $('#seccionGerenteV2').hide();

    }

}

// validador seccion 12
function comprobarSeccionVerificar12(ficha1, ficha2){
    contadorSeccion12V=0;
    if($("#nombreArchFormEBI2").html() !== $('#nombreArchFormEBI1').html()){
        contadorSeccion12++;
        $('#archivoFormulacionV1').addClass('seleccionadoFE1');
        $('#archivoFormulacionV2').addClass('seleccionadoFE2');
    }
    if($('#fechaCargueFormEBI2').html() !== $('#fechaCargueFormEBI1').html()){
        contadorSeccion12++;
        $('#fechaArchivoFormulacionV1').addClass('seleccionadoFE1');
        $('#fechaArchivoFormulacionV2').addClass('seleccionadoFE2');
    }
    if(ficha1.listaBpProyInvFileEstudio != null && ficha2.listaBpProyInvFileEstudio!=null){
        for (let i = 0; i < ficha1.listaBpProyInvFileEstudio.length; i++) {
            let bandera1 = false;
            for (let j = 0; j < ficha2.listaBpProyInvFileEstudio.length; j++) {


                if (($(`#formulacclaseFormulacion3${i}2`).html() == $(`#formulacclaseFormulacion4${j}2`).html()) &&
                    ($(`#formulacclaseFormulacion3${i}3`).html() == $(`#formulacclaseFormulacion4${j}3`).html()) &&
                    ($(`#formulacclaseFormulacion3${i}4`).html() == $(`#formulacclaseFormulacion4${j}4`).html()) &&
                    ($(`#formulacclaseFormulacion3${i}5`).html() == $(`#formulacclaseFormulacion4${j}5`).html())) {

                    bandera1 = true;

                }
            }
            if (bandera1 == false) {
                contadorSeccion12V++;
                $(`#formulacclaseFormulacion3${i}1`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion3${i}2`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion3${i}3`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion3${i}4`).addClass('seleccionadoFE1');
                $(`#formulacclaseFormulacion3${i}5`).addClass('seleccionadoFE1');
            }
        }

        for (let i = 0; i < ficha2.listaBpProyInvFileEstudio.length; i++) {
            let bandera1 = false;
            for (let j = 0; j < ficha1.listaBpProyInvFileEstudio.length; j++) {


                if (($(`#formulacclaseFormulacion3${j}2`).html() == $(`#formulacclaseFormulacion4${i}2`).html()) &&
                    ($(`#formulacclaseFormulacion3${j}3`).html() == $(`#formulacclaseFormulacion4${i}3`).html()) &&
                    ($(`#formulacclaseFormulacion3${j}4`).html() == $(`#formulacclaseFormulacion4${i}4`).html()) &&
                    ($(`#formulacclaseFormulacion3${j}5`).html() == $(`#formulacclaseFormulacion4${i}5`).html())) {
                    bandera1 = true;
                }

            }
            if (bandera1 == false) {
                contadorSeccion12V++;
                $(`#formulacclaseFormulacion4${i}1`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion4${i}2`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion4${i}3`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion4${i}4`).addClass('seleccionadoFE2');
                $(`#formulacclaseFormulacion4${i}5`).addClass('seleccionadoFE2');
            }
        }

        if(contadorSeccion12V==0){

            $('#seccionFormulacionV1').hide();
            $('#seccionFormulacionV2').hide();

        }
    }

}

// validador seccion 13
function comprobarSeccionVerificar13(){

    contadorSeccion13V = 0;

    if($('#observacionesRegFEBI2M').html() != $('#observacionesRegFEBI1M').html()){
        contadorSeccion13V++;

        $('#rowObservaM1').addClass('seleccionadoFE1');
        $('#rowObservaM2').addClass('seleccionadoFE2');

    }

    if($('#observacionesRegFEBI1').html() != $('#observacionesRegFEBI2').html()){
        contadorSeccion13V++;

        $('#rowObservaV1').addClass('seleccionadoFE1');
        $('#rowObservaV2').addClass('seleccionadoFE2');

    }

    if(contadorSeccion13V==0){

        $('#seccionObservacionesV2').hide();
        $('#seccionObservacionesV1').hide();

    }


}

// validador seccion 14
function comprobarSeccionVerificar14(ficha1, ficha2){
    contadorSeccion14V=0;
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
                contadorSeccion14V++;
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
                contadorSeccion14V++;
                $(`#preguVclaseViablidad4${i}1`).addClass('seleccionadoFE2');
                $(`#preguVclaseViablidad4${i}2`).addClass('seleccionadoFE2');
                $(`#preguVclaseViablidad4${i}3`).addClass('seleccionadoFE2');
            }
        }


        if($('#susten1claseViablidad4').html() != $('#susten1claseViablidad3').html()){
            contadorSeccion14V++;
            $(`#susten1claseViablidad3`).addClass('seleccionadoFE1');
            $(`#susten1claseViablidad4`).addClass('seleccionadoFE2');
        }

        if($('#susten1claseViablidad1').html() != $('#susten1claseViablidad2').html()){
            contadorSeccion14V++;
            $(`#susten1claseViablidad1`).addClass('seleccionadoFE1');
            $(`#susten1claseViablidad2`).addClass('seleccionadoFE2');
        }

        if($('#observclaseViablidad4').html() != $('#observclaseViablidad3').html()){
            contadorSeccion14V++;
            $(`#observclaseViablidad3`).addClass('seleccionadoFE1');
            $(`#observclaseViablidad4`).addClass('seleccionadoFE2');
        }

        if($('#observclaseViablidad1').html() != $('#observclaseViablidad2').html()){
            contadorSeccion14V++;
            $(`#observclaseViablidad1`).addClass('seleccionadoFE1');
            $(`#observclaseViablidad2`).addClass('seleccionadoFE2');
        }


        if($('#nombreViabilidadEBI1M').html() != $('#nombreViabilidadEBI2M').html()){
            contadorSeccion14V++;
            $(`#rowNombre2G1M`).addClass('seleccionadoFE1');
            $(`#rowNombre2G2M`).addClass('seleccionadoFE2');


        }
        if($('#correoViabilidadEBI1M').html() != $('#correoViabilidadEBI2M').html()){
            contadorSeccion14V++;
            $(`#rowCorreo2G1M`).addClass('seleccionadoFE1');
            $(`#rowCorreo2G2M`).addClass('seleccionadoFE2');


        }
        if($('#telefonoTelefonoEBI1M').html() != $('#telefonoTelefonoEBI2M').html()){
            contadorSeccion14V++;
            $(`#rowTelefono2G1M`).addClass('seleccionadoFE1');
            $(`#rowTelefono2G2M`).addClass('seleccionadoFE2');


        }
        if($('#cargoViabiliadEBI1M').html() != $('#cargoViabiliadEBI2M').html()){
            contadorSeccion14V++;
            $(`#rowCargo2G1M`).addClass('seleccionadoFE1');
            $(`#rowCargo2G2M`).addClass('seleccionadoFE2');


        }
        if($('#areaViabilidadEBI1M').html() != $('#areaViabilidadEBI2M').html()){
            contadorSeccion14V++;
            $(`#rowArea2G1M`).addClass('seleccionadoFE1');
            $(`#rowArea2G2M`).addClass('seleccionadoFE2');


        }
        if($('#fechaViabilidadEBI1M').html() != $('#fechaViabilidadEBI2M').html()){
            contadorSeccion14V++;
            $(`#rowFecha2G1M`).addClass('seleccionadoFE1');
            $(`#rowFecha2G2M`).addClass('seleccionadoFE2');


        }

        if($('#nombreViabilidadEBI1').html() != $('#nombreViabilidadEBI2').html()){
            contadorSeccion14V++;
            $(`#rowNombre2G1`).addClass('seleccionadoFE1');
            $(`#rowNombre2G2`).addClass('seleccionadoFE2');


        }
        if($('#correoViabilidadEBI1').html() != $('#correoViabilidadEBI2').html()){
            contadorSeccion14V++;
            $(`#rowCorreo2G1`).addClass('seleccionadoFE1');
            $(`#rowCorreo2G2`).addClass('seleccionadoFE2');


        }
        if($('#telefonoTelefonoEBI1').html() != $('#telefonoTelefonoEBI2').html()){
            contadorSeccion14V++;
            $(`#rowTelefono2G1`).addClass('seleccionadoFE1');
            $(`#rowTelefono2G2`).addClass('seleccionadoFE2');


        }
        if($('#cargoViabiliadEBI1').html() != $('#cargoViabiliadEBI2').html()){
            contadorSeccion14V++;
            $(`#rowCargo2G1`).addClass('seleccionadoFE1');
            $(`#rowCargo2G2`).addClass('seleccionadoFE2');


        }
        if($('#areaViabilidadEBI1').html() != $('#areaViabilidadEBI2').html()){
            contadorSeccion14V++;
            $(`#rowArea2G1`).addClass('seleccionadoFE1');
            $(`#rowArea2G2`).addClass('seleccionadoFE2');


        }
        if($('#fechaViabilidadEBI1').html() != $('#fechaViabilidadEBI2').html()){
            contadorSeccion14V++;
            $(`#rowFecha2G1`).addClass('seleccionadoFE1');
            $(`#rowFecha2G2`).addClass('seleccionadoFE2');


        }

    }


}

// validacion seccion 14 cabeza
function comprobarSeccionVerificar14Cabeza (ficha1, ficha2){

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
                contadorSeccion14V++;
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
                contadorSeccion14V++;


                $(`#preguVclaseViabilidadCabeza4${i}1`).addClass('seleccionadoFE2');
                $(`#preguVclaseViabilidadCabeza4${i}2`).addClass('seleccionadoFE2');
                $(`#preguVclaseViabilidadCabeza4${i}3`).addClass('seleccionadoFE2');
            }
        }



        if($('#susten1claseViabilidadCabeza2').html() != $('#susten1claseViabilidadCabeza4').html()){
            contadorSeccion14V++;
            $(`#susten1claseViabilidadCabeza2`).addClass('seleccionadoFE1');
            $(`#susten1claseViabilidadCabeza4`).addClass('seleccionadoFE2');
        }

        if($('#observclaseViabilidadCabeza2').html() != $('#observclaseViabilidadCabeza4').html()){
            contadorSeccion14V++;
            $(`#observclaseViabilidadCabeza2`).addClass('seleccionadoFE1');
            $(`#observclaseViabilidadCabeza4`).addClass('seleccionadoFE2');
        }


        if($('#nombreViabilidadEBI1CM').html() != $('#nombreViabilidadEBI2CM').html()){
            contadorSeccion14V++;
            $(`#rowNombre1G1MC`).addClass('seleccionadoFE1');
            $(`#rowNombre2G1MC`).addClass('seleccionadoFE2');


        }
        if($('#correoViabilidadEBI1CM').html() != $('#correoViabilidadEBI2CM').html()){
            contadorSeccion14V++;
            $(`#rowCorreo1G1MC`).addClass('seleccionadoFE1');
            $(`#rowCorreo2G1MC`).addClass('seleccionadoFE2');


        }
        if($('#telefonoTelefonoEBI1CM').html() != $('#telefonoTelefonoEBI2CM').html()){
            contadorSeccion14V++;
            $(`#rowTelefono1G1MC`).addClass('seleccionadoFE1');
            $(`#rowTelefono2G1MC`).addClass('seleccionadoFE2');


        }
        if($('#cargoViabiliadEBI2CM').html() != $('#cargoViabiliadEBI1CM').html()){
            contadorSeccion14V++;
            $(`#rowCargo1G1MC`).addClass('seleccionadoFE1');
            $(`#rowCargo2G1MC`).addClass('seleccionadoFE2');


        }
        if($('#areaViabilidadEBI2CM').html() != $('#areaViabilidadEBI1CM').html()){
            contadorSeccion14V++;
            $(`#rowArea1G1MC`).addClass('seleccionadoFE1');
            $(`#rowArea2G1MC`).addClass('seleccionadoFE2');


        }
        if($('#fechaViabilidadEBI2CM').html() != $('#fechaViabilidadEBI1CM').html()){
            contadorSeccion14V++;
            $(`#rowFecha1G1MC`).addClass('seleccionadoFE1');
            $(`#rowFecha2G1MC`).addClass('seleccionadoFE2');


        }

        if(contadorSeccion14V==0){
            $(`#seccionViabilidadM1`).hide()
            $(`#seccionViabilidadM2`).hide()

        }
    }
}

function  validarTablaComponentesVerificador(ficha1, ficha2){

    for (let i = 0; i < ficha1.listBpProyInvComponente.length; i++) {
        let bandera1 = false;
        for (let j = i; j < ficha2.listBpProyInvComponente.length; j++) {

            if (($(`#compclaseComponentes2${i}1`).html() == $(`#compclaseComponentes3${j}1`).html()) &&
                ($(`#compclaseComponentes2${i}2`).html() == $(`#compclaseComponentes3${j}2`).html()) &&
                ($(`#compclaseComponentes2${i}3`).html() == $(`#compclaseComponentes3${j}3`).html()) &&
                ($(`#compclaseComponentes2${i}4`).html() == $(`#compclaseComponentes3${j}4`).html()) &&
                ($(`#compclaseComponentes2${i}5`).html() == $(`#compclaseComponentes3${j}5`).html()) &&
                ($(`#compclaseComponentes2${i}6`).html() == $(`#compclaseComponentes3${j}6`).html())) {
                bandera1 = true;

            }
        }
        if(bandera1==false){

            contadorSeccion8++;
            $(`#compclaseComponentes2${i}1`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes2${i}2`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes2${i}3`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes2${i}4`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes2${i}5`).addClass('seleccionadoFE1');
            $(`#compclaseComponentes2${i}6`).addClass('seleccionadoFE1');

        }
    }

    for (let i = 0; i < ficha2.listBpProyInvComponente.length; i++) {
        let bandera1 = false;

        for (let j = i; j < ficha1.listBpProyInvComponente.length; j++) {

            if (($(`#compclaseComponentes2${j}1`).html() == $(`#compclaseComponentes3${i}1`).html()) &&
                ($(`#compclaseComponentes2${j}2`).html() == $(`#compclaseComponentes3${i}2`).html()) &&
                ($(`#compclaseComponentes2${j}3`).html() == $(`#compclaseComponentes3${i}3`).html()) &&
                ($(`#compclaseComponentes2${j}4`).html() == $(`#compclaseComponentes3${i}4`).html()) &&
                ($(`#compclaseComponentes2${j}5`).html() == $(`#compclaseComponentes3${i}5`).html()) &&
                ($(`#compclaseComponentes2${j}6`).html() == $(`#compclaseComponentes3${i}6`).html())) {

                bandera1 = true;


            }

        }

        if(bandera1==false){

            contadorSeccion8++;
            $(`#compclaseComponentes3${i}1`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes3${i}2`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes3${i}3`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes3${i}4`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes3${i}5`).addClass('seleccionadoFE2');
            $(`#compclaseComponentes3${i}6`).addClass('seleccionadoFE2');

        }
    }

}
