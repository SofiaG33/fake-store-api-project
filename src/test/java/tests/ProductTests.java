package tests;

import base.BaseTest;
import dto.response.ProductResponseDto;
import dto.request.ProductRequestDto;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.TestDataFactory;

import static io.restassured.RestAssured.given;


public class ProductTests extends BaseTest {

    @Test
    public void createProduct() {
        ProductRequestDto productDto = TestDataFactory.createProduct("Little Prince", 20, "A great book about automation testing", "Mistery", "https://www.istockphoto.com/ro/fotografie/carte-magică-deschisă-gm1210557301-350745108");
        Response response = given()
                .spec(requestSpecification)
                .body(productDto)
                .log().all()
                .when()
                .post("/products")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .response();

        ProductResponseDto createdProduct = response.as(ProductResponseDto.class);
        log.info("Created product: " + createdProduct);
    }

    @Test
    public void findAllProducts() {
        Response response = given()
                .spec(requestSpecification)
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .extract()
                .response();

        ProductResponseDto[] products = response.as(ProductResponseDto[].class);
        log.info("Found " + products.length + " products");
    }

    @Test
    public void findProductById() {
        long id = 1;
        Response response = given()
                .spec(requestSpecification)
                .when()
                .get("/products/" + id)
                .then()
                .statusCode(200)
                .extract()
                .response();

        ProductResponseDto productDto = response.as(ProductResponseDto.class);
        log.info("Found product with ID " + id + " : " + productDto);
    }

    @Test
    public void updateProduct() {
        long id = 1;
        ProductRequestDto productRequestDto = TestDataFactory.createProduct("Updated Book", 25, "An updated description for the book", "Romance", "https://www.istockphoto.com/ro/fotografie/carte-magică-deschisă-gm1210557301-350745108");
        Response response = given()
                .spec(requestSpecification)
                .body(productRequestDto)
                .log().all()
                .when()
                .put("/products/" + id)
                .then()
                .statusCode(200)
                .extract()
                .response();

        ProductResponseDto updatedProduct = response.as(ProductResponseDto.class);
        log.info("Updated product: " + updatedProduct);
    }


    @Test
    public void deleteProduct() {
        long id = 11;
        given()
                .spec(requestSpecification)
                .log().all()
                .when()
                .delete("/products/" + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .response();
        log.info("Deleted product with ID " + id);


        given()
                .spec(requestSpecification)
                .when()
                .get("/product/" + id)
                .then()
                .statusCode(404);
        log.info("Confirmed product with ID " + id + " no longer exists");
    }
}
