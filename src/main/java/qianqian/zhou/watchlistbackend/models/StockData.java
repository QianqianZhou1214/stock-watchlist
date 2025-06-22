package qianqian.zhou.watchlistbackend.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * Stock data with company name, symbol, current price.
 * Used to load data from static JSON file in resource.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockData {

    @JsonProperty(value = "company name")
    private String companyName;

    @JsonProperty(value = "symbol")
    private String symbol;

    @JsonProperty(value = "price")
    private double currentPrice;
}
