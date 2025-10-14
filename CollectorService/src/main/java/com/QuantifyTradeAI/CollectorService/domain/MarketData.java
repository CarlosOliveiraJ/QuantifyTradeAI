package com.QuantifyTradeAI.CollectorService.domain;

import com.QuantifyTradeAI.CollectorService.enums.Symbol;
import com.QuantifyTradeAI.CollectorService.utils.ValueUtils;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class MarketData {

    @Id
    private LocalDate dailyData;

    @Enumerated(EnumType.STRING)
    private Symbol symbol;

    private LocalDate lastRefreshed;

    private int open;

    private int high;

    private int low;

    private int close;

    private int volume;

    public void setOpenFromString(String open) {
        this.open = ValueUtils.convertValueFromStringToCents(open);;
    }

    public void setHighFromString(String high) {
        this.high = ValueUtils.convertValueFromStringToCents(high);;
    }

    public void setLowFromString(String low) {
        this.low = ValueUtils.convertValueFromStringToCents(low);;
    }

    public void setCloseFromString(String close) {
        this.close = ValueUtils.convertValueFromStringToCents(close);;
    }

    public void setVolumeFromString(String volume) {
        this.volume = ValueUtils.convertValueFromStringToCents(volume);;
    }

}
