package com.iso.converter.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.iso.converter.dto.Iso20022Document;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/convert")
public class SmartConverterController {

    private final XmlMapper xmlMapper = new XmlMapper();
    private final ObjectMapper jsonMapper = new ObjectMapper();

    /**
     * ONE ENDPOINT TO RULE THEM ALL
     * 
     * Automatically detects:
     * - XML vs JSON
     * - ISO 20022 vs Generic
     * - Converts to opposite format
     */
    @PostMapping(consumes = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> smartConvert(@RequestBody String payload) {
        try {
            String trimmed = payload.trim();
            
            if (trimmed.isEmpty()) {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Empty payload\"}");
            }

            char firstChar = trimmed.charAt(0);
            
            if (firstChar == '<') {
                return convertXmlToJson(trimmed);
            } else if (firstChar == '{') {
                return convertJsonToXml(trimmed);
            } else {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Unrecognized format\",\"message\":\"Expected XML or JSON\"}");
            }
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"error\":\"Processing error\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }

    private ResponseEntity<String> convertXmlToJson(String xml) {
        try {
            // Try ISO 20022 first (detect by Document and FIToFICstmrCdtTrf elements)
            if (xml.contains("<Document") && xml.contains("FIToFICstmrCdtTrf")) {
                try {
                    Iso20022Document isoDocument = xmlMapper.readValue(xml, Iso20022Document.class);
                    String json = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(isoDocument);
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .header("X-Conversion-Type", "ISO-20022")
                            .body(json);
                } catch (Exception isoException) {
                    // ISO parsing failed, fall back to generic
                    System.out.println("ISO parsing failed, falling back to generic: " + isoException.getMessage());
                }
            }
            
            // Generic conversion (fallback or non-ISO XML)
            try {
                JsonNode jsonNode = xmlMapper.readTree(xml.getBytes());
                String json = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Conversion-Type", "Generic")
                        .body(json);
            } catch (Exception e) {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Invalid XML\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
            }
                    
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"error\":\"XML processing error\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }

    private ResponseEntity<String> convertJsonToXml(String json) {
        try {
            JsonNode jsonNode = jsonMapper.readTree(json);
            
            // Check if ISO 20022 (has FiToFICustomerCreditTransfer or fiToFICustomerCreditTransfer field)
            if (jsonNode.has("fiToFICustomerCreditTransfer") || jsonNode.has("FiToFICustomerCreditTransfer")) {
                try {
                    Iso20022Document isoDocument = jsonMapper.treeToValue(jsonNode, Iso20022Document.class);
                    String xml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(isoDocument);
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_XML)
                            .header("X-Conversion-Type", "ISO-20022")
                            .body(xml);
                } catch (Exception isoException) {
                    // ISO parsing failed, fall back to generic
                    System.out.println("ISO JSON parsing failed, falling back to generic: " + isoException.getMessage());
                }
            }
            
            // Generic conversion (fallback or non-ISO JSON)
            try {
                String xml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_XML)
                        .header("X-Conversion-Type", "Generic")
                        .body(xml);
            } catch (Exception e) {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Invalid JSON\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
            }
                    
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"error\":\"JSON processing error\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }
}
