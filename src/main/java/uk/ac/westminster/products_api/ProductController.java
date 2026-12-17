package uk.ac.westminster.products_api;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @Operation(summary = "Get all products")
    @GetMapping
    public List<Product> getAllProducts() {

        return productService.getAllProducts();
    }

    @Operation(summary = "Get all product summaries")
    @GetMapping("/summaries")
    public List<String> getAllSummaries() {
        return productService.getAllSummaries();
    }

    @Operation(
            summary = "Get a product by ID",
            description = "Returns one product with 200 OK. Responds 404 Not Found if no product has this ID."
    )
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Temporary fix: JSON cannot instantiate an abstract Product.

    @Operation(
            summary = "Create a new product",
            description = "Creates a new digital product and assigns an ID automatically. Returns 201 created when successful. Returns 400 Bad Request if the request body is malformed."
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    @Operation(
            summary = "Delete a product by ID",
            description = "Deletes a product and returns 200 OK. Responds 404 Not Found if no product has this ID."
    )
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name")
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {

        return productService.findByName(name);
    }




}
