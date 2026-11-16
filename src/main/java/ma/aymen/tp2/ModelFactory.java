package ma.aymen.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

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
}
