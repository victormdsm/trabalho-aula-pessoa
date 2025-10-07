package com.aula.pessoa.controller;


import com.aula.pessoa.entities.Pessoa;
import com.aula.pessoa.repository.PessoaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class IntegracaoPessoaControllerTest {

    @Autowired
    TestRestTemplate restTemplate;

    @Autowired
    PessoaRepository pessoaRepository;

    @BeforeEach
    void setUp() {
        pessoaRepository.deleteAll();

        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Teste");
        pessoa.setCpf("659.810.090-98");
        pessoa.setEmail("teste@email.com");
        pessoa.setDataNascimento(LocalDate.of(1980, 1, 1));

        pessoaRepository.save(pessoa);
    }

    @Test
    public void salvarPessoaRetornaSucesso() {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Victor");
        pessoa.setCpf("550.237.840-37");
        pessoa.setEmail("victor@email.com");
        pessoa.setDataNascimento(LocalDate.of(1980, 1, 1));

        ResponseEntity<Pessoa> response = restTemplate.postForEntity("/api/pessoas", pessoa, Pessoa.class);

        Assertions.assertEquals(HttpStatus.CREATED, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertNotNull(response.getBody().getId());
    }

    @Test
    public void alterarPessoaRetornaSucesso() {

        var response = restTemplate.getForEntity("/api/pessoas/{id}", Pessoa.class, 1);
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertNotNull(response.getBody().getId());
    }


    @Test
    public  void erroNaFormatacaoDoCpf() {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Victor");
        pessoa.setCpf("550432213424424");
        pessoa.setEmail("victor@email.com");

        var response  = restTemplate.postForEntity("/api/pessoas", pessoa, String.class);

        Assertions.assertEquals(HttpStatus.UNPROCESSABLE_ENTITY, response.getStatusCode());

    }

    @Test
    public void salvarPessoaRetornaConflict() {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Victor");
        pessoa.setCpf("659.810.090-98");
        pessoa.setEmail("victor@email.com");
        pessoa.setDataNascimento(LocalDate.of(1980, 1, 1));

        ResponseEntity<Pessoa> response = restTemplate.postForEntity("/api/pessoas", pessoa, Pessoa.class);

        Assertions.assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        Assertions.assertNotNull(response.getBody());
    }

    @Test
    public void procurarIdNaoExistente() {
        ResponseEntity<Pessoa> response = restTemplate.getForEntity("/api/pessoas/{id}", Pessoa.class, 1000);
        Assertions.assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
