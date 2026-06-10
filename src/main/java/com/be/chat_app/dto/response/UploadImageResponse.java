package com.be.chat_app.dto.response;


import lombok.Builder;
import lombok.Data;



@Data
@Builder
public class UploadImageResponse {

      //  private final com.cloudinary.Cloudinary cloudinary;

        private String publicId;

        private String imageUrl;



}
