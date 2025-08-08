package com.coding.profile.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.json.JSONObject;

@Service
public class CodeforcesService {

    public JSONObject getUserStats(String handle) {
        String url = "https://codeforces.com/api/user.info?handles=" + handle;
        RestTemplate restTemplate = new RestTemplate();

        String response = restTemplate.getForObject(url, String.class);

        JSONObject json = new JSONObject(response);
        return json;
    }
}
