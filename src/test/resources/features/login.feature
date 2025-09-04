Feature: Funcionalidad Login

Scenario Outline: Login Exitoso

	Background:
		Given El usuario navega en la pagina
		
	Scenario: Login Exitoso
		When El usuario ingresa correo y pass
		Then El usuario ve "Logged in as" como texto
		
	Scenario: Login Fallido
		When El usuario ingresa correo y pass invalidos
		Then El usuario ve "Your email or password is incorrect!" de error
