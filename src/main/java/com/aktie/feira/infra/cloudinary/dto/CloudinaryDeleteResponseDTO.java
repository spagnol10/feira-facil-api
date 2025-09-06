package com.aktie.feira.infra.cloudinary.dto;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * 
 * @author SRamos
 */
public class CloudinaryDeleteResponseDTO {

    private String result;

    @JsonbProperty("public_id")
    private String publicId;

    @JsonbProperty("invalidated")
    private boolean invalidated;

    @JsonbProperty("partial")
    private boolean partial;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public boolean isInvalidated() {
        return invalidated;
    }

    public void setInvalidated(boolean invalidated) {
        this.invalidated = invalidated;
    }

    public boolean isPartial() {
        return partial;
    }

    public void setPartial(boolean partial) {
        this.partial = partial;
    }
}
