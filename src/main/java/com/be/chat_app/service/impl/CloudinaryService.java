package com.be.chat_app.service.impl;

import com.be.chat_app.dto.response.UploadImageResponse;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryService {
    public final Cloudinary cloudinary;

    public UploadImageResponse upload(MultipartFile file) {

        try {

            Map<String, Object> result =
                    cloudinary.uploader().upload(
                            file.getBytes(),
                            ObjectUtils.asMap(
                                    "folder", "avatars"
                            )
                    );

            return UploadImageResponse.builder()
                    .publicId(result.get("public_id").toString())
                    .imageUrl(result.get("secure_url").toString())
                    .build();

        } catch (IOException e) {
            throw new RuntimeException("Upload image failed", e);
        }
    }

}
