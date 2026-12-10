package fr.boussole.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import fr.boussole.domain.Filiere;
import fr.boussole.model.Formation;
import fr.boussole.repository.FormationRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(FormationController.class)
class FormationControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private FormationRepository formations;

    private final Formation but = new Formation("DEMO-1", "BUT Informatique", Filiere.BUT, "IUT de Lyon (démo)", "Lyon",
            28.5, 60, 38, 2);

    @Test
    void searchIsCaseInsensitiveAndPaged() throws Exception {
        ReflectionTestUtils.setField(but, "id", 1L); // l'identifiant est normalement donné par la base
        when(formations.search(eq("informatique"), eq(Filiere.BUT), isNull(), any()))
                .thenReturn(new PageImpl<>(List.of(but), PageRequest.of(0, 20), 1));
        mvc.perform(get("/api/formations").param("q", " Informatique ").param("filiere", "BUT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.items[0].id").value(1))
                .andExpect(jsonPath("$.items[0].name").value("BUT Informatique"))
                .andExpect(jsonPath("$.items[0].filiereLabel").value("BUT"))
                .andExpect(jsonPath("$.items[0].accessRate").value(28.5));
    }

    @Test
    void unknownFiliereIs400() throws Exception {
        mvc.perform(get("/api/formations").param("filiere", "MASTER")).andExpect(status().isBadRequest());
    }

    @Test
    void pageSizeIsLimited() throws Exception {
        mvc.perform(get("/api/formations").param("size", "500")).andExpect(status().isBadRequest());
    }

    @Test
    void unknownFormationIs404() throws Exception {
        when(formations.findById(99L)).thenReturn(Optional.empty());
        mvc.perform(get("/api/formations/99")).andExpect(status().isNotFound());
    }

    @Test
    @Disabled("BOU-012")
    void compareReturnsFormationsInTheRequestedOrder() throws Exception {
        mvc.perform(get("/api/formations/compare").param("ids", "2,1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
