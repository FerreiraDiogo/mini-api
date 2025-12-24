package pro.sinatra.mini.application.dto;

import java.util.List;

public record PaginationResult<T>(List<T> content, long totalElements, int page, int size, int totalPages) {
}
