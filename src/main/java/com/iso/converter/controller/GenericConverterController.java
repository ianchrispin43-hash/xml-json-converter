package com.iso.converter.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/generic")
public class GenericConverterController {

    private final XmlMapper xmlMapper = new XmlMapper();
    private final ObjectMapper jsonMapper = new ObjectMapper();

    @PostMapping(
            value = "/xml-to-json",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<String> convertXmlToJson(@RequestBody String xml) {
        try {
            if (xml == null || xml.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("{\"error\":\"Empty XML payload\"}");
            }
            JsonNode jsonNode = xmlMapper.readTree(xml.getBytes());
            String json = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
            return ResponseEntity.ok(json);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("{\"error\":\"XML parsing failed\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }

    @PostMapping(
            value = "/json-to-xml",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> convertJsonToXml(@RequestBody String json) {
        try {
            if (json == null || json.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("<error>Empty JSON payload</error>");
            }
            JsonNode jsonNode = jsonMapper.readTree(json);
            String xml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
            return ResponseEntity.ok(xml);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("<error><message>JSON parsing failed</message><detail>" + e.getMessage() + "</detail></error>");
        }
    }

    @PostMapping(
            value = "/auto-convert",
            consumes = MediaType.TEXT_PLAIN_VALUE
    )
    public ResponseEntity<String> autoConvert(@RequestBody String payload) {
        try {
            String trimmed = payload.trim();
            
            if (trimmed.isEmpty()) {
                return ResponseEntity.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("{\"error\":\"Empty payload\"}");
            }

            char firstChar = trimmed.charAt(0);
            
            if (firstChar == '<') {
                // XML to JSON
                try {
                    JsonNode jsonNode = xmlMapper.readTree(trimmed.getBytes());
                    String json = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body(json);
                } catch (Exception e) {
                    return ResponseEntity.badRequest()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body("{\"error\":\"Invalid XML\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
                }
            } else if (firstChar == '{') {
                // JSON to XML
                try {
                    JsonNode jsonNode = jsonMapper.readTree(trimmed);
                    String xml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonNode);
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_XML)
                            .body(xml);
                } catch (Exception e) {
                    return ResponseEntity.badRequest()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body("{\"error\":\"Invalid JSON\",\"message\":\"" + e.getMessage().replace("\"", "'") + "\"}");
                }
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
}
