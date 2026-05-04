package com.mati.pesos;

import com.mati.pesos.commands.*;
import com.mati.pesos.economy.EconomyManager;
import com.mati.pesos.market.MarketManager;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.*;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod(modid = ThePesosMod.MODID, name = ThePesosMod.NAME, version = ThePesosMod.VERSION)
public class ThePesosMod {

    public static final String MODID = "pesos";
    public static final String NAME = "The Pesos Mod";
    public static final String VERSION = "1.0";

    // =========================
    // INIT
    // =========================

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        System.out.println("[Pesos] PreInit");

        // Cargar datos
        EconomyManager.load();
        MarketManager.load();

        // Registrar eventos (tick)
        MinecraftForge.EVENT_BUS.register(new TickHandler());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("[Pesos] Init");
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        System.out.println("[Pesos] Registrando comandos...");

        // ECONOMY
        event.registerServerCommand(new CommandBalance());
        event.registerServerCommand(new CommandAdd());
        event.registerServerCommand(new CommandPay());

        // MARKET
        event.registerServerCommand(new CommandMarket());
        event.registerServerCommand(new CommandMarketEdit());
        event.registerServerCommand(new CommandBuy());
        event.registerServerCommand(new CommandSell());
    }

    // =========================
    // TICK HANDLER
    // =========================

    public static class TickHandler {

        private int tick = 0;

        @SubscribeEvent
        public void onServerTick(TickEvent.ServerTickEvent event) {

            if (event.phase != TickEvent.Phase.END) return;

            tick++;

            // 🔄 STOCK DINÁMICO
            MarketManager.tick();

            // 💾 AUTOSAVE cada 60 segundos
            if (tick >= 20 * 60) {
                EconomyManager.save();
                MarketManager.save();

                System.out.println("[Pesos] Autosave ejecutado");

                tick = 0;
            }
        }
    }
}