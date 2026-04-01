package com.example.Stock_data.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockSummaryDto {
	
	    private String symbol;
	    private Double week52High;
	    private Double week52Low;
	    private Double averageClose;

}
