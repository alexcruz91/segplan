function agregarEventosInputsFormatoMonedaBigJs(selectorComunInputs) {
  $("." + selectorComunInputs).on({
    keyup: function () {
      formatCurrency($(this));
    },
    blur: function () {
      formatCurrency($(this), "blur");
    },
  });
  function formatNumber(n) {
    // format number 1000000 to 1.234.567
    return n.replace(/\D/g, "").replace(/\B(?=(\d{3})+(?!\d))/g, ".");
  }
  function formatCurrency(input, blur) {
    var input_val = input.val();
    if (input_val === "") {
      return;
    }
    var original_len = input_val.length;
    var caret_pos = input.prop("selectionStart");
    if (input_val.indexOf(",") >= 0) {
      var decimal_pos = input_val.indexOf(",");
      var left_side = input_val.substring(0, decimal_pos);
      var right_side = input_val.substring(decimal_pos);
      left_side = formatNumber(left_side);
      right_side = formatNumber(right_side);
      right_side = right_side.substring(0, 2);
      input_val = "$" + left_side + "," + right_side;
    } else {
      input_val = formatNumber(input_val);
      input_val = "$" + input_val;
    }
    input.val(input_val);
    if(blur === null || blur === undefined) {
      var updated_len = input_val.length;
      caret_pos = updated_len - original_len + caret_pos;
      input[0].setSelectionRange(caret_pos, caret_pos);
    }
  }
}

function agregarEventosInputsFormatoMonedaBigJsV2(selectorComunInputs) {
  $("." + selectorComunInputs).on({
    keyup: function () {
      formatCurrency($(this));
    },
    blur: function () {
      formatCurrency($(this), "blur");
    },
  });
  function formatNumber(n) {
    // format number 1000000 to 1.234.567
    return n.replace(/\D/g, "").replace(/\B(?=(\d{3})+(?!\d))/g, ".");
  }
  function formatCurrency(input, blur) {
    var input_val = input.val();
    if (input_val === "") {
      return;
    }
    var original_len = input_val.length;
    var caret_pos = input.prop("selectionStart");
    if (input_val.indexOf(",") >= 0) {
      var decimal_pos = input_val.indexOf(",");
      var left_side = input_val.substring(0, decimal_pos);
      var right_side = input_val.substring(decimal_pos);
      left_side = formatNumber(left_side);
      right_side = formatNumber(right_side);
      right_side = right_side.substring(0, 2);
      input_val = left_side + "," + right_side;
    } else {
      input_val = formatNumber(input_val);
      input_val = input_val;
    }
    input.val(input_val);
    if(blur === null || blur === undefined) {
      var updated_len = input_val.length;
      caret_pos = updated_len - original_len + caret_pos;
      input[0].setSelectionRange(caret_pos, caret_pos);
    }
  }
}

/**
 * Funcion para validar los campos de formato moneda cuando se hace el submit
 * lo que se valida son cadenas de este tipo "$12.123.123.123.123.123.123,22"
 * NOTA: el formato que se recive se formatea con la funcion:
 * @function agregarEventosInputsFormatoMonedaBigJs()
 * @returns se retorna un arreglo de dos posiciones:
 * 1: boolean, true si es formato valido, false sino lo es
 * 2: string, El retorno debe ser una cadena con formato: 12123123123123123123.22
 * NOTA: Debe ser ese formato para poder crear un BigDecimal en backend
 */
function validarCampoMonedaBigJs(str) {
  if (str.charAt(0) === "$") {
    let entrada = str;
    let validacion = true;
    const puntoRegex = /\./g;
    const comaRegex = /,/g;
    const replaceWith = "";
    let auxNumero = entrada.replace(puntoRegex, replaceWith);
    auxNumero = auxNumero.substr(1);
    const monedaRegex = /^[0-9]{1,20}(,[0-9][0-9]?)?$/gm;
    let isCorrect;
    if (auxNumero.match(monedaRegex)) {
      isCorrect = true;
    } else {
      isCorrect = false;
    }
    if (isCorrect) {
      auxNumero = auxNumero.replace(comaRegex, ".");
    } else {
      validacion = false;
    }
    return [validacion, auxNumero];
  } else {
    let entrada = str;
    let validacion = true;
    const puntoRegex = /\./g;
    const comaRegex = /,/g;
    const replaceWith = "";
    let auxNumero = entrada.replace(puntoRegex, replaceWith);
    const monedaRegex = /^[0-9]{1,20}(,[0-9][0-9]?)?$/gm;
    let isCorrect;
    if (auxNumero.match(monedaRegex)) {
      isCorrect = true;
    } else {
      isCorrect = false;
    }
    if (isCorrect) {
      auxNumero = auxNumero.replace(comaRegex, ".");
    } else {
      validacion = false;
    }
    return [validacion, auxNumero];
  }
}

/**
 *
 * @param {*} str cadena de que contiene el valor numerico
 * ejemplos de formatos que pueden venir desde backend
 * con decimales: 123456.23 / 0.00
 * sin decimales: 123456 / 0
 */
function formatBigDecimalBigJs(str) {
  if(str == ""){
    return "";
  }
  let res;
  if (str.includes(".")) {
    //tiene decimales
    let arreglo = str.split(".");
    res = arreglo[0].replace(/\B(?=(\d{3})+(?!\d))/g, ".");
    res += "," + arreglo[1];
    res = "$" + res;
  } else {
    //no tiene decimales
    if (str === "0") {
      res = "$0,00";
    } else {
      res = str.replace(/\B(?=(\d{3})+(?!\d))/g, ".");
      res = "$" + res + ",00";
    }
  }

  return res;
}

function formatBigDecimalNoSign(str) {
  if(str == ""){
    return "";
  }
  let res;
  if (str.includes(".")) {
    //tiene decimales
    let arreglo = str.split(".");
    res = arreglo[0].replace(/\B(?=(\d{3})+(?!\d))/g, ".");
    res += "," + arreglo[1];
  } else {
    //no tiene decimales
    if (str === "0") {
      res = "0,00";
    } else {
      res = str.replace(/\B(?=(\d{3})+(?!\d))/g, ".");
      res = res + ",00";
    }
  }

  return res;
}

//pasa de 999999.99 a 999.999,99
//pasa de 999999 a 999.999
function formatBigDecimalBigJsV2(str) {

  if(str === ""){
    return "";
  }
  let res;
  if (str.includes(".")) {
    //tiene decimales
    let arreglo = str.split(".");
    res = arreglo[0].replace(/\B(?=(\d{3})+(?!\d))/g, ".");
    if(arreglo[1].length==1){
      arreglo[1] = arreglo[1]+"0"
    }
    res += "," + arreglo[1];
  } else {
    //no tiene decimales
    if (str === "0") {
      res = "0,00";
    } else {
      res = str.replace(/\B(?=(\d{3})+(?!\d))/g, ".");
      res = res + ",00";
    }
  }

  return res;
}

function formatoMiles(str){
  let res;
  res = str.replace(/\B(?=(\d{3})+(?!\d))/g, ".");
  return res;
  }

function formatBigDecimalBigJsV3(str) {
  let res;
  if (str.includes(".")) {
    res = str.replace(".", ",");
  } else {
    res = str + ",00";
  }
  return res;
}

/**
 *
 * @param {*} str cadena de que contiene el valor numerico
 * ejemplos de formatos que pueden venir desde backend
 * con decimales: 123456.23 / 0.00
 * sin decimales: 123456 / 0
 */
function formatBigDecimalBigJsV4SinSignoPesos(str) {
  if (str === null || str === undefined || str === "") {
    return "0,00";
  }

  // Convertimos a string si no lo es
  str = String(str);

  // Si no es un número válido, devolvemos cero
  if (isNaN(str.replace(",", ".").replace(/\./g, ""))) {
    console.warn("⚠️ Valor no numérico recibido en formatBigDecimal:", str);
    return "0,00";
  }

  let res;
  if (str.includes(".")) {
    let arreglo = str.split(".");
    res = arreglo[0].replace(/\B(?=(\d{3})+(?!\d))/g, ".");
    res += "," + arreglo[1];
  } else {
    if (str === "0") {
      res = "0,00";
    } else {
      res = str.replace(/\B(?=(\d{3})+(?!\d))/g, ".");
      res += ",00";
    }
  }

  return res;
}

function formatSinSigno(str) {
  let res;
  if (str.includes(".")) {
    //tiene decimales
    let arreglo = str.split(".");
    res = arreglo[0].replace(/\B(?=(\d{3})+(?!\d))/g, ".");
    res += "," + arreglo[1];
  } else {
    //no tiene decimales
    if (str === "0") {
      res = "$0,00";
    } else {
      res = str.replace(/\B(?=(\d{3})+(?!\d))/g, ".");
      res =  res + ",00";
    }
  }

  return res;
}
