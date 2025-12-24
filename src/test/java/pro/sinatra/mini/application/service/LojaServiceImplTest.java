package pro.sinatra.mini.application.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sinatra.mini.application.dto.PaginationRequest;
import pro.sinatra.mini.application.dto.PaginationResult;
import pro.sinatra.mini.application.ports.repository.LojaRepositorioPort;
import pro.sinatra.mini.domain.model.Loja;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LojaServiceImplTest {

    @Mock
    private LojaRepositorioPort lojaRepository;

    @InjectMocks
    private LojaServiceImpl lojaService;

    @Test
    void findAll_delegatesToRepository() {
        PaginationRequest pagination = new PaginationRequest(0, 10);
        Loja l = new Loja();
        PaginationResult<Loja> expected = new PaginationResult<>(java.util.List.of(l), 1L, 0, 10, 1);

        when(lojaRepository.findAll(pagination)).thenReturn(expected);

        PaginationResult<Loja> result = lojaService.findAll(pagination);

        assertSame(expected, result);
        verify(lojaRepository).findAll(pagination);
    }

    @Test
    void findById_delegates() {
        Loja l = new Loja();
        when(lojaRepository.findById(1L)).thenReturn(Optional.of(l));

        Optional<Loja> opt = lojaService.findById(1L);

        assertTrue(opt.isPresent());
        assertSame(l, opt.get());
        verify(lojaRepository).findById(1L);
    }

    @Test
    void save_delegates() {
        Loja l = new Loja();
        when(lojaRepository.save(l)).thenReturn(l);

        Loja result = lojaService.save(l);

        assertSame(l, result);
        verify(lojaRepository).save(l);
    }

    @Test
    void deleteById_delegates() {
        lojaService.deleteById(7L);

        verify(lojaRepository).deleteById(7L);
    }
}

