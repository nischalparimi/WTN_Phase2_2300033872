package com.wtn.agriculture.product.api;
import java.time.Instant;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.wtn.agriculture.product.service.CategoryNotFoundException;
import com.wtn.agriculture.product.service.CategoryInUseException;
import com.wtn.agriculture.product.service.DuplicateCategoryException;
import com.wtn.agriculture.product.service.ImageValidationException;
import com.wtn.agriculture.product.service.ProductNotFoundException;
@RestControllerAdvice public class ProductExceptionHandler {
    @ExceptionHandler({ProductNotFoundException.class,CategoryNotFoundException.class}) ResponseEntity<ApiError> missing(RuntimeException e,HttpServletRequest r){return error(HttpStatus.NOT_FOUND,e.getMessage(),r);}
    @ExceptionHandler({DuplicateCategoryException.class,DataIntegrityViolationException.class}) ResponseEntity<ApiError> conflict(RuntimeException e,HttpServletRequest r){return error(HttpStatus.CONFLICT,"Product or category conflicts with existing data.",r);}
    @ExceptionHandler(CategoryInUseException.class) ResponseEntity<ApiError> categoryInUse(CategoryInUseException e,HttpServletRequest r){return error(HttpStatus.CONFLICT,e.getMessage(),r);}
    @ExceptionHandler(AccessDeniedException.class) ResponseEntity<ApiError> denied(AccessDeniedException e,HttpServletRequest r){return error(HttpStatus.FORBIDDEN,e.getMessage(),r);}
    @ExceptionHandler(ImageValidationException.class) ResponseEntity<ApiError> invalidImage(ImageValidationException e,HttpServletRequest r){return error(HttpStatus.BAD_REQUEST,e.getMessage(),r);}
    @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> validation(MethodArgumentNotValidException e,HttpServletRequest r){String message=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+" "+x.getDefaultMessage()).distinct().sorted().collect(Collectors.joining("; "));return error(HttpStatus.BAD_REQUEST,message,r);}
    private static ResponseEntity<ApiError> error(HttpStatus status,String message,HttpServletRequest request){return ResponseEntity.status(status).body(new ApiError(Instant.now(),status.value(),status.getReasonPhrase(),message,request.getRequestURI()));}
    record ApiError(Instant timestamp,int status,String error,String message,String path){}
}
