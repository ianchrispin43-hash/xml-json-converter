package com.iso.converter.controller;

import com.iso.converter.dto.Iso20022Document;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/iso")
public class IsoTransactionController {

    private final XmlMapper xmlMapper = new XmlMapper();
    private final ObjectMapper jsonMapper = new ObjectMapper();

    // Converts incoming ISO 20022 XML to JSON format
    @PostMapping(
            value = "/xml-to-json",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<String> convertIsoXmlToJson(@RequestBody String xml) {
        try {
            if (xml == null || xml.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("{\"error\":\"Empty XML payload\"}");
            }
            Iso20022Document document = xmlMapper.readValue(xml, Iso20022Document.class);
            String json = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(document);
            return ResponseEntity.ok(json);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("{\"error\":\"Invalid ISO 20022 XML\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }

    // Converts incoming ISO-structured JSON to ISO 20022 XML
    @PostMapping(
            value = "/json-to-xml",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> convertJsonToIsoXml(@RequestBody String json) {
        try {
            if (json == null || json.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("<error>Empty JSON payload</error>");
            }
            Iso20022Document document = jsonMapper.readValue(json, Iso20022Document.class);
            String xml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(document);
            return ResponseEntity.ok(xml);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("<error><message>Invalid ISO 20022 JSON</message><detail>" + e.getMessage() + "</detail></error>");
        }
    }

  //auto 

    @PostMapping(
            value = "/auto-convert",
            consumes = MediaType.TEXT_PLAIN_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    public ResponseEntity<String> autoConvert(@RequestBody String rawPayload) {
        try {
            String trimmedPayload = rawPayload.trim();
            
            if (trimmedPayload.isEmpty()) {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Empty payload received\"}");
            }

            char firstChar = trimmedPayload.charAt(0);
            
            if (firstChar == '<') {
                // XML to JSON
                try {
                    Iso20022Document document = xmlMapper.readValue(trimmedPayload, Iso20022Document.class);
                    String jsonOutput = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(document);
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body(jsonOutput);
                } catch (Exception e) {
                    return ResponseEntity.badRequest()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body("{\"error\":\"Invalid ISO 20022 XML\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
                }
                
            } else if (firstChar == '{') {
                // JSON to XML
                try {
                    Iso20022Document document = jsonMapper.readValue(trimmedPayload, Iso20022Document.class);
                    String xmlOutput = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(document);
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_XML)
                            .body(xmlOutput);
                } catch (Exception e) {
                    return ResponseEntity.badRequest()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body("{\"error\":\"Invalid ISO 20022 JSON\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
                }
                
            } else {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Unrecognized format\",\"message\":\"Expected XML (starts with '<') or JSON (starts with '{')\"}");
            }
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"error\":\"Processing error\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }
}