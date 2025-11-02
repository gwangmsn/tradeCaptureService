package com.example.instructions.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class JsonKeyValueParser {
    @Autowired
    MaskService maskService;
    public Map<String,String> parseJsonKeyValue(String json) throws Exception{
        Map<String,String> map = new ConcurrentHashMap<>();
        JSONObject jsonObject = new JSONObject(json);

        StringBuilder builder = new StringBuilder();
        // Iterate over keys and print key-value pairs
        Iterator<String> keys = jsonObject.keys();
// expect trade will be first token for simplicity
        while (keys.hasNext()) {
            String key = keys.next();
            key = maskService.convertToRightTradeType(key);

            Object value = jsonObject.get(key);
            // validate security id

            map.put(key, value.toString());
//            System.out.println(key + " : " + value);
        }
        String val = map.get("trade");
        System.out.println("key" + " : " + val);
        jsonObject = new JSONObject(val);
        keys = jsonObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();

            Object value = jsonObject.get(key);
            // mask all but last 4 digits
            if("security".equalsIgnoreCase(key)){
                value = value.toString().toUpperCase();
                if (!maskService.isValidAlphanumeric(value.toString(), 6)){
                    throw new Exception("Security id is invalide, terminate process");
                }
            }
            // mark account number
            if ("account".equalsIgnoreCase(key)){
                value = maskService.maskExceptLastFour(value.toString());
            }
            map.put(key, value.toString());
//            System.out.println(key + " : " + value);
        }
        return map;
    }

}
