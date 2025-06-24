package qianqian.zhou.watchlistbackend.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import qianqian.zhou.watchlistbackend.models.StockData;

import java.util.ArrayList;
import java.util.List;

/**
 * A Yahoo API integration and implementation of StockDataService interface.
 * Fetching stock data from the Yahoo Finance API via RapidAPI.
 * This bean is conditionally loaded based on the application property 'stock.data.provider=yahoo'.
 */
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "stock.data.provider", havingValue = "yahoo")
public class YahooStockDataServiceImpl implements StockDataService{

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${yahoo.api.url}")
    private String apiURL;

    @Override
    public List<StockData> getAllStocks() {

        List<StockData> stockDataList = new ArrayList<>();
        try {
            ResponseEntity<String> resp = restTemplate.exchange(
                    apiURL,
                    HttpMethod.GET,
                    HttpEntity.EMPTY,
                    String.class
            );

            JsonNode root = objectMapper.readTree(resp.getBody());
            JsonNode results = root.path("body");

            for (JsonNode node : results) {
                StockData stock = new StockData();
                stock.setCompanyName(node.path("name").asText());
                stock.setSymbol(node.path("symbol").asText());
                stock.setCurrentPrice(parsingPrice(node.path("lastsale").asText()));
                stockDataList.add(stock);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        return stockDataList;
    }

    @Override
    public List<StockData> searchStocks(String text) {
        return getAllStocks().stream()
                .filter(stockData ->
                        stockData.getCompanyName().toLowerCase().contains(text.toLowerCase()) ||
                        stockData.getSymbol().toLowerCase().contains(text.toLowerCase()))
                .toList();
    }

    /**
     * Parses a price string into a double value.
     * @param price the price string with formating symbols
     * @return numeric value is returned in double type.
     */
    public double parsingPrice(String price) {
        return Double.parseDouble(price.replace("$", "")
                .replace(",", ""));
    }
}
