package com.example.demo.controller;


import com.example.demo.dto.QuestionResponseDTO;
import com.example.demo.dto.SubmitRequestDTO;
import com.example.demo.dto.SubmitResponseDTO;
import com.example.demo.model.QuizQuestion;
import com.example.demo.service.QuizService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @GetMapping("/questions")
    public ResponseEntity<List<QuestionResponseDTO>> getQuestions() {
        return ResponseEntity.ok(service.getAllQuestions());
    }

    @PostMapping("/submit")
    public ResponseEntity<SubmitResponseDTO> submitQuiz(@RequestBody SubmitRequestDTO dto) {
        return ResponseEntity.ok(service.calculateScore(dto));
    }

    @PostMapping("/question")
    public ResponseEntity<String> addQuestion(@RequestBody QuizQuestion question) {
        service.addQuestion(question);
        return ResponseEntity.status(201).body("Question Added Successfully!");
    }
}



