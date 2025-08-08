package com.coding.profile.controller;

import com.coding.profile.service.LeetCodeService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leetcode")
public class LeetCodeController {

    @Autowired
    private LeetCodeService leetCodeService;

    @GetMapping("/user/{handle}")
    public String getUserStats(@PathVariable String handle) {
        JSONObject stats = leetCodeService.getUserStats(handle);
        return stats.toString(2);
    }
}
