package com.example.typingspeed;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class TypingController {

    private List<String> paragraphs = Arrays.asList(

            "Programming is a skill that improves with consistent practice and logical thinking. "
                    + "Developers must understand problem solving techniques, data structures, and algorithms. "
                    + "With patience and dedication, anyone can become a skilled software engineer.",

            "Cloud computing has transformed the way businesses operate in the modern world. "
                    + "It provides scalable resources, cost efficiency, and global accessibility. "
                    + "Companies now rely heavily on cloud platforms to deploy applications quickly and securely.",

            "Typing speed is an essential skill in today's digital environment. "
                    + "Faster typing improves productivity and reduces time spent on documentation. "
                    + "Regular focused practice helps in increasing both speed and accuracy over time.",

            "Technology evolves rapidly and continuous learning is important for success. "
                    + "Developers must adapt to new frameworks, tools, and programming paradigms. "
                    + "Strong fundamentals make it easier to understand advanced concepts.");

    private List<String> shuffledParagraphs = new ArrayList<>(paragraphs);
    private Random random = new Random();

    @GetMapping("/paragraph")
    public String getParagraph() {

        if (shuffledParagraphs.isEmpty()) {
            shuffledParagraphs = new ArrayList<>(paragraphs);
            Collections.shuffle(shuffledParagraphs);
        }

        return shuffledParagraphs.remove(0);
    }

    @PostMapping("/calculate")
    public Map<String, Double> calculate(
            @RequestParam String original,
            @RequestParam String typed,
            @RequestParam double time) {

        int wordCount = typed.trim().isEmpty() ? 0 : typed.trim().split("\\s+").length;
        double wpm = time == 0 ? 0 : (wordCount / time) * 60;

        int correctChars = 0;
        for (int i = 0; i < typed.length() && i < original.length(); i++) {
            if (typed.charAt(i) == original.charAt(i)) {
                correctChars++;
            }
        }

        int maxLength = Math.max(original.length(), typed.length());
        double accuracy = maxLength == 0 ? 0 : ((double) correctChars / maxLength) * 100;

        // Round to 2 decimal places
        wpm = Math.round(wpm * 100.0) / 100.0;
        accuracy = Math.round(accuracy * 100.0) / 100.0;

        Map<String, Double> result = new HashMap<>();
        result.put("wpm", wpm);
        result.put("accuracy", accuracy);

        return result;
    }
}