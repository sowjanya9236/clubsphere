package com.example.clubsphere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/myclubs")
    public String myclubs() {
        return "myclubs";
    }

    @GetMapping("/coordinator")
    public String coordinator() {
        return "coordinator";
    }

    @GetMapping("/explore")
    public String explore() {
        return "explore";
    }

    @GetMapping("/explore1")
    public String explore1() {
        return "explore1";
    }

    @GetMapping("/details")
    public String details() {
        return "details";
    }

    @GetMapping("/requests")
    public String requests() {
        return "requests";
    }

    @GetMapping("/reports")
    public String reports() {
        return "reports";
    }

    @GetMapping("/analytics")
    public String analytics() {
        return "analytics";
    }

    // HTML page for club events
    @GetMapping("/club-events-page")
    public String clubEventsPage() {
        return "club-events";
    }

    @GetMapping("/notifications")
    public String notifications() {
        return "notifications";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }
}