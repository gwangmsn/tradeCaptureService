package com.example.instructions.resources;

import com.example.instructions.services.UploadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@Tag(name = "stockTrading", description = "stock trading APIs")
@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/trade")
@Slf4j
public class UploadFile {
    @Autowired
    UploadService uploadService;

    @Operation(summary = "Create a new stocktrade", tags = { "stocktrade", "post" })
    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Validate file is not empty
            if (file.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("File is empty. Please select a valid file.");
            }



            // Validate file type (example: only text and images)
            String contentType = file.getContentType();
            if (contentType == null ||
                    !(contentType.startsWith("text/") || contentType.startsWith("image/"))) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Only text and image files are allowed.");
            }

            // Create upload directory if it doesn't exist
//            Path uploadPath = Paths.get(UPLOAD_DIR);
//            if (!Files.exists(uploadPath)) {.
//                Files.createDirectories(uploadPath);
//            }
          boolean ret =  uploadService.upload(file);
            // Normalize file name
            String fileName = StringUtils.cleanPath(file.getOriginalFilename());

            // Save file to the upload directory
//            Path filePath = uploadPath.resolve(fileName);
//            file.transferTo(filePath.toFile());

            return ResponseEntity.ok("File uploaded successfully: " + fileName);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving file: " + e.getMessage());
        }
    }
}
