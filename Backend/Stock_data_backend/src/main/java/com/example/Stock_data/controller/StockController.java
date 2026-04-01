package com.example.Stock_data.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Stock_data.dto.StockSummaryDto;
import com.example.Stock_data.entity.Stock;
import com.example.Stock_data.service.StockService;

@RestController
@RequestMapping("/api")
public class StockController {
	
	@Autowired
	private StockService stockService;
	
	    @GetMapping("/companies")
	    public List<String> getCompanies() {
	        return stockService.getAllCompanies();
	    }

	    @GetMapping("/data/{symbol}")
	    public List<Stock> getData(@PathVariable String symbol) {
	        return stockService.getLast30DaysData(symbol);
	    }

	    @GetMapping("/summary/{symbol}")
	    public StockSummaryDto getSummary(@PathVariable String symbol) {
	        return stockService.getSummary(symbol);
	    }
	
	

}
