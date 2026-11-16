package ma.aymen.tp2;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import java.nio.file.Files;
import java.nio.file.Path;

/** Test 5: naive RAG over infos.txt. */
public class Test5Rag1 {
    interface Assistant { String chat(@MemoryId String id, @UserMessage String message); }
    public static void main(String[] args) throws Exception {
        var model = ModelFactory.create();
        EmbeddingModel embeddingModel = GoogleGenAiEmbeddingModel.builder().apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-embedding-001").build();
        var store = new InMemoryEmbeddingStore<>();
        Document document = Document.from(Files.readString(Path.of("src/main/resources/infos.txt")));
        EmbeddingStoreIngestor.builder().documentSplitter(dev.langchain4j.data.document.splitter.DocumentSplitters.recursive(300, 30))
                .embeddingModel(embeddingModel).embeddingStore(store).build().ingest(document);
        var assistant = AiServices.builder(Assistant.class).chatModel(model)
                .chatMemoryProvider(id -> MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(EmbeddingStoreContentRetriever.from(store, embeddingModel)).build();
        System.out.println(assistant.chat("demo", "Comment s'appelle le chat de Pierre ?"));
    }
}
