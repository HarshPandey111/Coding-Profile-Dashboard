package com.coding.profile.service;

import org.springframework.stereotype.Service;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.text.Document;

@Service
public class CodeChefService {

    public Map<String, String> getUserStats(String handle) throws IOException {
        String url = "https://www.codechef.com/users/" + handle;
        Document doc = Jsoup.connect(url).get();

        Map<String, String> stats = new HashMap<>();
        String rating = doc.select(".rating-number").first().text();
        String stars = doc.select(".rating-star").first().text();

        stats.put("handle", handle);
        stats.put("rating", rating);
        stats.put("stars", stars);

        return stats;
    }
}
