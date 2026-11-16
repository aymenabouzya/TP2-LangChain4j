package ma.aymen.tp2;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel.TaskTypeEnum;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;
import java.time.Duration;
import java.util.List;

/** Test 4: compare a local English model with Gemini embeddings on French sentence pairs. */
public class Test4Embeddings {
    private static final List<String[]> PAIRS = List.of(
            new String[]{"Le chat dort sur le canapé.", "Un félin est endormi sur le sofa."},
            new String[]{"Il pleut aujourd'hui.", "Le soleil brille dans un ciel sans nuages."},
            new String[]{"Paris est la capitale de la France.", "La France a pour capitale Paris."},
            new String[]{"Je préfère le thé chaud.", "J'aime boire une tasse de thé."},
            new String[]{"Le train arrive à huit heures.", "Le train partira demain matin."},
            new String[]{"La recette contient des tomates.", "Un ordinateur traite des données."});

    public static void main(String[] args) {
        String key = System.getenv("GEMINI_KEY");
        EmbeddingModel local = new BgeSmallEnV15EmbeddingModel();
        EmbeddingModel google = GoogleGenAiEmbeddingModel.builder().apiKey(key)
                .modelName("gemini-embedding-001").taskType(TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(30)).build();
        compare("BGE Small (local)", local);
        compare("Gemini", google);
    }

    private static void compare(String name, EmbeddingModel model) {
        System.out.println("\n" + name);
        for (String[] pair : PAIRS) {
            var a = model.embed(pair[0]).content();
            var b = model.embed(pair[1]).content();
            System.out.printf("%.4f | %s / %s%n", CosineSimilarity.between(a, b), pair[0], pair[1]);
        }
    }
}
