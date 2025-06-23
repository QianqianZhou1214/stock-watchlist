package qianqian.zhou.watchlistbackend.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import qianqian.zhou.watchlistbackend.models.StockData;

import java.util.List;

/**
 * An interface to provide logic operations to load and retrieve stock data.
 */
public interface StockDataService {
    /**
     * Returns a list of all available stock data from mock data JSON file.
     * @return A list of StockData
     */
    List<StockData> getAllStocks();
    List<StockData> searchStocks(String text);
}
