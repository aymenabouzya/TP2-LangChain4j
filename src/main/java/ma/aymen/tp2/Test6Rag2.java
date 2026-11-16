package ma.aymen.tp2;

import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

/** Test 6: PDF RAG with chunking and multi-turn chat. */
public class Test6Rag2 {
    interface Assistant { String chat(@MemoryId String id, @UserMessage String question); }
    public static void main(String[] args) {
        var model = ModelFactory.create();
        EmbeddingModel embeddings = GoogleGenAiEmbeddingModel.builder().apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-embedding-001").build();
        var store = new InMemoryEmbeddingStore<>();
        var document = FileSystemDocumentLoader.loadDocument("src/main/resources/documents/rag-guide.pdf");
        EmbeddingStoreIngestor.builder().embeddingModel(embeddings).embeddingStore(store)
                .documentSplitter(dev.langchain4j.data.document.splitter.DocumentSplitters.recursive(300, 30))
                .build().ingest(document);
        var assistant = AiServices.builder(Assistant.class).chatModel(model)
                .chatMemoryProvider(id -> MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(EmbeddingStoreContentRetriever.from(store, embeddings)).build();
        System.out.println("Posez vos questions (q pour quitter) :");
        try (var input = new java.util.Scanner(System.in)) {
            while (input.hasNextLine()) {
                String question = input.nextLine();
                if (question.equalsIgnoreCase("q")) break;
                System.out.println(assistant.chat("session", question));
            }
        }
    }
}
