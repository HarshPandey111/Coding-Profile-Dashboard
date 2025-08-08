package com.coding.profile.controller;

import com.coding.profile.service.CodeforcesService;
import com.coding.profile.service.LeetCodeService;
import com.coding.profile.service.CodeChefService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    CodeforcesService codeforcesService;

    @Autowired
    LeetCodeService leetCodeService;

    @Autowired
    CodeChefService codeChefService;

    @GetMapping("/")
    public String dashboardForm() {
        return "dashboard";
    }

    @PostMapping("/dashboard")
    public String showStats(
            @RequestParam String leetcode,
            @RequestParam String codeforces,
            @RequestParam String codechef,
            Model model
    ) {
        // LeetCode
        Map<String, Object> leetcodeMap = new HashMap<>();
        try {
            Map<String, Object> rawLeet = leetCodeService.getUserStats(leetcode).toMap();
            Map<String, Object> data = rawLeet.containsKey("data") ? (Map<String, Object>) rawLeet.get("data") : null;
            if (data != null && data.get("matchedUser") != null) {
                Map<String, Object> matchedUser = (Map<String, Object>) data.get("matchedUser");
                if (matchedUser != null && !matchedUser.isEmpty()) {
                    leetcodeMap.putAll(matchedUser);
                } else {
                    leetcodeMap.put("error", "LeetCode user/profile not found.");
                }
            } else if (rawLeet.containsKey("error")) {
                leetcodeMap.put("error", rawLeet.get("error"));
            } else {
                leetcodeMap.put("error", "No user found or LeetCode API unavailable");
            }
        } catch (Exception e) {
            leetcodeMap.put("error", "Failed to parse LeetCode response: " + e.getMessage());
        }
        model.addAttribute("leetcode", leetcodeMap);

        // Codeforces
        Map<String, Object> cfMap = new HashMap<>();
        try {
            Map<String, ?> rawCF = codeforcesService.getUserStats(codeforces).toMap();
            cfMap.putAll(rawCF);  // safe cast
        } catch (Exception e) {
            cfMap.put("error", "Could not fetch Codeforces stats: " + e.getMessage());
        }
        model.addAttribute("codeforces", cfMap);

        // CodeChef
        Map<String, Object> ccMap = new HashMap<>();
        try {
            Map<String, ?> rawCC = codeChefService.getUserStats(codechef);
            ccMap.putAll(rawCC);  // safe cast
        } catch (IOException e) {
            ccMap.put("error", "Could not fetch CodeChef stats: " + e.getMessage());
        }
        model.addAttribute("codechef", ccMap);

        return "dashboard";
    }
}
