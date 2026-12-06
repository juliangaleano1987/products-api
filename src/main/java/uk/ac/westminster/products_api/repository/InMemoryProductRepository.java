package uk.ac.westminster.products_api.repository;


import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.List;
import java.util.Optional;

import java.util.HashMap;
import java.util.Map;

import java.util.ArrayList;

import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;


@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new DigitalProduct(
                null,
                "Java E-Book",
                19.99,
                "https://example.com/java-ebook.pdf",
                5.5
        ));

        save(new PhysicalProduct(
                null,
                "Laptop",
                899.99,
                2.5,
                "35 x 25 x 2 cm"
        ));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());

    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }

        store.put(product.getId(), product);

        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
