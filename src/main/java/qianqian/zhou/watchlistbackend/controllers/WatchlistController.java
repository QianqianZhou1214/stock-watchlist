package qianqian.zhou.watchlistbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qianqian.zhou.watchlistbackend.domain.Watchlist;
import qianqian.zhou.watchlistbackend.mappers.WatchlistMapper;
import qianqian.zhou.watchlistbackend.models.WatchlistDTO;
import qianqian.zhou.watchlistbackend.services.WatchlistService;

import java.util.List;

/**
 * REST Controller for accessing Watchlist, adding to list, removing from list.
 */
@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000")
public class WatchlistController {

    private final WatchlistService watchlistService;

    private final WatchlistMapper watchlistMapper;

    @GetMapping
    public ResponseEntity<List<WatchlistDTO>> getWatchlist() {
        return ResponseEntity.ok(watchlistService.getWatchlist());
    }

    @PostMapping
    public ResponseEntity<WatchlistDTO> addToWatchlist(@RequestBody Watchlist watchlist) {

        WatchlistDTO addedStock = watchlistService.addToWatchlist(watchlistMapper
                .watchlistToWatchlistDto(watchlist));

        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", "/api/watchlist/" + addedStock.getSymbol());
        return new ResponseEntity<>(addedStock, headers, HttpStatus.CREATED);
    }

    @DeleteMapping("/{symbol}")
    public ResponseEntity<String> deleteFromWatchlist(@PathVariable("symbol") String symbol) {
        boolean removed = watchlistService.removeFromWatchlistBySymbol(symbol);
        if(removed) {
            return ResponseEntity.ok("Removed successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Symbol not found");
        }

    }


}
