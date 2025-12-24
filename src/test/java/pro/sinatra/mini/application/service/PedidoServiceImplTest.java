package pro.sinatra.mini.application.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sinatra.mini.application.dto.PedidoDTO;
import pro.sinatra.mini.application.ports.repository.ClienteRepositorioPort;
import pro.sinatra.mini.application.ports.repository.LojaRepositorioPort;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;
import pro.sinatra.mini.infrastructure.request.ItemPedidoRequest;
import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.domain.model.ItemPedido;
import pro.sinatra.mini.domain.model.Loja;
import pro.sinatra.mini.domain.model.Pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServiceImplTest {

    @Mock
    private PedidoRepositorioPort pedidoRepository;

    @Mock
    private LojaRepositorioPort lojaRepository;

    @Mock
    private ClienteRepositorioPort clienteRepository;

    @InjectMocks
    private PedidoServiceImpl pedidoService;

    @Test
    void findAll_delegatesToRepository() {
        var pagination = new pro.sinatra.mini.application.dto.PaginationRequest(0, 10);
        var expected = new pro.sinatra.mini.application.dto.PaginationResult<Pedido>(List.of(), 0L, 0, 10, 0);

        when(pedidoRepository.findAll(pagination)).thenReturn(expected);

        var result = pedidoService.findAll(pagination);

        assertSame(expected, result);
        verify(pedidoRepository).findAll(pagination);
    }

    @Test
    void findById_delegatesToRepository() {
        Pedido pedido = new Pedido();
        when(pedidoRepository.findById(3L)).thenReturn(Optional.of(pedido));

        Optional<Pedido> opt = pedidoService.findById(3L);

        assertTrue(opt.isPresent());
        assertSame(pedido, opt.get());
        verify(pedidoRepository).findById(3L);
    }

    @Test
    void save_devePersistirQuandoLojaEClienteExistem() {
        Loja loja = new Loja();
        loja.setId(2L);
        Cliente cliente = new Cliente();
        cliente.setId(4L);

        when(lojaRepository.findById(2L)).thenReturn(Optional.of(loja));
        when(clienteRepository.findById(4L)).thenReturn(Optional.of(cliente));

        ItemPedidoRequest item = new ItemPedidoRequest("produto", 1, new BigDecimal("10.00"), new BigDecimal("10.00"));
        PedidoDTO dto = new PedidoDTO(LocalDateTime.now(), "NEW", new BigDecimal("10.00"), "CARD", 2L, 4L, List.of(item));

        Pedido saved = new Pedido();
        when(pedidoRepository.save(any(Pedido.class))).thenReturn(saved);

        Pedido result = pedidoService.save(dto);

        assertSame(saved, result);

        ArgumentCaptor<Pedido> captor = ArgumentCaptor.forClass(Pedido.class);
        verify(pedidoRepository).save(captor.capture());

        Pedido captured = captor.getValue();
        assertEquals("NEW", captured.getStatus());
        assertEquals(new BigDecimal("10.00"), captured.getTotal());
        assertEquals(loja, captured.getLoja());
        assertEquals(cliente, captured.getCliente());
        assertNotNull(captured.getItens());
        assertEquals(1, captured.getItens().size());
        ItemPedido ip = captured.getItens().get(0);
        assertEquals("produto", ip.getDescricaoProduto());
        assertEquals(1, ip.getQuantidade());
    }

    @Test
    void save_deveLancarExcecaoQuandoLojaNaoExiste() {
        when(lojaRepository.findById(99L)).thenReturn(Optional.empty());
        ItemPedidoRequest item = new ItemPedidoRequest("produto", 1, new BigDecimal("10.00"), new BigDecimal("10.00"));
        PedidoDTO dto = new PedidoDTO(LocalDateTime.now(), "NEW", new BigDecimal("10.00"), "CARD", 99L, 4L, List.of(item));

        assertThrows(IllegalArgumentException.class, () -> pedidoService.save(dto));

        verify(pedidoRepository, never()).save(any());
    }

    @Test
    void deleteById_delegatesToRepository() {
        pedidoService.deleteById(11L);

        verify(pedidoRepository).deleteById(11L);
    }
}

