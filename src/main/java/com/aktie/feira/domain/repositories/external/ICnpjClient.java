package com.aktie.feira.domain.repositories.external;

import com.aktie.feira.domain.dtos.CnpjDTO;

/**
 * 
 * @author Wellynton Spagnol
 */
public interface ICnpjClient {

    CnpjDTO findByCnpj(String cnpj);

}
