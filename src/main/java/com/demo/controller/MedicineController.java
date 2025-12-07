package com.demo.controller;

import com.demo.model.Medicine;
import com.demo.Service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@Controller
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    // ✅ SHOW LIST – Accessible by ALL logged in users
    @GetMapping("/medicines")
    public String listMedicines(Model model) {

        List<Medicine> medicines = medicineService.getAllMedicines();

        // LOW STOCK < 5
        List<Medicine> lowStockList = medicines.stream()
                .filter(m -> {
                    try {
                        return Integer.parseInt(m.getQuantity()) < 5;
                    } catch (Exception e) {
                        return false;
                    }
                })
                .toList();

        model.addAttribute("medicines", medicines);
        model.addAttribute("lowStockList", lowStockList);

        return "medicines";
    }

    // ✅ ADMIN ONLY – Add Form
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/medicines/add")
    public String addForm(Model model) {
        model.addAttribute("medicine", new Medicine());
        return "add-medicine";
    }

    // ✅ ADMIN ONLY – Save medicine
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/medicines/add")
    public String saveMedicine(@ModelAttribute Medicine medicine) {
        medicineService.saveMedicine(medicine);
        return "redirect:/medicines";
    }

    // ✅ ADMIN ONLY – Edit form
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/medicines/edit/{id}")
    public String editForm(@PathVariable long id, Model model) {
        model.addAttribute("medicine", medicineService.getMedicineById(id));
        return "edit-medicine";
    }

    // ✅ ADMIN ONLY – Update
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/medicines/edit")
    public String updateMedicine(@ModelAttribute Medicine medicine) {
        medicineService.saveMedicine(medicine);
        return "redirect:/medicines";
    }

    // ✅ ADMIN ONLY – Delete
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/medicines/delete/{id}")
    public String deleteMedicine(@PathVariable long id) {
        medicineService.deleteMedicine(id);
        return "redirect:/medicines";
    }

    // ✅ SEARCH – Accessible by all
    @GetMapping("/medicines/search")
    public String searchMedicines(@RequestParam String keyword, Model model) {
        List<Medicine> medicines = medicineService.searchMedicines(keyword);

        model.addAttribute("medicines", medicines);
        model.addAttribute("keyword", keyword);

        return "medicines";
    }
}
