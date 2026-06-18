package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserTests extends BaseTest {

    @Test(description = "Test GET /api/users/2 - Valid user")
    public void testGetUserByIdValid() {
        test = extent.createTest("Get User by ID - Valid User");

        System.out.println("Testing GET /api/users/2");

        Response response = given()
                .spec(requestSpec)
                .when()
                .get("/api/users/2")
                .then()
                .statusCode(200)
                .extract()
                .response();

        int userId = response.jsonPath().getInt("data.id");
        String email = response.jsonPath().getString("data.email");

        assertThat("User ID should be 2", userId, equalTo(2));
        assertThat("Email should contain reqres.in domain", email, containsString("reqres.in"));

        test.info("Response Status: 200");
        test.info("User ID: " + userId);
        test.info("Email: " + email);
        test.info("First Name: " + response.jsonPath().getString("data.first_name"));
        test.info("Last Name: " + response.jsonPath().getString("data.last_name"));

        System.out.println("User found: " + response.jsonPath().getString("data.first_name") + " " +
                response.jsonPath().getString("data.last_name"));

        test.pass("Successfully verified user ID and email domain");
    }

    @Test(description = "Test GET /api/users/23 - Invalid user (not found)")
    public void testGetUserByIdInvalid() {
        test = extent.createTest("Get User by ID - Invalid User (404)");

        System.out.println("Testing GET /api/users/23 (should return 404)");

        Response response = given()
                .spec(requestSpec)
                .when()
                .get("/api/users/23")
                .then()
                .statusCode(404)
                .extract()
                .response();

        String responseBody = response.getBody().asString();

        assertThat("Response body should be empty JSON object",
                responseBody, either(equalTo("{}")).or(equalTo("")));

        test.info("Response Status: 404");
        test.info("Response Body: " + (responseBody.isEmpty() ? "{}" : responseBody));

        System.out.println("404 Not Found - Response body is empty: " + (responseBody.isEmpty() || responseBody.equals("{}")));

        test.pass("Successfully verified 404 response with empty body");
    }

    @Test(description = "Test GET /api/users?page=2 - Paginated users")
    public void testGetUsersPaginated() {
        test = extent.createTest("Get Users - Paginated Page 2");

        System.out.println("Testing GET /api/users?page=2");

        Response response = given()
                .spec(requestSpec)
                .queryParam("page", 2)
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .extract()
                .response();

        int page = response.jsonPath().getInt("page");
        int perPage = response.jsonPath().getInt("per_page");
        List<Map<String, Object>> data = response.jsonPath().getList("data");
        int total = response.jsonPath().getInt("total");
        int totalPages = response.jsonPath().getInt("total_pages");

        // Verify pagination metadata
        assertThat("Page should be 2", page, equalTo(2));
        assertThat("Per page should be 6", perPage, equalTo(6));
        assertThat("Data length should be 6", data.size(), equalTo(6));

        // Verify at least one user has last_name and avatar
        boolean hasUserWithLastNameAndAvatar = data.stream()
                .anyMatch(user ->
                        user.get("last_name") != null &&
                                user.get("avatar") != null &&
                                !user.get("last_name").toString().trim().isEmpty() &&
                                !user.get("avatar").toString().trim().isEmpty()
                );

        assertThat("At least one user should have last_name and avatar",
                hasUserWithLastNameAndAvatar, is(true));

        // Log details for reporting
        test.info("Page: " + page);
        test.info("Per Page: " + perPage);
        test.info("Total Data: " + total);
        test.info("Total Pages: " + totalPages);
        test.info("Data Count: " + data.size());

        System.out.println("Page: " + page + ", Per Page: " + perPage + ", Total: " + total);
        System.out.println("Users with last_name and avatar: " +
                data.stream().filter(user ->
                        user.get("last_name") != null &&
                                user.get("avatar") != null
                ).count());

        // Log first few users
        data.stream().limit(3).forEach(user -> {
            String firstName = user.get("first_name") != null ? user.get("first_name").toString() : "N/A";
            String lastName = user.get("last_name") != null ? user.get("last_name").toString() : "N/A";
            String avatar = user.get("avatar") != null ? user.get("avatar").toString() : "N/A";
            test.info("User: " + firstName + " " + lastName + " - Avatar: " + avatar);
            System.out.println(firstName + " " + lastName);
        });

        test.pass("Successfully verified paginated users data");
    }
}