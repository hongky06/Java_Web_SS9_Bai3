package org.example.java_web_ss8_bai3.Controller;

import org.example.java_web_ss8_bai3.Model.WithdrawDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/atm")
public class WithdrawController {

    @GetMapping("/withdraw")
    public String showForm(Model model) {
        model.addAttribute("withdrawDTO", new WithdrawDTO());
        return "withdraw-view"; // Sẽ tìm file /WEB-INF/Views/withdraw-view.html
    }

    @PostMapping("/submit")
    public String handle(@Valid @ModelAttribute("withdrawDTO") WithdrawDTO dto,
                         BindingResult result, Model model) {
        if (result.hasErrors()) return "withdraw-view";
        model.addAttribute("msg", "Rút thành công: " + dto.getWithdrawAmount());
        return "success";
    }
}