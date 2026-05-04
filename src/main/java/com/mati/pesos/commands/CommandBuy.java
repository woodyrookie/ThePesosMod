package com.mati.pesos.commands;

import com.mati.pesos.economy.EconomyManager;
import com.mati.pesos.market.MarketItem;
import com.mati.pesos.market.MarketManager;
import com.mati.pesos.util.ItemUtils;

import net.minecraft.command.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

public class CommandBuy extends CommandBase {

    @Override
    public String getName() {
        return "buy";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/buy <alias> <cantidad>";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {

        if (!(sender instanceof EntityPlayer) || args.length < 2) return;

        EntityPlayer player = (EntityPlayer) sender;

        String alias = args[0].toLowerCase();
        int amount = Integer.parseInt(args[1]);

        MarketItem item = MarketManager.get(alias);

        if (item == null) {
            player.sendMessage(new TextComponentString("§cItem no existe"));
            return;
        }

        int stock = MarketManager.getStock(alias);

        if (stock < amount) {
            player.sendMessage(new TextComponentString("§cNo hay suficiente stock"));
            return;
        }

        double total = item.buyPrice * amount;

        if (!EconomyManager.get(player.getUniqueID()).remove(total)) {
            player.sendMessage(new TextComponentString("§cNo tienes dinero"));
            return;
        }

        Item mcItem = ItemUtils.getItemById(item.id);

        if (mcItem == null) {
            player.sendMessage(new TextComponentString("§cItem inválido"));
            return;
        }

        ItemUtils.giveItem(player, mcItem, amount);

        MarketManager.stock.put(alias, stock - amount);

        player.sendMessage(new TextComponentString("§aCompraste " + amount + " " + alias));
    }
}