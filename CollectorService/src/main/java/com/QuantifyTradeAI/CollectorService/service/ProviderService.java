package com.QuantifyTradeAI.CollectorService.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProviderService {

    private final MarketDataProvider provider;

    //every day
    @Scheduled(cron = "0 * * * * *")
    public void fetchData() {
       provider.getHistoricalData();
    }

}
