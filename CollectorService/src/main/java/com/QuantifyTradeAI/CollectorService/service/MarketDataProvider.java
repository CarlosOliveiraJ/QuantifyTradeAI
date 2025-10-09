package com.QuantifyTradeAI.CollectorService.service;

import com.QuantifyTradeAI.CollectorService.domain.MarketData;

public interface MarketDataProvider {

    void getHistoricalData(String symbol, String startDate, String endDate);

    MarketData getRealTimeData(String symbol);
}
