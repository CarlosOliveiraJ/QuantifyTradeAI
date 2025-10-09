package com.QuantifyTradeAI.CollectorService.domain;

import com.QuantifyTradeAI.CollectorService.enums.Symbol;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class MarketData {

    @Id
    private long id;

    @Enumerated(EnumType.STRING)
    private Symbol symbol;

    private LocalDateTime lastRefreshed;

    private LocalDateTime dailyData;

    private int open;

    private int high;

    private int low;

    private int close;

    private int volume;

}
