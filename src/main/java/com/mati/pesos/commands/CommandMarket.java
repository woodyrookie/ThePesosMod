package com.mati.pesos.commands;

import com.mati.pesos.market.MarketItem;
import com.mati.pesos.market.MarketManager;
import com.mati.pesos.util.ChatUtils;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;

public class CommandMarket extends CommandBase {

    @Override
    public String getName() {
        return "market";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/market";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {

        if (!(sender instanceof EntityPlayer)) return;

        EntityPlayer player = (EntityPlayer) sender;

        player.sendMessage(new TextComponentString("§6=== MARKET ==="));

        for (MarketItem item : MarketManager.items.values()) {

            int stock = MarketManager.getStock(item.alias);

            ITextComponent line = new TextComponentString(
                    "§e" + item.alias +
                    " §7($" + item.buyPrice + ")" +
                    " §fStock: " + stock + " "
            );

            ITextComponent buy = ChatUtils.button("§a[Comprar]", "/buy " + item.alias + " 1");
            ITextComponent sell = ChatUtils.button(" §c[Vender]", "/sell " + item.alias + " 1");

            line.appendSibling(buy);
            line.appendSibling(sell);

            player.sendMessage(line);
        }
    }
}