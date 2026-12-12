
package ie.atu.cicd1.catalog.cicd1orderservice1.client;

import ie.atu.cicd1.catalog.cicd1orderservice1.client.DTO.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "catalog-service",
        url = "${catalog.service.url}"
)
public interface CatalogClient {

    @GetMapping("/products/{id}")
    ProductResponse getProductById(@PathVariable("id") Long id);
}
