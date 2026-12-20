package com.anmol.backend.config;

import com.anmol.backend.ai.Assistant;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.anmol.backend.ai.MemoryAssistant;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;

@Configuration
public class LangChainConfig {

    @Value("${groq.api.key}")
    private String apiKey;

    @Bean
    public MemoryAssistant memoryAssistant() {

        // Create Groq model
        OpenAiChatModel model =
                OpenAiChatModel.builder()
                        .apiKey(apiKey)
                        .baseUrl("https://api.groq.com/openai/v1")
                        .modelName("openai/gpt-oss-120b")
                        // .modelName("llama-3.3-70b-versatile")
                        .build();

        return AiServices.builder(MemoryAssistant.class)

                // AI model used for responses
                .chatModel(model)

                // Create separate memory for each session
                .chatMemoryProvider(memoryId ->

                        // Store last 50 messages
                        MessageWindowChatMemory.withMaxMessages(50))
                .build();
    }
}
