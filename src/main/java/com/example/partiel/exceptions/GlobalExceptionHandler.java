package com.example.partiel.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.example.partiel.models.response.ErrorMsg;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorMsg> handleNotFound(EntityNotFoundException ex) {

        ErrorMsg error = new ErrorMsg(404, ex.getMessage());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMsg> handleValidation(MethodArgumentNotValidException ex) {

        ErrorMsg error = new ErrorMsg(400, "Données invalides");

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({IllegalArgumentException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorMsg> handleBadRequest(Exception ex) {

        ErrorMsg error = new ErrorMsg(400, "Paramètres invalides");

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorMsg> handleJson(Exception ex) {

        ErrorMsg error = new ErrorMsg(400, "JSON invalide");

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorMsg> handleUnknownResource(NoResourceFoundException ex) {

        ErrorMsg error = new ErrorMsg(404, "Ressource introuvable");

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorMsg> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {

        ErrorMsg error = new ErrorMsg(405, "Méthode HTTP non autorisée");

        return new ResponseEntity<>(error, HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMsg> handleUnexpected(Exception ex) {

        log.error("Erreur inattendue sur l'API", ex);

        ErrorMsg error = new ErrorMsg(500, "Erreur interne du serveur");

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}  
