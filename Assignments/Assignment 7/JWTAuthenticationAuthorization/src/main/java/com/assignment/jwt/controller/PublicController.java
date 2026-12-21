
package com.assignment.jwt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public")
public class PublicController {

    @GetMapping("/info")
    public String publicInfo() {
        return "Welcome! This is a public endpoint. No login required.";
    }
}
