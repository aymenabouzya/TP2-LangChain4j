package ma.aymen.tp2;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.service.AiServices;

/** Test 7: let the model call a small Java tool. */
public class Test7Outils {
    interface Assistant { String chat(String question); }
    static class Outils {
        @Tool("Retourne la météo simulée d'une ville pour illustrer un outil Java")
        String meteo(String ville) { return "Météo simulée pour " + ville + " : 22 °C et ciel dégagé."; }
    }
    public static void main(String[] args) {
        var assistant = AiServices.builder(Assistant.class).chatModel(ModelFactory.create())
                .tools(new Outils()).build();
        System.out.println(assistant.chat("Quelle météo fait-il à Rabat ? Utilise l'outil météo."));
    }
}
