package com.example.votify.service.contracts;

import com.example.votify.domain.answer.Choice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ChoiceService {

    Choice save(Choice choice);

    List<Choice> saveAll(List<Choice> choices);

    Choice findById(Long id);


    void deleteById(Long id);
}


