package pro.sinatra.mini.infrastructure;

import pro.sinatra.mini.application.exception.NenhumaVendaNoPeriodoException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

public class GlobalExceptionHandlerTest {

    @Test
    public void handleNenhumaVendaNoPeriodo_returnsProblemDetailNotFound() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        NenhumaVendaNoPeriodoException ex = new NenhumaVendaNoPeriodoException("nenhuma venda no periodo");
        WebRequest request = new ServletWebRequest(new MockHttpServletRequest());

        ResponseEntity<ProblemDetail> response = handler.handleNenhumaVendaNoPeriodo(ex, request);

        Assertions.assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        ProblemDetail body = response.getBody();
        Assertions.assertNotNull(body);
        Assertions.assertEquals("Nenhuma venda encontrada no período", body.getTitle());
        Assertions.assertEquals("nenhuma venda no periodo", body.getDetail());
        Assertions.assertTrue(body.getProperties().containsKey("timestamp"));
        Assertions.assertTrue(body.getProperties().containsKey("path"));
    }

    @Test
    public void handleAllExceptions_returnsProblemDetailInternalServerError() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        Exception ex = new RuntimeException("algo deu errado");
        WebRequest request = new ServletWebRequest(new MockHttpServletRequest());

        ResponseEntity<ProblemDetail> response = handler.handleAllExceptions(ex, request);

        Assertions.assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        ProblemDetail body = response.getBody();
        Assertions.assertNotNull(body);
        Assertions.assertEquals("Erro interno no servidor", body.getTitle());
        Assertions.assertEquals("algo deu errado", body.getDetail());
        Assertions.assertTrue(body.getProperties().containsKey("timestamp"));
        Assertions.assertTrue(body.getProperties().containsKey("path"));
        Assertions.assertEquals("RuntimeException", body.getProperties().get("exception"));
    }
}

