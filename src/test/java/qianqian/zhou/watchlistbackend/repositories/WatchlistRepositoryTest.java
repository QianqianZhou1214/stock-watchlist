package qianqian.zhou.watchlistbackend.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;
import qianqian.zhou.watchlistbackend.domain.Watchlist;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class WatchlistRepositoryTest {

    @Autowired
    WatchlistRepository watchlistRepository;

    @Test
    void testAddToWatchlist() {
        Watchlist added = watchlistRepository.save(Watchlist.builder()
                .symbol("ASML")
                .build());
        assertThat(added).isNotNull();
        assertThat(added.getId()).isNotNull();
    }

    @Test
    void testFindBySymbol() {
        Watchlist added = watchlistRepository.save(Watchlist.builder()
                .symbol("BBP")
                .build());

        Optional<Watchlist> found = watchlistRepository.findBySymbol(added.getSymbol());

        assertThat(found).isPresent();
        assertThat(found.get().getSymbol()).isEqualTo("BBP");

    }

    @Test
    void testFindBySymbolNotFound() {
        Optional<Watchlist> found = watchlistRepository.findBySymbol("NONE");
        assertThat(found).isEmpty();
    }

    @Test
    void testDelete() {
        Watchlist added = watchlistRepository.save(Watchlist.builder()
                .symbol("BBP")
                .build());

        watchlistRepository.delete(added);
        Optional<Watchlist> found = watchlistRepository.findById(added.getId());

        assertThat(found).isEmpty();
    }

    @Test
    void testFindAll() {
        watchlistRepository.save(Watchlist.builder()
                .symbol("GOOG")
                .companyName("Google")
                .currentPrice(2700.00)
                .build());
        watchlistRepository.save(Watchlist.builder()
                .symbol("NVDA")
                .companyName("NVIDIA")
                .currentPrice(1200.00)
                .build());

        List<Watchlist> watchList = watchlistRepository.findAll();

        assertThat(watchList.size()).isEqualTo(2);
        assertThat(watchList.stream().map(Watchlist::getSymbol)).contains("GOOG", "NVDA");
    }

}