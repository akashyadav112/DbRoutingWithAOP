package com.Practice.App.Exception;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
public class ApiError {
    private int status;
    private String errorCd;
    private String message;
    private LocalDateTime timestamp;
    ApiError(int status, String errorCd, String message){
        this.status = status;
        this.errorCd = errorCd;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}
