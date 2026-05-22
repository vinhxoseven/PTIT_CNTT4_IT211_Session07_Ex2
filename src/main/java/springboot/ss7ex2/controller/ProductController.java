package springboot.ss7ex2.controller;

import springboot.ss7ex2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/add")
    public String addProduct() {

        productService.addProduct();

        return "OK";
    }
}