package com.verto.quiz_app.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.verto.quiz_app.entity.Question;
import com.verto.quiz_app.repository.QuestionRepository;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public void run(String... args) throws Exception {
        questionRepository.saveAll(
                List.of(
                        new Question(null, "Which framework was used to build this app?", "React", "Angular", "Vue",
                                "jQuery", "B"),
                        new Question(
                                null,
                                "What is Verto's primary mission as a fintech company?",
                                "To help users track personal expenses",
                                "To simplify cross-border B2B payments for businesses",
                                "To create a social media platform for traders",
                                "To build an e-commerce marketplace",
                                "B"),
                        new Question(
                                null,
                                "What IP does 'localhost' typically resolve to?",
                                "127.0.0.1",
                                "::1",
                                "Depends on the system's hosts file and IP stack",
                                "192.168.0.1",
                                "C"),
                        new Question(
                                null,
                                "Why should Verto consider Mouli for this role?",
                                "Sleeps less, learns more",
                                "Debugs with patience, adapts with speed",
                                "Writes code and rewrites with better logic",
                                "All of the above (plus a killer growth mindset)",
                                "D")

                )

        );
    }

}
