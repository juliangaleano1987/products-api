I applied the Dependency Inversion principle in ProductService.java by using the ProductRepository interface instead of a concrete class.

Constructor injection allows me to test ProductService by passing a fake repository without starting Spring.

If I changed the storage to a database, I would create a new implementation of ProductRepository without changing ProductService or ProductController.