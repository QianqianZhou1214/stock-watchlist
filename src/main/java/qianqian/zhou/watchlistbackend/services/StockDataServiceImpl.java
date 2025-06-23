package qianqian.zhou.watchlistbackend.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import qianqian.zhou.watchlistbackend.models.StockData;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of StockDataService that loads mock stock data from JSON file once application starts.
 * JSON file will be structured as a list of stock objects.
 * Method to retrieve all stocks data.
 * Method to search stocks by stock symbols or company names.
 */
@Service
@ConditionalOnProperty(name = "stock.data.provider", havingValue = "mock", matchIfMissing = true)
public class StockDataServiceImpl implements StockDataService{

    private final List<StockData> stockDataList;

    public StockDataServiceImpl() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("data/stocks.json");
        this.stockDataList = objectMapper.readValue(inputStream, new TypeReference<List<StockData>>() {
        });
    }

    @Override
    public List<StockData> getAllStocks() {
        return stockDataList;
    }

    @Override
    public List<StockData> searchStocks(String text) {
        return stockDataList.stream()
                .filter(stock ->
                        stock.getSymbol().toLowerCase().contains(text.toLowerCase()) ||
                        stock.getCompanyName().toLowerCase().contains(text.toLowerCase()))
                .collect(Collectors.toList());
    }
}
