package com.coding.profile.controller;
import java.util.Map;
import java.io.IOException;
import java.util.HashMap;

import com.coding.profile.service.CodeforcesService;
import com.coding.profile.service.LeetCodeService;
import com.coding.profile.service.CodeChefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebDashboardController {

    @Autowired
    CodeforcesService codeforcesService;
    @Autowired
    LeetCodeService leetCodeService;
    @Autowired
    CodeChefService codeChefService;

    @GetMapping("/web-dashboard")
    public String webDashboardForm() {
        return "dashboard";
    }

    @PostMapping("/webdashboard")
    public String showWebStats(
            @RequestParam String leetcode,
            @RequestParam String codeforces,
            @RequestParam String codechef,
            Model model
    ) {
        // LeetCode flatten fix, as before
        Map<String, Object> rawLeet = leetCodeService.getUserStats(leetcode).toMap();
        Map<String, Object> leetcodeMap = new HashMap<>();
        try {
            Map<String, Object> data = (Map<String, Object>) rawLeet.get("data");
            if (data != null && data.get("matchedUser") != null) {
                Map<String, Object> matchedUser = (Map<String, Object>) data.get("matchedUser");
                leetcodeMap.putAll(matchedUser);
            } else if (rawLeet.containsKey("error")) {
                leetcodeMap.put("error", rawLeet.get("error"));
            } else {
                leetcodeMap.put("error", "No user found or LeetCode API unavailable");
            }
        } catch (Exception e) {
            leetcodeMap.put("error", "Failed to parse LeetCode response: " + e.getMessage());
        }
        model.addAttribute("leetcode", leetcodeMap);

        model.addAttribute("codeforces", codeforcesService.getUserStats(codeforces).toMap());
        try {
            model.addAttribute("codechef", codeChefService.getUserStats(codechef));
        } catch (IOException e) {
            model.addAttribute("codechef", Map.of("error", "Could not fetch CodeChef stats: " + e.getMessage()));
        }

        return "dashboard";
    }
}
