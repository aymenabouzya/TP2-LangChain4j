package ma.aymen.tp2;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;

/** Test 2: answer and token usage. */
public class Test2Couts {
    public static void main(String[] args) {
        ChatResponse response = ModelFactory.create("gemini-2.5-flash-lite").chat(UserMessage.from("Quelle est la capitale du Maroc ?"));
        System.out.println(response.aiMessage().text());
        if (response.tokenUsage() != null) {
            int input = response.tokenUsage().inputTokenCount();
            int output = response.tokenUsage().outputTokenCount();
            System.out.printf("Tokens entrée=%d, sortie=%d, total=%d%n", input, output, input + output);
            // Tarifs texte standard Gemini 2.5 Flash-Lite vérifiés le 1 décembre 2026 : $0.10/M entrée, $0.40/M sortie.
            double cost = (input * 0.10 + output * 0.40) / 1_000_000d;
            System.out.printf("Coût estimé: $%.8f ; requêtes similaires pour $1: %.0f%n", cost, cost == 0 ? 0 : Math.floor(1 / cost));
        }
    }
}
