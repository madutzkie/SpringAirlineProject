package com.project.madz.airline.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Error Controller
 */
@Controller
public class ErrorController {

    @GetMapping("/error")
    public String errorPage() {
        return "error";
    }
    
    
}
