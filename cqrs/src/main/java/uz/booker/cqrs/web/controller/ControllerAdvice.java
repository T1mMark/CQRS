package uz.booker.cqrs.web.controller;


import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import uz.booker.cqrs.domain.exception.ResourceAlreadyExistsException;
import uz.booker.cqrs.domain.exception.ResourceNotFoundException;
import uz.booker.cqrs.web.dto.MessageDto;

import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public MessageDto resourceNotFound(
            final ResourceNotFoundException e
    ){
        return new MessageDto(e.getMessage() != null
                ? e.getMessage()
                : "Not found."
        );
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    @ResponseStatus(BAD_REQUEST)
    public MessageDto resourceAlreadyExists(
            final ResourceAlreadyExistsException e
    ){
        return new MessageDto(e.getMessage() != null
                ? e.getMessage()
                : "Already exists."
        );

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(BAD_REQUEST)
    public MessageDto validation(
            final MethodArgumentNotValidException e
    ){
        Map<String,String> errors = e.getBindingResult()
                .getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        DefaultMessageSourceResolvable::getDefaultMessage,
                        (existingResult, newMassage) -> existingResult + " " + newMassage
                ));
        return new MessageDto(
                "Validation Failed.",
                errors
        );
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(BAD_REQUEST)
    public MessageDto illegalState(
            final IllegalStateException e
    ){
        return new MessageDto(e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(INTERNAL_SERVER_ERROR)
    public MessageDto serverError(
            final Exception e
    ){
        e.printStackTrace();
        return new MessageDto("Server error.");
    }
}
