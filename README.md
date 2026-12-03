Technical Docs Q&A with RAG

A Java Spring Boot application that extracts text from PDF documents, splits the text into chunks, retrieves relevant information, and uses a local AI model to answer questions based on the document content.

Features

* Extract text from PDF files
* Split extracted text into manageable chunks
* Search for relevant text using keyword-based retrieval
* Generate answers using a locally running Ollama AI model
* Provide REST API endpoints for document processing and question answering

Technologies Used

* Java
* Spring Boot
* Maven
* Apache PDFBox
* Ollama
* Qwen 2.5 (3B)



##Project DEMO


https://github.com/user-attachments/assets/6b68f9da-a3c0-4086-b4a5-a977cf869258







How It Works

1. Upload a PDF document.
2. Extract its text.
3. Split the text into smaller chunks.
4. Retrieve chunks relevant to a question.
5. Send the relevant context to the local AI model to generate an answer.

Project Status

Beginner-friendly RAG-style prototype under development.

Note

This project uses keyword-based retrieval and a local AI model. Results depend on the quality of the extracted PDF text and the relevance of the retrieved chunks.
