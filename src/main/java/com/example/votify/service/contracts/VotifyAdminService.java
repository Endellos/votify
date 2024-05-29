package com.example.votify.service.contracts;

import com.example.votify.domain.user.Organization;
import com.example.votify.service.impl.OrganizationServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VotifyAdminService {

    List<Organization> getOrganizations();




}
