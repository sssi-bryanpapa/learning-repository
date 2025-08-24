// static/js/login.js
console.log('Login JS loaded');

$(document).ready(function() {
	$('#loginBtn').on('click', function() {
		var username = $('#username').val();
		var password = $('#password').val();
		$.ajax({
			url: '/login/loginAttempt',
			type: 'POST',
			contentType: 'application/json',
			data: JSON.stringify({ username: username, password: password }),
			success: function(response, textStatus, jqXHR) {
				console.log('Login attempt response:', response);
				if (jqXHR.status === 200) {
					Swal.fire({
						title: response,
						icon: 'success',
					});
				} else {
					Swal.fire({
						title: response,
						icon: 'warning',
					});
				}
			},
			error: function(xhr, status, error) {
				console.error('Login attempt failed:', error);
				Swal.fire({
					title: 'Something went wrong',
					text: error.message,
					icon: 'error',
				});
			}
		});
	});
});
