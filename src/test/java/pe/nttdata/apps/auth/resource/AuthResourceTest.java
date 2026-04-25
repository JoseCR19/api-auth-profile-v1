package pe.nttdata.apps.auth.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class AuthResourceTest {

    @Test
    void shouldRegisterUserSuccessfully() {
        String documentNumber = "70000001";

        given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                          "documentNumber": "%s",
                          "fullName": "Test User",
                          "email": "test.user.%s@mail.com",
                          "password": "123456"
                        }
                        """.formatted(documentNumber, documentNumber))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(200)
                .body("documentNumber", equalTo(documentNumber))
                .body("fullName", equalTo("Test User"))
                .body("email", equalTo("test.user." + documentNumber + "@mail.com"))
                .body("enabled", equalTo(true))
                .body("enabledForAppointment", equalTo(true));
    }

    @Test
    void shouldLoginSuccessfully() {
        String documentNumber = "70000002";

        given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                          "documentNumber": "%s",
                          "fullName": "Login User",
                          "email": "login.user.%s@mail.com",
                          "password": "123456"
                        }
                        """.formatted(documentNumber, documentNumber))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(200);

        given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                          "documentNumber": "%s",
                          "password": "123456"
                        }
                        """.formatted(documentNumber))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .body("tokenType", equalTo("Bearer"))
                .body("expiresIn", equalTo(3600));
    }

    @Test
    void shouldGetProfileWithValidToken() {
        String documentNumber = "70000003";

        given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                          "documentNumber": "%s",
                          "fullName": "Profile User",
                          "email": "profile.user.%s@mail.com",
                          "password": "123456"
                        }
                        """.formatted(documentNumber, documentNumber))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(200);

        String token = given()
                .contentType(ContentType.JSON)
                .body("""
                        {
                          "documentNumber": "%s",
                          "password": "123456"
                        }
                        """.formatted(documentNumber))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .path("accessToken");

        given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/auth/profile")
                .then()
                .statusCode(200)
                .body("documentNumber", equalTo(documentNumber))
                .body("fullName", equalTo("Profile User"));
    }
}