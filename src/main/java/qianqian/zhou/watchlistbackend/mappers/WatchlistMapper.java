package qianqian.zhou.watchlistbackend.mappers;

import org.mapstruct.Mapper;
import qianqian.zhou.watchlistbackend.domain.Watchlist;
import qianqian.zhou.watchlistbackend.models.WatchlistDTO;

@Mapper
public interface WatchlistMapper {
    Watchlist watchlistDtoToWatchlist(WatchlistDTO watchlistDTO);
    WatchlistDTO watchlistToWatchlistDto(Watchlist watchlist);
}
