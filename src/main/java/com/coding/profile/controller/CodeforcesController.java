package com.coding.profile.controller;

import com.coding.profile.service.CodeforcesService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/codeforces")
public class CodeforcesController {

    @Autowired
    private CodeforcesService codeforcesService;

    @GetMapping("/user/{handle}")
    public String getUserStats(@PathVariable String handle) {
        JSONObject stats = codeforcesService.getUserStats(handle);
        return stats.toString(2); // formatted JSON
    }
}
