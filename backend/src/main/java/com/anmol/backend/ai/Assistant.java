package com.anmol.backend.ai;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface Assistant {

    // Currently Each request is independent.
    // and has no idea what was asked before.
    @SystemMessage("""
    You are a helpful AI assistant.

    Rules:
    - Give concise answers.
    - Use bullet points whenever possible.
    - Keep answers under 150 words unless requested.
    """)
    String chat(@UserMessage String message);
}