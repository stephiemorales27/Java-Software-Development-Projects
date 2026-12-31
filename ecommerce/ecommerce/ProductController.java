    package com.example.ecommerce;

    import org.springframework.stereotype.Controller;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;
    import java.util.Optional;

    @Controller
    @RequestMapping("/products/api")
    public class ProductController {

    @Autowired
    private ProductService productService;

        @GetMapping
        @ResponseBody
        public List<Product> getAllProducts() {
            return productService.getAllProducts();
        }

        // TODO 39: GET by id - obtener producto por id
        @GetMapping("/{id}")
        @ResponseBody
        public Optional<Product> getProductById(@PathVariable Long id) {
            return productService.getProductById(id);
        }

        // TODO 39: POST - crear nuevo producto
        @PostMapping
        @ResponseBody
        public Product createProduct(@RequestBody Product product) {
            return productService.addProduct(product);
        }

        // TODO 39: PUT - actualizar producto
        @PutMapping("/{id}")
        @ResponseBody
        public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
            return productService.updateProduct(id, product);
        }

        // TODO 39: DELETE - eliminar producto
        @DeleteMapping("/{id}")
        @ResponseBody
        public void deleteProduct(@PathVariable Long id) {
            productService.deleteProduct(id);
        }
    }

