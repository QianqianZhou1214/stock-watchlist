package qianqian.zhou.watchlistbackend.services;

import qianqian.zhou.watchlistbackend.models.WatchlistDTO;

import java.util.List;

/**
 * Service interface for retrieving, adding and removing stocks in watchlist.
 */
public interface WatchlistService {
    List<WatchlistDTO> getWatchlist();

    WatchlistDTO addToWatchlist(WatchlistDTO watchlistDTO);

    boolean removeFromWatchlistBySymbol(String symbol);
}
