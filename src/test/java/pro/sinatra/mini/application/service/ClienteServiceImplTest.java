package pro.sinatra.mini.application.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sinatra.mini.application.dto.ClienteDTO;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.application.ports.repository.ClienteRepositorioPort;
import pro.sinatra.mini.application.ports.repository.LojaRepositorioPort;
import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.domain.model.Loja;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceImplTest {

    @Mock
    private ClienteRepositorioPort clienteRepository;

    @Mock
    private LojaRepositorioPort lojaRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    @Test
    void findAll_deveRetornarResultadoPaginado() {
        PaginationRequest pagination = new PaginationRequest(0, 10);
        Loja loja = new Loja();
        Cliente cliente = new Cliente("nome", "email", loja);
        PaginationResult<Cliente> expected = new PaginationResult<>(List.of(cliente), 1L, 0, 10, 1);

        when(clienteRepository.findAll(pagination)).thenReturn(expected);

        PaginationResult<Cliente> result = clienteService.findAll(pagination);

        assertSame(expected, result);
        verify(clienteRepository, times(1)).findAll(pagination);
    }

    @Test
    void findById_deveRetornarUmClienteQuandoExistir() {
        Loja loja = new Loja();
        Cliente cliente = new Cliente(1L, "nome", "email", loja);

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Optional<Cliente> result = clienteService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("nome", result.get().getNome());
        verify(clienteRepository).findById(1L);
    }

    @Test
    void save_persisteClienteQuandoLojaExiste() {
        ClienteDTO dto = new ClienteDTO("nome", "email", 2L);
        Loja loja = new Loja();
        loja.setId(2L);

        when(lojaRepository.findById(2L)).thenReturn(Optional.of(loja));

        Cliente saved = new Cliente(1L, "nome", "email", loja);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(saved);

        Cliente result = clienteService.save(dto);

        assertSame(saved, result);

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteRepository).save(captor.capture());
        Cliente captured = captor.getValue();
        assertEquals("nome", captured.getNome());
        assertEquals("email", captured.getEmail());
        assertEquals(loja, captured.getLoja());
    }

    @Test
    void save_deveLancarExcecaoQuandoLojaNaoExiste() {
        ClienteDTO dto = new ClienteDTO("nome", "email", 3L);

        when(lojaRepository.findById(3L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> clienteService.save(dto));

        verify(clienteRepository, never()).save(any());
    }

    @Test
    void deleteById_delegatesToRepository() {
        clienteService.deleteById(5L);

        verify(clienteRepository).deleteById(5L);
    }
}

