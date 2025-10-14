package com.QuantifyTradeAI.CollectorService.dtos;

import com.QuantifyTradeAI.CollectorService.domain.MarketData;
import com.QuantifyTradeAI.CollectorService.enums.Symbol;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@Slf4j
public class AlphaVantageResponse {

    private MetaData metaData;
    private TimeSeries timeSeries;


    public static List<MarketData> fromMonoStringToMarketData(Mono<String> s) {
        AlphaVantageResponse response = fromMonoString(s);

        if (response == null) {
            return null;
        }

        var symbol = Symbol.valueOf(response.getMetaData().getSymbol());
        var lastRefreshed = LocalDate.parse(response.getMetaData().getLastRefreshed());

        return response.getTimeSeries().getDailyData().entrySet().stream().map(entry -> {
            var date = LocalDate.parse(entry.getKey());
            var dailyData = entry.getValue();

            MarketData marketData = new MarketData();
            marketData.setDailyData(date);
            marketData.setSymbol(symbol);
            marketData.setLastRefreshed(lastRefreshed);
            marketData.setOpenFromString(dailyData.getOpen());
            marketData.setHighFromString(dailyData.getHigh());
            marketData.setLowFromString(dailyData.getLow());
            marketData.setCloseFromString(dailyData.getClose());
            marketData.setVolumeFromString(dailyData.getVolume());

            return marketData;
        }).collect(Collectors.toList());
    }

    private static AlphaVantageResponse fromMonoString(Mono<String> s) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            String jsonString = s.block();

            var rootNode = objectMapper.readTree(jsonString);
            var metaDataNode = rootNode.get("Meta Data");
            var timeSeriesNode = rootNode.get("Time Series (Daily)");

            MetaData metaData = getMetaData(metaDataNode);
            Map<String, DailyData> dailyDataMap = getDailyDataMap(timeSeriesNode);

            TimeSeries timeSeries = new TimeSeries();
            timeSeries.setDailyData(dailyDataMap);

            AlphaVantageResponse response = new AlphaVantageResponse();
            response.setMetaData(metaData);
            response.setTimeSeries(timeSeries);

            return response;
        } catch (Exception e) {
            log.info("Error parsing JSON: {}", e.getMessage());
            return null;
        }

    }

    private static MetaData getMetaData(JsonNode metaDataNode) {
        MetaData metaData = new MetaData();

        metaData.setInformation(metaDataNode.get("1. Information").asString());
        metaData.setSymbol(metaDataNode.get("2. Symbol").asString());
        metaData.setLastRefreshed(metaDataNode.get("3. Last Refreshed").asString());
        metaData.setOutputSize(metaDataNode.get("4. Output Size").asString());
        metaData.setTimeZone(metaDataNode.get("5. Time Zone").asString());

        return metaData;
    }

    private static Map<String, DailyData> getDailyDataMap(JsonNode timeSeriesNode) {
        Map<String, DailyData> dailyDataMap = new java.util.HashMap<>();

        timeSeriesNode.forEachEntry((entry, jsonNode) -> {
            DailyData dailyData = new DailyData();

            dailyData.setOpen(jsonNode.get("1. open").asString());
            dailyData.setHigh(jsonNode.get("2. high").asString());
            dailyData.setLow(jsonNode.get("3. low").asString());
            dailyData.setClose(jsonNode.get("4. close").asString());
            dailyData.setVolume(jsonNode.get("5. volume").asString());

            dailyDataMap.put(entry, dailyData);
        });
        return dailyDataMap;
    }
}

@Data
class MetaData {
    private String information;
    private String symbol;
    private String lastRefreshed;
    private String outputSize;
    private String timeZone;
}

@Data
class TimeSeries {
    private Map<String, DailyData> dailyData;
}

@Data
class DailyData {
    private String open;
    private String high;
    private String low;
    private String close;
    private String volume;
}