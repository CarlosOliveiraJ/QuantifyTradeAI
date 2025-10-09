package com.QuantifyTradeAI.CollectorService.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProviderService {

    private final MarketDataProvider provider;

    //every minute
    @Scheduled(cron = "0 * * * * *")
    public void fetchData() {
        provider.getHistoricalData("", "2023-01-01", "2023-12-31");
    }

}
