 $("input[data-type='currencyMagnitud']").on({
        keyup: function () {
            formatCurrencyMagnitud($(this));
        },
        blur: function () {
        	formatCurrencyMagnitud($(this), "blur");
        }
    });

 $("input[data-type='currencyMagnitud2']").on({
     keyup: function () {
         formatCurrencyMagnitud2($(this));
     },
     blur: function () {
         formatCurrencyMagnitud2($(this), "blur");
     }
 });

 $("input[data-type='currencyNumeroEntero']").on({
     keyup: function () {
         formatCurrencyMagnitud3($(this));
     },
     blur: function () {
         formatCurrencyMagnitud3($(this), "blur");
     }
 });

function formatNumber(n) {
	    if ( n === "0"){
	    	return "";
	    }else{
	    	return n.replaceAll(".","").replace(/\D/g, "").replace(/\B(?=(\d{3})+(?!\d))/g, '.');
	    }
        // format number 1000000 to 1,234,567
    }

 function formatNumber2(n) {
     return n.replace(/\D/g, "");
     // format number 1000000 to 1,234,567
 }

 function formatNumberEntero(n) {
     return n.replace(/\D/g, "").replace(",","").replace(/\B(?=(\d{3})+(?!\d))/g, '.');
     // format number 1000000 to 1,234,567
 }

function formatCurrencyMagnitud(input, blur) {
        // appends $ to value, validates decimal side
        // and puts cursor back in right position.

        // get input value
        var input_val = input.val();

        // don't validate empty input
        if (input_val === "") { return; }

        // original length
        var original_len = input_val.length;

        // initial caret position 
        var caret_pos = input.prop("selectionStart");

        // check for decimal
        if (input_val.indexOf(",") >= 0) {

            // get position of first decimal
            // this prevents multiple decimals from
            // being entered
            var decimal_pos = input_val.indexOf(",");

            // split number by decimal point
            var left_side = input_val.substring(0, decimal_pos);
            var right_side = input_val.substring(decimal_pos);
          

            // add commas to left side of number
            left_side = formatNumber(left_side);

            // validate right side
            right_side = formatNumber(right_side);

            // On blur make sure 2 numbers after decimal
            //if (blur === "blur") {
            //  right_side += "00";
            //}
            right_side = right_side.substring(0, 2);
            // Limit decimal to only 2 digits
    
            // join number by .
           //1212 
            input_val = left_side + "," + right_side;

        } else {
            // no decimal entered
            // add commas to number
            // remove all non-digits
            input_val = formatNumber(input_val);

            // final formatting
            //if (blur === "blur") {
            //  input_val += ".00";
            ///}
        }

        // send updated string to input
        input.val(input_val);
        //
        if(blur === null || blur === undefined) {
            // put caret back in the right position
            var updated_len = input_val.length;
            caret_pos = updated_len - original_len + caret_pos;
            input[0].setSelectionRange(caret_pos, caret_pos);
        }
    }

 function formatCurrencyMagnitud2(input, blur) {
     // appends $ to value, validates decimal side
     // and puts cursor back in right position.

     // get input value
     var input_val = input.val();

     // don't validate empty input
     if (input_val === "") { return; }

     // original length
     var original_len = input_val.length;

     // initial caret position
     var caret_pos = input.prop("selectionStart");

     // check for decimal
     if (input_val.indexOf(",") >= 0) {

         // get position of first decimal
         // this prevents multiple decimals from
         // being entered
         var decimal_pos = input_val.indexOf(",");

         // split number by decimal point
         var left_side = input_val.substring(0, decimal_pos);
         var right_side = input_val.substring(decimal_pos);


         // add commas to left side of number
         left_side = formatNumber2(left_side);

         // validate right side
         right_side = formatNumber2(right_side);

         // On blur make sure 2 numbers after decimal
         //if (blur === "blur") {
         //  right_side += "00";
         //}
         right_side = right_side.substring(0, 2);
         // Limit decimal to only 2 digits

         // join number by .
         //1212
         input_val = left_side + "," + right_side;

     } else {
         // no decimal entered
         // add commas to number
         // remove all non-digits
         input_val = formatNumber2(input_val);
         input_val = input_val;

         // final formatting
         //if (blur === "blur") {
         //  input_val += ".00";
         ///}
     }

     // send updated string to input
     input.val(input_val);

     if(blur === null || blur === undefined) {
         // put caret back in the right position
         var updated_len = input_val.length;
         caret_pos = updated_len - original_len + caret_pos;
         input[0].setSelectionRange(caret_pos, caret_pos);
     }
 }

 function formatCurrencyMagnitud3(input, blur) {
     // appends $ to value, validates decimal side
     // and puts cursor back in right position.

     // get input value
     var input_val = input.val();

     // don't validate empty input
     if (input_val === "") { return; }

     // original length
     var original_len = input_val.length;

     // initial caret position
     var caret_pos = input.prop("selectionStart");

     // no decimal entered
     // add commas to number
     // remove all non-digits
     input_val = formatNumberEntero(input_val);

     // final formatting
     //if (blur === "blur") {
     //  input_val += ".00";
     ///}

     // send updated string to input
     input.val(input_val);

     if(blur === null || blur === undefined) {
         // put caret back in the right position
         var updated_len = input_val.length;
         caret_pos = updated_len - original_len + caret_pos;
         input[0].setSelectionRange(caret_pos, caret_pos);
     }
 }
    
   


  