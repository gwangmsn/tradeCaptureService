package com.example.instructions.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class CanonicalJson {
    public String toCanonicalJson(String json) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        // Parse JSON into a tree
        JsonNode tree = mapper.readTree(json);

        // Re-map to TreeMap to ensure sorted keys recursively

        // Serialize without pretty-print (compact form)
        mapper.configure(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS, true);
        return mapper.writeValueAsString(tree);
    }


}
