package org.istad.stockms.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e
    ){
        List<Map<String , Object>> errors = new ArrayList<>();
        e.getFieldErrors().forEach(fieldError -> {
            Map<String , Object> map = new HashMap<>();
            map.put("field" , fieldError.getField());
            map.put("reason" , fieldError.getDefaultMessage());
            errors.add(map);
        });
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Request content no valid"
        );
        pd.setProperty("errors detail" , errors);
        return pd;
    }

    @ExceptionHandler (ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e){

        ErrorResponse<?> response = ErrorResponse.builder()
                .message("Business logic error , please check.")
                .status(e.getStatusCode().value())
                .details(e.getReason())
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(e.getStatusCode())
                .body(response);
    }
}
