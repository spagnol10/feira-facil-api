package com.aktie.feira.infra.cloudinary.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import com.aktie.feira.infra.cloudinary.dto.CloudinaryDeleteResponseDTO;
import com.aktie.feira.infra.cloudinary.dto.CloudinaryUploadResponseDTO;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * 
 * @author WSpagnol
 */
@RegisterRestClient(configKey = "cloudinary-api")
public interface RestClientCloudinary {

    @POST
    @Path("/{cloud_name}/image/upload")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    CloudinaryUploadResponseDTO uploadImage(
            @PathParam("cloud_name") String cloudName,
            @FormParam("file") String file,
            @FormParam("signature") String signature,
            @FormParam("api_key") String apiKey,
            @FormParam("timestamp") Long timestamp,
            @FormParam("public_id") String publicId,
            @FormParam("folder") String folder);

    @POST
    @Path("/{cloud_name}/image/destroy")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    CloudinaryDeleteResponseDTO deleteImage(
            @PathParam("cloud_name") String cloudName,
            @FormParam("public_id") String publicId,
            @FormParam("signature") String signature,
            @FormParam("api_key") String apiKey,
            @FormParam("timestamp") Long timestamp);

}
