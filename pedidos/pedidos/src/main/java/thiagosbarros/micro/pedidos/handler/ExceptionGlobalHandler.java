package thiagosbarros.micro.pedidos.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import thiagosbarros.micro.pedidos.dto.FieldError;
import thiagosbarros.micro.pedidos.dto.ResponseError;
import thiagosbarros.micro.pedidos.exception.ValidatorException;

import java.util.List;

@RestControllerAdvice
public class ExceptionGlobalHandler {

    @ExceptionHandler(ValidatorException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ResponseError handlerValidatorException(ValidatorException e) {
        FieldError fieldError = new FieldError(e.getField(), e.getMessage());
        return new ResponseError(HttpStatus.UNPROCESSABLE_ENTITY.value(), List.of(fieldError) ,e.getMessage() );
    }

}
