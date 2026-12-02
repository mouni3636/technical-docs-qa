
package com.example.technicaldocsqa.pdf;

import java.io.IOException;
import com.example.technicaldocsqa.ocr.OcrTextExtractor;
import com.example.technicaldocsqa.TextChunker;
import java.util.List;
import com.example.technicaldocsqa.ChunkSearch;
import com.example.technicaldocsqa.AiAnswerService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/documents")
public class PdfController {

    private final PdfTextExtractor pdfTextExtractor =
            new PdfTextExtractor();

    private final OcrTextExtractor ocrTextExtractor =
            new OcrTextExtractor();
    private final TextChunker textChunker = new TextChunker();
    private final ChunkSearch chunkSearch = new ChunkSearch();
    private final AiAnswerService aiAnswerService = new AiAnswerService();


    @PostMapping("/api/documents/extract")
    public String extractPdfText(
            @RequestParam("file") MultipartFile file)
            throws IOException,InterruptedException {

        if (file.isEmpty()) {
            return "Please upload a PDF file.";
        }

        String text = pdfTextExtractor.extractText(file.getBytes());

        if (text.isBlank()) {
            text = ocrTextExtractor.extractText(file.getBytes());
        }

        if (text.isBlank()) {
            return "No readable text found in the PDF.";
        }

        return String.join("\n\n", textChunker.splitIntoChunks(text, 1000, 150));
    }

    @PostMapping("/api/documents/ask")
    public List<String> askQuestion(
            @RequestParam("file") MultipartFile file,
            @RequestParam("question") String question)
            throws IOException, InterruptedException {

        if (file.isEmpty() || question.isBlank()) {
            return List.of();
        }

        String text = pdfTextExtractor.extractText(file.getBytes());

        if (text.isBlank()) {
            text = ocrTextExtractor.extractText(file.getBytes());
        }

        List<String> chunks = textChunker.splitIntoChunks(text, 1000, 150);

        return chunkSearch.search(question, chunks, 3);
    }

@PostMapping("/answer")
public String answerQuestion(
        @RequestParam("file") MultipartFile file,
        @RequestParam("question") String question)
        throws IOException, InterruptedException {

    byte[] pdfBytes = file.getBytes();

    String text = pdfTextExtractor.extractText(pdfBytes);

    if (text == null || text.isBlank()) {
        text = ocrTextExtractor.extractText(pdfBytes);
    }

    if (text == null || text.isBlank()) {
        return "No readable text found in the PDF.";
    }

    List<String> chunks =
            textChunker.splitIntoChunks(text, 1000, 150);

    List<String> relevantChunks =
            chunkSearch.search(question, chunks, 3);

    if (relevantChunks.isEmpty()) {
        return "I couldn't find relevant information in the uploaded document.";
    }

    return aiAnswerService.generateAnswer(question, relevantChunks);
     }



}
