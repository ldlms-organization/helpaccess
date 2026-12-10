package com.collectifseuil.helpaccess.controller;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    String home() {
        return "home";
    }

    @GetMapping("/hours")
    String hours(Model model) {
        model.addAttribute("hour", LocalTime.now().truncatedTo(ChronoUnit.SECONDS));
        return "fragments/hour :: hour";
    }
}
