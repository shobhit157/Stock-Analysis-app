package com.example.Stock_data.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Stock_data.dto.StockSummaryDto;
import com.example.Stock_data.entity.Stock;
import com.example.Stock_data.repository.StockRepository;

@Service
public class StockService {
	
	@Autowired
	private StockRepository stockRepository;
	
	public List<String> getAllCompanies() {
        return stockRepository.findAllSymbols();
    }

    public List<Stock> getLast30DaysData(String symbol) {
        List<Stock> stocks = stockRepository.findTop30BySymbolOrderByTradeDateDesc(symbol.toUpperCase());
        stocks.sort(Comparator.comparing(Stock::getTradeDate));
        return stocks;
    }

    public StockSummaryDto getSummary(String symbol) {
        List<Stock> stocks = stockRepository.findBySymbolOrderByTradeDateDesc(symbol.toUpperCase());

        if (stocks.isEmpty()) {
            return new StockSummaryDto(symbol.toUpperCase(), null, null, null);
        }

        double maxHigh = stocks.stream()
                .map(Stock::getWeek52High)
                .filter(v -> v != null)
                .max(Double::compareTo)
                .orElse(0.0);

        double minLow = stocks.stream()
                .map(Stock::getWeek52Low)
                .filter(v -> v != null)
                .min(Double::compareTo)
                .orElse(0.0);

        double avgClose = stocks.stream()
                .map(Stock::getClosePrice)
                .filter(v -> v != null)
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        return new StockSummaryDto(symbol.toUpperCase(), maxHigh, minLow, avgClose);
    }
	
	

}
