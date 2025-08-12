package com.aktie.feira.domain.repositories;

public interface ISendPhoneTokenRepository {
    
    String send(String phoneNuber, String token);

}
