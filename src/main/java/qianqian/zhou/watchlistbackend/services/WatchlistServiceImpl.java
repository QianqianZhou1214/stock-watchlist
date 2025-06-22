package qianqian.zhou.watchlistbackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qianqian.zhou.watchlistbackend.mappers.WatchlistMapper;
import qianqian.zhou.watchlistbackend.models.WatchlistDTO;
import qianqian.zhou.watchlistbackend.repositories.WatchlistRepository;

import java.util.List;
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
        return watchlistMapper.watchlistToWatchlistDto(watchlistRepository
                .save(watchlistMapper.watchlistDtoToWatchlist(watchlistDTO)));
    }

    @Override
    public boolean removeFromWatchlistById(Long id) {
        if (watchlistRepository.existsById(id)) {
            watchlistRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
