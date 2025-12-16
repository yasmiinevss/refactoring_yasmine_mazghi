package org.simplecash;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.simplecash.adapters.out.persistence.entity.Client;
import org.simplecash.adapters.out.persistence.entity.CompteCourant;
import org.simplecash.adapters.out.persistence.entity.CompteEpargne;
import org.simplecash.adapters.out.persistence.entity.Conseiller;
import org.simplecash.adapters.out.persistence.repository.ClientRepository;
import org.simplecash.adapters.out.persistence.repository.CompteRepository;
import org.simplecash.adapters.out.persistence.repository.ConseillerRepository;
import org.simplecash.dto.ClientCreateDto;
import org.simplecash.dto.ClientUpdateDto;
import org.simplecash.dto.ConseillerCreateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class HexagonalArchitectureIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ConseillerRepository conseillerRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CompteRepository compteRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Conseiller savedConseiller;
    private Client savedClient1;
    private Client savedClient2;
    private CompteCourant compteC1;
    private CompteEpargne compteE2;

    @BeforeEach
    void setUp() {
        // Clean DB
        compteRepository.deleteAll();
        clientRepository.deleteAll();
        conseillerRepository.deleteAll();

        // Seed Conseiller
        Conseiller conseiller = new Conseiller();
        conseiller.setNom("Smith");
        conseiller.setPrenom("John");
        savedConseiller = conseillerRepository.save(conseiller);

        // Seed Client 1
        Client client1 = new Client();
        client1.setNom("Doe");
        client1.setPrenom("Jane");
        client1.setAdresse("123 Street");
        client1.setVille("Paris");
        client1.setCodePostal("75001");
        client1.setTelephone("0102030405");
        client1.setConseiller(savedConseiller);
        savedClient1 = clientRepository.save(client1);

        // Seed Account for Client 1
        compteC1 = new CompteCourant();
        compteC1.setNumeroCompte("C1000");
        compteC1.setSolde(1000.0);
        compteC1.setClient(savedClient1);
        compteC1 = compteRepository.save(compteC1);

        // Seed Client 2
        Client client2 = new Client();
        client2.setNom("Dupont");
        client2.setPrenom("Jean");
        client2.setAdresse("456 Avenue");
        client2.setVille("Lyon");
        client2.setCodePostal("69001");
        client2.setTelephone("0607080910");
        client2.setConseiller(savedConseiller);
        savedClient2 = clientRepository.save(client2);

        // Seed Account for Client 2
        compteE2 = new CompteEpargne();
        compteE2.setNumeroCompte("E2000");
        compteE2.setSolde(500.0);
        compteE2.setClient(savedClient2);
        compteE2 = compteRepository.save(compteE2);
    }

    // --- CONSEILLERS ROUTES ---

    @Test
    void testGetConseillers() throws Exception {
        mockMvc.perform(get("/conseillers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nom", is("Smith")));
    }

    @Test
    void testCreateConseiller() throws Exception {
        ConseillerCreateDto dto = new ConseillerCreateDto("Wick", "John");
        mockMvc.perform(post("/conseillers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom", is("Wick")));
    }

    // --- CLIENTS ROUTES ---

    @Test
    void testGetClients() throws Exception {
        mockMvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void testGetClientById() throws Exception {
        mockMvc.perform(get("/clients/" + savedClient1.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom", is("Doe")));
    }

    @Test
    void testCreateClient() throws Exception {
        ClientCreateDto dto = new ClientCreateDto(
                "New", "Client", "Addr", "00000", "City", "0101010101", savedConseiller.getId()
        );

        mockMvc.perform(post("/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom", is("New")))
                .andExpect(jsonPath("$.nomConseiller", is("Smith")));
    }

    @Test
    void testUpdateClient() throws Exception {
        // DTO signature: adresse, codePostal, ville, telephone, conseillerId
        ClientUpdateDto dto = new ClientUpdateDto(
                "Addr", "00000", "City", "0101010101", savedConseiller.getId()
        );

        // Update assertions because we can't update nom/prenom via this DTO anymore
        mockMvc.perform(put("/clients/" + savedClient1.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ville", is("City")));
    }

    // --- COMPTES ROUTES ---

    @Test
    void testCrediter() throws Exception {
        mockMvc.perform(post("/comptes/" + compteC1.getId() + "/crediter")
                        .param("montant", "100.0"))
                .andExpect(status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content().string("Crédit effectué"));

        // Verify in DB
        CompteCourant c = (CompteCourant) compteRepository.findById(compteC1.getId()).orElseThrow();
        // 1000 + 100 = 1100
        assert c.getSolde() == 1100.0;
    }

    @Test
    void testDebiter() throws Exception {
        mockMvc.perform(post("/comptes/" + compteC1.getId() + "/debiter")
                        .param("montant", "100.0"))
                .andExpect(status().isOk());

        // Verify in DB
        CompteCourant c = (CompteCourant) compteRepository.findById(compteC1.getId()).orElseThrow();
        // 1000 - 100 = 900
        assert c.getSolde() == 900.0;
    }

    @Test
    void testVirement() throws Exception {
        mockMvc.perform(post("/comptes/virement")
                        .param("emetteur", String.valueOf(compteC1.getId()))
                        .param("recepteur", String.valueOf(compteE2.getId()))
                        .param("montant", "200.0"))
                .andExpect(status().isOk());

        // Verify Emetteur (1000 - 200 = 800)
        CompteCourant c1 = (CompteCourant) compteRepository.findById(compteC1.getId()).orElseThrow();
        assert c1.getSolde() == 800.0;

        // Verify Recepteur (500 + 200 = 700)
        CompteEpargne c2 = (CompteEpargne) compteRepository.findById(compteE2.getId()).orElseThrow();
        assert c2.getSolde() == 700.0;
    }

    @Test
    void testDebiterInsufficientFunds() throws Exception {
         // 1000 available, try 2000
         try {
             mockMvc.perform(post("/comptes/" + compteC1.getId() + "/debiter")
                             .param("montant", "2000.0"))
                     .andExpect(status().isInternalServerError()) // or however exception is handled, Service throws RuntimeException
                     .andReturn();
         } catch (Exception e) {
             // Exception expected if not handled by GlobalException handler specifically for this RuntimeException
         }
    }
}
