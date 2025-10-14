package com.townstamp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "drqq2wexx",
                "api_key", "883364275436114",
                "api_secret", "OlwuI6rbJVdhOi7qarc7XL2yzAo",
                "secure", true
        ));
    }


}