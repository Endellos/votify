package com.example.votify.presentation.controllers.mvc;

import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.service.contracts.QuestionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("flow/{flowId}/questions")
    public String getQuestionsForFlow(@PathVariable Long flowId, Model model) {
        model.addAttribute("questions", questionService.getQuestionsPerFlowId(flowId));
        return "/questions-for-flow";
    }

    @GetMapping("question/{questionId}/answers")
    public String getQuestion(@PathVariable Long questionId, Model model) {
        try {
            var question = questionService.getQuestionById(questionId);

            model.addAttribute("question", question);



        } catch (EntityNotFoundException e) {
            model.addAttribute("errorCode", 404);
            model.addAttribute("errorMessage", e.getMessage());
            return "/error";
        }



        return "question";
    }

}
