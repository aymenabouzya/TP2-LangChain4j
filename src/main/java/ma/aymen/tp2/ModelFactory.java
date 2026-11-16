package ma.aymen.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.memory.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import java.util.concurrent.ConcurrentHashMap;

/** Shared Gemini configuration for the TP 2 command-line exercises. */
public final class ModelFactory {
    private ModelFactory() {}

    public static ChatModel create() {
        return create("gemini-2.5-flash");
    }
    public static ChatModel create(String modelName) {
        String key = System.getenv("GEMINI_KEY");
        if (key == null || key.isBlank()) {
            throw new IllegalStateException("Définissez la variable d'environnement GEMINI_KEY avant de lancer le programme.");
        }
        return GoogleGenAiChatModel.builder()
                .apiKey(key)
                .modelName(modelName)
                .temperature(0.7)
                .build();
    }

    /** Keeps one bounded conversation memory per chat identifier. */
    public static ChatMemoryProvider memoryProvider(int maxMessages) {
        var memories = new ConcurrentHashMap<String, dev.langchain4j.memory.ChatMemory>();
        return id -> memories.computeIfAbsent(id, ignored -> MessageWindowChatMemory.withMaxMessages(maxMessages));
    }
}
