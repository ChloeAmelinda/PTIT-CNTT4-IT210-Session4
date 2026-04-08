    package com.restaurant.bai4.controller;

    import org.springframework.stereotype.Controller;
    import org.springframework.ui.ModelMap;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.RequestParam;

    @Controller
    public class ProductController {

        @GetMapping("/bai4/products")
        public String showProducts(
                @RequestParam("category") String category,
                @RequestParam("limit") int limit,
                ModelMap model) {
            model.addAttribute("cat", category)
                    .addAttribute("lim", limit)
                    .addAttribute("msg", "Tìm kiếm thành công!");
            return "productList";
        }
    }

/**
 * Luồng đi của dữ liệu sẽ trải qua 4 bước chính:
 * Trình duyệt (URL) -> Controller (Spring MVC) -> ModelMap -> View (JSP)
 */