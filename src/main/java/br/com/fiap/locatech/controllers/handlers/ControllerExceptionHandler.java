package br.com.fiap.locatech.controllers.handlers;

import br.com.fiap.locatech.model.dto.api.ErroValidacaoDTO;
import br.com.fiap.locatech.services.exceptions.ResourceNotFoundException;
import br.com.fiap.locatech.model.dto.api.ErroApiDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(
            {ResourceNotFoundException.class}
    )
    public ResponseEntity<ErroApiDTO> handlerNotFound(RuntimeException exception) {
        int status = HttpStatus.NOT_FOUND.value();

        return ResponseEntity.status(status).body(new ErroApiDTO(exception.getMessage(), status));
    }

    @ExceptionHandler(
            {MethodArgumentNotValidException.class}
    )
    public ResponseEntity<ErroValidacaoDTO> handlerBadRequest(MethodArgumentNotValidException exception) {
        int status = HttpStatus.BAD_REQUEST.value();
        List<String> erroList = new ArrayList<>();

        for (FieldError fieldError : exception.getBindingResult().getFieldErrors()) {
            erroList.add(fieldError.getField() + ": " + fieldError.getDefaultMessage());
        }

        return ResponseEntity.status(status).body(new ErroValidacaoDTO(erroList, status));
    }
}
