package com.re.ss8.bai1.controller;

import com.re.ss8.bai1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AddressController {

    @GetMapping("/address-form")
    public String showForm(Model model) {
        model.addAttribute("addressDto", new AddressDto());
        return "address-form";
    }

    @PostMapping("/update-address")
    public String handleUpdate(@Valid @ModelAttribute("addressDto") AddressDto addressDto,
                               BindingResult result) {


        if (result.hasErrors()) {

            return "address-form";
        }

        System.out.println("Lưu Database thành công: " + addressDto.getDetailedAddress());
        return "redirect:/success";
    }

    @GetMapping("/success")
    public String showSuccessPage() {

        return "success";
    }
}