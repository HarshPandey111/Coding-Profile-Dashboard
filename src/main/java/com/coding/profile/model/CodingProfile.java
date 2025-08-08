package com.coding.profile.model;

import jakarta.persistence.*;

@Entity
@Table(name = "coding_profiles")
public class CodingProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String platform; // e.g. "LeetCode", "Codeforces", "CodeChef"
    private String handle;   // प्लेटफॉर्म का username/userhandle

    // User का संबंध
    @ManyToOne
    @JoinColumn(name = "user_id") // foreign key column
    private User user;

    // --- Constructors ---
    public CodingProfile() {}

    public CodingProfile(String platform, String handle, User user) {
        this.platform = platform;
        this.handle = handle;
        this.user = user;
    }

    // --- Getters/Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getHandle() { return handle; }
    public void setHandle(String handle) { this.handle = handle; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
