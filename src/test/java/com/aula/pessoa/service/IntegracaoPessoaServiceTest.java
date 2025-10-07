package com.aula.pessoa.service;

import com.aula.pessoa.config.exceptions.EntityNotFoundException;
import com.aula.pessoa.config.exceptions.FailedSaveException;
import com.aula.pessoa.entities.Pessoa;
import com.aula.pessoa.repository.PessoaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

@SpringBootTest
@ActiveProfiles("test")
public class IntegracaoPessoaServiceTest {


    @Autowired
    PessoaService pessoaService;

    @Autowired
    PessoaRepository pessoaRepository;
    Pessoa pessoa;

    @BeforeEach
    void setUp() {
        pessoaRepository.deleteAll();
        pessoa = new Pessoa();
        pessoa.setNome("Victor");
        pessoa.setCpf("550.237.840-37");
        pessoa.setEmail("victor@email.com");
        pessoa.setDataNascimento(LocalDate.of(1980, 1, 1));
        pessoaRepository.save(pessoa);
    }


    @Test
    @DisplayName("Salvando um usuario atraves do metodo save da service")
    void cenario01 (){
        var pessoaSave = new Pessoa();
        pessoaSave.setNome("teste");
        pessoaSave.setCpf("711.222.130-77");
        pessoaSave.setEmail("teste@email.com");
        pessoaSave.setDataNascimento(LocalDate.of(1980, 1, 1));
        var response = pessoaService.save(pessoaSave);
        Assertions.assertEquals(pessoaSave.getNome(), response.getNome());
        Assertions.assertNotNull(response.getId());
    }

    @Test
    @DisplayName("Capturando not found excpetion")
    void cenario02(){
        Assertions.assertThrows(EntityNotFoundException.class,
                () -> pessoaService.findById(10000L) );
    }

    @Test
    @DisplayName("Testando o findById e retornando o sucesso")
    void cenario03(){
        var id = pessoa.getId();
        var response = pessoaService.findById(id);
        Assertions.assertEquals(id, response.getId() );
    }

    @Test
    @DisplayName("Teste de salvar um objeto igual ao que ja existe e retornar erro")
    void cenario04(){
        var p = new Pessoa();
        p.setNome("Victor");
        p.setCpf("550.237.840-37");
        p.setEmail("victor@email.com");
        p.setDataNascimento(LocalDate.of(1980, 1, 1));
        Assertions.assertThrows(FailedSaveException.class,
                () -> pessoaService.save(p));
    }


}
