package com.mati.pesos.economy;

import com.mati.pesos.data.DataManager;
import java.util.*;

public class EconomyManager {
    private static Map<UUID, PlayerEconomy> data = new HashMap<>();

    public static PlayerEconomy get(UUID uuid) {
        return data.computeIfAbsent(uuid, PlayerEconomy::new);
    }

    public static void save() { DataManager.saveEconomy(data); }

    public static void load() { data = DataManager.loadEconomy(); }
}