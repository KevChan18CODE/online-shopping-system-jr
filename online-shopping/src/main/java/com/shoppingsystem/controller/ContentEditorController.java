package com.shoppingsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/editor")
public class ContentEditorController {

    @GetMapping
    public String editor() {
        return "editor";
    }
}