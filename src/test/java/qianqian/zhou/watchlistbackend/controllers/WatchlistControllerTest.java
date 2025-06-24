package qianqian.zhou.watchlistbackend.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import qianqian.zhou.watchlistbackend.domain.Watchlist;
import qianqian.zhou.watchlistbackend.mappers.WatchlistMapper;
import qianqian.zhou.watchlistbackend.models.WatchlistDTO;
import qianqian.zhou.watchlistbackend.services.WatchlistService;
import org.springframework.http.MediaType;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.core.Is.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.junit.jupiter.api.Assertions.*;

@WebMvcTest(WatchlistController.class)
class WatchlistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private WatchlistService watchlistService;

    @MockitoBean
    private WatchlistMapper watchlistMapper;

    @Test
    void testGetWatchlist() throws Exception {
        WatchlistDTO dto = WatchlistDTO.builder()
                .symbol("AAPL")
                .companyName("Apple Inc.")
                .currentPrice(189.25)
                .build();

        given(watchlistService.getWatchlist()).willReturn(List.of(dto));

        mockMvc.perform(get("/api/watchlist")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].currentPrice").value(189.25));
    }

    @Test
    void testAddToWatchlist() throws Exception {
        Watchlist added = Watchlist.builder()
                .symbol("F")
                .companyName("Ford Motor Company")
                .currentPrice(10.75)
                .build();

        WatchlistDTO dto = WatchlistDTO.builder()
                .symbol("F")
                .companyName("Ford Motor Company")
                .currentPrice(10.75)
                .build();

        given(watchlistMapper.watchlistToWatchlistDto(added)).willReturn(dto);
        given(watchlistService.addToWatchlist(dto)).willReturn(dto);

        mockMvc.perform(post("/api/watchlist")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(added)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/watchlist/F"))
                .andExpect(jsonPath("$.symbol").value("F"))
                .andExpect(jsonPath("$.currentPrice").value(10.75));
    }

    @Test
    void testRemoveFromWatchlist() throws Exception {

        given(watchlistService.removeFromWatchlistBySymbol("AAPL")).willReturn(true);

        mockMvc.perform(delete("/api/watchlist/AAPL"))
                .andExpect(status().isOk())
                .andExpect((content().string("Removed successfully!")));
    }

    @Test
    void testRemoveFromWatchlistNotFound() throws Exception {
        given(watchlistService.removeFromWatchlistBySymbol("NONE")).willReturn(false);

        mockMvc.perform(delete("/api/watchlist/NONE"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Symbol not found"));
    }



}