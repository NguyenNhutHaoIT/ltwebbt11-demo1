package vn.iotstar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.iotstar.service.CustomerService;

@Controller
public class HomeController {

    private final CustomerService customerService;

    // ✅ Constructor injection (Spring tự inject CustomerService)
    public HomeController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Trang chào – không cần đăng nhập
    @GetMapping("/hello")
    public String hello() {
        return "hello"; // sẽ hiển thị hello.html trong templates
    }

    // Trang danh sách khách hàng – yêu cầu đăng nhập
    @GetMapping("/customers")
    public String customers(Model model) {
        // Khởi tạo dữ liệu mẫu nếu chưa có
        customerService.createSampleData();
        // Gửi danh sách khách hàng sang view
        model.addAttribute("customers", customerService.findAll());
        return "customers"; // trả về customers.html trong templates
    }
}