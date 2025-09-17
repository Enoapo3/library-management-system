package com.turkcell.intro.web.core.exception;

import com.turkcell.intro.web.core.exception.detail.ExceptionDetails;
import com.turkcell.intro.web.core.exception.detail.ValidationExceptionDetails;
import com.turkcell.intro.web.core.exception.type.BusinessException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.webjars.NotFoundException;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler({BusinessException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionDetails handleBusinessException(BusinessException businessException)
    {
        return new ExceptionDetails(businessException.getMessage());
    }

    @ExceptionHandler({NotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDetails handleNotFoundException(NotFoundException notFoundException)
    {
        return new ExceptionDetails(notFoundException.getMessage());
    }

    @ExceptionHandler({MethodArgumentNotValidException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ValidationExceptionDetails handleValidationException(MethodArgumentNotValidException methodArgumentNotValidException)
    {
        List<ObjectError> errors = new ArrayList<>();
        errors.addAll(methodArgumentNotValidException.getBindingResult().getFieldErrors());
        errors.addAll(methodArgumentNotValidException.getBindingResult().getGlobalErrors());

        return new ValidationExceptionDetails("Validation Failed", errors);
    }

    @ExceptionHandler({ConstraintViolationException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionDetails handleConstraintViolationException(ConstraintViolationException constraintViolationException)
    {
        return new ExceptionDetails(constraintViolationException.getMessage());
    }
}