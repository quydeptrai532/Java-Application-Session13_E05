package com.example.ex05.controller;

import com.example.ex05.entity.Prescription;
import com.example.ex05.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @GetMapping
    public String list(Model model, @RequestParam(required = false) String keyword) {
        List<Prescription> list;
        if (keyword != null && !keyword.isEmpty()) {
            list = prescriptionService.searchByPatientCode(keyword);
        } else {
            list = prescriptionService.getAllPrescriptions();
        }
        model.addAttribute("prescriptions", list);
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "add";
    }

    @PostMapping("/add")
    public String savePrescription(@ModelAttribute Prescription prescription, RedirectAttributes redirectAttrs) {
        try {
            prescriptionService.createPrescription(prescription);
            redirectAttrs.addFlashAttribute("successMsg", "Thêm đơn thuốc thành công!");
            return "redirect:/prescriptions";
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("errorMsg", e.getMessage());
            return "redirect:/prescriptions/add";
        }
    }
}