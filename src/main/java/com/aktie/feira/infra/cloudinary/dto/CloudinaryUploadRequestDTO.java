package com.aktie.feira.infra.cloudinary.dto;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * 
 * @author SRamos
 */
public class CloudinaryUploadRequestDTO {

    private String file;

    @JsonbProperty("upload_preset")
    private String uploadPreset;

    @JsonbProperty("public_id")
    private String publicId;

    private String folder;

    @JsonbProperty("resource_type")
    private String resourceType;

    public CloudinaryUploadRequestDTO() {
    }

    public CloudinaryUploadRequestDTO(String file, String uploadPreset, String publicId, String folder) {
        this.file = file;
        this.uploadPreset = uploadPreset;
        this.publicId = publicId;
        this.folder = folder;
        this.resourceType = "image";
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getUploadPreset() {
        return uploadPreset;
    }

    public void setUploadPreset(String uploadPreset) {
        this.uploadPreset = uploadPreset;
    }

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public String getFolder() {
        return folder;
    }

    public void setFolder(String folder) {
        this.folder = folder;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }
}
