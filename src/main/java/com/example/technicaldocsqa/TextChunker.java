
package com.example.technicaldocsqa;

import java.util.ArrayList;
import java.util.List;

public class TextChunker {

    public List<String> splitIntoChunks(String text, int chunkSize, int overlap) {

        List<String> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        if (chunkSize <= 0 || overlap < 0 || overlap >= chunkSize) {
            throw new IllegalArgumentException(
                    "Overlap must be non-negative and smaller than chunk size."
            );
        }

        int start = 0;

        while (start < text.length()) {

            int end = Math.min(start + chunkSize, text.length());

            String chunk = text.substring(start, end).trim();

            if (!chunk.isEmpty()) {
                chunks.add(chunk);
            }

            if (end == text.length()) {
                break;
            }

            start = end - overlap;
        }

        return chunks;
    }
}
