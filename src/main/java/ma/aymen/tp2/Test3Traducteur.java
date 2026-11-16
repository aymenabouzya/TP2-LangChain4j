package ma.aymen.tp2;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.input.PromptTemplate;
import java.util.Map;

/** Test 3: translation prompts with one and two template variables. */
public class Test3Traducteur {
    public static void main(String[] args) {
        ChatModel model = ModelFactory.create();
        String text = "Bonjour, comment allez-vous ?";
        var oneLanguage = PromptTemplate.from("Traduis le texte suivant en anglais : {{text}}")
                .apply(Map.of("text", text));
        System.out.println(model.chat(oneLanguage.text()));
        var twoVariables = PromptTemplate.from("Traduis le texte suivant en {{language}} : {{text}}")
                .apply(Map.of("language", "espagnol", "text", text));
        System.out.println(model.chat(twoVariables.text()));
    }
}
