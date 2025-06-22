package qianqian.zhou.watchlistbackend.services;

import org.junit.jupiter.api.Test;
import qianqian.zhou.watchlistbackend.models.StockData;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StockDataServiceImplTest {

    @Test
    void testStockDataLoading() throws IOException {
        StockDataServiceImpl stockDataService = new StockDataServiceImpl();
        List<StockData> stocks = stockDataService.getAllStocks();

        assertNotNull(stocks);
        assertFalse(stocks.isEmpty(), "Stock list should not be empty");

        StockData first = stocks.get(0);
        assertNotNull(first.getSymbol());
        assertNotNull(first.getCompanyName());
    }

}