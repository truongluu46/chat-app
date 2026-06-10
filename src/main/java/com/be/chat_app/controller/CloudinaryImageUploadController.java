package com.be.chat_app.controller;

import com.be.chat_app.dto.response.BaseResponse;
import com.be.chat_app.dto.response.UploadImageResponse;
import com.be.chat_app.service.impl.CloudinaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/cloudinary/upload")
@RequiredArgsConstructor
public class CloudinaryImageUploadController {
    public final CloudinaryService cloudinaryService;

    @PostMapping
    public ResponseEntity<UploadImageResponse> uploadImage(@RequestParam("image")MultipartFile file){
        UploadImageResponse data = this.cloudinaryService.upload(file);
        return new ResponseEntity<UploadImageResponse>(data, HttpStatus.OK);
    }
}

