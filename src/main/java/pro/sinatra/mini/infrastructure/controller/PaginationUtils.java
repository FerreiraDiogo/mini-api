package pro.sinatra.mini.infrastructure.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import pro.sinatra.mini.application.dto.PaginationRequest;

public class PaginationUtils {

    private PaginationUtils(){}

    public static PaginationRequest obterPaginationRequest(Pageable pageable){
        String sortBy = null;
        String direction = null;
        Sort sort = pageable.getSort();
        if (sort.isSorted()) {
            Sort.Order order = sort.iterator().next();
            sortBy = order.getProperty();
            direction = order.getDirection().name().toLowerCase();
        }

        return new PaginationRequest(pageable.getPageNumber(), pageable.getPageSize(), sortBy, direction);
    }
}
