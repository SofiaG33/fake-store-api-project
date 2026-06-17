package service;
import dto.request.ProductRequestDto;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static io.restassured.RestAssured.given;

@RequiredArgsConstructor
public class ProductService {
    private static final Logger log = LoggerFactory.getLogger(ProductService.class);
    private final RequestSpecification requestSpecification;


    public Response createProduct(ProductRequestDto productRequestDto) {
        return given()
                .spec(requestSpecification)
                .body(productRequestDto)
                .when()
                .log().all()
                .post("/products")
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response getProductById(long id) {
        return given()
                .spec(requestSpecification)
                .when()
                .log().all()
                .get("/products/" + id)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response getAllProducts() {
        return given()
                .spec(requestSpecification)
                .when()
                .log().all()
                .get("/products")
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response updateProductById(long id, ProductRequestDto productRequestDto) {
        return given()
                .spec(requestSpecification)
                .body(productRequestDto)
                .when()
                .log().all()
                .put("/products/" + id)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response deleteProductById(long id) {
        return given()
                .spec(requestSpecification)
                .when()
                .log().all()
                .delete("/products/" + id)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public void cleanupProductById(long id) {
        Response response = deleteProductById(id);
        int statusCode = response.statusCode();

        if (statusCode == 200 || statusCode == 404) {
            log.info("Cleanup for product {} finished with status {}", id, statusCode);
            return;
        }

        throw new IllegalStateException("Cleanup failed for product " + id + " with status " + statusCode);
    }
}
