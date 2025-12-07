package com.demo.controller;

import com.demo.Service.MedicineService;
import com.demo.Service.UserService;
import com.demo.model.AppUser;
import com.demo.model.Medicine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private MedicineService medicineService;

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("totalUsers", userService.findAllUsers().size());
        model.addAttribute("totalMedicines", medicineService.getAllMedicines().size());
        return "admin-dashboard";
    }

    @GetMapping("/admin/users")
    public String users(Model model) {
        List<AppUser> users = userService.findAllUsers();
        model.addAttribute("users", users);
        return "users-list";
    }

    @GetMapping("/admin/reports")
    public String reports(Model model) {

        List<Medicine> all = medicineService.getAllMedicines();

        List<Medicine> lowStock = all.stream()
                .filter(m -> {
                    try {
                        return Integer.parseInt(m.getQuantity()) < 5;
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());

        List<Medicine> expirySoon = all.stream()
                .filter(m -> m.getExpiryDate() != null &&
                        m.getExpiryDate().isBefore(LocalDate.now().plusDays(30)) &&
                        m.getExpiryDate().isAfter(LocalDate.now()))
                .collect(Collectors.toList());

        model.addAttribute("lowStockList", lowStock);
        model.addAttribute("expirySoonList", expirySoon);

        return "reports";
    }
}
