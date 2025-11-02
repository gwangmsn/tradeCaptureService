package com.example.instructions.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadService {

    public boolean upload(MultipartFile file) {
        return true;
    }
}
