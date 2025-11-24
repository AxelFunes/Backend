package utn.backend.apigateway.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.support.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.resource.NoResourceFoundException;
import utn.backend.apigateway.dto.response.ErrorResponseDTO;

@RestControllerAdvice
@Slf4j
public class ExceptionHandlerAdvice {


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleAllExceptions(Exception ex) {
        log.error("An error occurred: {}", ex.getMessage(), ex);
        return ResponseEntity
                .status(500)
                .body(ErrorResponseDTO.builder()
                        .status("ERROR")
                        .message("Ocurrió un error interno en el servidor.")
                        .build());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFoundException(NotFoundException ex) {
        log.error("Not Found: {}", ex.getMessage(), ex);
        return ResponseEntity
                .status(404)
                .body(ErrorResponseDTO.builder()
                        .status("ERROR")
                        .message("El recurso solicitado no fue encontrado.")
                        .build());
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoResourceFoundException(NoResourceFoundException ex) {
        log.error("No Resource Found: {}", ex.getMessage(), ex);
        return ResponseEntity
                .status(404)
                .body(ErrorResponseDTO.builder()
                        .status("ERROR")
                        .message("El recurso solicitado no fue encontrado.")
                        .build());
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErrorResponseDTO> handleAuthorizationDeniedException(AuthorizationDeniedException e) {
        log.warn("Authorization denied: {}", e.getMessage());
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(ErrorResponseDTO.builder()
                        .status("FORBIDDEN")
                        .message("No tiene permisos para realizar esta acción")
                        .build());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDTO> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        log.warn("Malformed JSON request: {}", e.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponseDTO.builder()
                        .status("BAD_REQUEST")
                        .message("La solicitud contiene un formato inválido")
                        .build());
    }
}
