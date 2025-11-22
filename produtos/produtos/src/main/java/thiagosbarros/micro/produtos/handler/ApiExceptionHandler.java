package thiagosbarros.micro.produtos.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import thiagosbarros.micro.produtos.dto.errors.ErroResposta;
import thiagosbarros.micro.produtos.exception.NotFoundException;

import java.util.List;

@RestControllerAdvice
public class ApiExceptionHandler {
    //404
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResposta handleNotFoundException(NotFoundException e) {
        return new ErroResposta( HttpStatus.NOT_FOUND.value(),e.getMessage(), List.of());
    }
}
