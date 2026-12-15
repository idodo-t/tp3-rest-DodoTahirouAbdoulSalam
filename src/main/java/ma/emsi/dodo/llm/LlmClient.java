package ma.emsi.dodo.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;
import java.time.Duration;

/**
 * Classe métier liée au LLM (Gemini), via LangChain4j.
 * Portée Dependent : supprimée avec la classe de ressource dans laquelle elle est injectée.
 */
@Dependent
public class LlmClient implements Serializable {

    private GuideTouristique guideTouristique;

    public LlmClient() {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .timeout(Duration.ofSeconds(60))
                .responseFormat(ResponseFormat.JSON)
                .build();

        this.guideTouristique = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .build();
    }

    /** Envoie le lieu et le nombre d'endroits voulus au LLM et retourne sa réponse (document JSON). */
    public String infosTouristiques(String lieu, int nb) {
        return guideTouristique.infosTouristiques(lieu, nb);
    }
}