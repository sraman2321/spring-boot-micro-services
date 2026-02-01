package com.rs.users.exception.handlers;

import com.rs.users.constants.ErrorCode;
import com.rs.users.dto.APIResponse;
import com.rs.users.dto.ErrorResponse;
import com.rs.users.exception.EmailAlreadyExistsException;
import com.rs.users.exception.UserAlreadyExist;
import com.rs.users.exception.UserNotPresent;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<APIResponse<ErrorResponse>> invalidCredentialsHandler(UserAlreadyExist ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(APIResponse.error(new ErrorResponse(
                                ErrorCode.USER_EMAIL_EXISTS.name(),
                                ex.getMessage(),
                                HttpStatus.PARTIAL_CONTENT.value(),
                                request.getRequestURI(),
                                Instant.now()
                        )
                ));
    }

    @ExceptionHandler(UserNotPresent.class)
    public ResponseEntity<APIResponse<ErrorResponse>>
    invalidCredentialsHandler(UserNotPresent ex, HttpServletRequest request) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(APIResponse.error(new ErrorResponse(
                                ErrorCode.USER_NOT_FOUND.name(),
                                ex.getMessage(),
                                HttpStatus.PARTIAL_CONTENT.value(),
                                request.getRequestURI(),
                                Instant.now()
                        )
                ));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse<ErrorResponse>> invalidCredentialsHandler(Exception ex, HttpServletRequest request) {
        log.error("Exception Raised:", ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(APIResponse.error(new ErrorResponse(
                                ErrorCode.USER_NOT_FOUND.name(),
                                ex.getMessage(),
                                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                                request.getRequestURI(),
                                Instant.now()
                        )
                ));

    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<APIResponse<ErrorResponse>> handleEmailExists(
            EmailAlreadyExistsException ex,
            HttpServletRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(APIResponse.error(new ErrorResponse(
                                ErrorCode.USER_EMAIL_EXISTS.name(),
                                ex.getMessage(),
                                HttpStatus.CONFLICT.value(),
                                request.getRequestURI(),
                                Instant.now()
                        )
                ));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<APIResponse<ErrorResponse>> invalidCredentialsHandler(RuntimeException exception, HttpServletRequest request) {
        log.error("Exception Raised:", exception);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(APIResponse.error(new ErrorResponse(
                                ErrorCode.USER_NOT_FOUND.name(),
                                exception.getMessage(),
                                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                                request.getRequestURI(),
                                Instant.now()
                        )
                ));

    }


}
