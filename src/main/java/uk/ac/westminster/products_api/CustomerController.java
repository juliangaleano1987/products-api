package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Operation(summary = "Get a customer by ID")
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {

        Address address = new Address(
                "115 New Cavendish Street", "London", "W1W 6UW") ;

        return new Customer( id, "Ada LoveLace", "ada@example.com", address) ;
    }
}


