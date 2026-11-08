package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public ProductService() {

        products.add(new DigitalProduct(
         1L,
         "Java E-Book",
         19.99,
         "https://example.com/java-ebook.pdf",
         5.5
        ));

        products.add(new PhysicalProduct(
                2L,
                "Laptop",
                899.99,
                2.5,
                "35 x 25 x 2 cm"
        ));

    }

    public List<Product> getAllProducts () {
        return products;
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();

        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

    public Optional<Product> getProductById (Long id) {
        return products.stream()
                .filter(p ->p.getId().equals(id) )
                .findFirst();
    }

    public Product addProduct (Product product) {
        product.setId(nextId++); // use the value, then add one
        products.add(product);
        return product;
    }

    public void deleteProduct(Long id) {
        products.removeIf(product -> product.getId().equals(id));
    }

    public List<Product> findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}
