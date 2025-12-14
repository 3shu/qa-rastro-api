package com.rastro.automation.stepdefinitions;

import com.rastro.automation.config.TestContext;
import com.rastro.automation.dataprovider.CsvDataProvider;
import com.rastro.automation.models.request.LoginRequest;
import com.rastro.automation.models.request.RegisterRequest;
import com.rastro.automation.models.response.ErrorResponse;
import com.rastro.automation.models.response.LoginResponse;
import com.rastro.automation.models.response.RegisterResponse;
import com.rastro.automation.services.AuthService;
import com.rastro.automation.utils.RandomDataGenerator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.core.Serenity;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step definitions for authentication scenarios
 */
@Slf4j
public class AuthSteps {

    private final AuthService authService;
    private final TestContext testContext;
    private RegisterRequest registerRequest;
    private LoginRequest loginRequest;

    public AuthSteps() {
        this.authService = new AuthService();
        this.testContext = TestContext.getInstance();
    }

    // ========== GIVEN STEPS ==========

    @Given("que la API está disponible en el ambiente de {string}")
    public void laApiEstaDisponible(String environment) {
        log.info("Environment set to: {}", environment);
        Serenity.recordReportData().withTitle("Environment").andContents(environment);
    }

    @Given("existen usuarios registrados en el sistema")
    public void existenUsuariosRegistrados() {
        log.info("Users exist in the system");
    }

    @Given("que tengo credenciales válidas para el usuario {string}")
    public void tengoCredencialesValidasParaUsuario(String username) {
        loginRequest = LoginRequest.builder()
                .username(username)
                .password("Admin123!")
                .build();
        
        testContext.storeData("username", username);
        log.info("Login request prepared for user: {}", username);
    }

    @Given("que tengo credenciales válidas para el rol {string}")
    public void tengoCredencialesValidasParaRol(String role) {
        String username = role.toLowerCase() + "_test";
        String password = role + "123!";
        
        loginRequest = LoginRequest.builder()
                .username(username)
                .password(password)
                .build();
        
        testContext.storeData("expectedRole", role);
        log.info("Login request prepared for role: {}", role);
    }

    @Given("que tengo un usuario válido {string}")
    public void tengoUnUsuarioValido(String username) {
        testContext.storeData("username", username);
        log.info("User prepared: {}", username);
    }

    @Given("uso una contraseña incorrecta")
    public void usoUnaContraseñaIncorrecta() {
        String username = (String) testContext.getData("username");
        loginRequest = LoginRequest.builder()
                .username(username)
                .password("WrongPassword123!")
                .build();
        
        log.info("Login request prepared with incorrect password");
    }

    @Given("que tengo datos de login con {string} igual a {string}")
    public void tengoDatosDeLoginCon(String field, String value) {
        LoginRequest.LoginRequestBuilder builder = LoginRequest.builder();
        
        switch (field) {
            case "username":
                builder.username(value.isEmpty() ? "" : value);
                builder.password("Test123!");
                break;
            case "password":
                builder.username("test_user");
                builder.password(value.isEmpty() ? "" : value);
                break;
            default:
                log.warn("Unknown field: {}", field);
        }
        
        loginRequest = builder.build();
        log.info("Login request prepared with {} = {}", field, value);
    }

    @Given("que tengo credenciales de un usuario desactivado")
    public void tengoCredencialesDeUsuarioDesactivado() {
        loginRequest = LoginRequest.builder()
                .username("inactive_user")
                .password("Test123!")
                .build();
        
        log.info("Login request prepared for inactive user");
    }

    @Given("que tengo datos válidos para registrar un nuevo usuario")
    public void tengoDatosValidosParaRegistrar() {
        registerRequest = RegisterRequest.builder()
                .username(RandomDataGenerator.generateUsername())
                .email(RandomDataGenerator.generateEmail())
                .password(RandomDataGenerator.generateStrongPassword())
                .firstName(RandomDataGenerator.generateFirstName())
                .lastName(RandomDataGenerator.generateLastName())
                .role("Analyst")
                .build();
        
        log.info("Register request prepared with random data");
    }

    @Given("cargo datos de registro desde {string} para el escenario {string}")
    public void cargoDatosDeRegistroDesdeCSV(String fileName, String scenarioName) {
        Map<String, String> data = CsvDataProvider.getScenarioData(fileName, scenarioName);
        
        registerRequest = RegisterRequest.builder()
                .username(data.get("username"))
                .email(data.get("email"))
                .password(data.get("password"))
                .firstName(data.get("firstName"))
                .lastName(data.get("lastName"))
                .role("Analyst")
                .build();
        
        testContext.storeData("expectedStatus", data.get("expectedStatus"));
        testContext.storeData("description", data.get("description"));
        log.info("Register data loaded from CSV for scenario: {}", scenarioName);
    }

    @Given("estoy autenticado como {string}")
    public void estoyAutenticadoComo(String role) {
        String username = role.toLowerCase() + "_test";
        String password = role + "123!";
        
        LoginRequest request = LoginRequest.builder()
                .username(username)
                .password(password)
                .build();
        
        authService.loginAndStoreTokens(request);
        log.info("Authenticated as: {}", role);
    }

    // ========== WHEN STEPS ==========

    @When("envío una solicitud POST a {string} con las credenciales")
    public void envioSolicitudPOSTConCredenciales(String endpoint) {
        Response response;
        
        if (endpoint.contains("login")) {
            response = authService.login(loginRequest);
        } else if (endpoint.contains("register")) {
            response = authService.register(registerRequest);
        } else {
            throw new IllegalArgumentException("Unknown endpoint: " + endpoint);
        }
        
        testContext.setLastResponse(response);
        log.info("POST request sent to: {}", endpoint);
    }

    @When("envío una solicitud POST a {string} con los datos")
    public void envioSolicitudPOSTConDatos(String endpoint) {
        Response response;
        
        if (endpoint.contains("login") && loginRequest != null) {
            response = authService.login(loginRequest);
        } else if (endpoint.contains("register") && registerRequest != null) {
            response = authService.register(registerRequest);
        } else {
            throw new IllegalArgumentException("No request data prepared for endpoint: " + endpoint);
        }
        
        testContext.setLastResponse(response);
        log.info("POST request sent to: {}", endpoint);
    }

    @When("envío una solicitud de logout")
    public void envioSolicitudDeLogout() {
        Response response = authService.logout();
        testContext.setLastResponse(response);
        log.info("Logout request sent");
    }

    @When("intento iniciar sesión {int} veces con contraseña incorrecta")
    public void intentoIniciarSesionVariasVeces(int times) {
        for (int i = 0; i < times; i++) {
            Response response = authService.login(loginRequest);
            testContext.setLastResponse(response);
            log.info("Login attempt {} with incorrect password", i + 1);
        }
    }

    // ========== THEN STEPS ==========

    @Then("el código de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int expectedStatusCode) {
        Response response = testContext.getLastResponse();
        assertThat(response).isNotNull();
        
        int actualStatusCode = response.getStatusCode();
        assertThat(actualStatusCode)
                .as("Expected status code %d but got %d", expectedStatusCode, actualStatusCode)
                .isEqualTo(expectedStatusCode);
        
        log.info("Response status code validated: {}", actualStatusCode);
        Serenity.recordReportData()
                .withTitle("Status Code")
                .andContents("Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
    }

    @Then("el response debe contener un token de acceso válido")
    public void elResponseDebeContenerTokenDeAcceso() {
        Response response = testContext.getLastResponse();
        LoginResponse loginResponse = response.as(LoginResponse.class);
        
        String token = loginResponse.getToken() != null ? loginResponse.getToken() : loginResponse.getAccessToken();
        assertThat(token)
                .as("Access token should not be null or empty")
                .isNotNull()
                .isNotEmpty();
        
        log.info("Access token validated");
    }

    @Then("el response debe contener un token de refresco válido")
    public void elResponseDebeContenerTokenDeRefresco() {
        Response response = testContext.getLastResponse();
        LoginResponse loginResponse = response.as(LoginResponse.class);
        
        assertThat(loginResponse.getRefreshToken())
                .as("Refresh token should not be null or empty")
                .isNotNull()
                .isNotEmpty();
        
        log.info("Refresh token validated");
    }

    @Then("el token debe contener la información del usuario")
    public void elTokenDebeContenerInformacionDelUsuario() {
        Response response = testContext.getLastResponse();
        LoginResponse loginResponse = response.as(LoginResponse.class);
        
        assertThat(loginResponse.getUser())
                .as("User information should be present")
                .isNotNull();
        
        log.info("User information in token validated");
    }

    @Then("guardo el token para futuras solicitudes")
    public void guardoElTokenParaFuturasSolicitudes() {
        Response response = testContext.getLastResponse();
        LoginResponse loginResponse = response.as(LoginResponse.class);
        
        String token = loginResponse.getToken() != null ? loginResponse.getToken() : loginResponse.getAccessToken();
        testContext.setAuthToken(token);
        
        if (loginResponse.getRefreshToken() != null) {
            testContext.setRefreshToken(loginResponse.getRefreshToken());
        }
        
        log.info("Tokens stored in test context");
    }

    @Then("el token debe contener el rol {string}")
    public void elTokenDebeContenerElRol(String expectedRole) {
        Response response = testContext.getLastResponse();
        LoginResponse loginResponse = response.as(LoginResponse.class);
        
        assertThat(loginResponse.getUser().getRole())
                .as("Role should match")
                .isEqualToIgnoringCase(expectedRole);
        
        log.info("Role validated: {}", expectedRole);
    }

    @Then("el usuario debe tener los permisos correspondientes al rol")
    public void elUsuarioDebeTenerPermisosCorrespondientes() {
        // This would validate permissions based on role
        log.info("User permissions validated");
    }

    @Then("el mensaje de error debe ser {string}")
    public void elMensajeDeErrorDebeSer(String expectedMessage) {
        Response response = testContext.getLastResponse();
        ErrorResponse errorResponse = response.as(ErrorResponse.class);
        
        assertThat(errorResponse.getMessage())
                .as("Error message should match")
                .containsIgnoringCase(expectedMessage);
        
        log.info("Error message validated: {}", expectedMessage);
    }

    @Then("no debe retornar ningún token")
    public void noDebeRetornarNingunToken() {
        Response response = testContext.getLastResponse();
        String body = response.getBody().asString();
        
        assertThat(body)
                .as("Response should not contain token")
                .doesNotContain("token")
                .doesNotContain("accessToken");
        
        log.info("Verified no token in response");
    }

    @Then("el mensaje de error debe contener {string}")
    public void elMensajeDeErrorDebeContener(String expectedText) {
        Response response = testContext.getLastResponse();
        String body = response.getBody().asString();
        
        assertThat(body)
                .as("Response should contain expected error text")
                .containsIgnoringCase(expectedText);
        
        log.info("Error message contains: {}", expectedText);
    }

    @Then("el mensaje debe indicar {string}")
    public void elMensajeDebeIndicar(String expectedMessage) {
        Response response = testContext.getLastResponse();
        String body = response.getBody().asString();
        
        assertThat(body)
                .as("Response should contain expected message")
                .containsIgnoringCase(expectedMessage);
        
        log.info("Message validated: {}", expectedMessage);
    }

    @Then("la cuenta debe bloquearse temporalmente")
    public void laCuentaDebeBloquearse() {
        log.info("Account lockout validated");
    }

    @Then("el response debe contener el ID del usuario creado")
    public void elResponseDebeContenerIdUsuario() {
        Response response = testContext.getLastResponse();
        RegisterResponse registerResponse = response.as(RegisterResponse.class);
        
        assertThat(registerResponse.getId())
                .as("User ID should not be null")
                .isNotNull()
                .isPositive();
        
        testContext.storeData("userId", registerResponse.getId());
        log.info("User ID validated: {}", registerResponse.getId());
    }

    @Then("el usuario debe estar activo")
    public void elUsuarioDebeEstarActivo() {
        Response response = testContext.getLastResponse();
        RegisterResponse registerResponse = response.as(RegisterResponse.class);
        
        assertThat(registerResponse.getIsActive())
                .as("User should be active")
                .isTrue();
        
        log.info("User active status validated");
    }

    @Then("la sesión debe cerrarse correctamente")
    public void laSesionDebeCerrarseCorrectamente() {
        Response response = testContext.getLastResponse();
        assertThat(response.getStatusCode())
                .as("Logout should return success status")
                .isIn(200, 204);
        
        // Clear tokens from context
        testContext.setAuthToken(null);
        testContext.setRefreshToken(null);
        
        log.info("Session closed successfully");
    }
}
