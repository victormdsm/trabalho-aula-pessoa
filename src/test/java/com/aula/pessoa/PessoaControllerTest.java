package com.aula.pessoa;

import com.aula.pessoa.controller.PessoaController;
import com.aula.pessoa.entities.Pessoa;
import com.aula.pessoa.repository.PessoaRepository;
import com.aula.pessoa.service.PessoaService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;


@ExtendWith(MockitoExtension.class)
public class PessoaControllerTest {

    @InjectMocks
    private PessoaController controller;

    @Mock
    private PessoaService service;

    Pessoa pessoa;

    @BeforeEach
    void setUp(){
        pessoa = new Pessoa();
        pessoa.setId(1L);
        pessoa.setNome("Pedro");
        pessoa.setEmail("pedro@email.com");
        pessoa.setCpf("705.590.500-11");
        pessoa.setDataNascimento(LocalDate.of(1990, Month.APRIL, 1));
    }

    @Test
    void findAll(){
        Mockito.when(service.findAll()).thenReturn(List.of(pessoa));

        var result = controller.findAll();

        Assertions.assertEquals(result.getBody(), List.of(pessoa));
        Assertions.assertEquals(result.getBody().get(0).getNome(), pessoa.getNome());
        Assertions.assertEquals(result.getStatusCode(), HttpStatus.OK);

    }
}
