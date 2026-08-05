package com.iso.converter.socket;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iso.converter.dto.Iso20022Document;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

@Component
public class IsoTcpSocketServer {

    private static final int PORT = 9091;
    private final XmlMapper xmlMapper = new XmlMapper();
    private final ObjectMapper jsonMapper = new ObjectMapper();

    @Async
    @EventListener(ApplicationReadyEvent.class)
    public void startSocketServer() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("ISO 20022 TCP Listener started on port " + PORT + "...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                // Handle each incoming connection in a separate thread
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("TCP Socket Server error: " + e.getMessage());
        }
    }

    private void handleClient(Socket clientSocket) {
        try (
                BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter writer = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8), true)
        ) {
            StringBuilder xmlBuffer = new StringBuilder();
            String line;

            // Read incoming XML until empty line or connection close
            while ((line = reader.readLine()) != null && !line.isEmpty()) {
                xmlBuffer.append(line);
            }

            String incomingXml = xmlBuffer.toString().trim();
            
            if (incomingXml.isEmpty()) {
                writer.println("{\"error\":\"Empty payload received\"}");
                return;
            }

            try {
                // Deserialize ISO XML to DTO
                Iso20022Document document = xmlMapper.readValue(incomingXml, Iso20022Document.class);

                // Serialize DTO to JSON response
                String jsonResponse = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(document);

                // Return JSON back to the socket client
                writer.println(jsonResponse);
            } catch (Exception e) {
                // Send error as JSON
                String errorJson = "{\"error\":\"Invalid ISO 20022 XML\",\"message\":\"" + 
                                   e.getMessage().replace("\"", "'") + "\"}";
                writer.println(errorJson);
                System.err.println("XML parsing error: " + e.getMessage());
            }

        } catch (IOException e) {
            System.err.println("Error processing socket connection: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                // Ignored
            }
        }
    }
}
