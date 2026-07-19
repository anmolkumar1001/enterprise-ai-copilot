package com.anmol.backend.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface MemoryAssistant {

    @SystemMessage("""
    You are a helpful AI assistant.

    Rules:
    - Give concise answers.
    - Use bullet points whenever possible.

    Use the document content if it is relevant.
    If the answer is not present in the document, answer normally.
    """)
    @UserMessage("""
    DOCUMENT CONTENT:
    {{document}}
            
    USER QUESTION:
    {{question}}
    """)
    String chat(
            @MemoryId Long sessionId,
            @V("document") String document, // @V - variable
            @V("question") String question
    );
}