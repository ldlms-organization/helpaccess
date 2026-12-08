package com.collectifseuil.helpaccess.controller;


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
    String hour(Model model){
        return null;
    }
}
