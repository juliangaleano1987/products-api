DigitalProductTest checks the price and discount rules, ProductServiceTest checks the service methods, and InMemoryProductRepositoryTest checks saving, finding and deleting products to make sure they work correctly.

I mocked ProductRepository in ProductServiceTest so that I could test the service independently and identify errors without using the real repository.

ProductService reached 100% line coverage, while some lines in DigitalProduct and Product remain untested, and the discount tests helped me identify and fix missing validation.