package pro.sinatra.mini.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TotalDiarioDTO(
        LocalDateTime data,
        BigDecimal total
) {

    public String obtemDataFormatada() {
        return this.data.toLocalDate().toString() +"-"+ this.data.getDayOfWeek();
    }
}
