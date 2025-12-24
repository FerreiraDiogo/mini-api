package pro.sinatra.mini.infrastructure.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import pro.sinatra.mini.application.ports.repository.ClienteRepositorioPort;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.domain.model.Cliente;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryAdapter implements ClienteRepositorioPort {

    private final JPAClienteRepository clienteRepository;

    @Override
    public PaginationResult<Cliente> findAll(PaginationRequest pagination) {
        int page = Math.max(0, pagination.page());
        int size = Math.max(1, pagination.size());

        Pageable pageable;
        if (pagination.sortBy() != null && !pagination.sortBy().isBlank()) {
            Sort.Direction dir = Sort.Direction.ASC;
            if (pagination.direction() != null && pagination.direction().equalsIgnoreCase("desc")) {
                dir = Sort.Direction.DESC;
            }
            Sort sort = Sort.by(dir, pagination.sortBy());
            pageable = PageRequest.of(page, size, sort);
        } else {
            pageable = PageRequest.of(page, size);
        }

        Page<Cliente> result = clienteRepository.findAll(pageable);
        return new PaginationResult<>(result.getContent(), result.getTotalElements(), result.getNumber(), result.getSize(), result.getTotalPages());
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }
}
