package com.example.instructions.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

@Service
public class ConvertToPlatformJson {
    private static String PLATFOMRiD = "\"platform_id\": ACCT123,\n";
    private static String LEFT = "{\n";
    private static String RIGHT = "}\n";
    private static String TRADE = "\"trade\":";
    public String convert(Map map) {
            StringBuilder builder = new StringBuilder();
            builder.append(LEFT)
                    .append(PLATFOMRiD)
                    .append(TRADE)
                    .append(LEFT);
            Set<String> keys = map.keySet();

            for (String key : keys) {
                if (key.equalsIgnoreCase("trade")){
                    continue;
                }
                if (key.equalsIgnoreCase("amount")){
                    builder.append("\"" + key + "\": " + map.get(key) + "\n");
                }else {
                    builder.append("\"" + key + "\": \"" + map.get(key) + "\"\n");
                }
            }
            builder.append(RIGHT)
                    .append(RIGHT);
            return builder.toString();
    }




}
