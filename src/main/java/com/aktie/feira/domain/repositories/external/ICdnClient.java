package com.aktie.feira.domain.repositories.external;

public interface ICdnClient {

    String uploadImage(String base64, String fileName);

    void deleteImage(String fileName);

}
