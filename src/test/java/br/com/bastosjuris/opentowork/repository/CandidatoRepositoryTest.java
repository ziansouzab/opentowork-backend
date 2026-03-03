package br.com.bastosjuris.opentowork.repository;

import br.com.bastosjuris.opentowork.models.Candidato;
import br.com.bastosjuris.opentowork.models.Endereco;
import br.com.bastosjuris.opentowork.repositories.CandidatoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class CandidatoRepositoryTest {

    @Autowired
    private CandidatoRepository repository;

    @Test
    void deveSalvarCandidatoComSucesso() {
        Endereco e = new Endereco();
        e.setLogradouro("Rua das Flores");
        e.setNumero("123");
        e.setCep("01234-567");
        e.setComplemento("Apto 11");
        e.setCidade("Três Rios");
        e.setEstado("RJ");

        Candidato c = new Candidato();
        c.setNomeCompleto("João");
        c.setEmail("joao@email.com");
        c.setSenha("123456");
        c.setDataNascimento(LocalDate.of(2000, 1, 1));
        c.setTelefone("119888887777");
        c.setEndereco(e);

        Candidato salvo = repository.save(c);

        assertNotNull(salvo.getId());
        assertNotNull(salvo.getEndereco().getId());
        assertEquals("joao@email.com", salvo.getEmail());
        assertEquals("01234-567", salvo.getEndereco().getCep());
    }

    @Test
    void deveSalvarCandidatoSemEndereco(){
        Candidato c = new Candidato();
        c.setNomeCompleto("João");
        c.setEmail("light@email.com");
        c.setSenha("123456");
        c.setDataNascimento(LocalDate.of(2000, 1, 1));
        c.setTelefone("119888887777");

        Candidato salvo = repository.save(c);

        assertNotNull(salvo.getId());
        assertNull(salvo.getEndereco());
    }
}
