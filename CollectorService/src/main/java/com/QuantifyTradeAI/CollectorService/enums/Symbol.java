package com.QuantifyTradeAI.CollectorService.enums;

import lombok.Getter;

@Getter
public enum Symbol {

    IBM("IBM"),
    AAPL("AAPL"),
    MSFT("MSFT"),
    GOOGL("GOOGL"),
    AMZN("AMZN"),
    TSLA("TSLA"),
    META("META");

    private final String symbol;

    Symbol(String symbol) {
        this.symbol = symbol;
    }

    public static String[] getAllSymbols() {
        Symbol[] symbols = Symbol.values();
        String[] symbolStrings = new String[symbols.length];
        for (int i = 0; i < symbols.length; i++) {
            symbolStrings[i] = symbols[i].getSymbol();
        }
        return symbolStrings;
    }
}
