package com.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller for handling even/odd number checking requests.
 */
@Controller
public class EvenOddController {
    
    /**
     * Shows the main form page.
     */
    @GetMapping("/")
    public String showForm() {
        return "index";
    }
    
    /**
     * Handles the form submission and checks if the number is even or odd.
     */
    @PostMapping("/check")
    public String checkNumber(@RequestParam("number") String numberInput, Model model) {
        try {
            int number = Integer.parseInt(numberInput);
            boolean isEven = number % 2 == 0;
            
            model.addAttribute("number", number);
            model.addAttribute("isEven", isEven);
            model.addAttribute("result", isEven ? "EVEN" : "ODD");
            model.addAttribute("hasResult", true);
            
        } catch (NumberFormatException e) {
            model.addAttribute("error", "Please enter a valid integer.");
            model.addAttribute("hasResult", false);
        }
        
        return "index";
    }
}
