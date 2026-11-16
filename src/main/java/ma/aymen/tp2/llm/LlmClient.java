package ma.aymen.tp2.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;
import java.io.Serial;
import java.io.Serializable;

@Dependent
public class LlmClient implements Serializable {
    @Serial private static final long serialVersionUID = 1L;
    private final ChatMemory memory;
    private final Assistant assistant;
    private final String conversationId = java.util.UUID.randomUUID().toString();
    public LlmClient() {
        String key = System.getenv("GEMINI_KEY");
        if (key == null || key.isBlank()) throw new IllegalStateException("Configurez GEMINI_KEY dans Payara.");
        var model = GoogleGenAiChatModel.builder().apiKey(key).modelName("gemini-2.5-flash").temperature(0.7).build();
        memory = MessageWindowChatMemory.withMaxMessages(20);
        assistant = AiServices.builder(Assistant.class).chatModel(model).chatMemoryProvider(id -> memory).build();
    }
    public void setSystemRole(String role) {
        memory.clear();
        if (role != null && !role.isBlank()) memory.add(SystemMessage.from(role));
    }
    public String chat(String prompt) { return assistant.chat(conversationId, prompt); }
}
