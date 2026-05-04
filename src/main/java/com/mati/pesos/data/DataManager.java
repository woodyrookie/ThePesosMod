package com.mati.pesos.data;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.mati.pesos.economy.PlayerEconomy;
import com.mati.pesos.market.MarketItem;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class DataManager {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static final File economyFile = new File("pesos_economy.json");
    private static final File marketFile = new File("pesos_market.json");

    public static void saveEconomy(Map<UUID, PlayerEconomy> data) {
        try (FileWriter writer = new FileWriter(economyFile)) {
            gson.toJson(data, writer);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static Map<UUID, PlayerEconomy> loadEconomy() {
        if (!economyFile.exists()) return new HashMap<>();
        try (FileReader reader = new FileReader(economyFile)) {
            Type type = new TypeToken<Map<UUID, PlayerEconomy>>(){}.getType();
            Map<UUID, PlayerEconomy> map = gson.fromJson(reader, type);
            return map != null ? map : new HashMap<>();
        } catch (Exception e) { e.printStackTrace(); }
        return new HashMap<>();
    }

    public static Map<String, MarketItem> loadMarket() {
        if (!marketFile.exists()) return new HashMap<>();
        try (FileReader reader = new FileReader(marketFile)) {
            Type type = new TypeToken<Map<String, MarketItem>>(){}.getType();
            Map<String, MarketItem> map = gson.fromJson(reader, type);
            return map != null ? map : new HashMap<>();
        } catch (Exception e) { e.printStackTrace(); }
        return new HashMap<>();
    }

    public static void saveMarket(Map<String, MarketItem> items) {
        try (FileWriter writer = new FileWriter(marketFile)) {
            gson.toJson(items, writer);
        } catch (Exception e) { e.printStackTrace(); }
    }
}