package com.example.instructions.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.ConcurrentHashMap;

@org.springframework.stereotype.Service
public class TradeService {
    private ConcurrentHashMap<String, String> map  = new ConcurrentHashMap<>();
    @Autowired
    KafkaComsuerService kafkaConsumer;
    @Autowired
     KafkaProducerService kafkaProducerService;
    @Autowired
    CanonicalJson canonicalJson;
    @Autowired
    JsonKeyValueParser jsonKeyValueParser;
    @Autowired
    ConvertToPlatformJson convertToPlatformJson;
    @Autowired
    CryptoService cryptoService;

    public boolean uploadSinglefile(MultipartFile file) {
       return readFile(file);

    }
    public boolean uploadMultiplefiles(MultipartFile[] files) {
        for (MultipartFile file : files) {
            if(!readFile(file)){
                return false;
            }
        }
        return true;
    }
    public boolean readFile(MultipartFile file){
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        try{
            InputStream inputStream = file.getInputStream();
            StringBuilder builder = new StringBuilder();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            reader.lines().forEach(builder::append);
            String canonicalString = canonicalJson.toCanonicalJson(builder.toString());

            canonicalString = convertToPlatformJson.convert(jsonKeyValueParser.parseJsonKeyValue(canonicalString));

            String enStr = cryptoService.encrypt(canonicalString);
            kafkaProducerService.postMessage(enStr);
            map.put(fileName, builder.toString());
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
