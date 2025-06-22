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

        Watchlist added = watchlistMapper.watchlistDtoToWatchlist(addedStock);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", "/api/watchlist/" + added.getId().toString());
        return new ResponseEntity<>(addedStock, headers, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFromWatchlist(@PathVariable("id") Long id) {
        watchlistService.removeFromWatchlistById(id);
        return ResponseEntity.ok("Removed successfully!");

    }


}
