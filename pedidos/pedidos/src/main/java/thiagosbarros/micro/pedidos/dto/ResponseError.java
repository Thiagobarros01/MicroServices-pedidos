package thiagosbarros.micro.pedidos.dto;

import java.util.ArrayList;
import java.util.List;

public record ResponseError(
        int status,
        List<FieldError> field,
        String message
) {
}
