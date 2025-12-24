package pro.sinatra.mini.infrastructure;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import pro.sinatra.mini.application.exception.NenhumaVendaNoPeriodoException;

import java.time.Instant;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NenhumaVendaNoPeriodoException.class)
    public ProblemDetail handleNenhumaVendaNoPeriodo(NenhumaVendaNoPeriodoException ex, WebRequest request) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problem.setTitle("Nenhuma venda encontrada no período");
        problem.setDetail(ex.getMessage());
        problem.setProperty("timestamp", Instant.now().toString());
        problem.setProperty("path", request.getDescription(false));

        return problem;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgumentException(IllegalArgumentException ex, WebRequest request) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Argumento inválido fornecido");
        problem.setDetail(ex.getMessage());
        problem.setProperty("timestamp", Instant.now().toString());
        problem.setProperty("path", request.getDescription(false));

        return problem;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleAllExceptions(Exception ex, WebRequest request) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problem.setTitle("Erro interno no servidor");
        String detail = ex.getMessage() != null ? ex.getMessage() : "Ocorreu um erro inesperado";
        problem.setDetail(detail);
        problem.setProperty("timestamp", Instant.now().toString());
        problem.setProperty("path", request.getDescription(false));

        return problem;
    }

}
