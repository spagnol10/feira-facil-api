package com.aktie.feira.infra.cloudinary.mapper;

import com.aktie.feira.infra.cloudinary.dto.CloudinaryUploadRequestDTO;

/**
 * 
 * @author SRamos
 */
public class CloudinaryMapper {

    public static CloudinaryUploadRequestDTO toUploadRequest(String base64, String fileName, String uploadPreset, String folder) {
        String publicId = (fileName != null && !fileName.trim().isEmpty()) 
            ? sanitizeFileName(fileName) 
            : "image_" + java.util.UUID.randomUUID().toString();

        return new CloudinaryUploadRequestDTO(base64, uploadPreset, publicId, folder);
    }

    private static String sanitizeFileName(String fileName) {
        if (fileName.contains(".")) {
            fileName = fileName.substring(0, fileName.lastIndexOf("."));
        }
        
        return fileName.replaceAll("[^a-zA-Z0-9_-]", "_");
    }
}
