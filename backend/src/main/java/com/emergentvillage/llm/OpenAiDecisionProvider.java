package com.emergentvillage.llm;

import com.emergentvillage.action.NpcAction;
import com.emergentvillage.npc.NpcContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
@org.springframework.context.annotation.Primary
public class OpenAiDecisionProvider implements NpcDecisionProvider {

    private final RestTemplate restTemplate;
    private final PromptBuilder promptBuilder;
    private final ObjectMapper objectMapper;
    private final MockDecisionProvider fallbackProvider;

    @Value("${llm.openai.api-key:null}")
    private String apiKey;

    @Value("${llm.openai.base-url:https://api.openai.com/v1}")
    private String baseUrl;

    @Value("${llm.openai.model:gpt-3.5-turbo}")
    private String model;

    @Override
    public NpcAction decide(NpcContext context) {
        if ("null".equals(apiKey) || apiKey.isEmpty()) {
            log.warn("API Key is missing, falling back to mock provider.");
            return fallbackProvider.decide(context);
        }

        try {
            String prompt = promptBuilder.buildNpcPrompt(context);
            log.info("--- [LLM PROMPT for {}] ---\\n{}\\n-----------------------------", context.getNpc().getName(),
                    prompt);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model);
            requestBody.put("messages", List.of(
                    Map.of("role", "system", "content",
                            "You are an NPC in a survival simulation. Always respond in valid JSON."),
                    Map.of("role", "user", "content", prompt)));
            requestBody.put("temperature", 0.7);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            Map<String, Object> response = restTemplate.postForObject(baseUrl + "/chat/completions", entity, Map.class);

            if (response != null && response.containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                String content = (String) message.get("content");

                log.info("--- [LLM RESPONSE for {}] ---\\n{}\\n-----------------------------",
                        context.getNpc().getName(), content);

                // Clean up markdown if present
                content = content.replaceAll("```json", "").replaceAll("```", "").trim();

                return objectMapper.readValue(content, NpcAction.class);
            }
        } catch (Exception e) {
            log.error("Failed to call LLM API: {}. Falling back.", e.getMessage());
        }

        return fallbackProvider.decide(context);
    }
}
