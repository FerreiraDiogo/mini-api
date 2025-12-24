package pro.sinatra.mini.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.application.dto.PedidoDTO;
import pro.sinatra.mini.application.ports.PedidoService;
import pro.sinatra.mini.application.ports.repository.ClienteRepositorioPort;
import pro.sinatra.mini.application.ports.repository.LojaRepositorioPort;
import pro.sinatra.mini.application.ports.repository.PedidoRepositorioPort;
import pro.sinatra.mini.domain.model.Cliente;
import pro.sinatra.mini.domain.model.ItemPedido;
import pro.sinatra.mini.domain.model.Loja;
import pro.sinatra.mini.domain.model.Pedido;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepositorioPort pedidoRepository;
    private final LojaRepositorioPort lojaRepository;
    private final ClienteRepositorioPort clienteRepository;

    @Override
    public PaginationResult<Pedido> findAll(PaginationRequest pagination) {
        return pedidoRepository.findAll(pagination);
    }

    @Override
    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }

    @Override
    public Pedido save(PedidoDTO dto) {
        Pedido pedido = montarPedido(dto);
        return pedidoRepository.save(pedido);
    }

    private Pedido montarPedido(PedidoDTO dto) {
        Loja loja = lojaRepository.findById(dto.lojaId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Loja não encontrada com o id fornecido: " + dto.lojaId()));

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Cliente não encontrado com o id fornecido: " + dto.clienteId()));

        List<ItemPedido> itens = dto.itens().stream().map(item ->
                new ItemPedido(
                        item.descricaoProduto(),
                        item.quantidade(),
                        item.precoUnitario(),
                        item.totalItem()
                )
        ).toList();

        return new Pedido(
                dto.dataPedido(),
                dto.status(),
                dto.total(),
                dto.metodoPagamento(),
                loja,
                cliente,
                itens
        );
    }

    @Override
    public void deleteById(Long id) {
        pedidoRepository.deleteById(id);
    }
}