package in.btm.Exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.btm.dto.ResponseStructure; // Assuming you have this class in your project

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<Map<String, String>>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        ResponseStructure<Map<String, String>> structure = new ResponseStructure<>();
        structure.setMessage("Validation Failed");
        structure.setStatusCode(HttpStatus.BAD_REQUEST.value());
        structure.setData(errors); // Setting the validation errors as data

        return new ResponseEntity<>(structure, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleProductNotFoundException(ProductNotFoundException ex) {
        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setMessage(ex.getMessage());
        structure.setStatusCode(HttpStatus.NOT_FOUND.value());
        structure.setData(null); // No data in case of error

        return new ResponseEntity<>(structure, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ReviewNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleReviewNotFoundException(ReviewNotFoundException ex) {
        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setMessage(ex.getMessage());
        structure.setStatusCode(HttpStatus.NOT_FOUND.value());
        structure.setData(null); // No data in case of error

        return new ResponseEntity<>(structure, HttpStatus.NOT_FOUND);
    }

}
