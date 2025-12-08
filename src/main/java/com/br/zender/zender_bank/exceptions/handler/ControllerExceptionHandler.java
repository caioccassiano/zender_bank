package com.br.zender.zender_bank.exceptions.handler;

import com.br.zender.zender_bank.dtos.errors.ErrorResponseDTO;
import com.br.zender.zender_bank.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(UserNotAuthorized.class)
    public ErrorResponseDTO handlerUserNotAuhorized(UserNotAuthorized userNotAuthorized) {
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, userNotAuthorized.getMessage());
    }

    public ErrorResponseDTO handlerUserInactive(UserInactiveException userInactiveException) {
        return buildErrorResponse(HttpStatus.FORBIDDEN, userInactiveException.getMessage());
    }

    public ErrorResponseDTO handlerUserAlreadyExists(UserAlreadyExistsException userAlreadyExists) {
        return buildErrorResponse(HttpStatus.CONFLICT, userAlreadyExists.getMessage());
    }

    public ErrorResponseDTO handlerTransactionNotFound(TransactrionNotFoundException transactrionNotFoundException) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, transactrionNotFoundException.getMessage());
    }

    public ErrorResponseDTO handlerInvalidRequest(InvalidRequestException invalidRequestException) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, invalidRequestException.getMessage());
    }

    public ErrorResponseDTO handlerInvalidCredentials(InvalidCredentialsException invalidCredentialsException) {
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, invalidCredentialsException.getMessage());
    }

    public ErrorResponseDTO handlerInsufficientBalance(InsufficientBalanceException insufficientBalanceException) {
        return buildErrorResponse(HttpStatus.FORBIDDEN, insufficientBalanceException.getMessage());
    }

    public ErrorResponseDTO handlerAccessDenied(AccessDeniedException accessDeniedException) {
        return buildErrorResponse(HttpStatus.FORBIDDEN, accessDeniedException.getMessage());
    }

    public ErrorResponseDTO userNotFound(UserNotFound userNotFound) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, userNotFound.getMessage());
    }

    public ErrorResponseDTO handlerGeneric (Exception exception){
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage());
    }











    private ErrorResponseDTO buildErrorResponse(HttpStatus status, String message) {
        return new ErrorResponseDTO(
                System.currentTimeMillis(),
                status.value(),
                status.getReasonPhrase(),
                message

        );
    }

}