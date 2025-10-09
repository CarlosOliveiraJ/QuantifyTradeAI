package com.QuantifyTradeAI.CollectorService.service.alphavantage;

import com.QuantifyTradeAI.CollectorService.dtos.AlphaVantageResponse;
import com.QuantifyTradeAI.CollectorService.enums.Symbol;
import com.QuantifyTradeAI.CollectorService.domain.MarketData;
import com.QuantifyTradeAI.CollectorService.repository.MarketDataRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import com.QuantifyTradeAI.CollectorService.service.MarketDataProvider;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
public class AlphaVantageProvider implements MarketDataProvider {

    private final String apiKey;
    private final WebClient client;

    private final MarketDataRepository marketDataRepository;

    public AlphaVantageProvider(
            @Value("${alphavantage.api.url}") String apiUrl,
            @Value("${alphavantage.api.key}") String apiKey,
            MarketDataRepository marketDataRepository
    ) {
        this.apiKey = apiKey;
        this.client = WebClient.create(apiUrl);
        this.marketDataRepository = marketDataRepository;
    }

    @Override
    public void getHistoricalData(String symbol, String startDate, String endDate) {
        var symbols = Symbol.getAllSymbols();

        Arrays.stream(symbols).forEach(s -> {
            StopWatch stopWatch = new StopWatch();
            log.info("Getting historical data for symbol: {}", s);

            stopWatch.start();
            Mono<String> response = client.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/query")
                    .queryParam("function", "TIME_SERIES_DAILY")
                    .queryParam("symbol", s)
                    .queryParam("apikey", apiKey)
                    .build())
                    .retrieve()
                    .bodyToMono(String.class);

            stopWatch.stop();
            log.info("Get historical data for symbol: {}, Duration: {}ms", symbol, stopWatch.getTotalTimeMillis());

            List<MarketData> data = AlphaVantageResponse.fromMonoStringToMarketData(response);

            if (Objects.nonNull(data)) {
                marketDataRepository.saveAll(data);
                log.info("Saved {} records for symbol: {}", data.size(), s);
            } else {
                log.warn("No data retrieved for symbol: {}", s);
            }
        });
    }

    @Override
    public MarketData getRealTimeData(String symbol) {
        return null;
    }
}
