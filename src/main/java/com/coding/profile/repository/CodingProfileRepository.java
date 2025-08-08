package com.coding.profile.repository;

import com.coding.profile.model.CodingProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CodingProfileRepository extends JpaRepository<CodingProfile, Long> {
    List<CodingProfile> findByUserId(Long userId);
}
