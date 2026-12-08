
package ch.diethelm.backend.controller;

import java.util.NoSuchElementException;
import ch.diethelm.backend.model.Game;
import ch.diethelm.backend.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GameController.class)
class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GameService gameService;

    @Test
    void getAllGames_returnsTwoGames() throws Exception {
        Game game1 = Game.builder().id(1L).title("Portal").build();
        Game game2 = Game.builder().id(2L).title("Minecraft").build();

        when(gameService.getAllGames()).thenReturn(List.of(game1, game2));

        mockMvc.perform(get("/api/games"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Portal"));
    }

    @Test
    void searchByTitle_returnsMatchingGame() throws Exception {
        Game game = Game.builder()
                .id(1L)
                .title("Portal")
                .build();

        when(gameService.searchByTitle("portal"))
                .thenReturn(List.of(game));

        mockMvc.perform(get("/api/games/search")
                .param("title", "portal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Portal"));
    }

    @Test
    void getGameById_unknownId_returns404() throws Exception {
        when(gameService.getGameById(99L))
                .thenThrow(new NoSuchElementException("Spiel nicht gefunden"));

        mockMvc.perform(get("/api/games/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Spiel nicht gefunden"));
    }

}
