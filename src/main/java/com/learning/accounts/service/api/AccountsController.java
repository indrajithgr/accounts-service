package com.learning.accounts.service.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountsController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Accounts Service";
    }
}
