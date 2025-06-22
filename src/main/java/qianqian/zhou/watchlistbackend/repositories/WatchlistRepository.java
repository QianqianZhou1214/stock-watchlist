package qianqian.zhou.watchlistbackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import qianqian.zhou.watchlistbackend.domain.Watchlist;

import java.util.Optional;

public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
    Optional<Watchlist> findBySymbol(String symbol);

}
