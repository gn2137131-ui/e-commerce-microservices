package com.rainbowforest.productcatalogservice.controller;

import com.rainbowforest.productcatalogservice.entity.Product;
import com.rainbowforest.productcatalogservice.http.header.HeaderGenerator;
import com.rainbowforest.productcatalogservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/catalog") // 🔥 Giữ nguyên để khớp định tuyến từ Gateway (/api/catalog/**)
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private HeaderGenerator headerGenerator;

    // ==========================================
    // API THÊM MỚI SẢN PHẨM BALO (MỚI BỔ SUNG)
    // ==========================================
    // ==========================================
    // API THÊM MỚI SẢN PHẨM BALO (ĐÃ KHỬ LỖI 500)
    // ==========================================
    @PostMapping(value = "/products")
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        // 1. Kiểm tra dữ liệu thô đầu vào
        if (product == null || product.getProductName() == null || product.getPrice() == null) {
            return new ResponseEntity<>("Dữ liệu không hợp lệ: Thiếu tên hoặc giá tiền!", HttpStatus.BAD_REQUEST);
        }

        try {
            // 2. Thực hiện lưu vào DB thông qua Service chuẩn của bạn
            Product savedProduct = productService.addProduct(product);

            // 3. TRẢ VỀ TRỰC TIẾP: Bỏ qua cục headerGenerator phức tạp đang bị lỗi để thông
            // mạch API
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace(); // In toàn bộ log lỗi thực tế ra Terminal để xem
            return new ResponseEntity<>("Lỗi hệ thống tại Service/DB: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
     // ==========================================
    // CÁC API GET TRUY VẤN DỮ LIỆU (GIỮ NGUYÊN)
    // ==========================================

    @GetMapping(value = "/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProduct();
        if (!products.isEmpty()) {
            return new ResponseEntity<List<Product>>(
                    products,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<List<Product>>(
                headerGenerator.getHeadersForError(),
                HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/products", params = "category")
    public ResponseEntity<List<Product>> getAllProductByCategory(@RequestParam("category") String category) {
        List<Product> products = productService.getAllProductByCategory(category);
        if (!products.isEmpty()) {
            return new ResponseEntity<List<Product>>(
                    products,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<List<Product>>(
                headerGenerator.getHeadersForError(),
                HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/products/{id}")
    public ResponseEntity<Product> getOneProductById(@PathVariable("id") long id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return new ResponseEntity<Product>(
                    product,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<Product>(
                headerGenerator.getHeadersForError(),
                HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/products", params = "name")
    public ResponseEntity<List<Product>> getAllProductsByName(@RequestParam("name") String name) {
        List<Product> products = productService.getAllProductsByName(name);
        if (!products.isEmpty()) {
            return new ResponseEntity<List<Product>>(
                    products,
                    headerGenerator.getHeadersForSuccessGetMethod(),
                    HttpStatus.OK);
        }
        return new ResponseEntity<List<Product>>(
                headerGenerator.getHeadersForError(),
                HttpStatus.NOT_FOUND);
    }
}