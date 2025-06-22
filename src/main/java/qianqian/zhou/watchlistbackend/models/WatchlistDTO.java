package qianqian.zhou.watchlistbackend.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Data Transfer Object for transferring watchlist stock data between frontend and backend.
 * This object is used to receive data from clients requests.(adding a stock, deleting a stock) or
 * send response data back to clients.
 */
@Builder
@Data
@AllArgsConstructor
public class WatchlistDTO {
    private Long id;

    private String companyName;

    private String symbol;

    private double currentPrice;
}
