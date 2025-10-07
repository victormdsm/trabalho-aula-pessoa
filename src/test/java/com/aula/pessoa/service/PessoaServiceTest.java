package com.aula.pessoa.service;

import com.aula.pessoa.config.exceptions.FailedSaveException;
import com.aula.pessoa.entities.Pessoa;
import com.aula.pessoa.repository.PessoaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;


@ExtendWith(MockitoExtension.class)
public class PessoaServiceTest {

    @InjectMocks
    PessoaService pessoaService;

    @Mock
    PessoaRepository pessoaRepository;

    Pessoa pessoa;

    @BeforeEach
    void setUp() {
        pessoa = new Pessoa(1L, "Roberto Santos",
                LocalDate.of(1995, 12, 12), "001.998.830-33", "roberto@email.com" );
    }


    @Test
    @DisplayName("Validando o metodo de salvar pessoa")
    void cenario02() {
        var pessoaSave = new Pessoa();

        Mockito.when(pessoaRepository.save(pessoaSave)).thenReturn(pessoa);

        var resultado = pessoaService.save(pessoaSave);
        Assertions.assertEquals(pessoa, resultado);
    }

    @Test
    @DisplayName("Lancando excessao de integridade ao salvar o objeto")
    void cenario03() {

        Mockito.when(pessoaRepository.save(pessoa))
                .thenThrow(new DataIntegrityViolationException("duplicado"));

        FailedSaveException exception =
                Assertions.assertThrows(FailedSaveException.class, () -> {
                    pessoaService.save(pessoa);
                });

        Assertions.assertEquals("Falha ao salvar, email ou cpf ja cadastrados", exception.getMessage());
    }

}
