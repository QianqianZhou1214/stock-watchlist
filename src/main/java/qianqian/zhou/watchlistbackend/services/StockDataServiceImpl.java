package qianqian.zhou.watchlistbackend.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import qianqian.zhou.watchlistbackend.models.StockData;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * Implementation of StockDataService that loads mock stock data from JSON file once application starts.
 * JSON file will be structured as a list of stock objects.
 */
@Service
public class StockDataServiceImpl implements StockDataService{

    private final List<StockData> stockDataList;

    public StockDataServiceImpl() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("/data/stocks.json");
        this.stockDataList = objectMapper.readValue(inputStream, new TypeReference<List<StockData>>() {
        });
    }

    @Override
    public List<StockData> getAllStocks() {
        return stockDataList;
    }
}
