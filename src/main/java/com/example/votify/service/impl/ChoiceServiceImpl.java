package com.example.votify.service.impl;

import com.example.votify.domain.answer.Choice;
import com.example.votify.persistance.ChoiceRepository;
import com.example.votify.service.contracts.ChoiceService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ChoiceServiceImpl implements ChoiceService {
    private final ChoiceRepository choiceRepository;

    public ChoiceServiceImpl(ChoiceRepository choiceRepository) {
        this.choiceRepository = choiceRepository;
    }

    @Override
    public Choice save(Choice choice) {
        return choiceRepository.save(choice);
    }

    @Override
    public List<Choice> saveAll(List<Choice> choices) {
        return choiceRepository.saveAll(choices);
    }

    @Override
    public Choice findById(Long id) {
        return choiceRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        choiceRepository.deleteById(id);
    }
}
