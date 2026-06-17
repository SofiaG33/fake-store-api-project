package steps;

import dto.request.ProductRequestDto;
import dto.response.ProductResponseDto;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;
import service.ProductService;

public class ProductSteps {

    private ProductRequestDto productRequestDto;
    private Response response;
    private ProductService productService;

    private ProductService getProductService() {
        if (productService == null) {
            productService = new ProductService(Hooks.requestSpecification);
        }
        return productService;
    }

    //POST PRODUCT
    @Given("I have a product with title {string} and price {float}")
    public void iHaveAProductWithTitleAndPrice(String title, float price) {
        productRequestDto = new ProductRequestDto();
        productRequestDto.setTitle(title);
        productRequestDto.setPrice(price);
    }

    @Given("the product has description {string}")
    public void theProductHasDescription(String description) {
        productRequestDto.setDescription(description);
    }

    @Given("the product has category {string}")
    public void theProductHasCategory(String category) {
        productRequestDto.setCategory(category);
    }

    @Given("the product has image {string}")
    public void theProductHasImage(String imageUri) {
        productRequestDto.setImageUri(imageUri);
    }

    @When("I create the product via the Fake Store API")
    public void iCreateTheProductViaTheFakeStoreAPI() {
        response = getProductService().createProduct(productRequestDto);
    }

    @Then("the response code should be {int}")
    public void theResponseCodeShouldBe(int expectedResponseCode) {
        Assert.assertEquals(response.statusCode(), expectedResponseCode, "The expected response code was " + expectedResponseCode + " but was found " + response.statusCode());
    }

    @Then("the response should contain the product title {string}")
    public void theResponseShouldContainTheProductTitle(String expectedTitle) {
        ProductResponseDto createdProduct = response.as(ProductResponseDto.class);
        Assert.assertEquals(createdProduct.getTitle(), expectedTitle, "The expected title was " + expectedTitle + " but was found " + createdProduct.getTitle());
    }

    //GET PRODUCT VIA ID
    @Given("the Fake Store API is available")
    public void theFakeStoreAPIIsAvailable() {
        getProductService();
    }

    @When("I request product with ID {long} via the API")
    public void iRequestProductWithIDViaTheAPI(long id) {
        response = getProductService().getProductById(id);
    }


    @Then("the response should contain the product with ID {long}")
    public void theResponseShouldContainTheProductWithID(long id) {
        ProductResponseDto productResponseById = response.as(ProductResponseDto.class);
        Assert.assertEquals(productResponseById.getId(), id, "The expected product ID was " + id + " but was found " + productResponseById.getId());
    }

    //GET ALL PRODUCTS
    @When("I get all products via the API")
    public void iGetAllProductsViaTheAPI() {
        response = getProductService().getAllProducts();
    }

    @Then("the response should return the list of products")
    public void theResponseShouldReturnTheListOfProducts() {
        ProductResponseDto[] productList = response.as(ProductResponseDto[].class);
        Assert.assertTrue(productList.length > 0, "Expected to find at least one product");
    }

    //UPDATE PRODUCT
    @When("I update the price of the product with ID {long} to {float} via the API")
    public void iUpdateThePriceOfTheProductWithIDToViaTheAPI(long id, float price) {
        ProductRequestDto updatedProduct = new ProductRequestDto();
        updatedProduct.setPrice(price);
        response = getProductService().updateProductById(id, updatedProduct);
    }

    @Then("the response should contain the updated price {double} for product with ID {long}")
    public void theResponseShouldContainTheUpdatedPriceForProductWithID(double price, long id) {
        ProductResponseDto updatedProduct = response.as(ProductResponseDto.class);
        Assert.assertEquals(updatedProduct.getId(), id, "Expected updated product ID " + id + " but found " + updatedProduct.getId());
        Assert.assertEquals((double) updatedProduct.getPrice(), price, 0.01,
                "The expected price was " + price + " but was found " + updatedProduct.getPrice());
    }

    //DELETE PRODUCT
    @When("I delete the product with ID {int} via the API")
    public void iDeleteTheProductWithIDViaTheAPI(int id) {
        response = getProductService().deleteProductById(id);
    }

    @Then("the response code should confirm deletion of product with ID {long}")
    public void theResponseCodeShouldConfirmDeletionOfProductWithID(long id) {
        Assert.assertEquals(response.statusCode(), 200, "Expected response code 200 but was found " + response.statusCode());
       // Assert.assertEquals(response.asString(), "{}", "Expected response body to confirm deletion but was found " + response.asString());
    }
}
