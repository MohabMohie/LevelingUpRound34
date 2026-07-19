package restAssuredDemo;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.*;

public class RestAssuredTests {

    @Test
    void testMethod(){
        var response = when().
                get("https://catfact.ninja/facts");

        var responseString = response.asPrettyString();
        System.out.println(responseString);

        response.then().
                statusCode(200).
                body("total", equalTo(332),
                        "data.fact", hasItems("While it is commonly thought that the ancient Egyptians were the first to domesticate cats, the oldest known pet cat was recently found in a 9,500-year-old grave on the Mediterranean island of Cyprus. This grave predates early Egyptian art depicting cats by 4,000 years or more.", "Unlike dogs, cats do not have a sweet tooth. Scientists believe this is due to a mutation in a key taste receptor."));
    }

    @Test
    void postTestMethod(){
        Map<String, Object> specs = new HashMap<>();
        specs.put("year", 2026);
        specs.put("price", 1999.99);
        specs.put("CPU model", "Apple M4");

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("name", "Apple MacBook Pro 16");
        requestBody.put("data", specs);

        var response =
        given()
                .baseUri("https://api.restful-api.dev")
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when()
                .post("/objects");

        var responseString = response.asPrettyString();
        System.out.println(responseString);

        response
        .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("name", equalTo("Apple MacBook Pro 16"))
                .body("data.year", equalTo(2026))
                .body("createdAt", notNullValue())
                .body("data.'CPU model'", equalTo("Apple M4"));
    }

    @BeforeAll
    static void setup(){

    }

    @AfterAll
    static void tearDown(){

    }
}
