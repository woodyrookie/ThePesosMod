package com.mati.pesos.commands;

import com.mati.pesos.economy.EconomyManager;
import net.minecraft.command.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;

public class CommandAdd extends CommandBase {

    @Override
    public String getName() {
        return "add";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/add <jugador> <cantidad>";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {

        if (args.length < 2) return;

        EntityPlayer target = getPlayer(server, sender, args[0]);
        double amount = Double.parseDouble(args[1]);

        EconomyManager.get(target.getUniqueID()).add(amount);
        target.sendMessage(new net.minecraft.util.text.TextComponentString("§a+$" + amount));
    }
}