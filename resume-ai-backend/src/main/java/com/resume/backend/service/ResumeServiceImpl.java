package com.resume.backend.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

@Service
public class ResumeServiceImpl implements ResumeService {

    private static final Logger logger = LoggerFactory.getLogger(ResumeServiceImpl.class);
    private ChatClient chatClient;

    public ResumeServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public Map<String, Object> generateResumeResponse(String userResumeDescription) throws IOException {
        logger.info("Starting resume generation for description length: {}", userResumeDescription.length());
        
        try {
            String promptString = this.loadPromptFromFile("resume_prompt.txt");
            String promptContent = this.putValuesToTemplate(promptString, Map.of(
                    "userDescription", userResumeDescription
            ));
            
            logger.debug("Generated prompt content length: {}", promptContent.length());
            
            Prompt prompt = new Prompt(promptContent);
            String response = chatClient.prompt(prompt).call().content();
            
            logger.debug("Received AI response length: {}", response.length());
            
            Map<String, Object> parsedResponse = parseMultipleResponses(response);
            
            // Ensure the response has the expected structure
            if (parsedResponse.get("data") == null) {
                logger.warn("AI response did not contain valid data structure, creating fallback response");
                parsedResponse.put("data", createFallbackResponse(userResumeDescription));
            }
            
            logger.info("Resume generation completed successfully");
            return parsedResponse;
            
        } catch (Exception e) {
            logger.error("Error in resume generation: {}", e.getMessage(), e);
            // Return a fallback response instead of throwing
            Map<String, Object> fallbackResponse = new HashMap<>();
            fallbackResponse.put("think", "Error occurred during AI processing");
            fallbackResponse.put("data", createFallbackResponse(userResumeDescription));
            return fallbackResponse;
        }
    }

    private Map<String, Object> createFallbackResponse(String userDescription) {
        Map<String, Object> fallbackData = new HashMap<>();
        
        // Create basic personal information
        Map<String, Object> personalInfo = new HashMap<>();
        personalInfo.put("fullName", "Generated Name");
        personalInfo.put("email", "");
        personalInfo.put("phoneNumber", "");
        personalInfo.put("location", "");
        personalInfo.put("linkedin", "");
        personalInfo.put("gitHub", "");
        personalInfo.put("portfolio", "");
        fallbackData.put("personalInformation", personalInfo);
        
        // Create basic summary
        fallbackData.put("summary", "Professional summary based on: " + userDescription.substring(0, Math.min(200, userDescription.length())) + "...");
        
        // Create empty arrays for other sections
        fallbackData.put("skills", new Object[0]);
        fallbackData.put("experience", new Object[0]);
        fallbackData.put("education", new Object[0]);
        fallbackData.put("certifications", new Object[0]);
        fallbackData.put("projects", new Object[0]);
        fallbackData.put("languages", new Object[0]);
        fallbackData.put("interests", new Object[0]);
        
        return fallbackData;
    }

    String loadPromptFromFile(String filename) throws IOException {
        try {
            Path path = new ClassPathResource(filename).getFile().toPath();
            return Files.readString(path);
        } catch (IOException e) {
            logger.error("Error loading prompt file: {}", filename, e);
            throw e;
        }
    }

    String putValuesToTemplate(String template, Map<String, String> values) {
        String result = template;
        for (Map.Entry<String, String> entry : values.entrySet()) {
            result = result.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> parseMultipleResponses(String response) {
        Map<String, Object> jsonResponse = new HashMap<>();
        Logger logger = LoggerFactory.getLogger(ResumeServiceImpl.class);

        try {
            // Extract content inside <think> tags
            int thinkStart = response.indexOf("<think>") + 7;
            int thinkEnd = response.indexOf("</think>");
            if (thinkStart != -1 && thinkEnd != -1 && thinkStart < thinkEnd) {
                String thinkContent = response.substring(thinkStart, thinkEnd).trim();
                jsonResponse.put("think", thinkContent);
                logger.debug("Extracted think content: {}", thinkContent.substring(0, Math.min(100, thinkContent.length())));
            } else {
                jsonResponse.put("think", null);
                logger.debug("No think tags found in response");
            }

            // Extract content that is in JSON format
            int jsonStart = response.indexOf("```json") + 7;
            int jsonEnd = response.lastIndexOf("```");
            
            if (jsonStart != -1 && jsonEnd != -1 && jsonStart < jsonEnd) {
                String jsonContent = response.substring(jsonStart, jsonEnd).trim();
                logger.debug("Extracted JSON content length: {}", jsonContent.length());
                
                try {
                    ObjectMapper objectMapper = new ObjectMapper();
                    Map<String, Object> dataContent = objectMapper.readValue(jsonContent, Map.class);
                    jsonResponse.put("data", dataContent);
                    logger.debug("Successfully parsed JSON response");
                } catch (Exception e) {
                    logger.error("Error parsing JSON content: {}", e.getMessage());
                    jsonResponse.put("data", null);
                }
            } else {
                logger.warn("No JSON content found in response");
                jsonResponse.put("data", null);
            }

        } catch (Exception e) {
            logger.error("Error parsing response: {}", e.getMessage(), e);
            jsonResponse.put("think", null);
            jsonResponse.put("data", null);
        }

        return jsonResponse;
    }
}


