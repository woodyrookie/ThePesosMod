package com.mati.pesos.economy;

import java.util.UUID;

public class PlayerEconomy {
    private UUID uuid;
    private double balance;

    public PlayerEconomy(UUID uuid) {
        this.uuid = uuid;
        this.balance = 0;
    }

    public double getBalance() { return balance; }

    public void add(double amount) { this.balance += amount; }

    public boolean remove(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}