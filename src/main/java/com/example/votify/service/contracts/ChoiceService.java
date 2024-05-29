package com.example.votify.service.contracts;

import com.example.votify.domain.answer.Choice;

import java.util.List;


public interface ChoiceService {
    Choice save(Choice choice);
    List<Choice> saveAll(List<Choice> choices);

    Choice findById(Long id);
}


