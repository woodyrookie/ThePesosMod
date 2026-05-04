package com.mati.pesos.commands;

import com.mati.pesos.economy.EconomyManager;
import net.minecraft.command.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;

public class CommandPay extends CommandBase {

    @Override
    public String getName() {
        return "pay";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/pay <jugador> <cantidad>";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {

        if (!(sender instanceof EntityPlayer) || args.length < 2) return;

        EntityPlayer from = (EntityPlayer) sender;
        EntityPlayer to = getPlayer(server, sender, args[0]);

        double amount = Double.parseDouble(args[1]);

        if (EconomyManager.get(from.getUniqueID()).remove(amount)) {
            EconomyManager.get(to.getUniqueID()).add(amount);

            from.sendMessage(new net.minecraft.util.text.TextComponentString("§c-$" + amount));
            to.sendMessage(new net.minecraft.util.text.TextComponentString("§a+$" + amount));
        } else {
            from.sendMessage(new net.minecraft.util.text.TextComponentString("§cNo tienes dinero"));
        }
    }
}