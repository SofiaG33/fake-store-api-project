package utils;

import dto.request.ProductRequestDto;

public class TestDataFactory {
    public static ProductRequestDto createProduct(String title, float price, String description, String category, String imageUri){
        return ProductRequestDto.builder()
                .title(title + "-" + System.currentTimeMillis()) //the current timestamp in milliseconds for un
                .price(price)
                .description(description)
                .category(category)
                .imageUri(imageUri)
                .build();
    }
}
