package com.scm.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {
    
        public String uplodeImage(MultipartFile contactimage,String filename);

        public String getUrlFromPublicId(String publicId);
}
