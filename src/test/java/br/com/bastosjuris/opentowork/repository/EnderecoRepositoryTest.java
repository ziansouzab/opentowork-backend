package br.com.bastosjuris.opentowork.repository;

import br.com.bastosjuris.opentowork.models.Endereco;
import br.com.bastosjuris.opentowork.repositories.EnderecoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class EnderecoRepositoryTest {

    @Autowired
    private EnderecoRepository repository;

    @Test
    void deveSalvarEnderecoCompleto(){

        Endereco e = new Endereco();
        e.setLogradouro("Rua das Flores");
        e.setNumero("123");
        e.setComplemento("Apto 101");
        e.setCidade("Três Rios");
        e.setEstado("RJ");
        e.setCep("25800-000");

        Endereco salvo = repository.save(e);

        assertNotNull(salvo.getId());
        assertEquals("25800-000", salvo.getCep());
        assertEquals("RJ", salvo.getEstado());
    }
}
