package app.utl.proyecto_mundial_2026.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<Map<String,Object>> response(HttpStatus status, String error, String message) {
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now()); body.put("status", status.value());
        body.put("error", error); body.put("mensaje", message);
        return ResponseEntity.status(status).body(body);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> badRequest(IllegalArgumentException ex) { return response(HttpStatus.BAD_REQUEST,"Solicitud inválida",ex.getMessage()); }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex) { return response(HttpStatus.NOT_FOUND,"No encontrado",ex.getMessage()); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getField()+": "+e.getDefaultMessage()).findFirst().orElse("Datos inválidos");
        return response(HttpStatus.BAD_REQUEST,"Error de validación",msg);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String,Object>> unreadable(HttpMessageNotReadableException ex) { return response(HttpStatus.BAD_REQUEST,"JSON inválido","Revisa los tipos de datos y el formato del JSON enviado."); }
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String,Object>> database(DataAccessException ex) { return response(HttpStatus.CONFLICT,"Error de base de datos",ex.getMostSpecificCause()!=null?ex.getMostSpecificCause().getMessage():"No fue posible completar la operación."); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> general(Exception ex) { return response(HttpStatus.INTERNAL_SERVER_ERROR,"Error interno","Ocurrió un error inesperado."); }
}
