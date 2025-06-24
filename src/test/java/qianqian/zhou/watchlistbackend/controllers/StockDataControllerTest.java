package qianqian.zhou.watchlistbackend.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import qianqian.zhou.watchlistbackend.models.StockData;
import qianqian.zhou.watchlistbackend.services.StockDataService;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;


@WebMvcTest(StockDataController.class)
class StockDataControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StockDataService stockDataService;

    @Test
    void getAllStocksTest() throws Exception {
        List<StockData> mockStocks = List.of(
                new StockData("Apple Inc", "AAPL", 123.45),
                new StockData("Tesla Inc", "TSLA", 765.35)
        );

        given(stockDataService.getAllStocks()).willReturn(mockStocks);

        mockMvc.perform(get("/api/stocks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].symbol").value("AAPL"))
                .andExpect(jsonPath("$[1].symbol").value("TSLA"));
    }

    @Test
    void searchStocksTest() throws Exception {
        List<StockData> result = List.of(
                new StockData("Tesla Inc", "TSLA", 786.25)
        );

        given(stockDataService.searchStocks("tesla")).willReturn(result);

        mockMvc.perform(get("/api/stocks/search")
                        .param("text", "tesla"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].symbol").value("TSLA"));

    }

}