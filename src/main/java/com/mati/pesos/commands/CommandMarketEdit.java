package com.mati.pesos.commands;

import com.mati.pesos.market.MarketItem;
import com.mati.pesos.market.MarketManager;

import net.minecraft.command.*;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

public class CommandMarketEdit extends CommandBase {

    @Override
    public String getName() {
        return "marketedit";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/marketedit <add/remove>";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {

        if (args.length < 1) return;

        if (args[0].equalsIgnoreCase("add")) {

            // /marketedit add <id> <alias> <buy> <sell> <stock>
            if (args.length < 6) {
                sender.sendMessage(new TextComponentString("Uso: /marketedit add <id> <alias> <buy> <sell> <stock>"));
                return;
            }

            String id = args[1];
            String alias = args[2].toLowerCase();
            double buy = Double.parseDouble(args[3]);
            double sell = Double.parseDouble(args[4]);
            int stock = Integer.parseInt(args[5]);

            if (MarketManager.items.containsKey(alias)) {
                sender.sendMessage(new TextComponentString("§cAlias ya existe"));
                return;
            }

            MarketItem item = new MarketItem();
            item.id = id;
            item.alias = alias;
            item.buyPrice = buy;
            item.sellPrice = sell;
            item.maxStock = stock;

            MarketManager.addItem(item);

            sender.sendMessage(new TextComponentString("§aItem añadido: " + alias));
        }

        else if (args[0].equalsIgnoreCase("remove")) {

            // /marketedit remove <alias>
            if (args.length < 2) {
                sender.sendMessage(new TextComponentString("Uso: /marketedit remove <alias>"));
                return;
            }

            String alias = args[1].toLowerCase();

            if (!MarketManager.items.containsKey(alias)) {
                sender.sendMessage(new TextComponentString("§cNo existe"));
                return;
            }

            MarketManager.removeItem(alias);

            sender.sendMessage(new TextComponentString("§aItem eliminado: " + alias));
        }
    }
}