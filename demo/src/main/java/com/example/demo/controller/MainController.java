package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/home")
public class MainController {

    @GetMapping
    public String showCalculator() {
        return "main";
    }

    @PostMapping
    public String calculate(@RequestParam double num1,
                          @RequestParam double num2,
                          @RequestParam String operation,
                          Model model) {
        
        double result = 0;
        String error = null;

        if (operation.equals("divide") && num2 == 0) {
            error = "Ошибка: деление на ноль невозможно!";
        } else {
            switch (operation) {
                case "add":
                    result = num1 + num2;
                    break;
                case "subtract":
                    result = num1 - num2;
                    break;
                case "multiply":
                    result = num1 * num2;
                    break;
                case "divide":
                    result = num1 / num2;
                    break;
            }
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", operation);
        model.addAttribute("result", result);
        model.addAttribute("error", error);

        return "result";
    }

    @GetMapping("/converter")
    public String converter(@RequestParam(required = false) String val1,
                          @RequestParam(required = false) String val2,
                          @RequestParam(required = false, defaultValue = "0") double amount,
                          Model model) {

        double result = 0;

        if (val1 != null && val2 != null && amount > 0) {
            double rate = getConversionRate(val1, val2);
            result = amount * rate;
        }

        model.addAttribute("val1", val1);
        model.addAttribute("val2", val2);
        model.addAttribute("amount", amount);
        model.addAttribute("result", result);

        return "converter";
    }

    private double getConversionRate(String from, String to) {
        if (from.equals(to)) {
            return 1.0;
        }

        if (from.equals("RUB") && to.equals("USD")) return 0.011;
        if (from.equals("RUB") && to.equals("EUR")) return 0.010;
        if (from.equals("RUB") && to.equals("GBP")) return 0.0085;

        if (from.equals("USD") && to.equals("RUB")) return 90.0;
        if (from.equals("USD") && to.equals("EUR")) return 0.92;
        if (from.equals("USD") && to.equals("GBP")) return 0.79;

        if (from.equals("EUR") && to.equals("RUB")) return 100.0;
        if (from.equals("EUR") && to.equals("USD")) return 1.09;
        if (from.equals("EUR") && to.equals("GBP")) return 0.86;

        if (from.equals("GBP") && to.equals("RUB")) return 118.0;
        if (from.equals("GBP") && to.equals("USD")) return 1.27;
        if (from.equals("GBP") && to.equals("EUR")) return 1.16;

        return 1.0;
    }
}
