
package com.example.technicaldocsqa.ocr;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.imageio.ImageIO;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

public class OcrTextExtractor {

    public String extractText(byte[] pdfBytes)
            throws IOException, InterruptedException {

        StringBuilder extractedText = new StringBuilder();

        try (PDDocument document = Loader.loadPDF(pdfBytes)) {

            PDFRenderer renderer = new PDFRenderer(document);

            for (int i = 0; i < document.getNumberOfPages(); i++) {

                BufferedImage image = renderer.renderImageWithDPI(i, 300);

                Path imageFile = Files.createTempFile("ocr-page-", ".png");

                try {
                    ImageIO.write(image, "png", imageFile.toFile());

                    Process process = new ProcessBuilder(
                            "tesseract",
                            imageFile.toAbsolutePath().toString(),
                            "stdout",
                            "-l",
                            "eng"
                    ).redirectErrorStream(true).start();

                    ByteArrayOutputStream output = new ByteArrayOutputStream();

                    process.getInputStream().transferTo(output);

                    int exitCode = process.waitFor();

                    if (exitCode != 0) {
                        throw new IOException(
                                "Tesseract OCR failed: "
                                + output.toString(StandardCharsets.UTF_8)
                        );
                    }

                    extractedText.append(
                            output.toString(StandardCharsets.UTF_8)
                    ).append("\n");

                } finally {
                    Files.deleteIfExists(imageFile);
                }
            }
        }

        return extractedText.toString();
    }
}
