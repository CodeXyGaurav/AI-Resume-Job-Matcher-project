package com.resumematcher.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class SkillExtractionService {

    @Value("${openai.api.key:}")
    private String openaiApiKey;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Common technical skills for fallback
    private final Set<String> commonSkills = Set.of(
            "Java", "Python", "JavaScript", "TypeScript", "React", "Angular", "Vue.js", "Node.js",
            "Spring Boot", "Spring", "Hibernate", "JPA", "MySQL", "PostgreSQL", "MongoDB",
            "Docker", "Kubernetes", "AWS", "Azure", "GCP", "Jenkins", "Git", "GitHub",
            "REST API", "GraphQL", "Microservices", "Agile", "Scrum", "DevOps", "CI/CD",
            "HTML", "CSS", "SASS", "Bootstrap", "Tailwind", "Redux", "Express.js",
            "C++", "C#", ".NET", "PHP", "Laravel", "Django", "Flask", "Ruby", "Rails",
            "Golang", "Rust", "Kotlin", "Swift", "Flutter", "React Native", "Xamarin",
            "Machine Learning", "AI", "Data Science", "TensorFlow", "PyTorch", "Pandas",
            "NumPy", "Scikit-learn", "Elasticsearch", "Redis", "RabbitMQ", "Kafka");

    public List<String> extractSkills(String text) {
        if (openaiApiKey != null && !openaiApiKey.isEmpty()) {
            try {
                return extractSkillsWithOpenAI(text);
            } catch (Exception e) {
                System.err.println("OpenAI extraction failed, falling back to pattern matching: " + e.getMessage());
            }
        }

        return extractSkillsWithPatternMatching(text);
    }

    private List<String> extractSkillsWithOpenAI(String text) throws Exception {
        String prompt = "Extract technical skills from this resume/job description. Return only a JSON array of skills: "
                + text;

        String requestBody = objectMapper.writeValueAsString(Map.of(
                "model", "gpt-3.5-turbo",
                "messages", List.of(Map.of(
                        "role", "user",
                        "content", prompt)),
                "max_tokens", 500,
                "temperature", 0.3));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Authorization", "Bearer " + openaiApiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            JsonNode jsonResponse = objectMapper.readTree(response.body());
            String content = jsonResponse.path("choices").get(0).path("message").path("content").asText();

            // Parse the JSON array from the response
            try {
                JsonNode skillsArray = objectMapper.readTree(content);
                List<String> skills = new ArrayList<>();
                for (JsonNode skill : skillsArray) {
                    skills.add(skill.asText());
                }
                return skills;
            } catch (Exception e) {
                // If JSON parsing fails, fall back to pattern matching
                return extractSkillsWithPatternMatching(text);
            }
        } else {
            throw new RuntimeException("OpenAI API call failed with status: " + response.statusCode());
        }
    }

    private List<String> extractSkillsWithPatternMatching(String text) {
        Set<String> foundSkills = new HashSet<>();
        String lowerText = text.toLowerCase();

        for (String skill : commonSkills) {
            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(skill.toLowerCase()) + "\\b");
            if (pattern.matcher(lowerText).find()) {
                foundSkills.add(skill);
            }
        }

        return new ArrayList<>(foundSkills);
    }
}