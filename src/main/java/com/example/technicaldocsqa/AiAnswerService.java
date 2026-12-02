
package com.example.technicaldocsqa;

import java.util.List;
import java.util.Map;

import org.springframework.web.client.RestClient;

public class AiAnswerService {

    private final RestClient client =
            RestClient.create("http://localhost:11434");

    public String generateAnswer(
            String question, List<String> chunks) {

        String context = String.join("\n\n", chunks);

        String prompt = """
                You are a helpful technical documentation assistant.

                Answer the question using only the document context below.
                Explain in simple words suitable for a beginner.
                If the context does not contain the answer, say:
                "I couldn't find that information in the uploaded document."
                Do not invent information.

                DOCUMENT CONTEXT:
                %s

                QUESTION:
                %s

                ANSWER:
                """.formatted(context, question);

        Map<String, Object> request = Map.of(
                "model", "qwen2.5:3b",
                "prompt", prompt,
                "stream", false
        );

        Map<?, ?> response = client.post()
                .uri("/api/generate")
                .body(request)
                .retrieve()
                .body(Map.class);

        if (response == null || response.get("response") == null) {
            throw new IllegalStateException(
                    "Ollama returned an empty response."
            );
        }

        return response.get("response").toString();
    }
}
