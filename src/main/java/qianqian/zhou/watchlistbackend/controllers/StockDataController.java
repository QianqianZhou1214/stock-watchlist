package qianqian.zhou.watchlistbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import qianqian.zhou.watchlistbackend.models.StockData;
import qianqian.zhou.watchlistbackend.services.StockDataService;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000")
public class StockDataController {

    private final StockDataService stockDataService;
    @GetMapping
    public List<StockData> getAllStocks() {
        return stockDataService.getAllStocks();
    }

    @GetMapping("/search")
    public List<StockData> searchStocks(@RequestParam("text") String text) {
        return stockDataService.searchStocks(text);
    }

}
