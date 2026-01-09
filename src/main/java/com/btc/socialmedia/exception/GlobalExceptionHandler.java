package com.btc.socialmedia.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUser(
            UserNotFoundException ex) { // not_found - 409

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(InvalidInptException.class)
    public ResponseEntity<String> handleUserInput(
            InvalidInptException ex) { // bad request - 400

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
    @ExceptionHandler(UserIsEmptyException.class)
    public ResponseEntity<String> handleUserEmpty(
            UserIsEmptyException ex) { // no_content - 204 - delete successfully

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(ex.getMessage());
    }

    @ExceptionHandler(UserEmailAlreadyExsistException.class)
    public ResponseEntity<String> handleUserEmail(
            UserEmailAlreadyExsistException ex) { // conflict - 409 - duplicate data

        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(UserPasswordExistAlreadyException.class)
    public ResponseEntity<String> handleUserPassword(
            UserPasswordExistAlreadyException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<String> handlePost(PostNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND) // 404
                .body(ex.getMessage());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<String> handlePostUnauthorized(UnauthorizedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN) // 403 - not logged in
                .body(ex.getMessage());
    }

    @ExceptionHandler(PostIsEmptyException.class)
    public ResponseEntity<String> handlePostNotFound(PostIsEmptyException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND) // 404 - not logged in
                .body(ex.getMessage());
    }

    @ExceptionHandler(UnauthorizedLoginException.class)
    public ResponseEntity<String> handleLogin(UnauthorizedLoginException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ex.getMessage());
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        String errorMessage = Objects.requireNonNull(ex.getBindingResult()
                        .getFieldError())
                .getDefaultMessage();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST) // 400
                .body(errorMessage);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAll(Exception ex) {
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR) // 500 and 503 for server- down
                .body("4rf545t4grverver error");
    }
}

