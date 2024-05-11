package com.example.votify.persistance;

import com.example.votify.domain.idea.ContactInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContactInfoRepository extends JpaRepository<ContactInfo, String> {

    Optional<ContactInfo> findByEmail(String email);
}
