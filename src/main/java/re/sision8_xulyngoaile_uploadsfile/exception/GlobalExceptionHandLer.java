package re.sision8_xulyngoaile_uploadsfile.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.ErrorResponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BookRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandLer {
   @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> MethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        // lấy ra tên lỗi và put vào map
        e.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()
        ));

        // bài tập bài 2 chứ ko pải là from mẫu
//        ApiResponse<Map<String, String>> response = new ApiResponse<>(
//                "400 BAD_REQUEST",
//                "Dữ liệu không hợp lệ !",
//                errors
//        );
        ErrorResponse errorResponse = new ErrorResponse(
               "400", errors.toString(), LocalDateTime.now()
        );
          return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> ResourceNotFoundException(ResourceNotFoundException e) {
        Map<String, String> errors = new HashMap<>();
        errors.put("lôi", e.getMessage());
        ErrorResponse errorResponse = new ErrorResponse(
                "404", errors.toString(), LocalDateTime.now()
        );
     return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
