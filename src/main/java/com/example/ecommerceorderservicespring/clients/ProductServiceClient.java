package com.example.ecommerceorderservicespring.clients;

import com.example.ecommerceorderservicespring.dto.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {
    private final RestTemplateBuilder restTemplateBuilder;
    public ProductServiceClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplateBuilder = restTemplateBuilder;
    }

    public ProductDTO getProductById(Long productId)
    {
        RestTemplate restTemplate = this.restTemplateBuilder.build();
        //not the best way > so we will do it using Service Discovery using > Netflix Eureka Library
        String url="http://localhost:3000/api/products/"+productId;
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url,ProductDTO.class);
        return response.getBody();
    }
    // do we need api gateway ?? NO
    // we need gateway when we are interacting with 3rd party api/service
    // when our service is communicating with another service then we don;t need it.
}
