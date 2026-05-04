package com.mati.pesos.commands;

import com.mati.pesos.economy.EconomyManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

public class CommandBalance extends CommandBase {

    @Override
    public String getName() {
        return "balance";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/balance";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (sender instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) sender;
            double bal = EconomyManager.get(player.getUniqueID()).getBalance();
            player.sendMessage(new TextComponentString("§aDinero: $" + bal));
        }
    }
}