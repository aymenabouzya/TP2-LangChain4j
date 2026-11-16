package ma.aymen.tp2;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import ma.aymen.tp2.llm.LlmClient;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("chatBean") @ViewScoped
public class ChatBean implements Serializable {
    @Serial private static final long serialVersionUID = 1L;
    @Inject private LlmClient llmClient;
    private String question;
    private String role = "assistant";
    private final List<Message> messages = new ArrayList<>();
    public void send() {
        if (question == null || question.isBlank()) return;
        if (messages.isEmpty()) llmClient.setSystemRole(systemPrompt(role));
        String prompt = question.trim();
        messages.add(new Message("Vous", prompt));
        try { messages.add(new Message("Assistant", llmClient.chat(prompt))); }
        catch (RuntimeException e) { messages.add(new Message("Erreur", e.getMessage())); }
        question = "";
    }
    public void reset() { messages.clear(); llmClient.setSystemRole(systemPrompt(role)); }
    private String systemPrompt(String value) {
        return switch (value) {
            case "translator" -> "Traduis chaque message en anglais, sans commentaire.";
            case "tutor" -> "Tu es un enseignant patient. Explique clairement en français.";
            default -> "Tu es un assistant utile. Réponds en français.";
        };
    }
    public String getQuestion(){return question;} public void setQuestion(String v){question=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
    public List<Message> getMessages(){return messages;}
    public record Message(String author,String text) implements Serializable {}
}
