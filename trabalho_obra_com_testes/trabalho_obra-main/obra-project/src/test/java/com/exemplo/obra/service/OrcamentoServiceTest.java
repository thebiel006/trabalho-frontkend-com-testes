package com.exemplo.obra.service;

import com.exemplo.obra.dto.ArestaInputDTO;
import com.exemplo.obra.dto.OrcamentoRequestDTO;
import com.exemplo.obra.entity.Orcamento;
import com.exemplo.obra.repository.OrcamentoRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OrcamentoServiceTest {

    @Test
    void deveCriarOrcamentoCalculandoMateriaisELucro() {
        OrcamentoRepository repository = mock(OrcamentoRepository.class);
        when(repository.save(any(Orcamento.class))).thenAnswer(invocation -> invocation.getArgument(0));
        OrcamentoService service = new OrcamentoService(repository);

        OrcamentoRequestDTO request = montarRequestValido();
        Orcamento resultado = service.criar(request);

        assertEquals("Cliente Teste", resultado.getNomeCliente());
        assertEquals(15.0, resultado.getAreaTotal());
        assertEquals(3.0, resultado.getVolumeConcreto());
        assertEquals(203, resultado.getQuantidadeTijolos());
        assertEquals(1593.6, resultado.getCustoMateriais());
        assertEquals(20.0, resultado.getMargemLucro());
        assertEquals(318.72, resultado.getValorLucro());
        assertEquals(1912.32, resultado.getValorFinal());
        assertEquals(2, resultado.getArestas().size());
        verify(repository).save(any(Orcamento.class));
    }

    @Test
    void deveBuscarOrcamentoPorNumero() {
        OrcamentoRepository repository = mock(OrcamentoRepository.class);
        Orcamento orcamento = new Orcamento();
        when(repository.findByNumero("ABC12345")).thenReturn(Optional.of(orcamento));
        OrcamentoService service = new OrcamentoService(repository);

        Orcamento resultado = service.buscarPorNumero("ABC12345");

        assertSame(orcamento, resultado);
        verify(repository).findByNumero("ABC12345");
    }

    @Test
    void deveLancarErroQuandoBuscarNumeroInexistente() {
        OrcamentoRepository repository = mock(OrcamentoRepository.class);
        when(repository.findByNumero("00000000")).thenReturn(Optional.empty());
        OrcamentoService service = new OrcamentoService(repository);

        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> service.buscarPorNumero("00000000"));

        assertTrue(erro.getMessage().contains("Orçamento não encontrado"));
    }

    @Test
    void deveRejeitarOrcamentoSemArestas() {
        OrcamentoRepository repository = mock(OrcamentoRepository.class);
        OrcamentoService service = new OrcamentoService(repository);
        OrcamentoRequestDTO request = new OrcamentoRequestDTO();
        request.setNomeCliente("Cliente Teste");
        request.setArestas(List.of());

        assertThrows(IllegalArgumentException.class, () -> service.criar(request));
        verify(repository, never()).save(any());
    }

    @Test
    void deveRejeitarMedidasInvalidas() {
        OrcamentoRepository repository = mock(OrcamentoRepository.class);
        OrcamentoService service = new OrcamentoService(repository);
        OrcamentoRequestDTO request = montarRequestValido();
        request.getArestas().get(0).setComprimento(0);

        assertThrows(IllegalArgumentException.class, () -> service.criar(request));
        verify(repository, never()).save(any());
    }

    private OrcamentoRequestDTO montarRequestValido() {
        ArestaInputDTO parede1 = new ArestaInputDTO();
        parede1.setComprimento(5.0);
        parede1.setAltura(3.0);
        parede1.setEspessura(0.2);

        ArestaInputDTO parede2 = new ArestaInputDTO();
        parede2.setComprimento(2.0);
        parede2.setAltura(3.0);
        parede2.setEspessura(0.2);
        parede2.setTemPorta(true);
        parede2.setAlturaAbertura(2.0);
        parede2.setLarguraAbertura(3.0);

        OrcamentoRequestDTO request = new OrcamentoRequestDTO();
        request.setNomeCliente("Cliente Teste");
        request.setArestas(List.of(parede1, parede2));
        request.setAlturaTijolo(0.19);
        request.setLarguraTijolo(0.39);
        request.setPrecoTijolo(1.20);
        request.setPrecoMetroCubicoConcreto(450.00);
        request.setMargemLucro(20.0);
        return request;
    }
}
