package qianqian.zhou.watchlistbackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qianqian.zhou.watchlistbackend.domain.Watchlist;
import qianqian.zhou.watchlistbackend.mappers.WatchlistMapper;
import qianqian.zhou.watchlistbackend.models.WatchlistDTO;
import qianqian.zhou.watchlistbackend.repositories.WatchlistRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of WatchlistService
 */
@Service
@RequiredArgsConstructor
public class WatchlistServiceImpl implements WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final WatchlistMapper watchlistMapper;
    @Override
    public List<WatchlistDTO> getWatchlist() {
        return watchlistRepository.findAll().stream()
                .map(watchlistMapper::watchlistToWatchlistDto)
                .collect(Collectors.toList());
    }

    @Override
    public WatchlistDTO addToWatchlist(WatchlistDTO watchlistDTO) {
        Optional<Watchlist> existing = watchlistRepository.findBySymbol(watchlistDTO.getSymbol());
        if (existing.isPresent()) {
            return watchlistMapper.watchlistToWatchlistDto(existing.get());
        }
        return watchlistMapper.watchlistToWatchlistDto(watchlistRepository
                .save(watchlistMapper.watchlistDtoToWatchlist(watchlistDTO)));
    }

    @Override
    public boolean removeFromWatchlistBySymbol(String symbol) {
        Optional<Watchlist> stock = watchlistRepository.findBySymbol(symbol);
        if (stock.isPresent()) {
            watchlistRepository.delete(stock.get());
            return true;
        }
        return false;
    }
}
