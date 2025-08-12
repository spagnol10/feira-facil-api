package com.aktie.feira.infra.utils.exception;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.utils.DateUtil;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
@Provider
public class ErrorResponseExceptionMapper implements ExceptionMapper<AktieException> {

    @Override
    public Response toResponse(AktieException ex) {

        int BAD_REQUEST = 400;
        int httpStatus;
        var error = EnumErrorCode.parseByKey(ex.getErrorCode());
        
        var formattedDate = DateUtil.formatDDMMYYYYHHMMSS(LocalDateTime.now());
        var exceptionResponse = new AktieExceptionResponseDto();

        exceptionResponse.setError(ex.getMessage());
        exceptionResponse.setErrorDate(formattedDate);

        
        if (error != null) {
            var status = Status.fromStatusCode(error.getHttpStatus());
            httpStatus = error.getHttpStatus();
            
            exceptionResponse.setErrorCode(error.getKey());
            
            if (status != null) {
                var errorPhrase = status.getReasonPhrase();

                exceptionResponse.setHttpCodeMessage(errorPhrase);
            } else {
                exceptionResponse.setHttpCodeMessage("Unprocessable Entity");
            }
        } else {
            exceptionResponse.setErrorCode(ex.getErrorCode());
            httpStatus = BAD_REQUEST;
        }

        return Response.status(httpStatus).entity(exceptionResponse).build();
    }

}
