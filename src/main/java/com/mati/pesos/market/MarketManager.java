package com.mati.pesos.market;

import com.mati.pesos.data.DataManager;
import java.util.*;

public class MarketManager {

    public static Map<String, MarketItem> items = new HashMap<>();
    public static Map<String, Integer> stock = new HashMap<>();
    private static Map<String, Integer> regenTick = new HashMap<>();

    public static void load() {
        items = DataManager.loadMarket();

        for (MarketItem item : items.values()) {
            stock.putIfAbsent(item.alias, item.maxStock);
        }
    }

    public static void save() {
        DataManager.saveMarket(items);
    }

    public static MarketItem get(String alias) {
        return items.get(alias.toLowerCase());
    }

    public static void addItem(MarketItem item) {
        items.put(item.alias.toLowerCase(), item);
        stock.put(item.alias.toLowerCase(), item.maxStock);
        save();
    }

    public static void removeItem(String alias) {
        items.remove(alias.toLowerCase());
        stock.remove(alias.toLowerCase());
        save();
    }

    public static int getStock(String alias) {
        return stock.getOrDefault(alias.toLowerCase(), 0);
    }

    public static void tick() {
        for (MarketItem item : items.values()) {
            String alias = item.alias.toLowerCase();

            int current = stock.getOrDefault(alias, 0);
            if (current >= item.maxStock) continue;

            int t = regenTick.getOrDefault(alias, 0) + 1;

            if (t >= item.regenInterval) {
                int newStock = Math.min(current + item.regenAmount, item.maxStock);
                stock.put(alias, newStock);
                t = 0;
            }

            regenTick.put(alias, t);
        }
    }
}