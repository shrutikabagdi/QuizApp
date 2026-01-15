package com.example.demo.service;

import com.example.demo.dto.QuestionResponseDTO;
import com.example.demo.dto.SubmitRequestDTO;
import com.example.demo.dto.SubmitResponseDTO;
import com.example.demo.model.QuizQuestion;
import com.example.demo.model.QuizResult;
import com.example.demo.repository.QuizRepository;
import com.example.demo.repository.QuizResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final QuizRepository repository;
    private final QuizResultRepository resultRepository; // NEW

    public QuizService(QuizRepository repository,
                       QuizResultRepository resultRepository) {
        this.repository = repository;
        this.resultRepository = resultRepository;
    }

    public List<QuestionResponseDTO> getAllQuestions() {
        return repository.findAll().stream()
                .map(q -> new QuestionResponseDTO(
                        q.getId(),
                        q.getQuestion(),
                        List.of(
                                q.getOptionA(),
                                q.getOptionB(),
                                q.getOptionC(),
                                q.getOptionD()
                        )
                ))
                .toList();
    }

    public SubmitResponseDTO calculateScore(SubmitRequestDTO requestDTO) {

        int score = 0;
        int total = repository.findAll().size();

        for (Map.Entry<Integer, String> entry :
                requestDTO.getAnswers().entrySet()) {

            int questionId = entry.getKey();
            String userAnswer = entry.getValue();

            QuizQuestion question;

            try {
                question = repository.findById(questionId);
            } catch (Exception e) {
                continue;
            }

            if (question.getCorrectOption()
                    .equalsIgnoreCase(userAnswer)) {
                score++;
            }
        }

        // ✅ SAVE RESULT IN DB
        QuizResult result = new QuizResult(
                requestDTO.getUsername(),
                score,
                total
        );
        resultRepository.save(result);

        return new SubmitResponseDTO(score, total);
    }

    public void addQuestion(QuizQuestion question) {
        repository.save(question);
    }
}













//package com.example.demo.service;
//
//
//import com.example.demo.dto.QuestionResponseDTO;
//import com.example.demo.dto.SubmitRequestDTO;
//import com.example.demo.dto.SubmitResponseDTO;
//import com.example.demo.model.QuizQuestion;
//import com.example.demo.repository.QuizRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//@Service
//public class QuizService {
//
//    private final QuizRepository repository;
//
//    public QuizService(QuizRepository repository) {
//        this.repository = repository;
//    }
//
//    public List<QuestionResponseDTO> getAllQuestions() {
//        return repository.findAll().stream()
//                .map(q -> new QuestionResponseDTO(
//                        q.getId(),
//                        q.getQuestion(),
//                        List.of(
//                                q.getOptionA(),
//                                q.getOptionB(),
//                                q.getOptionC(),
//                                q.getOptionD()
//                        )
//                ))
//                .toList();
//    }
//
//    public SubmitResponseDTO calculateScore(SubmitRequestDTO requestDTO) {
//
//        int score = 0;
//        int total = repository.findAll().size();
//
//        for (Map.Entry<Integer, String> entry : requestDTO.getAnswers().entrySet()) {
//
//            int questionId = entry.getKey();
//            String userAnswer = entry.getValue();
//
//            QuizQuestion question;
//
//            try {
//                question = repository.findById(questionId);
//            } catch (Exception e) {
//                continue; // skip invalid question ID
//            }
//
//            if (question.getCorrectOption().equalsIgnoreCase(userAnswer)) {
//                score++;
//            }
//        }
//
//        return new SubmitResponseDTO(score, total);
//    }
//
//    public void addQuestion(QuizQuestion question) {
//        repository.save(question);
//    }
//
//}




//package com.example.demo.service;
//
//
//import com.example.demo.dto.QuestionResponseDTO;
//import com.example.demo.dto.SubmitRequestDTO;
//import com.example.demo.dto.SubmitResponseDTO;
//import com.example.demo.model.QuizQuestion;
//import com.example.demo.repository.QuizRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Service
//public class QuizService {
//
//    private final QuizRepository repository;
//
//    public QuizService(QuizRepository repository) {
//        this.repository = repository;
//    }
//
//    public List<QuestionResponseDTO> getAllQuestions() {
//        return repository.findAll().stream()
//                .map(q -> new QuestionResponseDTO(
//                        q.getId(),
//                        q.getQuestion(),
//                        List.of(q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD())
//                ))
//                .collect(Collectors.toList());
//    }
//
//    public SubmitResponseDTO calculateScore(SubmitRequestDTO requestDTO) {
//        Map<Integer, String> answers = requestDTO.getAnswers();
//
//        int score = 0;
//        int total = repository.findAll().size();
//
//        for (Map.Entry<Integer, String> entry : answers.entrySet()) {
//            int questionId = entry.getKey();
//            String givenAns = entry.getValue();
//
//            try {
//                QuizQuestion q = repository.findById(questionId);
//
//                if (q.getCorrectOption().equalsIgnoreCase(givenAns))
//                    score++;
//
//            } catch (Exception e) {
//                // invalid question ID
//            }
//        }
//
//        return new SubmitResponseDTO(score, total);
//    }
//
//    public void addQuestion(QuizQuestion question) {
//        repository.save(question);
//    }
//}
//
