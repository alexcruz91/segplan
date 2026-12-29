var notificaciones = "";
$(document).ready(
		function() {
			var primeraVez = true;
			var name = "";
			var ws = null;
			connect();
			function setConnected(connected) {
				var status = "disconnected";
				if (connected) {
					status = "connected";
					connect();
				}
			}

			/* Connect to topic using web sockets */
			function connect() {
				name = document.getElementById("usuarioSesion").value;
				var aux = document.getElementById("socket").value;
				var socket = new WebSocket(aux);
				ws = Stomp.over(socket);
				ws.connect({}, function(frame) {
					
					ws.subscribe('/topic/notificacion/' + name, function(
							notificacion) {
						
						showNotificacion(JSON.parse(notificacion.body));
					});
					sendPlace();
					
				});
			}

			/* Disconnect */
			function disconnect() {
				if (ws != null) {
					ws.disconnect();
				}
			}

			/* Send place */
			function sendPlace() {
				ws.send("/app/mensaje/" + name, {}, JSON.stringify({
					'usuario' : name
				}));

			}

			/* Show weather info */
			function showNotificacion(wInfo) {
				let numeroInicial = $('#notificaciones').text();
				console.log(wInfo);
				notificaciones = wInfo.notificaciones;
				$("#notificaciones").replaceWith(
						'<div id="notificaciones" class="color-azul"><tr><td>'
								+ wInfo.notificaciones + "</td></tr></div>");
				console.log(wInfo.notificaciones);
				if(wInfo.notificaciones == -1){
					Swal.close();
					Swal.fire({
						title: 'Información',
						text: wInfo.mensaje,
						confirmButtonText: 'Aceptar',
						allowOutsideClick: () => false
					}).then((result) => {
						if (result.value) {
							window.location = 'cerrar-sesion-pub'
						}
					});
				}else if(!primeraVez && wInfo.notificaciones != numeroInicial){
					Swal.fire({
						title: "¡Información!",
						text: 'Se ha recibido una nueva notificación en el buzón',
						confirmButtonText: 'Aceptar',
						allowOutsideClick: () => false
					})
				}
				primeraVez = false;
				// disconnect();
			}
		});