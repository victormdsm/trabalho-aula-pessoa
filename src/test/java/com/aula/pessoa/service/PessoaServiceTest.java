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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PessoaServiceTest {

    @InjectMocks
    PessoaService pessoaService;

    @Mock
    PessoaRepository pessoaRepository;

    Pessoa pessoa;
    List<Pessoa> pessoas;

    @BeforeEach
    void setUp() {
        pessoa = new Pessoa(1L, "Roberto Santos",
                LocalDate.of(1995, 12, 12), "001.998.830-33", "roberto@email.com" );
        pessoas = new ArrayList<>();
        pessoas.add(pessoa);
        pessoas.add(new Pessoa(2L, "Maria Oliveira",
                LocalDate.of(1990, 5, 20), "123.456.789-10", "maria@email.com"));
        pessoas.add(new Pessoa(3L, "João Pereira",
                LocalDate.of(1988, 8, 15), "987.654.321-00", "joao@email.com"));
        pessoas.add(new Pessoa(4L, "Ana Souza",
                LocalDate.of(2000, 3, 8), "456.789.123-55", "ana@email.com"));
    }

    @Test
    @DisplayName("Validando o metodo findById")
    void cenario01() {
        Mockito.when(pessoaRepository.findById(1L)).thenReturn(Optional.of(pessoa));
        var resultado = pessoaService.findById(1L);
        Assertions.assertEquals(pessoa, resultado);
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


    @Test
    @DisplayName("Testando o metodo de listar todos")
    void cenario04() {

        Mockito.when(pessoaRepository.findAll()).thenReturn(pessoas);

        var resultado = pessoaService.findAll();

        Assertions.assertEquals(pessoas, resultado);

    }

}
