package com.example.salonmanagement.controller;

import com.example.salonmanagement.entity.*;
import com.example.salonmanagement.repository.*;
import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final CustomerRepository customerRepository;
    private final BookingRepository bookingRepository;
    private final EmployeeRepository employeeRepository;
    private final ProductRepository productRepository;
    private final PromotionRepository promotionRepository;
    private final PaymentRepository paymentRepository;
    private final ServiceRepository serviceRepository;

    // 🧍‍♂️ Khách hàng
    @GetMapping("/customers")
    public String customersPage(Model model) {
        model.addAttribute("customers", customerRepository.findAll());
        return "customer/customers";
    }

    @GetMapping("/customers/add")
    public String addCustomerPage(Model model) {
        model.addAttribute("customer", new CustomerEntity());
        return "customer/add-customer";
    }

    // 📅 Đặt lịch
    @GetMapping("/bookings")
    public String bookingsPage(Model model) {
        model.addAttribute("bookings", bookingRepository.findAll());
        return "booking/bookings";
    }

    @GetMapping("/bookings/add")
    public String addBookingPage(Model model) {
        model.addAttribute("booking", new BookingEntity());
        return "booking/add-booking";
    }

    // 👩‍💼 Nhân viên
    @GetMapping("/employees")
    public String employeesPage(Model model) {
        model.addAttribute("employees", employeeRepository.findAll());
        return "employee/employees";
    }

    @GetMapping("/employees/add")
    public String addEmployeePage(Model model) {
        model.addAttribute("employee", new EmployeeEntity());
        return "employee/add-employee";
    }

    // 💆 Dịch vụ
    @GetMapping("/services")
    public String servicesPage(Model model) {
        model.addAttribute("services", serviceRepository.findAll());
        return "service/services";
    }

    @GetMapping("/services/add")
    public String addServicePage(Model model) {
        model.addAttribute("service", new ServiceEntity());
        return "service/add-service";
    }

    // 🧴 Sản phẩm
    @GetMapping("/products")
    public String productsPage(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "product/products";
    }

    @GetMapping("/products/add")
    public String addProductPage(Model model) {
        model.addAttribute("product", new ProductEntity());
        return "product/add-product";
    }

    // 🎁 Khuyến mãi
    @GetMapping("/promotions")
    public String promotionsPage(Model model) {
        model.addAttribute("promotions", promotionRepository.findAll());
        return "promotion/promotions";
    }

    @GetMapping("/promotions/add")
    public String addPromotionPage(Model model) {
        model.addAttribute("promotion", new PromotionEntity());
        return "promotion/add-promotion";
    }

    // 💳 Thanh toán
    @GetMapping("/payments")
    public String paymentsPage(Model model) {
        model.addAttribute("payments", paymentRepository.findAll());
        return "payment/payments";
    }

    @GetMapping("/payments/add")
    public String addPaymentPage(Model model) {
        model.addAttribute("payment", new PaymentEntity());
        return "payment/add-payment";
    }

    // 📊 Thống kê doanh thu
    @GetMapping("/statistic")
    public String statisticPage(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate,
            @RequestParam(value = "serviceFilter", required = false) String serviceFilter,
            Model model) {

        List<Map<String, Object>> data = List.of(
                Map.of("service", "Massage", "revenue", 5000000),
                Map.of("service", "Chăm sóc da", "revenue", 3000000),
                Map.of("service", "Tạo kiểu tóc", "revenue", 2000000)
        );

        int total = data.stream().mapToInt(d -> (int) d.get("revenue")).sum();
        List<Map<String, Object>> stats = data.stream().map(d -> Map.of(
                "serviceName", d.get("service"),
                "revenue", d.get("revenue"),
                "percentage", String.format("%.1f", ((int) d.get("revenue") * 100.0 / total)) + "%"
        )).toList();

        List<Map<String, Object>> chart = data.stream().map(d -> Map.of(
                "label", d.get("service"),
                "value", d.get("revenue")
        )).toList();

        model.addAttribute("statistics", stats);
        model.addAttribute("chartData", new Gson().toJson(chart));
        model.addAttribute("totalRevenue", total);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "statistic/statistic";
    }
}
