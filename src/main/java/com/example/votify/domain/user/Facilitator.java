package com.example.votify.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Facilitator extends User{

    @ManyToOne
   private Organization organization;

}
