package com.example.instructions.controller;

import com.example.instructions.config.KafkaConfig;
import com.example.instructions.service.TradeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "stockTrading", description = "stock trading APIs")
@RestController
@CrossOrigin(origins = "null")
@RequestMapping()
@Slf4j
public class TradController {
    @Autowired
    TradeService tradeService;
    @Autowired
    KafkaConfig kafkaConfig;
    @Operation(summary = "Create a new stocktrade", tags = { "stocktrade", "post" })
    @PostMapping("/uploadFile")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Validate file is not empty
            String fileName = StringUtils.cleanPath(file.getOriginalFilename());
            if (file.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("File is empty. Please select a valid file.");
            }


            if (fileName == null ||
                    !(fileName.endsWith("json") )) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Only json files are allowed.");
            }


            boolean ret = tradeService.uploadSinglefile(file);
            // Normalize file name

            if (!ret){
               return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("File contains invalid data fields, please fix data and resubmit again!");
            }


            return ResponseEntity.ok("File uploaded successfully: " + fileName);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving file: " + e.getMessage());
        }
    }
    @PostMapping("/uploadMultipleFiles")
    public ResponseEntity<?> uploadMultipleFiles(@RequestParam("files") MultipartFile[] files) {
        StringBuilder builder = new StringBuilder();
        for (MultipartFile file : files) {
            if (!file.getOriginalFilename().endsWith("json")){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Only json files are allowed.");
            }
            builder.append(file.getOriginalFilename()+ ",");
        }
        boolean ret = tradeService.uploadMultiplefiles(files);
        if (!ret){
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Files contains invalid data fields, please fix data and resubmit again!");
        }
        return ResponseEntity.ok("File uploaded successfully: " + builder.toString());


    }
    @PostMapping("/createTopics")
    public ResponseEntity<?> createTopics() {
        kafkaConfig.consumerFactory();
        kafkaConfig.topicComsumer();
        return ResponseEntity.ok("Topics have been created successfully: " );
    }
}
