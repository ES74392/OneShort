package com.oneshort.presentation.perbashket;

import com.oneshort.business.perbashket.NdalohetException;
import com.oneshort.business.perbashket.NukUGjetException;
import com.oneshort.business.perbashket.RregullException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TrajtuesiGabimeve {

    @ExceptionHandler(RregullException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GabimiDto rregulli(RregullException ex) {
        return new GabimiDto(ex.getMessage());
    }

    @ExceptionHandler(NukUGjetException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GabimiDto nukUGjet(NukUGjetException ex) {
        return new GabimiDto(ex.getMessage());
    }

    @ExceptionHandler(NdalohetException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public GabimiDto ndalohet(NdalohetException ex) {
        return new GabimiDto(ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GabimiDto teDhenaJoValide(MethodArgumentNotValidException ex) {
        return new GabimiDto(ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GabimiDto vlereEGabuar(IllegalArgumentException ex) {
        return new GabimiDto("Të dhënat nuk janë në rregull.");
    }

    @ExceptionHandler({DataIntegrityViolationException.class, OptimisticLockingFailureException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    public GabimiDto konflikt(Exception ex) {
        return new GabimiDto("Dikush tjetër sapo e kreu këtë veprim. Rifresko faqen dhe provo përsëri.");
    }
}
