package com.coding.profile.service;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Service;
import org.json.JSONObject;

@Service
public class LeetCodeService {
    public JSONObject getUserStats(String handle) {
        String url = "https://leetcode.com/graphql";

        // GraphQL query - update fields as needed
        String query = "{"
            + "  matchedUser(username: \"" + handle + "\") {"
            + "    username"
            + "    profile {"
            + "      realName"
            + "      ranking"
            + "      reputation"
            + "    }"
            + "    submitStats {"
            + "      acSubmissionNum {"
            + "        difficulty"
            + "        count"
            + "        submissions"
            + "      }"
            + "    }"
            + "  }"
            + "}";

        JSONObject payload = new JSONObject();
        payload.put("operationName", "");
        payload.put("variables", new JSONObject());
        payload.put("query", query);

        // Custom headers (important for LeetCode to avoid 403 error)
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Referer", "https://leetcode.com");
        headers.add("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/120.0.0.0");

        HttpEntity<String> entity = new HttpEntity<>(payload.toString(), headers);
        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );
            // Check if LeetCode returned any error HTTP status
            if (response.getStatusCode().is2xxSuccessful()) {
                return new JSONObject(response.getBody());
            } else {
                JSONObject err = new JSONObject();
                err.put("error", "LeetCode API HTTP error: " + response.getStatusCode());
                return err;
            }
        } catch (Exception e) {
            JSONObject err = new JSONObject();
            err.put("error", "LeetCode fetch failed: " + e.getMessage());
            return err;
        }
    }
}
