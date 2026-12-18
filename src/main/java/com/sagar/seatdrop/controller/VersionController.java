package com.sagar.seatdrop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class VersionController {

    @GetMapping("/version")
    public VersionResponse version() {
        return new VersionResponse("0.0.1", String.valueOf(Runtime.version().feature()));
    }

}