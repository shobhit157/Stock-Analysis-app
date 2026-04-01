package com.example.Stock_data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Stock_data.entity.Stock;
import com.example.Stock_data.entity.StockId;

@Repository
public interface StockRepository extends JpaRepository<Stock,StockId> {
	
	@Query("SELECT DISTINCT s.symbol FROM Stock s ORDER BY s.symbol")
    List<String> findAllSymbols();

    List<Stock> findTop30BySymbolOrderByTradeDateDesc(String symbol);

    @Query("SELECT s FROM Stock s WHERE s.symbol = :symbol ORDER BY s.tradeDate DESC")
    List<Stock> findBySymbolOrderByTradeDateDesc(String symbol);
	

}
