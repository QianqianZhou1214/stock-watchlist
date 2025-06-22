package qianqian.zhou.watchlistbackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import qianqian.zhou.watchlistbackend.domain.Watchlist;

public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
}
