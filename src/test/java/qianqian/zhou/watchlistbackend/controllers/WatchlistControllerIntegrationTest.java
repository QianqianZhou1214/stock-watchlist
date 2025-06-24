package qianqian.zhou.watchlistbackend.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.repository.support.Repositories;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;
import qianqian.zhou.watchlistbackend.domain.Watchlist;
import qianqian.zhou.watchlistbackend.mappers.WatchlistMapper;
import qianqian.zhou.watchlistbackend.models.WatchlistDTO;
import qianqian.zhou.watchlistbackend.repositories.WatchlistRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.as;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class WatchlistControllerIntegrationTest {

    @Autowired
    WatchlistController watchlistController;

    @Autowired
    WatchlistRepository watchlistRepository;

    @Autowired
    WatchlistMapper watchlistMapper;
    @Autowired
    private Repositories repositories;

    @BeforeEach
    void setUp() {
        watchlistRepository.deleteAll();
    }

    @Rollback
    @Transactional
    @Test
    void testAddToWatchlist() {
        Watchlist added = Watchlist.builder()
                .symbol("F")
                .companyName("Ford Motor Company")
                .currentPrice(18.90)
                .build();

        ResponseEntity<WatchlistDTO> resp = watchlistController.addToWatchlist(added);

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(resp.getHeaders().getLocation()).hasToString("/api/watchlist/F");

        Optional<Watchlist> saved = watchlistRepository.findBySymbol("F");
        assertThat(saved).isPresent();
    }


    @Rollback
    @Transactional
    @Test
    void testRemoveFromWatchlist() {
        Watchlist added = Watchlist.builder()
                .symbol("F")
                .companyName("Ford Motor Company")
                .currentPrice(18.90)
                .build();
        Watchlist watchlist = watchlistRepository.save(added);

        ResponseEntity<String> resp = watchlistController.deleteFromWatchlist("F");

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody()).isEqualTo("Removed successfully!");
    }

    @Test
    void testRemoveFromWatchlistNotFound() {
        ResponseEntity<String> resp = watchlistController.deleteFromWatchlist("NONE");

        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(resp.getBody()).isEqualTo("Symbol not found");

    }

    @Rollback
    @Transactional
    @Test
    void testGetWatchlist() {
        watchlistRepository.save(Watchlist.builder()
                .symbol("SAIA")
                .companyName("Saia Inc")
                .currentPrice(270.00)
                .build());

        List<WatchlistDTO> result = watchlistController.getWatchlist().getBody();

        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getSymbol()).isEqualTo("SAIA");


    }
}
