package qianqian.zhou.watchlistbackend.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import qianqian.zhou.watchlistbackend.models.StockData;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StockDataServiceImplTest {

    private StockDataServiceImpl stockDataService;
    @BeforeEach
    void setUp() throws IOException {
        stockDataService = new StockDataServiceImpl();
    }
    @Test
    void testStockDataLoading() throws IOException {
        List<StockData> stocks = stockDataService.getAllStocks();

        assertNotNull(stocks);
        assertFalse(stocks.isEmpty(), "Stock list should not be empty");

        StockData first = stocks.get(0);
        assertNotNull(first.getSymbol());
        assertNotNull(first.getCompanyName());
    }

    @Test
    void testSearchStocks() {
        List<StockData> stocks = stockDataService.searchStocks("AAPL");
        assertFalse(stocks.isEmpty());
        assertTrue(stocks.stream().anyMatch(stock ->
                stock.getSymbol().equalsIgnoreCase("AAPL") ||
                stock.getCompanyName().toLowerCase().contains("appl")
        ));
    }

}