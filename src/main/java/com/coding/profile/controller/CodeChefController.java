package com.coding.profile.controller;

import com.coding.profile.service.CodeChefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/codechef")
public class CodeChefController {

    @Autowired
    private CodeChefService codeChefService;

    @GetMapping("/user/{handle}")
    public Map<String, String> getUserStats(@PathVariable String handle) throws IOException {
        return codeChefService.getUserStats(handle);
    }

}
