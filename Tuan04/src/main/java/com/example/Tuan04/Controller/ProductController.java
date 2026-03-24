package com.example.Tuan04.Controller;

import com.example.Tuan04.Service.CategoryService;
import com.example.Tuan04.Service.ProductService;
import com.example.Tuan04.model.Category;
import com.example.Tuan04.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String Index(
            @RequestParam(value = "categoryId", defaultValue = "0") Integer categoryId,
            @RequestParam(value = "keyword", defaultValue = "") String keyword,
            @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
            @RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "ASC") String sortDir,
            Model model) {
        
        Integer filterCategory = categoryId == 0 ? null : categoryId;
        Page<Product> productPage = productService.getAll(pageNo, 5, sortBy, sortDir, keyword, filterCategory);

        model.addAttribute("listproduct", productPage.getContent());
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("totalItems", productPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("categories", categoryService.getAll());
        
        return "product/products";
    }

    @GetMapping("/user")
    public String UserView(
            @RequestParam(value = "categoryId", defaultValue = "0") Integer categoryId,
            @RequestParam(value = "keyword", defaultValue = "") String keyword,
            @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
            @RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "ASC") String sortDir,
            Model model) {
        
        Integer filterCategory = categoryId == 0 ? null : categoryId;
        Page<Product> productPage = productService.getAll(pageNo, 5, sortBy, sortDir, keyword, filterCategory);

        model.addAttribute("listproduct", productPage.getContent());
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("totalItems", productPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("categories", categoryService.getAll());
        
        return "product/user";
    }

    // Trong ProductController.java

    @GetMapping("/create")
    public String Create(Model model) {
        Product product = new Product();
        product.setCategory(new Category()); // QUAN TRỌNG: Khởi tạo để tránh lỗi null trong template

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAll()); // Gửi danh sách để hiện dropdown
        return "product/create";
    }

    @PostMapping("/create")
    public String Create(@Valid @ModelAttribute("product") Product newProduct,
            BindingResult result,
            @RequestParam("imageProduct") MultipartFile imageProduct,
            Model model) {
        if (newProduct.getCategory() == null || newProduct.getCategory().getId() == 0) {
            result.rejectValue("category", "error.category", "Vui lòng chọn danh mục");
        }
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/create";
        }

        productService.updateImage(newProduct, imageProduct);
        productService.add(newProduct);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String Edit(@PathVariable("id") int id, Model model) {
        Product find = productService.get(id);
        if (find == null) {
            return "error/404"; // trang lỗi tùy chỉnh
        }
        model.addAttribute("product", find);
        model.addAttribute("categories", categoryService.getAll());
        return "product/edit";
    }

    @GetMapping("/delete/{id}")
    public String Delete(@PathVariable("id") int id) {
        productService.delete(id);
        return "redirect:/products";
    }

    @PostMapping("/edit")
    public String Edit(@Valid @ModelAttribute("product") Product editProduct,
            BindingResult result,
            @RequestParam("imageProduct") MultipartFile imageProduct,
            Model model) {
        if (editProduct.getCategory() == null || editProduct.getCategory().getId() == 0) {
            result.rejectValue("category", "error.category", "Vui lòng chọn danh mục");
        }
        if (result.hasErrors()) {
            model.addAttribute("product", editProduct);
            model.addAttribute("categories", categoryService.getAll());
            return "product/edit";
        }

        if (imageProduct != null && !imageProduct.isEmpty()) {
            productService.updateImage(editProduct, imageProduct); // cập nhật ảnh nếu có
        }

        productService.update(editProduct); // cập nhật sản phẩm
        return "redirect:/products";
    }
}
