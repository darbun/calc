package com.example.calc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.calc.service.calcService;

@RestController
@RequestMapping("/calc")
public class calcController {

    @Autowired
    private calcService calcService;

    @GetMapping("/sum")
    public double sum(@RequestParam double a, @RequestParam double b) {
        return calcService.sum(a, b);
    }

    @GetMapping("/substract")
    public double subs(@RequestParam double a, @RequestParam double b) {
        return calcService.subs(a,b);
    }

    @GetMapping("/multiply")
    public double multi(@RequestParam double a, @RequestParam double b) {
        return calcService.multi(a,b);
    }

    @GetMapping("/divide")
    public double divide(@RequestParam double a, @RequestParam double b) {
        return calcService.divide(a,b);
    }
    
    
    
}
