package com.aula.pessoa.service;

import com.aula.pessoa.config.exceptions.EntityNotFoundException;
import com.aula.pessoa.entities.Pessoa;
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

    Pessoa pessoa;

    @BeforeEach
    void setUp() {
        pessoa = new Pessoa();
        pessoa.setNome("Victor");
        pessoa.setCpf("550.237.840-37");
        pessoa.setEmail("victor@email.com");
        pessoa.setDataNascimento(LocalDate.of(1980, 1, 1));
    }


    @Test
    @DisplayName("Salvando um usuario atraves do metodo save da service")
    void cenario01 (){
        var response = pessoaService.save(pessoa);
        Assertions.assertEquals(1L,  response.getId() );
    }

    @Test
    @DisplayName("Capturando not found excpetion")
    void cenario02(){

        Assertions.assertThrows(EntityNotFoundException.class,
                () -> pessoaService.findById(5l) );

    }

    @Test
    @DisplayName("Testando o findById e retornando o sucesso")
    void cenario03(){

        var response = pessoaService.findById(1L);
        Assertions.assertEquals(1L, response.getId() );
    }


}
