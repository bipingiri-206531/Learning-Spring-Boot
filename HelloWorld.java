package com.bpnshuttle.coding.learningSpringBootApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping("/bpn")
    public String hello() {
        return "Hello world from bipin";
    }
}
