package pro.sinatra.mini.application.dto;

public record PaginationRequest(int page, int size, String sortBy, String direction) {

    public PaginationRequest {
        // keep values as provided; validation or normalization is done in adapter layer
    }

    public PaginationRequest(int page, int size) {
        this(page, size, null, null);
    }

}
