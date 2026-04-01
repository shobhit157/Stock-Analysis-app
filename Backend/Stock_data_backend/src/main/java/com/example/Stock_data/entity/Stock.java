package com.example.Stock_data.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="stocks")
@IdClass(StockId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stock {
	
	@Id
    @Column(name = "symbol")
    private String symbol;

    @Id
    @Column(name = "trade_date")
    private LocalDate tradeDate;

    @Column(name = "open_price")
    private Double openPrice;

    @Column(name = "high_price")
    private Double highPrice;

    @Column(name = "low_price")
    private Double lowPrice;

    @Column(name = "close_price")
    private Double closePrice;

    @Column(name = "volume")
    private Long volume;

    @Column(name = "daily_return")
    private Double dailyReturn;

    @Column(name = "ma_7")
    private Double ma7;

    @Column(name = "week_52_high")
    private Double week52High;

    @Column(name = "week_52_low")
    private Double week52Low;

    @Column(name = "volatility_score")
    private Double volatilityScore;
	
	

}
