package com.be.chat_app.config;


import com.cloudinary.Cloudinary;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {
    @Bean
    public com.cloudinary.Cloudinary getCloudinary(){
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        Map<String, Object> config = new HashMap<>();

        config.put("cloud_name",
                dotenv.get("CLOUDINARY_CLOUD_NAME"));

        config.put("api_key",
                dotenv.get("CLOUDINARY_API_KEY"));

        config.put("api_secret",
                dotenv.get("CLOUDINARY_API_SECRET"));

        config.put("secure", true);


        return new com.cloudinary.Cloudinary(config);
    }

}
